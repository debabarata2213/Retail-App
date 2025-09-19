package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.journey.dashboard.edit.router.ReorderTilesNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId
import com.backbase.modelbank.businessbankingapp.R

internal class ReorderTileNavigationImpl(instanceId: DashboardInstanceId? = null) :
    ReorderTilesNavigation {
    val args = Bundle().apply {
        putParcelable(DashboardJourney.INSTANCE_ID, instanceId)
    }

    override fun closeButtonAction(navController: NavController) {
        navController.navigateUp()
    }

    override fun updateButtonAction(navController: NavController) {
        navController.navigateUp()
    }

    override fun detailButtonNavigation(navController: NavController) {
        navController.navigate(
            R.id.action_bb_dashboard_journey_reorderTilesFragment_to_bb_dashboard_journey_quickActionTileReorderFragment,
            args
        )
    }
}