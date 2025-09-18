/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.deposits

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

class RetailDepositMoneyModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(depositMoneyModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
