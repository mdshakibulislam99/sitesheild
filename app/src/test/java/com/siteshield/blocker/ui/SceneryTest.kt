package com.siteshield.blocker.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class SceneryTest {
    @Test fun everyLocalHourHasTheExpectedScene() {
        val expected = List(6) { Scene.Night } + List(6) { Scene.Morning } +
            List(5) { Scene.Afternoon } + List(3) { Scene.Evening } + List(4) { Scene.Night }
        assertEquals(expected, (0..23).map(::sceneAt))
    }
}
