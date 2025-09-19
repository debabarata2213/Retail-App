/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenExitParams

/**
 * An implementation of [ReplaceCardSuccessScreenDoneNavigationAction] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class ReplaceCardSuccessScreenDoneNavigationActionImpl(
    private val appRouting: AppRouting,
) : ReplaceCardSuccessScreenDoneNavigationAction {

    override fun navigate(exitParams: ReplaceCardSuccessScreenExitParams) {
        appRouting.getNavController().popBackStack()
    }
}
