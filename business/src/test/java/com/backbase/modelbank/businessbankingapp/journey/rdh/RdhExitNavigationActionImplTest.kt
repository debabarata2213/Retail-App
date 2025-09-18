package com.backbase.modelbank.businessbankingapp.journey.rdh

import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.RdhExitNavigationActionImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class RdhExitNavigationActionImplTest {

    private val navController: NavController = mockk()

    @Test
    fun `RDH journey router implementation`() {
        every { navController.popBackStack() } returns true

        val rdhExitNavigationActionImpl =
            RdhExitNavigationActionImpl(navController)
        rdhExitNavigationActionImpl.navigate()

        verify { navController.popBackStack() }
    }

}