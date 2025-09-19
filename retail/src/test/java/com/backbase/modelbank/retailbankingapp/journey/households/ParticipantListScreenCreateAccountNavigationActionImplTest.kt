package com.backbase.modelbank.retailbankingapp.journey.households

import android.content.Intent
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenCreateAccountNavigationAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkObject
import io.mockk.verify
import org.junit.Test

class ParticipantListScreenCreateAccountNavigationActionImplTest{
    @Test
    fun testNavigateUp() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        fun startActivityForResult(intent: Intent) {
            navController.popBackStack()
        }
        val navAction: ParticipantListScreenCreateAccountNavigationAction =
            ParticipantListScreenCreateAccountNavigationActionImpl(appRouting)
        navAction.navigate(startActivityForResultCallback = ::startActivityForResult)

        verify{navController.popBackStack()}
        unmockkObject(navController)
    }
}