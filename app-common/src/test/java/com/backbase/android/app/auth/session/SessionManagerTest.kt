package com.backbase.android.app.auth.session

import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.clients.auth.AuthClientListener
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.modules.SessionState
import io.mockk.Called
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import io.mockk.verifyOrder
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionManagerTest {
    private val authClient: BBIdentityAuthClient = mockk(relaxed = true)

    private val userRepository: UserRepository = mockk<UserRepository>(relaxed = true).apply {
        every { clearUserInfo() } just Runs
    }

    private val sessionManager = SessionManager(authClient, userRepository)

    @Test
    fun `logOut clears session and calls doAfter`() {
        runTest {
            val endSessionCallbackSlot = slot<AuthClientListener>()
            coEvery { authClient.endSession(null, capture(endSessionCallbackSlot)) } coAnswers {
                // Simulate successful session end
                endSessionCallbackSlot.captured.checkSessionState(SessionState.NONE, null)
            }

            var isLoggedOut = false
            sessionManager.logOut {
                isLoggedOut = true
            }

            coVerify { authClient.invalidateTokens(any()) } // Verify invalidateTokens is called
            coVerify { authClient.endSession(null, any()) } // Verify endSession is called
            verify { userRepository.clearUserInfo() } // Verify clearSession is called
            assertTrue(isLoggedOut) // Verify doAfter is called after successful logout
        }
    }

    @Test
    fun `logOut does not call doAfter on failed logout`() = runTest {
        val endSessionCallbackSlot = slot<AuthClientListener>()
        coEvery {
            authClient.endSession(null, capture(endSessionCallbackSlot))
        } coAnswers {
            endSessionCallbackSlot.captured.checkSessionState(
                SessionState.VALID,
                null
            ) // Simulate failed logout
        }

        val doAfterMock = mockk<() -> Unit>()
        sessionManager.logOut(doAfterMock)

        coVerifyOrder {
            authClient.invalidateTokens(any())
            authClient.endSession(null, any())
        }
        verify { doAfterMock wasNot Called }
    }

    @Test
    fun `switchUser clears session, resets authClient, and calls doAfter`() {
        val doAfterMock = mockk<() -> Unit>(relaxed = true)

        sessionManager.switchUser(doAfterMock)

        verifyOrder {
            userRepository.clearUserInfo()
            authClient.reset()
            doAfterMock.invoke()
        }
    }
}