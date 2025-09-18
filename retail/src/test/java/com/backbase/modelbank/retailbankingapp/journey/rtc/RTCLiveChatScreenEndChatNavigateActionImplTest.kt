package com.backbase.modelbank.retailbankingapp.journey.rtc

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenEndChatNavigateAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkObject
import io.mockk.verify
import org.junit.Test

class RTCLiveChatScreenEndChatNavigateActionImplTest {

    @Test
    fun testOnChatEnded() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val defaultRtcNavigation: RTCLiveChatScreenEndChatNavigateAction =
            RTCLiveChatScreenEndChatNavigateActionImpl(appRouting)
        defaultRtcNavigation.onChatEnded()

        verify { navController.popBackStack() }
        unmockkObject(navController)
    }
}
