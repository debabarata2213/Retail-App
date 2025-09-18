package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.clients.common.convertToCallStateResult
import com.backbase.android.clients.common.coroutines.executeAsSuspended
import com.backbase.android.clients.usermanagerapiv2.api.UserManagementApi
import com.backbase.android.clients.usermanagerapiv2.api.UserManagementApiParams

/**
 * Use case for getting user manager data.
 * @property userManagementApi The [UserManagementApi] instance.
 */
class UserManagementUseCase(private val userManagementApi: UserManagementApi) {

    /**
     * Exchanges a legal entity ID for a user ID.
     * @param legalEntityId The legal entity ID.
     * @param onReceived The callback that is called when the user ID is received.
     */
    suspend fun getUserManagerData(
        legalEntityId: String,
        onReceived: (String?) -> Unit,
    ) {
        val getUsersBuilder = UserManagementApiParams.GetUsers {
            entityId = legalEntityId
        }
        val list = userManagementApi.getUsers(getUsersBuilder).executeAsSuspended()
        list.convertToCallStateResult {
            onReceived(it.firstOrNull()?.id)
            true
        }
    }
}