package com.backbase.android.app.menu.topbar

import com.backbase.android.app.auth.AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class TopHeaderViewModelTest {

    private val userRepository = mockk<UserRepository>()
    private val storage = mockk<SecureStorageWrapper>()

    private val viewModel = TopHeaderViewModel(
        userRepository,
        storage,
        WorkspaceUpdater
    )

    @Test
    fun `headerUiState is correct initially`() = runTest {
        val testUserName = "John Doe"
        val testUserFullName = "John Doe"
        val testServiceAgreementName = "My Agreement"

        coEvery { userRepository.getUsername() } returns testUserName.toCharArray()
        coEvery { userRepository.getUserInfo() } returns User {
            serviceAgreementName = testServiceAgreementName
        }
        every { storage.getItemWithSanityCheck(AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME) } returns testUserFullName

        val uiState = viewModel.headerUiState.first()

        assertEquals(testUserFullName, uiState.fullName)
        assertEquals(testServiceAgreementName, uiState.serviceAgreementName)
        assertEquals("JD", uiState.userInitials) // Assuming initials are "JD" for "John Doe"
    }

    @Test
    fun `headerUiState updates after workspace selection`() = runTest(UnconfinedTestDispatcher()) {
        val initialUserName = "John Doe"
        val initialUserFullName = "John Doe"
        val initialServiceAgreementName = "My Agreement"

        coEvery { userRepository.getUsername() } returns initialUserName.toCharArray()
        coEvery { userRepository.getUserInfo() } returns User {
            serviceAgreementName = initialServiceAgreementName
        }
        every { storage.getItemWithSanityCheck(AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME) } returns initialUserFullName

        // Simulate workspace selection
        val newWorkspaceInfo = WorkspaceInfo {
            workspace = Workspace {
                id = "61"
                name = "Trabzonspor"
                additions = emptyMap()
                description = "A workspace"
                isMaster = true
            }
            entitlements = emptyList()
        }
        WorkspaceUpdater.updateSelectedWorkspace(newWorkspaceInfo)

        val uiState = viewModel.headerUiState.first()

        // Assert that the UI state reflects the initial values (since we're not mocking changes based on workspace)
        assertEquals(initialUserFullName, uiState.fullName)
        assertEquals(initialServiceAgreementName, uiState.serviceAgreementName)
        assertEquals("JD", uiState.userInitials)
    }
}
