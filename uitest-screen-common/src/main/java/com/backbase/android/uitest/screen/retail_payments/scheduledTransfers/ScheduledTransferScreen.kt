package com.backbase.android.uitest.screen.retail_payments.scheduledTransfers

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.retail.journey.payments.upcoming.R
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.scroll.KScrollView
import io.github.kakaocup.kakao.swiperefresh.KSwipeRefreshLayout
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.TimeUnit
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.containsString
import org.hamcrest.Matcher

object ScheduledTransferScreen : Screen<ScheduledTransferScreen>() {

    private val scrollView = KScrollView { withId(R.id.scrollView) }

    private val scheduledTransfersRecyclerView : KRecyclerView = KRecyclerView({
        withId(R.id.listView)
        isCompletelyDisplayed()
    }, itemTypeBuilder = {
        itemType(ScheduledTransferScreen::Item)
    })

    private val scheduledTransfersSwipeRefreshView: KSwipeRefreshLayout = KSwipeRefreshLayout {
        withId(R.id.swipeRefreshLayout)
        isCompletelyDisplayed()
    }

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val scheduledTransferAmount: KTextView = KTextView(parent) { withId(R.id.amount) }
    }

    fun tapOnScheduledTransferWithText(text: String) {
        waitForView(R.id.listView, 10, TimeUnit.SECONDS)
        onView(allOf(withIndex(withText(containsString(text)), 0))).perform(click())
    }

    fun checkIfUpdatedAmountIsDisplayed(amount: String) {
        waitForView(R.id.listView, 10, TimeUnit.SECONDS)
        onView(allOf(withIndex(withText(amount), 0), isDisplayed()))
    }

    fun checkIfScheduledTransferScreenDisplayed() {
        onView(allOf(withText(R.string.upcoming_payments_tab_scheduled))).isDisplayed()
    }

    fun swipeRefresh() {
        waitForView(R.id.scrollView, 10, TimeUnit.SECONDS)
        scheduledTransfersSwipeRefreshView.swipeDown()
    }
}