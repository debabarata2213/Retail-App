package com.backbase.modelbank.businessbankingapp.journey.rtc

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.rtcapiv2.api.AccessApi
import com.backbase.android.clients.rtcapiv2.api.ConversationsApi
import com.backbase.android.clients.rtcapiv2.api.QueuesApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.retail.journey.rtc.RTCConfiguration
import com.backbase.android.retail.journey.rtc.RTCConversationSDKUseCase
import com.backbase.android.retail.journey.rtc.RTCJourneyScope
import com.backbase.android.retail.journey.rtc.RTCUseCase
import com.backbase.android.retail.journey.rtc.chat.LiveChatScreenConfiguration
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenEndChatNavigateAction
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenNavigateUpAction
import com.backbase.android.retail.journey.rtc.gen_client.GenClientRTCUseCaseImpl
import com.backbase.gen2_rtc_conversation_sdk_use_case.GenRTCConversationSDKUseCaseImpl
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI

internal fun Module.rtcModule(block: BusinessRtcDependenciesScope.() -> Unit) {

    val dependencies = BusinessRtcDependenciesScope().apply(block)

    scope<RTCJourneyScope> {

        scoped(definition = dependencies.rtcConfiguration)

        scoped(definition = dependencies.rtcUseCase)

        scoped(definition = dependencies.rtcConversationSdkUseCase)

        defineRouters()
    }
}


internal fun rtcModule(): Module = module {
    rtcModule {
        rtcConfiguration = {
            RTCConfiguration {
                liveChatScreenConfiguration = LiveChatScreenConfiguration {}
            }
        }

        rtcUseCase = {
            GenClientRTCUseCaseImpl(
                AccessApi(
                    get<Application>(),
                    get(),
                    get(),
                    URI.create("${apiRoot()}/rtc"),
                    provider = NetworkDBSDataProvider(androidContext()),
                    backbase = get()
                ),
                ConversationsApi(
                    get<Application>(),
                    get(),
                    get(),
                    URI.create("${apiRoot()}/rtc"),
                    provider = NetworkDBSDataProvider(androidContext()),
                    backbase = get()
                ),
                QueuesApi(
                    get<Application>(),
                    get(),
                    get(),
                    URI.create("${apiRoot()}/rtc"),
                    provider = NetworkDBSDataProvider(androidContext()),
                    backbase = get()
                )
            )
        }

        rtcConversationSdkUseCase = {
            GenRTCConversationSDKUseCaseImpl(get<Application>())
        }
    }
}

private fun ScopeDSL.defineRouters() {
    scoped<RTCLiveChatScreenNavigateUpAction> {
        RTCLiveChatScreenNavigateUpActionImpl(get())
    }

    scoped<RTCLiveChatScreenEndChatNavigateAction> {
        RTCLiveChatScreenEndChatNavigateActionImpl(get())
    }
}

internal class BusinessRtcDependenciesScope {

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
    lateinit var rtcConversationSdkUseCase: Definition<RTCConversationSDKUseCase>

}