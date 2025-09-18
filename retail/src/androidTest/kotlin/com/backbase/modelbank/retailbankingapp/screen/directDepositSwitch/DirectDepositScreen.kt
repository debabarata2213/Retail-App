package com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourneyStrings
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> directDepositScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: DirectDepositScreen<R, A>.() -> Unit
) =
    DirectDepositScreen(composeTestRule).apply {
        func()
    }

class DirectDepositScreen<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {

    fun assertIfDirectDepositTitleIsDisplayed() {
        composeTestRule.hasText(DirectDepositSwitchJourneyStrings.direct_deposit_switch_direct_deposit_screen_title
        )
    }

    fun assertBeginDepositButtonIsDisplayed() {
        composeTestRule.hasText(
            DirectDepositSwitchJourneyStrings.direct_deposit_switch_begin_setup_direct_deposit_screen_setup_button
        )
    }

    fun tapPreferToSetupManually() {
        clickOnViewWithText(
            DeferredText.Resource(DirectDepositSwitchJourneyStrings.direct_deposit_switch_direct_deposit_screen_prefer_setup_manually_header)
        )
    }

    fun tapAboutButton() {
        clickOnViewWithText(
            DeferredText.Resource(DirectDepositSwitchJourneyStrings.direct_deposit_switch_direct_deposit_screen_about_header)
        )
    }

    fun tapComplianceButton() {
        clickOnViewWithText(
            DeferredText.Resource(DirectDepositSwitchJourneyStrings.direct_deposit_switch_begin_setup_direct_deposit_screen_data_compliance_link)
        )
    }
}