package com.backbase.modelbank.retailbankingapp.tests.bill_pay

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.billpayssoScreen.BillPaySSOScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Bill Pay")
@TestMapping(
    journey = "Bill Pay",
    feature = "Pay Bills",
    subfeature = "Integration with Paymentus for Bill Pay"
)
class BillPaySSOTest : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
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
    fun test_integration_with_paymentus_for_billpay() =
        run {
            step("Verifying the billpay SSO webview") {
                BillPaySSOScreen {
                    openBillPay()
                    assertBillPayTitle()
                    verifyBillPaySSO()
                }
            }
        }
}
