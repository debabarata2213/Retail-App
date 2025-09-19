package com.backbase.modelbank.businessbankingapp.tests.contacts.contact_list_details.search_for_a_contact

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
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
    subfeature = "Search for a contact"
)
class SearchForAContact : BaseTest() {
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
    fun searchForAContact() = run {
        step("Search for contact") {
            ContactListScreen {
                pressBack()
                clickSearchIcon()
            }
            ContactSearchScreen {
                searchWithKeyword(contactAndAccountName)
                validateContactInSearchResult(contactAndAccountName)
            }
        }
    }
}