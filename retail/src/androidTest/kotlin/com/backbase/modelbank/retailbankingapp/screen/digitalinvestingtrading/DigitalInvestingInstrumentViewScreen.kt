package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import android.view.View
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object DigitalInvestingInstrumentViewScreen: Screen<DigitalInvestingInstrumentViewScreen>() {

    private val instrumentViewScreen = KView { withId(R.id.wealthDigitalInvesting_instrumentView_toolbar) }
    private val instrumentName = KTextView { withId(R.id.wealth_instrumentHeader_instrumentName) }
    private val instrumentAmount = KTextView { withId(R.id.wealth_instrumentHeader_amount) }
    private val instrumentTicker = KTextView { withId(R.id.wealth_instrumentHeader_ticker) }
    private val instrumentAssetType = KTextView { withId(R.id.wealth_instrumentHeader_assetType) }
    private val instrumentPerformance = KTextView {
        withId(R.id.wealth_instrumentHeader_performance)
    }
    private val instrumentUpdatedAt = KTextView { withId(R.id.wealth_instrumentHeader_updatedAt) }
    private val instrumentLogo = KView { withId(R.id.wealth_instrumentHeader_logo) }
    private val instrumentFavoriteIcon = KImageView { withId(R.id.wealth_instrumentHeader_favoriteIcon) }
    private val instrumentStatsRecycleView = KRecyclerView(
        builder = { withId(R.id.wealthDigitalInvesting_instrumentView_recycler) },
        itemTypeBuilder = { itemType(::InstrumentDetails) }
    )
    private val tradeButton = KButton { withId(R.id.common_tradeCta_singleCta_primaryButton) }
    private val buyInstrumentButton = KView { withText(R.string.wealthDigitalInvesting_instrumentView_buyInstrument) }
    private val tradingOptionSelectionList = KView { withId(R.id.common_tradingOptionSelection_list) }
    private val marketStatusIcon = KView { withId(R.id.common_tradeCta_singleCta_titleIcon) }
    private val marketStatusText = KTextView { withId(R.id.common_tradeCta_singleCta_titleText) }

    internal class InstrumentDetails(parent: Matcher<View>) : KRecyclerItem<InstrumentDetails>(parent) {
        //Price Chart
        val priceHistoryChart: KView = KView(parent) {
            withId(R.id.wealthDigitalInvesting_instrumentView_priceHistory_chartView)
        }
        val priceHistoryPeriodGroup = KView(parent) {
            withId(R.id.wealthDigitalInvesting_instrumentView_priceHistoryPeriodGroup)
        }
        val sixMonthRangeButton = KSwitch(parent) { withText(R.string.wealthManagement_periods_6m) }
        val yearRangeButton = KSwitch(parent) { withText(R.string.wealthManagement_periods_12m) }
        //Statistics
        val dayRange = KTextView { withIndex(0) { withId(R.id.wealth_summaryCardItem_value) } }
        val openPrice = KTextView { withIndex(1) { withId(R.id.wealth_summaryCardItem_value) } }
        val previousClose = KTextView { withIndex(2) { withId(R.id.wealth_summaryCardItem_value) } }
        //About
        val ISIN = KTextView { withIndex(0) { withId(R.id.wealthDigitalInvesting_instrumentView_about_subtitle) } }
        val market = KTextView { withIndex(1) { withId(R.id.wealthDigitalInvesting_instrumentView_about_subtitle) } }
        val currency = KTextView { withIndex(2) { withId(R.id.wealthDigitalInvesting_instrumentView_about_subtitle) } }
        val category = KTextView { withIndex(3) { withId(R.id.wealthDigitalInvesting_instrumentView_about_subtitle) } }
        val description = KTextView { withId(R.id.wealthDigitalInvesting_instrumentDetails_aboutCard_extraDetails_title) }
    }

    fun checkIfInstrumentViewScreenDisplayed() {
        instrumentViewScreen.isDisplayed()
    }

    fun checkIfInstrumentNameHasText(expectedInstrumentName: String) {
        instrumentName.hasText(expectedInstrumentName)
    }

    fun checkIfInstrumentPropertiesAreDisplayed(expectedInstrumentTicker: String,
                                                expectedInstrumentAssetType: String) {
        instrumentAmount.isDisplayed()
        instrumentLogo.isDisplayed()
        instrumentTicker.hasText(expectedInstrumentTicker)
        instrumentAssetType.hasText(expectedInstrumentAssetType)
        instrumentPerformance.isDisplayed()
        instrumentUpdatedAt.isDisplayed()
    }

    fun tapOnFavoriteStarIcon() {
       instrumentFavoriteIcon {
           isDisplayed()
           click()
       }
    }

    fun checkIfInstrumentStatisticsAreDisplayed() {
        instrumentStatsRecycleView.isDisplayed()
        instrumentStatsRecycleView.childAt<InstrumentDetails>(1) {
            dayRange.isDisplayed()
            openPrice.isDisplayed()
            previousClose.isDisplayed()
        }
    }

    fun checkIfInstrumentAboutInformationIsDisplayed(
        expectedISIN: String,
        expectedMarket: String,
        expectedCurrency: String,
        expectedCategory: String,
        expectedDescription: String
    ) {
        instrumentStatsRecycleView.childAt<InstrumentDetails>(2) {
            ISIN.hasText(expectedISIN)
            market.hasText(expectedMarket)
            currency.hasText(expectedCurrency)
            category.hasText(expectedCategory)
            description.startsWithText(expectedDescription)
        }
    }

    fun checkIfPriceChangeChartIsDisplayed() {
        instrumentStatsRecycleView.isDisplayed()
        instrumentStatsRecycleView.childAt<InstrumentDetails>(0) {
            priceHistoryChart.isDisplayed()
        }
    }

    fun tapOnSixMonthsPeriodButton() {
        instrumentStatsRecycleView.childAt<InstrumentDetails>(0) {
            sixMonthRangeButton.click()
        }
    }

    fun tapOn12MonthsPeriodButton() {
        instrumentStatsRecycleView.childAt<InstrumentDetails>(0) {
            yearRangeButton.click()
        }
    }

    fun assertIfSixMonthsPeriodButtonIsChecked() {
        instrumentStatsRecycleView.childAt<InstrumentDetails>(0) {
            sixMonthRangeButton.isChecked()
        }
    }

    fun assertIf12MonthsPeriodButtonIsChecked() {
        instrumentStatsRecycleView.childAt<InstrumentDetails>(0) {
            yearRangeButton.isChecked()
        }
    }

    fun clickOnTradeButton() {
        tradeButton.click()
    }

    fun clickOnBuyInstrumentButton() {
        buyInstrumentButton.click()
    }

    fun assertIfSelectOptionListIsDisplayed() {
        tradingOptionSelectionList.isDisplayed()
    }

    fun assertIfMarketStatusIsDisplayed() {
        marketStatusIcon.isDisplayed()
        marketStatusText.isDisplayed()
    }

    fun isFavoriteIconWithTagDisplayed(tag: String): Boolean {
        return instrumentFavoriteIcon.checkCondition {
            hasTag(tag)
            isDisplayed()
        }
    }

    fun assertIfFavoriteIconWithTagIsDisplayed(tag: String) {
        instrumentFavoriteIcon {
            hasTag(tag)
            isDisplayed()
        }
    }
}