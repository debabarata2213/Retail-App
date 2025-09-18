package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.accountstatementsapiv2.api.AccountStatementApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementViewsApi
import com.backbase.android.clients.dashboardapiv1.api.DashboardApi
import com.backbase.android.client.gen2.engagementclient1.api.EngagementMetricsApi
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApi
import com.backbase.android.journey.dashboard.alertview.config.AlertViewConfiguration
import com.backbase.android.journey.dashboard.bannertile.usecase.BannerUseCaseParams
import com.backbase.android.journey.dashboard.bannertile.usecase.DashboardBannerUseCase
import com.backbase.android.journey.dashboard.bannertile.usecase.DashboardBannerUseCaseImpl
import com.backbase.android.journey.dashboard.config.DashboardJourneyConfiguration
import com.backbase.android.journey.dashboard.config.DashboardListScreenConfiguration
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
import com.backbase.android.journey.dashboard.quickactions.router.QuickActionItemNavigationAction
import com.backbase.android.journey.dashboard.usecase.DashboardUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyScope
import com.backbase.android.retail.journey.accounts_and_transactions.account_details.AccountDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionDetailsOnExit
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenProductSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenTransactionSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourneyScope
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter
import com.backbase.android.retail.journey.accountstatements.AccountStatementsUseCase
import com.backbase.android.retail.journey.accountstatements.gen_accountstatements_client_2.AccountStatementsUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToCardDetailsAction
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToOrderNewCardAction
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.banners.data_provider.BannersDataProvider
import com.backbase.engagementchannels.banners.dto.data_provider.DefaultBannerCarouselDataProviderImpl
import com.backbase.engagementchannels.gen_2_engagement_client_1_creatives_usecase.Gen2EngagementClient1CreativesUseCaseImpl
import com.backbase.engagementchannels.gen_2_metric_client_1_interactions_usecase.Gen2MetricClient1InteractionsUseCaseImpl
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.account_statements.BusinessAccountStatementsRouter
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.CreditCardRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.CurrentAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.DebitCardRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.DefaultDashboardArrangementViewToProductSummaryMapper
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.InvestmentAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.LoansRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.SavingsAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.TermDepositsRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_SHOW_ALL
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOTAL_BALANCE_TILE
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE_DETAIL
import com.backbase.modelbank.businessbankingapp.journey.dashboard.TileDefinitions.getTileDefinitions
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

// Note: If the DashboardInstanceId is default the scope instance should be null.
val dashboardInstanceId: DashboardInstanceId = DashboardInstanceId.Default

val DASHBOARD_JOURNEY_SCOPE_INSTANCE: DashboardInstanceId? =
    when (val dashboardInstanceId = dashboardInstanceId) {
        DashboardInstanceId.Default -> null
        else -> dashboardInstanceId
    }

