/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.topbar

import androidx.lifecycle.ViewModel
import com.backbase.android.app.auth.AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.android.business.journey.common.user.UserRepository
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine

/**
 * ViewModel class to provide content for TopHeader.
 */
class TopHeaderViewModel(
    private val userRepository: UserRepository,
    private val storage: SecureStorageWrapper,
    private val workspaceUpdater: WorkspaceUpdater,
) : ViewModel() {

    private val userName = channelFlow {
        send(userRepository.getUsername()?.joinToString(separator = "") ?: "")

        workspaceUpdater.selectedWorkspace.collectLatest {
            send(userRepository.getUsername()?.joinToString(separator = "") ?: "")
        }
    }

    private val serviceAgreementName = channelFlow {
        send(userRepository.getUserInfo())

        workspaceUpdater.selectedWorkspace.collectLatest {
            send(userRepository.getUserInfo())
        }
    }

    private val storageInfo = channelFlow {
        send(storage.getItemWithSanityCheck(AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME) ?: "")

        workspaceUpdater.selectedWorkspace.collectLatest {
            send(storage.getItemWithSanityCheck(AUTHENTICATION_JOURNEY_KEY_USER_FULL_NAME) ?: "")
        }
    }

    val headerUiState =
        combine(userName, storageInfo, serviceAgreementName) { userName, storageName, service ->
            TopHeaderUiState(
                fullName = getUserName(userName, storageName),
                serviceAgreementName = service.serviceAgreementName ?: "",
                userInitials = storageName.toNameInitials()
            )
        }

    private fun getUserName(storageName: String, userRepoName: String): String {
        return userRepoName.ifEmpty { storageName }
    }

    class TopHeaderUiState(
        val fullName: String,
        val serviceAgreementName: String,
        val userInitials: String,
    )
}

fun String?.toNameInitials(): String {
    if (isNullOrBlank()) return ""

    return this
        .split(" ")
        .mapNotNull { it.firstOrNull()?.toString() }
        .reduce { acc, initial -> acc + initial }
}
