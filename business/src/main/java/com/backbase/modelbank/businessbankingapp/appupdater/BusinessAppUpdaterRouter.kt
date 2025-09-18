/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.appupdater

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.backbase.android.app.AppRouting
import com.backbase.android.updater.AppUpdaterRouter
import com.backbase.modelbank.businessbankingapp.R

internal class BusinessAppUpdaterRouter(
    private val context: Context,
    private val appRouting: AppRouting,
) : AppUpdaterRouter {

    override fun onMandatoryUpdateChosen() {
        openAppStoreForUpdate()
    }

    override fun onRecommendedUpdateChosen() {
        openAppStoreForUpdate()
    }

    override fun onRecommendedUpdateDismissed() {
        appRouting.getNavController().navigate(R.id.action_appUpdater_to_authenticationJourney)
    }

    private fun openAppStoreForUpdate() {
        val intent = Intent().apply {
            action = Intent.ACTION_VIEW
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            data =
                Uri.parse("market://details?id=${context.packageName}")
        }
        context.startActivity(intent)
    }
}
