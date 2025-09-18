/*
* Created by Backbase R&D B.V. on 10/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.auth

import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.auth.router.BusinessFidoRegistrationRouter
import com.backbase.modelbank.businessbankingapp.auth.router.BusinessIdentityChangePasscodeRouter
import com.backbase.modelbank.businessbankingapp.auth.router.BusinessOutOfBandAuthenticationRouter
import com.backbase.modelbank.businessbankingapp.auth.router.BusinessOutOfBandTransactionSigningRouter
import com.backbase.android.core.networking.error.ErrorResponseResolver
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.identity.journey.authentication.NGUXConfiguration
import com.backbase.android.identity.journey.authentication.navigation.AuthenticationJourneyRouter
import com.backbase.android.identity.journey.authentication.routing.api.AuthenticationRouter
import com.backbase.android.identity.journey.authentication.routing.api.ChangePasscodeRouter
import com.backbase.android.identity.journey.authentication.routing.api.FidoRegistrationRouter
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandAuthenticationRouter
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandTransactionSigningRouter
import com.backbase.android.identity.journey.authentication.welcomeback.WelcomeBackScreenConfiguration
import com.backbase.android.identity.resolver.BBIdentityChallengesResolver
import com.backbase.android.identity.resolver.BBIdentityPostChallengesActions
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredDrawable
import org.koin.core.definition.Definition
import org.koin.core.module.Module

internal fun Module.businessAuthModule(block: BusinessAuthDependenciesScope.() -> Unit) {
    val dependencies = BusinessAuthDependenciesScope().apply(block)
    single(definition = dependencies.authenticationConfiguration)
    factory<AuthenticationRouter>(definition = dependencies.authenticationRouter)
    factory<AuthenticationJourneyRouter>(definition = dependencies.authenticationJourneyRouter)
    factory<SessionEndedRouter>(definition = dependencies.sessionEndedRouter)
    single<List<ErrorResponseResolver>>(definition = dependencies.errorResponseResolvers)
    factory<ChangePasscodeRouter>(definition = dependencies.changePasscodeRouter)
    factory<OutOfBandAuthenticationRouter>(definition = dependencies.outOfBandAuthenticationRouter)
    factory<OutOfBandTransactionSigningRouter>(definition = dependencies.outOfBandTransactionSigningRouter)
    factory<FidoRegistrationRouter>(definition = dependencies.fidoRegistrationRouter)
}

internal fun Module.businessAuthModule() =
    businessAuthModule {
        authenticationConfiguration = {
            BusinessIdentityAuthenticationConfiguration()
        }
        authenticationRouter = {
            BusinessAuthenticationRouter(get())
        }
        authenticationJourneyRouter = {
            BusinessAppAuthenticationJourneyRouter(get())
        }
        sessionEndedRouter = {
            BusinessSessionEndedRouter(get())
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
            BusinessIdentityChangePasscodeRouter(get())
        }
        outOfBandAuthenticationRouter = {
            BusinessOutOfBandAuthenticationRouter(get())
        }
        outOfBandTransactionSigningRouter = {
            BusinessOutOfBandTransactionSigningRouter(get())
        }
        fidoRegistrationRouter = {
            BusinessFidoRegistrationRouter(get())
        }
    }

internal class BusinessAuthDependenciesScope {
    lateinit var authenticationConfiguration: Definition<AuthenticationConfiguration>
    lateinit var authenticationRouter: Definition<AuthenticationRouter>
    lateinit var authenticationJourneyRouter: Definition<AuthenticationJourneyRouter>
    lateinit var sessionEndedRouter: Definition<SessionEndedRouter>
    lateinit var errorResponseResolvers: Definition<List<ErrorResponseResolver>>
    lateinit var changePasscodeRouter: Definition<ChangePasscodeRouter>
    lateinit var outOfBandAuthenticationRouter: Definition<OutOfBandAuthenticationRouter>
    lateinit var outOfBandTransactionSigningRouter: Definition<OutOfBandTransactionSigningRouter>
    lateinit var fidoRegistrationRouter: Definition<FidoRegistrationRouter>
}

@Suppress("FunctionName") // factory function
@JvmSynthetic
internal fun BusinessIdentityAuthenticationConfiguration(): AuthenticationConfiguration =
    AuthenticationConfiguration.Builder().apply {
        nguxConfiguration = NGUXConfiguration.Builder().build()
        useSingleActivityApproach = DeferredBoolean.Constant(false)

        welcomeBackScreenConfiguration = WelcomeBackScreenConfiguration {
            titleIcon = DeferredDrawable.Resource(R.drawable.bb_ic_logo)
            showUsersName = DeferredBoolean.Constant(true)
            carouselViewProvider = CarouselBannerAuthenticationViewProvider()
        }

        enableStatefulForgotPasscode = DeferredBoolean.Constant(true)
        enableStatefulDeviceAuthentication = DeferredBoolean.Constant(true)
        enableStatefulAuthentication = DeferredBoolean.Constant(true)
    }.build()
