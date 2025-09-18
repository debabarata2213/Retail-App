package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import android.app.Application
import androidx.navigation.NavController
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
import com.backbase.android.clients.transactionsapiv3.api.TransactionClientApi
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyScope
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.ExternalAccountAggregationUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.FinancialInstitutionsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.ArrangementViewsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.ArrangementsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountType
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenSearchNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenShowFavoritesNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.account_search.view.AccountsSearchNavigationUp
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.loans.LoanDetailsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsNavigationUp
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.ManageAccountEditAccountsNavigationActions
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.entitlements.AccountAliasFunction
import com.backbase.android.retail.journey.accounts_and_transactions.entitlements.EntitlementsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.favourite.FavoriteNavigationUp
import com.backbase.android.retail.journey.accounts_and_transactions.favourite.config.FavoriteScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ArrangementViewsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ArrangementsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_arrangements_client_2.ProductSummaryUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_loans_client_1.LoanDetailsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.gen_transaction_client_2.TransactionsUseCaseImpl
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenNavigateUpAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.details.TransactionDetailsScreenConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtons
import com.backbase.android.retail.journey.gen_external_account_aggregation_client.ExternalAccountAggregationUseCaseImpl
import com.backbase.android.retail.journey.gen_financial_institutions_1_use_case.FinancialInstitutionsUseCaseImpl
import com.backbase.android.retail.journey.gen_financial_institutions_1_use_case.UrlDrawableProvider
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.engagementchannels.gen_2_engagements_client_1_banners_usecase.GetBannerRequest
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.CreditCardRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.CurrentAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.DebitCardRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.InvestmentAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.LoansRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.SavingsAccountRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.provider.TermDepositsRowItemProviderImpl
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TO_TRANSACTIONS_NEO
import com.backbase.modelbank.businessbankingapp.journey.engagement.EngagementAccountsBannerUseCase
import com.bumptech.glide.Glide
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.core.scope.Scope
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI
import java.util.Locale


internal fun Module.accountsAndTransactionsModule(block: BusinessAccountsAndTransactionsModuleScope.() -> Unit) {
    val dependencies = BusinessAccountsAndTransactionsModuleScope().apply(block)

    scope<AccountsAndTransactionsJourneyScope> {
        scoped(definition = dependencies.accountAndTransactionJourneyConfig)
        defineRouters(dependencies = dependencies)
        defineApis()
        defineUseCases(dependencies)
    }
}

class BusinessAccountsAndTransactionsModuleScope internal constructor() {

    /**
     * This provides necessary configuration for accounts and transactions
     */
    lateinit var accountAndTransactionJourneyConfig: Definition<AccountsAndTransactionsConfiguration>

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
     * A navigation action from the statements header button of the transactions screen.
     */
    lateinit var statementHeaderButtonAction: Definition<TransactionsScreenAccountSelectedNavigationAction>
}


