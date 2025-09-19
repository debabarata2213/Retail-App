package com.backbase.android.uitest.screen.contacts_business

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.hasSibling
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isRoot
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.business.journey.contactsmanager.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.swipeUp
import com.backbase.android.uitest.screen.common.waitFor
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.containsString
import java.util.concurrent.TimeUnit

object ContactAccountScreen : Screen<ContactAccountScreen>() {

    private val submitButton = KButton { withText(R.string.bcm_contact_form_button_submit) }
    private val searchButton = KButton { withId(R.id.search_button) }
    private val searchTextField = KEditText { withId(R.id.search_src_text) }
    private val doneButton = KButton { withId(R.id.buttonPrimary) }
    private val contactAddressDetails = KTextView {
        withId(R.id.line2TextView)
        isDisplayed()
        hasSibling(
            ViewMatchers.withText(containsString("Bank address (optional)"))
        )
    }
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
    private val accountNameTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText(R.string.bcm_contact_form_label_account_name)
            }
        }
    }

    private val accountNumberTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText(R.string.bcm_account_details_account_number)
            }
        }
    }

    private val branchCodeTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText("Bank branch code (Bank branch code or BIC is required)")
            }
        }
    }

    private val bicTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText("BIC (Bank branch code or BIC is required)")
            }
        }
    }

    private val ibanTextField = KEditText {
        withId(R.id.textInput)
        isDescendantOfA {
            withId(R.id.textInputContainer)
            withDescendant {
                withId(R.id.textInputTitle)
                withText(R.string.bcm_account_details_iban)
            }
        }
    }

    private val countrySelector = KView {
        withId(R.id.textInput)
        withHint("Select bank country")
    }

    private fun setTextToInputField(textToBeTyped: String, index: Int) {
        onView(
            withIndex(
                allOf(
                    withId(R.id.textInput),
                    isDescendantOfA(withId(R.id.textInputLayout))
                ), index
            )
        ).perform(typeText(textToBeTyped))
        hideKeyboard()
        onView(isRoot()).perform(waitFor(250))
    }

    fun fillInCreateContactForm(
        name: String,
        accountName: String,
        bankCountry: String?,
        iban: String?,
        accountNumber: String?,
        branchCode: String?,
        bic: String?
    ) {
        nameTextField.replaceText(name)
        if (!bankCountry.isNullOrEmpty()) { selectCountry(bankCountry) }
        accountNameTextField.replaceText(accountName)
        if (!iban.isNullOrEmpty()) {
            ibanTextField.replaceText(iban)
        }
        if (!accountNumber.isNullOrEmpty()) {
            accountNumberTextField.replaceText(accountNumber)
        }
        if (!branchCode.isNullOrEmpty()) {
            bicTextField.scrollTo()
            branchCodeTextField.replaceText(branchCode)
        }
        if (!bic.isNullOrEmpty()) {
            bicTextField.replaceText(bic)
        }
    }

    fun pressSubmitButton() {
        swipeUp(R.id.listView, 20)
        submitButton.click()
    }

    private fun selectCountry(countryName: String) {
        countrySelector.click()
        searchButton.click()
        searchTextField.typeText(countryName)
        closeSoftKeyboard()
        onView(
            allOf(
                withId(R.id.name),
                withText(countryName)
            )
        ).perform(click())
    }

    fun clearFieldsOfForm(fieldsIndexesToBeDeleted: Array<Int>) {
        waitForView(R.id.textInputLayout, SCREEN_DISPLAY_TIMEOUT, TimeUnit.SECONDS)
        for (i in fieldsIndexesToBeDeleted) {
            onView(
                withIndex(
                    allOf(
                        withId(R.id.textInput),
                        isDescendantOfA(withId(R.id.textInputLayout))
                    ), i
                )
            ).perform(clearText())
        }
    }

    fun fillInEditAccountForm(accountName: String, accountNumber: String, bic: String?) {
        waitForView(R.id.textInputLayout, SCREEN_DISPLAY_TIMEOUT, TimeUnit.SECONDS)
        setTextToInputField(accountName, 1)
        setTextToInputField(accountNumber, 2)
        if (bic != null) {
            setTextToInputField(bic, 4)
        }
    }

    fun pressDoneButton() {
        doneButton.click()
    }

    fun verifyContactAddressPreviewIsFilledCorrectly(contactAddress: String) {
        submitButton.scrollTo()
        contactAddressDetails {
            hasText(contactAddress)
        }
    }

    private const val SCREEN_DISPLAY_TIMEOUT = 5
}