package com.backbase.modelbank.retailbankingapp.journey

import com.backbase.android.Backbase
import com.backbase.android.app.apprating.appRatingModule
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.clients.billpayintegratorapiv2.api.BillPaySsoApi
import com.backbase.android.clients.cardmanagerapiv2.api.CardsApi
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.plugins.storage.StorageComponent
import com.backbase.android.plugins.storage.persistent.EncryptedStorage
import com.backbase.android.retail.feature_filter.entitlements.EntitlementsUseCase
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoJourneyScope
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourneyScope
import com.backbase.android.retail.journey.pockets.PocketsJourneyScope
import com.backbase.android.retail.journey.pockets.PocketsUseCase
import com.backbase.android.secure.storage.SecureStorage
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardPocketsQualifiers.POCKET_TILE_INSTANCE_ID
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import org.junit.Before
import org.junit.Ignore
import org.junit.Test
import org.koin.core.component.getScopeId
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier

internal class JourneysModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> = listOf(
        module {
            single<AuthenticationUseCase> {
                mockk<AuthenticationUseCase>().apply {
                    every { isDeviceRegistered() } returns true
                    every { isPasscodeRegistered() } returns true
                    every { isBiometricRegistered() } returns false
                }
            }
            single<EntitlementsUseCase> {
                mockk<EntitlementsUseCase>().apply {
                    coEvery { cachedUserEntitlements } returns emptySet()
                }
            }
            single<NotificationRouter> { mockk() }
        }
    )

    @Before
    fun setup() {
        every { Backbase.getInstance() } returns mockk()
        every { mockkApp.getString(any<Int>()) } returns "Trabzonspor"
        every { mockNavController.context } returns mockk()

        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single<SecureStorage> {
                        mockk<SecureStorage>().apply {
                            coEvery { readValue(any()) } returns mockk()
                        }
                    }
                    every {
                        (Backbase.requireInstance()
                            .getRegisteredPlugin(EncryptedStorage::class.java) as EncryptedStorage).storageComponent
                    } returns mockk<StorageComponent>()
                },
                appRatingModule()
            )
        )
        setupJourneys()
    }

    @Test
    @Ignore("Failing test with NoWhenBranchMatchedException in UserRepositoryImpl.getItemWithSanityCheck")
    fun `test modules loaded when all features are allowed`() {
        setupJourneysWithEntitlements(DefaultsUserEntitlementFeature.entries.toSet())

        koinTestRule.koin.checkModules()
    }

    @Test
    @Ignore("Failing test with NoWhenBranchMatchedException in UserRepositoryImpl.getItemWithSanityCheck")
    fun `test modules not loaded when features are not allowed`() {
        setupJourneysWithEntitlements(emptySet())

        koinTestRule.koin.checkModules()
    }

    @Test
    fun `test partial feature set allows only relevant modules`() {
        // Define a partial set of allowed features
        val allowedFeatures = setOf(
            DefaultsUserEntitlementFeature.CARDS,
            DefaultsUserEntitlementFeature.POCKETS
        )

        // Setup journeys with the partial allowed features
        setupJourneysWithEntitlements(allowedFeatures)

        val koin = koinTestRule.koin
        koin.getOrCreateScope<PocketsJourneyScope>(PocketsJourneyScope::class.java.getScopeId())
            .run {
                get<PocketsUseCase>(qualifier = POCKET_TILE_INSTANCE_ID)
            }

        koin.getOrCreateScope<CardsManagementJourneyScope>(CardsManagementJourneyScope::class.java.getScopeId())
            .run {
                get<CardsApi>()
            }

        koin.getOrCreateScope<BillPayIntegratorSsoJourneyScope>(BillPayIntegratorSsoJourneyScope::class.java.getScopeId())
            .run {
                assertThat(getOrNull<BillPaySsoApi>()).isNull()
            }
    }

    private fun setFinalStatic(field: Field, value: Any) {
        field.isAccessible = true
        getModifiersField().also {
            it.isAccessible = true
            it.set(field, field.modifiers and Modifier.FINAL.inv())
        }
        field.set(null, value)
    }

    @Suppress("UNCHECKED_CAST")
    private fun getModifiersField(): Field {
        return try {
            Field::class.java.getDeclaredField("modifiers")
        } catch (e: NoSuchFieldException) {
            try {
                val getDeclaredFields0: Method =
                    Class::class.java.getDeclaredMethod(
                        "getDeclaredFields0",
                        Boolean::class.javaPrimitiveType
                    )
                getDeclaredFields0.isAccessible = true
                val fields = getDeclaredFields0.invoke(Field::class.java, false) as Array<Field>
                for (field in fields) {
                    if ("modifiers" == field.name) {
                        return field
                    }
                }
            } catch (ex: ReflectiveOperationException) {
                e.addSuppressed(ex)
            }
            throw e
        }
    }
}
