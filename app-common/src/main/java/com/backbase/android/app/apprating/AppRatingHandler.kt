package com.backbase.android.app.apprating

import com.backbase.android.remoteconfig.RemoteConfig
import kotlinx.coroutines.flow.StateFlow

interface AppRatingHandler {

    suspend fun setPlanIdForRemoteConfig(id: String, remoteConfig: RemoteConfig)
    fun observerRatingEvent(): StateFlow<Boolean>
    fun handleEvent(event:String)
    fun appRatingShown()
}