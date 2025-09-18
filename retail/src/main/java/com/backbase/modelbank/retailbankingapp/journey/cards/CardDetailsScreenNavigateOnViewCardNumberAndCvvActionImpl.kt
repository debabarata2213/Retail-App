package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnLoadingCardNumberAndCVVExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewCardNumberAndCvvAction
import com.backbase.android.retail.journey.cardsmanagement.loadingcardnumberandcvv.LoadingCardNumberAndCVVEntryParams
import com.backbase.android.retail.journey.cardsmanagement.loadingcardnumberandcvv.LoadingCardNumberAndCVVScreen
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnViewCardNumberAndCvvAction] that navigates to the LoadingCardNumberAndCVVScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnViewCardNumberAndCvvActionImpl(
    private val appRouting: AppRouting
) : CardDetailsScreenNavigateOnViewCardNumberAndCvvAction {
    override fun navigate(exitParams: CardDetailsOnLoadingCardNumberAndCVVExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            LoadingCardNumberAndCVVScreen.getArgs(
                LoadingCardNumberAndCVVEntryParams {
                    this.cardItem = exitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_loadingCardNumberAndCVV
                    }
                )
            }
        )
    }
}