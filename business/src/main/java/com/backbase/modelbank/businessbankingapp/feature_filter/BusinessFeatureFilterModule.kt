/*
* Created by Backbase R&D B.V. on 16/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.feature_filter

import com.backbase.android.app.feature_filter.featureFilterModule
import com.backbase.android.retail.feature_filter.UserEntitlementFeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.accesscontrol_client_2.AccessControlClient2EntitlementsUseCase
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun featureFilterModule(): Module = module {
    featureFilterModule {
        featureFilterUseCase = {
            UserEntitlementFeatureFilterUseCase(
                entitlementsUseCase = get()
            )
        }
        entitlementsUseCase = {
            AccessControlClient2EntitlementsUseCase(
                usersApi = get()
            )
        }
    }
}
