package com.backbase.modelbank.retailbankingapp.tests.remote_deposit_capture.rdc_limits

import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.remotedepositcapture.EmulatedImageCaptureAction
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositJourneyConstants
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositMenuScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.DepositCheckForm
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.DepositCheckResultScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.DepositCheckReviewScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.DepositCheckToAccountScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.TestDepositItemState
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * UI tests for
 * [Remote Deposit Capture](https://community.backbase.com/documentation/Retail-Apps-USA/latest/rdc_overview) journey.
 */
@Tag("Remote Deposit Capture (RDC)")
@TestMapping(
    journey = "Remote Deposit Capture (RDC)",
    feature = "RDC limits",
    subfeature = "View error messages when RDC limits are exceeded"
)
class ViewErrorMessagesWhenRdcLimitsAreExceeded : BaseTest() {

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
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            MoveMoneyScreen {
                openDepositCheck()
            }
            DepositMenuScreen {
                openDepositACheck()
            }
            loadKoinModules(testModule)
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }
    @Test
    fun rdc_limits_view_error_messages_when_RDC_limits_are_exceeded() {
        testDepositItemState.apply {
            isLimitExceed = true
        }
        run {
            step("User taps on Begin check deposit on the Tutorial screen") {
                DepositMenuScreen {
                    flakySafely(timeoutMs = 20000) {
                        tapOnBeginDeposit()
                    }
                }
            }
            step("User selects an account from the list") {
                DepositCheckToAccountScreen {
                    flakySafely(timeoutMs = 10000) {
                        selectFirstAccount()
                        tapContinue()
                    }
                }
            }
            step("User enters an amount in the Amount field") {
                DepositCheckForm {
                    flakySafely(timeoutMs = 10000) {
                        fillAmount(DepositJourneyConstants.checkMaximumAmount)
                    }
                }
            }
            step("User upload the valid front and back of the check") {
                DepositCheckForm {
                    tapCaptureFront()
                    selectVerifiedCheck()
                    tapCaptureBack()
                    selectVerifiedCheck()
                }
            }
            step("User taps on the 'Verify check' button") {
                DepositCheckForm {
                    tapVerify()
                }
            }
            step("User taps the 'Confirm and deposit' button in review screen") {
                DepositCheckReviewScreen {
                    flakySafely(timeoutMs = 30000) {
                        tapConfirmAndDeposit()
                    }
                }
            }
            DepositCheckResultScreen {
                step("assert check deposit failed error message is displayed") {
                    flakySafely(timeoutMs = 30000) {
                        assertIsLimitErrorMessageDisplayed()
                    }
                }
            }
        }
    }
}