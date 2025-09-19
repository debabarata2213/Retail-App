package com.backbase.modelbank.retailbankingapp.journey.appointments

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailAppointmentsModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(appointmentsModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
