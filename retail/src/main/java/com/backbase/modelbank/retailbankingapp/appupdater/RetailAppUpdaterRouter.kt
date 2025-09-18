/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.appupdater

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorConfiguration
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorJourney
import com.backbase.android.updater.AppUpdaterRouter
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.localeselector.isLocaleSelectionEnabled

internal class RetailAppUpdaterRouter(
    private val context: Context,
    private val appRouting: AppRouting,
    private val localeSelectorConfiguration: LocaleSelectorConfiguration?,
) : AppUpdaterRouter {

    override fun onMandatoryUpdateChosen() {
        openAppStoreForUpdate()
    }

    override fun onRecommendedUpdateChosen() {
        openAppStoreForUpdate()
    }

    override fun onRecommendedUpdateDismissed() {
        if (localeSelectorConfiguration.isLocaleSelectionEnabled()) {
            appRouting.getNavController().navigate(
                R.id.action_global_localeSelector,
                bundleOf(LocaleSelectorJourney.MODE to LocaleSelectorJourney.Mode.SELECT)
            )
        } else {
            appRouting.getNavController().navigate(R.id.action_appUpdater_to_authenticationJourney)
        }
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