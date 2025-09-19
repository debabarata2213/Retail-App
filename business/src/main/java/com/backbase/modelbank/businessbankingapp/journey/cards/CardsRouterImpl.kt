package com.backbase.modelbank.businessbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.activatecard.cvv.ActivateCardCvvEntryParams
import com.backbase.android.retail.journey.cardsmanagement.activatecard.cvv.ActivateCardCvvScreen
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnGetNewCardExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnInlineAlertButtonExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnRequestPinExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnTravelNoticeExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnChangePinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnReplaceCardSelectReasonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnRequestPinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnSpendingLimitAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnGetNewCardAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnInlineAlertButtonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnTravelNoticeAction
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvChangePinScreen
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvChangePinScreenArgs
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvRequestPinScreen
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvRequestPinScreenArgs
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreen
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.CardDetailsOnReplaceCardSelectReasonExitParams
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.ReplaceCardSelectReasonScreen
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.ReplaceCardSelectReasonScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.spendinglimits.selectchannel.SpendingLimitsSelectChannelScreen
import com.backbase.android.retail.journey.cardsmanagement.spendinglimits.selectchannel.SpendingLimitsSelectChannelScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenNavigateToCardDetails
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenOnNextNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.travelnotice.overview.TravelNoticeOverviewScreen
import com.backbase.android.retail.journey.cardsmanagement.travelnotice.overview.TravelNoticeOverviewScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.R as Cards

/**
 * Cards journey router implementation.
 *
 * @author BackBase R&D B.V on 2022-09-19
 */
internal class CardDetailsScreenNavigateUpActionImpl(
    private val navController: NavController
) : CardDetailsScreenNavigateUpAction {
    override fun navigate() {
        navController.popBackStack()
    }

}

internal class ActivateCardSuccessScreenOnDoneNavigationActionImpl(
    private val navController: NavController
) : ActivateCardSuccessScreenOnDoneNavigationAction {
    override fun navigate(exitParams: ActivateCardSuccessScreenExitParams) {
        navController.popBackStack()
    }
}

internal class CardDetailsScreenNavigateOnChangePinActionImpl(
    private val navController: NavController
) : CardDetailsScreenNavigateOnChangePinAction {

    override fun navigate(enterCvvChangePinScreenArgs: EnterCvvChangePinScreenArgs) {
        navController.navigate(
            R.id.action_cards_self,
            EnterCvvChangePinScreen.getArgs(
                enterCvvChangePinScreenArgs
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_enterCvvChangePin
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenNavigateOnReplaceCardSelectReasonActionImpl(
    private val navController: NavController
) : CardDetailsScreenNavigateOnReplaceCardSelectReasonAction {

    override fun navigate(cardDetailsScreenSelectReasonExitParams: CardDetailsOnReplaceCardSelectReasonExitParams) {
        navController.navigate(
            R.id.action_cards_self,
            ReplaceCardSelectReasonScreen.getArgs(
                ReplaceCardSelectReasonScreenEntryParams {
                    this.card = cardDetailsScreenSelectReasonExitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_replaceCard
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenNavigateOnRequestPinActionImpl(
    private val navController: NavController
) : CardDetailsScreenNavigateOnRequestPinAction {

    override fun navigate(cardDetailsScreenExitParams: CardDetailsOnRequestPinExitParams) {
        navController.navigate(
            R.id.action_cards_self,
            EnterCvvRequestPinScreen.getArgs(
                EnterCvvRequestPinScreenArgs {
                    this.card = cardDetailsScreenExitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_enterCvvRequestPin
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenNavigateOnSpendingLimitActionImpl(
    private val navController: NavController
) : CardDetailsScreenNavigateOnSpendingLimitAction {

    override fun navigate(spendingLimitsSelectChannelScreenEntryParams: SpendingLimitsSelectChannelScreenEntryParams) {

        navController.navigate(
            R.id.action_cards_self,
            SpendingLimitsSelectChannelScreen.getArgs(SpendingLimitsSelectChannelScreenEntryParams {
                this.limits = spendingLimitsSelectChannelScreenEntryParams.limits
            }).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_spendingLimitsSelectChannel
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenOnGetNewCardActionImpl(
    private val navController: NavController
) : CardDetailsScreenOnGetNewCardAction {

    override fun navigate(exitParams: CardDetailsOnGetNewCardExitParams) {
        navController.navigate(
            R.id.action_cards_self,
            NewCardProductListScreen.getArgs(
                NewCardProductListScreenEntryParams {
                    this.arrangementId = exitParams.arrangementId
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_newCard
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenOnInlineAlertButtonActionImpl(
    private val navController: NavController
) : CardDetailsScreenOnInlineAlertButtonAction {

    override fun navigate(exitParams: CardDetailsOnInlineAlertButtonExitParams) {
        navController.navigate(
            R.id.action_cards_self,
            ActivateCardCvvScreen.getArgs(
                ActivateCardCvvEntryParams {
                    this.card = exitParams.card
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_activateCardCvv
                    }
                )
            }
        )
    }
}

internal class CardDetailsScreenOnTravelNoticeActionImpl(
    private val navController: NavController
) : CardDetailsScreenOnTravelNoticeAction {
    override fun navigate(exitParams: CardDetailsOnTravelNoticeExitParams) {
        navController.navigate(
            R.id.action_cards_self,
            TravelNoticeOverviewScreen.getArgs(
                TravelNoticeOverviewScreenEntryParams {
                    this.cardItems = exitParams.cardItems
                }
            ).apply {
                putParcelable(
                    CardsManagementJourney.INNER_DESTINATION_ARGS,
                    CardsJourneyArgs {
                        destinationScreen =
                            Cards.id.cardsManagementJourney_action_cardDetails_to_travelNotice
                    }
                )
            }
        )
    }
}

internal class ReplaceCardSuccessScreenDoneNavigationActionImpl(
    private val navController: NavController
) : ReplaceCardSuccessScreenDoneNavigationAction {

    override fun navigate(exitParams: ReplaceCardSuccessScreenExitParams) {
        navController.popBackStack()
    }
}


internal class RequestPinSuccessScreenOnNextNavigationActionImpl(
    private val navController: NavController
) : RequestPinSuccessScreenOnNextNavigationAction {
    override fun navigate(exitParams: RequestPinSuccessScreenExitParams) {
        navController.popBackStack()
    }

}

internal class NewCardSuccessScreenOnDoneNavigationActionImpl(
    private val navController: NavController
) : NewCardSuccessScreenOnDoneNavigationAction {
    override fun navigate(exitParams: NewCardSuccessScreenExitParams) {
        navController.popBackStack()
    }

}

internal class ChangePinSuccessScreenNavigateToCardDetailsImpl(
    private val navController: NavController
) : ChangePinSuccessScreenNavigateToCardDetails {

    override fun navigate(exitParams: ChangePinSuccessScreenExitParams?) {
        navController.popBackStack()
    }
}