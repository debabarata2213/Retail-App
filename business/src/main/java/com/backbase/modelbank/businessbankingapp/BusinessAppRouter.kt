/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.businessbankingapp

import android.app.Activity
import android.content.ContextWrapper
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting

internal class BusinessAppRouter : AppRouting {

    private var navController: NavController? = null

    private var activityResultLaunchers: MutableMap<Int, ActivityResultLauncher<Intent>> =
        mutableMapOf()

    override fun bind(navController: NavController) {
        this.navController = navController
    }

    override fun unbind() {
        navController = null
    }

    override fun getNavController(): NavController {
        return requireNotNull(navController) {
            "NavController is not bound to the router"
        }
    }

    override fun getAppCompatActivity(): AppCompatActivity? {
        return generateSequence(navController?.context) {
            if (it is ContextWrapper) {
                it.baseContext
            } else null
        }.firstOrNull { it is AppCompatActivity } as AppCompatActivity?
    }

    override fun getIntent(): Intent? {
        val activity = generateSequence(navController?.context) {
            if (it is ContextWrapper) {
                it.baseContext
            } else null
        }.firstOrNull { it is Activity } as Activity?
        return activity?.intent
    }

    override fun registerActivityResultLauncher(
        requestCode: Int,
        launcher: ActivityResultLauncher<Intent>
    ) {
        activityResultLaunchers[requestCode] = launcher
    }

    override fun launchActivityForResult(requestCode: Int, intent: Intent) {
        activityResultLaunchers[requestCode]?.launch(intent)
    }
}
