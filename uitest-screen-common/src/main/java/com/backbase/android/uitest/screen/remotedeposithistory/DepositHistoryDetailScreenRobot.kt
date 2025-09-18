package com.backbase.android.uitest.screen.remotedeposithistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.performClick
import org.junit.rules.TestRule

fun <R : TestRule, A : ComponentActivity> depositHistoryDetailScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: DepositHistoryDetailScreenRobot<R, A>.() -> Unit
) =
    DepositHistoryDetailScreenRobot(composeTestRule).apply {
        func()
    }

class DepositHistoryDetailScreenRobot<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {

    fun assertPendingSectionExists() {
        hasText("Pending")
    }

    fun tapOnFirstItemInTheList() {
        composeTestRule.onAllNodesWithTag("Deposit Items").onFirst().performClick()
    }

    private companion object {
        const val screenDisplayTimeout = 200 // in milliseconds
    }

}