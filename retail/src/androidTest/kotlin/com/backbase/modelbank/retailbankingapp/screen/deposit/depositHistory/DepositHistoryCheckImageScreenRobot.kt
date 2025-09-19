package com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> depositHistoryCheckImageScreenScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: DepositHistoryCheckImageScreenScreen<R, A>.() -> Unit
) =
    DepositHistoryCheckImageScreenScreen(composeTestRule).apply {
        func()
    }

class DepositHistoryCheckImageScreenScreen<TR : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<TR, A>) {
    fun assertFrontImageTitleDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_deposit_item_image_screen_front_image_title))
    }

    fun assertNavBackButtonIsDisplayed() {
        composeTestRule.onNodeWithTag("Top Bar Navigation Button").assertExists()
            .assertIsDisplayed()
    }

    fun swipeToBackImage() {
        composeTestRule.onRoot().performTouchInput { swipeLeft() }
    }

    fun assertBackImageTitleDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_deposit_item_image_screen_back_image_title))
    }
}
