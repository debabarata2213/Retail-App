package com.backbase.android.uitest.screen.retail_payments.sendMoneyToSomeone

import com.backbase.android.retail.journey.payments.R
import io.github.kakaocup.kakao.common.utilities.getResourceString
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object AddRecipientScreen : Screen<AddRecipientScreen>() {

    private val addContactNameTxt = KTextView { withText(R.string.retail_payments_add_contact_step_name_input_title) }
    private val addContactEmailPhoneTxt = KTextView { withText(R.string.retail_payments_add_contact_step_email_phone_input_title) }
    private val addRecipientsNameInput = KEditText { withHint(getResourceString(R.string.retail_payments_add_contact_step_name_input_hint)) }
    private val addContactEmailPhoneInput = KEditText { withHint(getResourceString(R.string.retail_payments_add_contact_step_email_phone_input_hint)) }
    private val addAccountNumberInput = KEditText { withHint(getResourceString(R.string.retail_payments_add_contact_step_account_number_input_hint)) }
    private val saveContactSwitch = KSwitch { withId(R.id.saveContactSwitch) }
    private val continueBtn = KButton { withId(R.id.bottomButton) }

    fun checkIfAddRecipientScreenIsDisplayed() {
        addContactEmailPhoneInput.isDisplayed()
        addContactEmailPhoneTxt.isDisplayed()
        addRecipientsNameInput.isDisplayed()
        addContactNameTxt.isDisplayed()
    }

    fun checkIfAddMoneyToMemberRecipientScreenIsDisplayed() {
        addRecipientsNameInput.isDisplayed()
        addContactNameTxt.isDisplayed()
        addAccountNumberInput.isDisplayed()
    }

    fun enterTextToAddContactNameInputEditText(contactName: String) {
        addRecipientsNameInput.typeText(contactName)
    }

    fun enterTextToAddContactEmailPhoneInputEditText(contactEmail: String) {
        addContactEmailPhoneInput.typeText(contactEmail)
        closeSoftKeyboard()
    }

    fun enterTextToAddContactAccountNumberInputEditText(contactEmail: String) {
        addAccountNumberInput.typeText(contactEmail)
        closeSoftKeyboard()
    }
    fun switchOnSaveContact() {
        saveContactSwitch.click()
    }

    fun clickContinue() {
        continueBtn.click()
    }
}