package dev.zepot.core.apkparser

interface ApkParser {
    fun parseMetadata(filePath: String): ApkMetadata
}

data class ApkMetadata(
    val packageName: String,
    val versionName: String,
    val versionCode: Long,
    val minSdk: Int,
    val targetSdk: Int,
)
