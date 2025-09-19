/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting

/**
 * Router implementation for Dashboard Router
 */
internal class DashboardRouter : DashboardRouting {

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
