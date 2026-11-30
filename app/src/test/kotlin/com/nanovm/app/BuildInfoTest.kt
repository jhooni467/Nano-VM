package com.nanovm.app

import org.junit.Assert.assertEquals
import org.junit.Test

class BuildInfoTest {
    @Test
    fun buildLabel_combinesVersionAndCommit() {
        assertEquals("v0.0.1-e0 · abc1234", buildLabel("0.0.1-e0", "abc1234"))
    }

    @Test
    fun buildLabel_marksLocalBuilds() {
        assertEquals("v1.0.0 · local", buildLabel("1.0.0", "local"))
    }
}
