/*
* Created by Backbase R&D B.V. on 18/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.messages

import com.backbase.android.app.AppRouting
import com.backbase.engagementchannels.messages.MessagesRouter

internal class MessagesRouterImpl(
    private val appRouter: AppRouting
) : MessagesRouter {
    override fun onExit() {
        val navController = appRouter.getNavController()
        navController?.popBackStack()
    }
}