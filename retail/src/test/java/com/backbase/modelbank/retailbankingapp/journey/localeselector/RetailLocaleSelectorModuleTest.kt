package com.backbase.modelbank.retailbankingapp.journey.localeselector

import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import io.mockk.mockk
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

internal class RetailLocaleSelectorModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            module {
                single<AuthenticationUseCase> { mockk() }
            },
            localeSelectorModule()
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
