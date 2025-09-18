package com.backbase.android.uitest.screen.contacts_retail

import com.backbase.android.business.journey.contactsmanager.R
import com.backbase.android.uitest.screen.common.swipeUp
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object FormContactsScreen : Screen<FormContactsScreen>() {

    private val nameTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText(R.string.bcm_contact_form_label_name)
            }
        }
    }

    private val accountNumberTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText(R.string.bcm_contact_form_label_account_number)
            }
        }
    }

    private val submitButton = KButton { withText(R.string.bcm_contact_form_button_submit) }
    private val doneButton = KButton { withId(R.id.buttonPrimary) }

    fun fillNameField(contactName: String) {
        nameTextField.replaceText(contactName)
    }

    fun fillAccountNumberField(accountNumber: String) {
        accountNumberTextField.replaceText(accountNumber)
    }

    fun replaceNameField(contactName: String) {
        nameTextField.replaceText(contactName)
    }

    fun replaceAccountNumberField(contactName: String) {
        accountNumberTextField.replaceText(contactName)
    }

    fun tapSaveButton() {
        swipeUp(R.id.listView, 20)
        submitButton.click()
        doneButton.click()
    }
}
