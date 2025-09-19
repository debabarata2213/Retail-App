package com.backbase.android.app.apprating

import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.secure.storage.ReadValueResult
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import io.mockk.*
import org.junit.Before
import org.junit.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@ExperimentalCoroutinesApi
class AppRatingHandlerImplTest {

    private lateinit var appRatingHandler: AppRatingHandlerImpl
    private val storage: SecureStorageWrapper = mockk()

    @Before
    fun setUp() {
        every { storage.readValue(any()) } returns ReadValueResult.EmptyKey
        appRatingHandler = AppRatingHandlerImpl(storage = storage)
        appRatingHandler = spyk(appRatingHandler, recordPrivateCalls = true)
    }


    @Test
    fun `test observerRatingEvent returns initial value`() = runTest {
        assertFalse(appRatingHandler.observerRatingEvent().first())
    }

    @Test
    fun `test handleEvent triggers app rating`() = runTest {
        appRatingHandler = AppRatingHandlerImpl(mutableListOf("event1"), true, 3, storage)
        appRatingHandler.handleEvent("event1")
        assertTrue(appRatingHandler.observerRatingEvent().first())
    }


}