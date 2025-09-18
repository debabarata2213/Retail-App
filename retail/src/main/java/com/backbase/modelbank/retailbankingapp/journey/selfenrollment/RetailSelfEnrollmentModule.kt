/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.self_enrollment.configuration.SelfEnrollmentJourneyConfiguration
import com.backbase.android.identity.journey.self_enrollment.koin.SelfEnrollmentJourneyScope
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.MainScreenExistingAccountRouter
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.SelfEnrollmentSignupRouter
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun Module.selfEnrollmentModule(block: SelfEnrollmentDependenciesScope.() -> Unit) {
    val dependencies = SelfEnrollmentDependenciesScope().apply(block)
    scope<SelfEnrollmentJourneyScope> {
        scoped(definition = dependencies.selfEnrollmentConfiguration)
        scoped(definition = dependencies.selfEnrollmentSignUpRouter)
        scoped(definition = dependencies.mainScreenExistingAccountRouter)
    }
}

internal fun selfEnrollmentModule(): Module = module {
    selfEnrollmentModule {
        selfEnrollmentConfiguration = {
            SelfEnrollmentJourneyConfiguration {}
        }
        selfEnrollmentSignUpRouter = {
            SelfEnrollmentSignUpRouterImpl(get<AppRouting>())
        }
        mainScreenExistingAccountRouter = {
            SelfEnrollmentExistingAccountRouter(get<AppRouting>())
        }
    }
}

class SelfEnrollmentDependenciesScope internal constructor() {

    /**
     * The configuration for the self enrollment journey.
     */
    lateinit var selfEnrollmentConfiguration: Definition<SelfEnrollmentJourneyConfiguration>

    /**
     * The router for the main screen of the self enrollment journey.
     */
    lateinit var mainScreenExistingAccountRouter: Definition<MainScreenExistingAccountRouter>

    /**
     * The router for the sign up screen of the self enrollment journey.
     */
    lateinit var selfEnrollmentSignUpRouter: Definition<SelfEnrollmentSignupRouter>
}
