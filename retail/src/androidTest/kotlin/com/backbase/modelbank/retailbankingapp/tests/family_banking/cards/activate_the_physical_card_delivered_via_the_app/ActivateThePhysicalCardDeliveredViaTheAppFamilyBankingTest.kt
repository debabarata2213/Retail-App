package com.backbase.modelbank.retailbankingapp.tests.family_banking.cards.activate_the_physical_card_delivered_via_the_app

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardCvvScreen
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardSuccessScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardProductListScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardSuccessScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Cards",
    subfeature = "Activate the physical card delivered via the app"
)

class ActivateThePhysicalCardDeliveredViaTheAppFamilyBankingTest : BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnParticipantWithName(userData.familyChildName)
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_activate_the_physical_card_delivered_via_the_app_card() = run {

        step("Validate Cards tile on the Participant Dashboard screen") {
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
            }
        }
        step("Navigate to the Cards management via Cards tile") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                }
                hasTitle()
            }
        }

        step("Order new junior card if needed") {
            if (!CardDetailsScreen.switchToCardWithStatus(TestData.CardStatus.INACTIVE)) {
                CardDetailsScreen {
                    tapOnNewCardProductButton()
                }
                NewCardProductListScreen {
                    switchToCardProduct("Backbase Under 18s")
                    tapOnGetCardButton()
                }
                NewCardAddressConfirmationScreen {
                    tapOnOrderNewCardButton()
                }
                IdentityPasscodeScreen {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(userData.passcode)
                }
                NewCardSuccessScreen {
                    tapOnDoneButton()
                }
            }
        }
        step("Activate new card") {
            CardDetailsScreen {
                validateInactiveCardAlert()
                tapActivateCard()
            }
            ActivateCardCvvScreen {
                validateActivateCardScreen()
                enterCvv(TestData.CardInfo.CVV)
                tapActivateButton()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(userData.passcode)
                }
            }
            ActivateCardSuccessScreen {
                validateCardActivatedSuccessScreen()
                tapOnDoneButton()
            }
        }
        step("Validate the card is active") {
            CardDetailsScreen {
                validateCardStatus(TestData.CardStatus.ACTIVE)
                validateInlineAlertIsNotDisplayed()
            }
        }
    }
}