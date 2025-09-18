package com.backbase.android.uitest.screen.remotedepositcapture

import androidx.annotation.StringRes
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.rdc.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithIdInIndex
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.scrollToWithText
import com.backbase.android.uitest.screen.common.viewContainsTextIsDisplayed
import com.backbase.android.uitest.screen.common.viewWithTextIsDisplayed
import com.backbase.android.uitest.screen.common.waitForText
import com.backbase.android.uitest.screen.common.waitForView
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.common.views.KView
import org.hamcrest.Matchers
import java.util.concurrent.TimeUnit

fun depositCheckScreen(
    func: DepositCheckScreenRobot.() -> Unit
) = DepositCheckScreenRobot().apply {
    func()
}

class DepositCheckScreenRobot {

    private val tutorialScreenTitle = KView { withContentDescription(com.backbase.android.uitest.screen.R.string.rdc_tutorial_screen_title) }

    fun tapCaptureFront() {
        waitForView(
            R.id.captureFront,
            screenDisplayTimeout, TimeUnit.SECONDS
        )
        clickOnViewWithId(R.id.captureFront)
    }

    fun tapCaptureBack() {
        waitForView(
            R.id.captureBack,
            screenDisplayTimeout, TimeUnit.SECONDS
        )
        clickOnViewWithId(R.id.captureBack)
    }

    fun fillAmount(amount: String) {
        waitForDisplay()
        clickOnViewWithId(R.id.amountValueLayout)
        Espresso.onView(
            Matchers.allOf(
                ViewMatchers.isAssignableFrom(TextInputEditText::class.java),
                ViewMatchers.isDescendantOfA(ViewMatchers.withId(R.id.amountValueLayout))
            )
        ).perform(ViewActions.typeText(amount))
        hideKeyboard()
    }

    fun selectUnverifiedCheck() {
        clickOnViewWithText("Unverified check")
    }

    fun tapContinue() {
        clickOnViewWithText("Continue")
    }

    fun tapOnCheckInNavigationBar() {
        clickOnViewWithText("Checks")
    }

    fun tapOnDepositCheck() {
        clickOnViewWithText("Deposit a check")
    }

    fun tapOnBeginDeposit() {
        validateDepositCheckScreenIsDisplayed()
        clickOnViewWithText("Begin check deposit")
    }

    fun tapRDH() {
        clickOnViewWithText("Deposit history")
    }

    fun selectVerifiedCheck() {
        clickOnViewWithText("Verified check")
    }

    fun tapOnFirstAccount() {
        waitForView(R.id.recyclerView, screenDisplayTimeout, TimeUnit.SECONDS)
        Espresso.onView(
            Matchers.allOf(
                withId(R.id.recyclerView),
                ViewMatchers.isDisplayed()
            )
        ).perform(
            RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(
                0,
                ViewActions.click()
            )
        )
    }

    private fun validateDepositCheckScreenIsDisplayed() {
        waitForText(
            R.string.rdc_tutorial_screen_bottom_button_text, screenDisplayTimeout, TimeUnit.SECONDS
        )
        viewWithTextIsDisplayed(R.string.rdc_tutorial_screen_bottom_button_text)
    }

    fun tapOnFirstDepositHistory() {
        waitForView(R.id.recyclerView, screenDisplayTimeout, TimeUnit.SECONDS)
        clickOnViewWithIdInIndex(R.id.recyclerView, 0)
    }

    private fun scrollToMenuItem(@StringRes tileTextResId: Int) {
        scrollToWithText(tileTextResId)
    }

    private fun waitForDisplay() {
        waitForView(R.id.amountValueLayout, screenDisplayTimeout, TimeUnit.SECONDS)
    }

    fun tapVerify() {
        clickOnViewWithText("Verify check")

    }

    fun assertIsLimitErrorMessageDisplayed() {
        viewWithTextIsDisplayed(R.string.rdc_complete_screen_failure_title)
    }

    fun assertTutorialScreenTitle() {
        tutorialScreenTitle.isDisplayed()
    }

    fun assertBeginDepositButton() {
        viewWithTextIsDisplayed(R.string.rdc_tutorial_screen_bottom_button_text)
    }

    private companion object {
        const val screenDisplayTimeout = 15
    }
}
