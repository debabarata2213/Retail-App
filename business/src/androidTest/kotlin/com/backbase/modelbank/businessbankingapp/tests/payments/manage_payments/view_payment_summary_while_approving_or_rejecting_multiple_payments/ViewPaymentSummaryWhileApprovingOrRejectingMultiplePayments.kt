package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.view_payment_summary_while_approving_or_rejecting_multiple_payments

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.approvals.ApprovalsScreen
import com.backbase.android.uitest.screen.approvals.ApprovalsTab
import com.backbase.android.uitest.screen.approvals.BulkApproveSummaryScreen
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openHomeHub
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.helpers.PaymentsProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Manage Payments",
    subfeature = "View payment summary while approving or rejecting multiple payments"
)
class ViewPaymentSummaryWhileApprovingOrRejectingMultiplePayments: BaseTest() {

    @Before
    fun addPayment() = run {
        step("Create payments") {
            authorize()
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_payments)
            }
            PaymentsProvider().createPaymentWithAmount(TestData().randomFloatText)
            PaymentsProvider().createPaymentWithAmount(TestData().randomFloatText)
        }
    }

    @Test
    fun viewApprovalsSummary() = run {
        step("Navigate to approvals") {
            bottomHub {
                openHomeHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_approvals_tab)
            }
            ApprovalsTab {
                tapOnPendingApprovalsTransfers()
            }
        }
        step("Choose payments to approve") {
            ApprovalsScreen {
                flakySafely(15000) {
                    clickSelectMenuItem()
                }
                tapOnPaymentWith(0)
                tapOnPaymentWith(1)
                tapApproveButton()
            }
        }
        step("Confirm approval action") {
            BulkApproveSummaryScreen {
                hasTitle("Review approvals")
                hasTotalHeader()
            }
        }
    }
}