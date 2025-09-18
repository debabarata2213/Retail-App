package com.backbase.modelbank.retailbankingapp.journey.profile

import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.google.common.truth.Truth.assertThat
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.slot
import org.junit.Before
import org.junit.Test

internal class ProfileAndSettingsRouterTest {

    private lateinit var mockNavController: NavController

    private val appRouter: AppRouting = RetailAppRouter()

    @Before
    fun setup() {
        mockNavController = mockk()
        appRouter.bind(mockNavController)
    }

    @Test
    fun whenExit_withNavigationId_noArguments_thenNavigatesToDestination() {
        val navigationIdSlot = slot<Int>()

        every {
            mockNavController.navigate(capture(navigationIdSlot), null)
        } just Runs

        val router = ProfileAndSettingsRouter(appRouter)

        val navigationId = 61

        router.onExit(
            navigationActionId = 61,
            args = null
        )

        assertThat(navigationIdSlot.captured).isEqualTo(navigationId)
    }

    @Test
    fun whenExit_withNavigationId_andArguments_thenNavigatesToDestination() {
        val navigationIdSlot = slot<Int>()
        val argsSlot = slot<Bundle>()

        every {
            mockNavController.navigate(
                capture(navigationIdSlot),
                capture(argsSlot)
            )
        } just Runs

        val router = ProfileAndSettingsRouter(appRouter)

        val navigationId = 61
        val args = bundleOf()

        router.onExit(
            navigationActionId = 61,
            args = args
        )

        assertThat(navigationIdSlot.captured).isEqualTo(navigationId)
        assertThat(argsSlot.captured).isEqualTo(args)
    }
}