package com.backbase.modelbank.retailbankingapp.journey.messages

import com.backbase.android.app.AppRouting
import com.backbase.engagementchannels.messages.MessagesRouter

/**
 * The default implementation of the [MessagesRouter].
 *
 * @property appRouting The [AppRouting] instance.
 */
internal class MessagesRouterImpl(
    private val appRouting: AppRouting,
) : MessagesRouter {

    override fun onExit() {
        appRouting.getNavController().popBackStack()
    }
}
