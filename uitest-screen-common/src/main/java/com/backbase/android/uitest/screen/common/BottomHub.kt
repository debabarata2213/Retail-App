/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.common

import androidx.annotation.StringRes
import com.backbase.android.app.R
import com.backbase.deferredresources.DeferredText
import java.util.concurrent.TimeUnit

/**
 * Bottom menu navigation's robot class.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun bottomHub(
    func: BottomHub.() -> Unit
) = BottomHub().apply {
    func()
}

class BottomHub {
    fun bottomHubIsDisplayed() {
        waitForDisplay()
        viewWithIdIsDisplayed(R.id.bottomNavigationView)
    }

    @Deprecated(
        "This method will be deprecated since we're using new header navigation",
        ReplaceWith("Open the correct Hub and use HeaderTab.kt for navigation for between tab")
    )
    fun tapOnBottomHubWithId(@StringRes resourceId: Int) {
        waitForDisplay()
        clickOnViewWithContentDescription(DeferredText.Resource(resourceId))
    }

    //TODO: Move this to respective Value stream
    /*
        fun openHomeHub() {
            onView(withId(R.id.homeTab)).perform(click())
        }

        fun openMoveMoneyHub() {
            onView(withId(R.id.moveMoneyTab)).perform(click())
        }

        fun openAccountsHub() {
            onView(withId(R.id.accountsTab)).perform(click())
        }

        fun validateMenuItemIsNotDisplayed(@StringRes resourceId: Int) {
            waitForDisplay()
            onView(withText(DeferredText.Resource(resourceId))).check(doesNotExist())
        }

        fun validateMenuItemIsDisplayed(
            @StringRes resourceId: Int,
            isSelected: Boolean = false
        ) {
            waitForDisplay()
            if (isSelected) onView(
                allOf(
                    withText(DeferredText.Resource(resourceId)),
                    withId(R.id.navigation_bar_item_large_label_view)
                )
            ).check(matches(isDisplayed()))
            else onView(
                allOf(
                    withText(DeferredText.Resource(resourceId)),
                    withId(R.id.navigation_bar_item_small_label_view)
                )
            ).check(matches(isDisplayed()))
        }
        */

    private fun waitForDisplay() {
        waitForView(R.id.bottomNavigationView, TIMEOUT, TimeUnit.SECONDS)
    }

    private companion object {
        const val TIMEOUT = 5 // in seconds
    }
}