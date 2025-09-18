/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.overview.PocketsOverviewScreenNavigateUpAction

/**
 * An implementation of [PocketsOverviewScreenNavigateUpAction] that navigates up in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance for navigating back.
 */
internal class PocketsOverviewScreenNavigateUpActionImpl(
    private val appRouting: AppRouting,
) : PocketsOverviewScreenNavigateUpAction {

    override fun onNavigateUp() {
        appRouting.getNavController().popBackStack()
    }
}
