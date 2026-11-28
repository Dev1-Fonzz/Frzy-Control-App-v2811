package com.frzy.control

import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.Assert.*
import com.frzy.control.sync.ConflictResolver

class SyncTest {
    @Test
    fun testLastWriteWinsResolution() {
        val resolver = ConflictResolver()
        val conflict = com.frzy.control.sync.SyncConflict(
            id = "test",
            localVersion = 2,
            remoteVersion = 1,
            localData = "local",
            remoteData = "remote"
        )
        val result = resolver.resolveLastWriteWins(conflict)
        assertEquals("local", result)
    }
}