internal fun Module.dashboardModule(block: BusinessDashboardDependenciesScope.() -> Unit) {
    val dependencies = BusinessDashboardDependenciesScope().apply(block)
    scope<DashboardJourneyScope> {
        scoped<DashboardJourneyConfiguration>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardJourneyConfiguration
        )

        scoped<DashboardUseCase>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardUseCase
        )

        scoped<DashboardBannerUseCase>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.dashboardBannerUseCase
        )
        scoped<DashboardRouting>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) { DashboardRouter() }

        scoped<EditDashboardIntroScreenNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            EditDashboardIntroScreenNavigationImpl(DASHBOARD_JOURNEY_SCOPE_INSTANCE)
        }

        scoped<EditDashboardNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            EditDashboardNavigationImpl(get(), DASHBOARD_JOURNEY_SCOPE_INSTANCE)
        }

        scoped<ReorderTilesNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            ReorderTileNavigationImpl(DASHBOARD_JOURNEY_SCOPE_INSTANCE)
        }

        scoped<QuickActionReorderScreenNavigation>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            QuickActionReorderScreenNavigationImpl()
        }

        scoped<QuickActionItemNavigationAction>(DASHBOARD_JOURNEY_SCOPE_INSTANCE) {
            QuickActionItemNavigationActionImpl(
                appRouting = get<DashboardRouting>(
                    DASHBOARD_JOURNEY_SCOPE_INSTANCE
                ).getNavController(), get()
            )
        }
        scoped<BannersDataProvider>(
            DASHBOARD_JOURNEY_SCOPE_INSTANCE,
            definition = dependencies.bannerDataProvider
        )

    }

    factory<CardsTileToCardDetailsAction> {
        DashboardCardsTileToCardDetailsActionImpl(get())
    }

    factory<CardsTileToOrderNewCardAction> {
        DashboardCardsTileToOrderNewCardActionImpl(get())
    }

    factory(definition = dependencies.bannerDataProvider)

    factory<AccountsScreenAccountSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE)
    ) { parameters ->
        DashboardAccountsScreenAccountSelectedNavigationActionImpl(get())
    }
    factory<AccountsScreenAccountSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { parameters ->
        DashboardAccountsViewAllScreenAccountSelectedNavigationActionImpl(parameters)
    }
    factory<TransactionsScreenTransactionSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE)
    ) { parameters ->
        DashboardTransactionSelectedNavigationActionImpl(get())
    }
    factory<TransactionDetailsOnExit>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE_DETAIL)
    ) {
        DashboardTransactionDetailsOnExitImpl(get<AppRouting>().getNavController())
    }
    factory<AccountDetailsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    ) { params ->
        DashboardAccountDetailsScreenNavigateUpActionImpl(params.component1())
    }
    factory<AccountDetailsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { params ->
        DashboardAccountDetailsScreenNavigateUpActionImpl(params.component1())
    }
    factory<TransactionsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
    ) { params ->
        DashboardTransactionsScreenNavigateUpActionImpl(get<AppRouting>().getNavController())
    }
    factory<AccountsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE)
    ) {
        DashboardAccountsScreenNavigateUpActionImpl(get())
    }
    factory<AccountsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) {
        DashboardAccountsScreenNavigateUpActionImpl(get())
    }
    factory<TransactionsScreenNavigateUpAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { params ->
        DashboardTransactionsScreenNavigateUpActionImpl(get<AppRouting>().getNavController())
    }
    factory<TransactionsScreenProductSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { params ->
        DashboardTransactionsScreenProductSelectedNavigationActionImpl(params.component1())
    }
    factory<TransactionsScreenAccountSelectedNavigationAction>(
        qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
    ) { _ ->
        DashboardTransactionsScreenAccountSelectedNavigationActionImpl(get())
    }

    single {
        ArrangementViewsApi(
            context = androidContext(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/arrangement-manager"),
        )
    }


    scope<AccountsAndTransactionsJourneyScope> {
        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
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
                    this.uiDataMapper = this.uiDataMapper.buildUpon {
                        this.arrangementViewUiDataMapper =
                            this.arrangementViewUiDataMapper.buildUpon {
                                this.arrangementViewToProductSummary =
                                    DefaultDashboardArrangementViewToProductSummaryMapper
                            }
                    }
                }
                editAccountsScreen = EditAccountsScreenConfiguration {}
            }
        }
        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableFavoriteAccountFeature = true
                    disableJourneyScreenAppBar = false
                }
            }
        }
        factory(
            definition = dependencies.statementHeaderButtonAction,
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL)
        )

        scoped(qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration.buildUpon {
                accountsScreen = accountsScreen?.buildUpon {
                    enableBannerMetrics = false
                }
            }
        }
        factory(
            definition = dependencies.statementHeaderButtonAction,
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )

        scoped(
            qualifier = AccountsAndTransactionsInstanceId.Custom(TOTAL_BALANCE_TILE)
        ) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration
        }

        scoped(
            qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE_DETAIL)
        ) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration
        }

        scoped(
            qualifier = AccountsAndTransactionsInstanceId.Custom(TRANSACTIONS_TILE)
        ) {
            val defaultATConfiguration = get<AccountsAndTransactionsConfiguration>()
            defaultATConfiguration
        }
    }

    scope<AccountStatementsJourneyScope> {
        factory(
            definition = dependencies.accountStatementsRouter,
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )
        scoped<AccountStatementsUseCase>(
            qualifier = AccountsAndTransactionsInstanceId.Custom(
                ACCOUNTS_TILE_TO_TRANSACTIONS
            )
        ) {
            AccountStatementsUseCaseImpl(
                client = get<AccountStatementApi>()
            )
        }
    }

}

