/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.create.CreatePocketImageAndNameScreenNavigateUpAction

/**
 * An implementation of [CreatePocketImageAndNameScreenNavigateUpAction] that navigates up in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance to be used for navigating back.
 */
internal class CreatePocketImageAndNameScreenNavigateUpActionImpl(
    private val appRouting: AppRouting,
) : CreatePocketImageAndNameScreenNavigateUpAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
