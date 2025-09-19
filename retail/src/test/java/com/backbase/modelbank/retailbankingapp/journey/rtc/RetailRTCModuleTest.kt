package com.backbase.modelbank.retailbankingapp.journey.rtc

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailRTCModuleTest: JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(rtcModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
