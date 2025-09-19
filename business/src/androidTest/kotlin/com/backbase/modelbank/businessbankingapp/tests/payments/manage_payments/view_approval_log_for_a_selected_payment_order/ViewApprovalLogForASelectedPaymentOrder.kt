package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.view_approval_log_for_a_selected_payment_order

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.ApproveRejectCommentScreen
import com.backbase.android.uitest.screen.managepayments.ConfirmationScreen
import com.backbase.android.uitest.screen.managepayments.PaymentDetailsScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsFilterScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.managepayments.model.PaymentStatus
import com.backbase.android.uitest.screen.omnipayments.model.FilterSchedule
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.helpers.PaymentsProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal
import java.time.LocalDate.now

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Manage Payments",
    subfeature = "View Approval log for a selected payment order"
)
class ViewApprovalLogForASelectedPaymentOrder: BaseTest() {

    private val today = now()
    private lateinit var paymentAmount: String
    private lateinit var amount : BigDecimal

    @Before
    fun addPayment() = run {
        paymentAmount = TestData().randomFloatText
        amount = BigDecimal(paymentAmount)

        step("Create a payment") {
            authorize()
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_payments)
            }
            PaymentsProvider().createPaymentWithAmount(paymentAmount)
        }

        step("Find payment") {
            PaymentsListScreen {
                clickFilter()
            }
            PaymentsFilterScreen {
                setSchedule(FilterSchedule.ONE_OFF)
                setDateFrom(today)
                setAmountMin(amount)
                setAmountMax(amount)
                clickShowResults()
            }
            PaymentsListScreen {
                clickPaymentWithIndex(1)
            }
        }
        step("Approve payment") {
            PaymentDetailsScreen {
                hasStatus(PaymentStatus.ENTERED)
                clickApprove()
            }
            ApproveRejectCommentScreen {
                typeComment("LGTM")
                clickConfirmApprove()
            }
            identityPasscodeScreen {
                flakySafely(20000) {
                    enterPasscodeScreen(PASSCODE)
                }
            }
            ConfirmationScreen {
                clickDone()
            }
        }
    }

    @Test
    fun viewApprovalLogForSelectedPayment() = run {
        step("Open this payment") {
            PaymentsListScreen {
                flakySafely(20000) {
                    clickPaymentWithIndex(1)
                }
            }
            PaymentDetailsScreen {
                hasApprovalLogRows(2)
                hasApprovalLogCommentAtPosition(0, "LGTM")
                hasApprovalLogTitleAtPosition(1, "Waiting for further approval(s)")
            }
        }
    }
}