internal fun dashboardModule(): Module = module {
    dashboardModule {
        dashboardJourneyConfiguration = {
            dashboardJourneyConfiguration()
        }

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

        dashboardUseCase = {
            DashboardUseCaseImpl(
                dashboardApi = get(),
            )
        }

        dashboardBannerUseCase = {
            DashboardBannerUseCaseImpl(
                selectBannerApi = get<SelectBannerApi>(),
                bannerUseCaseParams = BannerUseCaseParams {
                    appName = "backbase-wc3-mobile:backbase-wc3-mobile:0"
                    screenName = "index"
                    campaignSpaceName = "bb-campaign-space-android-0"
                    campaignSpaceDimensions = "300x250"
                },
                engagementMetricsApi = get<EngagementMetricsApi>()
            )
        }

        statementHeaderButtonAction = {
            DashboardTransactionsScreenAccountSelectedNavigationActionImpl(get())
        }

        accountStatementsRouter = {
            BusinessAccountStatementsRouter(
                navController = get<AppRouting>().getNavController()
            )
        }

        accountStatementsUseCase = {
            AccountStatementsUseCaseImpl(
                client = get<AccountStatementApi>()
            )
        }

        bannerDataProvider = {
            DefaultBannerCarouselDataProviderImpl {
                // Uncomment this if we need to fetch the banner response from the Engagement Banner API.
                creativesUseCase = Gen2EngagementClient1CreativesUseCaseImpl(creativesApi = get())

                //Metric usecase
                metricInteractionsUseCase =
                    Gen2MetricClient1InteractionsUseCaseImpl(interactionApi = get())

                // Uncomment this if we need to fetch the banner response from the content-card Banner API.
//                creativesUseCase = ContentCardClient1CreativesUseCaseImpl(creativesApi = get())
            }
        }
    }
}


fun dashboardJourneyConfiguration() = DashboardJourneyConfiguration {
    tileDefinitions = getTileDefinitions(BannerType.CAROUSEL)
    listScreenConfiguration = DashboardListScreenConfiguration {
        showToolBar = DeferredBoolean.Constant(false)
    }
    editDashboardConfiguration = EditDashboardConfiguration {
        instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
        reorderTilesConfiguration = ReorderTilesConfiguration {
            updateButtonText = DeferredText.Resource(R.string.bb_dashboard_reorder_screen_button)
        }
    }
    alertViewConfiguration = AlertViewConfiguration {
        instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
    }

}

internal class BusinessDashboardDependenciesScope {

    /**
     * The definition for the [DashboardJourneyConfiguration] to be used within the scope.
     */
    lateinit var dashboardJourneyConfiguration: Definition<DashboardJourneyConfiguration>

    /**
     * The definition for the [DashboardUseCase] to be used within the scope.
     */
    lateinit var dashboardUseCase: Definition<DashboardUseCase>

    /**
     * The definition for the [DashboardBannerUseCase] to be used within the scope.
     */
    lateinit var dashboardBannerUseCase: Definition<DashboardBannerUseCase>

    /**
     * A navigation action from the statements header button of the transactions screen.
     */
    lateinit var statementHeaderButtonAction: Definition<TransactionsScreenAccountSelectedNavigationAction>

    /**
     * The exit router for the [AccountStatementsJourney].
     */
    lateinit var accountStatementsRouter: Definition<AccountStatementsRouter>

    /**
     * The definition for the [AccountStatementsUseCase] to be used within the scope.
     */
    lateinit var accountStatementsUseCase: Definition<AccountStatementsUseCase>

    /**
     * The data provider for the carousel banners.
     */
    lateinit var bannerDataProvider: Definition<BannersDataProvider>

}