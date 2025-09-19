package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.journey.households.navigateToWorkSpaceSelector
import com.backbase.android.journey.dashboard.quickactions.router.DashboardScreenNavigateUpAction

class DashboardScreenNavigateUpActionImpl(val appRouting: AppRouting) : DashboardScreenNavigateUpAction {
    override fun navigate() {
        navigateToWorkSpaceSelector(appRouting = appRouting)
    }
}