package com.backbase.android.app.remoteconfig

import android.app.Application
import com.backbase.android.app.COMMON_API_ROOT_QUALIFIER
import com.backbase.android.dbs.DBSDataProvider
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.remoteconfig.RemoteConfig
import io.mockk.every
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
import java.io.File

class RemoteConfigConfigurationKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    private val mockApplication = mockk<Application>(relaxed = true).apply {
        every { cacheDir } returns File("/")
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                single(qualifier = COMMON_API_ROOT_QUALIFIER) { "https://www.trabzonspor.org.tr/en" }
                single<Application> { mockApplication }
                single<DBSDataProvider> { NetworkDBSDataProvider(mockApplication) }
            },
            remoteConfigModule(
                projectName = "test",
                applicationName = "test",
                defaultParameters = mapOf("key" to 61)
            )
        )
    }

    @Test
    fun `verify remoteConfigModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<RemoteConfig>()
        get<RemoteConfigInitializer>()
    }
}