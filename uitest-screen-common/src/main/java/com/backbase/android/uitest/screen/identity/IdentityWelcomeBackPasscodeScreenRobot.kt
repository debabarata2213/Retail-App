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
import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

fun identityWelcomeBackPasscodeScreen(
    func: IdentityWelcomeBackPasscodeScreenRobot.() -> Unit
) = IdentityWelcomeBackPasscodeScreenRobot().apply {
    func()
}

class IdentityWelcomeBackPasscodeScreenRobot {

    fun waitForDisplay() {
        waitForView(
            R.id.authenticationJourney_loginScreen_titleView,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    fun enterPasscode(passcode: String) {
        waitForDisplay()
        onView(withId(R.id.authenticationJourney_loginScreen_passcodeKeyboard))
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

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
    }
}