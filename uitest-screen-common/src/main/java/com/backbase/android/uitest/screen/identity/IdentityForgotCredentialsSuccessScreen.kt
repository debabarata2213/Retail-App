package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object IdentityForgotCredentialsSuccessScreen : Screen<IdentityForgotCredentialsSuccessScreen>() {
    private val titleView =
        KTextView { withId(R.id.authenticationJourney_forgotUsernameConfirmationScreen_titleView) }
    private val continueButton =
        KButton { withId(R.id.authenticationJourney_forgotUsernameConfirmationScreen_confirmButton) }

    fun screenIsDisplayed() {
        titleView {
            isDisplayed()
        }
    }

    fun continueFlow() {
        screenIsDisplayed()
        continueButton {
            click()
        }
    }
}
