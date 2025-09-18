package com.backbase.modelbank.retailbankingapp.journey.dashboard

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.journey.dashboard.edit.router.EditDashboardIntroScreenNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId
import com.backbase.modelbank.retailbankingapp.R

class EditDashboardIntroScreenNavigationImpl(
    private val appRouting: AppRouting,
    dashboardInstanceId: DashboardInstanceId? = null,
) : EditDashboardIntroScreenNavigation {
    val args = Bundle().apply {
        putParcelable(DashboardJourney.INSTANCE_ID, dashboardInstanceId)
    }

    override fun closeButtonAction(navController: NavController) {
        appRouting.getNavController().navigate(R.id.action_to_home_tab)
    }

    override fun navigateTo(navController: NavController) =
        navController.navigate(R.id.action_dashboardIntroFragment_to_reorderTilesFragment, args)

}