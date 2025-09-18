/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnChangePinAction
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvChangePinScreen
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvChangePinScreenArgs
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnChangePinAction] that navigates to the EnterCvvChangePinScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnChangePinActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenNavigateOnChangePinAction {

    override fun navigate(enterCvvChangePinScreenArgs: EnterCvvChangePinScreenArgs) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            EnterCvvChangePinScreen.getArgs(
                enterCvvChangePinScreenArgs
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_enterCvvChangePin
                    }
                )
            }
        )
    }
}
