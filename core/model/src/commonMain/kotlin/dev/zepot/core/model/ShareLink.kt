package dev.zepot.core.model

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class ShareLink(
    val id: String,
    val buildId: String,
    val token: String,
    val pinHash: String? = null,
    val expiresAt: Instant? = null,
)
