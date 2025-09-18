package com.backbase.modelbank.retailbankingapp.utils

import android.content.Context
import com.backbase.android.Backbase
import com.backbase.android.clients.common.MoshiResponseBodyParser
import com.backbase.android.clients.common.RawResponseListener
import com.backbase.android.clients.common.ResponseListener
import com.backbase.android.clients.common.dateTimeAdapter
import com.backbase.android.clients.usermanagerapiv2.api.IdentityManagementApi
import com.backbase.android.clients.usermanagerapiv2.api.IdentityManagementApiParams
import com.backbase.android.clients.usermanagerapiv2.model.GetIdentities
import com.backbase.android.clients.usermanagerapiv2.model.GetIdentity
import com.backbase.android.clients.usermanagerapiv2.model.IdentityListedItem
import com.backbase.android.clients.usermanagerapiv2.model.UpdateIdentityRequest
import com.backbase.android.clients.usermanagerapiv2.model.UpdateIdentityStatusRequest
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.utils.net.NetworkConnectorBuilder
import com.backbase.android.utils.net.ServerRequestWorker
import com.backbase.android.utils.net.request.RequestListener
import com.backbase.android.utils.net.request.RequestMethods
import com.backbase.android.utils.net.response.Response
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URI
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

private val TAG = UserManagerHelper::class.simpleName ?: "UserManagerHelper"

class UserManagerHelper(context: Context) {

    enum class RequiredAction(val action: String) {
        UPDATE_PASSWORD("UPDATE_PASSWORD"),
        TERMS_AND_CONDITIONS("ACCEPT_TERMS_AND_CONDITIONS")
    }

    private val baseUrl: String
        get() = Backbase.requireInstance().configuration.experienceConfiguration.identityConfig.baseURL.trim('/')

    private val apiRoot: String
        get() = Backbase.requireInstance().configuration.experienceConfiguration.apiRoot.trim('/')

    private val moshi by lazy {
        Moshi.Builder()
            .add(dateTimeAdapter)
            .build()
    }
    private val responseBodyParser by lazy { MoshiResponseBodyParser(moshi) }
    private val accessControlHelper by lazy { AccessControlHelper(context) }

    private val identityManagementApi = IdentityManagementApi(
        context,
        moshi,
        responseBodyParser,
        URI("$apiRoot/user-manager")
    )

    @Suppress("UNCHECKED_CAST")
    private val customHeaders: Map<String, String> =
        Backbase.requireInstance().configuration.custom["default-http-headers"] as Map<String, String>
    
    fun setBruteForceLock(
        isUserLocked: Boolean,
        username: String,
        adminUsername: String,
        adminPassword: String
    ) {
        setupClient()

        val accessToken = runBlocking {
            getAccessToken(adminUsername, adminPassword)
        }

        accessToken?.let {
            accessControlHelper.setUserContext(it)

            setupHeaders(it)

            val userDetails = runBlocking {
                getUserDetails(username)
            }

            val userId = userDetails?.id ?: ""

            val updateStatusRequest = UpdateIdentityStatusRequest {
                enabled = !isUserLocked
                comment = "Automation"
            }

            runBlocking {
                syncUserStatus(updateStatusRequest, userId)
            }

            unsetHeaders(it)
        }
    }

    fun resetAllRequiredActions(
        username: String,
        adminUsername: String,
        adminPassword: String
    ) {
        setRequiredActions(
            emptyList(),
            username,
            adminUsername,
            adminPassword
        )
    }

    fun setRequiredActions(
        actions: List<RequiredAction>,
        username: String,
        adminUsername: String,
        adminPassword: String
    ) {

        setupClient()

        val accessToken = runBlocking {
            getAccessToken(adminUsername, adminPassword)
        }

        accessToken?.let {
            accessControlHelper.setUserContext(it)

            setupHeaders(it)

            val userDetails = runBlocking {
                getUserDetails(username)
            }

            val userId = userDetails?.id ?: ""

            val userIdentity = runBlocking {
                getUserIdentity(userId)
            }

            userIdentity?.let { details ->
                val updateIdentityRequest = UpdateIdentityRequest {
                    fullName = details.fullName
                    emailAddress = details.emailAddress
                    mobileNumber = details.mobileNumber
                    requiredActions = actions.map { it.action }
                    givenName = details.givenName
                    details.familyName
                    details.attributes
                    details.additions
                    details.username
                }

                runBlocking {
                    syncUserDetails(updateIdentityRequest, userId)
                }
            }

            unsetHeaders(it)
        }
    }

