package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import android.view.View
import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object DigitalInvestingHoldingListScreen: Screen<DigitalInvestingHoldingListScreen>() {

    private val holdingsScreen = KView { withId(R.id.digitalInvesting_positionList_toolbar) }
    private val positionRecycler = KRecyclerView(
        builder = { withId(R.id.digitalInvesting_positionList_recycler) },
        itemTypeBuilder = { itemType(::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val holdingName = KTextView(parent) { withId(R.id.listItem_leadingTitle) }
        val holdingPrice = KTextView(parent) { withId(R.id.listItem_leadingSubtitle) }
        val holdingLogo = KTextView(parent) { withId(R.id.wealthCommon_instrumentLogo_remoteImageCard) }
        val holdingTotalValue: KTextView = KTextView(parent) { withId(R.id.listItem_trailingTitle) }
        val holdingPerformance = KTextView(parent) { withId(R.id.listItem_trailingSubtitle) }
    }

    fun checkIfHoldingsListScreenDisplayed() {
        holdingsScreen.isDisplayed()
    }

    fun checkHoldingDetails() {
        positionRecycler.isDisplayed()
        positionRecycler {
            children<Item> {
                holdingName.isDisplayed()
                holdingLogo.isDisplayed()
                holdingPrice.isDisplayed()
                holdingTotalValue.isDisplayed()
                holdingPerformance.isDisplayed()
            }
        }
    }
}