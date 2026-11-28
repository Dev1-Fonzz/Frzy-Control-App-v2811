package com.frzy.control

import org.junit.Test
import org.junit.Assert.*
import com.frzy.control.util.FormatUtils
import com.frzy.control.util.MathUtils

class UtilsTest {
    @Test fun testFormatBytes() {
        assertEquals("1.0 KB", FormatUtils.formatBytes(1024))
        assertEquals("1.0 MB", FormatUtils.formatBytes(1024 * 1024))
    }
    
    @Test fun testFormatDuration() {
        assertEquals("1.0 s", FormatUtils.formatDuration(1000))
    }
}
