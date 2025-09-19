package com.backbase.modelbank.retailbankingapp.journey.localeselector

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.retail.journey.locale_selector.select.LocaleSelectedRouter
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class LocaleSelectedRouterImplTest {

    @Test
    fun `onLocaleSelectionConfirmed should navigate to selfEnrollment`() {
        val navController = mockk<NavController>(relaxed = true) {
            every { navigate(R.id.action_localeSelector_selfEnrollment) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val authenticationUseCase: AuthenticationUseCase = mockk<AuthenticationUseCase>().apply {
            every { isDeviceRegistered() } returns false
        }

        val localeSelectedRouter: LocaleSelectedRouter = LocaleSelectedRouterImpl(appRouting, authenticationUseCase)
        localeSelectedRouter.onLocaleSelectionConfirmed()

        verify(exactly = 1) { navController.navigate(R.id.action_localeSelector_selfEnrollment) }
    }

    @Test
    fun `onLocaleSelectionConfirmed should navigate to authentication`() {
        val navController = mockk<NavController>(relaxed = true) {
            every { navigate(R.id.action_localeSelector_selfEnrollment) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val authenticationUseCase: AuthenticationUseCase = mockk<AuthenticationUseCase>().apply {
            every { isDeviceRegistered() } returns true
        }

        val localeSelectedRouter: LocaleSelectedRouter = LocaleSelectedRouterImpl(appRouting, authenticationUseCase)
        localeSelectedRouter.onLocaleSelectionConfirmed()

        verify(exactly = 1) { navController.navigate(R.id.action_localeSelector_to_authentication) }
    }
}
