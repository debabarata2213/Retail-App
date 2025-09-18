package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.helpers

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentResultScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.android.business.journey.omnipayments.R as opjR

class PaymentsProvider {

    fun createPaymentWithAmount(paymentAmount: String) {
        PaymentsListScreen {
            clickCreateNewPaymentButton()
        }
        PaymentScreen {
            choosePaymentType(PaymentTypeEnum.PAYMENT_WIZARD)
            clickAccountWithIndex(getSufficientAccountIndexWithSpecificCurrency(paymentAmount, "EUR"))
            clickOwnAccountsTab()
            searchAccount(TestData.ACCOUNT_NAME_TO_SELECT)
            clickOwnAccountWithIndex(0)
        }
        InitiatePaymentDetailsScreen {
            fillAmount(paymentAmount)
            tapContinue()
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
}