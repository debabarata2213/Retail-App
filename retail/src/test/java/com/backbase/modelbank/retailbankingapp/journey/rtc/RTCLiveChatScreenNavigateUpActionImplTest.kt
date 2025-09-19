package com.backbase.modelbank.retailbankingapp.journey.rtc

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.rtc.chat.RTCLiveChatScreenNavigateUpAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkObject
import io.mockk.verify
import org.junit.Test

class RTCLiveChatScreenNavigateUpActionImplTest {

    @Test
    fun testNavigateUp() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val defaultRtcNavigation: RTCLiveChatScreenNavigateUpAction =
            RTCLiveChatScreenNavigateUpActionImpl(appRouting)
        defaultRtcNavigation.onNavigateUp()

        verify { navController.popBackStack() }
        unmockkObject(navController)
    }
}
