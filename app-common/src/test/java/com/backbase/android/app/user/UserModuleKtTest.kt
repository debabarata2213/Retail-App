package com.backbase.android.app.user

import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.secure.storage.SecureStorage
import io.mockk.mockk
import io.mockk.mockkClass
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class UserModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            userModule(),
            module {
                single<SecureStorage> { mockk() }
                factory(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER) {
                    CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
                }
            }
        )
    }

    @Before
    @OptIn(ExperimentalCoroutinesApi::class)
    fun setup() {
        Dispatchers.setMain(Dispatchers.Unconfined)
    }

    @After
    @OptIn(ExperimentalCoroutinesApi::class)
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `verify userModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        assert(get<UserRepository>() is UserRepositoryImpl)
    }
}
