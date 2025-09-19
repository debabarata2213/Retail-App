/*
* Created by Backbase R&D B.V. on 15/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.workspaces

import android.app.Application
import android.content.Context
import android.content.res.ColorStateList
import androidx.annotation.ColorInt
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.apiRoot
import com.backbase.android.app.ext.isInLightMode
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.DefaultWorkspacesJourneyConfiguration
import com.backbase.android.app.workspaces.workspacesModule
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.accesscontrol_client_2.WorkspacesUseCaseImpl
import com.backbase.android.business.journey.workspaces.config.PurposeFilterModeConfig
import com.backbase.android.business.journey.workspaces.config.WorkspacePurposeFilterConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSelectorErrorUiDataMapper
import com.backbase.android.business.journey.workspaces.config.WorkspaceSelectorScreenConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSelectorScreenTextConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSelectorUiDataMapper
import com.backbase.android.business.journey.workspaces.config.WorkspaceSwitcherScreenConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSwitcherScreenTextConfiguration
import com.backbase.android.client.gen2.accesscontrolclient3.api.UserContextApi
import com.backbase.android.client.gen2.accesscontrolclient3.api.UsersApi
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.color.withAlpha
import com.backbase.deferredresources.drawable.DeferredColorDrawable
import com.backbase.modelbank.retailbankingapp.R
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI
import com.backbase.android.design.R as DesignSystem

internal fun workspacesModule(): Module = module {
    single {
        val uri = URI("${apiRoot()}/access-control")
        UserContextApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = uri,
            provider = get(),
            backbase = get(),
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/access-control")
        UsersApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = serverUri,
            provider = get(),
            backbase = get()
        )
    }

    workspacesModule {
        configuration = {
            retailWorkspaceJourneyConfiguration()
        }
        workspacesUseCase = {
            WorkspacesUseCaseImpl(
                userContextApi = get(),
                userRepository = get(),
            )
        }
        workspaceSelectorRouting = {
            RetailWorkspacesSelectorRouting(
                appRouting = get(),
                userRepository = get(),
                coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
                featureFilterUseCase = get(),
                deviceManagementTokenSynchronizer = get(),
                authClient = get(),
                secureStorageWrapper = get<SecureStorageWrapper>()
            )
        }
        workspaceSwitcherRouting = {
            RetailWorkspaceSwitcherRouting(
                featureFilterUseCase = get(),
                userRepository = get(),
                coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
                secureStorageWrapper = get<SecureStorageWrapper>(),
            )
        }
    }
}

internal fun injectWorkspacesJourney() {
    loadKoinModules(
        WorkspacesJourney.create(getKoin().get())
    )
}

internal val defaultBackgroundColor: DeferredColor = object : DeferredColor {
    private val lightModeColor: DeferredColor =
        DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrand)
    private val darkModeColor: DeferredColor =
        DeferredColor.Attribute(DesignSystem.attr.colorBackgroundPage)

    @ColorInt
    override fun resolve(context: Context): Int =
        if (context.isInLightMode()) {
            lightModeColor.resolve(context)
        } else {
            darkModeColor.resolve(context)
        }

    override fun resolveToStateList(context: Context): ColorStateList =
        if (context.isInLightMode()) {
            lightModeColor.resolveToStateList(context)
        } else {
            darkModeColor.resolveToStateList(context)
        }
}

internal val textColor: DeferredColor =
    DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundNeutral)

internal val errorButtonBackgroundColor: DeferredColor =
    DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundNeutral)

/**
 * Default implementation of WorkspaceSelectorScreenConfiguration, supports customization for providing
 * updated values.
 *
 * @param customizations Extra function to set over-riding or new values, than default ones.
 */
