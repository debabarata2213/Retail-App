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
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Test

internal class RetailOutOfBandAuthenticationRouterTest {

    private val mockNavBackStackEntry = mockk<NavBackStackEntry>()
    private val mockNavController = mockk<NavController> {
        every { navigate(R.id.homeScreen) } returns Unit
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(mockNavController)
    }

    @Test
    fun `when Authentication Finished And bottomMenuScreen is in backstack then navigate should not be called`() {
        every { mockNavController.getBackStackEntry(any<Int>()) } returns mockNavBackStackEntry
        val router = RetailOutOfBandAuthenticationRouter(appRouting)

        router.onAuthenticationFinished()
        verify(inverse = true) { mockNavController.navigate(R.id.homeScreen) }
    }

    @Test
    fun `when TransactionSigning Finished And bottomMenuScreen is not in backstack then navigate should be called`() {
        every { mockNavController.getBackStackEntry(any<Int>()) } throws Exception()
        val router = RetailOutOfBandAuthenticationRouter(appRouting)

        router.onAuthenticationFinished()
        verify { mockNavController.navigate(R.id.homeScreen) }
    }

    @ExperimentalCoroutinesApi
    @Test
    fun `when Device Blocked then we should get the log`() = run {
        mockkStatic(BBLogger::class)
        val router = RetailOutOfBandAuthenticationRouter(appRouting)

        router.onDeviceBlocked()

        verify { BBLogger.warning(any(), any() as String) }
    }
}
