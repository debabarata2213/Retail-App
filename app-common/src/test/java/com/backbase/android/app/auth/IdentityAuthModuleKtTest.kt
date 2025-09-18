package com.backbase.android.app.auth

import android.app.Application
import com.backbase.android.Backbase
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.configurations.BBIdentityConfiguration
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.plugins.storage.StorageComponent
import com.backbase.android.plugins.storage.memory.InMemoryStorageComponent
import com.backbase.android.plugins.storage.persistent.EncryptedStorage
import com.backbase.android.retail.journey.SessionEmitter
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkClass
import io.mockk.mockkStatic
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.core.context.GlobalContext.stopKoin
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class IdentityAuthModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    private val mockApplication = mockk<Application>(relaxed = true)

    private fun mockBackbase() {
        mockkStatic(Backbase::class)
        every { Backbase.getInstance()!!.getResolverByCode(any()) } returns mockk()
        every {
            Backbase.getInstance()!!.registerErrorResponseResolver(any(), any())
        } returns true

        every {
            (Backbase.getInstance()!!
                .getRegisteredPlugin(EncryptedStorage::class.java) as EncryptedStorage).storageComponent
        } returns InMemoryStorageComponent()
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                single<Application> { mockApplication }
                factory<AuthClient> { mockk<AuthClient>() }
                factory<StorageComponent> { InMemoryStorageComponent() }
                factory<UserRepository> { mockk() }
                factory<SessionEmitter> { mockk() }
            },
            mockApplication.identityAuthModule()
        )
    }

    @Test
    fun `verify module configuration`() {
        mockBackbase()

        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `provides BBIdentityAuthClient when AuthClient is not BBIdentityAuthClient`() {
        mockBackbase()

        val identityConfig = mockk<BBIdentityConfiguration>()
        every {
            Backbase.getInstance()!!.configuration.experienceConfiguration.identityConfig
        } returns identityConfig
        every { identityConfig.clientId } returns "61"
        every { identityConfig.baseURL } returns "https://example.com"
        every { identityConfig.realm } returns "bb-realm"
        every { identityConfig.applicationKey } returns "app-common"

        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single<AuthClient> { mockk<AuthClient>() }
                }
            )
        )

        get<BBIdentityAuthClient>() // should not throw exception
    }

    @Test
    fun `provides existing BBIdentityAuthClient when AuthClient is BBIdentityAuthClient`() {
        mockBackbase()

        val existingAuthClient = mockk<BBIdentityAuthClient>()
        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single<AuthClient> { existingAuthClient }
                }
            )
        )

        val authClient = get<BBIdentityAuthClient>()
        assert(authClient == existingAuthClient)
        stopKoin()
    }

    @Test
    fun `incorporates additional dependencies correctly`() {
        val additionalDependency = 61
        koinTestRule.koin.loadModules(
            listOf(
                mockApplication.identityAuthModule {
                    single<Int> {
                        additionalDependency
                    }
                }
            )
        )

        val retrievedDependency = get<Int>()
        assert(retrievedDependency == additionalDependency)
    }
}