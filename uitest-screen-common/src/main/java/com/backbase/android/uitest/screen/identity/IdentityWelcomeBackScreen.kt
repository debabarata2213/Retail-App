package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object IdentityWelcomeBackScreen : Screen<IdentityWelcomeBackScreen>() {

    private val passcodeLoginButton =
        KButton { withId(R.id.authenticationJourney_welcomeBackScreen_loginPasscodeButton) }
    private val welcomeBackText =
        KTextView { withId(R.id.authenticationJourney_welcomeBackScreen_titleTextView) }
    private val welcomeBackAnimationView =
        KTextView { withId(R.id.authenticationJourney_welcomeBackScreen_lottieView) }

    fun screenIsDisplayed() {
        welcomeBackText {
            isDisplayed()
        }

        welcomeBackAnimationView {
            isDisplayed()
        }
    }

    fun loginWithPasscode() {
        passcodeLoginButton {
            click()
        }
    }
}