package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object IdentityForgotCredentialsScreen : Screen<IdentityForgotCredentialsScreen>() {
    private val titleView = KTextView { withId(R.id.authenticationJourney_forgotCredentialsScreen_titleView) }
    private val forgotUsernameOptionView =
        KTextView { withId(R.id.authenticationJourney_forgotCredentialsScreen_forgotUsernameOptionView) }
    private val forgotPasswordOptionView =
        KTextView { withId(R.id.authenticationJourney_forgotCredentialsScreen_forgotPasswordOptionView) }

    fun checkScreenIsVisible() {
        titleView {
            isDisplayed()
        }
    }

    fun tapOnForgotUsernameOption() {
        forgotUsernameOptionView {
            click()
        }
    }

    fun tapOnForgotPasswordOption() {
        forgotPasswordOptionView {
            click()
        }
    }
}
