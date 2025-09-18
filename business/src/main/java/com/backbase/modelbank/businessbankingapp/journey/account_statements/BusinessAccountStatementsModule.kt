package com.backbase.modelbank.businessbankingapp.journey.account_statements

import android.app.Application
import androidx.navigation.NavController
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.accountstatementsapiv2.api.AccountStatementApi
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenAccountStatementSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementListScreenFilterNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsInstanceId
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourneyScope
import com.backbase.android.retail.journey.accountstatements.AccountStatementsRouter
import com.backbase.android.retail.journey.accountstatements.AccountStatementsUseCase
import com.backbase.android.retail.journey.accountstatements.configuration.AccountStatementsCategoryMappingConfiguration
import com.backbase.android.retail.journey.accountstatements.configuration.AccountStatementsConfiguration
import com.backbase.android.retail.journey.accountstatements.filter.AccountStatementsFilterScreen
import com.backbase.android.retail.journey.accountstatements.filter.AccountsStatementsFilterOnExit
import com.backbase.android.retail.journey.accountstatements.gen_accountstatements_client_2.AccountStatementsUseCaseImpl
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreen
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreenConfiguration
import com.backbase.android.retail.journey.accountstatements.preview.AccountStatementPreviewScreen
import com.backbase.android.retail.journey.accountstatements.preview.AccountStatementPreviewScreenConfiguration
import com.backbase.android.retail.journey.accountstatements.preview.AccountsStatementsPreviewOnExit
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_TO_TRANSACTIONS
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import java.net.URI
import com.backbase.android.design.R as DesignSystemR

internal fun Module.accountStatementsModule(block: BusinessAccountStatementsDependenciesScope.() -> Unit) {
    val dependencies = BusinessAccountStatementsDependenciesScope().apply(block)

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
            definition = dependencies.accountStatementsConfigurationCustom,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        scoped(
            qualifier = AccountStatementsInstanceId.Custom("moremenu"),
            definition = dependencies.accountStatementsConfiguration
        )
        scoped(
            qualifier = AccountStatementsInstanceId.Custom(ACCOUNTS_TILE_TO_TRANSACTIONS),
            definition = dependencies.accountStatementsConfiguration
        )

        scoped(definition = dependencies.accountStatementsUseCase)

        scoped(
            definition = dependencies.accountStatementsUseCase,
            qualifier = ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
        )

        scoped(
            qualifier = AccountStatementsInstanceId.Custom("moremenu"),
            definition = dependencies.accountStatementsUseCase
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

        factory(
            qualifier = AccountStatementsInstanceId.Custom("moremenu"),
            definition = dependencies.accountStatementsMoreMenuRouter
        )
    }
}

private const val MONTHLY_STATEMENTS = "monthly statements"
private const val TAX_STATEMENTS = "tax statements"
private const val NOTIFICATIONS_LETTERS = "notifications & letters"
private const val NOTIFICATIONS = "notifications"
private const val LETTERS = "letters"
private const val OTHERS = "others"
private const val OTHER = "other"

internal fun accountStatementsModule(): Module = module {
    accountStatementsModule {
        accountStatementsConfiguration = {
            AccountStatementsConfiguration {
                categoryIconMapping = accountStatementsCategoryIconMappingConfiguration()
                previewScreenConfiguration = AccountStatementPreviewScreenConfiguration {}
            }
        }

        accountStatementsConfigurationCustom = {
            AccountStatementsConfiguration {
                listScreen = AccountStatementListScreenConfiguration {
                    homeAsUpIndicator =
                        DeferredDrawable.Attribute(android.R.attr.homeAsUpIndicator)
                    filterIcon =
                        DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_filter_list)
                    disableJourneyScreenAppBar = true
                }
                categoryIconMapping = accountStatementsCategoryIconMappingConfiguration()
                previewScreenConfiguration = AccountStatementPreviewScreenConfiguration {}
            }
        }
        accountStatementsUseCase = {
            AccountStatementsUseCaseImpl(
                client = get<AccountStatementApi>()
            )
        }
        accountStatementsRouter = {
            BusinessAccountStatementsRouter(
                navController = get<NavController> {
                    parametersOf(0)
                }
            )
        }
        accountStatementsMoreMenuRouter = {
            BusinessAccountsStatementsMoreMenuRouter(get())
        }

        accountStatementListScreenFilterNavigationAction = {
            BusinessAccountStatementListScreenFilterNavigationAction(get())
        }

        accountStatementListScreenAccountStatementSelectedNavigationAction = {
            BusinessAccountStatementListScreenAccountStatementSelectedNavigationAction(get())
        }


        accountsStatementsPreviewOnExit = {
            BusinessAccountsStatementsPreviewOnExit(get())
        }

        accountsStatementsFilterOnExit = {
            BusinessAccountsStatementsFilterOnExit(get())
        }
    }
}

private fun accountStatementsCategoryIconMappingConfiguration() =
    AccountStatementsCategoryMappingConfiguration {
        iconBackgroundColorMap = mapOf(
            MONTHLY_STATEMENTS to DeferredColor.Resource(R.color.category_monthly),
            TAX_STATEMENTS to DeferredColor.Resource(R.color.category_tax),
            NOTIFICATIONS_LETTERS to DeferredColor.Resource(R.color.category_notifications_letters),
            NOTIFICATIONS to DeferredColor.Resource(R.color.category_notifications_letters),
            LETTERS to DeferredColor.Resource(R.color.category_notifications_letters),
            OTHERS to DeferredColor.Resource(R.color.category_others),
            OTHER to defaultIconBackgroundColor
        )
        categoryIconMap = mapOf(
            MONTHLY_STATEMENTS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_calendar_today),
            TAX_STATEMENTS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_gavel),
            NOTIFICATIONS_LETTERS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_mail),
            NOTIFICATIONS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_mail),
            LETTERS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_mail),
            OTHERS to DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_description),
            OTHER to defaultCategoryIcon
        )
    }

internal val ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER: AccountStatementsInstanceId =
    AccountStatementsInstanceId.Custom("tabbed-header-instance")

internal class BusinessAccountStatementsDependenciesScope {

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
     * The exit router for the [AccountStatementsJourney].
     */
    lateinit var accountStatementsMoreMenuRouter: Definition<AccountStatementsRouter>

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