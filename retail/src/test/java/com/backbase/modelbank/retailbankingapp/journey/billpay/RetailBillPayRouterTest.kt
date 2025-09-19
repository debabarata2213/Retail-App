package com.backbase.modelbank.retailbankingapp.journey.billpay

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailBillPayRouterTest {

    @Test
    fun `verify popBackStack is called when exit`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouter: AppRouting = mockk<AppRouting>().apply {
            every { getNavController() } returns navController
        }

        val router: BillPayIntegratorSsoRouter = RetailBillPayRouter(appRouter)
        router.exit()

        verify { navController.popBackStack() }
    }
}
