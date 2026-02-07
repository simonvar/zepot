package dev.zepot.core.model

import dev.zepot.core.model.enums.BuildStatus
import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class Build(
    val id: String,
    val appId: String,
    val channelId: String,
    val versionName: String,
    val versionCode: Long,
    val status: BuildStatus,
    val fileSizeBytes: Long,
    val createdAt: Instant,
)
