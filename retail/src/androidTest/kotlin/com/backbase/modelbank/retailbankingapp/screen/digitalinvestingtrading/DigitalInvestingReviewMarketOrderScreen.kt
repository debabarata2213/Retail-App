package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object DigitalInvestingReviewMarketOrderScreen: Screen<DigitalInvestingReviewMarketOrderScreen>() {
    private val placeOrderButton = KButton { withId(R.id.common_tradeCta_doubleCta_primaryButton) }
    private val portfolioNameValue = KView {
        withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_subtitle)
        withParent {
            withDescendant {
                withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_portfolioItemTitle)
            }
        }
    }
    private val marketValue = KView {
        withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_subtitle)
        withParent {
            withDescendant {
                withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_marketItemTitle)
            }
        }
    }
    private val currencyValue = KView {
        withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_subtitle)
        withParent {
            withDescendant {
                withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_currencyItemTitle)
            }
        }
    }
    private val sharePriceValue =  KView {
        withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_subtitle)
        withParent {
            withDescendant {
                withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_sharePricePriceItemTitle)
            }
        }
    }
    private val totalAmountValue = KView {
        withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_subtitle)
        withParent {
            withDescendant {
                withId(R.id.wealthDigitalInvesting_instrumentView_statistics_listItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_totalItemTitle)
            }
        }
    }
    private val editOrderButton = KButton { withId(R.id.common_tradeCta_doubleCta_secondaryButton) }
    private val marketStatusIcon = KView { withId(R.id.common_tradeCta_singleCta_titleIcon) }
    private val marketStatusText = KTextView { withId(R.id.common_tradeCta_singleCta_titleText) }

    fun clickOnPlaceOrderButton() {
        placeOrderButton.click()
    }

    fun assertOrderInformationIsDisplayed() {
        portfolioNameValue.isDisplayed()
        marketValue.isDisplayed()
        currencyValue.isDisplayed()
        sharePriceValue.isDisplayed()
        totalAmountValue.isDisplayed()
    }

    fun clickOnEditOrderButton() {
        editOrderButton.click()
    }

    fun assertIfMarketStatusIsDisplayed() {
        marketStatusIcon.isDisplayed()
        marketStatusText.isDisplayed()
    }
}