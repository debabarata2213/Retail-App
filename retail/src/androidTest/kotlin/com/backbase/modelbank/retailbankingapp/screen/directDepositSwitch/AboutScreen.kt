package com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourneyStrings
import com.backbase.android.uitest.screen.hasText
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> aboutScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: AboutScreen<R, A>.() -> Unit
) =
    AboutScreen(composeTestRule).apply {
        func()
    }

class AboutScreen<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {

    fun assertAboutScreenTitleIsDisplayed() {
        composeTestRule.hasText(DirectDepositSwitchJourneyStrings.direct_deposit_switch_about_screen_title)
    }

    fun tapDismiss() {
        composeTestRule.onNodeWithContentDescription("Close").performClick()
    }
}