package com.backbase.modelbank.retailbankingapp.journey.households

import android.util.Log
import androidx.annotation.VisibleForTesting
import com.backbase.android.app.AppRouting
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.DefaultWorkspacesJourneyConfiguration
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.secure.storage.ReadValueResult
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_IDENTIFIER
import com.backbase.modelbank.retailbankingapp.workspaces.RetailWorkspacesSelectorRouting.Companion.PERSISTED_SERVICE_AGREEMENT_NAME
import com.backbase.modelbank.retailbankingapp.workspaces.retailWorkspaceSelectorConfiguration
import com.backbase.modelbank.retailbankingapp.workspaces.retailWorkspaceSelectorTextConfiguration
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules
import org.koin.core.qualifier.StringQualifier
import org.koin.java.KoinJavaComponent.getKoin

val FAMILY_BOTTOM_TAB = StringQualifier("familyTab")
@VisibleForTesting
internal const val USER_PLAN_ID_FAMILY_ADULT =  "us_family_adult_in_family_context"
@VisibleForTesting
internal const val USER_PLAN_ID_FAMILY_JUNIOR =  "us_family_junior_in_family_context"

fun saveHouseholdsContext(householdsContext: HouseholdsContext) {
    getKoin().declare(householdsContext)
}

fun resetHouseholdsContext() {
    getKoin().declare(HouseholdsContext(participantLegalEntityId = null, userId = null))
}

fun userIdentifier(): String? {
    return getKoin().getOrNull<HouseholdsContext>()?.userId
}

fun targetLegalEntityIdentifier(): String? {
    val value = getKoin().getOrNull<HouseholdsContext>()?.participantLegalEntityId
    Log.d("targetLegalEntityIdentifier", "Value: $value")
    return value
//    return getKoin().getOrNull<HouseholdsContext>()?.participantLegalEntityId
}

fun saveShouldRouteToFamilyTab(value: Boolean?) {
    getKoin().declare(value, FAMILY_BOTTOM_TAB)
}

fun shouldRouteToFamilyTab(): Boolean? {
    return getKoin().getOrNull<Boolean>(FAMILY_BOTTOM_TAB)
}

fun navigateToWorkSpaceSelector(appRouting: AppRouting) {
    saveShouldRouteToFamilyTab(true)
    val workspaceConfig = getKoin().get<WorkspacesJourneyConfiguration>()
    val updatedWorkspaceConfig = updateWorkspaceConfig(workspaceConfig,DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_loggingIntoNewWorkspaceTitle_childToParent))
    val secureStorage = getKoin().get<SecureStorageWrapper>()
    val userRepository = getKoin().get<UserRepository>()
    var workspacesModule = WorkspacesJourney.create(
        workspacesJourneyConfiguration = workspaceConfig
    )
    unloadKoinModules(workspacesModule)
    val persistServiceAgreementId =
        secureStorage.readValue(PERSISTED_SERVICE_AGREEMENT_IDENTIFIER)
    val persistServiceAgreementName =
        secureStorage.readValue(PERSISTED_SERVICE_AGREEMENT_NAME)

    val workspace = Workspace {
        id = if (persistServiceAgreementId is ReadValueResult.Found)
            persistServiceAgreementId.value else userRepository.getUserInfo().serviceAgreementId
        name =
            if (persistServiceAgreementName is ReadValueResult.Found)
                persistServiceAgreementName.value else userRepository.getUserInfo().serviceAgreementName
        description = ""
        isMaster = false
    }
    workspacesModule = WorkspacesJourney.create(
        workspacesJourneyConfiguration = updatedWorkspaceConfig,
        workspace = workspace
    )
    loadKoinModules(workspacesModule)
    appRouting.getNavController()
        .navigate(R.id.action_to_workspaceSelector)
}

internal fun isAdultInHouseholdContext(): Boolean =
    getKoin().getOrNull<HouseholdsContext>()?.userPlanExternalId == USER_PLAN_ID_FAMILY_ADULT

internal fun isJuniorInHouseholdContext(): Boolean =
    getKoin().getOrNull<HouseholdsContext>()?.userPlanExternalId == USER_PLAN_ID_FAMILY_JUNIOR

fun updateWorkspaceConfig(workspaceConfig: WorkspacesJourneyConfiguration, loginTitle : DeferredText): WorkspacesJourneyConfiguration{
    val workspaceConfiguration = DefaultWorkspacesJourneyConfiguration {
        workspacesSwitcherScreenConfiguration = workspaceConfig.workspacesSwitcherScreenConfiguration
        workspacesSelectorScreenConfiguration = retailWorkspaceSelectorConfiguration {
            background = workspaceConfig.workspacesSelectorScreenConfiguration.background
            titleTextColor = workspaceConfig.workspacesSelectorScreenConfiguration.titleTextColor
            errorTitleColor = workspaceConfig.workspacesSelectorScreenConfiguration.errorTitleColor
            errorButtonBackgroundColor = workspaceConfig.workspacesSelectorScreenConfiguration.errorButtonBackgroundColor
            errorButtonTextColor = workspaceConfig.workspacesSelectorScreenConfiguration.errorButtonTextColor
            headerImage = workspaceConfig.workspacesSelectorScreenConfiguration.headerImage
            loadingProgressBarColor = workspaceConfig.workspacesSelectorScreenConfiguration.loadingProgressBarColor
            logoutAction = workspaceConfig.workspacesSelectorScreenConfiguration.logoutAction
            uiDataMapper = workspaceConfig.workspacesSelectorScreenConfiguration.uiDataMapper
            workspacePurposeFilterConfiguration = workspaceConfig.workspacesSelectorScreenConfiguration.workspacePurposeFilterConfiguration
            text = retailWorkspaceSelectorTextConfiguration{
                workspaceSelectorTitle = workspaceConfig.workspacesSelectorScreenConfiguration.text.workspaceSelectorTitle
                noInternetErrorTitle = workspaceConfig.workspacesSelectorScreenConfiguration.text.noInternetErrorTitle
                noInternetErrorMessage = workspaceConfig.workspacesSelectorScreenConfiguration.text.noInternetErrorMessage
                actionButtonTitle = workspaceConfig.workspacesSelectorScreenConfiguration.text.actionButtonTitle
                genericErrorTitle = workspaceConfig.workspacesSelectorScreenConfiguration.text.genericErrorTitle
                genericErrorMessage = workspaceConfig.workspacesSelectorScreenConfiguration.text.genericErrorMessage
                noWorkspaceErrorTitle = workspaceConfig.workspacesSelectorScreenConfiguration.text.noWorkspaceErrorTitle
                noWorkspaceErrorMessage = workspaceConfig.workspacesSelectorScreenConfiguration.text.noWorkspaceErrorMessage
                loggingIntoNewWorkspaceTitle = loginTitle
            }
        }
    }
    return workspaceConfiguration
}