package com.backbase.modelbank.retailbankingapp.journey.account_statements

import androidx.navigation.NavController
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

internal class RetailAccountStatementsModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            accountStatementsModule(),
            module {
                single {
                    mockk<NavController>()
                }
            })
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
