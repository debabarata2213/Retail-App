/*
 * Created by Backbase R&D B.V. on 18/10/2024.
 */
package com.backbase.android.app

/**
 * Provides information about the current device and operating system.
 * This interface is designed to abstract platform-specific details such as
 * OS version, device model, and app version, making it easier to mock or
 * replace during testing.
 */
interface DeviceInfoWrapper {

    /**
     * Retrieves the current version of the application.
     *
     * @return A string representing the app's version.
     */
    fun getAppVersion(): String

    /**
     * Retrieves the name of the device manufacturer (e.g., Samsung, Google).
     *
     * @return A string representing the device manufacturer.
     */
    fun getMaker(): String

    /**
     * Retrieves the model name of the device (e.g., Pixel 4, Galaxy S21).
     *
     * @return A string representing the device model.
     */
    fun getModel(): String

    /**
     * Retrieves the name of the operating system running on the device.
     *
     * @return A string representing the OS name (e.g., Android).
     */
    fun getOsName(): String

    /**
     * Retrieves the version of the operating system running on the device.
     *
     * @return A string representing the OS version (e.g., 11, 10).
     */
    fun getOsVersion(): String

    /**
     * Retrieves the type of the build (e.g., Production or Debug).
     *
     * @return A string representing the build type.
     */
    fun getType(): String
}
