/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.activatecard.cvv.ActivateCardCvvEntryParams
import com.backbase.android.retail.journey.cardsmanagement.activatecard.cvv.ActivateCardCvvScreen
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnInlineAlertButtonExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnInlineAlertButtonAction
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenOnInlineAlertButtonAction] that navigates to the ActivateCardCvvScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenOnInlineAlertButtonActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenOnInlineAlertButtonAction {

    override fun navigate(exitParams: CardDetailsOnInlineAlertButtonExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            ActivateCardCvvScreen.getArgs(
                ActivateCardCvvEntryParams {
                    this.card = exitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_activateCardCvv
                    }
                )
            }
        )
    }
}
