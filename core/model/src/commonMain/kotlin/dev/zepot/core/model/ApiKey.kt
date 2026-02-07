package dev.zepot.core.model

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class ApiKey(
    val id: String,
    val name: String,
    val keyPrefix: String,
    val createdAt: Instant,
    val lastUsedAt: Instant? = null,
)
