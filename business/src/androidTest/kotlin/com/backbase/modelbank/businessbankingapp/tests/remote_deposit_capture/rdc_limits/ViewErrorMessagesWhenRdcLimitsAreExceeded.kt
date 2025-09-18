package com.backbase.modelbank.businessbankingapp.tests.remote_deposit_capture.rdc_limits

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.uitest.screen.TestData.Companion.Deposit_AMOUNT_Max
import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.remotedepositcapture.DepositCheckUnverifiedCheckScreen
import com.backbase.android.uitest.screen.remotedepositcapture.EmulatedImageCaptureAction
import com.backbase.android.uitest.screen.remotedepositcapture.TestDepositItemState
import com.backbase.android.uitest.screen.remotedepositcapture.depositCheckScreen
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

@Tag("Remote Deposit Capture")
@TestMapping(
    journey = "Remote Deposit Capture",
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
    fun setup() {
            authorize(User.DUAL_APPROVAL_USER_2_USA)
        loadKoinModules(testModule)
        BottomHub {
            openMoveMoneyHub()
        }
        depositCheckScreen {
            tapOnCheckInNavigationBar()
        }
    }

    @After
    fun tearDown() {
        unloadKoinModules(testModule)
    }

    @Test
    fun rdc_limits_view_error_messages_when_RDC_limits_are_exceeded(): Unit =
        run {
            step("user taps on the 'Deposit a check' button in the Checks tab menu") {
                depositCheckScreen {
                    flakySafely(timeoutMs = 50000) {
                        tapOnDepositCheck()
                    }
                }
            }
            step("User taps on Begin check deposit on the Tutorial screen") {
                depositCheckScreen {
                    tapOnBeginDeposit()
                }
            }
            step("User selects an account from the list") {
                depositCheckScreen {
                    flakySafely(timeoutMs = 10000) {
                        tapOnFirstAccount()
                        tapContinue()
                    }
                }
            }
            step("User enters an amount in the Amount field") {
                depositCheckScreen {
                    flakySafely(timeoutMs = 10000) {
                        fillAmount(Deposit_AMOUNT_Max)
                    }
                }
            }
            step("User upload the valid front and back of the check") {
                depositCheckScreen {
                    tapCaptureFront()
                    selectVerifiedCheck()
                    tapCaptureBack()
                    selectVerifiedCheck()
                }
            }
            step("User taps on the 'Verify check' button") {
                depositCheckScreen {
                    tapVerify()
                }
            }
            step("User taps the 'Confirm and deposit' button in review screen") {
                DepositCheckUnverifiedCheckScreen {
                    flakySafely(timeoutMs = 30000) {
                        tapConfirmAndDepositButton()
                    }
                }
            }
            step("assert check deposit failed error message is displayed") {
                depositCheckScreen {
                    flakySafely(timeoutMs = 30000) {
                        assertIsLimitErrorMessageDisplayed()
                    }
                }
            }
        }
}
