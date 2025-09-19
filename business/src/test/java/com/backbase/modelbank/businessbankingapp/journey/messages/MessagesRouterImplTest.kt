package com.backbase.modelbank.businessbankingapp.journey.messages

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test

/**
 * Created by Backbase R&D B.V on 09/06/2021.
 *
 * Unit test for [MessagesRouterImpl]
 */
class MessagesRouterImplTest {

    private val bottomNavView: BottomNavigationView = mockk()
    private val appRouter: AppRouting = mockk()
    private val navController: NavController = mockk()

    private val messagesRouter = MessagesRouterImpl(appRouter)

    @Before
    fun setUp() {
        every { appRouter.getNavController() } returns navController
        every { navController.currentDestination } returns mockk()
        every { navController.currentDestination?.id } returns R.id.dashboard_journey_container
        every { bottomNavView.selectedItemId = any() } returns Unit
        every { bottomNavView.selectedItemId } returns R.id.more_journey_container
        every { navController.popBackStack() } returns true
    }

    @Test
    fun `Test router implementation when destination other than more menu`() {
        every { navController.currentDestination?.id } returns R.id.dashboard_journey_container
        messagesRouter.onExit()
        verify { navController.popBackStack() }
    }
}