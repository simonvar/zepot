package dev.zepot.core.model

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class ShareLink(
    val id: String,
    val buildId: String,
    val token: String,
    val pinHash: String? = null,
    val expiresAt: Instant? = null,
)
