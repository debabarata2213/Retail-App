package com.backbase.modelbank.retailbankingapp.journey.places

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailPlacesModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(placesModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
