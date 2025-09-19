package com.backbase.modelbank.retailbankingapp.tests.family_banking.cards.view_details_of_a_specific_card

import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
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
    subfeature = "View details of a specific card"
)

class ViewDetailsOfASpecificCardFamilyBankingTest : BaseTest() {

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
    fun test_view_details_of_a_specific_card() = run {
        var cardNumber = ""

        step("Validate Cards tile on the Participant Dashboard screen") {
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                    cardNumber = getCardLast4DigitsFromCardsTile()
                }
            }
        }
        step("Navigate to the Cards management via the Cards tile and validate the displayed card") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                    hasTitle()
                }
            }
            CardDetailsScreen {
                validateCurrentCardNumber(cardNumber)
            }
        }
        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(60000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                activateCardIfNeeded(userData.passcode)
            }
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(false)
            }
        }
        step("View and validate details of a specific card") {
            CardDetailsScreen {
                checkCurrentCardView()
                checkCardOptionsForActiveCard()
            }
        }
    }
}