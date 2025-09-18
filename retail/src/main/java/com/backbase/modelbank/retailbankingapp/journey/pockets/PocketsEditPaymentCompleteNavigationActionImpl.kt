/**
 * Created by Backbase R&D B.V. on 19/03/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.PocketsEditPaymentCompleteNavigationAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * The [PocketsEditPaymentCompleteNavigationAction] implementation for the retail app.
 *
 * @property appRouting The [AppRouting] instance that is used for navigation.
 */
class PocketsEditPaymentCompleteNavigationActionImpl(
    private val appRouting: AppRouting,
) : PocketsEditPaymentCompleteNavigationAction {

    override fun onExit() {
        appRouting.getNavController().popBackStack(R.id.homeScreen, false)
    }
}
