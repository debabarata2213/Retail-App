package com.backbase.modelbank.retailbankingapp.journey.places

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.places.map.PlacesMapNavigateUpAction

/**
 * Implementation of [PlacesMapNavigateUpAction] that is called when the user clicks the back button.
 *
 * @property appRouting the [AppRouting] instance to navigate back to the previous screen.
 */
internal class PlacesMapNavigateUpActionImpl(
    private val appRouting: AppRouting,
) : PlacesMapNavigateUpAction {

    override fun onNavigateUp() {
        appRouting.getNavController().popBackStack()
    }
}
