/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenOnNextNavigationAction

/**
 * An implementation of [RequestPinSuccessScreenOnNextNavigationAction] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class RequestPinSuccessScreenOnNextNavigationActionImpl(
    private val appRouting: AppRouting,
) : RequestPinSuccessScreenOnNextNavigationAction {

    override fun navigate(exitParams: RequestPinSuccessScreenExitParams) {
        appRouting.getNavController().popBackStack()
    }
}
