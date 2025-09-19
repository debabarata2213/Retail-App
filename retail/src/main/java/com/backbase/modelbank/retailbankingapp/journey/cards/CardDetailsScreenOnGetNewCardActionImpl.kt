/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnGetNewCardExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnGetNewCardAction
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreen
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreenEntryParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenOnGetNewCardAction] that navigates to the NewCardProductList.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenOnGetNewCardActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenOnGetNewCardAction {

    override fun navigate(exitParams: CardDetailsOnGetNewCardExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            NewCardProductListScreen.getArgs(
                NewCardProductListScreenEntryParams {
                    this.arrangementId = exitParams.arrangementId
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_newCard
                    }
                )
            }
        )
    }
}
