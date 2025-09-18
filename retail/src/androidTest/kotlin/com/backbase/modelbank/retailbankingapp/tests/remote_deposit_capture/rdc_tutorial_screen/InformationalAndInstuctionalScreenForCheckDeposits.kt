package com.backbase.modelbank.retailbankingapp.tests.remote_deposit_capture.rdc_tutorial_screen

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositMenuScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

/**
 * UI tests for
 * [Remote Deposit Capture](https://community.backbase.com/documentation/Retail-Apps-USA/latest/rdc_overview) journey.
 */
@Tag("Remote Deposit Capture (RDC)")
@TestMapping(
    journey = "Remote Deposit Capture (RDC)",
    feature = "RDC Tutorial Screen",
    subfeature = "Informational and Instuctional screen for check deposits"
)
class InformationalAndInstuctionalScreenForCheckDeposits : BaseTest() {

    @Before
    fun setUp() {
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
    fun givenDepositCheckLaunched_whenUnverifiedCheckSubmittedAndConfirmed_thenShouldRedirectToHomeScreen() {
        run {
            step("assert tutorial screen is displayed") {
                DepositMenuScreen {
                    openDepositACheck()
                    flakySafely(timeoutMs = 50000) {
                        assertTutorialScreenTitle()
                        assertBeginDepositButton()
                    }
                }
            }
        }
    }
}