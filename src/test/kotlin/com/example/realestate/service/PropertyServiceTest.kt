package com.example.realestate.service

import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class PropertyServiceTest {
    @Test
    fun `basic math still works`() {
        assertTrue(2 + 2 == 4)
    }

    @Test
    fun `timing based test`() {
        val start = System.currentTimeMillis()
        Thread.sleep(40)
        val elapsed = System.currentTimeMillis() - start
        assertTrue(elapsed < 60, "Expected under 60ms, got $elapsed ms")
    }
}
