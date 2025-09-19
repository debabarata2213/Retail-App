/*
* Created by Backbase R&D B.V. on 17/07/2024.
*/
package com.backbase.android.app.workspaces

import com.backbase.android.app.feature_filter.DefaultUserEntitlementFeatureFilterAction
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeatureFilterAction
import com.backbase.android.retail.feature_filter.FeatureCondition
import com.backbase.android.retail.feature_filter.FeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement

/**
 * Filters the available features based on the user's entitlements using predefined rules.
 *
 * This function evaluates the user's entitlements against a set of filtering rules, which are mapped
 * to specific features. It returns a set of features the user is entitled to access. If no entitlements
 * are provided, the function assumes the entitlements will be internally managed or retrieved.
 *
 * @param featureFilterUseCase The use case responsible for orchestrating feature filtering logic
 *        based on the provided user entitlements.
 * @param featureFilterRuleMap A map containing the filtering rules. Each key in the map represents a
 *        feature, and the corresponding value defines the conditions under which the feature is
 *        accessible, given the user's entitlements.
 * @param entitlements A list of the user's entitlements. This is an optional parameter; if null,
 *        all features in `featureFilterRuleMap` are allowed.
 *
 * @return A set of [UserEntitlementFeature] which the user is allowed to access, based on the applied
 *         entitlement rules and filtering logic.
 *
 * Example:
 * ```
 * val allowedFeatures = filterFeaturesByUserPermissions(
 *     featureFilterUseCase,
 *     featureFilterRuleMap,
 *     userEntitlements
 * )
 * ```
 *
 * This function is designed to be suspendable, meaning it should be called from a coroutine or another
 * suspend function. It is ideal for scenarios where entitlement checks require asynchronous operations,
 * such as network or database calls.
 */
suspend fun filterFeaturesByUserPermissions(
    featureFilterUseCase: FeatureFilterUseCase<UserEntitlement>,
    featureFilterRuleMap: Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>>,
    entitlements: List<UserEntitlement>? = null
): Set<UserEntitlementFeature> {
    val featureFilterAction: UserEntitlementFeatureFilterAction =
        DefaultUserEntitlementFeatureFilterAction(
            featureFilterUseCase = featureFilterUseCase,
            featureFilterMap = featureFilterRuleMap,
            entitlements = entitlements,
        )
    return featureFilterAction.getAllowedFeatures()
}

