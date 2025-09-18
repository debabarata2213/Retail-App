/*
* Created by Backbase R&D B.V. on 17/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.feature_filter

/**
 * Behavior that returns updated configuration [C] based on the collection of allowed features [F].
 */
internal fun interface ConfigurationFeatureFilter<F, C> {
    suspend fun createConfigurationWithAllowedFeatures(allowedFeatures: Set<F>): C
}
