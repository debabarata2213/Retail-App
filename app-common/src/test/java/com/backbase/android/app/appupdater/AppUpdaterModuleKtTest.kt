package com.backbase.android.app.appupdater

import com.backbase.android.updater.AppUpdaterConfiguration
import com.backbase.android.updater.AppUpdaterRouter
import com.backbase.android.updater.usecase.AppUpdaterUseCase
import io.mockk.mockk
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class AppUpdaterModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                appUpdaterModule {
                    configuration = { mockk<AppUpdaterConfiguration>() }
                    appUpdaterRouter = { mockk<AppUpdaterRouter>() }
                    appUpdaterUseCase = { mockk<AppUpdaterUseCase>() }
                }
            }
        )
    }

    @Test
    fun `verify appUpdaterModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
