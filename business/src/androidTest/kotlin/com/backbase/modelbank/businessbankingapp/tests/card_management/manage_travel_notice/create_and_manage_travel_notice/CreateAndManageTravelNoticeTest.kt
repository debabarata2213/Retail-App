package com.backbase.modelbank.businessbankingapp.tests.card_management.manage_travel_notice.create_travel_notice

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeCardSelectionScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeDestinationSelectionScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeDetailsScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeOverviewScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeReviewScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeSuccessScreen
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test
import java.util.Calendar

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Manage travel notice",
    subfeature = "Create and manage travel notice"
)

class CreateAndManageTravelNoticeTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_create_and_manage_travel_notice() = run {
        val destinations = mutableListOf<String>()
        destinations.addAll(listOf("Afghanistan", "Alabama (USA)", "Alaska (USA)"))
        val destinationToRemove = "Alaska (USA)"
        val currentDate = Calendar.getInstance().time
        val contactNumber = (1234567890..9876543210).random().toString()
        var departureDate = ""
        var returnDate = ""
        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely {
                BottomHub {
                    openAccountsHub()
                }
                HeaderTab {
                    tapOnHeaderTabWithText(R.string.bb_cards_tab)
                }
            }
        }

        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(45000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
                activateCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
            }
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(false)
            }
        }

        step("Navigate to the Travel notice screen") {
            CardDetailsScreen {
                tapOnTravelNoticeOption()
            }
        }

        step("Create a Travel notice") {
            TravelNoticeOverviewScreen {
                tapOnCreateNewTravelNoticeToolbarItem()
            }
            TravelNoticeDetailsScreen {
                validateToolbar()
                tapOnSelectDestinationButton()
            }
            TravelNoticeDestinationSelectionScreen {
                checkMultipleTravelDestinationsFromList(destinations)
                tapOnDoneButton()
            }
            TravelNoticeDetailsScreen {
                validateSelectedDestinations(destinations)
                removeDestinationChipWithText(destinationToRemove)
                destinations.remove(destinationToRemove)
                validateSelectedDestinations(destinations)
                tapOnDepartureDateButton()
                validateDayIsDisabledInCalendar(date = currentDate, addDays = -1)
                departureDate = selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 2)
                validateDepartureDateValue(departureDate)
                tapOnReturnDateButton()
                validateDayIsDisabledInCalendar(date = currentDate, addDays = 1)
                returnDate = selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 3)
                validateReturnDateValue(returnDate)
                enterContactNumber(contactNumber)
                validateContactNumberValue(contactNumber)
                tapOnContinueButton()
            }
            TravelNoticeCardSelectionScreen {
                setSelectAllCardsSwitchTo(false)
                cardItemAtPosition(position = 0) {
                    setCardSwitchTo(true)
                    cardNumber = getCardLast4Digits()
                }
                tapOnReview()
            }
            TravelNoticeReviewScreen {
                validateTravelDetailsAndSelectedCardTitles()
                validateDestinations(destinations)
                validateDepartureDate(departureDate)
                validateReturnDate(returnDate)
                validateContactNumber(contactNumber)
                cardItemAtPosition(position = 0) {
                    validateCard()
                    validateCardLast4Digits(cardNumber)
                }
                tapOnCreateTravelNotice()
            }
            TravelNoticeSuccessScreen {
                validateTravelNoticeCreatedSuccessScreen()
                tapOnDoneButton()
            }
        }

        step("Validate the Travel notice after creation") {
            TravelNoticeOverviewScreen {
                hasTravelNoticeList()
                travelNoticeItemWith(contactNumber = contactNumber) {
                    validateTravelNoticeItem()
                    validateDestinations(destinations)
                    validateDates(departureDate, returnDate)
                }
            }
        }
    }
}