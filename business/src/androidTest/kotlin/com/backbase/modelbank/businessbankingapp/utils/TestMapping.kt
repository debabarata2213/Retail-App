package com.backbase.modelbank.businessbankingapp.utils

@Target(AnnotationTarget.FUNCTION, AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class TestMapping(
    val feature: String,
    val journey: String,
    val subfeature: String
)
