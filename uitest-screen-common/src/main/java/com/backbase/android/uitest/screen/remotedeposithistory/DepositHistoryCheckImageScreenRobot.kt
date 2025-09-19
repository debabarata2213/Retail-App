package com.backbase.android.uitest.screen.remotedeposithistory

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import com.backbase.android.uitest.screen.R
import com.backbase.android.uitest.screen.common.viewWithTextIsDisplayed
import com.backbase.android.uitest.screen.hasText
import com.backbase.deferredresources.DeferredText
import io.github.kakaocup.kakao.text.KTextView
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
        hasText("Front of the check")
    }

    fun swipeToBackImage() {
        composeTestRule.onRoot().performTouchInput { swipeLeft() }
    }

    fun assertBackImageTitleDisplayed() {
        hasText("Back of the check")
    }
}
