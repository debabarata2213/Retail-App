/*
* Created by Backbase R&D B.V. on 04/07/2024.
*/
package com.backbase.android.app.sdk

import android.app.Application
import com.backbase.android.Backbase
import com.backbase.android.core.security.environment.EnvironmentVerification
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.utils.net.NetworkConnectorBuilder
import com.google.gson.internal.LinkedTreeMap

/**
 * Initialize the Backbase singleton for use by a Journey application. Optionally change the default
 * [backbaseConfigAssetPath] and whether the config asset is [encrypted].
 */
fun Application.initializeBackbase(
    backbaseConfigAssetPath: String = "backbase/config.json",
    isConfigAssetEncrypted: Boolean = false
) {
    Backbase.initialize(
        applicationContext,
        backbaseConfigAssetPath,
        isConfigAssetEncrypted
    )
    setupHttpHeaders()
}

private fun setupHttpHeaders() {
    val headers = Backbase.requireInstance().configuration.custom["default-http-headers"]
    val hashMap: HashMap<String, String> = HashMap()
    try {
        val map = headers as LinkedTreeMap<*, *>
        for ((k, v) in map) {
            val stringK = k as String
            val stringV = v as String
            hashMap[stringK] = stringV
        }
    } catch (e: Exception) {
        BBLogger.error("Network", "Failed to cast header values")
    }
    NetworkConnectorBuilder.Configurations.appendHeaders(hashMap)
}

fun Application.enableSecurity() {
    val isEmulator = EnvironmentVerification.getInstance()
        .getEmulatorDetector(this)
        .isEmulator

    val isRooted = EnvironmentVerification.getInstance()
        .getRootVerification(this)
        .withRootManagementApps()
        .withPotentiallyDangerousApps()
        .withSuBinary()
        .isRooted

    val isDebuggerAttached =
        EnvironmentVerification.getInstance().debuggerDetector.isBeingDebugged

    if (isRooted || isEmulator || isDebuggerAttached) {
        throw IllegalStateException("Crashing intentionally")
    }
}