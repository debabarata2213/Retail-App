package com.backbase.modelbank.retailbankingapp

import com.backbase.android.app.DeviceInfoWrapper

class FakeDeviceInfoWrapper: DeviceInfoWrapper {

    override fun getAppVersion(): String = "61"

    override fun getMaker(): String = "Backbase"

    override fun getModel(): String = "Backbase Android Phone 61"

    override fun getOsName(): String = "Android"

    override fun getOsVersion(): String = "15"

    override fun getType(): String = "Device"
}
