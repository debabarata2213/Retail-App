package com.backbase.android.uitest.screen.contacts_business

import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ContactConfirmationScreen : Screen<ContactConfirmationScreen>() {

    private val doneButton = KButton {
        withId(R.id.buttonPrimary)
        withSibling {
            withId(R.id.stateView)
        }
    }

    fun clickDone() {
        doneButton.isDisplayed()
        doneButton.click()
    }
}