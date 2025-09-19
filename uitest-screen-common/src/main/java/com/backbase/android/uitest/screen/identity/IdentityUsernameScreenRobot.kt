/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.enterValueToTextFieldWithId
import com.backbase.android.uitest.screen.common.isDisplayedWithId
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit

/**
 * `AuthenticationJourney` username screen related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun identityUsernameScreen(
    func: IdentityUsernameScreenRobot.() -> Unit
) = IdentityUsernameScreenRobot().apply {
    func()
}

class IdentityUsernameScreenRobot {

    fun checkScreenIsVisible() {
        isDisplayedWithId(
            viewId = R.id.authenticationJourney_usernameScreen_titleView,
            viewDisplayTimeout = 10000
        )
    }

    fun waitForDisplay() {
        waitForView(
            R.id.authenticationJourney_usernameScreen_usernameField,
            10000,
            TimeUnit.MILLISECONDS
        )
    }

    fun enterUsername(username: String) {
        waitForUiThread()
        enterValueToTextFieldWithId(
            R.id.authenticationJourney_usernameScreen_usernameField,
            username
        )
    }

    fun enterPassword(password: String) {
        enterValueToTextFieldWithId(
            R.id.authenticationJourney_usernameScreen_passwordField,
            password
        )
        hideKeyboard()
    }

    fun tapOnForgotCredentialsButton() {
        clickOnViewWithId(R.id.authenticationJourney_usernameScreen_forgotCredentialsButton)
    }

    fun tapOnQrCodeRegistrationButton() {
        clickOnViewWithId(R.id.authenticationJourney_usernameScreen_registerWithCodeButton)
    }

    fun submit() {
        hideKeyboard()
        clickOnViewWithId(R.id.authenticationJourney_usernameScreen_loginButton)
    }
}