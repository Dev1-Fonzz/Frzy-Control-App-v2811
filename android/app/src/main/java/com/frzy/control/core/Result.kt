package com.frzy.control.core

sealed class AppResult<T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error<T>(val exception: Exception) : AppResult<T>()
    class Loading<T> : AppResult<T>()
}

suspend inline fun <T> safeCall(block: suspend () -> T): AppResult<T> {
    return try {
        AppResult.Success(block())
    } catch (e: Exception) {
        AppResult.Error(e)
    }
}
