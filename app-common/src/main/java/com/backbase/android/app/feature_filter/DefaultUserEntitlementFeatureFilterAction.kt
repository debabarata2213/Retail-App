/*
 * Created by Backbase R&D B.V. on 17/07/2024.
 */
package com.backbase.android.app.feature_filter

import com.backbase.android.retail.feature_filter.FeatureCondition
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement

/**
 * Default implementation of [UserEntitlementFeatureFilterAction] that filters features based on
 * the user's entitlements and a predefined set of filtering conditions.
 *
 * This class uses a [FeatureFilterUseCase] to determine which features a user is allowed to access
 * by applying a map of [UserEntitlementFeature] to [FeatureCondition]. It handles cases where no
 * entitlements are provided, assuming all features are allowed by default.
 *
 * @property featureFilterUseCase The use case responsible for managing the logic to filter allowed features.
 * @property featureFilterMap A map of features and their associated conditions, which defines
 *                            the filtering rules applied based on the user's entitlements.
 * @property entitlements A list of the user's entitlements. If null or empty, all features in the map are assumed to be allowed.
 *
 * @see UserEntitlementFeatureFilterAction for the interface defining the feature filtering contract.
 */
internal class DefaultUserEntitlementFeatureFilterAction(
    private val featureFilterUseCase: FeatureFilterUseCase<UserEntitlement>,
    private val featureFilterMap: Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>>,
    private val entitlements: List<UserEntitlement>?,
) : UserEntitlementFeatureFilterAction {

    override suspend fun getAllowedFeatures(): Set<UserEntitlementFeature> {
        if (entitlements.isNullOrEmpty()) {
            return featureFilterMap.keys
        }

        val allowedFeatures = fetchFilteredFeatures(
            featureFilterMap,
            entitlements
        )

        return allowedFeatures.toSet()
    }

    /**
     * Internal helper function to fetch the features allowed based on the provided entitlements and filtering rules.
     *
     * This function delegates the filtering logic to the [FeatureFilterUseCase] and handles the result.
     * If the filtering operation fails, it defaults to returning all features in the map.
     *
     * @param featureFilterMap The map of features to their corresponding conditions.
     * @param entitlements The user's entitlements used to filter the features.
     * @return A collection of [UserEntitlementFeature] that the user is allowed to access.
     */
    private suspend fun fetchFilteredFeatures(
        featureFilterMap: Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>>,
        entitlements: List<UserEntitlement>
    ): Collection<UserEntitlementFeature> =
        when (val result =
            featureFilterUseCase.filterToAllowedFeatures(entitlements, featureFilterMap)) {
            is FeatureFilterUseCase.Result.Success -> result.value
            else -> featureFilterMap.keys
        }
}

