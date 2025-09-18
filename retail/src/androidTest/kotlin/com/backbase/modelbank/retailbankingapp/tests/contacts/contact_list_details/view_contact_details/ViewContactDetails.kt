package com.backbase.modelbank.retailbankingapp.tests.contacts.contact_list_details.view_contact_details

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
    subfeature = "View contact details"
)
class ViewContactDetails: BaseTest() {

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
    fun viewContactDetails() = run {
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
                flakySafely (20000) {
                    checkContactNameIsDisplayed()
                    checkContactNameWith(contactName)
                    checkContactNameOnCardWith(contactName)
                    checkAccountNumberWith(accountNumber)
                }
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