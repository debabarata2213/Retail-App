package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.journey.dashboard.edit.router.EditDashboardNavigation
import com.backbase.android.journey.dashboard.koin.DashboardInstanceId
import com.backbase.android.secure.storage.ReadValueResult

internal class EditDashboardNavigationImpl(
    private val secureStorage: SecureStorageWrapper,
    instanceId: DashboardInstanceId? = null
) :
    EditDashboardNavigation {
    val args = Bundle().apply {
        putParcelable(DashboardJourney.INSTANCE_ID, instanceId)
    }

    override fun navigate(navController: NavController) {
        isIntroScreenEnabled(navController)
    }

    private fun isIntroScreenEnabled(navController: NavController) {

        when (secureStorage.readValue(SHOW_INTRO_SCREEN)) {

            /**
             * [ReadValueResult.Found] indicates the results of [ReadValueResult].
             */
            is ReadValueResult.Found -> {
                navController
                    .navigate(
                        R.id.action_bb_dashboard_journey_dashboardFragment_to_reorderTilesFragment,
                        args
                    )
            }

            /**
             * [ReadValueResult.NotFound] indicates that there's was no result found.
             * Hence, this means introduction screen needs to be shown.
             */
            ReadValueResult.NotFound -> {
                secureStorage.storeValue(SHOW_INTRO_SCREEN, false.toString())
                navController
                    .navigate(
                        R.id.action_bb_dashboard_journey_dashboardFragment_to_dashboardIntroFragment,
                        args
                    )
            }

            /**
             * [ReadValueResult.Error] indicating that an unhandled [Throwable] has been thrown.
             * [ReadValueResult.EmptyKey] indicates that the searching key does not contain any character.
             */
            ReadValueResult.EmptyKey, is ReadValueResult.Error ->
                BBLogger.debug(SHOW_INTRO_SCREEN, "Could not read the stored value")
        }
    }

    companion object {
        const val SHOW_INTRO_SCREEN = "Show_intro_screen"
    }
}