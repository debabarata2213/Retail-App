/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.android.app

import com.backbase.android.Backbase
import com.backbase.android.app.auth.CompositeSessionListener
import com.backbase.android.app.menu.topbar.TopHeaderViewModel
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.clients.common.MoshiResponseBodyParser
import com.backbase.android.clients.common.ResponseBodyParser
import com.backbase.android.clients.common.bigDecimalAdapter
import com.backbase.android.clients.common.base64Adapter
import com.backbase.android.clients.common.bigDecimalAdapter
import com.backbase.android.clients.common.dateAdapter
import com.backbase.android.clients.common.uuidAdapter
import com.backbase.android.dbs.DBSDataProvider
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.retail.journey.SessionEmitter
import com.squareup.moshi.FromJson
import com.squareup.moshi.Moshi
import com.squareup.moshi.ToJson
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.Module
import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.StringQualifier
import org.koin.core.scope.Scope
import org.koin.dsl.module
import java.net.URI
import java.time.OffsetDateTime

/**
 *  The Koin [Qualifier] used to denote the API root for the application.
 * This qualifier helps in identifying and retrieving the API root string from the Koin dependency graph.
 */
@get:JvmName("getCommonApiRootQualifier")
val COMMON_API_ROOT_QUALIFIER: Qualifier = StringQualifier("Application API root")

/**
 * Retrieves the API root string from the Koin scope.
 * This function uses the `COMMON_API_ROOT_QUALIFIER` to fetch the API root string
 * that was previously defined in the Koin module.
 *
 * @return The API root string for the application.
 */
fun Scope.apiRoot() = get<String>(COMMON_API_ROOT_QUALIFIER)

/**
 *  The Koin [Qualifier] used to denote the [CoroutineScope] that works in the main thread.
 */
@get:JvmName("getCommonMainCoroutineScopeQualifier")
val COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER: Qualifier =
    StringQualifier("COMMON_MAIN_COROUTINE_SCOPE")

/**
 * Provides the Koin module for the core application dependencies.
 *
 * This module defines essential components and configurations used throughout the app,
 * including:
 * - [Backbase] instance as a singleton.
 * - API root string qualified with `COMMON_API_ROOT_QUALIFIER`.
 * - [DBSDataProvider] for data access.
 * - [AuthClient] for authentication.
 * - [SessionEmitter] for session tracking.
 * - A configured [Moshi] instance for JSON serialization/deserialization, including a workaround for non-standard date formats.
 * - [ResponseBodyParser] for handling API responses.
 */
fun appModule(): Module = module {
    single {
        Backbase.requireInstance()
    }

    single(qualifier = COMMON_API_ROOT_QUALIFIER) {
        Backbase.requireInstance().configuration.experienceConfiguration.apiRoot
    }

    single<DBSDataProvider> {
        NetworkDBSDataProvider(get())
    }

    factory<AuthClient> {
        Backbase.requireInstance().authClient
    }

    single<SessionEmitter> {
        CompositeSessionListener
    }

    single<TopHeaderViewModel> {
        TopHeaderViewModel(
            userRepository = get(),
            storage = get(),
            workspaceUpdater = get(),
        )
    }

    single {
        Moshi.Builder()
            .add(base64Adapter)
            .add(dateAdapter)
            .add(uuidAdapter)
            .add(bigDecimalAdapter)
            .add(KotlinJsonAdapterFactory())
            .add(
                /**
                 * Some dates come in a format that is not an ISO standard from the backend. That format describes
                 * timezones as [+-]HHmm$.
                 *
                 * This workaround converts the string's timezone to [+-]HH:mm$. When the backend fixes this issue,
                 * the current workaround will not break the app, though it's advisable to remove it.
                 *
                 * The bug this code works around is known to be present only in the following spec: message-client-api-v4.0.7.yaml
                 */
                object {
                    @FromJson
                    fun fromJson(string: String) =
                        OffsetDateTime.parse(
                            string.replace(
                                Regex("(?<=[+-])(\\d{2})(\\d{2})$"),
                                "$1:$2"
                            )
                        )

                    @ToJson
                    fun toJson(value: OffsetDateTime) = value.toString()
                }
            )
            .add(
                object {
                    @FromJson
                    fun fromJson(string: String) = URI.create(string)

                    @ToJson
                    fun toJson(value: URI) = value.toString()
                }
            )
            .build()
    }

    factory<ResponseBodyParser> { MoshiResponseBodyParser(get()) }

    factory(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER) {
        CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    }
}
