package com.backbase.modelbank.businessbankingapp.tests.dashboard.dashboard_tiles.cards_tile

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard tiles",
    subfeature = "Cards tile"
)

class CardsTileTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_cards_tile() = run {
        var cardNumber = ""

        step("Validate Cards tile on the Dashboard screen") {
            flakySafely {
                HeaderTab {
                    tapOnHeaderTabWithText(R.string.bb_dashboard_title)
                }
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
                cardNumber = getCardLast4DigitsFromCardsTile()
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
        step("Navigate back to the Dashboard screen and validate Cards tile") {
            CardDetailsScreen {
                tapBackButton()
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
            }
        }
    }
}