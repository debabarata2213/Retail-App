package com.backbase.android.uitest.screen.remotedeposithistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.viewWithTextIsDisplayed
import org.junit.rules.TestRule


fun <R : TestRule, A : ComponentActivity> depositHistoryAccountDetailScreen(
    composeTestRule: AndroidComposeTestRule<R, A>,
    func: DepositHistoryAccountDetailScreenRobot<R, A>.() -> Unit
) =
    DepositHistoryAccountDetailScreenRobot(composeTestRule).apply {
        func()
    }

class DepositHistoryAccountDetailScreenRobot<R : TestRule, A : ComponentActivity>(private val composeTestRule: AndroidComposeTestRule<R, A>) {
    fun assertAccountNumber() {
        viewWithTextIsDisplayed("Account number")
    }

    fun assertCheckNumber() {
        viewWithTextIsDisplayed("Check number")
    }

    fun assertCheckStatus() {
        viewWithTextIsDisplayed("Pending")
    }

    fun assertCheckConfirmationNumber() {
        viewWithTextIsDisplayed("Confirmation number")
    }

    fun tapOnSeeFrontAndBack() {
        clickOnViewWithText("See front & back")
    }
}