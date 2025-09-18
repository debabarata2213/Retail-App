/*
* Created by Backbase R&D B.V. on 23/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnSpendingLimitAction
import com.backbase.android.retail.journey.cardsmanagement.spendinglimits.selectchannel.SpendingLimitsSelectChannelScreen
import com.backbase.android.retail.journey.cardsmanagement.spendinglimits.selectchannel.SpendingLimitsSelectChannelScreenEntryParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [CardDetailsScreenNavigateOnSpendingLimitAction] that navigates to the SpendingLimitsSelectChannelScreen.
 *
 * @property appRouting The [AppRouting] used to navigate between screens.
 */
internal class CardDetailsScreenNavigateOnSpendingLimitActionImpl(
    private val appRouting: AppRouting,
) : CardDetailsScreenNavigateOnSpendingLimitAction {

    override fun navigate(spendingLimitsSelectChannelScreenEntryParams: SpendingLimitsSelectChannelScreenEntryParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_cardsJourney,
            SpendingLimitsSelectChannelScreen.getArgs(SpendingLimitsSelectChannelScreenEntryParams {
                this.limits = spendingLimitsSelectChannelScreenEntryParams.limits
            }).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_action_cardDetails_to_spendingLimitsSelectChannel
                    }
                )
            }
        )
    }
}
