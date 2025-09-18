package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DigitalInvestingBuyMarketOrderScreen: Screen<DigitalInvestingBuyMarketOrderScreen>() {
    private val sharesAmountInput = KTextInputLayout {
        withId(R.id.wealthDigitalInvesting_orderInitiation_sharesInput_amount)
    }
    private val reviewOrderButton = KButton { withId(R.id.common_tradeCta_singleCta_primaryButton) }
    private val orderInitiationMainContentView = KView {
        withId(R.id.wealthDigitalInvesting_orderInitiation_mainContent)
    }

    fun enterSharesAmount(shares: String) {
        sharesAmountInput.perform {
            edit.clearText()
            edit.typeText(shares)
        }
    }

    fun clickOnReviewOrderButton() {
        reviewOrderButton.click()
    }

    fun assertIfBuyMarketOrderScreenIsDisplayed() {
        orderInitiationMainContentView.isDisplayed()
    }
}