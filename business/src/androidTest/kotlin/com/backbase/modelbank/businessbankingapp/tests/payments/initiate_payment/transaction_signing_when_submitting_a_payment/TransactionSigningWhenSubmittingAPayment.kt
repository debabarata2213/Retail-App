package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.transaction_signing_when_submitting_a_payment

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.PaymentResultScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.business.journey.omnipayments.R as opjR
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test
import kotlin.random.Random

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Initiate Payment",
    subfeature = "Transaction Signing when submitting a payment"
)
class TransactionSigningWhenSubmittingAPayment: BaseTest() {

    @Test
    fun transactionSigningWhenSubmittingAPaymentUniversal() = run {
        //precondition - amount > 1000
        val paymentAmount =
            String.format("%.2f", PaymentScreen.MIN_PAYMENT_AMOUNT_FOR_TS + Random.nextFloat())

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
                updateCurrency(TestData.EUR_CURRENCY)
                fillAmount(paymentAmount)
                clickContinueButton()
            }
            PaymentOptionScreen {
                firstToggleHasText("SEPA")
                clickContinueButton()
            }
            PaymentReviewScreen {
                clickContinue()
            }
            SubmitAndApprovePaymentDialog {
                clickSubmit()
            }
            identityPasscodeScreen {
                enterPasscodeScreen(PASSCODE)
            }
        }
        step("Validate payment is submitted") {
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }
    }

    @Test
    fun transactionSigningShouldNotAppearWhenSubmittingAPaymentUniversal() = run {
        //precondition - amount < 1000
        val paymentAmount = TestData().randomFloatText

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
                updateCurrency(TestData.EUR_CURRENCY)
                fillAmount(paymentAmount)
                clickContinueButton()
            }
            PaymentOptionScreen {
                firstToggleHasText("SEPA")
                clickContinueButton()
            }
            PaymentReviewScreen {
                clickContinue()
            }
            SubmitAndApprovePaymentDialog {
                clickSubmit()
            }
        }
        step("Validate payment is submitted") {
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }
    }
}