/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenOnDoneNavigationAction

/**
 * An implementation of [NewCardSuccessScreenOnDoneNavigationAction] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class NewCardSuccessScreenOnDoneNavigationActionImpl(
    private val appRouting: AppRouting,
) : NewCardSuccessScreenOnDoneNavigationAction {

    override fun navigate(exitParams: NewCardSuccessScreenExitParams) {
        appRouting.getNavController().popBackStack()
    }
}
