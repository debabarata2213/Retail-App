/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.moremenu

import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.businessbankingapp.R
import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module

class MoreMenuExtTest {
    private var userRepository: UserRepository = mockk()
    private var authenticationUseCase: AuthenticationUseCase = mockk()

    @Before
    fun setUp() {
        startKoin {
            modules(module {
                single { userRepository }
                single { authenticationUseCase }
            })
        }
    }

    @Test
    fun `Test isBiometricsRegistered when UserRepository and AuthenticationUseCase are null - should return false`() {
        val result = isBiometricsRegistered(null)
        assertThat(result).isFalse()
    }

    @Test
    fun `Test isBiometricsRegistered when username is null - should return false`() {
        every { userRepository.getUsername() } returns null
        every { authenticationUseCase.isBiometricRegistered() } returns false

        val result = isBiometricsRegistered(authenticationUseCase)
        assertThat(result).isFalse()
    }

    @Test
    fun `Test isBiometricsRegistered when username is empty - should return false`() {
        every { userRepository.getUsername() } returns "".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns false

        val result = isBiometricsRegistered(authenticationUseCase)
        assertThat(result).isFalse()
    }

    @Test
    fun `Test isBiometricsRegistered when username is available and AuthenticationUseCase is null - should return false`() {
        every { userRepository.getUsername() } returns "username".toCharArray()

        val result = isBiometricsRegistered(null)
        assertThat(result).isFalse()
    }

    @Test
    fun `Test isBiometricsRegistered when username is available  - should return true`() {
        every { userRepository.getUsername() } returns "username".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns true

        val result = isBiometricsRegistered(authenticationUseCase)
        assertThat(result).isTrue()
    }

    @Test
    fun `Test getBiometricsTitle when biometrics is registered  - should return correct value`() {
        every { userRepository.getUsername() } returns "username".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns true

        val result = getBiometricsTitle()
        assertThat(result)
            .isEqualTo(DeferredText.Resource(R.string.bb_more_menu_item_title_biometrics_enabled))
    }

    @Test
    fun `Test getBiometricsTitle when biometrics is not registered  - should return correct value`() {
        every { userRepository.getUsername() } returns "username".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns false

        val result = getBiometricsTitle()
        assertThat(result)
            .isEqualTo(DeferredText.Resource(R.string.bb_more_menu_item_title_enable_biometrics))
    }

    @Test
    fun `Test getBiometricsSubtitle when biometrics is registered  - should return null`() {
        every { userRepository.getUsername() } returns "username".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns true

        val result = getBiometricsSubtitle()
        assertThat(result).isNull()
    }

    @Test
    fun `Test getBiometricsSubtitle when biometrics is not registered  - should return correct value`() {
        every { userRepository.getUsername() } returns "username".toCharArray()
        every { authenticationUseCase.isBiometricRegistered() } returns false

        val result = getBiometricsSubtitle()
        assertThat(result)
            .isEqualTo(DeferredText.Resource(R.string.bb_more_menu_item_subtitle_enable_biometrics))
    }

    @After
    fun destroy() {
        stopKoin()
    }
}