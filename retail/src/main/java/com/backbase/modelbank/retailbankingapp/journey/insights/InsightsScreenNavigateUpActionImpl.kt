/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenNavigateUpAction

/**
 * Default implementation of [InsightsScreenNavigateUpAction] that navigate to previous screen.
 *
 * @property appRouter The [AppRouting] instance used to navigate to the previous screen.
 */
class InsightsScreenNavigateUpActionImpl(
    private val appRouter: AppRouting,
) : InsightsScreenNavigateUpAction {

    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}
