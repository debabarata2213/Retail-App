package com.backbase.modelbank.retailbankingapp.tests.contacts.manage_contacts.edit_an_existing_contact

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsDetailScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.FormContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.testAccountNumber
import com.backbase.android.uitest.screen.contacts_retail.testContactName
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
    feature = "Manage Contacts",
    subfeature = "Edit an existing contact"
)
class EditAnExistingContact: BaseTest() {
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
        step("Adding new contact") {
            ContactProvider().createContactWith(contactName, accountNumber)
        }
    }

    @Test
    fun editAnExistingContact() =  run {
        step("Find contact") {
            ContactsScreen {
                tapSearchButton()
            }
            ContactSearchScreen {
                searchWithKeyword(contactName)
                clickContactWithIndex(0)
            }
        }
        step("Open contact and validate data") {
            ContactsDetailScreen {
                checkContactNameIsDisplayed()
                checkContactNameWith(contactName)
                checkContactNameOnCardWith(contactName)
                checkAccountNumberWith(accountNumber)
                tapEditButton()
            }
        }
        step("Edit contact data") {
            FormContactsScreen {
                replaceNameField(testContactName)
                replaceAccountNumberField(testAccountNumber)
                tapSaveButton()
            }
        }
        step("Assert contact details") {
            ContactsDetailScreen {
                checkContactNameIsDisplayed()
                checkContactNameWith(testContactName)
                checkContactNameOnCardWith(testContactName)
                checkAccountNumberWith(testAccountNumber)
            }
        }
    }

    @After
    fun cleanUp() = run {
        step("Delete contact") {
            ContactsDetailScreen {
                tapDeleteButton()
                tapDeleteAlert()
            }
        }
    }
}