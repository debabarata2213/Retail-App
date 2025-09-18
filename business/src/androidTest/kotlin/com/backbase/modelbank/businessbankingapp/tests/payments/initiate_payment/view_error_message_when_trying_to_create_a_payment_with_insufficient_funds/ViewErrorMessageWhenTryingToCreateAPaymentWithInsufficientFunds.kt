package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.view_error_message_when_trying_to_create_a_payment_with_insufficient_funds

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.approvals.formatter.AmountWithCurrencyFormatter.stripCurrencyFromAmount
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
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
    subfeature = "View error message when trying to create a payment with insufficient funds"
)
class ViewErrorMessageWhenTryingToCreateAPaymentWithInsufficientFunds: BaseTest() {

    @Test
    fun viewErrorMessageWhenTryingToCreateAPaymentWithInsufficientFundsUniversal() = run {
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
                clickAccountWithIndex(0)
                clickOwnAccountsTab()
                searchAccount(TestData.ACCOUNT_NAME_TO_SELECT)
                clickOwnAccountWithIndex(0)
            }
        }
        step("Fill payment details") {
            InitiatePaymentDetailsScreen {
                val balance = getFromAccountBalance()
                fillAmount(getAmountBiggerThanAccountBalance(balance))
                hasInsufficientFundsError()
                clickContinueButton()
                hasInsufficientFundsError()
            }
        }
    }

    private fun getAmountBiggerThanAccountBalance(currentAccountBalance: String): String {
        return (stripCurrencyFromAmount(currentAccountBalance).replace(",","").toDouble() + 1.0).toString()
    }
}