/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.cards

import androidx.core.os.bundleOf
import androidx.navigation.NavHostController
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnGetNewCardExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnInlineAlertButtonExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnRequestPinExitParams
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsOnTravelNoticeExitParams
import com.backbase.android.retail.journey.cardsmanagement.dtos.CardItem
import com.backbase.android.retail.journey.cardsmanagement.dtos.CardSpendingLimit
import com.backbase.android.retail.journey.cardsmanagement.entercvv.EnterCvvChangePinScreenArgs
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.replacecard.selectreason.CardDetailsOnReplaceCardSelectReasonExitParams
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.spendinglimits.selectchannel.SpendingLimitsSelectChannelScreenEntryParams
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenExitParams
import com.backbase.modelbank.businessbankingapp.R
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import com.backbase.android.retail.journey.cardsmanagement.R as Cards

/**
 * Created by Backbase RnD B.V. on 19/03/2024.
 * Unit tests for navigation classes in CardsNeoNavRouterImpl
 */
internal class CardsRouterImplTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testNeoNavActivateCardSuccessScreenOnDoneNavigationAction() {

        val card: CardItem = mockk(relaxed = true)
        val navigationAction =
            ActivateCardSuccessScreenOnDoneNavigationActionImpl(mockNavController)

        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate(ActivateCardSuccessScreenExitParams {
            this.card = card
        })

        verify {
            mockNavController.popBackStack()
        }
    }

    @Test
    fun testNeoNavCardDetailsScreenNavigateOnChangePinAction() {
        val navigationAction = CardDetailsScreenNavigateOnChangePinActionImpl(mockNavController)
        val card: CardItem = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(EnterCvvChangePinScreenArgs {
            this.card = card
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_enterCvvChangePin
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }


    @Test
    fun testNeoNavCardDetailsScreenNavigateOnReplaceCardSelectReasonAction() {
        val navigationAction =
            CardDetailsScreenNavigateOnReplaceCardSelectReasonActionImpl(mockNavController)
        val card: CardItem = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(CardDetailsOnReplaceCardSelectReasonExitParams {
            this.card = card
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_replaceCard
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }

    @Test
    fun testNeoNavCardDetailsScreenNavigateOnRequestPinAction() {
        val navigationAction = CardDetailsScreenNavigateOnRequestPinActionImpl(mockNavController)
        val card: CardItem = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(CardDetailsOnRequestPinExitParams {
            this.card = card
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_enterCvvRequestPin
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }

    @Test
    fun testNeoNavCardDetailsScreenNavigateOnSpendingLimitAction() {
        val navigationAction =
            CardDetailsScreenNavigateOnSpendingLimitActionImpl(mockNavController)
        val spendingLimit: CardSpendingLimit = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(SpendingLimitsSelectChannelScreenEntryParams {
            this.limits = listOf(spendingLimit)
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_spendingLimitsSelectChannel
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }


    @Test
    fun testNeoNavCardDetailsScreenOnGetNewCardAction() {
        val navigationAction = CardDetailsScreenOnGetNewCardActionImpl(mockNavController)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(CardDetailsOnGetNewCardExitParams {
            this.arrangementId = "123"
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_newCard
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }

    @Test
    fun testNeoNavCardDetailsScreenOnInlineAlertButtonAction() {
        val navigationAction = CardDetailsScreenOnInlineAlertButtonActionImpl(mockNavController)
        val card: CardItem = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(CardDetailsOnInlineAlertButtonExitParams {
            this.card = card
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_activateCardCvv
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }


    @Test
    fun testNeoNavCardDetailsScreenOnTravelNoticeAction() {
        val navigationAction = CardDetailsScreenOnTravelNoticeActionImpl(mockNavController)
        val card: CardItem = mockk(relaxed = true)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(CardDetailsOnTravelNoticeExitParams {
            this.cardItems = listOf(card)
        })

        val expectedArgs = bundleOf(
            CardsManagementJourney.INNER_DESTINATION_ARGS to CardsJourneyArgs {
                destinationScreen =
                    Cards.id.cardsManagementJourney_action_cardDetails_to_travelNotice
            }
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_cards_self),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }

    @Test
    fun testNeoNavChangePinSuccessScreenNavigateToCardDetails() {
        val card: CardItem = mockk(relaxed = true)
        val navigationAction = ChangePinSuccessScreenNavigateToCardDetailsImpl(mockNavController)

        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate(ChangePinSuccessScreenExitParams {
            this.card = card
        })
        verify {
            mockNavController.popBackStack()
        }
    }


    @Test
    fun testNeoNavNewCardSuccessScreenOnDoneNavigationAction() {
        val card: CardItem = mockk(relaxed = true)
        val navigationAction = NewCardSuccessScreenOnDoneNavigationActionImpl(mockNavController)

        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate(NewCardSuccessScreenExitParams {
            this.cardItem = card
        })

        verify {
            mockNavController.popBackStack()
        }
    }


    @Test
    fun testNeoNavReplaceCardSuccessScreenDoneNavigationAction() {
        val card: CardItem = mockk(relaxed = true)
        val navigationAction =
            ReplaceCardSuccessScreenDoneNavigationActionImpl(mockNavController)

        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate(ReplaceCardSuccessScreenExitParams {
            this.card = card
        })

        verify {
            mockNavController.popBackStack()
        }
    }


    @Test
    fun testNeoNavRequestPinSuccessScreenOnNextNavigationAction() {
        val card: CardItem = mockk(relaxed = true)
        val navigationAction =
            RequestPinSuccessScreenOnNextNavigationActionImpl(mockNavController)

        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate(RequestPinSuccessScreenExitParams {
            this.card = card
        })

        verify {
            mockNavController.popBackStack()
        }
    }
}