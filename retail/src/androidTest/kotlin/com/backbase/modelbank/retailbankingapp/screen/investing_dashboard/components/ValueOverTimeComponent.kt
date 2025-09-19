package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components

import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.switch.KSwitch

object ValueOverTimeComponent {
    private val valueOverTimeTimeChart = KView { withId(R.id.common_cumulative_chartView) }

    fun assertIfTotalValueOverTimeIsDisplayed() {
        valueOverTimeTimeChart.isDisplayed()
    }

    fun tapOnPeriodButtonWithText(buttonText: Int) {
        KSwitch(withId(R.id.diDashboard_dashboard_investmentsCard_periodSelector)) {
            withText(buttonText)
        }.click()
    }

    fun assertIfPeriodButtonWithTextIsChecked(buttonText: Int) {
        KSwitch(withId(R.id.diDashboard_dashboard_investmentsCard_periodSelector)) {
            withText(buttonText)
        }.isChecked()
    }
}