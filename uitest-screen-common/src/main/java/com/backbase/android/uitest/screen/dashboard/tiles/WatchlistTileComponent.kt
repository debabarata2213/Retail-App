package com.backbase.android.uitest.screen.dashboard.tiles

import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView

object WatchlistTileComponent {
    private val firstFollowedInstrumentLogo = KView {
        withIndex(0) { withId(R.id.wealth_instrument_icon) }
    }
    private val firstFollowedInstrumentName = KView {
        withIndex(0) { withId(R.id.wealth_instrument_name) }
    }
    private val firstFollowedInstrumentTicker = KView {
        withIndex(0) { withId(R.id.wealth_instrument_shares) }
    }
    private val firstFollowedInstrumentPrice = KView {
        withIndex(0) { withId(R.id.wealth_instrument_price) }
    }
    private val firstFollowedInstrumentPerformance = KView {
        withIndex(0) { withId(R.id.wealth_instrument_performance) }
    }

    fun assertIfFollowedInstrumentDetailsAreDisplayed() {
        firstFollowedInstrumentLogo.isDisplayed()
        firstFollowedInstrumentName.isDisplayed()
        firstFollowedInstrumentTicker.isDisplayed()
        firstFollowedInstrumentPrice.isDisplayed()
        firstFollowedInstrumentPerformance.isDisplayed()
    }
}