package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components

import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matchers.matchesRegex

object HeaderComponent {
    private val headerPortfolioTitle = KTextView { withId(R.id.diDashboard_header_portfolios_title) }
    private val headerLogo = KView { withId(R.id.diDashboard_header_logo) }
    private val headerTotalBalance = KTextView { withId(R.id.diDashboard_header_total_balance) }
    private val headerPerformance = KTextView { withId(R.id.diDashboard_header_performance) }

    fun assertIfPortfoliosHeaderInformationIsDisplayed() {
        headerPortfolioTitle {
            isDisplayed()
            hasText(matchesRegex("^Total balance \\d+ portfolios"))
        }
        headerLogo.isDisplayed()
        headerTotalBalance {
            isDisplayed()
        }
        headerPerformance {
            isDisplayed()
        }
    }
}