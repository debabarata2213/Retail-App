/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.workspaces

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.feature_filter.setupJourneysWithEntitlements
import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.modelbank.businessbankingapp.feature_filter.BottomMenuViewModel
import com.backbase.android.app.notifications.toNotificationRoutingData
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.app.workspaces.filterFeaturesByUserPermissions
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSelectorRouting
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.utils.TAG
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.engagementchannels.banners.overlays.ui.OverlaysScreen
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Workspace selector router implementation
 */
internal class BusinessWorkspacesSelectorRouting(
    val appRouting: AppRouting,
    private val user: User,
    private val workspaceUpdater: WorkspaceUpdater,
    private val overlaysManager: OverlaysManager,
    private val coroutineScope: CoroutineScope,
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement> = getKoin().get(),
    private val deviceManagementTokenSynchronizer: DeviceManagementTokenSynchronizer = getKoin().get(),
    private val authClient: BBIdentityAuthClient = getKoin().get(),
    private val bottomMenuViewModel: BottomMenuViewModel,
    private val notificationsFramework: NotificationsFramework,
    private val notificationStore: NotificationStore = getKoin().get(),
    private val notificationRouter: NotificationRouter = getKoin().get(),
) : WorkspaceSelectorRouting {

    private val navController by lazy { appRouting.getNavController() }


    override fun onError() {
        BBLogger.error(TAG, "WorkspaceSelectorRouting onError called")
    }

    override fun onExit(navController: NavController, navigationActionId: Int, args: Bundle?) {
        navController.navigate(navigationActionId, args)
    }

    override fun onNoWorkspacesFound() {
        BBLogger.error(TAG, "WorkspaceSelectorRouting onNoWorkspacesFound called")
        navController.popBackStack()
    }

    override fun onWorkspaceSelectedV2(workspaceInfo: WorkspaceInfo): Int {
        user.userContext = workspaceInfo.workspace.name

        val job = coroutineScope.launch {
            workspaceUpdater.updateSelectedWorkspace(workspaceInfo)

            val allowedFeatures = filterFeaturesByUserPermissions(
                featureFilterUseCase = featureFilterUseCase,
                featureFilterRuleMap = userEntitlementFeatureFilterMap,
                entitlements = workspaceInfo.entitlements
            )
            setupJourneysWithEntitlements(allowedFeatures)
            bottomMenuViewModel.updateAllowedFeatures(true)
            deviceManagementTokenSynchronizer.deviceId =
                authClient.deviceRegistrationManager.deviceId

            val notification = notificationsFramework.consumePendingNotification()

            if (notification != null) {
                notificationRouter.routeNotification(notification.toNotificationRoutingData())
                notificationStore.clearNotification()
            }

            // handle pending notification after login
            notificationStore.getPendingNotification()?.let {
                notificationRouter.routeNotification(it)
                notificationStore.clearNotification()
            }
        }

        runBlocking {
            job.join()
        }


        if (overlaysManager.isUserRegistered == true) {
            overlaysManager.showOverlaysScreen(
                coroutineScope = coroutineScope,
                eventsBlocker = listOf(OverlaysManager.OverlaysSensitiveEvent.PUSH_NOTIFICATION_RECEIVED_BEFORE_LOGIN)
            ) {
                navController.navigate(
                    R.id.action_to_overlaysScreen,
                    OverlaysScreen.getArgs(it)
                )
            }
        }
        return R.id.action_workspaces_selector_to_home_tab
    }
}