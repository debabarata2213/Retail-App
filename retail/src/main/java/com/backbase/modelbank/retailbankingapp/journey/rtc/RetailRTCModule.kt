/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.rtc

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.rtcapiv2.api.AccessApi
import com.backbase.android.clients.rtcapiv2.api.ConversationsApi
import com.backbase.android.clients.rtcapiv2.api.QueuesApi
import com.backbase.android.retail.journey.rtc.RTCConfiguration
import com.backbase.android.retail.journey.rtc.RTCConversationSDKUseCase
import com.backbase.android.retail.journey.rtc.RTCJourney
import com.backbase.android.retail.journey.rtc.RTCJourneyScope
import com.backbase.android.retail.journey.rtc.RTCUseCase
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenEndChatNavigateAction
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenNavigateUpAction
import com.backbase.android.retail.journey.rtc.gen_client.GenClientRTCUseCaseImpl
import com.backbase.gen2_rtc_conversation_sdk_use_case.GenRTCConversationSDKUseCaseImpl
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Configures dependency injection for the Real-Time Communication (RTC) journey.
 *
 * This function enables customization of RTC components by providing definitions for:
 * - [RTCConfiguration]: Configuration of the [RTCJourney].
 * - [RTCUseCase]: Use case for core RTC interactions.
 * - [RTCConversationSDKUseCase]: Use case for interacting with the Conversation SDK.
 * - [RTCLiveChatScreenNavigateUpAction]: Action to navigate up from the live chat screen.
 * - [RTCLiveChatScreenEndChatNavigateAction]: Action to navigate after ending a chat.
 *
 * It utilizes an [RTCDependenciesScope] to collect these definitions and ensures they are
 * properly scoped within the [RTCJourneyScope] using Koin.
 *
 * @param block The lambda for defining [RTCJourney] dependencies.
 */
internal fun Module.rtcModule(block: RTCDependenciesScope.() -> Unit) {
    val dependencies = RTCDependenciesScope().apply(block)

    scope<RTCJourneyScope> {
        scoped {
            AccessApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/rtc"),
                provider = get(),
                backbase = get(),
            )
        }
        scoped {
            ConversationsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/rtc"),
                provider = get(),
                backbase = get(),
            )
        }
        scoped {
            QueuesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/rtc"),
                provider = get(),
                backbase = get(),
            )
        }

        scoped(definition = dependencies.rtcConfiguration)
        scoped(definition = dependencies.rtcUseCase)
        scoped(definition = dependencies.rtcConversationSDKUseCase)
        scoped(definition = dependencies.rtcLiveChatScreenNavigateUpAction)
        scoped(definition = dependencies.rtcLiveChatScreenEndChatNavigateAction)
    }
}

/**
 * Provides a default Koin [Module] for the [RTCJourney].
 *
 * This function establishes a standard configuration with default implementations:
 * - [RTCConfiguration]: A basic configuration.
 * - [RTCUseCase]: Uses [GenClientRTCUseCaseImpl] for RTC operations, utilizing the provided APIs.
 * - [RTCConversationSDKUseCase]: Uses [GenRTCConversationSDKUseCaseImpl] for Conversation SDK interactions.
 * - [RTCLiveChatScreenNavigateUpAction]: Uses [RTCLiveChatScreenNavigateUpActionImpl] for navigation.
 * - [RTCLiveChatScreenEndChatNavigateAction]: Uses [RTCLiveChatScreenEndChatNavigateActionImpl] for navigation.
 *
 * This function can be used directly for a default setup or as a foundation for customization.
 *
 * @return A Koin [Module] with default [RTCJourney] dependencies.
 */
internal fun rtcModule(): Module = module {
    rtcModule {
        rtcConfiguration = {
            RTCConfiguration { }
        }
        rtcUseCase = {
            GenClientRTCUseCaseImpl(
                accessApi = get(),
                conversationsApi = get(),
                queuesApi = get()
            )
        }
        rtcConversationSDKUseCase = {
            GenRTCConversationSDKUseCaseImpl(androidContext())
        }
        rtcLiveChatScreenNavigateUpAction = {
            RTCLiveChatScreenNavigateUpActionImpl(get<AppRouting>())
        }
        rtcLiveChatScreenEndChatNavigateAction = {
            RTCLiveChatScreenEndChatNavigateActionImpl(get<AppRouting>())
        }
    }
}

/**
 * Scope for defining [RTCJourney] dependencies.
 *
 * This class holds properties for defining the implementations of:
 * - [RTCConfiguration]
 * - [RTCUseCase]
 * - [RTCConversationSDKUseCase]
 * - [RTCLiveChatScreenNavigateUpAction]
 * - [RTCLiveChatScreenEndChatNavigateAction]
 *
 * Used by `rtcModule` to customize dependency injection.
 */
internal class RTCDependenciesScope {

    /**
     * The definition for the [RTCConfiguration] to be used within the scope.
     */
    lateinit var rtcConfiguration: Definition<RTCConfiguration>

    /**
     * The definition for the [RTCUseCase] to be used within the scope.
     */
    lateinit var rtcUseCase: Definition<RTCUseCase>

    /**
     * The definition for the [RTCConversationSDKUseCase] to be used within the scope.
     */
    lateinit var rtcConversationSDKUseCase: Definition<RTCConversationSDKUseCase>

    /**
     * The definition for the exit router of the live chat screen of [RTCJourney].
     */
    lateinit var rtcLiveChatScreenNavigateUpAction: Definition<RTCLiveChatScreenNavigateUpAction>

    /**
     * The definition for the exit router when the user ends  of [RTCJourney].
     */
    lateinit var rtcLiveChatScreenEndChatNavigateAction: Definition<RTCLiveChatScreenEndChatNavigateAction>
}
