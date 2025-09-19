/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnReplaceCardSelectReasonAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.CardDetailsOnReplaceCardSelectReasonExitParams
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.ReplaceCardSelectReasonScreen
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.ReplaceCardSelectReasonScreenEntryParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnReplaceCardSelectReasonAction] that navigates to the ReplaceCardSelectReasonScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnReplaceCardSelectReasonActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenNavigateOnReplaceCardSelectReasonAction {

    override fun navigate(cardDetailsScreenSelectReasonExitParams: CardDetailsOnReplaceCardSelectReasonExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            ReplaceCardSelectReasonScreen.getArgs(
                ReplaceCardSelectReasonScreenEntryParams {
                    this.card = cardDetailsScreenSelectReasonExitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_replaceCard
                    }
                )
            }
        )
    }
}
