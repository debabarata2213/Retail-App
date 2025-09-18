package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.retail.journey.more.MoreRouter

internal class RemoteDepositRouterImpl(private val navController: NavController) : MoreRouter {

    override fun onExit(navigationActionId: Int, args: Bundle?) {
        navController.navigate(navigationActionId, args)
    }
}