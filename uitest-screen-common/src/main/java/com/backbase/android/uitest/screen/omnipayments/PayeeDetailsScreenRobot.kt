package com.backbase.android.uitest.screen.omnipayments

import androidx.test.espresso.Espresso.closeSoftKeyboard
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.business.journey.omnipayments.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.waitForView
import com.backbase.android.uitest.screen.omnipayments.model.BeneficiaryDetailsField
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.edit.KTextInputLayout
import org.hamcrest.CoreMatchers.allOf
import java.util.concurrent.TimeUnit.SECONDS
import com.backbase.android.business.journey.omnipayments.R as omniPaymentsR

fun payeeDetailsScreen(
    func: PayeeDetailsScreenRobot.() -> Unit
) = PayeeDetailsScreenRobot().apply {
    func()
}

class PayeeDetailsScreenRobot {

    private fun getFieldValue(field: BeneficiaryDetailsField): String {
        val beneficiaryField = KEditText {
            withId(omniPaymentsR.id.inlineTextInput)
            isDescendantOfA {
                withId(omniPaymentsR.id.inlineTextInputLayout)
                withSibling {
                    withText(field.fieldName)
                }
            }
        }
        return beneficiaryField.view.interaction.getText()
    }

    fun inputField(field: BeneficiaryDetailsField, text: String) {
        val beneficiaryField = KTextInputLayout {
            withId(omniPaymentsR.id.inlineTextInput)
            isDescendantOfA {
                withId(omniPaymentsR.id.inlineTextInputLayout)
                withSibling {
                    withText(field.fieldName)
                }
            }
        }
        beneficiaryField.scrollTo()
        beneficiaryField.view.interaction.perform(clearText())
        beneficiaryField.view.interaction.perform(typeText(text))
        hideKeyboard()
    }

    fun updateAccountNumberNoSpace() {
        val field = BeneficiaryDetailsField.ACCOUNT_NUMBER
        val fixedAccountNumber = getFieldValue(field).replace(" ", "")
        inputField(field, fixedAccountNumber)
    }

    fun tapContinue() {
        clickOnViewWithId(omniPaymentsR.id.continueButton)
    }

    fun fillNewBeneficiaryDetails(
        countryCode: String?,
        accountName: String,
        accountNumber: String?,
        IBAN: String?,
        routingNumber: String?,
        swiftCode: String?
    ) {
        if (!countryCode.isNullOrEmpty()) {
            waitForView(R.id.countryInput, SCREEN_TIMEOUT, SECONDS)
            onView(withId(omniPaymentsR.id.countryInput)).perform(click())
            waitForView(R.id.sanctionedListView, SCREEN_TIMEOUT, SECONDS)
            onView(withId(omniPaymentsR.id.action_menu_search)).perform(click())
            onView(withId(omniPaymentsR.id.search_src_text)).perform(typeText(countryCode))
            closeSoftKeyboard()
            onView(allOf(withId(omniPaymentsR.id.subtitle), withText(countryCode))).perform(click())
        }
        inputField(BeneficiaryDetailsField.NAME, accountName)
        if (!accountNumber.isNullOrEmpty()) {
            inputField(BeneficiaryDetailsField.ACCOUNT_NUMBER, accountNumber)
        }
        if (!IBAN.isNullOrEmpty()) {
            inputField(BeneficiaryDetailsField.IBAN, IBAN)
        }
        if (!routingNumber.isNullOrEmpty()) {
            inputField(BeneficiaryDetailsField.ROUTING_NUMBER, routingNumber)
        }
        if (!swiftCode.isNullOrEmpty()) {
            inputField(BeneficiaryDetailsField.SWIFT, swiftCode)
        }
    }

    private val SCREEN_TIMEOUT = 10
}
