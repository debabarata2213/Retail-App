package com.backbase.android.app.workspaces

import com.backbase.android.business.journey.workspaces.model.WorkspaceInfo
import com.backbase.android.business.journey.workspaces.usecase.Workspace
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class WorkspaceUpdaterTest {

    @Test
    fun `updateSelectedWorkspace emits correct WorkspaceInfo`() = runTest {
        val testWorkspaceInfo = WorkspaceInfo {
            workspace = Workspace {
                id = "61"
                name = "Trabzonspor"
                additions = emptyMap()
                description = "A workspace"
                isMaster = true
            }
            entitlements = emptyList()
        }

        val emittedValues = mutableListOf<WorkspaceInfo>()

        // Collect from the shared flow
        val collectJob = launch(UnconfinedTestDispatcher(testScheduler)) {
            WorkspaceUpdater.selectedWorkspace.collect {
                emittedValues.add(it)
            }
        }

        // Notify workspace selection
        WorkspaceUpdater.updateSelectedWorkspace(testWorkspaceInfo)

        // Cancel the collection job to avoid leaks
        collectJob.cancel()

        // Assert that the emitted WorkspaceInfo matches the expected one
        assertEquals(1, emittedValues.size)
        assertEquals(testWorkspaceInfo, emittedValues[0])
    }
}
