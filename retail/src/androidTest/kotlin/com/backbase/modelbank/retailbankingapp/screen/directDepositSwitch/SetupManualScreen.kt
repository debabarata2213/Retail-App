package com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourneyStrings
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> setupManualScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: SetupManualScreen<R, A>.() -> Unit
) =
    SetupManualScreen(composeTestRule).apply {
        func()
    }

class SetupManualScreen<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {

    fun assertSetupManualScreenTitleIsDisplayed() {
        composeTestRule.hasText(DirectDepositSwitchJourneyStrings.direct_deposit_switch_set_up_manually_screen_title)
    }

    fun tapGoToAccountButton() {
        clickOnViewWithText(
            DeferredText.Resource(DirectDepositSwitchJourneyStrings.direct_deposit_switch_set_up_manually_screen_bottom_button)
        )
    }
}