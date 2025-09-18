package com.backbase.modelbank.retailbankingapp.tests.family_banking.cards.block_unblock_card_temporarily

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
    subfeature = "Block/unblock a card temporarily"
)

class BlockUnblockACardTemporarilyFamilyBankingTest : BaseTest() {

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
    fun test_block_unblock_card_temporarily() = run {
        var cardNumber = ""
        var cardStatus = ""
        step("Validate Cards tile on the Participant Dashboard screen") {
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                    cardNumber = getCardLast4DigitsFromCardsTile()
                }
            }
        }
        step("Navigate to the Cards management via Cards tile and lock the card") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                    switchToActiveCard()
                }
                hasTitle()
            }
            CardManagementHelper {
                activateCardIfNeeded(userData.passcode)
            }
            CardDetailsScreen {
                validateCurrentCardNumber(cardNumber)
                setLockUnlockCardSwitchTo(true)
                cardStatus = getCurrentCardLockedStatus()
            }
        }
        step("Navigate back to the Dashboard screen") {
            CardDetailsScreen {
                tapBackButton()
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
                validateBadgeInCardsTile(cardStatus)
            }
        }
        step("Navigate to the Cards management via Cards tile and unlock the card") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    hasTitle()
                }
                validateCurrentCardNumber(cardNumber)
                setLockUnlockCardSwitchTo(false)
                cardStatus = getCurrentCardLockedStatus()
            }
        }
        step("Navigate back to the Dashboard screen") {
            CardDetailsScreen {
                tapBackButton()
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
                validateBadgeInCardsTile(cardStatus, false)
            }
        }
    }
}