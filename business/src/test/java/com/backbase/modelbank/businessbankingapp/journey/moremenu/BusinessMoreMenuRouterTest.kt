/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.moremenu

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class BusinessMoreMenuRouterTest {

    private val navController: NavController = mockk()
    private val appRouter: AppRouting = mockk<AppRouting>().apply {
        every { getNavController() } returns navController
    }
    private val businessMoreMenuRouter = BusinessMoreMenuRouter(appRouter)

    @Test
    fun `More router implementation`() {
        every { navController.currentDestination!!.id } returns R.id.action_workspaces_selector_to_home_tab
        every { navController.navigate(any<Int>(), any(), any()) } returns Unit
        every { navController.navigate(any<Int>(), any()) } returns Unit
        businessMoreMenuRouter.onExit(
            R.id.action_workspaces_selector_to_home_tab,
            null
        )
        verify {
            navController.navigate(
                R.id.action_workspaces_selector_to_home_tab,
                null
            )
        }
    }

    @Test
    fun `More menu router open context switcher `() {
        every { appRouter.getNavController().navigate(any<Int>()) } returns Unit
        businessMoreMenuRouter.onContextSwitcherClicked()
        verify {
            appRouter.getNavController()
                .navigate(R.id.action_moreListFragment_to_workspace_switcher_bottom_sheet)
        }
    }
}