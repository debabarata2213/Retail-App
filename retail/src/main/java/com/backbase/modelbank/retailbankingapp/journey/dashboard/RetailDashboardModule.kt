/*
 * Created by Backbase R&D B.V. on 21/08/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import android.app.Application
import android.content.Context
import android.util.Log
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementViewsApi
import com.backbase.android.clients.dashboardapiv1.api.DashboardApi
import com.backbase.android.client.gen2.engagementclient1.api.EngagementMetricsApi
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApi
import com.backbase.android.clients.usermanagerapiv2.api.UserManagementApi
import com.backbase.android.identity.journey.userprofile.UserProfileJourneyScope
import com.backbase.android.identity.journey.userprofile.UserProfileUseCase
import com.backbase.android.identity.journey.userprofile.family.UserProfileEntitlementData
import com.backbase.android.identity.journey.userprofile.usecase.UserManagerOtherProfileUseCase
import com.backbase.android.journey.dashboard.alertview.config.AlertViewConfiguration
import com.backbase.android.journey.dashboard.bannertile.usecase.BannerUseCaseParams
import com.backbase.android.journey.dashboard.bannertile.usecase.DashboardBannerUseCase
import com.backbase.android.journey.dashboard.bannertile.usecase.DashboardBannerUseCaseImpl
import com.backbase.android.journey.dashboard.config.DashboardJourneyConfiguration
import com.backbase.android.journey.dashboard.config.DashboardListScreenConfiguration
import com.backbase.android.journey.dashboard.config.DashboardMenuItem
import com.backbase.android.journey.dashboard.dashboard_client_1.DashboardUseCaseImpl
import com.backbase.android.journey.dashboard.edit.config.EditDashboardConfiguration
import com.backbase.android.journey.dashboard.edit.config.ReorderTilesConfiguration
import com.backbase.android.journey.dashboard.edit.router.EditDashboardIntroScreenNavigation
import com.backbase.android.journey.dashboard.edit.router.EditDashboardNavigation
import com.backbase.android.journey.dashboard.edit.router.QuickActionReorderScreenNavigation
import com.backbase.android.journey.dashboard.edit.router.ReorderTilesNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId
import com.backbase.android.journey.dashboard.koin.DashboardJourneyScope
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting
import com.backbase.android.journey.dashboard.quickactions.router.DashboardScreenNavigateUpAction
import com.backbase.android.journey.dashboard.quickactions.router.QuickActionItemNavigationAction
import com.backbase.android.journey.dashboard.usecase.DashboardUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyScope
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.ArrangementViewsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsUiDataMapper
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.arrangement_view.ArrangementViewUiDataMapper
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ArrangementViewsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionDetailsOnExit
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenProductSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenTransactionSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourneyScope
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter
import com.backbase.android.retail.journey.experience_manager.model.DashboardTile
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.account_statements.RetailAccountStatementsRouter
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.AccountsScreenAccountSelectedNavigationActionImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.TransactionsScreenNavigateUpActionImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.CreditCardRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.CurrentAccountRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.DebitCardRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.InvestmentAccountRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.LoansRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.SavingsAccountRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.TermDepositsRowItemProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_SHOW_ALL
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNERS_CAROUSEL_ACCOUNTS
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOTAL_BALANCE_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE_TO_DETAIL
import com.backbase.modelbank.retailbankingapp.journey.households.isAdultInHouseholdContext
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.scope.Scope
import org.koin.dsl.bind
import org.koin.dsl.module
import java.net.URI
import com.backbase.android.design.R as DesignSystemR

// Note: If the DashboardInstanceId is default the scope instance should be null.
val dashboardInstanceId: DashboardInstanceId = DashboardInstanceId.Default

val DASHBOARD_JOURNEY_SCOPE_INSTANCE: DashboardInstanceId? =
    when (val dashboardInstanceId = dashboardInstanceId) {
        DashboardInstanceId.Default -> null
        else -> dashboardInstanceId
    }

private val accountsUpHomeIcon = DeferredDrawable.Attribute(
    resId = android.R.attr.homeAsUpIndicator,
    mutate = true,
    transformations = { context: Context ->
        val resolvedColor =
            DeferredColor.Attribute(DesignSystemR.attr.colorForegroundDefault).resolve(context)
        setTint(resolvedColor)
    }
)

private val accountsFromInternalRoutingUpHomeIcon = DeferredDrawable.Attribute(
    resId = android.R.attr.homeAsUpIndicator,
    mutate = true,
    transformations = { context: Context ->
        val resolvedColor =
            DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundOnColor).resolve(context)
        setTint(resolvedColor)
    }
)

internal fun Module.retailDashboardModule(block: DashboardDependenciesScope.() -> Unit) {
    val dependencies = DashboardDependenciesScope().apply(block)

    single {
        DashboardApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/dashboard"),
            provider = get(),
            backbase = get()
        )
    }

    single {
        UserManagementApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/user-manager"),
            provider = get(),
            backbase = get()
        )
    }

    scope<DashboardJourneyScope> {
        scoped<DashboardJourneyConfiguration>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.journeyConfiguration
        )
        scoped<DashboardRouting>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardRouter
        )
        scoped<DashboardUseCase>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardUseCase
        )
        scoped<DashboardBannerUseCase>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardBannerUseCase
        )
        scoped<DashboardScreenNavigateUpAction>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardScreenNavigateUpAction
        )
        scoped<UserManagementUseCase>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.userManagementUseCase
        )

        scoped<QuickActionItemNavigationAction>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            QuickActionItemNavigationActionImpl(get())
        }
        scoped<EditDashboardIntroScreenNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) { EditDashboardIntroScreenNavigationImpl(appRouting = get(),DASHBOARD_JOURNEY_SCOPE_INSTANCE) }

        scoped<EditDashboardNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) { EditDashboardNavigationImpl(DASHBOARD_JOURNEY_SCOPE_INSTANCE,get()) }

        scoped<ReorderTilesNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) { ReorderTileNavigationImpl(get(),DASHBOARD_JOURNEY_SCOPE_INSTANCE) }

        scoped<QuickActionReorderScreenNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) { QuickActionReorderScreenNavigationImpl() }
    }

}

internal fun Module.dashboardAccountsAndTransactionsModule(
    qualifiers: List<String>,
    block: DashboardAccountsAndTransactionsDependenciesScope.() -> Unit,
) {
    val dependencies = DashboardAccountsAndTransactionsDependenciesScope().apply(block)
    scope<AccountsAndTransactionsJourneyScope> {
        qualifiers.forEach { qualifier ->
            scoped(
                definition = dependencies.arrangementViewsUseCase,
                qualifier = AccountsAndTransactionsInstanceId.Custom(qualifier)
            )
            scoped(
                definition = dependencies.journeyConfiguration,
                qualifier = AccountsAndTransactionsInstanceId.Custom(qualifier)
            )
            factory(
                definition = dependencies.statementHeaderButtonAction,
                qualifier = AccountsAndTransactionsInstanceId.Custom(qualifier)
            )
        }
    }
    scope<AccountStatementsJourneyScope> {
        qualifiers.forEach { qualifier ->
            factory(
                definition = dependencies.accountStatementsRouter,
                qualifier = AccountsAndTransactionsInstanceId.Custom(qualifier)
            )
        }
    }
}

private fun Scope.parentChildDashboardConfig(
    allowedFeatures: Set<UserEntitlementFeature>,
    dashboardTileList: MutableList<DashboardTile>?,
): DashboardJourneyConfiguration {
    val userRepository = getKoin().get<UserRepository>()
    return DashboardJourneyConfiguration {


        tileDefinitions = filteredTileDefinitions(
            allowedFeatures,
            dashboardTileList,
            defaultMainTileDefinitions(allowedFeatures, get<BannersConfiguration>())
        )
        listScreenConfiguration = DashboardListScreenConfiguration {
            toolbarTitle =
                DeferredText.Constant(userRepository.getUserInfo().serviceAgreementName.toString())
            showToolBar = DeferredBoolean.Constant(true)
            showNavigationIcon = true
            backgroundColor =
                DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundPage)
            menuItem = DashboardMenuItem {
                icon = DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_person)
                title = DeferredText.Resource(R.string.usApp_mainMenu_dashboard_child_profile)
                action = { navController ->

                    CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate).launch {

                        val legalEntityId = targetLegalEntityIdentifier()


                        getOrNull<UserManagementUseCase>()
                            ?.getUserManagerData(legalEntityId ?: "") { userId ->
                                loadKoinModules(module {
                                    scope<UserProfileJourneyScope> {
                                        scoped {
                                            UserProfileEntitlementData(isUserProfileOtherUser = true)
                                        }

                                        userId?.let { id ->
                                            scoped {
                                                UserManagerOtherProfileUseCase(get(), id)
                                            } bind UserProfileUseCase::class
                                        }
                                    }
                                })
                            }

                        navController.navigate(R.id.action_dashboard_to_userProfileJourney)
                    }
                }
            }
        }
        enableEditActionTile = DeferredBoolean.Constant(true)
        editDashboardConfiguration = EditDashboardConfiguration {
            instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
            reorderTilesConfiguration = ReorderTilesConfiguration {
                updateButtonText =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_editDashboard_reorder_button)
            }
        }
        alertViewConfiguration = AlertViewConfiguration {
            instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
        }
    }
}

private fun Scope.mainDashboardConfig(
    allowedFeatures: Set<UserEntitlementFeature>,
    dashboardTileList: MutableList<DashboardTile>?,
): DashboardJourneyConfiguration {
    return DashboardJourneyConfiguration {
        tileDefinitions = filteredTileDefinitions(
            allowedFeatures,
            dashboardTileList,
            defaultMainTileDefinitions(allowedFeatures, get<BannersConfiguration>())
        )
        listScreenConfiguration = DashboardListScreenConfiguration {
            toolbarBackgroundColorStaticState =
                DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundPage)
            toolbarBackgroundColorCollapsedState =
                DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundPage)
            toolbarTitleTextColor =
                DeferredColor.Attribute(DesignSystemR.attr.colorForegroundDefault)
            showToolBar = DeferredBoolean.Constant(false)
            backgroundColor =
                DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundPage)
        }
        enableEditActionTile = DeferredBoolean.Constant(true)
        editDashboardConfiguration = EditDashboardConfiguration {
            instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
            reorderTilesConfiguration = ReorderTilesConfiguration {
                updateButtonText =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_editDashboard_reorder_button)
            }
        }
        alertViewConfiguration = AlertViewConfiguration {
            instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
        }
    }
}

internal fun retailDashboardModule(
    allowedFeatures: Set<UserEntitlementFeature>,
    dashboardTileList: MutableList<DashboardTile>?,
): Module = module {
    retailDashboardModule {
        journeyConfiguration = {
            if (isAdultInHouseholdContext())
                parentChildDashboardConfig(allowedFeatures, dashboardTileList)
            else
                mainDashboardConfig(allowedFeatures, dashboardTileList)
        }
        dashboardRouter = {
            DashboardRouter()
        }
        dashboardUseCase = {
            DashboardUseCaseImpl(
                dashboardApi = get(),
            )
        }
        dashboardBannerUseCase = {
            DashboardBannerUseCaseImpl(
                selectBannerApi = get<SelectBannerApi>(),
                bannerUseCaseParams = BannerUseCaseParams {
                    appName = "backbase-wc3:mobile-android:0"
                    screenName = "index"
                    campaignSpaceName = "bb-campaign-space-android-0"
                    campaignSpaceDimensions = "300x250"
                },
                engagementMetricsApi = get<EngagementMetricsApi>()
            )
        }
        dashboardScreenNavigateUpAction = {
            DashboardScreenNavigateUpActionImpl(get())
        }

        userManagementUseCase = {
            UserManagementUseCase(get())
        }
    }

    dashboardAccountsAndTransactionsModule(
        listOf(
            ACCOUNTS_TILE,
            TOTAL_BALANCE_TILE,
            TRANSACTIONS_TILE,
            TRANSACTIONS_TILE_TO_DETAIL,
            ACCOUNTS_TILE_TO_TRANSACTIONS,
            ACCOUNTS_TILE_SHOW_ALL
        )
    ) {
        arrangementViewsUseCase = {
            ArrangementViewsUseCaseImpl(get<ArrangementViewsApi>())
        }
        journeyConfiguration = {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration
        }
        statementHeaderButtonAction = {
            DashboardTransactionsScreenAccountSelectedNavigationActionImpl(get())
        }
        accountStatementsRouter = {
            RetailAccountStatementsRouter(get())
        }
    }

    factory<AccountsScreenAccountSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE)
    ) {
        AccountsScreenAccountSelectedNavigationActionImpl(
            appRouter = get(),
            instanceId = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )
    }
    factory<TransactionsScreenTransactionSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE)
    ) {
        TransactionSelectedNavigationActionImpl(
            get(),
            AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE_TO_DETAIL)
        )
    }
    factory<TransactionDetailsOnExit>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE_TO_DETAIL)
    ) {
        TransactionDetailsOnExitImpl(get())
    }
    factory<AccountDetailsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    ) { params ->
        AccountDetailsScreenNavigateUpActionImpl(params.component1())
    }
    factory<TransactionsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    ) {
        TransactionsScreenNavigateUpActionImpl(get<AppRouting>().getNavController())
    }
    factory<AccountsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { AccountsScreenNavigateUpActionImpl(get()) }

    factory<AccountsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(BANNERS_CAROUSEL_ACCOUNTS)
    ) { AccountsScreenNavigateUpActionImpl(get()) }

    factory<TransactionsScreenProductSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { params -> TransactionsScreenProductSelectedNavigationActionImpl(params.component1()) }

    scope<AccountsAndTransactionsJourneyScope> {
        factory(
            definition = {
                DashboardTransactionsScreenAccountSelectedNavigationActionImpl(get())
            },
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
        )
        factory(
            definition = {
                DashboardTransactionsScreenAccountSelectedNavigationActionImpl(get())
            },
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )

        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
                    accountsScreenHomeUpIcon = accountsUpHomeIcon
                    currentAccountRowItemProvider =
                        CurrentAccountRowItemProviderImpl(this.currentAccountRowItemProvider)
                    creditCardRowItemProvider =
                        CreditCardRowItemProviderImpl(this.creditCardRowItemProvider)
                    loansRowItemProvider = LoansRowItemProviderImpl(this.loansRowItemProvider)
                    termDepositRowItemProvider =
                        TermDepositsRowItemProviderImpl(this.termDepositRowItemProvider)
                    savingsAccountRowItemProvider =
                        SavingsAccountRowItemProviderImpl(this.savingsAccountRowItemProvider)
                    debitCardRowItemProvider =
                        DebitCardRowItemProviderImpl(this.debitCardRowItemProvider)
                    investmentsAccountRowItemProvider =
                        InvestmentAccountRowItemProviderImpl(this.investmentsAccountRowItemProvider)
                    uiDataMapper = AccountsUiDataMapper {
                        arrangementViewUiDataMapper = ArrangementViewUiDataMapper {
                            arrangementViewToProductSummary =
                                DefaultDashboardArrangementViewToProductSummaryMapper()
                        }
                    }
                }
            }
        }

        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
                    accountsScreenHomeUpIcon = accountsUpHomeIcon
                    disableJourneyScreenAppBar = false
                }
            }
        }

        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(BANNERS_CAROUSEL_ACCOUNTS)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
                    disableJourneyScreenAppBar = false
                    accountsScreenHomeUpIcon = accountsFromInternalRoutingUpHomeIcon
                }
            }
        }

        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
                    accountsScreenHomeUpIcon = accountsUpHomeIcon
                }
            }
        }
    }
}

/**
 * A scope class used to define dependencies for the Dashboard module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the Dashboard feature.
 */
