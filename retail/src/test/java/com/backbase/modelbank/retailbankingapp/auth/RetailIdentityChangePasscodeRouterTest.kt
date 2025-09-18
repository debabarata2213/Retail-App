package com.backbase.modelbank.retailbankingapp.auth

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailIdentityChangePasscodeRouterTest {

    private val mockNavController = mockk<NavController> {
        every { popBackStack() } returns true
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(mockNavController)
    }

    @Test
    fun onChangePasscodeCompleted_navigatesToMainScreen() {
        val router = RetailIdentityChangePasscodeRouter(appRouting)
        router.onCompleted()

        verify { mockNavController.popBackStack() }
    }
}
