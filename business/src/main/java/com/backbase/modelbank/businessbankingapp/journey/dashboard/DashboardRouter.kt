package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting

class DashboardRouter : DashboardRouting {

    private var dashboardNavController: NavController? = null

    override fun bind(navController: NavController) {
        dashboardNavController = navController
    }

    override fun getNavController(): NavController? {
        return dashboardNavController
    }

    override fun unbind() {
        dashboardNavController = null
    }
}