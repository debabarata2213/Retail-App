package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import android.content.Context
import android.content.Intent
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.journey.flowselector.FlowSelectorDependenciesScope.Companion.FLOW_SELECTOR_REQUEST_CODE
import com.backbase.android.flow.selector.ui.FlowSelectorActivity
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.SelfEnrollmentSignupRouter
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkConstructor
import io.mockk.verify
import org.junit.Before
import org.junit.Test

internal class SelfEnrollmentSignUpRouterImplTest {

    private lateinit var appRouting: AppRouting
    private lateinit var navController: NavController
    private lateinit var router: SelfEnrollmentSignupRouter
    private lateinit var context: Context

    @Before
    fun setUp() {
        appRouting = mockk(relaxed = true)
        navController = mockk(relaxed = true)
        context = mockk()
        router = SelfEnrollmentSignUpRouterImpl(appRouting)

        every { appRouting.getNavController() } returns navController
        every { navController.context } returns context
    }

    @Test
    fun `onSignupClicked - should launch FlowSelectorActivity for result`() {
        // Arrange
        val intentMock = mockk<Intent>(relaxed = true)
        mockkConstructor(Intent::class)
        every {
            anyConstructed<Intent>().setClass(
                any(),
                FlowSelectorActivity::class.java
            )
        } returns intentMock

        every {
            appRouting.launchActivityForResult(
                FLOW_SELECTOR_REQUEST_CODE,
                intentMock
            )
        } just Runs

        // Act
        router.onSignupClicked()

        // Assert
        verify { appRouting.launchActivityForResult(FLOW_SELECTOR_REQUEST_CODE, any()) }
    }
}
