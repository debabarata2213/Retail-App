/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.retail.journey.test.hideKeyboard

inline fun identityAuthenticationRobot(
    func: IdentityAuthenticationRobot.() -> Unit
) = IdentityAuthenticationRobot().apply {
    func()
}

class IdentityAuthenticationRobot {

    fun authenticate(
        username: String,
        password: String,
        passcode: String
    ) {
        identityUsernameScreen {
            waitForDisplay()
            enterUsername(username)
            enterPassword(password)
            hideKeyboard()
            submit()
        }

        identityPasscodeScreen {
            enterPasscode(passcode)
            confirmPasscode(passcode)
        }

        identityCompleteScreen {
            waitForDisplay()
            tapContinueButton()
        }
    }
}