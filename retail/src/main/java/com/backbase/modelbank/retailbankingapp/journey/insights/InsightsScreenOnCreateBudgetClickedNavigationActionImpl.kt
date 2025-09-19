/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCreateBudgetClickedExitParams
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCreateBudgetClickedNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * Default implementation of [InsightsScreenOnCreateBudgetClickedNavigationAction] that navigate to [FinancialInsightsJourney].
 *
 * @property appRouter The [AppRouting] instance used to navigate to the [FinancialInsightsJourney].
 */
class InsightsScreenOnCreateBudgetClickedNavigationActionImpl(
    private val appRouter: AppRouting,
) : InsightsScreenOnCreateBudgetClickedNavigationAction {

    override fun navigate(exitParams: InsightsScreenOnCreateBudgetClickedExitParams) {
        appRouter.getNavController().navigate(
            R.id.action_to_financialInsightsJourney,
            bundleOf(
                FinancialInsightsJourney.START_DESTINATION_ARGS to FinancialInsightsJourneyArgs {
                    launchScreen = FinancialInsightsLaunchScreen.CREATE_BUDGET
                    currencyCode = exitParams.currencyCode
                }
            )
        )
    }
}
