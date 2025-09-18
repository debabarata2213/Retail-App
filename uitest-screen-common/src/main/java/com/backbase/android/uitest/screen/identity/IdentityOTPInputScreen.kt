package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityOTPInputScreen : Screen<IdentityOTPInputScreen>() {
    private val titleView = KEditText { withId(R.id.authenticationJourney_otpInputScreen_titleView) }
    private val otpInputField = KEditText { withId(R.id.authenticationJourney_otpInputScreen_otpInputField) }
    private val submitBtn = KButton { withId(R.id.authenticationJourney_otpScreen_submitButton) }

    fun checkScreenIsVisible() {
        titleView.isDisplayed()
    }

    fun enterOTP(otp: String) {
        otpInputField.typeText(otp)
    }

    fun tapSubmitButton() {
        submitBtn.click()
    }
}