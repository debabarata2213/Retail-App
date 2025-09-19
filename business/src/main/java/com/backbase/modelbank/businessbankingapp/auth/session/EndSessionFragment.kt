/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.auth.session

import android.app.Dialog
import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.business.journey.common.state.Result
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.client.BBIdentityAuthClient
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.android.modules.SessionState
import com.backbase.android.utils.net.response.Response
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import kotlin.coroutines.suspendCoroutine

/**
 * Dialog fragment to end session [EndSessionFragment]
 *
 * @author Backbase R&D B.V on 2021-08-21
 */
internal class EndSessionFragment : DialogFragment() {

    private val bbAuthClient: BBIdentityAuthClient by inject()
    private val userRepository: UserRepository by inject()
    private val navigator: AppRouting by inject()

    /**
     * Text configurations for this dialog will be handled in ticket BBM-2836
     * https://backbase.atlassian.net/browse/BBM-2836
     */
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.bb_more_menu_item_title_logout)
            .setMessage(R.string.bb_more_menu_dialog_message)
            .setNegativeButton(R.string.bb_more_menu_dialog_button_cancel) { dialog, _ -> dialog.dismiss() }
            .setPositiveButton(R.string.bb_more_menu_dialog_button_logout) { _, _ ->
                lifecycleScope.launch { logoutUser() }
                val navController = navigator.getNavController()
                navController?.popBackStack(R.id.homeTabBusiness, inclusive = true)
                navController?.navigate(
                        R.id.action_global_authenticationJourney,
                        bundleOf(AuthenticationJourney.LAUNCH_ACTION_END_SESSION to true)
                    )
            }.show()
    }

    private suspend fun logoutUser(): Result<Unit, Response> =
        suspendCoroutine {
            bbAuthClient.endSession(null) { sessionState, _ ->
                when (sessionState) {
                    SessionState.VALID -> {
                        BBLogger.error("End session", "Session ending failed")
                    }

                    SessionState.NONE -> {
                        userRepository.clearUserInfo()
                        BBLogger.debug("End session", "Session ended successfully")
                    }
                }
            }
        }
}