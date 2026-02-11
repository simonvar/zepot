package dev.zepot.server.routes

import dev.zepot.core.apkparser.ApkParser
import dev.zepot.core.model.*
import dev.zepot.core.model.enums.BuildStatus
import dev.zepot.server.config.StorageConfig
import io.ktor.http.*
import io.ktor.http.content.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.utils.io.*
import java.io.File
import java.util.*

@Suppress("TooGenericExceptionCaught")
fun Route.uploadRoutes(apkParser: ApkParser) {
    post("/api/v1/builds/upload") {
        var fileName: String? = null
        var fileBytes: ByteArray? = null
        var branch: String? = null

        val multipart = call.receiveMultipart(formFieldLimit = 200000000)
        multipart.forEachPart { part ->
            when (part) {
                is PartData.FileItem -> {
                    if (part.name == "file") {
                        fileName = part.originalFileName
                        fileBytes = part.provider().toByteArray()
                    }
                }
                is PartData.FormItem -> {
                    if (part.name == "branch") {
                        branch = part.value
                    }
                }
                else -> {}
            }
            part.dispose()
        }

        if (fileName == null || fileBytes == null) {
            call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Missing file part"))
            return@post
        }
        if (branch.isNullOrBlank()) {
            call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Missing branch part"))
            return@post
        }

        val ext = fileName!!.substringAfterLast('.', "").lowercase()
        if (ext != "apk" && ext != "aab") {
            call.respond(
                HttpStatusCode.BadRequest,
                mapOf(
                    "error" to "Unsupported file extension: .$ext. Only .apk and .aab are supported.",
                ),
            )
            return@post
        }

        // Save to temp file for parsing
        val tempDir = File(System.getProperty("java.io.tmpdir"), "zepot-upload")
        tempDir.mkdirs()
        val tempFile = File(tempDir, "${UUID.randomUUID()}_$fileName")
        try {
            tempFile.writeBytes(fileBytes)

            // Parse metadata
            val metadata =
                try {
                    apkParser.parseMetadata(tempFile.absolutePath)
                } catch (e: Exception) {
                    call.respond(
                        HttpStatusCode.UnprocessableEntity,
                        mapOf(
                            "error" to "Failed to parse $ext file: ${e.message}",
                        ),
                    )
                    return@post
                }

            // Move to final storage location
            val targetFile =
                StorageConfig.buildFilePath(
                    packageName = metadata.packageName,
                    branch = branch,
                    versionCode = metadata.versionCode,
                    versionName = metadata.versionName,
                    fileName = fileName!!,
                )
            targetFile.parentFile.mkdirs()
            tempFile.copyTo(targetFile, overwrite = true)
            tempFile.delete()

            val now =
                kotlin.time.Clock.System
                    .now()
            val appId = UUID.randomUUID().toString()
            val branchId = UUID.randomUUID().toString()
            val buildId = UUID.randomUUID().toString()

            val response =
                UploadResponse(
                    app =
                        App(
                            id = appId,
                            name = metadata.packageName.substringAfterLast('.'),
                            packageName = metadata.packageName,
                            createdAt = now,
                        ),
                    build =
                        Build(
                            id = buildId,
                            appId = appId,
                            branchId = branchId,
                            versionName = metadata.versionName,
                            versionCode = metadata.versionCode,
                            status = BuildStatus.READY,
                            fileName = fileName!!,
                            filePath = targetFile.relativeTo(StorageConfig.storageRoot).path,
                            fileSizeBytes = targetFile.length(),
                            minSdk = metadata.minSdk,
                            targetSdk = metadata.targetSdk,
                            createdAt = now,
                        ),
                    branch =
                        Branch(
                            id = branchId,
                            appId = appId,
                            name = branch,
                            createdAt = now,
                        ),
                )

            call.respond(HttpStatusCode.Created, response)
        } catch (e: Exception) {
            tempFile.delete()
            if (!call.response.isCommitted) {
                call.respond(HttpStatusCode.InternalServerError, mapOf("error" to "I/O error: ${e.message}"))
            }
        }
    }
}
