package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import android.view.View
import androidx.compose.ui.test.hasText
import com.backbase.android.uitest.screen.common.KAndroidXSearchView
import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object DigitalInvestingSearchScreen: Screen<DigitalInvestingSearchScreen>() {
    private val searchScreen = KView { withId(R.id.wealthTrading_instrumentSearch_toolbar) }
    private val instrumentNameInput = KAndroidXSearchView { withId(R.id.wealthTrading_instrumentSearch_view) }

    private val searchResultView = KRecyclerView(
        builder = { withId(R.id.wealthTrading_instrumentSearch_recycler) },
        itemTypeBuilder = { itemType(::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val instrumentName = KTextView(parent) { withId(R.id.wealth_instrument_name) }
        val instrumentSharesIdentifier = KTextView(parent) { withId(R.id.wealth_instrument_shares) }
        val instrumentLogoIcon = KTextView(parent) { withId(R.id.wealth_instrument_icon) }
        val instrumentPrice: KTextView = KTextView(parent) { withId(R.id.wealth_instrument_price) }
        val instrumentPerformance = KTextView(parent) { withId(R.id.wealth_instrument_performance) }
    }

    fun checkIfSearchScreenIsDisplayed() {
        searchScreen.isDisplayed()
    }

    fun typeInstrumentName(instrumentName: String) {
        instrumentNameInput.typeQuery(instrumentName)
    }

    fun checkIfInstrumentDataIsDisplayed(expectedInstrumentName: String,
                                         expectedInstrumentSharedId: String) {
        searchResultView.isDisplayed()
        searchResultView {
            firstChild<Item> {
                instrumentName.hasText(expectedInstrumentName)
                instrumentSharesIdentifier.hasText(expectedInstrumentSharedId)
                instrumentLogoIcon.isDisplayed()
                instrumentPrice.isDisplayed()
                instrumentPerformance.isDisplayed()
            }
        }
    }

    fun tapOnInstrumentWithName(instrumentNameToTap: String) {
        searchResultView.isDisplayed()
        searchResultView {
            childWith<Item> {
                hasText(instrumentNameToTap)
            }.click()
        }
    }
}