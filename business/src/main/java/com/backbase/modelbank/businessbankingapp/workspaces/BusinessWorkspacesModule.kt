/*
* Created by Backbase R&D B.V. on 15/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.workspaces

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.apiRoot
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.notifications.PushNotificationsAppStateProvider
import com.backbase.android.app.workspaces.DefaultWorkspacesJourneyConfiguration
import com.backbase.android.app.workspaces.workspacesModule
import com.backbase.android.business.journey.workspaces.WorkspacesJourney
import com.backbase.android.business.journey.workspaces.accesscontrol_client_2.WorkspacesUseCaseImpl
import com.backbase.android.business.journey.workspaces.config.PurposeFilterModeConfig
import com.backbase.android.business.journey.workspaces.config.WorkspacePurposeFilterConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSelectorScreenConfiguration
import com.backbase.android.business.journey.workspaces.config.WorkspaceSwitcherScreenConfiguration
import com.backbase.android.client.gen2.accesscontrolclient3.api.UserContextApi
import com.backbase.android.client.gen2.accesscontrolclient3.api.UsersApi
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.animation.lottie.DeferredLottieDrawable
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.notifications.BusinessPushNotificationRouter
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI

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
            DefaultWorkspacesJourneyConfiguration {
                workspacesSelectorScreenConfiguration = businessWorkspaceSelectorConfiguration()
                workspacesSwitcherScreenConfiguration = businessWorkspaceSwitcherConfiguration()
            }
        }
        workspacesUseCase = {
            WorkspacesUseCaseImpl(
                userContextApi = get(),
                userRepository = get(),
            )
        }
        workspaceSelectorRouting = {
            BusinessWorkspacesSelectorRouting(
                appRouting = get(),
                user = get(),
                overlaysManager = get(),
                workspaceUpdater = get(),
                coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
                bottomMenuViewModel = get(),
                notificationsFramework = get(),
                notificationRouter = BusinessPushNotificationRouter(
                    appRouting = get<AppRouting>(),
                    appStateProvider = get<PushNotificationsAppStateProvider>(),
                    notificationStore = get<NotificationStore>()
                )
            )
        }
        workspaceSwitcherRouting = {
            BusinessWorkspaceSwitcherRouting(
                user = get(),
                workspaceUpdater = get(),
                coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
                bottomMenuViewModel = get()

            )
        }
    }
}

internal fun injectWorkspacesJourney() {
    loadKoinModules(
        WorkspacesJourney.create(getKoin().get())
    )
}

/**
 * Default implementation of WorkspaceSelectorScreenConfiguration, supports customization for providing
 * updated values.
 *
 * @param customizations Extra function to set over-riding or new values, than default ones.
 */
internal fun businessWorkspaceSelectorConfiguration(
    customizations: WorkspaceSelectorScreenConfiguration.Builder.() -> Unit = {}
) = WorkspaceSelectorScreenConfiguration.Builder().apply {
    headerImage = DeferredDrawable.Resource(R.drawable.ic_logo_full_white_small)
    selectionAnimationSource = DeferredLottieDrawable.Resource(
        rawResId = R.raw.dashboard_transition
    )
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
internal fun businessWorkspaceSwitcherConfiguration(
    customizations: WorkspaceSwitcherScreenConfiguration.Builder.() -> Unit = {}
) = WorkspaceSwitcherScreenConfiguration.Builder().apply {
    workspacePurposeFilterConfiguration = WorkspacePurposeFilterConfiguration {
        filter = purposeFilterList
        filterMode = PurposeFilterModeConfig.OR
    }
}.apply(customizations).build()

/**
 * Order is critical in case when is used [PurposeFilterModeConfig.OR].
 * Current order is aligned with iOS
 */
private val purposeFilterList = listOf(
    "NOT_SET",
    "FAMILY_BANKING"
)
