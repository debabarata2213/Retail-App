package com.backbase.android.uitest.screen.contacts_retail

import androidx.test.espresso.NoMatchingViewException
import com.backbase.android.retail.journey.payments.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object ContactsListScreen : Screen<ContactsListScreen>() {

    private val addNewContactBtn = KView { withId(R.id.action_menu_add_contact)}
    private val addFirstRecipientBtn = KTextView { withText(R.string.retail_payments_contacts_menu_item_add_contact)}

    private fun addFirstReceiptButtonIsDisplayed() : Boolean {
        return try {
            addFirstRecipientBtn.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun checkIfContactListScreenOpened() {
        if (addFirstReceiptButtonIsDisplayed())
        else {
            addNewContactBtn.isDisplayed()
        }
    }
}