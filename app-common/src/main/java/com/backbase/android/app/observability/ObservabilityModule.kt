/*
* Created by Backbase R&D B.V. on 04/07/2024.
*/
package com.backbase.android.app.observability

import com.backbase.android.observability.Tracker
import com.backbase.android.observability.TrackerProvider
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Configures and registers dependencies for the observability module.
 *
 * This function creates a Koin [Module] that sets up the necessary dependencies
 * for observability within the application. It registers a singleton instance of
 * [TrackerProvider], which is used to track and monitor application events.
 *
 * @return A Koin [Module] that includes the observability-related dependencies.
 */
fun observabilityModule(): Module =
    module {
        single<Tracker> { TrackerProvider.create() }
    }
