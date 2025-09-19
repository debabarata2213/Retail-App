package com.backbase.modelbank.businessbankingapp.tests.contacts.manage_contacts.create_a_contact_with_one_or_multiple_accounts

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactDetailScreen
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
    feature = "Manage Contacts",
    subfeature = "Create a contact with one or multiple accounts"
)
class CreateAContactWithOneOrMultipleAccounts : BaseTest() {

    private val contactAndAccountName = "00" + TestData().randomString(8)
    private val testData = TestData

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
    }

    @Test
    fun createAContactWithOneAccount() = run {
        step("Create a new contact") {
            ContactProvider().createAContactWithOneAccountAndName(contactAndAccountName)
        }
        step("Verify contact data") {
            ContactListScreen {
                pressBack()
                clickSearchIcon()
            }
            ContactSearchScreen {
                searchWithKeyword(contactAndAccountName)
                clickContactWithIndex(0)
            }
            ContactDetailScreen {
                hasAccountNumber(testData.ACCOUNT_NUMBER)
            }
        }
    }
}