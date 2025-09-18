package com.backbase.android.app.feature_filter

import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.EntitlementsUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import io.mockk.mockk
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class FeatureFilterModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                featureFilterModule {
                    featureFilterUseCase = { mockk<FeatureFilterUseCase<UserEntitlement>>() }
                    entitlementsUseCase = { mockk<EntitlementsUseCase>() }
                }
            }
        )
    }

    @Test
    fun `verify featureFilterModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<FeatureFilterUseCase<UserEntitlement>>()
        get<EntitlementsUseCase>()
    }
}