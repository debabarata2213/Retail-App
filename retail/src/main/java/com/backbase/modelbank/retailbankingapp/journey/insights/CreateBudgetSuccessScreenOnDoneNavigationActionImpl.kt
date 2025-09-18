/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.success.budget.create.CreateBudgetSuccessExitParams
import com.backbase.android.retail.journey.financialinsights.success.budget.create.CreateBudgetSuccessScreenOnDoneNavigationAction

/**
 * Default implementation of [CreateBudgetSuccessScreenOnDoneNavigationAction] that navigate to previous screen.
 *
 * @property appRouter The [AppRouting] instance used to navigate to the previous screen.
 */
class CreateBudgetSuccessScreenOnDoneNavigationActionImpl(
    private val appRouter: AppRouting,
) : CreateBudgetSuccessScreenOnDoneNavigationAction {

    override fun navigate(exitParams: CreateBudgetSuccessExitParams) {
        appRouter.getNavController().popBackStack()
    }
}
