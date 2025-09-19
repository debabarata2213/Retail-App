/*
* Created by Backbase R&D B.V. on 08/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.getAuthenticatedUserName
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.identity.journey.authentication.routing.api.AuthenticationRouter
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.secure.storage.ReadValueResult
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_IDENTIFIER
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_NAME
import org.koin.core.context.loadKoinModules
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Handles routing logic after successful user authentication in the retail application.
 *
 * @property appRouting Manages the navigation within the app.
 * @property userRepository The repository responsible for storing user-related data, such as the
 *                          authenticated username.
 * @property storage A secure storage wrapper used to retrieve sensitive data, such as the authenticated
 *                   username, from a secure storage mechanism.
 */
internal class RetailAuthenticationRouter(
    private val appRouting: AppRouting,
    private val userRepository: UserRepository = getKoin().get(),
    private val storage: SecureStorageWrapper = getKoin().get(),
) : AuthenticationRouter {

    override fun onAuthenticated() {
        userRepository.saveUsername(getAuthenticatedUserName(storage).toCharArray())
        val workspaceConfig = getKoin().get<WorkspacesJourneyConfiguration>()
        var workspacesModule = WorkspacesJourney.create(
            workspacesJourneyConfiguration = workspaceConfig
        )

        if (userRepository.isServiceAgreementSelected()) {
            val user = userRepository.getUserInfo()
            val persistServiceAgreementId =
                storage.readValue(PERSISTED_SERVICE_AGREEMENT_IDENTIFIER)
            val persistServiceAgreementName =
                storage.readValue(PERSISTED_SERVICE_AGREEMENT_NAME)

            val workspace = Workspace {
                id = if (persistServiceAgreementId is ReadValueResult.Found)
                    persistServiceAgreementId.value else user.serviceAgreementId
                name =
                    if (persistServiceAgreementName is ReadValueResult.Found)
                        persistServiceAgreementName.value else user.serviceAgreementName
                description = ""
                isMaster = false
            }
            workspacesModule = WorkspacesJourney.create(
                workspacesJourneyConfiguration = workspaceConfig,
                workspace = workspace
            )
        }

        loadKoinModules(workspacesModule)
        appRouting.getNavController()
            .navigate(R.id.action_authenticationJourneyFragment_to_workspaceSelector)
    }
}
