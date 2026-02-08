package dev.zepot.core.model

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class ApiKey(
    val id: String,
    val name: String,
    val keyPrefix: String,
    val createdAt: Instant,
    val lastUsedAt: Instant? = null,
)
