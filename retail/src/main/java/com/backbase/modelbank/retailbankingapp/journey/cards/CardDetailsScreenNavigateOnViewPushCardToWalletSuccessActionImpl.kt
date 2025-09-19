package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnPushCardToWalletSuccessExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewPushCardToWalletSuccessAction
import com.backbase.android.retail.journey.cardsmanagement.success.PushCardToWalletSuccessScreen
import com.backbase.android.retail.journey.cardsmanagement.success.PushCardToWalletSuccessScreenEntryParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnViewPushCardToWalletSuccessAction] that navigates to the [PushCardToWalletSuccessScreen].
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnViewPushCardToWalletSuccessActionImpl(
    private val appRouting: AppRouting
) : CardDetailsScreenNavigateOnViewPushCardToWalletSuccessAction {

    override fun navigate(exitParams: CardDetailsOnPushCardToWalletSuccessExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            PushCardToWalletSuccessScreen.getArgs(
                PushCardToWalletSuccessScreenEntryParams {
                    this.card = exitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_pushCardToWalletSuccess
                    }
                )
            }
        )
    }
}
