package com.backbase.modelbank.retailbankingapp.utils

import org.junit.rules.TestWatcher
import org.junit.runner.Description

class TestMappingRule : TestWatcher() {
    override fun starting(description: Description) {
        val mapping = description.getAnnotation(TestMapping::class.java)
            ?: description.testClass.getAnnotation(TestMapping::class.java)
        mapping?.let {

        }
    }
}