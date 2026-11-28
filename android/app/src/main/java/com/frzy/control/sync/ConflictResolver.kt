package com.frzy.control.sync

data class SyncConflict(
    val id: String,
    val localVersion: Long,
    val remoteVersion: Long,
    val localData: String,
    val remoteData: String
)

class ConflictResolver {
    // Last-write-wins strategy
    fun resolveLastWriteWins(conflict: SyncConflict): String {
        return if (conflict.localVersion > conflict.remoteVersion) {
            conflict.localData
        } else {
            conflict.remoteData
        }
    }
    
    // Custom merge for specific types
    fun resolveCustom(conflict: SyncConflict, mergeStrategy: (local: String, remote: String) -> String): String {
        return mergeStrategy(conflict.localData, conflict.remoteData)
    }
    
    // Three-way merge (needs base version)
    fun resolveThreeWayMerge(local: String, remote: String, base: String): String {
        // Complex merge logic
        return local
    }
}
