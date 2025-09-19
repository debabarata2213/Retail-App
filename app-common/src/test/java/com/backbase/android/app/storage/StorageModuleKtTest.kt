package com.backbase.android.app.storage

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.backbase.android.Backbase
import com.backbase.android.plugins.storage.memory.InMemoryStorageComponent
import com.backbase.android.plugins.storage.persistent.EncryptedStorage
import io.mockk.every
import io.mockk.mockk
import org.junit.Rule
import org.junit.Test
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules

class StorageModuleKtTestTest : AutoCloseKoinTest() {

    private val mockkApp: Application = mockk<Application>()

    private val mockkContext: Context = mockk<Context>().apply {
        every { applicationContext } returns mockkApp
        every {
            getSharedPreferences(
                any(),
                Context.MODE_PRIVATE
            )
        } returns mockk<SharedPreferences>().apply {
            every { getString(any(), null) } returns ""
        }
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            storageModule(mockkContext),
            module {
                single<Backbase> {
                    mockk<Backbase>().apply {
                        every {
                            (getRegisteredPlugin(EncryptedStorage::class.java) as EncryptedStorage).storageComponent
                        } returns InMemoryStorageComponent()
                    }
                }
            }
        )
    }

    @Test
    fun `verify storageModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}