internal fun retailWorkspaceSelectorConfiguration(
    customizations: WorkspaceSelectorScreenConfiguration.Builder.() -> Unit = {}
) = WorkspaceSelectorScreenConfiguration.Builder().apply {
    background = DeferredColorDrawable(defaultBackgroundColor)
    titleTextColor = textColor
    errorTitleColor = textColor
    errorButtonBackgroundColor =
        com.backbase.modelbank.retailbankingapp.workspaces.errorButtonBackgroundColor
    errorButtonTextColor = defaultBackgroundColor
    headerImage = DeferredDrawable.Resource(R.drawable.ic_logo_full_white_small)
    loadingProgressBarColor = textColor
    logoutAction = Pair(R.id.action_workspaceSelectorJourney_to_authenticationJourney, null)
    text = retailWorkspaceSelectorTextConfiguration()
    uiDataMapper = WorkspaceSelectorUiDataMapper {
        errorView = WorkspaceSelectorErrorUiDataMapper {
            imageBackgroundColor = { DeferredColor.Resource(android.R.color.white).withAlpha(0.4f) }
        }
    }
    workspacePurposeFilterConfiguration = WorkspacePurposeFilterConfiguration {
        filter = purposeFilterList
        filterMode = PurposeFilterModeConfig.OR
    }
}.apply(customizations).build()

/**
 * Default implementation of WorkspaceSwitcherScreenConfiguration, supports customization for providing
 * updated values.
 *
 * @param customizations Extra function to set over-riding or new values, than default ones.
 */
internal fun retailWorkspaceSwitcherConfiguration(
    customizations: WorkspaceSwitcherScreenConfiguration.Builder.() -> Unit = {}
) = WorkspaceSwitcherScreenConfiguration.Builder().apply {
    loadingProgressBarColor = DeferredColor.Attribute(DesignSystem.attr.colorOnSurface)
    background = DeferredColorDrawable(DeferredColor.Attribute(DesignSystem.attr.colorBackgroundSurface2))
    text = retailWorkspaceSwitcherTextConfiguration()
    workspacePurposeFilterConfiguration = WorkspacePurposeFilterConfiguration {
        filter = purposeFilterList
        filterMode = PurposeFilterModeConfig.OR
    }
}.apply(customizations).build()

/**
 * Default implementation of WorkspaceSelectorScreenTextConfiguration, supports customization for providing
 * updated values.
 *
 * @param customizations Extra function to set over-riding or new values, than default ones.
 */
fun retailWorkspaceSelectorTextConfiguration(
    customizations: WorkspaceSelectorScreenTextConfiguration.Builder.() -> Unit = {}
) = WorkspaceSelectorScreenTextConfiguration.Builder().apply {
    workspaceSelectorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_title)
    noInternetErrorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_noInternetErrorTitle)
    noInternetErrorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_noInternetErrorMessage)
    actionButtonTitle =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_actionButtonTitle)
    genericErrorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_genericErrorTitle)
    genericErrorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_genericErrorMessage)
    noWorkspaceErrorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_noWorkspaceErrorTitle)
    noWorkspaceErrorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_workspaceSelector_noWorkspaceErrorMessage)
}.apply(customizations).build()

/**
 * Default implementation of WorkspaceSwitcherScreenTextConfiguration, supports customization for providing
 * updated values.
 *
 * @param customizations Extra function to set over-riding or new values, than default ones.
 */
private fun retailWorkspaceSwitcherTextConfiguration(
    customizations: WorkspaceSwitcherScreenTextConfiguration.Builder.() -> Unit = {}
) = WorkspaceSwitcherScreenTextConfiguration.Builder().apply {
    title = DeferredText.Resource(R.string.usApp_workspaces_switcher_title)
    nudgeTitle = DeferredText.Resource(R.string.usApp_workspaces_switcher_switchWorkspaceSuccess)
    errorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_unableToSwitchWorkspaceErrorTitle)
    errorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_unableToSwitchWorkspaceErrorMessage)
    noWorkspaceErrorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_noWorkspacesFoundErrorTitle)
    noWorkspaceErrorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_noWorkspacesAllocatedErrorMessage)
    noInternetErrorTitle =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_noInternetErrorTitle)
    noInternetErrorMessage =
        DeferredText.Resource(R.string.usApp_workspaces_switcher_noInternetErrorMessage)
}.apply(customizations).build()

internal fun retailWorkspaceJourneyConfiguration() =  DefaultWorkspacesJourneyConfiguration {
    workspacesSelectorScreenConfiguration = retailWorkspaceSelectorConfiguration()
    workspacesSwitcherScreenConfiguration = retailWorkspaceSwitcherConfiguration()
}
/**
 * Order is critical in case when is used [PurposeFilterModeConfig.OR].
 * Current order is aligned with iOS
 */
private val purposeFilterList = listOf(
    "NOT_SET",
    "FAMILY_BANKING"
)
