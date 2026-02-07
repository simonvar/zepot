package dev.zepot.core.model

import kotlinx.serialization.Serializable

@Serializable
data class Channel(
    val id: String,
    val appId: String,
    val name: String,
    val isDefault: Boolean = false,
)
