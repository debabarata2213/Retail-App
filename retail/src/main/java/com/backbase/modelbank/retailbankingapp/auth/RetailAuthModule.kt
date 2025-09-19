/*
 * Created by Backbase R&D B.V. on 10/07/2024.
 */
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.android.core.networking.error.ErrorResponseResolver
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.identity.journey.authentication.navigation.AuthenticationJourneyRouter
import com.backbase.android.identity.journey.authentication.routing.api.AuthenticationRouter
import com.backbase.android.identity.journey.authentication.routing.api.ChangePasscodeRouter
import com.backbase.android.identity.journey.authentication.routing.api.DeviceAuthorizationApprovalRouter
import com.backbase.android.identity.journey.authentication.routing.api.FidoRegistrationRouter
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandAuthenticationRouter
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandTransactionSigningRouter
import com.backbase.android.identity.journey.authentication.welcomeback.WelcomeBackScreenConfiguration
import com.backbase.android.identity.journey.userprofile.password.ChangePasswordRouter
import com.backbase.android.identity.resolver.BBIdentityChallengesResolver
import com.backbase.android.identity.resolver.BBIdentityPostChallengesActions
import com.backbase.deferredresources.DeferredBoolean
import org.koin.core.definition.Definition
import org.koin.core.module.Module

internal fun Module.retailAuthModule(block: RetailAuthDependenciesScope.() -> Unit) {
    val dependencies = RetailAuthDependenciesScope().apply(block)
    single(definition = dependencies.authenticationConfiguration)
    factory<AuthenticationRouter>(definition = dependencies.authenticationRouter)
    factory<AuthenticationJourneyRouter>(definition = dependencies.authenticationJourneyRouter)
    factory<SessionEndedRouter>(definition = dependencies.sessionEndedRouter)
    single<List<ErrorResponseResolver>>(definition = dependencies.errorResponseResolvers)
    factory<ChangePasscodeRouter>(definition = dependencies.changePasscodeRouter)
    factory<ChangePasswordRouter>(definition = dependencies.changePasswordRouter)
    factory<FidoRegistrationRouter>(definition = dependencies.fidoRegistrationRouter)
    factory<DeviceAuthorizationApprovalRouter>(definition = dependencies.deviceAuthorizationApprovalRouter)
    factory<OutOfBandAuthenticationRouter>(definition = dependencies.outOfBandAuthenticationRouter)
    factory<OutOfBandTransactionSigningRouter>(definition = dependencies.outOfBandTransactionSigningRouter)
}

internal fun Module.retailAuthModule() {
    retailAuthModule {
        authenticationConfiguration = {
            RetailIdentityAuthenticationConfiguration()
        }
        authenticationRouter = {
            RetailAuthenticationRouter(get())
        }
        authenticationJourneyRouter = {
            RetailAppAuthenticationJourneyRouter(get())
        }
        sessionEndedRouter = {
            RetailSessionEndedRouter(get(), get())
        }
        errorResponseResolvers = {
            listOf(
                BBIdentityChallengesResolver(
                    get<BBIdentityAuthClient>(),
                    get(),
                    BBIdentityPostChallengesActions()
                )
            )
        }
        changePasscodeRouter = {
            RetailIdentityChangePasscodeRouter(get())
        }
        changePasswordRouter = {
            RetailIdentityChangePasswordRouter(get())
        }
        fidoRegistrationRouter = {
            RetailFidoRegistrationRouter(get())
        }
        deviceAuthorizationApprovalRouter = {
            RetailDeviceAuthorizationApprovalRouter(get())
        }
        outOfBandAuthenticationRouter = {
            RetailOutOfBandAuthenticationRouter(get())
        }
        outOfBandTransactionSigningRouter = {
            RetailOutOfBandTransactionSigningRouter(get())
        }
    }
}

internal class RetailAuthDependenciesScope {
    lateinit var authenticationConfiguration: Definition<AuthenticationConfiguration>
    lateinit var authenticationRouter: Definition<AuthenticationRouter>
    lateinit var authenticationJourneyRouter: Definition<AuthenticationJourneyRouter>
    lateinit var sessionEndedRouter: Definition<SessionEndedRouter>
    lateinit var errorResponseResolvers: Definition<List<ErrorResponseResolver>>
    lateinit var changePasscodeRouter: Definition<ChangePasscodeRouter>
    lateinit var changePasswordRouter: Definition<ChangePasswordRouter>
    lateinit var fidoRegistrationRouter: Definition<RetailFidoRegistrationRouter>
    lateinit var deviceAuthorizationApprovalRouter: Definition<RetailDeviceAuthorizationApprovalRouter>
    lateinit var outOfBandAuthenticationRouter: Definition<OutOfBandAuthenticationRouter>
    lateinit var outOfBandTransactionSigningRouter: Definition<OutOfBandTransactionSigningRouter>
}

@Suppress("FunctionName") // factory function
@JvmSynthetic
internal fun RetailIdentityAuthenticationConfiguration(): AuthenticationConfiguration =
    AuthenticationConfiguration.Builder().apply {
        welcomeBackScreenConfiguration = WelcomeBackScreenConfiguration.Builder().apply {
            carouselViewProvider = CarouselBannerAuthenticationViewProvider()
            showUsersName = DeferredBoolean.Constant(true)
        }.build()

        useSingleActivityApproach = DeferredBoolean.Constant(false)
        enableQRCodeRegistration = DeferredBoolean.Constant(true)

        enableStatefulForgotPasscode = DeferredBoolean.Constant(true)
        enableStatefulDeviceAuthentication = DeferredBoolean.Constant(true)
        enableStatefulAuthentication = DeferredBoolean.Constant(true)
    }.build()
