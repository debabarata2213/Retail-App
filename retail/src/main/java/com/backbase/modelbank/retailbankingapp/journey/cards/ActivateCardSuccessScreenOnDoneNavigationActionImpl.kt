/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenOnDoneNavigationAction

/**
 * An implementation of [ActivateCardSuccessScreenOnDoneNavigationAction] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class ActivateCardSuccessScreenOnDoneNavigationActionImpl(
    private val appRouting: AppRouting,
) : ActivateCardSuccessScreenOnDoneNavigationAction {

    override fun navigate(exitParams: ActivateCardSuccessScreenExitParams) {
        appRouting.getNavController().popBackStack()
    }
}
