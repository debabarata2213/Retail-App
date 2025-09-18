package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.clickOnViewWithIdInIndex
import com.backbase.android.uitest.screen.common.waitForView
import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.swiperefresh.KSwipeRefreshLayout
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matchers.matchesRegex
import java.util.concurrent.TimeUnit

object DigitalInvestingPortfolioDetailsScreen: Screen<DigitalInvestingPortfolioDetailsScreen>() {

    init {
        checkIfInvestingPortfolioScreenIsDisplayed()
    }

    private val portfolioHeader = KView { withId(R.id.wealthCommon_summaryStack) }
    private val searchBar = KView { withId(R.id.wealthDigitalInvesting_discover_search) }
    private val valueOverTimeCard = KView { withId(R.id.digitalInvesting_portfolioDetails_investmentsCard_shimmer) }
    private val valueOverTimeCardTitle = KTextView { withId(R.id.digitalInvesting_portfolioDetails_investmentsCard_title) }

    private val summaryCardTotalPL = KView { withId(R.id.digitalInvesting_portfolioDetails_summaryCard_totalPl) }
    private val summaryCardAvailableCash = KView { withId(R.id.digitalInvesting_portfolioDetails_summaryCard_availableCash) }
    private val summaryCardATotalInvested = KView { withId(R.id.digitalInvesting_portfolioDetails_summaryCard_totalInvested) }

    private val holdingsCard = KView { withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_shimmerLayout) }
    private val holdingsCardContent = KView { withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList) }
    private val holdingsCarsTitle = KTextView { withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_title) }
    private val firstHoldingName = KView(withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList)) {
        withIndex(0) { withId(R.id.listItem_leadingTitle) }
    }
    private val firstHoldingLogo = KView(withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList)) {
        withIndex(0) { withId(R.id.wealthCommon_instrumentLogo_remoteImageCard) }
    }
    private val firstHoldingPrice = KView(withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList)) {
        withIndex(0) { withId(R.id.listItem_leadingSubtitle) }
    }
    private val firstHoldingTotalValue = KView(withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList)) {
        withIndex(0) { withId(R.id.listItem_trailingTitle) }
    }
    private val firstHoldingPerformance = KView(withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_positionsList)) {
        withIndex(0) { withId(R.id.listItem_trailingSubtitle) }
    }
    private val holdingsViewAllButton = KButton { withId(R.id.wealthDigitalInvesting_portfolio_positionsCard_button) }

    private val ordersCard = KView { withId(R.id.wealthDigitalInvesting_ordersOverviewList_shimmer) }
    private val ordersCardContent = KView { withId(R.id.wealthDigitalInvesting_ordersOverviewList_list) }
    private val ordersCardTitle = KTextView { withId(R.id.wealthDigitalInvesting_ordersCard_title) }
    private val firstOrderLogo = KView {
        withIndex(0) { withId(R.id.wealth_order_item_instrument_logo) }
    }
    private val firstOrderInstrumentName = KView {
        withIndex(0) { withId(R.id.wealth_order_item_orderName) }
    }
    private val firstOrderInstrumentValueAmount = KView {
        withIndex(0) { withId(R.id.wealth_order_item_valueAmount) }
    }
    private val firstOrderInstrumentSharesAmount = KView {
        withIndex(0) { withId(R.id.wealth_order_item_sharesAmount) }
    }
    private val firstOrderInstrumentStatus = KView {
        withIndex(0) { withId(R.id.wealth_order_item_orderStatusBadge) }
    }
    private val viewAllOrdersButton = KButton { withId(R.id.wealthDigitalInvesting_ordersCard_button) }

    private fun checkIfInvestingPortfolioScreenIsDisplayed() {
        waitForView(R.id.wealthDigitalInvesting_discover_scrollView,10, TimeUnit.SECONDS)
    }

    fun hasValueOverTime() {
        valueOverTimeCard.isDisplayed()
        valueOverTimeCardTitle.isDisplayed()
    }

    fun hasHoldings() {
        holdingsCard.isDisplayed()
        holdingsCarsTitle.isDisplayed()
        holdingsCardContent.isDisplayed()
    }

    fun hasOrders() {
        ordersCard.isDisplayed()
        ordersCardTitle.isDisplayed()
        ordersCardContent.isDisplayed()
    }

    fun tapOnInstrumentSearchBar() {
        isDisplayed()
        searchBar {
            scrollTo()
            isDisplayed()
            click()
        }
    }

    fun ordersFirstItemTap() {
        clickOnViewWithIdInIndex(
            R.id.wealthDigitalInvesting_ordersOverviewList_list, 0
        )
    }

    fun checkPortfolioName(portfolioName: String) {
        portfolioHeader.hasDescendant {
            withText(portfolioName)
        }
    }

    fun checkIfPortfolioLastUpdatedIsDisplayed() {
        portfolioHeader.hasDescendant {
            withText(matchesRegex("^Updated: .*"))
        }
    }

    fun checkIfPortfolioBalanceIsDisplayed() {
        portfolioHeader.hasDescendant {
            withText(matchesRegex("^((\\p{Sc})|([A-Za-z]{3}))[ ]?\\d{1,3}(,\\d{3})*(\\.\\d{2})?\$"))
        }
    }

    fun checkIfPortfolioSummaryDataIsDisplayed() {
        summaryCardTotalPL.hasDescendant {
            withId(R.id.wealth_summaryCardItem_value)
            isDisplayed()
        }
        summaryCardAvailableCash.hasDescendant {
            withId(R.id.wealth_summaryCardItem_value)
            isDisplayed()
        }
        summaryCardATotalInvested.hasDescendant {
            withId(R.id.wealth_summaryCardItem_value)
            isDisplayed()
        }
    }

    fun checkHoldingDetails() {
        firstHoldingName.isDisplayed()
        firstHoldingLogo.isDisplayed()
        firstHoldingPrice.isDisplayed()
        firstHoldingTotalValue.isDisplayed()
        firstHoldingPerformance.isDisplayed()
    }

    fun clickOnHoldingsViewAllLink() {
        holdingsViewAllButton.click()
    }

    fun assertIfOrderDetailsAreDisplayed() {
        firstOrderLogo.isDisplayed()
        firstOrderInstrumentName.isDisplayed()
        firstOrderInstrumentValueAmount.isDisplayed()
        firstOrderInstrumentSharesAmount.isDisplayed()
        firstOrderInstrumentStatus.isDisplayed()
    }

    fun clickOnOrdersViewAllLink() {
        viewAllOrdersButton.click()
    }

    fun assertIfPeriodButtonWithTextCanBeTapped(buttonText: Int) {
        val periodButton = KSwitch(withId(R.id.digitalInvesting_portfolioDetails_investmentsCard_periodSelector)) {
            withText(buttonText)
            isClickable()
        }
        periodButton.click()
        periodButton.isChecked()
    }
}
