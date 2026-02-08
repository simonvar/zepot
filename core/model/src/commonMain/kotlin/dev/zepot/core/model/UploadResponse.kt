package dev.zepot.core.model

import kotlinx.serialization.Serializable

@Serializable
data class UploadResponse(
    val app: App,
    val build: Build,
    val branch: Branch,
)
