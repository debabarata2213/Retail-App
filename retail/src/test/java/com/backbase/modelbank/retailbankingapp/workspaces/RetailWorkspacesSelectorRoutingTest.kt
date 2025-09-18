package com.backbase.modelbank.retailbankingapp.workspaces

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.feature_filter.payments_any_approve
import com.backbase.android.app.feature_filter.productSummary_productSummary_view
import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.retail.feature_filter.FeatureCondition
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.mobilenotifications.core.component.devicemanagement.DeviceManagementTokenSynchronizer
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants
import com.backbase.modelbank.retailbankingapp.journey.setupJourneysWithEntitlements
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module

private const val TEST_WORKSPACE = "Test Workspace"

@ExperimentalCoroutinesApi
class RetailWorkspacesSelectorRoutingTest {

    private lateinit var routing: RetailWorkspacesSelectorRouting
    private val appRouting: AppRouting = mockk(relaxed = true)
    private val overlaysManager: OverlaysManager = mockk(relaxed = true)
    private val userRepository: UserRepository = mockk(relaxed = true)
    private val secureStorageWrapper: SecureStorageWrapper = mockk(relaxed = true)
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement> = mockk(relaxed = true)
    private val deviceManagementTokenSynchronizer: DeviceManagementTokenSynchronizer =
        mockk(relaxed = true)
    private val authClient: BBIdentityAuthClient = mockk(relaxed = true)
    private val navController: NavController = mockk(relaxed = true)

    // Test coroutine components
    private val dispatcher = StandardTestDispatcher()
    private val testScope = TestScope(dispatcher)

    @Before
    fun setup() {
        mockkStatic(BBLogger::class)
        startKoin{
            loadKoinModules(
                listOf(
                    module {
                        single {  WorkspacesJourneyConfiguration {  } }
                    }
                )
            )
        }

        routing = RetailWorkspacesSelectorRouting(
            appRouting = appRouting,
            userRepository = userRepository,
            coroutineScope = testScope,
            featureFilterUseCase = featureFilterUseCase,
            deviceManagementTokenSynchronizer = deviceManagementTokenSynchronizer,
            authClient = authClient,
            secureStorageWrapper = secureStorageWrapper
        )
        coEvery {
            featureFilterUseCase.filterToAllowedFeatures(
                any<List<UserEntitlement>>(),
                any<Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>>>()
            )
        } returns FeatureFilterUseCase.Result.Success(DefaultsUserEntitlementFeature.entries)
        every { appRouting.getNavController() } returns navController
        mockkStatic(::setupJourneysWithEntitlements)
        every { setupJourneysWithEntitlements(any<Set<UserEntitlementFeature>>()) } just Runs
    }

    @After
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun `onWorkspaceSelectedV2 should update user context and save workspace`() =
        testScope.runTest {
            // Arrange
            val user = User {}
            val workspaceInfo = WorkspaceInfo {
                workspace = Workspace {
                    id = "61"
                    name = TEST_WORKSPACE
                    description = TEST_WORKSPACE
                    isMaster = true
                    additions = mapOf(HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER to "123456")
                }
            }
            every { userRepository.getUserInfo() } returns user
            coEvery { userRepository.saveUserInfo(user) } just Runs

            // Act
            routing.onWorkspaceSelectedV2(workspaceInfo)

            testScope.advanceUntilIdle()

            // Assert
            coVerify { userRepository.getUserInfo() }
            coVerify { userRepository.saveUserInfo(user.apply { userContext = TEST_WORKSPACE }) }
        }

    @Test
    fun `onWorkspaceSelectedV2 should filter features and set up journeys`() = testScope.runTest {
        // Arrange
        val dummyEntitlements = listOf(
            productSummary_productSummary_view,
            payments_any_approve
        )
        val workspaceInfo = mockk<WorkspaceInfo> {
            every { entitlements } returns dummyEntitlements
            every { workspace.name } returns "Trabzon"
            every { workspace.id } returns "12345"
            every {  workspace.additions} returns  mapOf(HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER to "123456")
        }

        // Act
        routing.onWorkspaceSelectedV2(workspaceInfo)

        testScope.advanceUntilIdle()

        // Assert
        coVerify {
            featureFilterUseCase.filterToAllowedFeatures(
                dummyEntitlements,
                userEntitlementFeatureFilterMap
            )
        }
        coVerify { setupJourneysWithEntitlements(any()) }
    }

    @Test
    fun `onWorkspaceSelectedV2 should synchronize device token`() = testScope.runTest {
        // Arrange
        val workspaceInfo = mockk<WorkspaceInfo> {
            every { entitlements } returns emptyList()
            every { workspace.name } returns "Trabzon"
            every { workspace.id } returns "12345"
            every {  workspace.additions} returns  mapOf(HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER to "123456")
        }
        every { authClient.deviceRegistrationManager.deviceId } returns "TestDeviceId"

        // Act
        routing.onWorkspaceSelectedV2(workspaceInfo)

        testScope.advanceUntilIdle()

        // Assert
        verify { deviceManagementTokenSynchronizer.deviceId = "TestDeviceId" }
    }

    @Test
    fun `onError should log error`() {
        // Act
        routing.onError()

        // Assert
        verify { BBLogger.error(any(), "WorkspaceSelectorRouting onError called") }
    }

    @Test
    fun `onExit should navigate to given action`() {
        // Arrange
        val navigationActionId = 61
        val args = Bundle()

        // Act
        routing.onExit(navController, navigationActionId, args)

        // Assert
        verify { navController.navigate(navigationActionId, args) }
    }

    @Test
    fun `onNoWorkspacesFound should pop backstack`() {
        // Act
        routing.onNoWorkspacesFound()

        // Assert
        verify { navController.popBackStack() }
    }
}
