package dev.zepot.server.routes

import dev.zepot.core.apkparser.ApkParser
import dev.zepot.core.model.App
import dev.zepot.core.model.Branch
import dev.zepot.core.model.Build
import dev.zepot.core.model.UploadResponse
import dev.zepot.core.model.enums.BuildStatus
import dev.zepot.server.config.StorageConfig
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.PartData
import io.ktor.http.content.forEachPart
import io.ktor.server.request.receiveMultipart
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.utils.io.toByteArray
import java.io.File
import java.util.UUID
import kotlin.time.Clock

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
        runCatching {
            tempFile.writeBytes(fileBytes)

            // Parse metadata
            val metadata = runCatching { apkParser.parseMetadata(tempFile.absolutePath) }
                .onFailure {
                    call.respond(
                        status = HttpStatusCode.UnprocessableEntity,
                        message = mapOf("error" to "Failed to parse $ext file: ${it.message}"),
                    )
                }.getOrNull() ?: return@post

            // Move to final storage location
            val targetFile = StorageConfig.buildFilePath(
                packageName = metadata.packageName,
                branch = branch,
                versionCode = metadata.versionCode,
                versionName = metadata.versionName,
                fileName = fileName!!,
            )
            targetFile.parentFile.mkdirs()
            tempFile.copyTo(targetFile, overwrite = true)
            tempFile.delete()

            val now = Clock.System.now()
            val appId = UUID.randomUUID().toString()
            val branchId = UUID.randomUUID().toString()
            val buildId = UUID.randomUUID().toString()

            val response = UploadResponse(
                app = App(
                    id = appId,
                    name = metadata.packageName.substringAfterLast('.'),
                    packageName = metadata.packageName,
                    createdAt = now,
                ),
                build = Build(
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
                branch = Branch(
                    id = branchId,
                    appId = appId,
                    name = branch,
                    createdAt = now,
                ),
            )

            call.respond(HttpStatusCode.Created, response)
        }.onFailure {
            tempFile.delete()
            if (!call.response.isCommitted) {
                call.respond(
                    status = HttpStatusCode.InternalServerError,
                    message = mapOf("error" to "I/O error: ${it.message}"),
                )
            }
        }
    }
}
