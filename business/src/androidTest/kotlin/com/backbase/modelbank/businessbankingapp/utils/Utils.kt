package com.backbase.modelbank.businessbankingapp.utils

import android.content.Context
import com.backbase.modelbank.businessbankingapp.tests.common.UserCredentials
import com.google.gson.Gson
import java.io.InputStream

fun getUserContent(context: Context, path: String): List<UserCredentials> {
    val inputStream: InputStream = context.assets.open(path)
    return readJsonFromInputStream(inputStream)
}

private fun readJsonFromInputStream(inputStream: InputStream): List<UserCredentials> {
    val jsonString = inputStream.readBytes().toString(Charsets.UTF_8)
    return Gson().fromJson(jsonString, Array<UserCredentials>::class.java).toList()
}




