/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.details.PocketDetailsScreenNavigateUpAction

/**
 * An implementation of [PocketDetailsScreenNavigateUpAction] that navigates up in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance to be used for navigating back.
 */
internal class PocketDetailsScreenNavigateUpActionImpl(
    private val appRouting: AppRouting,
) : PocketDetailsScreenNavigateUpAction {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
