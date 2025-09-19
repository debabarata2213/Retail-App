/*
* Created by Backbase R&D B.V. on 10/07/2024.
*/
package com.backbase.android.app.user

import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.secure.storage.DeleteValueResult
import com.backbase.android.secure.storage.ReadValueResult
import com.backbase.android.secure.storage.SecureStorage
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

internal class UserRepositoryImpl(
    private val secureStorage: SecureStorage,
    private val coroutineScope: CoroutineScope,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : UserRepository {

    override fun saveUserInfo(user: User) {
        coroutineScope.launch(dispatcher) {
            user.apply {
                secureStorage.run {
                    serviceAgreementId?.let { storeValue(KEY_SERVICE_AGREEMENT_ID, it) }
                    serviceAgreementName?.let {
                        storeValue(
                            KEY_SERVICE_AGREEMENT_NAME,
                            it
                        )
                    }
                    userContext?.let { storeValue(KEY_USER_CONTEXT, it) }
                    storeValue(KEY_BIOMETRICS, isBiometricEnabled.toString())
                    storeValue(KEY_SETUP_COMPLETE, isSetupCompleted.toString())
                    storeValue(KEY_CONTEXT_SIZE, serviceAgreementSize.toString())
                }
            }
        }
    }

    override fun getUserInfo(): User = User(
        serviceAgreementId = getItemWithSanityCheck(KEY_SERVICE_AGREEMENT_ID),
        serviceAgreementName = getItemWithSanityCheck(KEY_SERVICE_AGREEMENT_NAME),
        userContext = getItemWithSanityCheck(KEY_USER_CONTEXT),
        isBiometricEnabled = getItemWithSanityCheck(KEY_BIOMETRICS)?.toBoolean()
            ?: DEFAULT_BIOMETRIC_VALUE,
        isSetupCompleted = getItemWithSanityCheck(KEY_SETUP_COMPLETE)?.toBoolean()
            ?: DEFAULT_SETUP_COMPLETE,
        serviceAgreementSize = getItemWithSanityCheck(KEY_CONTEXT_SIZE)?.toInt() ?: -1
    )

    override fun clearUserInfo() {
        coroutineScope.launch(dispatcher) {
            deleteValues(
                KEY_SERVICE_AGREEMENT_ID,
                KEY_SERVICE_AGREEMENT_NAME,
                KEY_USER_CONTEXT,
                KEY_BIOMETRICS,
                KEY_SETUP_COMPLETE,
                KEY_CONTEXT_SIZE,
                KEY_USERNAME,
            )
        }
    }

    override fun isServiceAgreementSelected(): Boolean =
        !getItemWithSanityCheck(KEY_SERVICE_AGREEMENT_ID).isNullOrEmpty()

    override fun clearServiceAgreement() {
        coroutineScope.launch(dispatcher) {
            deleteValues(
                KEY_SERVICE_AGREEMENT_ID,
                KEY_SERVICE_AGREEMENT_NAME
            )
        }
    }

    override fun isUsernameSaved(): Boolean = getItemWithSanityCheck(KEY_USERNAME) != null

    override fun isUserBiometricRegistered(): Boolean =
        getItemWithSanityCheck(KEY_BIOMETRICS)?.toBoolean() ?: DEFAULT_BIOMETRIC_VALUE

    override fun saveUsername(username: CharArray) {
        coroutineScope.launch(dispatcher) {
            secureStorage.storeValue(KEY_USERNAME, username.joinToString(""))
        }
    }

    override fun getUsername(): CharArray? = getItemWithSanityCheck(KEY_USERNAME)?.toCharArray()

    override fun isSetupCompleted(): Boolean =
        getItemWithSanityCheck(KEY_SETUP_COMPLETE)?.toBoolean() ?: DEFAULT_SETUP_COMPLETE

    // Get item from storage, clearing all data and throwing an exception if data is corrupted
    @Suppress("SwallowedException")
    private fun getItemWithSanityCheck(key: String): String? {
        return runBlocking(dispatcher) {
            var value: String? = null
            when (val result = secureStorage.readValue(key)) {
                is ReadValueResult.Found -> value = result.value
                ReadValueResult.EmptyKey -> BBLogger.error("UserRepositoryImpl", "key is empty")
                ReadValueResult.NotFound -> BBLogger.error("UserRepositoryImpl", "$key not found")
                is ReadValueResult.Error -> {
                    clearUserInfo()
                    throw UserRepository.CorruptedUserDataException()
                }
            }
            value
        }
    }

    private suspend fun deleteValues(vararg keys: String): Boolean {
        return keys.map {
            secureStorage.deleteValue(it)
        }.all { it is DeleteValueResult.Success }
    }

    internal companion object {
        const val KEY_BIOMETRICS = "KEY_BIOMETRICS"
        const val KEY_SERVICE_AGREEMENT_ID = "SERVICE_AGREEMENT_ID"
        const val KEY_SERVICE_AGREEMENT_NAME = "SERVICE_AGREEMENT_NAME"
        const val KEY_USER_CONTEXT = "KEY_USER_CONTEXT"
        const val KEY_SETUP_COMPLETE = "KEY_SETUP_COMPLETE"
        const val KEY_CONTEXT_SIZE = "KEY_CONTEXT_SIZE"
        const val KEY_USERNAME = "KEY_USERNAME"
        const val DEFAULT_BIOMETRIC_VALUE = false
        const val DEFAULT_SETUP_COMPLETE = false
    }
}
