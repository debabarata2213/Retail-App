/*
 * Created by Backbase R&D B.V. on 21/08/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import android.app.Application
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementViewsApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementsApi
import com.backbase.android.clients.externalaccountaggregatorapiv1.api.ExternalAccountAggregationClientApi
import com.backbase.android.clients.externalaccountaggregatorapiv1.api.ExternalAccountAggregationFlowClientApi
import com.backbase.android.clients.externalaccountaggregatorapiv1.api.ExternalAccountManagementClientApi
import com.backbase.android.clients.financialinstitutionmanagerapiv1.api.FinancialInstitutionManagerClientApi
import com.backbase.android.clients.loanapiv1.api.LoansApi
import com.backbase.android.clients.metricapiv1.api.InteractionApi
import com.backbase.android.clients.transactioncategorycollectorapiv2.api.CategoriesApi
import com.backbase.android.clients.transactionsapiv3.api.TransactionClientApi
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyScope
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsRouter
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.ExternalAccountAggregationUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.FinancialInstitutionsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.ArrangementViewsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.ArrangementsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountType
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenShowFavoritesNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsUiDataMapper
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.ToolbarMenuItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.loans.LoanDetailsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsNavigationUp
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.ManageAccountEditAccountsNavigationActions
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickNavAction
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerMetricUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.favourite.FavoriteNavigationUp
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ArrangementViewsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ArrangementsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ProductSummaryUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_loans_client_1.LoanDetailsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_transaction_category_client_2_use_case.TransactionCategoriesUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_transaction_client_2.TransactionsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionCategoriesUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.details.TransactionDetailsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonErrorAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtons
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourney
import com.backbase.android.retail.journey.gen_external_account_aggregation_client.ExternalAccountAggregationUseCaseImpl
import com.backbase.android.retail.journey.gen_financial_institutions_1_use_case.FinancialInstitutionsUseCaseImpl
import com.backbase.android.retail.journey.gen_financial_institutions_1_use_case.UrlDrawableProvider
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.gen_2_engagements_client_1_banners_usecase.GetBannerRequest
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.engagement.EngagementAccountsBannerUseCase
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.providers.AccountsAllQuickActionButtonConfigurationsProviderImpl
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.DirectDepositSwitchQuickNavAction
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.FromLoanPaymentPartyProvider
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.FromPaymentPartyProvider
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.LoansQabErrorAction
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.PaymentNavigationAction
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.ToLoanPaymentPartyProvider
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.ToPaymentPartyProvider
import com.backbase.modelbank.retailbankingapp.journey.creditscore.CreditScoreWidgetImpl
import com.backbase.modelbank.retailbankingapp.journey.households.isJuniorInHouseholdContext
import com.backbase.modelbank.retailbankingapp.pushnotifications.MetricsUseCaseImpl
import com.bumptech.glide.Glide
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.qualifier.StringQualifier
import org.koin.core.scope.Scope
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI
import java.util.Locale
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi as ProductSummaryApiV2
import com.backbase.android.retail.journey.accounts_and_transactions.R as AccountsAndTransactionsJourneyR

internal fun Module.accountsAndTransactionsModule(block: AccountsAndTransactionsDependenciesScope.() -> Unit) {
    val dependencies = AccountsAndTransactionsDependenciesScope().apply(block)

    scope<AccountsAndTransactionsJourneyScope> {
        scoped(definition = dependencies.journeyConfiguration)
        scoped(
            definition = dependencies.journeyConfiguration,
            qualifier = ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID
        )
        defineRouters(dependencies)
        defineApis()
        defineUseCases(dependencies)
    }
}

internal fun accountsAndTransactionsModule(
    allowedFeatures: Set<UserEntitlementFeature>
): Module =
    module {
        val allowDDS =
            allowedFeatures.contains(DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH)

        accountsAndTransactionsModule {
            journeyConfiguration = {
                defaultAccountsAndTransactionsConfiguration(allowedFeatures) {
                    if (allowDDS) {
                        this.accountsScreen = accountsScreen?.buildUpon {
                            uiDataMapper = AccountsUiDataMapper {
                                buttonGroupProvider =
                                    AccountsAllQuickActionButtonConfigurationsProviderImpl(
                                        get<AccountsQuickNavAction>()
                                    )
                            }
                        }
                    }
                }
            }
            accountsBannerUseCase = {
                EngagementAccountsBannerUseCase(
                    request = GetBannerRequest {
                        appName = "backbase-retail-android:backbase-retail-android:0"
                        screenName = "index"
                        campaignSpaceName = "bb-retail-android-banner-at-0"
                        campaignSpaceDimensions = "300x250"
                        appLocale = Locale.getDefault()
                    },
                    get(),
                    get()
                )
            }
            accountsUseCase = {
                ProductSummaryUseCaseImpl(
                    productSummaryClient = get<ProductSummaryApi>()
                )
            }
            arrangementsUseCase = {
                ArrangementsUseCaseImpl(
                    client = get<ArrangementsApi>()
                )
            }
            arrangementViewsUseCase = {
                ArrangementViewsUseCaseImpl(get<ArrangementViewsApi>())
            }
            transactionsUseCase = {
                TransactionsUseCaseImpl(
                    client = get<TransactionClientApi>()
                )
            }

            transactionCategoriesUseCase = {
                TransactionCategoriesUseCaseImpl(
                    client = get<CategoriesApi>()
                )
            }


            financialInstitutionsUseCase = {
                FinancialInstitutionsUseCaseImpl(
                    client = get<FinancialInstitutionManagerClientApi>(), // keep the explicit types, otherwise it's an ugly internal cast that may fail in case of a new constructor overload
                    urlDrawableProvider = getOrNull<UrlDrawableProvider>()
                        ?: UrlDrawableProvider {
                            Glide.with(get<Application>().applicationContext).load(it).submit()
                                .get()
                        },
                )
            }
            loanDetailsUseCase = {
                LoanDetailsUseCaseImpl(
                    loansApi = get<LoansApi>()
                )
            }
            externalAccountAggregationUseCase = {
                ExternalAccountAggregationUseCaseImpl(
                    client = get<ExternalAccountAggregationClientApi>(),
                    aggregationFlowClient = get<ExternalAccountAggregationFlowClientApi>(),
                    managementClient = get<ExternalAccountManagementClientApi>(),
                )
            }
            accountsBannerMetricUseCase = {
                MetricsUseCaseImpl(
                    interactionApi = get<InteractionApi>()
                )
            }
            accountsAndTransactionsRouter = {
                AccountsAndTransactionsRouterImpl(get<AppRouting>())
            }
            qabPaymentAction = {
                PaymentNavigationAction(
                    appRouter = get(),
                    paymentAction = R.id.action_global_paymentJourney_pay,
                    paymentArgsProvider = ToPaymentPartyProvider
                )
            }
            qabCashAdvanceAction = {
                PaymentNavigationAction(
                    appRouter = get(),
                    paymentAction = R.id.action_global_paymentJourney_cashAdvance,
                    paymentArgsProvider = FromPaymentPartyProvider
                )
            }
            qabTransferAction = if (allowedFeatures.contains(DefaultsUserEntitlementFeature.FAMILY_TRANSFER)
                || allowedFeatures.contains(DefaultsUserEntitlementFeature.MAKE_TRANSFER)
            ) {
                if (!isJuniorInHouseholdContext()) {
                    {
                        PaymentNavigationAction(
                            appRouter = get(),
                            paymentAction = R.id.action_global_paymentJourney_transfer,
                            paymentArgsProvider = FromPaymentPartyProvider
                        )
                    }
                } else {
                    null /* don't show `Transfer` button for a family banking junior user */
                }
            } else null
            qabPayLoanAction = {
                PaymentNavigationAction(
                    appRouter = get(),
                    paymentAction = R.id.action_global_paymentJourney_payLoan,
                    paymentArgsProvider = ToLoanPaymentPartyProvider
                )
            }
            qabLoanAdvanceAction = {
                PaymentNavigationAction(
                    appRouter = get(),
                    paymentAction = R.id.action_global_paymentJourney_payLoanAdvance,
                    paymentArgsProvider = FromLoanPaymentPartyProvider
                )
            }
            qabPayLoanErrorAction = {
                LoansQabErrorAction
            }
            qabLoanAdvanceErrorAction = {
                LoansQabErrorAction
            }
            statementHeaderButtonAction = {
                TransactionsScreenAccountSelectedNavigationActionImpl(get<AppRouting>())
            }
            accountsQuickNavAction = {
                DirectDepositSwitchQuickNavAction(get<AppRouting>())
            }
        }
    }

