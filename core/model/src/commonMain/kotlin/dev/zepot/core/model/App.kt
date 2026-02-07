package dev.zepot.core.model

import dev.zepot.core.model.enums.Platform
import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class App(
    val id: String,
    val name: String,
    val packageName: String,
    val platform: Platform,
    val createdAt: Instant,
)
