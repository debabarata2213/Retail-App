package com.backbase.modelbank.businessbankingapp.tests.card_management.manage_travel_notice.delete_travel_notice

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
    subfeature = "Delete travel notice"
)

class DeleteTravelNoticeTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_delete_travel_notice() = run {
        val travelNoticePos = 0
        val currentDate = Calendar.getInstance().time
        var departureDate = ""
        var returnDate = ""
        var contactNumber = (1234567890..9876543210).random().toString()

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

        step("Create a Travel notice before deleting, if it doesn't exist") {
            if (!TravelNoticeOverviewScreen.hasTravelNoticeList()) {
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
                    selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 1)
                    tapOnReturnDateButton()
                    selectDayInCalendarAndReturnDateString(date = currentDate, addDays = 3)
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
            }
        }

        step("Delete travel notice") {
            TravelNoticeOverviewScreen {
                travelNoticeItemAt(position = travelNoticePos) {
                    val dates = getDates()
                    departureDate = dates.first
                    returnDate = dates.second
                    contactNumber = getContactNumber()
                    tapOnDeleteButton()
                }
                hasDeleteDialogWarning()
                tapOnDeleteDialogAction()
                validateIfTravelNoticeIsDeleted(departureDate, returnDate, contactNumber)
            }
        }
    }
}