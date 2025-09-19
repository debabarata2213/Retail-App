package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.endsWith

object IdentityOTPChoiceScreen : Screen<IdentityOTPChoiceScreen>() {
    private val titleView = KTextView { withId(R.id.authenticationJourney_otpChoiceScreen_titleView) }
    private val emailCardContentView = KView { withText(endsWith("mailosaur.net")) }
    private val continueButton = KButton { withId(R.id.authenticationJourney_otpChoiceScreen_continueButton) }

    fun checkScreenIsVisible() {
        titleView.isDisplayed()
    }

    fun selectEmailChannel() {
        emailCardContentView.click()
    }

    fun tapContinueButton() {
        continueButton.click()
    }
}