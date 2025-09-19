/*
* Created by Backbase R&D B.V. on 08/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.getAuthenticatedUserName
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.identity.journey.authentication.routing.api.AuthenticationRouter
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules
import org.koin.java.KoinJavaComponent.getKoin

internal class BusinessAuthenticationRouter(
    private val appRouting: AppRouting,
    private val userRepository: UserRepository = getKoin().get(),
    private val storage: SecureStorageWrapper = getKoin().get(),
    private val workspaceConfiguration: WorkspacesJourneyConfiguration = getKoin().get(),
) : AuthenticationRouter {

    private var workspacesModule = WorkspacesJourney.create(
        workspacesJourneyConfiguration = workspaceConfiguration
    )

    override fun onAuthenticated() {
        userRepository.saveUsername(getAuthenticatedUserName(storage).toCharArray())

        unloadKoinModules(workspacesModule)

        if (userRepository.isServiceAgreementSelected()) {
            val user = userRepository.getUserInfo()
            val workspace = Workspace {
                id = user.serviceAgreementId
                name = user.serviceAgreementName
                description = ""
                isMaster = false
            }
            workspacesModule = WorkspacesJourney.create(
                workspacesJourneyConfiguration = workspaceConfiguration,
                workspace = workspace
            )
        }
        loadKoinModules(workspacesModule)
        appRouting.getNavController()
            .navigate(R.id.action_authenticationJourneyFragment_to_workspaceSelector)
    }
}