internal fun accountsAndTransactionsModule(allowedFeatures: Set<UserEntitlementFeature>): Module =
    module {
        val allowStatements = allowedFeatures.contains(DefaultsUserEntitlementFeature.STATEMENTS)
        accountsAndTransactionsModule {
            accountAndTransactionJourneyConfig = {
                AccountsAndTransactionsConfiguration {
                    disableJourneyScreenAppBar = true
                    enableFavoriteAccountFeature = true
                    accountsScreen = AccountsScreenConfiguration {
                        displayedAccounts = displayedAccounts.plus(
                            listOf(
                                AccountType.Loan,
                                AccountType.TermDeposit,
                                AccountType.InvestmentAccount,
                                AccountType.DebitCard
                            )
                        ).distinct()
                        useLoanDetailsUseCase = true
                        enableAccountSearchFeature = true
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
                    }
                    favoriteScreen = FavoriteScreenConfiguration {}
                    transactions = TransactionsConfiguration {
                        isLoanPaymentActionsFeatureEnabled = true
                        isTransactionsExportEnabled = true
                        transactionDetailsScreen = TransactionDetailsScreenConfiguration {
                            isArrangementByIdCallEnabled = true
                            showCheckImage = DeferredBoolean.Constant(true)
                        }
                        quickActionButtons = QuickActionButtons {
                            isStatementHidden = !allowStatements
                        }
                        isPartitioningEnabled = true
                    }
                    editAccountsScreen = EditAccountsScreenConfiguration {}
                    entitlementsConfiguration = EntitlementsConfiguration {
                        accountAliasFunctionName = AccountAliasFunction.ACCOUNT_ALIAS
                    }
                }
            }

            accountsUseCase = {
                ProductSummaryUseCaseImpl(
                    productSummaryClient = get<ProductSummaryApi>()
                )
            }

            arrangementViewsUseCase = {
                ArrangementViewsUseCaseImpl(get<ArrangementViewsApi>())
            }

            arrangementsUseCase = {
                ArrangementsUseCaseImpl(
                    client = get<ArrangementsApi>()
                )
            }

            accountsBannerUseCase = {
                EngagementAccountsBannerUseCase(
                    request = GetBannerRequest {
                        appName = "backbase-business-android:backbase-business-android:0"
                        screenName = "index"
                        campaignSpaceName = "bb-business-android-banner-at-0"
                        campaignSpaceDimensions = "300x250"
                        appLocale = Locale.getDefault()
                    },
                    get()
                )
            }

            transactionsUseCase = {
                TransactionsUseCaseImpl(
                    client = get<TransactionClientApi>()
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

            statementHeaderButtonAction = {
                TransactionsScreenAccountSelectedNavigationActionImpl(accountsTabNavController())
            }
        }
    }

private fun ScopeDSL.defineRouters(dependencies: BusinessAccountsAndTransactionsModuleScope) {

    factory<AccountsScreenSearchNavigationAction?> {
        AccountsScreenSearchNavigationActionImpl(accountsTabNavController())
    }
    factory<AccountsSearchNavigationUp> {
        BusinessAccountsSearchNavigationUp(accountsTabNavController())
    }
    factory<AccountsScreenAccountSelectedNavigationAction> {
        AccountsScreenAccountSelectedNavigationActionImpl(accountsTabNavController())
    }
    factory<TransactionsScreenNavigateUpAction> { params ->
        val journeyNavController: NavController = params.component1()
        val crossContainerFragmentAction =
            TransactionsScreenNavigateUpActionImpl(accountsTabNavController())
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
    factory<TransactionsScreenNavigateUpAction>(
        AccountsAndTransactionsInstanceId.Custom(
            ACCOUNTS_TO_TRANSACTIONS_NEO
        )
    ) {
        TransactionsScreenNavigateUpActionImpl(it[0])
    }
    factory<AccountsScreenShowFavoritesNavigationAction> {
        AccountsScreenShowFavoritesNavigationActionImpl(accountsTabNavController())
    }
    factory<FavoriteNavigationUp> {
        FavoriteNavigationUpImpl(accountsTabNavController())
    }
    factory<ManageAccountEditAccountsNavigationActions> {
        ManageAccountEditAccountsNavigationActionsImpl(accountsTabNavController())
    }
    factory<EditAccountsNavigationUp> {
        EditAccountsNavigationUpImpl(accountsTabNavController())
    }
    factory(definition = dependencies.statementHeaderButtonAction)
}

private fun Scope.accountsTabNavController() = get<NavController> {
    parametersOf(0)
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


private fun ScopeDSL.defineUseCases(dependencies: BusinessAccountsAndTransactionsModuleScope) {
    scoped(definition = dependencies.accountsUseCase)
    scoped(definition = dependencies.accountsBannerUseCase)
    scoped(definition = dependencies.arrangementsUseCase)
    scoped(definition = dependencies.arrangementViewsUseCase)
    scoped(definition = dependencies.transactionsUseCase)
    scoped(definition = dependencies.financialInstitutionsUseCase)
    scoped(definition = dependencies.loanDetailsUseCase)
    scoped(definition = dependencies.externalAccountAggregationUseCase)
}
