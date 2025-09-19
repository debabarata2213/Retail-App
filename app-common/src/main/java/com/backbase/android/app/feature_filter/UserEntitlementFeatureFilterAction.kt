/*
 * Created by Backbase R&D B.V. on 17/07/2024.
 */
package com.backbase.android.app.feature_filter

import com.backbase.android.retail.feature_filter.FeatureFilterUseCase

/**
 * Represents an action responsible for filtering and determining the set of features a user is allowed to access
 * based on their entitlements.
 *
 * Implementations of this interface should define how the user's entitlements are evaluated to yield
 * the accessible features.
 *
 * @see FeatureFilterUseCase for the higher-level use case handling the orchestration of feature filtering.
 */
internal fun interface UserEntitlementFeatureFilterAction {

    /**
     * Retrieves the set of features that the user is allowed to access.
     * This function evaluates the user's entitlements and applies filtering logic to determine the
     * accessible features.
     *
     * @return A [Set] of [UserEntitlementFeature] representing the features that the user is allowed
     *         to access based on their entitlements.
     */
    suspend fun getAllowedFeatures(): Set<UserEntitlementFeature>
}

