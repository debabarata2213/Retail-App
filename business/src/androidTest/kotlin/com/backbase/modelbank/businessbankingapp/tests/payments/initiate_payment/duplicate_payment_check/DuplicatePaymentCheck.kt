package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.duplicate_payment_check

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.managepayments.model.PaymentStatus
import com.backbase.android.uitest.screen.omnipayments.DuplicatePaymentScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.PaymentResultScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.android.uitest.screen.omnipayments.payeeDetailsScreen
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
    subfeature = "Duplicate payment check"
)
class DuplicatePaymentCheck : BaseTest() {

    @Test
    fun duplicatePaymentCheckForUniversal() = run {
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
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }

        step("Create second payment") {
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
            InitiatePaymentDetailsScreen {
                updateCurrency(TestData.EUR_CURRENCY)
                fillAmount(paymentAmount)
                clickContinueButton()
            }
            PaymentOptionScreen {
                clickContinueButton()
            }
        }
        step("Validate duplicate payment warning") {
            PaymentReviewScreen {
                hasPotentialDuplicateWarning()
                clickViewDuplicateButton()
            }
            DuplicatePaymentScreen {
                hasPaymentStatus(PaymentStatus.ENTERED.value)
                hasFromAccountName(fromAccountName)
                hasToAccountName(toAccountName)
                pressBack()
            }
        }
        step("Validate if user is able to create payment") {
            PaymentReviewScreen {
                clickContinue()
            }
            SubmitAndApprovePaymentDialog {
                clickSubmit()
            }
            identityPasscodeScreen {
                enterPasscodeScreenOptional(PASSCODE)
            }
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }
    }
}