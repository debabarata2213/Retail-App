/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.budget.selectcategory.SelectBudgetCategoryScreenNavigateUpAction

/**
 * Default implementation of [SelectBudgetCategoryScreenNavigateUpAction] that navigate to previous screen.
 *
 * @property appRouter [AppRouting] instance.
 */
class SelectBudgetCategoryScreenNavigateUpActionImpl(
    private val appRouter: AppRouting,
) : SelectBudgetCategoryScreenNavigateUpAction {

    override fun navigate() {
        appRouter.getNavController().popBackStack()
    }
}
