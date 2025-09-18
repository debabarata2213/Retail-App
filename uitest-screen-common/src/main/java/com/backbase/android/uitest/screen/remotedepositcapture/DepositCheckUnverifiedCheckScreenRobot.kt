package com.backbase.android.uitest.screen.remotedepositcapture

import com.backbase.android.retail.journey.rdc.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.viewWithTextIsDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit

fun DepositCheckUnverifiedCheckScreen(
    func: DepositCheckUnverifiedCheckScreenRobot.() -> Unit
) = DepositCheckUnverifiedCheckScreenRobot().apply {
    func()
}

class DepositCheckUnverifiedCheckScreenRobot {

    fun tapConfirmButton() {
        waitForView(
            R.id.rdc_unverified_confirm_button,
            screenDisplayTimeout, TimeUnit.SECONDS
        )
        clickOnViewWithId(R.id.rdc_unverified_confirm_button)
    }

    fun waitForUnverifiedBanner() {
        waitForView(R.id.deposit_unverified_banner, screenDisplayTimeout, TimeUnit.SECONDS)
    }

    fun tapConfirmAndDepositButton() {
        clickOnViewWithText("Confirm and deposit")
    }

    fun tapDoneButton() {
        waitForView(R.id.includeButton, screenDisplayTimeout, TimeUnit.SECONDS)
        clickOnViewWithId(R.id.includeButton)
    }

    fun assertIsUnVerifiedMessageDisplayed() {
        viewWithTextIsDisplayed(R.string.rdc_unverified_screen_title)
    }

    fun assertSuccessMessageDisplayed() {
        viewWithTextIsDisplayed(R.string.rdc_complete_screen_success_title)
    }

    private companion object {
        const val screenDisplayTimeout = 200 // in milliseconds
    }
}