internal fun Scope.defaultAccountsAndTransactionsConfiguration(
    allowedFeatures: Set<UserEntitlementFeature>? = null,
    initializer: AccountsAndTransactionsConfiguration.Builder.() -> Unit = {}
): AccountsAndTransactionsConfiguration {
    val isExternalAccountEnabled =
        allowedFeatures?.contains(DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT) ?: false
    val showCreditScoreWidget =
        allowedFeatures?.contains(DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY) ?: false
    val allowStatements = allowedFeatures?.contains(DefaultsUserEntitlementFeature.STATEMENTS) ?: false

    return AccountsAndTransactionsConfiguration.Builder().apply {
        disableJourneyScreenAppBar = true
        enableAccountLinking = isExternalAccountEnabled
        accountsScreen = AccountsScreenConfiguration {
            setToolbarMenuItems(
                listOf(
                    ToolbarMenuItem {
                        id = AccountsAndTransactionsJourneyR.id.manageAccount
                        title =
                            DeferredText.Resource(R.string.accountsAndTransactions_accounts_toolbar_manageAccount_title)
                        icon =
                            DeferredDrawable.Resource(AccountsAndTransactionsJourneyR.drawable.accounts_transactions_journey_ic_manage_account)
                    },
                    ToolbarMenuItem {
                        id = R.id.notifications
                        title = DeferredText.Constant("Notifications")
                        icon =
                            DeferredDrawable.Attribute(com.backbase.engagementchannels.notifications.R.attr.iconNotifications)
                        showNotificationBadge = true
                    },
                )
            )

            isBannersEnabled = true
            enableFavoriteAccountFeature = true
            displayedAccounts = displayedAccounts.plus(AccountType.Loan)
            useLoanDetailsUseCase = true
            bottomViewProvider = if (showCreditScoreWidget) {
                CreditScoreWidgetImpl()
            } else {
                null
            }
            topBannersCarouselViewProvider = CarouselBannerAccountsViewProvider()
        }
        transactions = TransactionsConfiguration {
            isLoanPaymentActionsFeatureEnabled = true
            showPendingTransactionsOnTop = true
            isTransactionsExportEnabled = true
            transactionDetailsScreen = TransactionDetailsScreenConfiguration {
                this.isArrangementByIdCallEnabled = true
                showCheckImage = DeferredBoolean.Constant(true)
                enableChangeTransactionCategory = true
            }
            quickActionButtons = QuickActionButtons {
                payButtonAction =
                    getOrNull<QuickActionButtonNavigationAction>(qualifier = QuickActionQualifiers.PAY)
                transferButtonAction =
                    getOrNull<QuickActionButtonNavigationAction>(qualifier = QuickActionQualifiers.TRANSFER)
                cashAdvanceButtonAction =
                    getOrNull<QuickActionButtonNavigationAction>(qualifier = QuickActionQualifiers.CASH_ADVANCE)
                payLoanButtonAction =
                    getOrNull<QuickActionButtonNavigationAction>(qualifier = QuickActionQualifiers.PAY_LOAN)
                payLoanButtonErrorAction =
                    getOrNull<QuickActionButtonErrorAction>(qualifier = QuickActionQualifiers.PAY_LOAN)
                loanAdvanceButtonAction =
                    getOrNull<QuickActionButtonNavigationAction>(qualifier = QuickActionQualifiers.PAY_LOAN_ADVANCE)
                loanAdvanceButtonErrorAction =
                    getOrNull<QuickActionButtonErrorAction>(qualifier = QuickActionQualifiers.PAY_LOAN_ADVANCE)
                isStatementHidden = !allowStatements
            }
            isPartitioningEnabled = true
        }
    }.apply(initializer)
        .build()
}

