package com.backbase.modelbank.businessbankingapp.journey.rdc

import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.RdcExitNavigationActionImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class RdcExitNavigationActionImplTest {

    private val navController: NavController = mockk()

    @Test
    fun `RDC journey router implementation`() {
        every { navController.popBackStack() } returns true

        val rdcExitNavigationActionImpl = RdcExitNavigationActionImpl(navController)

        rdcExitNavigationActionImpl.navigate()

        verify { navController.popBackStack() }
    }
}