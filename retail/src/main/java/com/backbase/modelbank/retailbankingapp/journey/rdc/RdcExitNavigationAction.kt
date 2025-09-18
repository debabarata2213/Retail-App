/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.rdc

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rdc.ExitNavigateAction

/**
 * An [ExitNavigateAction] implementation that navigates back in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance used to access the navigation controller.
 */
internal class RdcExitNavigationAction(
    private val appRouting: AppRouting,
) : ExitNavigateAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
