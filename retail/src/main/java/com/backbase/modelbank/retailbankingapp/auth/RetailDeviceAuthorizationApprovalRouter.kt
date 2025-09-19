/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.DeviceAuthorizationApprovalRouter

/**
 * Router for Retail Out of Band Authentication.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class RetailDeviceAuthorizationApprovalRouter(
    private val appRouting: AppRouting,
) : DeviceAuthorizationApprovalRouter {
    override fun onDeviceAuthorizationApprovalFinished() {
        BBLogger.debug(
            "DeviceAuthorizationApprovalRouter",
            "Device Authorization Approval Finished"
        )
    }
}
