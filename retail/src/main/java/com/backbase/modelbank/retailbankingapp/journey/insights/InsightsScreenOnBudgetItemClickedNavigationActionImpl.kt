/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnBudgetItemClickedExitParams
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnBudgetItemClickedNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [InsightsScreenOnBudgetItemClickedNavigationAction] that navigates to the [FinancialInsightsJourney].
 *
 * @property appRouter The [AppRouting] instance used to navigate to the [FinancialInsightsJourney].
 */
class InsightsScreenOnBudgetItemClickedNavigationActionImpl(
    private val appRouter: AppRouting,
) : InsightsScreenOnBudgetItemClickedNavigationAction {

    override fun navigate(exitParams: InsightsScreenOnBudgetItemClickedExitParams) {
        appRouter.getNavController().navigate(
            R.id.action_to_financialInsightsJourney,
            bundleOf(
                FinancialInsightsJourney.START_DESTINATION_ARGS to
                        FinancialInsightsJourneyArgs {
                            launchScreen = FinancialInsightsLaunchScreen.BUDGET_DETAILS
                            budgetItem = exitParams.budgetItem
                            period = exitParams.period
                            spendingCategory = exitParams.spendingCategory
                        }
            )
        )
    }
}
