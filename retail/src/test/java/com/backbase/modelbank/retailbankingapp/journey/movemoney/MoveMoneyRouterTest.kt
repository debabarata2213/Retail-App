package com.backbase.modelbank.retailbankingapp.journey.movemoney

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
import io.mockk.unmockkObject
import org.junit.After
import org.junit.Before
import org.junit.Test

internal class MoveMoneyRouterTest {

    private lateinit var mockNavController: NavController

    private val appRouter: AppRouting = RetailAppRouter()

    @Before
    fun setup() {
        mockNavController = mockk()
        appRouter.bind(mockNavController)
    }

    @After
    fun teardown() {
        unmockkObject(appRouter)
    }

    @Test
    fun whenExit_withNavigationId_noArguments_thenNavigatesToDestination() {
        val navigationIdSlot = slot<Int>()

        every {
            mockNavController.navigate(capture(navigationIdSlot), null)
        } just Runs

        val router = MoveMoneyRouter(appRouter)

        val navigationId = 42

        router.onExit(
            navigationActionId = 42,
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

        val router = MoveMoneyRouter(appRouter)

        val navigationId = 42
        val args = bundleOf()

        router.onExit(
            navigationActionId = 42,
            args = args
        )

        assertThat(navigationIdSlot.captured).isEqualTo(navigationId)
        assertThat(argsSlot.captured).isEqualTo(args)
    }
}
