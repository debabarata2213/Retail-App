package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityForgotCredentialsInputRequiredScreen :
    Screen<IdentityForgotCredentialsInputRequiredScreen>() {
    private val inputField =
        KEditText { withId(R.id.item_inputRequiredScreen_editText) }
    private val continueButton =
        KButton { withId(R.id.authenticationJourney_inputRequiredScreen_submitButton) }

    fun enterInputRequiredValue(value: String) {
        inputField {
            typeText(value)
        }
    }

    fun continueFlow() {
        continueButton {
            click()
        }
    }
}
