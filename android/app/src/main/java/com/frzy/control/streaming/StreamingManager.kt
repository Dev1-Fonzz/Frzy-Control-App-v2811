package com.frzy.control.streaming

import android.content.Context
import android.media.projection.MediaProjection

class StreamingManager(private val context: Context, private val projection: MediaProjection?) {
    fun startScreenCapture(onFrame: (ByteArray) -> Unit) {
        // Capture screen frames
    }
    
    fun stopCapture() {
        projection?.stop()
    }
}
