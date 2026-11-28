package com.frzy.control.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator

class SecurityManager(private val context: Context) {
    private val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
    
    fun generateKeyPair(): String {
        val keyGen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        val spec = KeyGenParameterSpec.Builder("frzy_key", KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .build()
        keyGen.init(spec)
        return keyGen.generateKey().encoded.joinToString("") { "%02x".format(it) }
    }
    
    fun encryptData(data: String): String {
        val key = keyStore.getKey("frzy_key", null)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val encryptedData = cipher.doFinal(data.toByteArray())
        val iv = cipher.iv
        return android.util.Base64.encodeToString(iv + encryptedData, android.util.Base64.NO_WRAP)
    }
    
    fun decryptData(encryptedData: String): String {
        val key = keyStore.getKey("frzy_key", null)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val decoded = android.util.Base64.decode(encryptedData, android.util.Base64.NO_WRAP)
        val iv = decoded.sliceArray(0 until 12)
        cipher.init(Cipher.DECRYPT_MODE, key, javax.crypto.spec.GCMParameterSpec(128, iv))
        return String(cipher.doFinal(decoded.sliceArray(12 until decoded.size)))
    }
}
