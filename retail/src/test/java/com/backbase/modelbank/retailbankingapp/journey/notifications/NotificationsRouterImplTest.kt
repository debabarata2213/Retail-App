package com.backbase.modelbank.retailbankingapp.journey.notifications

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.engagementchannels.notifications.NotificationsRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class NotificationsRouterImplTest {

    private val navController: NavController = mockk<NavController>().apply {
        every { popBackStack() } returns true
    }

    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(navController)
    }

    @Test
    fun `verify navController is called when onExit is called`() {
        val router: NotificationsRouter = NotificationsRouterImpl(appRouting)
        router.onExit()
        verify(exactly = 1) { navController.popBackStack() }
    }
}
