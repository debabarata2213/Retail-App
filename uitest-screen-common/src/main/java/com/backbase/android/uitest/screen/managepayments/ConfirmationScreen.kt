package com.backbase.android.uitest.screen.managepayments

import com.backbase.android.business.journey.managepayments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object ConfirmationScreen : Screen<ConfirmationScreen>() {

    private val title = KTextView {
        withId(R.id.title)
        withParent { withId(R.id.errorStateView) }
    }
    private val doneButton = KButton {
        withId(R.id.continueButton)
    }

    fun hasTitle(screenTitle: String) {
        title.isDisplayed()
        title.containsText(screenTitle)
    }

    fun clickDone() {
        doneButton.isDisplayed()
        doneButton.click()
    }
}