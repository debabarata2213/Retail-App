package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard

import com.backbase.android.wealth.journey.diDashboard.R
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components.AllocationsComponent
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components.HeaderComponent
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components.LatestNewsComponent
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components.PortfolioListComponent
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components.ValueOverTimeComponent
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen

object InvestingDashboardScreen: Screen<InvestingDashboardScreen>() {
    private val dashboardContentView = KView { withId(R.id.wealthDashboard_dashboard_content) }
    private val customizeButton = KView {
        withId(R.id.icon_frame)
        withParent {
            withDescendant {
                withText(R.string.wealthDiDashboard_dashboard_ctaComponent_customiseTitle)
            }
        }
    }

    init {
        assertIfDashboardScreenIsDisplayed()
    }

    fun assertIfDashboardScreenIsDisplayed() {
        dashboardContentView.isDisplayed()
    }

    fun headerCard(func: HeaderComponent.() -> Unit): HeaderComponent {
        return HeaderComponent.apply(func)
    }

    fun allocationsCard(func: AllocationsComponent.() -> Unit): AllocationsComponent {
        return AllocationsComponent.apply(func)
    }

    fun latestNewsCard(func: LatestNewsComponent.() -> Unit): LatestNewsComponent {
        return LatestNewsComponent.apply(func)
    }

    fun valueOverTimeCard(func: ValueOverTimeComponent.() -> Unit): ValueOverTimeComponent {
        return ValueOverTimeComponent.apply(func)
    }

    fun portfolioListCard(func: PortfolioListComponent.() -> Unit): PortfolioListComponent {
        return PortfolioListComponent.apply(func)
    }

    fun tapOnCustomizeButton() {
        customizeButton.click()
    }
}