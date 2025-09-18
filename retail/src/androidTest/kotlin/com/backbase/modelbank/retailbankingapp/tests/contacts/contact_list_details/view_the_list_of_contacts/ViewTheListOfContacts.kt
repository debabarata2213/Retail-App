package com.backbase.modelbank.retailbankingapp.tests.contacts.contact_list_details.view_the_list_of_contacts

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsDetailScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.tests.contacts.ContactProvider
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Contact List & Details",
    subfeature = "View the list of contacts"
)
class ViewTheListOfContacts: BaseTest() {

    private val contactName = "00" + TestData().randomString(8)

    @Before
    fun setUp() = run {
        step("Login app and go to contacts") {
            application(appInitializationRule) {
                MainBottomMenuScreen {
                    openAccounts(R.id.retailMoveMoneyTab)
                }
                MoveMoneyScreen {
                    openContacts()
                }
            }
        }
        step("Adding new contact") {
            ContactProvider().createContactWith(contactName, TestData.ACCOUNT_NUMBER)
        }
    }

    @Test
    fun viewTheListOfContacts() = run {
        step("View the list of contacts") {
            ContactsScreen {
                checkSearchButtonIsDisplayed()
                checkCreateContactButtonIsDisplayed()
                checkContactsListHasAtLeastOneResult()
            }
        }
    }

    @After
    fun cleanUp() = run {
        step("Delete contact") {
            ContactsScreen {
                tapSearchButton()
            }
            ContactSearchScreen {
                searchWithKeyword(contactName)
                validateContactInSearchResult(contactName)
                clickContactWithIndex(0)
            }
            ContactsDetailScreen {
                checkContactNameIsDisplayed()
                tapDeleteButton()
                tapDeleteAlert()
            }
        }
    }
}