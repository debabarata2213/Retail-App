package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import android.view.View
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingHoldingListScreen.Item
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object DigitalInvestingOrderListScreen: Screen<DigitalInvestingOrderListScreen>() {

    private val orderListScreen = KView { withId(R.id.digitalInvesting_orderList_toolbar) }
    private val ordersRecycler = KRecyclerView(
        builder = { withId(R.id.digitalInvesting_orderList_recycler) },
        itemTypeBuilder = { itemType(::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val name = KTextView(parent) { withId(R.id.listItem_leadingTitle) }
        val value = KTextView(parent) { withId(R.id.listItem_trailingTitle) }
        val logo = KTextView(parent) { withId(R.id.wealthCommon_instrumentLogo_remoteImageCard) }
        val shares: KTextView = KTextView(parent) { withId(R.id.listItem_trailingSubtitle) }
        val status = KTextView(parent) { withId(R.id.listItem_badge) }
    }

    fun checkIfOrderListScreenIsDisplayed() {
        orderListScreen.isDisplayed()
    }

    fun assertIfOrderDetailsAreDisplayed() {
        ordersRecycler.isDisplayed()
        ordersRecycler {
            childAt<Item>(1) {
                name.isDisplayed()
                value.isDisplayed()
                logo.isDisplayed()
                shares.isDisplayed()
                status.isDisplayed()
            }
        }
    }

    fun clickOnFirstOrder() {
        ordersRecycler {
            childAt<Item>(1) {
                click()
            }
        }
    }
}