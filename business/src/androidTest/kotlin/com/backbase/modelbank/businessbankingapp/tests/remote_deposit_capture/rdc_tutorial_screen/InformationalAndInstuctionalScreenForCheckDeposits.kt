package com.backbase.modelbank.businessbankingapp.tests.remote_deposit_capture.rdc_tutorial_screen

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.uitest.screen.TestData.Companion.Deposit_AMOUNT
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
    feature = "RDC Tutorial Screen",
    subfeature = "Informational and Instuctional screen for check"
)
class InformationalAndInstuctionalScreenForCheckDeposits : BaseTest() {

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
    fun rdc_informational_and_instuctional_screen_for_check_deposits() {
        run {
            step("assert tutorial screen is displayed") {
                depositCheckScreen {
                    tapOnDepositCheck()
                    flakySafely(timeoutMs = 30000) {
                        assertTutorialScreenTitle()
                        assertBeginDepositButton()
                    }
                }
            }
        }
    }
}
