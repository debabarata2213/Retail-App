/*
* Created by Backbase R&D B.V. on 18/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.messages

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.messageapiv5.api.MessagecenterApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.engagementchannels.gen_2_metric_client_1_messages_metric_use_case.Gen2MetricClient1MessagesMetricUseCaseImpl
import com.backbase.engagementchannels.messages.MessagesConfiguration
import com.backbase.engagementchannels.messages.MessagesJourneyScope
import com.backbase.engagementchannels.messages.MessagesRouter
import com.backbase.engagementchannels.messages.MessagesUseCase
import com.backbase.engagementchannels.messages.attachmentpreview.AttachmentPreviewConfiguration
import com.backbase.engagementchannels.messages.compose.ComposeMessageConfiguration
import com.backbase.engagementchannels.messages.conversation.ConversationConfiguration
import com.backbase.engagementchannels.messages.gen_message_client_5.GenMessageClient5MessagesUseCase
import com.backbase.engagementchannels.messages.messagelist.MessageListConfiguration
import com.backbase.engagementchannels.messages.usecase.metric.MetricUseCase
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.messagesModule(block: MessagesModuleScope.() -> Unit) {
    val dependencies = MessagesModuleScope().apply(block)

    scope<MessagesJourneyScope> {
        scoped {
            val uri =
                URI("${apiRoot()}/messages-service")
            MessagecenterApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = uri,
                provider = NetworkDBSDataProvider(androidContext()),
                backbase = get()
            )
        }

        scoped(definition = dependencies.journeyConfiguration)
        scoped<MessagesUseCase>(definition = dependencies.messagesServiceUseCase)
        scoped<MetricUseCase>(definition = dependencies.messagesMetricUseCase)
        scoped(definition = dependencies.messagesRouter)
    }
}

internal class MessagesModuleScope internal constructor() {
    /**
     * This provides necessary configuration for the journey
     */
    lateinit var journeyConfiguration: Definition<MessagesConfiguration>

    /**
     * The definition for the [MessagesUseCase] to be used within the scope.
     */
    lateinit var messagesServiceUseCase: Definition<MessagesUseCase>

    /**
     * The definition for the [MetricUseCase] to be used within the scope.
     */
    lateinit var messagesMetricUseCase: Definition<MetricUseCase>

    /**
     * Router to handle the navigation provided by the implementation.
     */
    lateinit var messagesRouter: Definition<MessagesRouter>

}

internal fun messagesModule(): Module = module {
    messagesModule {
        journeyConfiguration = { MessagesConfiguration {  messageListConfiguration = MessageListConfiguration {
        }
            composeMessageConfiguration = ComposeMessageConfiguration {
            }
            conversationConfiguration = ConversationConfiguration {
                deepRouter = ConversationDeepRouterImpl(get())
            }
            attachmentPreviewConfiguration = AttachmentPreviewConfiguration {
            }} }

        messagesServiceUseCase = {
            GenMessageClient5MessagesUseCase(
                messagecenterApi = get()
            )
        }

        messagesMetricUseCase = {
            Gen2MetricClient1MessagesMetricUseCaseImpl(
                interactionApi = get()
            )
        }

        messagesRouter = {
            MessagesRouterImpl(get())
        }
    }
}