package com.backbase.android.app

import android.content.Context
import com.backbase.android.Backbase
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.clients.common.ResponseBodyParser
import com.backbase.android.dbs.DBSDataProvider
import com.backbase.android.retail.journey.SessionEmitter
import com.squareup.moshi.Moshi
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkClass
import io.mockk.mockkStatic
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class AppModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            appModule(),
            module {
                single<Context> { mockk() }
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
        mockkStatic(Backbase::class)
        every { Backbase.requireInstance().configuration.experienceConfiguration.apiRoot } returns "https://www.trabzonspor.org.tr/en"
        every { Backbase.requireInstance().authClient } returns mockk()

        get<Backbase>()
        get<String>(qualifier = COMMON_API_ROOT_QUALIFIER)
        get<DBSDataProvider>()
        get<AuthClient>()
        get<SessionEmitter>()
        get<Moshi>()
        get<ResponseBodyParser>()
    }
}