    private suspend fun getAccessToken(
        username: String,
        password: String
    ): String? = withContext(Dispatchers.IO) {
        suspendCoroutine { continuation ->
            val requestUrl = "$baseUrl/auth/realms/employee/protocol/openid-connect/token"

            val headers = mapOf(
                "Content-Type" to "application/x-www-form-urlencoded",
                "X-REFERENCE-BAAS" to customHeaders["X-REFERENCE-BAAS"]
            )
            val requestBody =
                "client_id=admin-cli&grant_type=password&username=$username&password=$password"

            val listener = RequestListener<Response> { response ->
                response.stringResponse?.let {
                    val json = JSONObject(it)
                    continuation.resume(json.getString("access_token"))
                } ?: continuation.resume(null)
            }

            val builder = NetworkConnectorBuilder(requestUrl)
                .addBody(requestBody)
                .addHeaders(headers)
                .addRequestMethod(RequestMethods.POST)

            ServerRequestWorker(
                builder.buildConnection(),
                listener
            ).start()
        }
    }

    private suspend fun getUserDetails(user: String): IdentityListedItem? =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val getIdentitiesCallParams = IdentityManagementApiParams.GetIdentities {
                    externalId = user
                }
                val getIdentitiesCall = identityManagementApi.getIdentities(getIdentitiesCallParams)

                val listener = object: ResponseListener<GetIdentities> {
                    override fun onSuccess(payload: GetIdentities) {
                        val userDetails = payload.identities[0]
                        continuation.resume(userDetails)
                    }

                    override fun onError(errorResponse: Response) {
                        continuation.resume(null)
                    }
                }

                getIdentitiesCall.enqueue(listener)
            }
        }

    private suspend fun getUserIdentity(targetUserId: String): GetIdentity? =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val getIdentityCallParams = IdentityManagementApiParams.GetIdentity {
                    internalId = targetUserId
                }

                val getIdentityCall = identityManagementApi.getIdentity(getIdentityCallParams)

                val listener = object : ResponseListener<GetIdentity> {
                    override fun onSuccess(payload: GetIdentity) {
                        continuation.resume(payload)
                    }

                    override fun onError(errorResponse: Response) {
                        continuation.resume(null)
                    }
                }

                getIdentityCall.enqueue(listener)
            }
        }

    private suspend fun syncUserDetails(
        request: UpdateIdentityRequest,
        userId: String
    ): Boolean =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val updateIdentityCallParams = IdentityManagementApiParams.UpdateIdentity {
                    internalId = userId
                    updateIdentityRequest = request
                }

                val updateIdentityCall = identityManagementApi.updateIdentity(updateIdentityCallParams)

                val listener = object : ResponseListener<Unit> {
                    override fun onSuccess(payload: Unit) {
                        continuation.resume(true)
                    }

                    override fun onError(errorResponse: Response) {
                        if (errorResponse.responseCode < 200 || errorResponse.responseCode >= 300) {
                            BBLogger.error(TAG, "Failed to sync user details: ${errorResponse.responseCode}")
                            continuation.resume(false)
                        } else {
                            BBLogger.error(TAG, "Failed to sync user details")
                            continuation.resume(false)
                        }
                    }
                }

                updateIdentityCall.enqueue(listener)
            }
        }

    private suspend fun syncUserStatus(
        request: UpdateIdentityStatusRequest,
        userId: String
    ): Boolean =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val updateIdentityStatusCallParams = IdentityManagementApiParams.UpdateIdentityStatus {
                    internalId = userId
                    updateIdentityStatusRequest = request
                }

                val updateIdentityStatusCall = identityManagementApi.updateIdentityStatus(updateIdentityStatusCallParams)

                val listener = object : RawResponseListener {
                    override fun onSuccess(response: Response) {
                        continuation.resume(response.responseCode == 204)
                    }

                    override fun onError(errorResponse: Response) {
                        if (errorResponse.responseCode < 200 || errorResponse.responseCode >= 300) {
                            BBLogger.error(TAG, "Failed to sync user status: ${errorResponse.responseCode}")
                            continuation.resume(false)
                        } else {
                            BBLogger.error(TAG, "Failed to sync user status")
                            continuation.resume(false)
                        }
                    }
                }

                updateIdentityStatusCall.enqueue(listener)
            }
        }

    private fun setupClient() {
        Backbase.requireInstance().registerClient(identityManagementApi)
    }

    private fun setupHeaders(accessToken: String) {
        NetworkConnectorBuilder.Configurations.appendHeaders(
            mapOf(
                "Authorization" to "Bearer $accessToken",
                "X-REFERENCE-BAAS" to customHeaders["X-REFERENCE-BAAS"],
                "X-User-Context" to accessControlHelper.serviceAgreementId
            )
        )
    }

    private fun unsetHeaders(accessToken: String) {
        NetworkConnectorBuilder.Configurations.removeHeaders(
            mapOf("Authorization" to "Bearer $accessToken")
        )
    }
}