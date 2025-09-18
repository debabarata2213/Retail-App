package com.backbase.modelbank.retailbankingapp.journey.households

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenOnParticipantSelectedAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.backbase.modelbank.retailbankingapp.workspaces.workspacesModule
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkObject
import io.mockk.verify
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin

class ParticipantListScreenOnParticipantSelectedActionImplTest{
    @Test
    fun testNavigateUp() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        stopKoin()
        startKoin {
            loadKoinModules(workspacesModule())
        }
        val navAction: ParticipantListScreenOnParticipantSelectedAction =
            ParticipantListScreenOnParticipantSelectedActionImpl(appRouting)
        navAction.navigate(mockk(relaxed = true))

        verify { navController.navigate(R.id.action_to_workspaceSelector) }
        stopKoin()
        unmockkObject(navController)
    }
}