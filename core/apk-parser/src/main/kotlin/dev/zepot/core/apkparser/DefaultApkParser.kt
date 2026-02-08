package dev.zepot.core.apkparser

import com.android.tools.build.bundletool.model.AppBundle
import net.dongliu.apk.parser.ApkFile
import java.util.zip.ZipFile

class DefaultApkParser : ApkParser {

    override fun parseMetadata(filePath: String): ApkMetadata {
        return when {
            filePath.endsWith(".apk", ignoreCase = true) -> parseApk(filePath)
            filePath.endsWith(".aab", ignoreCase = true) -> parseAab(filePath)
            else -> throw IllegalArgumentException("Unsupported file format: $filePath. Only .apk and .aab are supported.")
        }
    }

    private fun parseApk(filePath: String): ApkMetadata {
        ApkFile(filePath).use { apkFile ->
            val meta = apkFile.apkMeta
            return ApkMetadata(
                packageName = meta.packageName,
                versionName = meta.versionName ?: "",
                versionCode = meta.versionCode,
                minSdk = meta.minSdkVersion?.toIntOrNull() ?: 0,
                targetSdk = meta.targetSdkVersion?.toIntOrNull() ?: 0,
            )
        }
    }

    private fun parseAab(filePath: String): ApkMetadata {
        ZipFile(filePath).use { zipFile ->
            val bundle = AppBundle.buildFromZip(zipFile)
            val manifest = bundle.baseModule.androidManifest

            return ApkMetadata(
                packageName = manifest.packageName,
                versionName = manifest.versionName.orElse(""),
                versionCode = manifest.versionCode.orElse(0).toLong(),
                minSdk = manifest.minSdkVersion.orElse(0),
                targetSdk = manifest.targetSdkVersion.orElse(0),
            )
        }
    }
}
