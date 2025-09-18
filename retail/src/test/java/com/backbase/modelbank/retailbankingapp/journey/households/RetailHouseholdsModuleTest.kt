/*
* Created by Backbase R&D B.V. on 21/11/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.households

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailHouseholdsModuleTest: JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(householdsModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
