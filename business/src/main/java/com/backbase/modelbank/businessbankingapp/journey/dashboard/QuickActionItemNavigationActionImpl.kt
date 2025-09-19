package com.backbase.modelbank.businessbankingapp.journey.dashboard

import androidx.navigation.NavController
import com.backbase.android.business.journey.contacts.config.BusinessContactsManagerJourneyConfiguration
import com.backbase.android.business.journey.contacts.util.formlauncher.FormLauncher
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.journey.dashboard.quickactions.router.QuickActionItemNavigationAction
import com.backbase.modelbank.businessbankingapp.R

class QuickActionItemNavigationActionImpl(
    private val appRouting: NavController?,
    private val cmjConfiguration: BusinessContactsManagerJourneyConfiguration,
) : QuickActionItemNavigationAction {

    override fun navigate(quickActionItemConfiguration: QuickActionItemConfiguration) {
        if (appRouting == null) {
            BBLogger.debug("QuickActionItemNavigation", "NavController (appRouting) is null")
            return
        }
        when (quickActionItemConfiguration.id) {
            DashboardQuickActionItemIdentifiers.TRANSFER, DashboardQuickActionItemIdentifiers.DEPOSIT -> {
                quickActionItemConfiguration.action.invoke(appRouting)
            }

            DashboardQuickActionItemIdentifiers.ADD_CONTACT -> {
                FormLauncher.addContact(
                    navController = appRouting,
                    configuration = cmjConfiguration,
                    actionId = R.id.action_bb_dashboard_journey_dashboardFragment_to_contacts_manager_journey_form_launcher
                )
            }
        }
    }
}