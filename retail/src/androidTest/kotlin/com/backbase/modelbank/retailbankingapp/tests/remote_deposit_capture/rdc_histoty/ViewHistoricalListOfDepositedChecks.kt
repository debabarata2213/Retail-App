package com.backbase.modelbank.retailbankingapp.tests.remote_deposit_capture.rdc_history

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryConfiguration
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.remotedepositcapture.EmulatedImageCaptureAction
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositJourneyConstants
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositMenuScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.TestDepositItemState
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory.depositHistoryCheckImageScreenScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory.depositHistoryDetailScreenScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory.depositHistoryListScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module
import java.time.OffsetDateTime

/**
 * Created by Backbase R&D B.V. on 20/01/2023.
 *
 * UI tests for
 * [Remote Deposit History](https://community.backbase.com/documentation/Retail-Banking/latest/native_rdc) journey.
 */

@Tag("Remote Deposit Capture (RDC)")
@TestMapping(
    journey = "Remote Deposit Capture (RDC)",
    feature = "RDC History",
    subfeature = "View historical list of deposited checks"
)
@RunWith(AndroidJUnit4::class)
class ViewHistoricalListOfDepositedChecks : BaseTest() {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<RetailActivity>()

    private var testDepositItemState = TestDepositItemState()
    private val testModule: Module = module {
        scope<RdcJourneyScope> {
            scoped {
                testDepositItemState
            }
            scoped<DepositImageCaptureAction> {
                EmulatedImageCaptureAction()
            }
        }
    }

    @Before
    fun setUp() {
        loadKoinModules(testModule)
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            MoveMoneyScreen {
                openDepositCheck()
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
    fun rdc_history_view_historical_list_of_deposited_checks() {
        val config = RemoteDepositHistoryConfiguration { }
        run {
            step("View historical list of deposited checks") {
                DepositMenuScreen {
                    openDepositHistory()
                }
                depositHistoryListScreen(composeTestRule) {
                    assertDepositHistoryTitleExists()
                    assertPendingSectionExists()
                    assertDepositHistoryItemExists(
                        DepositJourneyConstants.checkAmount3.toString(),
                        OffsetDateTime.now()
                            .format(config.historyListScreenConfiguration.dateFormatter)
                    )
                    tapOnFirstItemInTheList()
                }
                depositHistoryDetailScreenScreen(composeTestRule) {
                    step("assert check deposit details") {
                        assertAccountNumberDisplayed()
                        assertAmountIsDisplayed(DepositJourneyConstants.checkAmount3.toString())
                        assertPendingBadgeDisplayed()
                        assertDateOfSubmissionDisplayed(
                            OffsetDateTime.now()
                                .format(config.historyListScreenConfiguration.dateFormatter)
                        )
                        assertConfirmationNumberIsDisplayed()
                        assertCheckNumberIsDisplayed()

                        tapOnSeeFrontAndBack()
                    }
                }
                depositHistoryCheckImageScreenScreen(composeTestRule) {
                    assertFrontImageTitleDisplayed()
                    assertNavBackButtonIsDisplayed()
                    swipeToBackImage()
                    assertBackImageTitleDisplayed()
                }
            }
        }
    }
}