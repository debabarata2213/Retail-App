/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.backbase.android.app.appupdater.VersionState
import com.backbase.android.app.remoteconfig.RemoteConfigInitializer
import com.backbase.android.remoteconfig.Status
import com.backbase.android.updater.usecase.AppUpdaterUseCase
import com.backbase.android.updater.usecase.CallState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class SplashViewModel(
    private val remoteConfigInitializer: RemoteConfigInitializer,
    private val appUpdaterUseCase: AppUpdaterUseCase,
    private val splashRouter: SplashRouter,
) : ViewModel() {

    private val _versionStateFlow: MutableStateFlow<VersionState> =
        MutableStateFlow(VersionState.Unspecified)
    val versionState: StateFlow<VersionState> = _versionStateFlow

    private val updatableStates =
        listOf(VersionState.CanBeUpdated, VersionState.NeedMandatoryUpdate)

    internal var isAnimationRunning = true
        set(value) {
            if (isAppInitialized) {
                navigateToApp()
            }
            field = value
        }

    private var isAppInitialized = false
        set(value) {
            if (!isAnimationRunning) {
                navigateToApp()
            }
            field = value
        }

    private fun navigateToApp() {
        val versionState = _versionStateFlow.value
        if (versionState in updatableStates) {
            splashRouter.navigateToAppUpdater(versionState == VersionState.NeedMandatoryUpdate)
        } else {
            splashRouter.navigateToApp()
        }
    }

    fun initializeApp() {
        viewModelScope.launch {
            remoteConfigInitializer.execute()

            val versionState = when (val result = appUpdaterUseCase.fetchAppVersionStatus()) {
                is CallState.Success -> {
                    when (result.data) {
                        Status.OK -> VersionState.UpToDate
                        Status.DEPRECATED -> VersionState.CanBeUpdated
                        Status.OBSOLETE -> VersionState.NeedMandatoryUpdate
                    }
                }

                is CallState.Error -> VersionState.Error
            }

            _versionStateFlow.value = versionState
            isAppInitialized = true
        }
    }
}
