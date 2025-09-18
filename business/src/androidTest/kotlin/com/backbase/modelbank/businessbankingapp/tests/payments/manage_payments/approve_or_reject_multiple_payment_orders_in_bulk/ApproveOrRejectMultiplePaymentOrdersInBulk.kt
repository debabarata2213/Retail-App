package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.approve_or_reject_multiple_payment_orders_in_bulk

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.Companion.BULK_APPROVAL_SUCCESS
import com.backbase.android.uitest.screen.approvals.ApprovalsScreen
import com.backbase.android.uitest.screen.approvals.ApprovalsTab
import com.backbase.android.uitest.screen.approvals.BulkApproveSummaryScreen
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.managepayments.ApproveRejectCommentScreen
import com.backbase.android.uitest.screen.managepayments.ConfirmationScreen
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
    subfeature = "Approve or reject multiple payments orders in bulk"
)
//TODO this test will not work because TS is always ON on modelbank
class ApproveOrRejectMultiplePaymentOrdersInBulk: BaseTest() {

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

//    @Test
    fun approveMultiplePaymentsInBulk() = run {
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
                clickSelectMenuItem()
                tapOnPaymentWith(0)
                tapOnPaymentWith(1)
                tapApproveButton()
            }
        }
        step("Confirm approval action") {
            BulkApproveSummaryScreen {
                clickConfirmApprovalButton()
            }
            ApproveRejectCommentScreen {
                    hasSubtitle()
                    clickConfirmApprove()
            }
//            identityPasscodeScreen {
//                flakySafely(20000) {
//                    enterPasscodeScreen(PASSCODE)
//                }
//            }
        }
        step("Validate payments are approved") {
            ConfirmationScreen {
                flakySafely(20000) {
                    hasTitle(BULK_APPROVAL_SUCCESS)
                    clickDone()
                }
            }
        }
        step("Validate approvals screen is displayed") {
            ApprovalsScreen {
                hasSelectButton()
            }
        }
    }
}