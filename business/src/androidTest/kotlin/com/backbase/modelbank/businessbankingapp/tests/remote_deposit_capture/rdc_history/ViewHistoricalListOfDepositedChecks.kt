package com.backbase.modelbank.businessbankingapp.tests.remote_deposit_capture.rdc_history

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.BusinessActivity
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.remotedepositcapture.depositCheckScreen
import com.backbase.android.uitest.screen.remotedeposithistory.DepositHistoryCheckImageScreenScreen
import com.backbase.android.uitest.screen.remotedeposithistory.depositHistoryAccountDetailScreen
import com.backbase.android.uitest.screen.remotedeposithistory.depositHistoryCheckImageScreenScreen
import com.backbase.android.uitest.screen.remotedeposithistory.depositHistoryDetailScreen
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@Tag("Remote Deposit Capture")
@TestMapping(
    journey = "Remote Deposit Capture",
    feature = "RDC History",
    subfeature = "View historical list of deposited checks"
)
class ViewHistoricalListOfDepositedChecks : BaseTest() {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<BusinessActivity>()

    @Before
    fun setup() {
        authorize(User.DUAL_APPROVAL_USER_2_USA)
        BottomHub {
            openMoveMoneyHub()
        }
        depositCheckScreen {
            tapOnCheckInNavigationBar()
        }
    }

    @Test
    fun rdc_history_view_historical_list_of_deposited_checks(): Unit = run {
        step("View historical list of deposited checks") {
            depositCheckScreen {
                flakySafely(5000) {
                    tapRDH()
                }
            }
        }
        depositHistoryDetailScreen(composeTestRule) {
            assertPendingSectionExists()
            tapOnFirstItemInTheList()
        }
        step("assert check deposit details") {
            depositHistoryAccountDetailScreen(composeTestRule) {
                assertAccountNumber()
                assertCheckStatus()
                assertCheckNumber()
                assertCheckConfirmationNumber()
                tapOnSeeFrontAndBack()
            }
            depositHistoryCheckImageScreenScreen(composeTestRule) {
                assertFrontImageTitleDisplayed()
                swipeToBackImage()
                assertBackImageTitleDisplayed()
            }
        }
    }
}