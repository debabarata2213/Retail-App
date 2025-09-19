package com.backbase.modelbank.retailbankingapp.tests.card_management.manage_travel_notice.edit_travel_notice

import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeCardSelectionScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeDestinationSelectionScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeDetailsScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeOverviewScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeReviewScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeSuccessScreen
import com.backbase.android.uitest.screen.cards.travel_notice.TravelNoticeVisualizationScreen
import com.backbase.android.uitest.screen.cards.travel_notice.components.TravelNoticeItem
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test
import java.util.Calendar

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Manage travel notice",
    subfeature = "Edit travel notice"
)

class EditTravelNoticeTest : BaseTest() {

    @Test
    fun test_edit_travel_notice() = run {
        val destinations = mutableListOf<String>()
        val updatedDestinations = mutableListOf<String>()
        updatedDestinations.addAll(listOf("Alabama (USA)", "Alaska (USA)"))
        val currentDate = Calendar.getInstance().time
        val newContactNumber = (1234567890..9876543210).random().toString()
        var contactNumber = (1234567890..9876543210).random().toString()
        var departureDate = ""
        var returnDate = ""
        var cardNumber = ""
        var travelNoticePos = -1

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(60000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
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

        step("Create a Travel notice before editing, if it doesn't exist or has departure date in past") {
            if (TravelNoticeOverviewScreen.hasTravelNoticeList()) {
                travelNoticePos = TravelNoticeItem().getTravelNoticePositionWithDepartureDateInFuture(currentDate)
            }
            if (!TravelNoticeItem(position = travelNoticePos).isExist()) {
                TravelNoticeOverviewScreen {
                    tapOnCreateNewTravelNoticeToolbarItem()
                }
                TravelNoticeDetailsScreen {
                    tapOnSelectDestinationButton()
                }
                TravelNoticeDestinationSelectionScreen {
                    checkTravelDestinationByName("Afghanistan")
                    tapOnDoneButton()
                }
                TravelNoticeDetailsScreen {
                    tapOnDepartureDateButton()
                    selectDayInCalendarAndReturnDateString(date = currentDate, addDays =1)
                    tapOnReturnDateButton()
                    selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 4)
                    enterContactNumber(contactNumber)
                    tapOnContinueButton()
                }
                TravelNoticeCardSelectionScreen {
                    setSelectAllCardsSwitchTo(true)
                    tapOnReview()
                }
                TravelNoticeReviewScreen {
                    tapOnCreateTravelNotice()
                }
                TravelNoticeSuccessScreen {
                    tapOnDoneButton()
                }
                TravelNoticeOverviewScreen {
                    travelNoticeItemWith(contactNumber = contactNumber) {
                        travelNoticePos = getCurrentPosition()
                    }
                }
            }
        }

        step("Edit travel notice") {
            TravelNoticeOverviewScreen {
                travelNoticeItemAt(position = travelNoticePos) {
                    val dates = getDates()
                    destinations.addAll(getDestinationsAsList())
                    departureDate = dates.first
                    returnDate = dates.second
                    contactNumber = getContactNumber()
                    openTravelNotice()
                }

            }
            TravelNoticeVisualizationScreen {
                tapOnEditTravelNotice()
            }
            TravelNoticeDetailsScreen {
                validateSelectedDestinations(destinations)
                validateDepartureDateValue(departureDate)
                validateReturnDateValue(returnDate)
                validateContactNumberValue(contactNumber)
                tapEditDestinationsBtn()
            }
            TravelNoticeDestinationSelectionScreen {
                uncheckMultipleTravelDestinationsFromList(destinations)
                checkMultipleTravelDestinationsFromList(updatedDestinations)
                tapOnDoneButton()
            }
            TravelNoticeDetailsScreen {
                validateSelectedDestinations(updatedDestinations)
                tapOnDepartureDateButton()
                validateDayIsDisabledInCalendar(date = currentDate, addDays = -1)
                departureDate = selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 2)
                validateDepartureDateValue(departureDate)
                tapOnReturnDateButton()
                validateDayIsDisabledInCalendar(date = currentDate, addDays = 1)
                returnDate = selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 3)
                validateReturnDateValue(returnDate)
                enterContactNumber(newContactNumber)
                validateContactNumberValue(newContactNumber)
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
                validateDestinations(updatedDestinations)
                validateDepartureDate(departureDate)
                validateReturnDate(returnDate)
                validateContactNumber(newContactNumber)
                cardItemAtPosition(position = 0) {
                   validateCardLast4Digits(cardNumber)
                }
                tapOnCreateTravelNotice()
            }
            TravelNoticeSuccessScreen {
                validateTravelNoticeEditedSuccessScreen()
                tapOnDoneButton()
            }
            TravelNoticeVisualizationScreen {
                validateTravelDetailsAndSelectedCardTitles()
                validateDestinations(updatedDestinations)
                validateDepartureDate(departureDate)
                validateReturnDate(returnDate)
                validateContactNumber(newContactNumber)
                cardItemAtPosition(position = 0) {
                    validateCard()
                    validateCardLast4Digits(cardNumber)
                }
                tapBackButton()
            }
        }

        step("Check travel notice was updated in the list") {
            TravelNoticeOverviewScreen {
                hasTravelNoticeList()
                travelNoticeItemWith(contactNumber = newContactNumber) {
                    validateTravelNoticeItem()
                    validateDestinations(updatedDestinations)
                    validateDates(departureDate, returnDate)
                }
            }
        }
    }
}