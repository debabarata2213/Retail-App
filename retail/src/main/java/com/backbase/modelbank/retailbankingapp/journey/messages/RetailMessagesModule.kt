/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.messages

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.messageapiv5.api.MessagecenterApi
import com.backbase.engagementchannels.gen_2_metric_client_1_messages_metric_use_case.Gen2MetricClient1MessagesMetricUseCaseImpl
import com.backbase.engagementchannels.messages.MessagesConfiguration
import com.backbase.engagementchannels.messages.MessagesJourney
import com.backbase.engagementchannels.messages.MessagesJourneyScope
import com.backbase.engagementchannels.messages.MessagesRouter
import com.backbase.engagementchannels.messages.MessagesUseCase
import com.backbase.engagementchannels.messages.attachmentpreview.AttachmentPreviewConfiguration
import com.backbase.engagementchannels.messages.compose.ComposeMessageConfiguration
import com.backbase.engagementchannels.messages.conversation.ConversationConfiguration
import com.backbase.engagementchannels.messages.gen_message_client_5.GenMessageClient5MessagesUseCase
import com.backbase.engagementchannels.messages.messagelist.MessageListConfiguration
import com.backbase.engagementchannels.messages.usecase.metric.MetricUseCase
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Configures the dependency injection for the [MessagesJourney].
 *
 * This function allows consumers to customize the implementation of various components* within the [MessagesJourney] by providing their own definitions for interfaces like
 * `MessagesConfiguration`, `MessagesRouter`, `MessagesUseCase`, and `MessagesMetricUseCase`.
 *
 * Internally, it leverages a dedicated `MessagesDependenciesScope` to collect the user-defined
 * configurations. It then utilizes Koin's scoping capabilities to ensure that these dependencies
 * are properly scoped and available within the `MessagesJourneyScope`.
 *
 * @param block The lambda where dependencies for the [MessagesJourney] are defined.
 */
internal fun Module.messagesModule(block: MessagesDependenciesScope.() -> Unit) {
    val dependencies = MessagesDependenciesScope().apply(block)

    scope<MessagesJourneyScope> {
        scoped {
            MessagecenterApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/messages-service"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(definition = dependencies.messagesConfiguration)
        scoped(definition = dependencies.messagesRouter)
        scoped(definition = dependencies.messagesUseCase)
        scoped(definition = dependencies.messagesMetricUseCase)
    }
}

/**
 * Provides a default [Module] configuration for the [MessagesJourney].
 *
 * This function sets up a standard configuration for the Messages module, utilizing
 * default implementations for the core components. This includes:
 * - A basic `MessagesConfiguration`
 * - A `MessagesRouterImpl` for navigation
 * - A `GenMessageClient5MessagesUseCase` for handling message interactions
 * - A `Gen2MetricClient1MessagesMetricUseCaseImpl` for metrics related to messages
 *
 * This function can be used directly when a default configuration is sufficient, or it can
 * serve as a starting point for customization by overriding specific dependencies.
 *
 * @return A Koin [Module] configured with the default dependencies for the [MessagesJourney].
 */
internal fun messagesModule(): Module = module {
    messagesModule {
        messagesConfiguration = {
            MessagesConfiguration {
                messageListConfiguration = MessageListConfiguration {
                }
                composeMessageConfiguration = ComposeMessageConfiguration {
                }
                conversationConfiguration = ConversationConfiguration {
                    deepRouter = ConversationDeepRouterImpl(get())
                }
                attachmentPreviewConfiguration = AttachmentPreviewConfiguration {
                }
            }
        }
        messagesRouter = {
            MessagesRouterImpl(get<AppRouting>())
        }
        messagesUseCase = {
            GenMessageClient5MessagesUseCase(
                messagecenterApi = get()
            )
        }
        messagesMetricUseCase = {
            Gen2MetricClient1MessagesMetricUseCaseImpl(
                interactionApi = get()
            )
        }
    }
}

/**
 * A scope used to define dependencies for the [MessagesJourney].
 *
 * This class provides properties for specifying the implementations of key interfaces
 * within the [MessagesJourney]. Each property represents a dependency definition that
 * can be customized by consumers of the `messagesModule` function.
 */
internal class MessagesDependenciesScope {

    /**
     * The definition for the [MessagesConfiguration] to be used within the scope.
     */
    lateinit var messagesConfiguration: Definition<MessagesConfiguration>

    /**
     * The definition for the [MessagesRouter] to be used within the scope.
     */
    lateinit var messagesRouter: Definition<MessagesRouter>

    /**
     * The definition for the [MessagesUseCase] to be used within the scope.
     */
    lateinit var messagesUseCase: Definition<MessagesUseCase>

    /**
     * The definition for the [MetricUseCase] to be used within the scope.
     */
    lateinit var messagesMetricUseCase: Definition<MetricUseCase>
}
