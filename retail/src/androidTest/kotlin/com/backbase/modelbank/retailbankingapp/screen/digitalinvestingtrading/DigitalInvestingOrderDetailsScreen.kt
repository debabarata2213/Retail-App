package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DigitalInvestingOrderDetailsScreen: Screen<DigitalInvestingOrderDetailsScreen>() {

    private val orderDetailsScreen = KView { withId(R.id.wealthDigitalInvesting_orderDetails_toolbar) }
    private val summaryHeaderView = KView {
        withId(R.id.wealth_digitalInvesting_orderDetailsHeader_summary)
    }
    private val cancelOrderButton = KButton {
        withId(R.id.wealthDigitalInvesting_orderDetails_buttons_cancelButton_fab)
    }
    private val headerLogoIcon = KView { withId(R.id.wealthDigitalInvesting_orderDetailsHeader_logo) }
    private val headerSummary = KView { withId(R.id.wealth_digitalInvesting_orderDetailsHeader_summary) }
    private val marketValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderDetails_orderType_market)
            }
        }
    }
    private val currencyValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_currencyItemTitle)
            }
        }
    }
    private val fxRateValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_fxRateItemTitle)
            }
        }
    }
    private val priceAverageValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderDetails_pricePerShare)
            }
        }
    }
    private val totalAmountValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_totalItemTitle)
            }
        }
    }
    private val lastUpdateValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_lastUpdateItemTitle)
            }
        }
    }
    private val completedOnValue = KView {
        withId(R.id.wealth_summaryCardItem_value)
        withParent {
            withDescendant {
                withId(R.id.wealth_summaryCardItem_title)
                withText(R.string.wealthDigitalInvesting_orderReviewDetails_orderScreen_completedOnItemTitle)
            }
        }
    }
    private val confirmCancelButton = KButton {
        withText(R.string.wealthDigitalInvesting_orderDetails_cancelDialog_button_positive)
    }
    private val cancellationReasonView = KView {
        withId(R.id.wealth_digitalInvesting_orderDetailsHeader_rejectionReason)
    }
    private val closeButton = KButton {
        withContentDescription(R.string.wealthDigitalInvesting_backButton_accessibilityContentDescription)
    }

    fun checkIfOrderDetailsScreenIsDisplayed() {
        orderDetailsScreen.isDisplayed()
    }

    fun assertIfOrderStatusIsPending() {
        summaryHeaderView.hasDescendant {
            withText(R.string.wealthDigitalInvesting_orderStatus_pending)
        }
    }

    fun clickOnCancelOrderButton() {
        cancelOrderButton.click()
    }

    fun clickOnYesCancelButton() {
        confirmCancelButton.click()
    }

    fun assertIfOrderStatusIsCancelled() {
        summaryHeaderView.hasDescendant {
            withText(R.string.wealthDigitalInvesting_orderStatus_cancelled)
        }
    }

    fun assertIfCancellationReasonsIsDisplayed() {
        cancellationReasonView {
            hasDescendant {
                withText(R.string.wealthDigitalInvesting_orderDetails_rejectionCardTitle)
            }
            isDisplayed()
        }
    }

    fun assertIfOrderHeaderIsDisplayed() {
        headerLogoIcon.isDisplayed()
        headerSummary.isDisplayed()
    }

    fun assertIfOrderDetailsAreDisplayed() {
        marketValue.isDisplayed()
        currencyValue.isDisplayed()
        fxRateValue.isDisplayed()
        priceAverageValue.isDisplayed()
        totalAmountValue.isDisplayed()
        lastUpdateValue.isDisplayed()
        completedOnValue.isDisplayed()
    }

    fun tapOnCloseButton() {
        closeButton.click()
    }
}