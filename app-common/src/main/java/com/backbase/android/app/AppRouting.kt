/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.android.app

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController

/**
 * This interface defines methods for managing the root [NavController] of the application,
 * including binding, unbinding, and retrieving it. It also provides a way to access the
 * [Intent] associated with the current [Activity] context.
 */
interface AppRouting {

    /**
     * Binds the root [NavController] of the app to the router.
     *
     * @param navController The root [NavController] to bind.
     */
    fun bind(navController: NavController)

    /**
     * Unbinds the root [NavController] from the router.
     *
     * A simple implementation might set the reference to the [NavController] to null.
     */
    fun unbind()

    /**
     * Gets the root [NavController] of the app that is currently bound to the router.
     *
     * @return The bound root [NavController], or null if no [NavController] is bound.
     */
    fun getNavController(): NavController

    /**
     * Gets the single root [AppCompatActivity] of the app that is currently bound to the router.
     *
     * @return the [AppCompatActivity] of the current if available; otherwise, returns `null`.
     */
    fun getAppCompatActivity(): AppCompatActivity?

    /**
     * Retrieves the [Intent] associated with the current [Activity] context.
     *
     * This function traverses through the context hierarchy starting from the
     * `navController`'s context to locate the first [Activity] instance and
     * returns its associated [Intent].
     *
     * @return the [Intent] of the current [Activity] if available; otherwise, returns `null`.
     */
    fun getIntent(): Intent? = null

    /**
     * Registers an `ActivityResultLauncher` to handle the result for an activity that will be started.
     * This function associates a specific request code with the provided launcher, allowing the result
     * of the launched activity to be processed when it returns a result.
     *
     * This registration is necessary to handle responses from activities started for a result and
     * decouples the result handling from the intent triggering the activity. The provided launcher
     * should be tied to an `ActivityResultContract` that specifies how the result is delivered.
     *
     * @param requestCode The unique request code that identifies the result. This code is used to
     *                    distinguish between multiple requests initiated from this app.
     * @param launcher The `ActivityResultLauncher` that will be invoked when the result is received.
     *                 This launcher is typically registered via `registerForActivityResult`.
     *
     * @see ActivityResultLauncher
     * @see ActivityResultContracts
     */
    fun registerActivityResultLauncher(requestCode: Int, launcher: ActivityResultLauncher<Intent>)

    /**
     * Launches an activity for a result, triggering the provided intent and linking it to the specified
     * request code. This allows you to start an activity and expect a result to be returned in a
     * callback, which will be handled by the previously registered `ActivityResultLauncher`.
     *
     * The `requestCode` ensures that the response can be uniquely identified among multiple potential
     * requests. The intent defines the activity that will be launched and any relevant data to pass
     * along.
     *
     * This method is used to initiate a task that requires feedback from another activity, such as
     * receiving user input or obtaining permission.
     *
     * @param requestCode The unique request code that corresponds to the activity result request.
     *                    Must match the code used during registration of the result launcher.
     * @param intent The `Intent` to launch the target activity. This intent encapsulates the target
     *               activity and any associated extras or flags necessary for the activity launch.
     *
     * @see ActivityResultLauncher
     * @see Intent
     */
    fun launchActivityForResult(requestCode: Int, intent: Intent)


    companion object {
        /**
         * Generates a name for a router based on its class name and a given identifier.
         *
         * @param router The identifier for the router.
         * @return A name for the router.
         */
        fun getRouterName(router: String) = "${AppRouting::class.java.simpleName}_$router"
    }
}
