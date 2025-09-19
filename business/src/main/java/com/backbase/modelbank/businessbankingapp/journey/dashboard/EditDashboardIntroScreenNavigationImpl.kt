package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.journey.dashboard.edit.router.EditDashboardIntroScreenNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId

internal class EditDashboardIntroScreenNavigationImpl(instanceId: DashboardInstanceId? = null) :
    EditDashboardIntroScreenNavigation {
    val args = Bundle().apply {
        putParcelable(DashboardJourney.INSTANCE_ID, instanceId)
    }

    override fun closeButtonAction(navController: NavController) {
        navController.navigateUp()
    }

    override fun navigateTo(navController: NavController) =
        navController.navigate(R.id.action_dashboardIntroFragment_to_reorderTilesFragment, args)

}