/**
 * A scope class used to define dependencies for the AccountsAndTransactions module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the AccountsAndTransactions feature.
 */
internal class AccountsAndTransactionsDependenciesScope internal constructor() {

    /**
     * The definition for the [AccountsAndTransactionsConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<AccountsAndTransactionsConfiguration>

    /**
     * The definition for the [AccountsUseCase] to be used within the scope.
     */
    lateinit var accountsUseCase: Definition<AccountsUseCase>

    /**
     * The definition for the [AccountsBannerUseCase] to be used within the scope.
     */
    lateinit var accountsBannerUseCase: Definition<AccountsBannerUseCase>

    /**
     * The definition for the [ArrangementsUseCase] to be used within the scope.
     */
    lateinit var arrangementsUseCase: Definition<ArrangementsUseCase>

    /**
     * The definition for the [ArrangementViewsUseCase] to be used within the scope.
     */
    lateinit var arrangementViewsUseCase: Definition<ArrangementViewsUseCase>

    /**
     * The definition for the [TransactionsUseCase] to be used within the scope.
     */
    lateinit var transactionsUseCase: Definition<TransactionsUseCase>

    /**
     * The definition for the [TransactionCategoriesUseCase] to be used within the scope.
     */
    lateinit var transactionCategoriesUseCase: Definition<TransactionCategoriesUseCase>

