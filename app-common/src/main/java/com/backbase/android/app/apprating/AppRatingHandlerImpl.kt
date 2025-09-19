package com.backbase.android.app.apprating

import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.remoteconfig.FetchListener
import com.backbase.android.remoteconfig.RemoteConfig
import com.backbase.android.secure.storage.ReadValueResult
import com.backbase.android.utils.net.response.Response
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class AppRatingHandlerImpl(
    private var events:MutableList<String> = mutableListOf(),
    private var isEnabled:Boolean = false,
    private var frequencyInMonths:Int = 3,
    private val storage: SecureStorageWrapper,
): AppRatingHandler {

    private val _eventFlow =  MutableStateFlow(false)



    override suspend fun setPlanIdForRemoteConfig(planId: String, remoteConfig: RemoteConfig) {
        remoteConfig.planId = planId

        try {
            remoteConfig.activate()
            remoteConfig.awaitUpdateOrThrow()
        } catch (e: UpdateError) {
            val responseCode = e.errorResponse.responseCode
            val errorMessage = e.errorResponse.errorMessage
        }

        val  appRatingEvents:String? = remoteConfig.getString(REMOTE_CONFIG_APP_RATING_EVENTS)
        val  appRatingEnabled:Boolean? = remoteConfig.getBoolean(REMOTE_CONFIG_APP_RATING_ENABLED)
        val  appRatingFrequency:Long? = remoteConfig.getLong(REMOTE_CONFIG_APP_RATING_FREQUENCY)

        events.addAll(appRatingEvents?.split(",")?: emptyList())
        frequencyInMonths = appRatingFrequency?.toInt()?:3
        isEnabled = appRatingEnabled?:false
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


    override fun observerRatingEvent(): StateFlow<Boolean> {
        return _eventFlow.asStateFlow()
    }

    override fun handleEvent(event: String) {
        var lastTimeAppReviewShown = 0L
        val lastTimeAppReviewShownResult = storage.readValue(APP_REVIEW_KEY)
        if (lastTimeAppReviewShownResult is ReadValueResult.Found)
            lastTimeAppReviewShown = lastTimeAppReviewShownResult.value.toLong()
        val currentTime  = System.currentTimeMillis()
        if (isEnabled && events.contains(event) && currentTime - lastTimeAppReviewShown > monthsToMilliseconds(frequencyInMonths)){
            _eventFlow.value  = true
        }
    }

    override fun appRatingShown() {
        val currentTime  = System.currentTimeMillis()
        storage.storeValue(APP_REVIEW_KEY,currentTime.toString())
    }

    companion object {
        private const val REMOTE_CONFIG_APP_RATING_EVENTS = "appRatingEvents"
        private const val REMOTE_CONFIG_APP_RATING_ENABLED = "appRatingEnabled"
        private const val REMOTE_CONFIG_APP_RATING_FREQUENCY = "appRatingFrequency"
    }
}