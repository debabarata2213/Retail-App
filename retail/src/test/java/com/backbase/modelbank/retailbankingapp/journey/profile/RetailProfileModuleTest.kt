package com.backbase.modelbank.retailbankingapp.journey.profile

import com.backbase.android.identity.journey.authentication.fake.FakeAuthenticationUseCase
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.retail.feature_filter.entitlements.EntitlementsUseCase
import com.backbase.android.secure.storage.ReadValueResult
import com.backbase.android.secure.storage.SecureStorage
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.journey.localeselector.localeSelectorModule
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.Before
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

class RetailProfileModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            localeSelectorModule(),
            profileModule()
        )
    }

    @Before
    fun setup() {
        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single<SecureStorage> {
                        mockk<SecureStorage>().apply {
                            coEvery { readValue(any<String>()) } returns ReadValueResult.EmptyKey
                        }
                    }
                    single<AuthenticationUseCase> {
                        FakeAuthenticationUseCase()
                    }
                    single<EntitlementsUseCase> {
                        mockk<EntitlementsUseCase>().apply {
                            coEvery { cachedUserEntitlements } returns emptySet()
                        }
                    }
                }
            )
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
