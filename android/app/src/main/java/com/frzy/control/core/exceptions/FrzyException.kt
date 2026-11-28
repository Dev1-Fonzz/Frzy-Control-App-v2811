package com.frzy.control.core.exceptions

sealed class FrzyException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class NetworkException(msg: String) : FrzyException(msg)
    class TimeoutException(msg: String) : FrzyException(msg)
    class AuthenticationException(msg: String) : FrzyException(msg)
    class PermissionDeniedException(msg: String) : FrzyException(msg)
    class DeviceOfflineException(msg: String) : FrzyException(msg)
    class EncryptionException(msg: String) : FrzyException(msg)
    class DatabaseException(msg: String) : FrzyException(msg)
    class SyncException(msg: String) : FrzyException(msg)
    class RateLimitException(retryAfterMs: Long) : FrzyException("Rate limited, retry after $retryAfterMs ms")
    class VersionMismatchException(msg: String) : FrzyException(msg)
    class InvalidPayloadException(msg: String) : FrzyException(msg)
}
