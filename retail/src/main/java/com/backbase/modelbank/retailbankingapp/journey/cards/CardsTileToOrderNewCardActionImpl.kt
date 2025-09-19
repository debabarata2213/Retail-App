package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyLegalEntityArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreen
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToOrderNewCardAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

class CardsTileToOrderNewCardActionImpl(
    private val appRouting: AppRouting
): CardsTileToOrderNewCardAction {
    override fun navigate() {
        appRouting.getNavController().navigate(R.id.action_to_cardsJourney,
            NewCardProductListScreen.getArgs(NewCardProductListScreenEntryParams {}).apply {
                putParcelable(CardsManagementJourney.INNER_DESTINATION_ARGS, CardsJourneyArgs {
                    destinationScreen =
                        com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_destination_newCard
                })
                putParcelable(CardsManagementJourney.LEGAL_ENTITY_ARGS, CardsJourneyLegalEntityArgs {
                    this.cardHolderLegalEntityId = targetLegalEntityIdentifier()
                })
            })
    }
}
