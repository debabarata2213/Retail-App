package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreen
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenArgs
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileExitParams
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToCardDetailsAction

class DashboardCardsTileToCardDetailsActionImpl(
    private val router: AppRouting?
) : CardsTileToCardDetailsAction {

    override fun navigate(exitParams: CardsTileExitParams) {
        router?.getNavController()?.navigate(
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
            }
        )
    }
}
