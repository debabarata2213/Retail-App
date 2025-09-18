package com.backbase.android.app.apprating

import org.junit.Test
import kotlin.test.assertEquals

class UtilsTest {

    @Test
    fun `test monthsToMilliseconds`() {
        val months = 2
        val expectedMilliseconds = 2 * 30 * 24 * 60 * 60 * 1000L // 5,184,000,000

        val result = monthsToMilliseconds(months)

        assertEquals(expectedMilliseconds, result)
    }

    @Test
    fun `test monthsToMilliseconds with zero`() {
        val result = monthsToMilliseconds(0)
        assertEquals(0, result)
    }

}