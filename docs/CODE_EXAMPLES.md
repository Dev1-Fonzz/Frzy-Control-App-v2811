# Code Examples

## Using Session Manager
```kotlin
val sessionManager = SessionManager(context)
sessionManager.saveSession(Session(userId, email, token, refreshToken, expiresAt))
if (sessionManager.isSessionValid()) {
    val session = sessionManager.getSession()
}
```

## Using Statistics Tracker
```kotlin
val tracker = StatisticsTracker()
tracker.recordCommandExecution(success = true, latencyMs = 150)
tracker.recordSync(durationMs = 1000)
val successRate = tracker.getSuccessRate()
```

## Using Command Queue
```kotlin
val queueManager = CommandQueueManager(database)
queueManager.queueCommand(id, "lock", null)
queueManager.markExecuted(id)
queueManager.retryFailed()
```

## Using Permissions Manager
```kotlin
val permManager = PermissionsManager(context)
if (permManager.hasAllPermissions(permManager.getCriticalPermissions().toList())) {
    // All permissions granted
}
```
