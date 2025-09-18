package com.backbase.modelbank.businessbankingapp.tests.payments.initiate_payment.business_calendar

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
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
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Initiate Payment",
    subfeature = "Business Calendar"
)
class BusinessCalendar: BaseTest()  {

    @Test
    fun createPaymentWithHolidayDateForUniversal() = run {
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
        step("Fill payment details with holiday date") {
            InitiatePaymentDetailsScreen {
                fillAmount(paymentAmount)
                chooseSchedule(opjR.string.business_omnipayments_scheduler_schedule_tab_title)
                setScheduleDate(getHolidayDate())
                clickContinueButton()
            }
        }
        step("Validate user cannot proceed with payment creation") {
            PaymentReviewScreen {
                hasBankCalendarAlert()
                hasBankCalendarError()
                hasBankCalendarErrorTitle(NO_OPTIONS_TITLE)
                hasBankCalendarErrorMessage(NO_OPTIONS_MESSAGE)
                clickContinue()
                hasBankCalendarAlert()
                hasBankCalendarError()
            }
        }
    }

    private fun getHolidayDate(): LocalDate {
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val year = LocalDate.now().year
        val date = LocalDate.parse("25-12-$year", formatter)
        return date
    }

    companion object {
        private const val NO_OPTIONS_TITLE = "No transfer options available"
        private const val NO_OPTIONS_MESSAGE = "Go back to select a different execution date"
    }

}