    /**
     * The definition for the [FinancialInstitutionsUseCase] to be used within the scope.
     */
    lateinit var financialInstitutionsUseCase: Definition<FinancialInstitutionsUseCase>

    /**
     * The definition for the [LoanDetailsUseCase] to be used within the scope.
     */
    lateinit var loanDetailsUseCase: Definition<LoanDetailsUseCase>

    /**
     * The definition for the [ExternalAccountAggregationUseCase] to be used within the scope.
     */
    lateinit var externalAccountAggregationUseCase: Definition<ExternalAccountAggregationUseCase>

    /**
     * The definition for the [AccountsBannerMetricUseCase] to be used within the scope.
     */
    lateinit var accountsBannerMetricUseCase: Definition<AccountsBannerMetricUseCase>

    /**
     * The exit router definition of the [AccountsAndTransactionsJourney]
     */
    lateinit var accountsAndTransactionsRouter: Definition<AccountsAndTransactionsRouter>

    /**
     * The quick action definition for the payment action.
     */
    lateinit var qabPaymentAction: Definition<QuickActionButtonNavigationAction>

    /**
     * The quick action definition for the cash advance action.
     */
    lateinit var qabCashAdvanceAction: Definition<QuickActionButtonNavigationAction>

    /**
     * The quick action definition for the transfer action.
     */
    var qabTransferAction: Definition<QuickActionButtonNavigationAction>? = null

    /**
     * The quick action definition for the pay loan action.
     */
    lateinit var qabPayLoanAction: Definition<QuickActionButtonNavigationAction>

    /**
     * The quick action definition for the pay loan advance action.
     */
    lateinit var qabLoanAdvanceAction: Definition<QuickActionButtonNavigationAction>

    /**
     * The quick action definition for the pay loan action when loan information failed to load.
     */
    lateinit var qabPayLoanErrorAction: Definition<QuickActionButtonErrorAction>

    /**
     * The quick action definition for the loan advance action when loan information failed to load.
     */
    lateinit var qabLoanAdvanceErrorAction: Definition<QuickActionButtonErrorAction>

    /**
     * A navigation action from the statements header button of the transactions screen.
     */
    lateinit var statementHeaderButtonAction: Definition<TransactionsScreenAccountSelectedNavigationAction>

    /**
     * The definition for the [AccountsQuickNavAction] to be used for navigating to [DirectDepositSwitchJourney].
     */
    lateinit var accountsQuickNavAction: Definition<AccountsQuickNavAction>
}

internal object QuickActionQualifiers {
    val PAY = StringQualifier("pay")
    val CASH_ADVANCE = StringQualifier("cash_advance")
    val TRANSFER = StringQualifier("transfer")
    val PAY_LOAN = StringQualifier("pay_loan")
    val PAY_LOAN_ADVANCE = StringQualifier("pay_loan_advance")
}

internal val ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID: AccountsAndTransactionsInstanceId =
    AccountsAndTransactionsInstanceId.Custom("ootb-at-second-instance")

