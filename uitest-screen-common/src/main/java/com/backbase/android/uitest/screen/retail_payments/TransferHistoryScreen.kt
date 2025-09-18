package com.backbase.android.uitest.screen.retail_payments

import androidx.compose.ui.test.hasText
import com.backbase.android.uitest.screen.common.waitForView

import com.backbase.android.retail.journey.payments.upcoming.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.swiperefresh.KSwipeRefreshLayout
import java.util.concurrent.TimeUnit

object TransferHistoryScreen : Screen<TransferHistoryScreen>() {

    private val historySwipeRefreshView: KSwipeRefreshLayout = KSwipeRefreshLayout {
        withId(R.id.swipeRefreshLayout)
        isCompletelyDisplayed()
    }

    private val statusBadge = KView { withId(R.id.status_badge) }

    fun tapOnTransferByAmount(amount: String) {
        waitForView(R.id.listView, 10, TimeUnit.SECONDS)

        val amountView = KView {
            withText(amount)
            isCompletelyDisplayed()
        }
        amountView {
            scrollTo()
            click()
        }
    }

    fun assertThatCancelledLabelExist() {
        statusBadge { hasText("Cancelled") }
    }

    fun assertThatSentLabelExist() {
        statusBadge { hasText("Sent") }
    }

    fun assertThatTransferHistoryViewVisible() {
        historySwipeRefreshView.isVisible()
    }

    fun swipeRefresh() {
        historySwipeRefreshView.swipeDown()
    }
}