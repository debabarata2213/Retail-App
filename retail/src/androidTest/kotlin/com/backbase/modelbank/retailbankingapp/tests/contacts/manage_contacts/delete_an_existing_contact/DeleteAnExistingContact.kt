package com.backbase.modelbank.retailbankingapp.tests.contacts.manage_contacts.delete_an_existing_contact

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
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Manage Contacts",
    subfeature = "Delete an existing contact"
)
class DeleteAnExistingContact: BaseTest() {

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
        step("Find contact") {
            ContactsScreen {
                tapSearchButton()
            }
            ContactSearchScreen {
                searchWithKeyword(contactName)
                clickContactWithIndex(0)
            }
        }
    }

    @Test
    fun deleteExistingContact() = run {
        step("Open contact and click delete") {
            ContactsDetailScreen {
                checkContactNameIsDisplayed()
                checkContactNameWith(contactName)
                tapDeleteButton()
                tapDeleteAlert()
                pressBack()
            }
        }
        step("Check if contact is deleted") {
            ContactsScreen {
                tapSearchButton()
            }
            ContactSearchScreen {
                searchWithKeyword(contactName)
                validateNoResults()
            }
        }
    }
}