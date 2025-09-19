/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnTravelNoticeExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnTravelNoticeAction
import com.backbase.android.retail.journey.cardsmanagement.travelnotice.overview.TravelNoticeOverviewScreen
import com.backbase.android.retail.journey.cardsmanagement.travelnotice.overview.TravelNoticeOverviewScreenEntryParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenOnTravelNoticeAction] that navigates to the TravelNoticeOverviewScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenOnTravelNoticeActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenOnTravelNoticeAction {

    override fun navigate(exitParams: CardDetailsOnTravelNoticeExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            TravelNoticeOverviewScreen.getArgs(
                TravelNoticeOverviewScreenEntryParams {
                    this.cardItems = exitParams.cardItems
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_travelNotice
                    }
                )
            }
        )
    }
}
