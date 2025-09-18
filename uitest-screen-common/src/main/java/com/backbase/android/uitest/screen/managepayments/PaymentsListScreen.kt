package com.backbase.android.uitest.screen.managepayments

import android.view.View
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

object PaymentsListScreen : Screen<PaymentsListScreen>() {

    private val searchBar = KEditText {
        withId(R.id.searchBar)
        isDisplayed()
        isDescendantOfA { withId(R.id.filtersHeader) }
    }
    private val menuActionFilterId = KButton {
        withId(R.id.searchBarFilterButton)
        withParent { withId(R.id.searchBar) }
        isDescendantOfA {
            withId(R.id.filtersHeader)
            isDescendantOfA { withId(R.id.paymentsList) }
        }
    }
    private val createNewButton = KButton { withId(R.id.newTransfer) }
    private val loadMoreButton = KButton { withId(R.id.btnLoadMoreResults) }

    fun assertPaymentListScreenDisplayed() {
        waitForNewTransferButton()
    }

    fun hasTransfersNumber(expectedNumberOfTransfers: Int) {
        paymentsListRecycler.hasSize(expectedNumberOfTransfers)
    }

    fun hasTransfersNumberBiggerThan(expectedNumberOfTransfers: Int) {
        paymentsListRecycler.view.check(matches(hasMinimumChildCount(expectedNumberOfTransfers)))
    }

    fun hasLoadMoreButton() {
        paymentsListRecycler.scrollTo(paymentsListRecycler.getSize())
        loadMoreButton.isDisplayed()
    }

    fun clickCreateNewPaymentButton() {
        waitForNewTransferButton()
        createNewButton.click()
    }

    fun clickPaymentWithIndex(index: Int) {
        paymentsListRecycler
            .childAt<PaymentType>(index) {
                paymentType.click()
            }
    }

    fun clickSearchBar() {
        waitForNewTransferButton()
        waitForView(R.id.searchBar, 7000, TimeUnit.SECONDS)
        searchBar.isDisplayed()
        searchBar.click()
    }

    fun clickFilter() {
        waitForNewTransferButton()
        waitForView(R.id.searchBarFilterButton, 7000, TimeUnit.SECONDS)
        menuActionFilterId.click()
    }

    private fun waitForScreen() {
        waitForView(R.id.newTransfer, 7000, TimeUnit.SECONDS)
    }

    private fun waitForNewTransferButton() {
        waitForScreen()
        createNewButton.isDisplayed()
    }

    private val paymentsListRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.paymentsList)
    }, itemTypeBuilder = {
        itemType(PaymentsListScreen::PaymentType)
    })

    private class PaymentType(parent: Matcher<View>) : KRecyclerItem<PaymentType>(parent) {
        val paymentType = KTextView(parent) { withId(R.id.paymentType) }
    }
}