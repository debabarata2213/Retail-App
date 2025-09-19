package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.select_a_contact_while_making_a_payment

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Initiate Payment",
    subfeature = "Select a contact while making a payment"
)
class SelectAContactWhileMakingAPayment: BaseTest() {

    @Test
    fun selectContactWhileMakingSepaPayment() = run {
        val paymentAmount = TestData().randomFloatText
        var fromAccountName = ""
        var toAccountName = ""
        step("Authorize and navigate to transfers") {
            authorize()
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_payments)
            }
        }
        step("Click new transfer button and choose accounts") {
            PaymentsListScreen {
                clickCreateNewPaymentButton()
            }
            PaymentScreen {
                choosePaymentType(PaymentTypeEnum.PAYMENT_WIZARD)
                clickAccountWithIndex(getSufficientAccountIndexWithSpecificCurrency(paymentAmount, TestData.EUR_CURRENCY))
                clickOwnAccountsTab()
                searchAccount(TestData.ACCOUNT_NAME_TO_SELECT)
                clickOwnAccountWithIndex(0)
            }
        }
        step("Fill payment details") {
            InitiatePaymentDetailsScreen {
                fromAccountName = getFromAccountName()
                toAccountName = getToAccountName()
                updateCurrency(TestData.EUR_CURRENCY)
                fillAmount(paymentAmount)
                clickContinueButton()
            }
            PaymentOptionScreen {
                firstToggleHasText("SEPA")
                clickContinueButton()
            }
        }
        step("Validate selected accounts") {
            PaymentReviewScreen {
                hasFromAccountName(fromAccountName)
                hasToAccountName(toAccountName)
            }
        }
    }
}