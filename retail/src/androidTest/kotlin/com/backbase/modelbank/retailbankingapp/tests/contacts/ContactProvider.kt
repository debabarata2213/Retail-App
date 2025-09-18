package com.backbase.modelbank.retailbankingapp.tests.contacts

import com.backbase.android.uitest.screen.contacts_retail.ContactsDetailScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.FormContactsScreen

class ContactProvider {

    fun createContactWith(name: String, accountNumber: String) {
        ContactsScreen {
            tapAddButton()
        }
        FormContactsScreen {
            fillNameField(name)
            fillAccountNumberField(accountNumber)
            tapSaveButton()
        }
        ContactsDetailScreen {
            checkContactNameIsDisplayed()
            pressBack()
        }
    }
}