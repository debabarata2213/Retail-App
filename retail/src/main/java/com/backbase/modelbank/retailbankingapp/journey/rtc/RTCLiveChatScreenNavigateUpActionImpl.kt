package com.backbase.modelbank.retailbankingapp.journey.rtc

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenNavigateUpAction

/**
 * Navigate up action when user click on back button.
 *
 * @property appRouting The [AppRouting] instance.
 */
internal class RTCLiveChatScreenNavigateUpActionImpl(
    private val appRouting: AppRouting,
) : RTCLiveChatScreenNavigateUpAction {

    override fun onNavigateUp() {
        appRouting.getNavController().popBackStack()
    }
}
