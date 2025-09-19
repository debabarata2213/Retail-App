/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.places

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.placemanagerapiv2.api.PlacesApi
import com.backbase.android.retail.journey.places.PlacesConfiguration
import com.backbase.android.retail.journey.places.PlacesJourney
import com.backbase.android.retail.journey.places.PlacesJourneyScope
import com.backbase.android.retail.journey.places.PlacesUseCase
import com.backbase.android.retail.journey.places.map.PlacesMapNavigateUpAction
import com.backbase.android.retail.journey.places.map.PlacesMapScreenConfiguration
import com.backbase.android.retail.journey.places.placemanager_client_2.GenPlaceManagerClient2PlacesUseCase
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.BuildConfig
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Configures the dependency injection for the [PlacesJourney].
 *
 * This function allows customization of Places module components by providing definitions for:
 * - [PlacesConfiguration]: Configuration settings for the [PlacesJourney].
 * - [PlacesUseCase]: Use case for interacting with Places functionalities.
 * - [PlacesMapNavigateUpAction]: Action to navigate up from the Places map screen.
 *
 * It uses a [PlacesDependenciesScope] to gather these definitions and scopes them within a
 * [PlacesJourneyScope] using Koin.
 *
 * @param block The lambda for defining [PlacesJourney] dependencies.
 */
internal fun Module.placesModule(block: PlacesDependenciesScope.() -> Unit) {
    val dependencies = PlacesDependenciesScope().apply(block)

    scope<PlacesJourneyScope> {
        scoped {
            PlacesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/places-presentation-service"),
                provider = get(),
                backbase = get(),
            )
        }

        scoped(definition = dependencies.placesConfiguration)
        scoped(definition = dependencies.placesMapNavigateUpAction)
        scoped(definition = dependencies.placesUseCase)
    }
}

/**
 * Provides a default Koin [Module] for the [PlacesJourney].
 *
 * This function sets up a standard configuration with default implementations:
 * - [PlacesConfiguration]: Includes a [PlacesMapScreenConfiguration] with a Google Places API key
 *   from `BuildConfig`.
 * - [PlacesMapNavigateUpAction]: Uses [PlacesMapNavigateUpActionImpl] for navigation.
 * - [PlacesUseCase]: Uses [GenPlaceManagerClient2PlacesUseCase] for Places interactions.
 *
 * Use this function directly for a default setup or as a base for customization.
 *
 * @return A Koin [Module] with default [PlacesJourney] dependencies.
 */
internal fun placesModule(): Module = module {
    placesModule {
        placesConfiguration = {
            PlacesConfiguration {
                placesMapScreenConfiguration = PlacesMapScreenConfiguration {
                    googlePlaceAPIKey = DeferredText.Constant(BuildConfig.GOOGLE_MAPS_API_KEY)
                }
            }
        }
        placesMapNavigateUpAction = {
            PlacesMapNavigateUpActionImpl(get<AppRouting>())
        }
        placesUseCase = {
            GenPlaceManagerClient2PlacesUseCase(
                placesApi = get()
            )
        }
    }
}

/**
 * Scope for defining [PlacesJourney] dependencies.
 *
 * This class holds properties for defining the implementations of:
 * - [PlacesConfiguration]
 * - [PlacesUseCase]
 * - [PlacesMapNavigateUpAction]
 *
 * Used by `placesModule` to customize dependency injection.
 */
internal class PlacesDependenciesScope {

    /**
     * The definition for the [PlacesConfiguration] to be used within the scope.
     */
    lateinit var placesConfiguration: Definition<PlacesConfiguration>

    /**
     * The definition for the [PlacesUseCase] to be used within the scope.
     */
    lateinit var placesUseCase: Definition<PlacesUseCase>

    /**
     * The definition for the exit router of the [PlacesJourney].
     */
    lateinit var placesMapNavigateUpAction: Definition<PlacesMapNavigateUpAction>
}
