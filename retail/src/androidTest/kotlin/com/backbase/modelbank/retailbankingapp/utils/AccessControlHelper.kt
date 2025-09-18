package com.backbase.modelbank.retailbankingapp.utils

import android.content.Context
import com.backbase.android.Backbase
import com.backbase.android.client.gen2.accesscontrolclient3.api.UserContextApi
import com.backbase.android.client.gen2.accesscontrolclient3.api.UserContextApiParams
import com.backbase.android.client.gen2.accesscontrolclient3.model.ServiceAgreementPartialItem
import com.backbase.android.client.gen2.accesscontrolclient3.model.UserContextPost
import com.backbase.android.clients.common.MoshiResponseBodyParser
import com.backbase.android.clients.common.ResponseListener
import com.backbase.android.utils.net.NetworkConnectorBuilder
import com.backbase.android.utils.net.response.Response
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.net.URI
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class AccessControlHelper(context: Context) {

    private val baseUrl: String
        get() = Backbase.requireInstance().configuration.experienceConfiguration.apiRoot.trim('/')

    private val moshi by lazy { Moshi.Builder().build() }
    private val responseBodyParser by lazy { MoshiResponseBodyParser(moshi) }

    var serviceAgreementId: String? = null

    private val userContextApi = UserContextApi(
        context,
        moshi,
        responseBodyParser,
        URI("$baseUrl/access-control")
    )

    @Suppress("UNCHECKED_CAST")
    private val customHeaders: Map<String, String> =
        Backbase.requireInstance().configuration.custom["default-http-headers"] as Map<String, String>

    fun setUserContext(accessToken: String) {
        NetworkConnectorBuilder.Configurations.appendHeaders(
            mapOf(
                "Authorization" to "Bearer $accessToken",
                "X-REFERENCE-BAAS" to customHeaders["X-REFERENCE-BAAS"]
            )
        )

        val masterServiceAgreement = runBlocking {
            getMasterServiceAgreement()
        }

        masterServiceAgreement?.let {
            serviceAgreementId = it.id

            val postUserContextRequest = UserContextPost {
                serviceAgreementId = it.id
            }

            runBlocking {
                postUserContext(postUserContextRequest)
            }
        }

        NetworkConnectorBuilder.Configurations.removeHeaders(
            mapOf(
                "Authorization" to "Bearer $accessToken"
            )
        )
    }

    private suspend fun postUserContext(request: UserContextPost): Boolean =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val postUserContextCallParams = UserContextApiParams.PostUserContext {
                    userContextPost = request
                }
                val postUserContextCall = userContextApi.postUserContext(postUserContextCallParams)

                val listener = object : ResponseListener<Unit> {
                    override fun onSuccess(payload: Unit) {
                        continuation.resume(true)
                    }

                    override fun onError(errorResponse: Response) {
                        continuation.resume(false)
                    }
                }

                postUserContextCall.enqueue(listener)
            }
        }

    private suspend fun getMasterServiceAgreement(): ServiceAgreementPartialItem? =
        withContext(Dispatchers.IO) {
            suspendCoroutine { continuation ->
                val getServiceAgreementsCallParams = UserContextApiParams.GetUserContextServiceAgreements {}
                val getServiceAgreementsCall = userContextApi.getUserContextServiceAgreements(getServiceAgreementsCallParams)

                val listener = object : ResponseListener<List<ServiceAgreementPartialItem>> {
                    override fun onSuccess(payload: List<ServiceAgreementPartialItem>) {
                        val masterAgreement = payload.firstOrNull { it.isMaster }
                        continuation.resume(masterAgreement)
                    }

                    override fun onError(errorResponse: Response) {
                        continuation.resume(null)
                    }
                }

                getServiceAgreementsCall.enqueue(listener)
            }
        }

}