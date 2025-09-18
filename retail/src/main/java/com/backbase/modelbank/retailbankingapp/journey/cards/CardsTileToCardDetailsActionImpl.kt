package com.backbase.modelbank.retailbankingapp.journey.cards

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyLegalEntityArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreen
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenArgs
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileExitParams
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToCardDetailsAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * An implementation of [CardsTileToCardDetailsAction] that navigates to the card details screen.
 *
 * @property appRouting The [AppRouting] used to navigate back to the card details screen.
 */
internal class CardsTileToCardDetailsActionImpl(
    private val appRouting: AppRouting
) : CardsTileToCardDetailsAction {

    override fun navigate(exitParams: CardsTileExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            Bundle().apply {
                putBundle(
                    CardsManagementJourney.START_DESTINATION_ARGS,
                    CardDetailsScreen.getArgs(CardDetailsScreenArgs {
                        preselectedCardId = exitParams.cardItem.id
                        isAppBarForcedVisible = true
                    })
                )
                putParcelable(CardsManagementJourney.INNER_DESTINATION_ARGS, CardsJourneyArgs {
                    destinationScreen =
                        com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_destination_cardDetails
                })
                putParcelable(CardsManagementJourney.LEGAL_ENTITY_ARGS, CardsJourneyLegalEntityArgs {
                    this.cardHolderLegalEntityId = targetLegalEntityIdentifier()
                })
            }
        )
    }
}
