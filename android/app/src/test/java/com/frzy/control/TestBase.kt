package com.frzy.control

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Before

open class TestBase {
    protected lateinit var context: Context
    
    @Before
    open fun setUp() {
        context = InstrumentationRegistry.getInstrumentation().targetContext
    }
}
