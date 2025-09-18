package com.backbase.android.uitest.screen.managepayments

import android.view.View
import androidx.appcompat.widget.AppCompatImageButton
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object PaymentsSearchScreen : Screen<PaymentsSearchScreen>() {

    private val searchField = KEditText { withId(R.id.search_src_text) }
    private val clearSearchField = KButton { withId(R.id.search_close_btn) }
    private val cancelSearchIcon = KButton {
        isInstanceOf(AppCompatImageButton::class.java)
        withParent { withId(R.id.toolbar) }
        withSibling { withId(R.id.searchView) }
    }

    fun hasTransfersNumberBiggerThan(expectedNumberOfTransfers: Int) {
        paymentsListRecycler.view.check(matches(hasMinimumChildCount(expectedNumberOfTransfers)))
    }

    fun clearSearchPhrase() {
        clearSearchField.click()
    }

    fun searchWithKeyword(keyword: String) {
        waitForView(R.id.search_src_text, 7000, TimeUnit.SECONDS)
        searchField.replaceText(keyword)
        closeSoftKeyboard()
    }

    fun clickCancel() {
        waitForView(R.id.search_src_text, 7000, TimeUnit.SECONDS)
        cancelSearchIcon.click()
    }

    private val paymentsListRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.paymentsList)
    }, itemTypeBuilder = {
        itemType(PaymentsSearchScreen::PaymentType)
    })

    private class PaymentType(parent: Matcher<View>) : KRecyclerItem<PaymentType>(parent) {
        val paymentType = KTextView(parent) { withId(R.id.paymentType) }
    }
}