package com.backbase.modelbank.businessbankingapp.tests.contacts.manage_contacts.edit_an_existing_contact

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactDetailScreen
import com.backbase.android.uitest.screen.contacts_business.ContactAccountScreen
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
    subfeature = "Edit an existing contact"
)
class EditAnExistingContact : BaseTest() {

    private val contactAndAccountName = "00" + TestData().randomString(8)
    private val contactAndAccountNameUpdatedName = "000" + TestData().randomString(6)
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
        step("Create a new contact") {
            ContactProvider().createAContactWithOneAccountAndName(contactAndAccountName)
        }
    }

    @Test
    fun editAnExistingContact() = run {
        step("Find contact") {
            ContactListScreen {
                pressBack()
                clickSearchIcon()
            }
            ContactSearchScreen {
                searchWithKeyword(contactAndAccountName)
                clickContactWithIndex(0)
            }
            ContactDetailScreen {
                clickAccountsTab()
                clickFirstAccount()
                clickEditAccountData()
            }
        }
        step("Edit contact") {
            ContactAccountScreen {
                clearFieldsOfForm(arrayOf(1, 2, 4))
                fillInEditAccountForm(
                    contactAndAccountNameUpdatedName,
                    testData.ACCOUNT_NUMBER_UPDATED,
                    testData.BIC_UPDATED
                )
                verifyContactAddressPreviewIsFilledCorrectly(testData.BANK_ADDRESS_RETRIEVED_UPDATED_US)
                pressSubmitButton()
                pressDoneButton()
                pressBack()
            }
        }
        step("Verify contact was edited") {
            ContactListScreen {
                clickSearchIcon()
            }
            ContactSearchScreen {
                searchWithKeyword(contactAndAccountName)
                clickContactWithIndex(0)
            }
            ContactDetailScreen {
                hasAccountNumber(testData.ACCOUNT_NUMBER_UPDATED)
            }
        }
    }
}