package com.frzy.control.domain

import kotlinx.serialization.Serializable

@Serializable
data class RemoteCommand(
    val id: String,
    val action: String,
    val payload: String? = null,
    val idempotencyKey: String,
    val timestamp: Long
)