private fun ScopeDSL.defineRouters(dependencies: AccountsAndTransactionsDependenciesScope) {
    scoped(definition = dependencies.accountsAndTransactionsRouter)
    scoped(
        definition = dependencies.accountsAndTransactionsRouter,
        qualifier = ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID
    )
    scoped<AccountsScreenAccountSelectedNavigationAction> {
        AccountsScreenAccountSelectedNavigationActionImpl(get())
    }
    factory<TransactionsScreenNavigateUpAction> { params ->
        val journeyNavController: NavController = params.component1()
        val crossContainerFragmentAction =
            TransactionsScreenNavigateUpActionImpl(get<AppRouting>().getNavController())
        val inContainerFragmentAction = TransactionsScreenNavigateUpActionImpl(journeyNavController)
        object : TransactionsScreenNavigateUpAction {
            override fun navigate() {
                if (journeyNavController.previousBackStackEntry == null) {
                    crossContainerFragmentAction.navigate()
                } else {
                    inContainerFragmentAction.navigate()
                }
            }
        }
    }
    scoped<AccountsScreenShowFavoritesNavigationAction> {
        AccountsScreenShowFavoritesNavigationActionImpl(get<AppRouting>())
    }
    scoped<FavoriteNavigationUp> {
        FavoriteNavigationUpImpl(get<AppRouting>())
    }
    scoped<ManageAccountEditAccountsNavigationActions> {
        ManageAccountEditAccountsNavigationActionsImpl(get<AppRouting>())
    }
    scoped<EditAccountsNavigationUp> {
        EditAccountsNavigationUpImpl(get<AppRouting>())
    }
    factory(
        definition = dependencies.qabPaymentAction,
        qualifier = QuickActionQualifiers.PAY
    )
    factory(
        definition = dependencies.qabCashAdvanceAction,
        qualifier = QuickActionQualifiers.CASH_ADVANCE
    )
    dependencies.qabTransferAction?.let {
        factory(
            definition = it,
            qualifier = QuickActionQualifiers.TRANSFER
        )
    }
    factory(
        definition = dependencies.qabPayLoanAction,
        qualifier = QuickActionQualifiers.PAY_LOAN
    )
    factory(
        definition = dependencies.qabPayLoanErrorAction,
        qualifier = QuickActionQualifiers.PAY_LOAN
    )
    factory(
        definition = dependencies.qabLoanAdvanceAction,
        qualifier = QuickActionQualifiers.PAY_LOAN_ADVANCE
    )
    scoped(
        definition = dependencies.qabLoanAdvanceErrorAction,
        qualifier = QuickActionQualifiers.PAY_LOAN_ADVANCE
    )
    scoped(definition = dependencies.statementHeaderButtonAction)
    scoped(definition = dependencies.accountsQuickNavAction)
}

private fun ScopeDSL.defineApis() {
    scoped {
        TransactionClientApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/transaction-manager"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        CategoriesApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/transaction-category-collector"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        ProductSummaryApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = URI("${apiRoot()}/arrangement-manager"),
        )
    }

    scoped {
        ProductSummaryApiV2(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = URI("${apiRoot()}/arrangement-manager"),
        )
    }

    scoped {
        ArrangementsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = URI("${apiRoot()}/arrangement-manager"),
        )
    }

    scoped {
        FinancialInstitutionManagerClientApi(
            context = get<Application>(),
            moshi = get(), parser = get(),
            backbase = get(), provider = get(),
            serverUri = URI("${apiRoot()}/financial-institution-manager"),
        )
    }

    scoped {
        LoansApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/loan"),
        )
    }

    scoped {
        ExternalAccountAggregationClientApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/external-account-aggregator"),
        )
    }
    scoped {
        ExternalAccountAggregationFlowClientApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/external-account-aggregator"),
        )
    }
    scoped {
        ExternalAccountManagementClientApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/external-account-aggregator"),
        )
    }

    scoped {
        ArrangementViewsApi(
            context = androidContext(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            serverUri = URI("${apiRoot()}/arrangement-manager"),
        )
    }
}

private fun ScopeDSL.defineUseCases(dependencies: AccountsAndTransactionsDependenciesScope) {
    scoped(definition = dependencies.accountsUseCase)
    scoped(definition = dependencies.accountsBannerUseCase)
    scoped(definition = dependencies.arrangementsUseCase)
    scoped(definition = dependencies.arrangementViewsUseCase)
    scoped(definition = dependencies.transactionsUseCase)
    scoped(definition = dependencies.transactionCategoriesUseCase)
    scoped(definition = dependencies.financialInstitutionsUseCase)
    scoped(definition = dependencies.loanDetailsUseCase)
    scoped(definition = dependencies.externalAccountAggregationUseCase)
    scoped(definition = dependencies.accountsBannerMetricUseCase)
}
