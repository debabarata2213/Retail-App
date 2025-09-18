package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityUpdatePasswordScreen : Screen<IdentityUpdatePasswordScreen>() {
    private val titleView = KView { withId(R.id.authenticationJourney_updatePasswordScreen_titleView) }
    private val passwordField = KEditText { withId(R.id.authenticationJourney_updatePasswordScreen_updatePasswordField) }
    private val confirmButton = KButton { withId(R.id.authenticationJourney_updatePasswordScreen_confirmButton) }

    fun screenIsVisible() {
        titleView {
            isDisplayed()
        }
    }

    fun enterNewPassword(newPassword: String) {
        passwordField {
            typeText(newPassword)
        }
    }

    fun tapConfirmButton() {
        confirmButton {
            click()
        }
    }
}