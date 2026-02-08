package dev.zepot.core.model

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class App(
    val id: String,
    val name: String,
    val packageName: String,
    val createdAt: Instant,
)
