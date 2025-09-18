/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.workspaces

import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.app.workspaces.filterFeaturesByUserPermissions
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSwitcherRouting
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.setupJourneysWithEntitlements
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_IDENTIFIER
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_NAME
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Retail Application's default workspace switch implementation, which does the following operations:
 * - Pops Workspace switcher screen off of the back stack.
 * - Filters app's features based on user permissions
 * - Removes app's main screen which contains entry point of "Choose Profile" from memory, and re-navigates to it again.
 *      -- This step is required to reflect changes in allowed feature set.
 */
internal class RetailWorkspaceSwitcherRouting(
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement>,
    private val userRepository: UserRepository,
    private val coroutineScope: CoroutineScope,
    private val secureStorageWrapper: SecureStorageWrapper
) : WorkspaceSwitcherRouting {

    override fun onWorkspaceSwitchedV2(workspaceInfo: WorkspaceInfo): Int {
        secureStorageWrapper.storeValue(PERSISTED_SERVICE_AGREEMENT_NAME, workspaceInfo.workspace.name)
        secureStorageWrapper.storeValue(PERSISTED_SERVICE_AGREEMENT_IDENTIFIER, workspaceInfo.workspace.id)
        coroutineScope.launch {
            handleUserContextUpdate(workspaceInfo)
            filterAndSetupJourneys(workspaceInfo)
        }
        return R.id.action_workspaceSwitcher_to_experience_manager_journey
    }

    /**
     * Updates the user context in the [UserRepository] with the new workspace.
     */
    private suspend fun handleUserContextUpdate(workspaceInfo: WorkspaceInfo) {
        val user = userRepository.getUserInfo()
        userRepository.saveUserInfo(
            user.apply { userContext = workspaceInfo.workspace.name }
        )
        WorkspaceUpdater.updateSelectedWorkspace(workspaceInfo)
    }

    /**
     * Filters the allowed features based on the user entitlements and permissions.
     */
    private suspend fun filterAndSetupJourneys(workspaceInfo: WorkspaceInfo) {
        val allowedFeatures = filterFeaturesByUserPermissions(
            featureFilterUseCase = featureFilterUseCase,
            featureFilterRuleMap = userEntitlementFeatureFilterMap,
            entitlements = workspaceInfo.entitlements
        )
        setupJourneysWithEntitlements(allowedFeatures)
    }
}
