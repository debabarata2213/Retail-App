package com.backbase.modelbank.businessbankingapp.journey.rtc

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenEndChatNavigateAction
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenNavigateUpAction

/**
 * RTC journey [RTCLiveChatScreenNavigateUpAction] router implementation.
 */
internal class RTCLiveChatScreenNavigateUpActionImpl(
    private val appRouting: AppRouting
) : RTCLiveChatScreenNavigateUpAction {
    override fun onNavigateUp() {
        appRouting.getNavController()?.popBackStack()
    }
}


/**
 * RTC journey [RTCLiveChatScreenEndChatNavigateAction] router implementation.
 */
internal class RTCLiveChatScreenEndChatNavigateActionImpl(
    private val appRouting: AppRouting
) : RTCLiveChatScreenEndChatNavigateAction {
    override fun onChatEnded() {
        appRouting.getNavController()?.popBackStack()
    }
}