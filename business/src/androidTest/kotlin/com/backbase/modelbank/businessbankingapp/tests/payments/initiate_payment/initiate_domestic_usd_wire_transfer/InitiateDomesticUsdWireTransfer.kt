package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.initiate_domestic_usd_wire_transfer

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.Companion.BENEFICIARY_SEARCH_PHRASE
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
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
    subfeature = "Initiate domestic USD wire transfer"
)
class InitiateDomesticUsdWireTransfer : BaseTest() {

    @Test
    fun initiateDomesticUsdWireTransfer() = run {
        val randomAmount = TestData().randomFloatText
        step("Authorize and navigate to transfers") {
            authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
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
                choosePaymentType(PaymentTypeEnum.DOMESTIC_WIRE)
                clickAccountWithIndex(getSufficientAccountIndexWithSpecificCurrency(randomAmount, TestData.USD_CURRENCY))
                clickContactForDomesticWireWithName(BENEFICIARY_SEARCH_PHRASE)
            }
            payeeDetailsScreen {
                tapContinue()
            }
        }
        step("Fill Payment details") {
            InitiatePaymentDetailsScreen {
                fillAmount(randomAmount)
                tapContinue()
            }
            PaymentReviewScreen {
                clickContinue()
            }
            identityPasscodeScreen {
                enterPasscodeScreenOptional(PASSCODE)
            }
        }
        step("Validate payment is added") {
            PaymentResultScreen {
                hasTitle(opjR.string.business_omnipayments_result_screen_payment_successful_title)
                clickDoneButton()
            }
        }
    }
}
