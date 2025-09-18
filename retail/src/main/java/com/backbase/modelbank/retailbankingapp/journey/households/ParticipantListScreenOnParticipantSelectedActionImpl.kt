package com.backbase.modelbank.retailbankingapp.journey.households

import com.backbase.android.app.AppRouting
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenOnParticipantSelectedAction
import com.backbase.android.retail.journey.households.usecase.response.ParticipantItem
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants.PARTICIPANT_USER_ID
import org.koin.core.context.loadKoinModules
import org.koin.java.KoinJavaComponent.getKoin

/**
 * An implementation of [ParticipantListScreenOnParticipantSelectedAction] that navigates to the dashboard journey.
 *
 * @property appRouting The [AppRouting] instance to be used to navigate to the dashboard journey.
 */
class ParticipantListScreenOnParticipantSelectedActionImpl(
    private val appRouting: AppRouting
) : ParticipantListScreenOnParticipantSelectedAction {

    override fun navigate(participantItem: ParticipantItem) {
        val workspaceConfig = getKoin().get<WorkspacesJourneyConfiguration>()
        val updatedWorkspaceConfig = updateWorkspaceConfig(workspaceConfig, DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_loggingIntoNewWorkspaceTitle_parentToChild))

        participantItem.let {
            val workspace = Workspace {
                id = it.serviceAgreementId
                name = "${it.firstName} ${it.lastName}"
                description = ""
                isMaster = false
                additions = mapOf(
                    PARTICIPANT_LEGAL_ENTITY_QUALIFIER to it.legalEntityId,
                    PARTICIPANT_USER_ID to it.userId
                )
            }
            val workspacesModule = WorkspacesJourney.create(
                workspacesJourneyConfiguration = updatedWorkspaceConfig,
                workspace = workspace
            )
            loadKoinModules(workspacesModule)
            appRouting.getNavController()
                .navigate(R.id.action_to_workspaceSelector)
        }

    }
}