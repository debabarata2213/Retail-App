/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.forEach
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.isDisplayedWithId
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit


/**
 * `AuthenticationJourney` passcode screen related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun identityPasscodeScreen(
    func: IdentityPasscodeScreenRobot.() -> Unit
) = IdentityPasscodeScreenRobot().apply {
    func()
}

class IdentityPasscodeScreenRobot {

    fun checkScreenIsVisible() {
        isDisplayedWithId(
            viewId = R.id.authenticationJourney_commonPasscodeScreen_titleView,
            viewDisplayTimeout = screenDisplayTimeout,
        )
    }

    fun waitForDisplay() : Boolean {
        return waitForView(
            R.id.authenticationJourney_commonPasscodeScreen_titleView,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    fun enterPasscode(passcode: String) {
        waitForDisplay()
        onView(withId(R.id.authenticationJourney_commonPasscodeScreen_passcodeKeyboard))
            .perform(
                object : ViewAction {
                    override fun getConstraints(): Matcher<View> =
                        allOf(
                            isAssignableFrom(ViewGroup::class.java),
                            isDisplayed()
                        )

                    override fun getDescription(): String =
                        "typing passcode <$passcode> on PasscodeKeyboard"

                    override fun perform(uiController: UiController, view: View) {
                        view as ViewGroup
                        passcode.forEach { digit ->
                            view.forEach { child ->
                                if (child is TextView && child.text == digit.toString())
                                    child.performClick()
                            }
                        }
                    }
                }
            )
    }

    fun confirmPasscode(passcode: String) {
        waitForUiThread(500, TimeUnit.MILLISECONDS)
        enterPasscode(passcode)
    }

    fun enterPasscodeScreen(passcode: String) {
        waitForDisplay()
        passcode.forEach {
            clickOnViewWithText(it.toString())
        }
    }

    fun enterPasscodeScreenOptional(passcode: String) {
        val passCodeScreenAppeared = waitForDisplay()
        if(passCodeScreenAppeared) {
            passcode.forEach {
                clickOnViewWithText(it.toString())
            }
        }
    }

    fun enterPasscodesForChange(currentPasscode: String, newPasscode: String) {
        onView(withText(CURRENT_PASSCODE_SCREEN_TITLE)).isDisplayed()
        enterPasscodeScreen(currentPasscode)
        onView(withText(NEW_PASSCODE_SCREEN_TITLE)).isDisplayed()
        enterPasscodeScreen(newPasscode)
        enterPasscodeScreen(newPasscode)
    }

    fun tapAuthenticationFailedOKButton() {
        clickOnViewWithId(R.id.authenticationJourney_blockedScreen_button)
    }

    fun tapOnForgotPasscodeButton() {
        waitForDisplay()
        clickOnViewWithId(R.id.authenticationJourney_loginScreen_forgotPasscodeButton)
    }

    fun enterPasscodeForCards(passcode: String) {
        waitForDisplay()
        passcode.forEach {
            clickOnViewWithText(it.toString())
        }
    }

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
        const val CURRENT_PASSCODE_SCREEN_TITLE = "What is your current passcode?"
        const val NEW_PASSCODE_SCREEN_TITLE = "Choose your new passcode"
    }
}