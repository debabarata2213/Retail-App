package com.backbase.android.uitest.screen.userprofile

import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object NewPasswordScreen : Screen<NewPasswordScreen>() {

    private val passwordInput = KEditText { withId(R.id.userProfileJourney_enterNewPassword_textInput_newPassword) }
    private val rePasswordInput = KEditText { withId(R.id.userProfileJourney_enterNewPassword_contentDescription) }

    fun typeNewPassword(password: String) {
        passwordInput.typeText(password)
        rePasswordInput.perform {
            click()
            typeText(password)
        }
    }

    fun continueFlow() {
        KButton { withId(R.id.userProfileJourney_successChanged_submitButton) }.click()
    }
}