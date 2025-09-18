/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.category.details.CategoryDetailsScreenNavigateUpAction

/**
 * Default implementation of [CategoryDetailsScreenNavigateUpAction] that navigate to previous screen.
 *
 * @property appRouter [AppRouting] instance.
 */
class CategoryDetailsScreenNavigateUpActionImpl(
    private val appRouter: AppRouting,
) : CategoryDetailsScreenNavigateUpAction {

    override fun navigate(exitParams: CategoryDetailsScreenNavigateUpAction.ExitParams) {
        appRouter.getNavController().popBackStack()
    }
}
