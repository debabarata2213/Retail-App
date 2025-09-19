package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityRegisterScreen : Screen<IdentityRegisterScreen>() {

    private val titleView = KView { withId(R.id.authenticationJourney_usernameScreen_titleView) }
    private val userNameTxtField =
        KEditText { withId(R.id.authenticationJourney_usernameScreen_usernameField) }
    private val passwordTxtField =
        KEditText { withId(R.id.authenticationJourney_usernameScreen_passwordField) }
    private val forgotCredentialsButton =
        KButton { withId(R.id.authenticationJourney_usernameScreen_forgotCredentialsButton) }
    private val submitBtn =
        KButton { withId(R.id.authenticationJourney_usernameScreen_loginButton) }

    fun screenIsVisible() {
        titleView {
            isDisplayed()
        }
    }

    fun authenticate(username: String, password: String) {
        screenIsVisible()
        userNameTxtField {
            typeText(username)
        }
        passwordTxtField {
            typeText(password)
        }
        submitBtn {
            click()
        }
    }

    fun tapOnForgotCredentialsButton() {
        forgotCredentialsButton {
            click()
        }
    }
}