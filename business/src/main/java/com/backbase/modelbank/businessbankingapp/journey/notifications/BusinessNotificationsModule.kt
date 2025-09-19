package com.backbase.modelbank.businessbankingapp.journey.notifications

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi
import com.backbase.android.client.gen2.notificationclient3.api.NotificationsApi
import com.backbase.android.clients.engagementsapiv1.api.EngagementPreferenceApi
import com.backbase.android.clients.engagementsapiv1.api.NotificationPreferenceApi
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.engagementchannels.engagements_client_1_marketing_preferences_use_case.EngagementsClient1MarketingPreferencesUseCase
import com.backbase.engagementchannels.gen_2_arrangements_client_2_accounts_use_case.ArrangementClient2AccountsUseCase
import com.backbase.engagementchannels.gen_2_engagements_client_1_notification_settings_usecase.GenEngagementsClient1NotificationSettingsUseCase
import com.backbase.engagementchannels.notifications.AccountsUseCase
import com.backbase.engagementchannels.notifications.MarketingPreferencesUseCase
import com.backbase.engagementchannels.notifications.NotificationPreferencesUseCase
import com.backbase.engagementchannels.notifications.NotificationsConfiguration
import com.backbase.engagementchannels.notifications.NotificationsJourney
import com.backbase.engagementchannels.notifications.NotificationsJourneyScope
import com.backbase.engagementchannels.notifications.NotificationsRouter
import com.backbase.engagementchannels.notifications.NotificationsUseCase
import com.backbase.engagementchannels.notifications.gen2_notification_client_3.Gen2NotificationClient3NotificationsUseCase
import com.backbase.engagementchannels.notifications.screen.low_balance.LowBalanceNotificationSettingsConfiguration
import com.backbase.engagementchannels.notifications.screen.new_transaction.NewTransactionNotificationSettingsConfiguration
import com.backbase.engagementchannels.notifications.screen.notification_list.NotificationListScreenOnNotificationSelected
import com.backbase.engagementchannels.notifications.screen.notification_settings.NotificationSettingsConfiguration
import com.backbase.engagementchannels.notifications.screen.notification_settings.mapper.approval.ApprovalPreferencesUiDataMapper
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.Gen2NotificationClient3UnreadNotificationsUseCase
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.UnreadNotificationsUseCase
import com.backbase.modelbank.businessbankingapp.BuildConfig
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.notificationsJourneyModule(block: NotificationsJourneyDependenciesScope.() -> Unit) {
    val dependencies = NotificationsJourneyDependenciesScope().apply(block)

    scope<NotificationsJourneyScope> {
        scoped {
            NotificationPreferenceApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/engagement"),
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/arrangement-manager"),
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                backbase = get(),
                provider = get(),
                serverUri = URI("${apiRoot()}/arrangement-manager"),
            )
        }

        scoped(definition = dependencies.notificationsConfiguration)
        scoped(definition = dependencies.notificationsUseCase)
        scoped(definition = dependencies.notificationAccountsUseCase)
        scoped(definition = dependencies.notificationPreferencesUseCase)
        scoped(definition = dependencies.notificationsRouter)
        scoped(definition = dependencies.notificationListScreenOnNotificationSelected)
    }

    // these dependencies are needed app wide.
    single {
        NotificationsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/notifications-service"),
            provider = get(),
            backbase = get()
        )
    }
    single(definition = dependencies.unreadNotificationsUseCase)

    single {
        EngagementPreferenceApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = URI.create("${apiRoot()}/engagement")
        )
    }
    single(definition = dependencies.marketingPreferencesUseCase)
}

internal fun notificationsJourneyModule(allowedFeatures: Set<UserEntitlementFeature>): Module =
    module {
        notificationsJourneyModule {
            notificationsConfiguration = {
                NotificationsConfiguration {
                    notificationSettingsEnabled = DeferredBoolean.Constant(
                        allowedFeatures.contains(DefaultsUserEntitlementFeature.NOTIFICATIONS)
                    )
                    notificationSettingsConfig = NotificationSettingsConfiguration {
                        approvalsListUiDataMapper = ApprovalPreferencesUiDataMapper {
                        }
                    }
                    if (BuildConfig.IS_1RT) {
                        val preferenceSuffix = "-business"
                        lowBalanceNotificationSettingsConfig =
                            LowBalanceNotificationSettingsConfiguration {
                                preference += preferenceSuffix
                            }
                        newTransactionNotificationSettingsConfig =
                            NewTransactionNotificationSettingsConfiguration {
                                preference += preferenceSuffix
                            }
                        allowedNotificationPreferences = listOf(
                            lowBalanceNotificationSettingsConfig.preference,
                            newTransactionNotificationSettingsConfig.preference
                        )
                    }
                }
            }
            notificationsUseCase = {
                Gen2NotificationClient3NotificationsUseCase(
                    notificationsApi = get()
                )
            }
            notificationAccountsUseCase = {
                ArrangementClient2AccountsUseCase(productSummaryApi = get())
            }
            notificationPreferencesUseCase = {
                GenEngagementsClient1NotificationSettingsUseCase(preferencesClient = get())
            }
            unreadNotificationsUseCase = {
                Gen2NotificationClient3UnreadNotificationsUseCase(notificationsApi = get())
            }
            notificationsRouter = {
                NotificationsRouterImpl(get<AppRouting>())
            }
            notificationListScreenOnNotificationSelected = {
                NotificationListScreenOnNotificationSelectedImpl(get())
            }
            marketingPreferencesUseCase={
                EngagementsClient1MarketingPreferencesUseCase(engagementApi = get())
            }
        }
    }

internal class NotificationsJourneyDependenciesScope {

    /**
     * The definition for the [NotificationsConfiguration] to be used within the scope.
     */
    lateinit var notificationsConfiguration: Definition<NotificationsConfiguration>

    /**
     * The definition for the [NotificationsUseCase] to be used within the scope.
     */
    lateinit var notificationsUseCase: Definition<NotificationsUseCase>

    /**
     * The definition for the [AccountsUseCase] to be used within the scope.
     */
    lateinit var notificationAccountsUseCase: Definition<AccountsUseCase>

    /**
     * The definition for the [NotificationPreferencesUseCase] to be used within the scope.
     */
    lateinit var notificationPreferencesUseCase: Definition<NotificationPreferencesUseCase>

    /**
     * The definition for the [UnreadNotificationsUseCase] to be used within the scope.
     */
    lateinit var unreadNotificationsUseCase: Definition<UnreadNotificationsUseCase>

    /**
     * The definition for the exit router of [NotificationsJourney].
     */
    lateinit var notificationsRouter: Definition<NotificationsRouter>

    /**
     * The definition for the router triggered when a notification is selected by the user.
     */
    lateinit var notificationListScreenOnNotificationSelected: Definition<NotificationListScreenOnNotificationSelected>

    /**
     * The definition for the [MarketingPreferencesUseCase] to be used within the app.
     */
    lateinit var marketingPreferencesUseCase: Definition<MarketingPreferencesUseCase>
}