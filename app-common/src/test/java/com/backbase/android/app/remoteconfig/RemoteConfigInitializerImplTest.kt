package com.backbase.android.app.remoteconfig

import com.backbase.android.remoteconfig.FetchListener
import com.backbase.android.remoteconfig.RemoteConfig
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.Test

class RemoteConfigInitializerImplTest {
    private val remoteConfig = mockk<RemoteConfig>(relaxed = true)
    private val remoteConfigInitializer: RemoteConfigInitializer = RemoteConfigInitializerImpl(
        remoteConfig = remoteConfig,
    )

    @Test
    fun whenRemoteConfigFetchSuccess() = runTest {
        val callbackSlot = slot<FetchListener>()
        every {
            remoteConfig.fetchAndActivate(capture(callbackSlot))
        } coAnswers {
            callbackSlot.captured.onSuccess()
        }
        remoteConfigInitializer.execute()
        verify {
            remoteConfig.activate()
            remoteConfig.fetchAndActivate(any())
        }
    }

    @Test
    fun whenRemoteConfigFetchFailure() = runTest {
        val callbackSlot = slot<FetchListener>()
        every {
            remoteConfig.fetchAndActivate(capture(callbackSlot))
        } coAnswers {
            callbackSlot.captured.onError(mockk(relaxed = true))
        }
        remoteConfigInitializer.execute()
        verify {
            remoteConfig.activate()
            remoteConfig.fetchAndActivate(any())
        }
    }
}