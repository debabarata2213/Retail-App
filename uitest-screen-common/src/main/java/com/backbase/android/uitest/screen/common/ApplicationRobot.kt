/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.common

import android.app.Activity
import androidx.test.core.app.ActivityScenario
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.secure.storage.SecureStorage
import com.backbase.android.uitest.screen.identity.identityAuthenticationRobot
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelectorScreen
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import org.koin.core.context.GlobalContext

/**
 * Test application's robot class which should contain methods which relate to the entire application.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

inline fun application(
    appInitializationRule: IdlingResourceRule,
    func: ApplicationRobot.() -> Unit
) = ApplicationRobot(appInitializationRule).apply {
    func()
}

class ApplicationRobot(
    val appInitializationRule: IdlingResourceRule
) {

    inline fun <reified A : Activity> launch() {
        ActivityScenario.launch(A::class.java)
        appInitializationRule.waitForIdle()
    }

    fun authenticate(
        username: String,
        password: String,
        passcode: String
    ) {
        identityAuthenticationRobot {
            authenticate(username, password, passcode)
        }
    }

    fun chooseServiceAgreement(serviceAgreementName: String? = null) {
        ServiceAgreementSelectorScreen {
            selectOrWaitForServiceAgreementSelection(serviceAgreementName)
        }
    }

    fun resetAuthenticate(
        coroutineDispatcher: CoroutineDispatcher = StandardTestDispatcher(),
        coroutineScope: CoroutineScope = TestScope(coroutineDispatcher),
    ) {
        val koinInstance = GlobalContext.get()
        val storage = koinInstance.get<SecureStorage>()
        val authenticationUseCase = koinInstance.get<AuthenticationUseCase>()

        coroutineScope.launch {
            authenticationUseCase.logOut()
            storage.deleteAll()
        }
    }

    fun resetAuthenticateBusiness(
        coroutineDispatcher: CoroutineDispatcher = Dispatchers.Main
    ) {
        val koinInstance = GlobalContext.get()
        val storage = koinInstance.get<SecureStorage>()
        val authenticationUseCase = koinInstance.get<AuthenticationUseCase>()

        runBlocking(context = coroutineDispatcher) {
            authenticationUseCase.logOut()
            storage.deleteAll()
        }
    }
}