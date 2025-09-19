package com.backbase.modelbank.retailbankingapp.auth

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailIdentityChangePasswordRouterTest {

    private val mockNavController = mockk<NavController> {
        every { popBackStack() } returns true
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(mockNavController)
    }

    @Test
    fun onChangePasswordCompleted_navigatesToMainScreen() {
        val router = RetailIdentityChangePasswordRouter(appRouting)
        router.onCompleted()

        verify { mockNavController.popBackStack() }
    }
}
