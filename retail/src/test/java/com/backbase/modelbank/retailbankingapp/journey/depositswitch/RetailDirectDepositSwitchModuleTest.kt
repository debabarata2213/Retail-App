package com.backbase.modelbank.retailbankingapp.journey.depositswitch

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import io.mockk.every
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailDirectDepositSwitchModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(directDepositSwitchModule())
    }

    @Test
    fun `check dependencies are available`() {
        every { mockNavController.context } returns mockk()
        koinTestRule.koin.checkModules()
    }
}
