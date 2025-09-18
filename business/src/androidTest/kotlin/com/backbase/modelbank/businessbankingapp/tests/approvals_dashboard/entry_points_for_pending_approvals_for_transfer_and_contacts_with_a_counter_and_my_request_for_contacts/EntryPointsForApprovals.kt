package com.backbase.modelbank.businessbankingapp.tests.approvals_dashboard.entry_points_for_pending_approvals_for_transfer_and_contacts_with_a_counter_and_my_request_for_contacts

import com.backbase.android.uitest.screen.approvals.ApprovalsTab
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openHomeHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("ApprovalsDashboard")
@TestMapping(
    journey = "Approvals Dashboard",
    feature = "Approvals Overview",
    subfeature = "Entry points for Pending approvals for Transfer and \n" +
            "Contacts with a counter and My request for Contacts"
)
class EntryPointsForApprovals : BaseTest() {

    @Test
    fun testApprovalsDashboardAppearance() = run {
        step("Authorize user") {
            authorize()
        }
        step("Navigate to approvals") {
            bottomHub {
                openHomeHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_approvals_tab)
            }
            ApprovalsTab {
                hasPendingApprovalsForTransfers()
                hasPendingApprovalsForContacts()
                hasMyRequestsForContacts()
            }
        }
    }
}