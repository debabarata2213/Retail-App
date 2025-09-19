package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.success.PushCardToWalletSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.PushCardToWalletSuccessScreenNavigateToCardDetails

/**
 * An implementation of [PushCardToWalletSuccessScreenNavigateToCardDetails] that navigates back to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class PushCardToWalletSuccessScreenNavigateToCardDetailsImpl(
    private val appRouting: AppRouting,
) : PushCardToWalletSuccessScreenNavigateToCardDetails {

    override fun navigate(exitParams: PushCardToWalletSuccessScreenExitParams) {
        appRouting.getNavController().popBackStack()
    }
}
