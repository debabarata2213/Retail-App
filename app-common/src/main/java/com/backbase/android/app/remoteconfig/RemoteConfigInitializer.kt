/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.remoteconfig

import com.backbase.android.core.utils.BBLogger
import com.backbase.android.remoteconfig.FetchListener
import com.backbase.android.remoteconfig.RemoteConfig
import com.backbase.android.utils.net.response.Response
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * Starts to fetch [RemoteConfig] from from given uri in [RemoteConfig].
 */
interface RemoteConfigInitializer {
    /**
     * Executes task.
     */
    suspend fun execute()
}

internal class RemoteConfigInitializerImpl(
    private val remoteConfig: RemoteConfig,
) : RemoteConfigInitializer {

    override suspend fun execute() {
        try {
            remoteConfig.activate()
            remoteConfig.awaitUpdateOrThrow()
            BBLogger.debug("RemoteConfigInitializer", "Remote config updated successfully.")
        } catch (e: UpdateError) {
            val responseCode = e.errorResponse.responseCode
            val errorMessage = e.errorResponse.errorMessage
            BBLogger.debug(
                "RemoteConfigInitializer",
                "Remote config update failed:$responseCode: $errorMessage"
            )
        }
    }

    private suspend fun RemoteConfig.awaitUpdateOrThrow() = suspendCoroutine<Unit> { continuation ->
        val listener = object : FetchListener {
            override fun onSuccess() {
                continuation.resume(Unit)
            }

            override fun onError(errorResponse: Response) {
                continuation.resumeWithException(UpdateError(errorResponse))
            }
        }
        fetchAndActivate(listener)
    }

    private class UpdateError(val errorResponse: Response) : RuntimeException()
}
