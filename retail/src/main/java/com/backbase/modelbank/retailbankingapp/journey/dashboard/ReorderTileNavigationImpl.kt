package com.backbase.modelbank.retailbankingapp.journey.dashboard

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.journey.dashboard.edit.router.ReorderTilesNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting
import com.backbase.modelbank.retailbankingapp.R

class ReorderTileNavigationImpl(
    private val appRouting: AppRouting,
    dashboardInstanceId: DashboardInstanceId? = null,
) : ReorderTilesNavigation {
    val args = Bundle().apply {
        putParcelable(DashboardJourney.INSTANCE_ID, dashboardInstanceId)
    }

    override fun closeButtonAction(navController: NavController) {
        appRouting.getNavController().navigate(R.id.action_to_home_tab)
    }

    override fun updateButtonAction(navController: NavController) {
        appRouting.getNavController().navigate(R.id.action_to_home_tab)
    }

    override fun detailButtonNavigation(navController: NavController) {
        navController.navigate(
            R.id.action_bb_dashboard_journey_reorderTilesFragment_to_bb_dashboard_journey_quickActionTileReorderFragment,
            args
        )
    }
}