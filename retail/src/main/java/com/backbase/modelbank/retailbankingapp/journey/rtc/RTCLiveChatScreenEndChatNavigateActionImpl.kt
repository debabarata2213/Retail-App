package com.backbase.modelbank.retailbankingapp.journey.rtc

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenEndChatNavigateAction

/**
 * Navigate up action when the user ends the live chat.
 *
 * @property appRouting The [AppRouting] instance.
 */
internal class RTCLiveChatScreenEndChatNavigateActionImpl(
    private val appRouting: AppRouting,
) : RTCLiveChatScreenEndChatNavigateAction {

    override fun onChatEnded() {
        appRouting.getNavController().popBackStack()
    }
}
