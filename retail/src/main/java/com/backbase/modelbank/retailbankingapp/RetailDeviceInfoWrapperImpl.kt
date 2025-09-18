/*
 * Created by Backbase R&D B.V. on 18/10/2024.
 */
package com.backbase.modelbank.retailbankingapp

import android.os.Build
import com.backbase.android.app.DeviceInfoWrapper
import com.backbase.android.retail.journey.rdc.gen_remotedepositcapturer_client_2.model.DeviceInfo as RdcDeviceInfo
import com.backbase.android.retail.journey.rdh.gen2_remotedeposithistory_client2.model.DeviceInfo as RdhDeviceInfo

class RetailDeviceInfoWrapperImpl : DeviceInfoWrapper {

    override fun getAppVersion(): String = BuildConfig.VERSION_NAME

    override fun getMaker(): String = Build.MANUFACTURER

    override fun getModel(): String = Build.MODEL

    override fun getOsName(): String = "Android"

    override fun getOsVersion(): String =
        "API ${Build.VERSION.SDK_INT} - Android ${Build.VERSION.RELEASE}"

    override fun getType(): String = Build.DEVICE
}

fun DeviceInfoWrapper.toRdcDeviceInfo(): RdcDeviceInfo =
    RdcDeviceInfo {
        appVersion = getAppVersion()
        maker = getMaker()
        model = getModel()
        osName = getOsName()
        osVersion = getOsVersion()
        type = getType()
    }

fun DeviceInfoWrapper.toRdhDeviceInfo(): RdhDeviceInfo =
    RdhDeviceInfo {
        appVersion = getAppVersion()
        maker = getMaker()
        model = getModel()
        osName = getOsName()
        osVersion = getOsVersion()
        type = getType()
    }
