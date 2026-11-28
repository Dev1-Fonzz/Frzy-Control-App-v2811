package com.frzy.control

import org.junit.Test
import org.junit.Assert.*
import com.frzy.control.security.SecurityManager

class SecurityTest : TestBase() {
    @Test
    fun testKeyGeneration() {
        val secMgr = SecurityManager(context)
        val key = secMgr.generateKeyPair()
        assertNotNull(key)
        assertTrue(key.isNotEmpty())
    }
    
    @Test
    fun testEncryptDecrypt() {
        val secMgr = SecurityManager(context)
        val original = "test_data"
        val encrypted = secMgr.encryptData(original)
        assertNotEquals(original, encrypted)
        val decrypted = secMgr.decryptData(encrypted)
        assertEquals(original, decrypted)
    }
}
