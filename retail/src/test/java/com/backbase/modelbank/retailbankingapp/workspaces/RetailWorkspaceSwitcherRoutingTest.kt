package com.backbase.modelbank.retailbankingapp.workspaces

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.feature_filter.payments_any_approve
import com.backbase.android.app.feature_filter.productSummary_productSummary_view
import com.backbase.android.app.feature_filter.userEntitlementFeatureFilterMap
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import com.backbase.android.retail.feature_filter.FeatureCondition
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.setupJourneysWithEntitlements
import com.google.common.truth.Truth.assertThat
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

private const val TEST_WORKSPACE = "Test Workspace"

@ExperimentalCoroutinesApi
class RetailWorkspaceSwitcherRoutingTest {

    private lateinit var routing: RetailWorkspaceSwitcherRouting
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement> = mockk(relaxed = true)
    private val userRepository: UserRepository = mockk(relaxed = true)
    private val secureStorageWrapper : SecureStorageWrapper = mockk(relaxed = true)

    // Test coroutine components
    private val dispatcher = StandardTestDispatcher()
    private val testScope = TestScope(dispatcher)

    @Before
    fun setup() {
        routing = RetailWorkspaceSwitcherRouting(
            featureFilterUseCase = featureFilterUseCase,
            userRepository = userRepository,
            coroutineScope = testScope,
            secureStorageWrapper = secureStorageWrapper
        )

        // Mock static functions
        mockkStatic(::setupJourneysWithEntitlements)
        mockkStatic(WorkspaceUpdater::class)
        mockkStatic(SecureStorageWrapper::class)

        every { setupJourneysWithEntitlements(any()) } just Runs
    }

    @Test
    fun `onWorkspaceSwitchedV2 should update user context and save workspace`() =
        testScope.runTest {
            // Arrange
            val user = User {}
            val workspaceInfo = WorkspaceInfo {
                workspace = Workspace {
                    id = "61"
                    name = TEST_WORKSPACE
                    description = TEST_WORKSPACE
                    isMaster = true
                }
            }
            every { userRepository.getUserInfo() } returns user
            coEvery { userRepository.saveUserInfo(user) } just Runs

            // Act
            routing.onWorkspaceSwitchedV2(workspaceInfo)

            val updatedWorkspace = WorkspaceUpdater.selectedWorkspace.take(1).first()

            testScope.advanceUntilIdle()

            // Assert
            coVerify { userRepository.getUserInfo() }
            coVerify { userRepository.saveUserInfo(user.apply { userContext = TEST_WORKSPACE }) }
            assertThat(workspaceInfo).isEqualTo(updatedWorkspace)
        }

    @Test
    fun `onWorkspaceSwitchedV2 should filter features and set up journeys`() = testScope.runTest {
        // Arrange
        val dummyEntitlements = listOf(
            productSummary_productSummary_view,
            payments_any_approve
        )
        val workspaceInfo = mockk<WorkspaceInfo> {
            every { entitlements } returns dummyEntitlements
            every { workspace.name } returns "Trabzon"
            every { workspace.id } returns "12345"
        }
        coEvery {
            featureFilterUseCase.filterToAllowedFeatures(
                any<List<UserEntitlement>>(),
                any<Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>>>()
            )
        } returns FeatureFilterUseCase.Result.Success(DefaultsUserEntitlementFeature.entries)

        // Act
        routing.onWorkspaceSwitchedV2(workspaceInfo)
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
    fun `onWorkspaceSwitchedV2 should return correct navigation action`() = testScope.runTest {
        // Arrange
        val workspaceInfo = mockk<WorkspaceInfo>().apply {
            every { workspace.name } returns "Trabzon"
            every { workspace.id } returns "12345"
            every { entitlements } returns emptyList()
        }

        // Act
        val navigationAction = routing.onWorkspaceSwitchedV2(workspaceInfo)

        // Assert
        assertThat(navigationAction).isEqualTo(R.id.action_workspaceSwitcher_to_experience_manager_journey)
    }
}
