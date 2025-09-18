package com.backbase.modelbank.businessbankingapp.tests.contacts.approve_contacts.view_pending_approvals_list_for_contacts

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.approvals.ApprovalsTab
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.contacts_business.ContactsPendingApprovals
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openHomeHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.contacts.ContactProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Contact List & Details",
    subfeature = "View pending approvals list for contacts"
)
class ViewPendingApprovalsListForContacts : BaseTest() {

    private val contactAndAccountName = "00" + TestData().randomString(8)

    @Before
    fun setUp() = run {
        step("Navigating to list") {
            authorize(TestData.User.DUAL_APPROVAL_USER_2_UN)
            BottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_contacts)
            }
        }
        step("Create a new contact") {
            ContactProvider().createAContactWithOneAccountAndName(contactAndAccountName)
        }
    }

    @Test
    fun viewPendingApprovalsListForContacts() = run {
        step("View pending approvals list for contacts") {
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
                tapOnPendingApprovalsContacts()
            }
            ContactsPendingApprovals {
                hasPendingApprovalsList()
            }
        }
    }
}