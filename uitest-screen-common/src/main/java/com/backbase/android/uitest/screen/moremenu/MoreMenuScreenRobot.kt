package com.backbase.android.uitest.screen.moremenu

import androidx.annotation.IdRes
import androidx.annotation.StringRes
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.swipeUp
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.RootMatchers.isDialog
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.test.view.checkMatches
import com.backbase.android.retail.journey.test.view.withText
import com.backbase.android.uitest.screen.common.clickOnActionMenuWithTitle
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.scrollToWithText
import com.backbase.android.uitest.screen.common.waitForView
import com.backbase.deferredresources.DeferredText
import org.hamcrest.Matchers.allOf
import java.util.concurrent.TimeUnit

/**
 * `MoreJourney` related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun moreMenuScreen(
    func: MoreMenuScreenRobot.() -> Unit
) = MoreMenuScreenRobot().apply {
    func()
}

class MoreMenuScreenRobot {

    fun waitForDisplay(@IdRes viewIdRes: Int) {
        waitForView(viewIdRes, screenDisplayTimeout, TimeUnit.MILLISECONDS)
    }

    fun openMoreMenuItem(@StringRes tileTextResId: Int) {
        clickOnViewWithText(tileTextResId)
    }

    fun openNotifications(@StringRes titleResId: Int) {
        clickOnActionMenuWithTitle(titleResId)
    }

    fun openWorkSpaceSwitcher(@IdRes tileTextResId: Int) {
        clickOnViewWithId(tileTextResId)
    }

    fun tapPersonalInformationButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapLogoutButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapCardsButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapContactsButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapBatchesButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        validateMenuItemIsDisplayed(titleResId)
        clickOnViewWithText(titleResId)
    }

    private fun scrollToMenuItem(@StringRes tileTextResId: Int) {
        scrollToWithText(tileTextResId)
    }

    fun confirmLogout(@StringRes titleResId: Int) {
        onView(
            allOf(
                withId(android.R.id.button1),
                withText(titleResId)
            )
        ).inRoot(isDialog()).perform(click())
    }

    fun tapMessagesButton(@StringRes titleResId: Int) {
        clickOnViewWithText(titleResId)
    }

    fun tapAppointmentsButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapLiveChatButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapChangePasscodeButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun tapNotificationsButton() {
        clickOnViewWithText("Notifications")
    }

    fun tapMarketingPreferencesButton(@StringRes titleResId: Int) {
        scrollToMenuItem(titleResId)
        clickOnViewWithText(titleResId)
    }

    fun validateMenuItemIsNotDisplayed(@StringRes contentDescriptionResourceId: Int) {
        onView(withText(DeferredText.Resource(contentDescriptionResourceId)))
            .check(doesNotExist())
    }

    fun validateMenuItemIsDisplayed(@StringRes contentDescriptionResourceId: Int) {
        onView(withText(DeferredText.Resource(contentDescriptionResourceId)))
            .checkMatches(ViewMatchers.isDisplayed())
    }

    fun validateServiceAgreementSelected(serviceAgreement: String) {
        onView(withText(DeferredText.Constant(serviceAgreement))).checkMatches(ViewMatchers.isDisplayed())
    }

    fun swipeToBottom() {
        onView(ViewMatchers.isRoot()).perform(swipeUp())
    }

    private companion object {
        const val screenDisplayTimeout = 200 // in milliseconds
    }
}