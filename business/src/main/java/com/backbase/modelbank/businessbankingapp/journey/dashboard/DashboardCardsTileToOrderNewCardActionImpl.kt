package com.backbase.modelbank.businessbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreen
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToOrderNewCardAction
import com.backbase.modelbank.businessbankingapp.R

class DashboardCardsTileToOrderNewCardActionImpl(
    private val router: AppRouting?
) : CardsTileToOrderNewCardAction {
    override fun navigate() {
        router?.getNavController()
            ?.navigate(R.id.action_to_cardsJourney,
                NewCardProductListScreen.getArgs(NewCardProductListScreenEntryParams {}).apply {
                    putParcelable(CardsManagementJourney.INNER_DESTINATION_ARGS, CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_destination_newCard
                    })
                })
    }
}
