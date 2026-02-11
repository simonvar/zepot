package dev.zepot.core.api

import dev.zepot.core.model.App
import dev.zepot.core.model.Build
import dev.zepot.core.model.Channel
import dev.zepot.core.model.UploadResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonPrimitive

class ZepotApiClient(
    private val httpClient: HttpClient,
    private val baseUrl: String,
) : ZepotApi {
    override suspend fun listApps(): List<App> = httpClient.get("$baseUrl/api/v1/apps").body()

    override suspend fun getApp(id: String): App = httpClient.get("$baseUrl/api/v1/apps/$id").body()

    override suspend fun listBuilds(
        appId: String,
        channelId: String?,
    ): List<Build> =
        httpClient
            .get("$baseUrl/api/v1/apps/$appId/builds") {
                if (channelId != null) parameter("channelId", channelId)
            }.body()

    override suspend fun listChannels(appId: String): List<Channel> =
        httpClient.get("$baseUrl/api/v1/apps/$appId/channels").body()

    override suspend fun uploadBuild(
        fileName: String,
        fileBytes: ByteArray,
        branch: String,
    ): UploadResponse {
        val response =
            httpClient.submitFormWithBinaryData(
                url = "$baseUrl/api/v1/builds/upload",
                formData =
                    formData {
                        append("branch", branch)
                        append(
                            "file",
                            fileBytes,
                            Headers.build {
                                append(HttpHeaders.ContentDisposition, "filename=\"$fileName\"")
                                append(HttpHeaders.ContentType, ContentType.Application.OctetStream.toString())
                            },
                        )
                    },
            )
        if (!response.status.isSuccess()) {
            val body = response.bodyAsText()
            val errorMessage =
                try {
                    Json.decodeFromString<JsonObject>(body)["error"]?.jsonPrimitive?.content
                } catch (_: Exception) {
                    null
                } ?: body
            throw RuntimeException("Server error (${response.status}): $errorMessage")
        }
        return response.body()
    }
}
