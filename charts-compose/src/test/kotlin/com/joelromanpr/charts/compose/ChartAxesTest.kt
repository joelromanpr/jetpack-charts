package com.joelromanpr.charts.compose

import org.junit.Assert.assertEquals
import org.junit.Test

class ChartAxesTest {
    @Test fun kotlinDefaultConstructionMatchesDefaultAxes() {
        val axes = ChartAxes()
        // Each construction creates its own decimal formatter.
        val defaults = ChartAxes.Default
        assertEquals(defaults, axes.copy(
            xFormatter = defaults.xFormatter,
            yFormatter = defaults.yFormatter,
            rightYFormatter = defaults.rightYFormatter,
        ))
    }
}
