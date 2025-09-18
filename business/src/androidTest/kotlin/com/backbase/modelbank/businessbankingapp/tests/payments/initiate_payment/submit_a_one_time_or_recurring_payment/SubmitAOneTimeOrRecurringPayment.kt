package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.submit_a_one_time_or_recurring_payment

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.payeeDetailsScreen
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

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Initiate Payment",
    subfeature = "Submit a one-time or recurring payment"
)
class SubmitAOneTimeOrRecurringPayment: BaseTest() {

    @Test
    fun submitAOneTimePaymentUniversal() = run {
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
                clickNewBeneficiaryButton()
            }
        }
        step("Input new beneficiary details") {
            payeeDetailsScreen {
                fillNewBeneficiaryDetails(
                    TestData.COUNTRY_CODE_NL,
                    TestData.ACCOUNT_NAME_FOREIGN_WIRE,
                    TestData.IBAN,
                    null,
                    null,
                    null
                )
                tapContinue()
            }
        }
        step("Fill payment details") {
            InitiatePaymentDetailsScreen {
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
                enterPasscodeScreenOptional(PASSCODE)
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
    fun submitRecurringPaymentUniversal() = run {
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
                clickNewBeneficiaryButton()
            }
        }
        step("Input new beneficiary details") {
            payeeDetailsScreen {
                fillNewBeneficiaryDetails(
                    TestData.COUNTRY_CODE_NL,
                    TestData.ACCOUNT_NAME_FOREIGN_WIRE,
                    TestData.IBAN,
                    null,
                    null,
                    null
                )
                tapContinue()
            }
        }
        step("Fill payment details") {
            InitiatePaymentDetailsScreen {
                fillAmount(paymentAmount)
                chooseSchedule(opjR.string.business_omnipayments_scheduler_repeat_tab_title)
                clickContinueButton()
            }
            PaymentOptionScreen {
                firstToggleHasText("SEPA")
                clickContinueButton()
            }
            PaymentReviewScreen {
                hasFrequency(R.string.business_omnipayments_daily)
                clickContinue()
            }
            SubmitAndApprovePaymentDialog {
                clickSubmit()
            }
            identityPasscodeScreen {
                enterPasscodeScreenOptional(PASSCODE)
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