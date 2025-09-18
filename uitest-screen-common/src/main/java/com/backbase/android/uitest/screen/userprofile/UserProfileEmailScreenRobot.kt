package com.backbase.android.uitest.screen.userprofile

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.matcher.RootMatchers.isDialog
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.identity.journey.userprofile.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.uitest.screen.common.setChecked
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.Matchers.allOf
import java.util.concurrent.TimeUnit

fun userProfileEmailScreen(
    func: UserProfileEmailScreenRobot.() -> Unit
) = UserProfileEmailScreenRobot().apply {
    func()
}

class UserProfileEmailScreenRobot {
    private fun waitForDisplay() {
        waitForView(
            R.id.userProfileJourney_addEmailScreen_scrollingContainer,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    fun deleteEmail() {
        waitForDisplay()

        onView(withId(R.id.action_remove)).perform(click())
        onView(withId(android.R.id.button1)).inRoot(isDialog()).perform(click())
    }

    fun submit(email: String, type: String, isPrimary: Boolean = false) {
        val addressInputViewInteraction =
            onView(withId(R.id.userProfileJourney_addEmailScreen_textInput))

        waitForDisplay()

        addressInputViewInteraction
            .perform(clearText())
            .perform(typeText(email))

        hideKeyboard()

        onView(
            allOf(
                withText(type),
                isDescendantOfA(withId(R.id.userProfileJourney_addEmailScreen_emailTypeRecyclerView))
            )
        ).perform(click())

        onView(withId(R.id.userProfileJourney_primaryToggle)).perform(setChecked(isPrimary))
        onView(withId(R.id.userProfileJourney_addEmailScreen_okButton)).perform(click())
    }

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
    }
}
