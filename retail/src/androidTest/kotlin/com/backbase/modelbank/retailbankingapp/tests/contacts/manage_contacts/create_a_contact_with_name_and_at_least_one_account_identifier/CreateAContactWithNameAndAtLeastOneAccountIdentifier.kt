package com.backbase.modelbank.retailbankingapp.tests.contacts.manage_contacts.create_a_contact_with_name_and_at_least_one_account_identifier

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsDetailScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.FormContactsScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Manage Contacts",
    subfeature = "Create a contact with name and at least one account identifier (account number, phone or email)"
)
class CreateAContactWithNameAndAtLeastOneAccountIdentifier: BaseTest() {

    private val contactName = "00" + TestData().randomString(8)
    private val accountNumber = TestData.ACCOUNT_NUMBER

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
    }

    @Test
    fun createContactWithNameAndAccountNumber() = run {
        step("Adding new contact") {
            ContactsScreen {
                tapAddButton()
            }
            FormContactsScreen {
                fillNameField(contactName)
                fillAccountNumberField(accountNumber)
                tapSaveButton()
            }
            ContactsDetailScreen {
                pressBack()
            }
        }
        step("Assert contact is added") {
            ContactsScreen {
                tapSearchButton()
            }
            ContactSearchScreen {
                searchWithKeyword(contactName)
                validateContactInSearchResult(contactName)
            }
        }
    }

    @After
    fun cleanUp() = run {
        step("Delete contact") {
            ContactSearchScreen {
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