package dev.zepot.core.api

import dev.zepot.core.model.App
import dev.zepot.core.model.Build
import dev.zepot.core.model.Channel
import dev.zepot.core.model.UploadResponse

interface ZepotApi {
    suspend fun listApps(): List<App>

    suspend fun getApp(id: String): App

    suspend fun listBuilds(
        appId: String,
        channelId: String? = null,
    ): List<Build>

    suspend fun listChannels(appId: String): List<Channel>

    suspend fun uploadBuild(
        fileName: String,
        fileBytes: ByteArray,
        branch: String,
    ): UploadResponse
}
