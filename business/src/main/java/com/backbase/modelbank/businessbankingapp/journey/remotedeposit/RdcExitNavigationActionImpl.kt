package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import androidx.navigation.NavController
import com.backbase.android.retail.journey.rdc.ExitNavigateAction

internal class RdcExitNavigationActionImpl(
    private val navController: NavController
) : ExitNavigateAction {

    override fun navigate() {
        navController.popBackStack()
    }
}