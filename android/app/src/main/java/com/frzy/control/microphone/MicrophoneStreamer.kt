package com.frzy.control.microphone

import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.BufferedOutputStream
import java.io.OutputStream

class MicrophoneStreamer(private val outputStream: OutputStream) {
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    private var isStreaming = false
    private val SAMPLE_RATE = 44100
    private val CHANNEL_CONFIG = AudioFormat.CHANNEL_IN_MONO
    private val AUDIO_FORMAT = AudioFormat.ENCODING_PCM_16BIT
    
    fun startStreaming() {
        isStreaming = true
        scope.launch {
            val bufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, CHANNEL_CONFIG, AUDIO_FORMAT)
            val audioRecord = AudioRecord(
                MediaRecorder.AudioSource.MIC,
                SAMPLE_RATE,
                CHANNEL_CONFIG,
                AUDIO_FORMAT,
                bufferSize
            )
            
            audioRecord.startRecording()
            val buffer = ByteArray(bufferSize)
            val output = BufferedOutputStream(outputStream)
            
            while (isStreaming && isActive) {
                val read = audioRecord.read(buffer, 0, bufferSize)
                if (read > 0) {
                    output.write(buffer, 0, read)
                    output.flush()
                }
            }
            
            audioRecord.stop()
            audioRecord.release()
            output.close()
        }
    }
    
    fun stopStreaming() {
        isStreaming = false
    }
}
