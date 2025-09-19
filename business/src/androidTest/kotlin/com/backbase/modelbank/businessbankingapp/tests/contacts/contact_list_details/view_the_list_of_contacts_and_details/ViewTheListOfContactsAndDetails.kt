package com.backbase.modelbank.businessbankingapp.tests.contacts.contact_list_details.view_the_list_of_contacts_and_details

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactDetailScreen
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.contacts.ContactProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import com.backbase.android.business.journey.contactsmanager.R as cmjR
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Contact List & Details",
    subfeature = "View the list of contacts and details"
)
class ViewTheListOfContactsAndDetails : BaseTest() {
    private val contactAndAccountName = "00" + TestData().randomString(8)

    @Before
    fun setUp() = run {
        step("Authorize and go to Contacts") {
            authorize(TestData.User.ZERO_APPROVAL_USER_UN)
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
    fun viewTheListOfContactsAndDetails() = run {
        step("View the list of contacts") {
            ContactListScreen {
                pressBack()
                hasSearchField()
                hasCreateNewContactButton()
                hasContactsList()
                hasApprovalsTile()
                hasApprovalsTileTitle(cmjR.string.bcm_pending_approvals_list_tab_all)
                clickContactWithIndex(2)
            }
            ContactDetailScreen {
                hasContactName()
                hasContactInfo()
            }
        }
    }
}