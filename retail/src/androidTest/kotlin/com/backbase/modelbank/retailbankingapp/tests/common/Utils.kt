package com.backbase.modelbank.retailbankingapp.tests.common

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import com.google.gson.Gson
import java.io.InputStream

fun getUserContent(context: Context, path: String): UserCredentials {
    val assets = context.resources.assets
    val inputStream: InputStream = assets.open(path)
    return readJsonFromInputStream(inputStream)
}

private fun readJsonFromInputStream(inputStream: InputStream): UserCredentials {
    val jsonString = inputStream.readBytes().toString(Charsets.UTF_8)
    return Gson().fromJson(jsonString, UserCredentials::class.java)
}

fun pressSystemNavigationBackButton(){
    UiDevice.getInstance(InstrumentationRegistry.getInstrumentation()).pressBack()
}


