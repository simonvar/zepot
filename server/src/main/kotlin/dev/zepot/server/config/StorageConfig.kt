package dev.zepot.server.config

import java.io.File

object StorageConfig {

    val storageRoot: File
        get() {
            val path = System.getenv("ZEPOT_STORAGE_PATH") ?: "./data/storage"
            return File(path)
        }

    fun buildFilePath(
        packageName: String,
        branch: String,
        versionCode: Long,
        versionName: String,
        fileName: String,
    ): File {
        val safeBranch = branch.replace("/", "_").replace("\\", "_")
        return File(storageRoot, "$packageName/$safeBranch/$versionCode-$versionName/$fileName")
    }
}
