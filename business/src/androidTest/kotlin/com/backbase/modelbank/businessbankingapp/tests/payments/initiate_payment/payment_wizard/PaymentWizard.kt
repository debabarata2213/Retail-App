package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.payment_wizard

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.Companion.INTERNATIONAL_PAYMENT_OPTION
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.payeeDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.business.journey.omnipayments.R as opjR
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentAdditionalOptionsScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.PaymentResultScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Initiate Payment",
    subfeature = "Payment Wizard"
)
class PaymentWizard : BaseTest() {

    val paymentAmount = TestData().randomFloatText

    @Before
    fun setUp() = run {
        step("Authorize and navigate to transfers") {
            authorize()
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_payments)
            }
        }
    }

    @Test
    fun initiateSepaCreditTransfer() = run {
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
    fun initiateInternationalSwiftTransfer() = run {
        val randomAmount = TestData().randomFloatText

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
                    TestData.COUNTRY_CODE_US,
                    TestData.ACCOUNT_NAME_WIZARD,
                    TestData.ACCOUNT_NUMBER,
                    null,
                    TestData.ROUTING_NUMBER,
                    "USBKUS44XXX"
                )
                tapContinue()
            }
        }
        step("Fill Payment details") {
            InitiatePaymentDetailsScreen {
                updateCurrency("USD")
                fillAmount(randomAmount)
                tapContinue()
            }
            PaymentOptionScreen {
                choosePaymentOption(INTERNATIONAL_PAYMENT_OPTION)
                setWhoPayFees(R.string.business_omnipayments_international_charge_bearer_our_title)
                clickContinueButton()
            }
            PaymentAdditionalOptionsScreen {
                hasPurposeOfPaymentField()
                hasMessageToBankField()
                clickContinueButton()
            }
        }
        step("Submit payment") {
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
        step("Validate payment is created") {
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }
    }

    @Test
    fun initiateInternalTransferA2A() = run {
        val randomAmount = TestData().randomFloatText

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
                fillAmount(randomAmount)
                clickContinueButton()
            }
            PaymentOptionScreen {
                firstToggleHasText("SEPA")
                clickContinueButton()
            }
        }
        step("Submit payment") {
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
}