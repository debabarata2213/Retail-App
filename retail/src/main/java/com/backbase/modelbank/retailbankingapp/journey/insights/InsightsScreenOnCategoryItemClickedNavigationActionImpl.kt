/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCategoryItemClickedExitParams
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCategoryItemClickedNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * Default implementation of [InsightsScreenOnCategoryItemClickedNavigationAction] that navigate to [FinancialInsightsJourney].
 *
 * @property appRouter The [AppRouting] instance used to navigate to the [FinancialInsightsJourney].
 */
class InsightsScreenOnCategoryItemClickedNavigationActionImpl(
    private val appRouter: AppRouting,
) : InsightsScreenOnCategoryItemClickedNavigationAction {

    override fun navigate(exitParams: InsightsScreenOnCategoryItemClickedExitParams) {
        appRouter.getNavController().navigate(
            R.id.action_to_financialInsightsJourney,
            bundleOf(
                FinancialInsightsJourney.START_DESTINATION_ARGS to
                        FinancialInsightsJourneyArgs {
                            launchScreen = FinancialInsightsLaunchScreen.CATEGORY_DETAILS
                            budgetItem = exitParams.budgetItem
                            period = exitParams.period
                            spendingCategory = exitParams.spendingCategory
                        }
            )
        )
    }
}
