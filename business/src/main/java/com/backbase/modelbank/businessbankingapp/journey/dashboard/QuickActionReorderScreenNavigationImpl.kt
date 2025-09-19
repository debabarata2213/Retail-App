package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.journey.dashboard.edit.router.QuickActionReorderScreenNavigation

/**
 * @author Backbase R&D B.V on 03/03/2024.
 * quick action reorder screen router implementation
 * @property navMenuRouting: Navigation controller from nav menu
 */
internal class QuickActionReorderScreenNavigationImpl :
    QuickActionReorderScreenNavigation {

    override fun closeButtonAction(navController: NavController) {
        navController.popBackStack()
    }

    override fun updateButtonAction(navController: NavController) {
        navController.popBackStack()
    }

}