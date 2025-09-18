/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnRequestPinExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnRequestPinAction
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvRequestPinScreen
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvRequestPinScreenArgs
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnRequestPinAction] that navigates to the EnterCvvRequestPinScreen.
 *
 * @property appRouting The [AppRouting] that is used for navigation.
 */
internal class CardDetailsScreenNavigateOnRequestPinActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenNavigateOnRequestPinAction {

    override fun navigate(cardDetailsScreenExitParams: CardDetailsOnRequestPinExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            EnterCvvRequestPinScreen.getArgs(
                EnterCvvRequestPinScreenArgs {
                    this.card = cardDetailsScreenExitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_enterCvvRequestPin
                    }
                )
            }
        )
    }
}
