package com.backbase.modelbank.retailbankingapp.journey.flowselector

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailFlowSelectorModuleTest: JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(flowSelectorModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
