package dev.zepot.core.model.enums

import kotlinx.serialization.Serializable

@Serializable
enum class BuildStatus {
    UPLOADING,
    PROCESSING,
    READY,
    FAILED,
}
