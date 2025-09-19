package com.backbase.android.uitest.screen.identity

import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.retail.journey.test.waitForUiThread
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.TimeUnit

object IdentityWelcomeBackPasscodeScreen : Screen<IdentityWelcomeBackPasscodeScreen>() {

    private fun attemptsRemainingDialogMessage(attempts: Int): String =
        InstrumentationRegistry.getInstrumentation().targetContext.resources.getQuantityString(
            R.plurals.identity_authentication_authFlows_error_invalidPasscode_message,
            attempts,
            attempts
        )

    private val passcodeView = KView { withId(R.id.authenticationJourney_loginScreen_passcodeView) }
    private val passcodeKeyboard: KPassCodeKeyboard =
        KPassCodeKeyboard { withId(R.id.authenticationJourney_loginScreen_passcodeKeyboard) }
    private val dialogOKButton = KButton { withText("OK") }
    private val userLockedDialogText = KTextView {
        withText(R.string.identity_authentication_alerts_userDisabled_title)
    }
    private val forgotPasscodeButton = KButton {
        withId(R.id.authenticationJourney_loginScreen_forgotPasscodeButton)
    }

    fun screenIsDisplayed() {
        passcodeView {
            isDisplayed()
        }
    }

    fun enterPasscode(passcode: String) {
        screenIsDisplayed()
        passcodeKeyboard {
            enterPasscode(passcode)
        }
    }

    fun assertAndDismissAttemptsRemainingDialog(attempts: Int) {
        val expectedText = attemptsRemainingDialogMessage(attempts)
        val targetView = KTextView { withText(expectedText) }

        targetView {
            isDisplayed()
        }

        tapOKDialogButton()

        // Reflects manual passcode entry more closely.
        // Otherwise, we're triggering the Keycloak quick login safeguard and don't reach 3 attempts.
        // https://www.keycloak.org/docs/latest/server_admin/index.html#lockout-permanently
        waitForUiThread(1, TimeUnit.SECONDS)
    }

    fun assertUserLockedDialogDisplayed() {
        userLockedDialogText {
            isDisplayed()
        }
    }

    fun tapForgotPasscodeButton() {
        forgotPasscodeButton {
            click()
        }
    }

    private fun tapOKDialogButton() {
        dialogOKButton {
            click()
        }
    }
}