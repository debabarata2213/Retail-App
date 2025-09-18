/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenNavigateToCardDetails

/**
 * An implementation of [ChangePinSuccessScreenNavigateToCardDetails] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class ChangePinSuccessScreenNavigateToCardDetailsImpl(
    private val appRouting: AppRouting,
) : ChangePinSuccessScreenNavigateToCardDetails {

    override fun navigate(exitParams: ChangePinSuccessScreenExitParams?) {
        appRouting.getNavController().popBackStack()
    }
}
