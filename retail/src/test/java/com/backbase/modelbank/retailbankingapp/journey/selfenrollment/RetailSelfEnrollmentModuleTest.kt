package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import org.junit.Test
import org.koin.core.module.Module
import org.koin.test.check.checkModules

internal class RetailSelfEnrollmentModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(selfEnrollmentModule())
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
