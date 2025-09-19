/*
* Created by Backbase R&D B.V. on 10/07/2024.
*/
package com.backbase.android.app.user

import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.business.journey.common.user.UserRepository
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Provides the dependency injection module for the User feature.
 *
 * This module defines the implementation of the [UserRepository] as singleton,
 * providing it with the necessary dependencies like `SecureStorage` and a `CoroutineScope`.
 */
fun userModule(): Module = module {
    factory<UserRepository> {
        UserRepositoryImpl(
            secureStorage = get(),
            coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER)
        )
    }
}
