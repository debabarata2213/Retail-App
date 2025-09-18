/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.workspaces

import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.feature_filter.setupJourneysWithEntitlements
import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.modelbank.businessbankingapp.feature_filter.BottomMenuViewModel
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.app.workspaces.filterFeaturesByUserPermissions
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSwitcherRouting
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Implementation of [WorkspaceSwitcherRouting] interface
 */
internal class BusinessWorkspaceSwitcherRouting(
    private val workspaceUpdater: WorkspaceUpdater,
    private val user: User,
    private val coroutineScope: CoroutineScope,
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement> = getKoin().get(),
    private val deviceManagementTokenSynchronizer: DeviceManagementTokenSynchronizer = getKoin().get(),
    private val authClient: BBIdentityAuthClient = getKoin().get(),
    private val bottomMenuViewModel: BottomMenuViewModel,
) : WorkspaceSwitcherRouting {
    override fun onWorkspaceSwitchedV2(workspaceInfo: WorkspaceInfo): Int {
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
        }

        runBlocking {
            job.join()
        }

        return R.id.homeTabBusiness
    }
}
