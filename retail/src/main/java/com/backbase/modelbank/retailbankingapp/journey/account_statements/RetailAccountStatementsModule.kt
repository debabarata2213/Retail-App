/*
 * Created by Backbase R&D B.V. on 13/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.account_statements

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.accountstatementsapiv2.api.AccountStatementApi
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenAccountStatementSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenFilterNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsInstanceId
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourneyScope
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter
import com.backbase.android.retail.journey.accountstatements.AccountStatementsUseCase
import com.backbase.android.retail.journey.accountstatements.configuration.AccountStatementsConfiguration
import com.backbase.android.retail.journey.accountstatements.filter.AccountStatementsFilterScreen
import com.backbase.android.retail.journey.accountstatements.filter.AccountsStatementsFilterOnExit
import com.backbase.android.retail.journey.accountstatements.gen_accountstatements_client_2.AccountStatementsUseCaseImpl
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreen
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreenConfiguration
import com.backbase.android.retail.journey.accountstatements.preview.AccountStatementPreviewScreen
import com.backbase.android.retail.journey.accountstatements.preview.AccountsStatementsPreviewOnExit
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.accountStatementsModule(block: RetailAccountStatementsDependenciesScope.() -> Unit) {
    val dependencies = RetailAccountStatementsDependenciesScope().apply(block)

    scope<AccountStatementsJourneyScope> {
        scoped {
            AccountStatementApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/account-statement"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(definition = dependencies.accountStatementsConfiguration)
        scoped(
            definition = dependencies.accountStatementsConfiguration,
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )
        scoped(
            definition = dependencies.accountStatementsConfigurationCustom,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        scoped(definition = dependencies.accountStatementsUseCase)
        scoped(
            definition = dependencies.accountStatementsUseCase,
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS)
        )
        scoped(
            definition = dependencies.accountStatementsUseCase,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )
        factory(definition = dependencies.accountStatementsRouter)
        factory(
            definition = dependencies.accountStatementListScreenFilterNavigationAction,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        factory(
            definition = dependencies.accountStatementListScreenAccountStatementSelectedNavigationAction,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        factory(
            definition = dependencies.accountsStatementsPreviewOnExit,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        factory(
            definition = dependencies.accountsStatementsFilterOnExit,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

    }
}

internal fun accountStatementsModule(): Module = module {
    accountStatementsModule {
        accountStatementsConfiguration = {
            AccountStatementsConfiguration {}
        }

        accountStatementsConfigurationCustom = {
            AccountStatementsConfiguration {
                listScreen = AccountStatementListScreenConfiguration {
                    disableJourneyScreenAppBar = true
                }
            }
        }
        accountStatementsUseCase = {
            AccountStatementsUseCaseImpl(
                client = get<AccountStatementApi>()
            )
        }
        accountStatementsRouter = {
            RetailAccountStatementsRouter(get())
        }

        accountStatementListScreenFilterNavigationAction = {
            RetailAccountStatementListScreenFilterNavigationAction(get())
        }

        accountStatementListScreenAccountStatementSelectedNavigationAction = {
            RetailAccountStatementListScreenAccountStatementSelectedNavigationAction(get())
        }


        accountsStatementsPreviewOnExit = {
            RetailAccountsStatementsPreviewOnExit(get())
        }

        accountsStatementsFilterOnExit = {
            RetailAccountsStatementsFilterOnExit(get())
        }
    }
}

internal val ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER: AccountStatementsInstanceId =
    AccountStatementsInstanceId.Custom("tabbed-header-instance")

internal class RetailAccountStatementsDependenciesScope {

    /**
     * The definition for the [AccountStatementsConfiguration] to be used within the scope.
     */
    lateinit var accountStatementsConfiguration: Definition<AccountStatementsConfiguration>

    /**
     * The definition for the [AccountStatementsConfiguration] with no app bar to be used within the scope.
     */
    lateinit var accountStatementsConfigurationCustom: Definition<AccountStatementsConfiguration>

    /**
     * The definition for the [AccountStatementsUseCase] to be used within the scope.
     */
    lateinit var accountStatementsUseCase: Definition<AccountStatementsUseCase>

    /**
     * The exit router for the [AccountStatementsJourney].
     */
    lateinit var accountStatementsRouter: Definition<AccountStatementsRouter>

    /**
     * The filter router for the [AccountStatementListScreen].
     */
    lateinit var accountStatementListScreenFilterNavigationAction: Definition<AccountStatementListScreenFilterNavigationAction>

    /**
     * The filter screen exit router for the [AccountStatementPreviewScreen].
     */
    lateinit var accountStatementListScreenAccountStatementSelectedNavigationAction: Definition<AccountStatementListScreenAccountStatementSelectedNavigationAction>

    /**
     * The filter screen exit router for the [AccountStatementsFilterScreen].
     */
    lateinit var accountsStatementsPreviewOnExit: Definition<AccountsStatementsPreviewOnExit>

    /**
     * The filter screen exit router for the [AccountStatementPreviewScreen].
     */
    lateinit var accountsStatementsFilterOnExit: Definition<AccountsStatementsFilterOnExit>
}
