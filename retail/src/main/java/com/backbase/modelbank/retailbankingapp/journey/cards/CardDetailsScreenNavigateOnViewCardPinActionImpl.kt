package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnLoadingCardPinExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewCardPinAction
import com.backbase.android.retail.journey.cardsmanagement.loadingcardpin.LoadingCardPinEntryParams
import com.backbase.android.retail.journey.cardsmanagement.loadingcardpin.LoadingCardPinScreen
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnViewCardPinAction] that navigates to the loadingCardPinScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnViewCardPinActionImpl(
    private val appRouting: AppRouting
) : CardDetailsScreenNavigateOnViewCardPinAction {
    override fun navigate(exitParams: CardDetailsOnLoadingCardPinExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            LoadingCardPinScreen.getArgs(
                LoadingCardPinEntryParams {
                    this.cardItem = exitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_loadingCardPin
                    }
                )
            }
        )
    }
}
