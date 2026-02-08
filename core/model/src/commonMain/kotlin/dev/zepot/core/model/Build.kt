package dev.zepot.core.model

import dev.zepot.core.model.enums.BuildStatus
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class Build(
    val id: String,
    val appId: String,
    val branchId: String,
    val versionName: String,
    val versionCode: Long,
    val status: BuildStatus,
    val fileName: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val minSdk: Int? = null,
    val targetSdk: Int? = null,
    val createdAt: Instant,
)
