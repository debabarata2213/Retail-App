package com.backbase.modelbank.retailbankingapp.screen.deposit.depositHistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.performClick
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import org.junit.rules.TestRule

fun <TR : TestRule, A : ComponentActivity> depositHistoryListScreen(
    composeTestRule: AndroidComposeTestRule<TR, A>,
    func: DepositHistoryListScreenScreen<TR, A>.() -> Unit
) =
    DepositHistoryListScreenScreen(composeTestRule).apply {
        func()
    }

class DepositHistoryListScreenScreen<TR : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<TR, A>) {
    fun assertDepositHistoryTitleExists() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_history_list_screen_title))
    }
    
    fun assertPendingSectionExists() {
        composeTestRule.hasText(DeferredText.Resource(R.string.rdh_journey_history_list_screen_pending_items_section_title))
    }

    fun assertDepositHistoryItemExists(amountText: String, dateText: String) {
        hasText(amountText)
        hasText(dateText)
    }

    fun tapOnFirstItemInTheList() {
        composeTestRule.onAllNodesWithTag("Deposit Items").onFirst().performClick()
    }
}
