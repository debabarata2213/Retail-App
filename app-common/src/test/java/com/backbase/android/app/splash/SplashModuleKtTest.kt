package com.backbase.android.app.splash

import com.backbase.android.app.remoteconfig.RemoteConfigInitializer
import com.backbase.android.updater.usecase.AppUpdaterUseCase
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

class SplashModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                single<RemoteConfigInitializer> { mockk() }
                single<AppUpdaterUseCase> { mockk() }
            },
            module {
                splashModule {
                    splashAnimationProvider = { mockk<SplashAnimationProvider>() }
                    splashRouter = { mockk<SplashRouter>() }
                }
            }
        )
    }

    @Test
    fun `verify splashModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<SplashAnimationProvider>()
        get<SplashRouter>()
        get<SplashViewModel>()
    }
}