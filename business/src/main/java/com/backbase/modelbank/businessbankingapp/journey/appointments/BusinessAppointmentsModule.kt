package com.backbase.modelbank.businessbankingapp.journey.appointments

import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.appointmentsapiv1.api.TokenApi
import com.backbase.android.retail.journey.appointments.AppointmentsConfiguration
import com.backbase.android.retail.journey.appointments.AppointmentsJourney
import com.backbase.android.retail.journey.appointments.AppointmentsJourneyScope
import com.backbase.android.retail.journey.appointments.AppointmentsURLConfiguration
import com.backbase.android.retail.journey.appointments.AppointmentsUseCase
import com.backbase.android.retail.journey.appointments.appointmentsscreen.AppointmentsScreenNavigationUpAction
import com.backbase.android.retail.journey.appointments.gen2_client.Gen2ClientAppointmentsUseCaseImpl
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring the [AppointmentsJourney] dependencies.
 *
 * @param block A lambda function to configure the dependencies.
 */
internal fun Module.appointmentsModule(block: AppointmentsDependenciesScope.() -> Unit) {
    val dependencies = AppointmentsDependenciesScope().apply(block)

    scope<AppointmentsJourneyScope> {
        scoped {
            TokenApi(
                context = get(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/appointment"),
                provider = get(),
                backbase = get(),
            )
        }
        scoped(definition = dependencies.appointmentsConfiguration)
        scoped(definition = dependencies.appointmentsUseCase)
        scoped(definition = dependencies.appointmentsScreenNavigationUpAction)
    }
}

/**
 * Creates a default Koin module for [AppointmentsJourney] with standard configurations.
 *
 * @return A Koin [Module] with [AppointmentsJourney] dependencies.
 */
internal fun appointmentsModule(): Module = module {
    appointmentsModule {
        appointmentsConfiguration = {
            AppointmentsConfiguration {
                appointmentsURLConfiguration = AppointmentsURLConfiguration {
                    queries = mapOf(
                        Pair("client", "backbase_37009"),
                        Pair("product", "Customer Journey"),
                        Pair("environment", "production")
                    )
                }
            }
        }
        appointmentsUseCase = {
            Gen2ClientAppointmentsUseCaseImpl(get<TokenApi>())
        }
        appointmentsScreenNavigationUpAction = {
            AppointmentsScreenNavigationUpActionImpl(get<AppRouting>())
        }
    }
}

/**
 * A scope class for defining dependencies for the [AppointmentsJourney].
 */
internal class AppointmentsDependenciesScope {

    /**
     * The journey configuration for the [AppointmentsJourney].
     */
    lateinit var appointmentsConfiguration: Definition<AppointmentsConfiguration>

    /**
     * The use case definition for the [AppointmentsUseCase] to be used within the scope.
     */
    lateinit var appointmentsUseCase: Definition<AppointmentsUseCase>

    /**
     * The router used to navigate when the user closes Appointments Screen in [AppointmentsJourney].
     */
    lateinit var appointmentsScreenNavigationUpAction: Definition<AppointmentsScreenNavigationUpAction>
}