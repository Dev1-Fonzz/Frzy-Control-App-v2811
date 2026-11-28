package com.frzy.control.streaming

import android.content.Context
import android.graphics.ImageFormat
import android.media.Image
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.view.Surface
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ScreenCaptureEngine(
    private val context: Context,
    private val mediaProjection: MediaProjection,
    private val displayWidth: Int,
    private val displayHeight: Int,
    private val onFrameAvailable: (ByteArray) -> Unit
) {
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    private var isCapturing = false
    private val imageReader = ImageReader.newInstance(displayWidth, displayHeight, ImageFormat.RGB_565, 2)
    
    fun startCapture() {
        isCapturing = true
        imageReader.setOnImageAvailableListener({ reader ->
            val image = reader.acquireLatestImage() ?: return@setOnImageAvailableListener
            val planes = image.planes
            val buffer = planes[0].buffer
            val pixelStride = planes[0].pixelStride
            val rowPadding = planes[0].rowPadding
            val bitmap = ByteArray(buffer.remaining())
            buffer.get(bitmap)
            onFrameAvailable(bitmap)
            image.close()
        }, null)
        
        scope.launch {
            val surface = Surface(imageReader.surface)
            mediaProjection.createVirtualDisplay(
                "screen_mirror",
                displayWidth,
                displayHeight,
                1,
                android.view.Display.DEFAULT_DISPLAY,
                surface,
                null,
                null
            )
        }
    }
    
    fun stopCapture() {
        isCapturing = false
        imageReader.close()
    }
}
