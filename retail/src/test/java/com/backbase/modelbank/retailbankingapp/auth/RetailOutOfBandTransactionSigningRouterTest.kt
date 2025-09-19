package com.backbase.modelbank.retailbankingapp.auth

import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.core.utils.BBLogger
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.verify
import org.junit.Test

internal class RetailOutOfBandTransactionSigningRouterTest {

    private val mockNavBackStackEntry = mockk<NavBackStackEntry>()
    private val mockNavController = mockk<NavController> {
        every { navigate(R.id.homeScreen) } returns Unit
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(mockNavController)
    }

    @Test
    fun `when TransactionSigning Finished And homeScreen is in backstack then navigate should not be called`() {
        every { mockNavController.getBackStackEntry(any<Int>()) } returns mockNavBackStackEntry
        val appOutOfBandTransactionSigningRouter =
            RetailOutOfBandTransactionSigningRouter(appRouting)

        appOutOfBandTransactionSigningRouter.onTransactionSigningFinished()
        verify(inverse = true) { mockNavController.navigate(R.id.homeScreen) }
    }

    @Test
    fun `when TransactionSigning Finished And homeScreen is not in backstack then navigate should be called`() {
        every { mockNavController.getBackStackEntry(any<Int>()) } throws Exception()
        val appOutOfBandTransactionSigningRouter =
            RetailOutOfBandTransactionSigningRouter(appRouting)

        appOutOfBandTransactionSigningRouter.onTransactionSigningFinished()
        verify { mockNavController.navigate(R.id.homeScreen) }
    }

    @Test
    fun `when Device Blocked then we should get the log`() = run {
        mockkStatic(BBLogger::class)
        val appOutOfBandTransactionSigningRouter =
            RetailOutOfBandTransactionSigningRouter(appRouting)

        appOutOfBandTransactionSigningRouter.onDeviceBlocked()

        verify { BBLogger.debug(any(), any() as String) }
    }
}
