package com.backbase.modelbank.retailbankingapp.experiencemanager

import android.content.Context
import android.util.Log
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apprating.AppRatingHandler
import com.backbase.android.app.ext.setThemeTo
import com.backbase.android.app.ext.setThemeToDefault
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.android.remoteconfig.RemoteConfig
import com.backbase.android.retail.journey.experience_manager.experiencemanagerscreen.ExperienceManagerNavigationAction
import com.backbase.android.retail.journey.experience_manager.model.UserExperienceConfiguration
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.engagementchannels.banners.overlays.ui.OverlaysScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier
import com.backbase.modelbank.retailbankingapp.journey.households.saveHouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.households.userIdentifier
import com.backbase.modelbank.retailbankingapp.journey.resetJourneyModulesPostUserPlan
import com.backbase.modelbank.retailbankingapp.journey.setUpJourneysWithWithEntitlementsAndPlan
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.java.KoinJavaComponent.getKoin

class ExperienceManagerNavigationActionImpl(
    private val appRouting: AppRouting,
    private val allowedFeatures: Set<UserEntitlementFeature>,
    private val menuConfiguration: MenuConfiguration,
    private val context: Context,
    private val overlaysManager: OverlaysManager,
    private val coroutineScope: CoroutineScope,
    private val appRatingHandler: AppRatingHandler,
    private val remoteConfig: RemoteConfig
) : ExperienceManagerNavigationAction {
    override fun onNavigate(userExperienceConfiguration: UserExperienceConfiguration?) {

        userExperienceConfiguration?.theme.let { theme ->
            when (ThemeType.fromString(theme)) {
                ThemeType.Default -> appRouting.getAppCompatActivity()?.setThemeToDefault()
                ThemeType.Thrive -> appRouting.getAppCompatActivity()
                    ?.setThemeTo(R.style.Theme_Backbase_USPrototype_Thrive)

                null -> appRouting.getAppCompatActivity()?.setThemeToDefault()
            }
        }

        userExperienceConfiguration?.navigation?.let { navigationConfigurations ->
            updateNavigationConfiguration(
                navigationConfigurations,
                allowedFeatures,
                menuConfiguration,
                context
            )
        }

        userExperienceConfiguration?.dashboard?.let { dashboardTiles ->
            reloadDashboardModule(dashboardTiles, allowedFeatures)
        }

        userExperienceConfiguration?.userPlan?.let { userPlan ->

            coroutineScope.launch {
                appRatingHandler.setPlanIdForRemoteConfig(userPlan.id, remoteConfig)
            }


            resetJourneyModulesPostUserPlan(allowedFeatures)
            val currentContext = getKoin().getOrNull<HouseholdsContext>()
            Log.d("DEBUG", "Current context before saving: $currentContext")

            // update `HouseholdContext` with `UserPlan.externalId`.
            saveHouseholdsContext(
                HouseholdsContext(
                    targetLegalEntityIdentifier(),
                    userPlan.externalId,
                    userIdentifier()
                )
            )

            setUpJourneysWithWithEntitlementsAndPlan(allowedFeatures, userPlan)
        }

        if (overlaysManager.isUserRegistered == true) {
            showOverlaysScreen()
        }

        appRouting.getNavController()
            .navigateSafe(R.id.action_experienceManagerJourney_to_transition_animation_screen)
    }

    private fun showOverlaysScreen() {
        overlaysManager.showOverlaysScreen(
            coroutineScope = coroutineScope,
            eventsBlocker = listOf(
                OverlaysManager.OverlaysSensitiveEvent.PUSH_NOTIFICATION_RECEIVED_BEFORE_LOGIN
            )
        ) {
            appRouting.getNavController().navigate(
                R.id.action_to_overlaysScreen,
                OverlaysScreen.getArgs(it)
            )
        }
    }
}

sealed class ThemeType(val name: String) {
    data object Default : ThemeType("default")
    data object Thrive : ThemeType("thrive")

    companion object {
        fun fromString(theme: String?): ThemeType? {
            return when (theme) {
                Default.name -> Default
                Thrive.name -> Thrive
                else -> null
            }
        }
    }
}