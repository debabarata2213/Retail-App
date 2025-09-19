package com.backbase.modelbank.retailbankingapp

import android.app.Application
import android.content.Context
import androidx.navigation.NavController
import com.backbase.android.Backbase
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.AppRouting
import com.backbase.android.app.DeviceInfoWrapper
import com.backbase.android.app.appModule
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.user.userModule
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.plugins.storage.persistent.EncryptedStorage
import com.backbase.android.secure.storage.SecureStorage
import com.google.android.material.bottomnavigation.BottomNavigationView
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkClass
import io.mockk.mockkStatic
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.koin.core.module.Module
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule
import java.io.File

abstract class JourneyModuleDefinitionTest : AutoCloseKoinTest() {

    internal val mockkApp: Application = mockk<Application>().apply {
        every { cacheDir } returns File("/")
    }

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    val mockNavController: NavController = mockk()

    val mockBottomMenuView: BottomNavigationView = mockk()

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        mockkBasicModules()
        modules(
            getJourneyModules() +
                    userModule() +
                    appModule() +

                    module {
                        single<DeviceInfoWrapper> { FakeDeviceInfoWrapper() }
                        single<AppRouting> {
                            RetailAppRouter().apply {
                                bind(mockNavController)
                            }
                        }
                        single<AppBottomMenuNavSelection> {
                            RetailBottomMenuNavSelector().apply {
                                bind(mockBottomMenuView)
                            }
                        }
                        single { WorkspaceUpdater }
                        single<Application> { mockkApp }
                        single<Context> { mockkApp }
                        single<SecureStorage> { mockk() }
                        single<SecureStorageWrapper> {
                            mockk<SecureStorageWrapper>().apply {
                                every { getItemWithSanityCheck(any<String>()) } returns ""
                            }
                        }
                    }
        )
    }

    private fun mockkBasicModules() {
        mockkStatic(Backbase::class)
        every { Backbase.requireInstance().configuration.experienceConfiguration.apiRoot } returns "https://www.trabzonspor.org.tr/en"
        every { Backbase.requireInstance().authClient } returns mockk()
        every {
            (Backbase.requireInstance()
                .getRegisteredPlugin(EncryptedStorage::class.java) as EncryptedStorage).storageComponent
        } returns mockk()
    }

    @Test
    fun `verify module configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Before
    @OptIn(ExperimentalCoroutinesApi::class)
    fun setDispatcher() {
        Dispatchers.setMain(Dispatchers.Unconfined)
    }

    @After
    @OptIn(ExperimentalCoroutinesApi::class)
    fun resetDispatcher() {
        Dispatchers.resetMain()
    }

    abstract fun getJourneyModules(): List<Module>
}