internal class DashboardDependenciesScope internal constructor() {
    /**
     * The definition for the [DashboardJourneyConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<DashboardJourneyConfiguration>

    /**
     * The definition for the [DashboardRouting] to be used within the scope.
     */
    lateinit var dashboardRouter: Definition<DashboardRouting>

    /**
     * The definition for the [DashboardUseCase] to be used within the scope.
     */
    lateinit var dashboardUseCase: Definition<DashboardUseCase>

    /**
     * The definition for the [DashboardBannerUseCase] to be used within the scope.
     */
    lateinit var dashboardBannerUseCase: Definition<DashboardBannerUseCase>

    /**
     * A navigation up action from the [DashboardListScreen].
     */
    lateinit var dashboardScreenNavigateUpAction: Definition<DashboardScreenNavigateUpAction>

    lateinit var userManagementUseCase: Definition<UserManagementUseCase>
}

/**
 * A scope class used to define dependencies for the Dashboard module to setup the A&T and A&S dependencies.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the A&T and A&S journeys inside the Dashboard feature.
 */
internal class DashboardAccountsAndTransactionsDependenciesScope internal constructor() {
    /**
     * The definition for the [AccountsAndTransactionsConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<AccountsAndTransactionsConfiguration>

    /**
     * The definition for the [ArrangementViewsUseCase] to be used within the scope.
     */
    lateinit var arrangementViewsUseCase: Definition<ArrangementViewsUseCase>

    /**
     * A navigation action from the statements header button of the transactions screen.
     */
    lateinit var statementHeaderButtonAction: Definition<TransactionsScreenAccountSelectedNavigationAction>

    /**
     * The exit router for the [AccountStatementsJourney].
     */
    lateinit var accountStatementsRouter: Definition<AccountStatementsRouter>

}
