package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import androidx.navigation.NavController
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryExitNavigationAction

internal class RdhExitNavigationActionImpl(private val navController: NavController) :
    RemoteDepositHistoryExitNavigationAction {

    override fun navigate() {
        navController.popBackStack()
    }
}