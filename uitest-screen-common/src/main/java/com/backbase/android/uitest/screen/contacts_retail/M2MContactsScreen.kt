package com.backbase.android.uitest.screen.contacts_retail

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.payments.R
import com.backbase.android.uitest.screen.common.getFirstMatchedElementFrom
import org.hamcrest.Matchers.allOf
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton


object M2MContactsScreen : Screen<M2MContactsScreen>() {
    private val addNewContactBtn = KButton { withId(R.id.action_menu_add_contact)}
    private val addFirstRecipientBtn = KButton { withText(R.string.retail_payments_contacts_step_empty_result_action)}

    fun clickOnAddNewM2MContact() {
        if (isAddRecipientExist()) {
            addFirstRecipientBtn.click()
        }
        else {
            addNewContactBtn.click()
        }
    }

    private fun isAddRecipientExist(): Boolean {
        return try {
            addFirstRecipientBtn.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun tapOnM2MContact(name: String) {
        onView(
            getFirstMatchedElementFrom(
                allOf(
                    hasDescendant(withText(name)),
                    withId(R.id.nameAndIdentifier)
                )
            )
        ).perform(click())
    }
}