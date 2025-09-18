/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.android.app.feature_filter

import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.EntitlementsUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import org.koin.core.definition.Definition
import org.koin.core.module.Module

/**
 * Configures and registers dependencies for the feature filter module.
 *
 * This function allows you to set up the dependencies required for the feature filter
 * functionality within a Koin [Module]. You can provide
 * custom implementations for the feature filter and entitlements use cases by
 * passing a block that initializes the [FeatureFilterDependenciesScope].
 *
 * Example usage:
 * ```
 * featureFilterModule {
 *     featureFilterUseCase = { ... }
 *     entitlementsUseCase = { ... }
 * }
 * ```
 *
 * @receiver The DI [Module] in which to register the feature filter dependencies.
 * @param block A lambda with [FeatureFilterDependenciesScope] as its receiver to configure
 *              custom definitions for feature filter dependencies.
 */
fun Module.featureFilterModule(block: FeatureFilterDependenciesScope.() -> Unit) {
    val dependencies = FeatureFilterDependenciesScope().apply(block)

    single(definition = dependencies.featureFilterUseCase)
    single(definition = dependencies.entitlementsUseCase)
}

/**
 * A scope for defining dependencies required by the feature filter module.
 *
 * This class holds the definitions for the various components necessary for the
 * feature filter functionality, including the feature filter use case and entitlements
 * use case. These definitions are intended to be set via a lambda block passed to the
 * [featureFilterModule] function.
 */
class FeatureFilterDependenciesScope internal constructor() {
    /**
     * The definition for the [FeatureFilterUseCase] to be used within the scope,
     * specifically for handling feature filtering based on user entitlements.
     */
    lateinit var featureFilterUseCase: Definition<FeatureFilterUseCase<UserEntitlement>>

    /**
     * The definition for the [EntitlementsUseCase] which manages entitlements-related
     * operations within the application.
     */
    lateinit var entitlementsUseCase: Definition<EntitlementsUseCase>
}
