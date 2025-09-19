package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components

import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView

object AllocationsComponent {
    private val allocationPieChart = KView { withId(R.id.wealthCommon_pieChartView) }
    private val allocationItems = KView {
        withId(R.id.diDashboard_dashboard_allocationCard_allocationItemsView)
    }

    fun assertIfAllocationsChartIsDisplayed() {
        allocationPieChart.isDisplayed()
    }

    fun assertIfAllocationLabelsAreDisplayed() {
        allocationItems.hasDescendant {
            withId(R.id.wealthCommon_allocationsItem_indicator)
            isDisplayed()
        }
        allocationItems.hasDescendant {
            withId(R.id.wealthCommon_allocationsItem_allocationName)
            isDisplayed()
            withAnyText()
        }
        allocationItems.hasDescendant {
            withId(R.id.wealthCommon_allocationsItem_allocationValue)
            isDisplayed()
        }
    }
}