package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object IdentityForgotPasswordScreen : Screen<IdentityForgotPasswordScreen>() {
    private val titleView = KTextView { withId(R.id.authenticationJourney_inputRequiredScreen_titleView) }
    private val usernameField = KEditText { withId(R.id.item_inputRequiredScreen_editText) }
    private val submitBtn = KButton { withId(R.id.authenticationJourney_inputRequiredScreen_submitButton) }

    fun checkScreenIsVisible() {
        titleView.isDisplayed()
    }

    fun enterUsername(username: String) {
        usernameField.typeText(username)
    }

    fun tapSubmitButton() {
        submitBtn.click()
    }
}