package com.backbase.modelbank.businessbankingapp.tests.contacts

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.contacts_business.ContactAccountScreen
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen

class ContactProvider {

    private val testData = TestData

    fun createAContactWithOneAccountAndName(accountName: String) {
        ContactListScreen {
            tapAddButton()
        }
        ContactAccountScreen {
            fillInCreateContactForm(
                accountName,
                accountName,
                testData.BANK_COUNTRY,
                null,
                testData.ACCOUNT_NUMBER,
                testData.BRANCH_CODE,
                null
            )
            verifyContactAddressPreviewIsFilledCorrectly(testData.BANK_ADDRESS_RETRIEVED_US)
        }
        ContactAccountScreen {
            pressSubmitButton()
            pressDoneButton()
        }
    }
}