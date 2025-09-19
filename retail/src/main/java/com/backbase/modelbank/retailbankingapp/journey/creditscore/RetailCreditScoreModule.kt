/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.creditscore

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.savvymoneycreditscorerapiv1.api.SavvyMoneyCreditScorerApi
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.credit_score.CreditScoreJourneyConfiguration
import com.backbase.android.retail.journey.credit_score.CreditScoreJourneyScope
import com.backbase.android.retail.journey.credit_score.CreditScoreUseCase
import com.backbase.android.retail.journey.credit_score.creditScreen.CreditScoreScreenNavigateUpAction
import com.backbase.android.retail.journey.credit_score.gen_client.GenClientCreditScoreUseCaseImpl
import com.backbase.android.retail.journey.credit_score.widgetView.CreditScoreWidgetViewNavigateActions
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_SHOW_ALL
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.creditScoreModule(block: CreditScoreDependenciesScope.() -> Unit) {
    val dependencies = CreditScoreDependenciesScope().apply(block)

    scope<CreditScoreJourneyScope> {
        scoped {
            SavvyMoneyCreditScorerApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/savvy-money-credit-scorer"),
                provider = get(),
                backbase = get(),
            )
        }

        scoped(definition = dependencies.creditScoreJourneyConfiguration)
        scoped(definition = dependencies.creditScoreUseCase)

        factory(definition = dependencies.creditScoreWidgetNavigateActions)
        factory(
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL),
            definition = dependencies.creditScoreWidgetNavigateActions
        )
        factory(definition = dependencies.creditScoreScreenNavigateActions)
        factory(
            qualifier = AccountsAndTransactionsInstanceId.Custom(ACCOUNTS_TILE_SHOW_ALL),
            definition = dependencies.creditScoreScreenNavigateActions
        )
    }
}

internal fun creditScoreModule(): Module = module {
    creditScoreModule {
        creditScoreJourneyConfiguration = {
            CreditScoreJourneyConfiguration {}
        }
        creditScoreUseCase = {
            GenClientCreditScoreUseCaseImpl(creditScorerApi = get<SavvyMoneyCreditScorerApi>())
        }
        creditScoreWidgetNavigateActions = {
            RetailCreditScoreWidgetViewNavigateAction(
                appRouting = get<AppRouting>()
            )
        }
        creditScoreScreenNavigateActions = {
            RetailCreditScoreScreenNavigateAction(
                appRouting = get<AppRouting>()
            )
        }
    }
}

internal class CreditScoreDependenciesScope {

    /**
     * The definition for the [CreditScoreJourneyConfiguration] to be used within the scope.
     */
    lateinit var creditScoreJourneyConfiguration: Definition<CreditScoreJourneyConfiguration>

    /**
     * The definition for the [CreditScoreUseCase] to be used within the scope.
     */
    lateinit var creditScoreUseCase: Definition<CreditScoreUseCase>

    /**
     * The navigation action definition for the [CreditScoreWidgetViewNavigateActions] to be used for navigating.
     */
    lateinit var creditScoreWidgetNavigateActions: Definition<CreditScoreWidgetViewNavigateActions>

    /**
     * The back navigation action from the credit score screen.
     */
    lateinit var creditScoreScreenNavigateActions: Definition<CreditScoreScreenNavigateUpAction>
}
