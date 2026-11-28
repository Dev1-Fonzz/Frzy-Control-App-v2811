package com.frzy.control.cache

import android.content.Context
import java.io.File
import java.util.concurrent.TimeUnit

class CacheManager(private val context: Context) {
    private val cacheDir = File(context.cacheDir, "frzy_cache")
    
    init { cacheDir.mkdirs() }
    
    fun put(key: String, data: String, ttlMinutes: Long = 60) {
        val file = File(cacheDir, key)
        val metaFile = File(cacheDir, "$key.meta")
        file.writeText(data)
        metaFile.writeText("${System.currentTimeMillis()},${ttlMinutes * 60000}")
    }
    
    fun get(key: String): String? {
        val file = File(cacheDir, key)
        val metaFile = File(cacheDir, "$key.meta")
        
        if (!file.exists() || !metaFile.exists()) return null
        
        val (createTime, ttlMs) = metaFile.readText().split(",").map { it.toLong() }
        if (System.currentTimeMillis() - createTime > ttlMs) {
            file.delete()
            metaFile.delete()
            return null
        }
        
        return file.readText()
    }
    
    fun clear() = cacheDir.deleteRecursively()
    
    fun clearExpired() {
        cacheDir.listFiles()?.forEach { file ->
            if (file.extension == "meta") {
                val (createTime, ttlMs) = file.readText().split(",").map { it.toLong() }
                if (System.currentTimeMillis() - createTime > ttlMs) {
                    file.delete()
                    File(cacheDir, file.nameWithoutExtension).delete()
                }
            }
        }
    }
}
