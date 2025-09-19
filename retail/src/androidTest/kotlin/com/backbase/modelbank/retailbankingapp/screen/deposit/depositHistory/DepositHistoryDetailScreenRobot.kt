package com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import org.junit.rules.TestRule

fun <TR : TestRule, A : ComponentActivity> depositHistoryDetailScreenScreen(
    composeTestRule: AndroidComposeTestRule<TR, A>,
    func: DepositHistoryDetailScreenScreen<TR, A>.() -> Unit
) =
    DepositHistoryDetailScreenScreen(composeTestRule).apply {
        func()
    }

class DepositHistoryDetailScreenScreen<TR : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<TR, A>) {
    fun assertAmountIsDisplayed(amount: String) {
        hasText(amount)
    }

    fun assertPendingBadgeDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_pending_deposit_batch_badge_title))
    }

    fun assertAccountNumberDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_detail_screen_deposit_batch_data_item_account_number_label))
    }

    fun assertDateOfSubmissionDisplayed(dateText: String) {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_detail_screen_deposit_batch_data_item_date_of_submission_label))
        hasText(dateText)
    }

    fun assertConfirmationNumberIsDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_detail_screen_deposit_batch_data_item_confirmation_number_label))
    }

    fun assertCheckNumberIsDisplayed() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_detail_screen_deposit_batch_data_item_check_number_label))
    }

    fun tapOnSeeFrontAndBack() {
        clickOnViewWithText(
            DeferredText.Resource(
                R.string.rdh_journey_detail_screen_deposit_section_deposit_item_action_text
            )
        )
    }
}
