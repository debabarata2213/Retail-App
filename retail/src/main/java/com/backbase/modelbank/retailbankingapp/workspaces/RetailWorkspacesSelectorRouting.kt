/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.workspaces

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.app.workspaces.filterFeaturesByUserPermissions
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSelectorRouting
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.utils.TAG
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants.PARTICIPANT_USER_ID
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.households.resetHouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.households.saveHouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.setupJourneysWithEntitlements
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Retail Application's workspace selector router invoked when a workspace is selected post login.
 * This router accomplishes the following operations:
 * - Filters app's features based on user permissions
 * - If there is a pending notification, then route to target screen otherwise main screen.
 */
internal class RetailWorkspacesSelectorRouting(
    private val appRouting: AppRouting,
    private val userRepository: UserRepository,
    private val coroutineScope: CoroutineScope,
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement>,
    private val deviceManagementTokenSynchronizer: DeviceManagementTokenSynchronizer,
    private val authClient: BBIdentityAuthClient,
    private val secureStorageWrapper: SecureStorageWrapper
) : WorkspaceSelectorRouting {

    override fun onError() {
        BBLogger.error(TAG, "WorkspaceSelectorRouting onError called")
    }

    override fun onExit(navController: NavController, navigationActionId: Int, args: Bundle?) {
        navController.navigate(navigationActionId, args)
    }

    override fun onNoWorkspacesFound() {
        BBLogger.error(TAG, "WorkspaceSelectorRouting onNoWorkspacesFound called")
        appRouting.getNavController().popBackStack()
    }

    override fun onWorkspaceSelectedV2(workspaceInfo: WorkspaceInfo): Int {
        handleParticipantLegalEntity(workspaceInfo)
        coroutineScope.launch {
            handleUserContextUpdate(workspaceInfo)
            filterAndSetupJourneys(workspaceInfo)
            synchronizeDeviceManagementToken()
        }

        return R.id.action_workspaceSelectorJourney_to_experience_manager_journey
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
        setupJourneysWithEntitlements(
            allowedFeatures = allowedFeatures
        )

    }

    private fun synchronizeDeviceManagementToken() {
        deviceManagementTokenSynchronizer.deviceId = authClient.deviceRegistrationManager.deviceId
    }

    /**
     *  Unloads the previous workspace module and reloads it with the participant legal entity ID,
     *  ensuring that the current workspace context is updated according to the participant's legal entity.
     *  Stores the [PERSISTED_SERVICE_AGREEMENT_NAME] and [PERSISTED_SERVICE_AGREEMENT_IDENTIFIER] in [SecureStorageWrapper]
     *  to persist the workspace information, which will be used to retrieve the parent context when
     *  the user returns from the kid's dashboard.
     */
    private fun handleParticipantLegalEntity(workspaceInfo: WorkspaceInfo) {
        val workspaceConfig = getKoin().get<WorkspacesJourneyConfiguration>()
        unloadKoinModules(
            WorkspacesJourney.create(
                workspacesJourneyConfiguration = workspaceConfig
            )
        )
        loadKoinModules(WorkspacesJourney.create(workspacesJourneyConfiguration = retailWorkspaceJourneyConfiguration())) // Reverting the family banking configuration changes to default.
        val householdsContext =
            workspaceInfo.workspace.additions?.get(PARTICIPANT_LEGAL_ENTITY_QUALIFIER)?.let {
                HouseholdsContext(participantLegalEntityId = it, userId = workspaceInfo.workspace.additions?.get(
                    PARTICIPANT_USER_ID))
            }

        if (householdsContext != null) {
            saveHouseholdsContext(householdsContext)
        } else {
            resetHouseholdsContext()
            secureStorageWrapper.storeValue(
                PERSISTED_SERVICE_AGREEMENT_NAME,
                workspaceInfo.workspace.name
            )
            secureStorageWrapper.storeValue(
                PERSISTED_SERVICE_AGREEMENT_IDENTIFIER,
                workspaceInfo.workspace.id
            )
        }

    }

    internal companion object {
        const val PERSISTED_SERVICE_AGREEMENT_NAME = "persistedServiceAgreementName"
        const val PERSISTED_SERVICE_AGREEMENT_IDENTIFIER = "persistedServiceAgreementIdentifier"
    }
}
