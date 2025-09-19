package com.backbase.modelbank.businessbankingapp.tests.contacts.approve_contacts.view_contact_requests_initiated_by_you

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen
import com.backbase.android.uitest.screen.contacts_business.ContactsMyRequests
import com.backbase.android.uitest.screen.contacts_business.ContactsPendingApprovals
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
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
    subfeature = "View contact requests initiated by you"
)
class ViewContactRequestsInitiatedByYou : BaseTest() {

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
    fun viewMyApprovalsListForContacts() = run {
        step("View my approvals list for contacts") {
            ContactListScreen {
                hasApprovalsTile()
                hasContactsList()
                tapApprovalButton()
            }
            ContactsPendingApprovals {
                hasTabs()
                clickMyRequestsTab()
            }
            ContactsMyRequests {
                hasTabs()
                hasMyApprovalsList()
            }
        }
    }
}