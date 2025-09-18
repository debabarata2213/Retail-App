package com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourneyStrings
import com.backbase.android.uitest.screen.common.clickOnViewWithTextInIndex
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> incentiveScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: IncentiveScreen<R, A>.() -> Unit
) =
    IncentiveScreen(composeTestRule).apply {
        func()
    }

class IncentiveScreen<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {



    fun assertIfIncentiveTitleIsDisplayed() {
        composeTestRule.hasText(DirectDepositSwitchJourneyStrings.direct_deposit_switch_incentive_screen_title)
    }

    fun assertSetUpDirectDepositButtonIsDisplayed() {
        composeTestRule.hasText(DirectDepositSwitchJourneyStrings.direct_deposit_switch_incentive_screen_bottom_button)
    }

    fun tapSetUpDirectDepositButton() {
        clickOnViewWithTextInIndex(
            DeferredText.Resource(
                DirectDepositSwitchJourneyStrings.direct_deposit_switch_incentive_screen_bottom_button
            ).resolve(composeTestRule.activity).toString(),1
        )
    }
}