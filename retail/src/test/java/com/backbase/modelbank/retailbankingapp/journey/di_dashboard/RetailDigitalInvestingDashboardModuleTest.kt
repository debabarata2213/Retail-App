package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import com.backbase.android.observability.Tracker
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

internal class RetailDigitalInvestingDashboardModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            diDashboardModule(),
            module {
                factory<Tracker> { mockk() }
            }
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}