package dev.zepot.core.apkparser

import com.android.tools.build.bundletool.model.AppBundle
import com.google.devrel.gmscore.tools.apk.arsc.BinaryResourceFile
import com.google.devrel.gmscore.tools.apk.arsc.XmlChunk
import com.google.devrel.gmscore.tools.apk.arsc.XmlStartElementChunk
import java.util.zip.ZipFile

class DefaultApkParser : ApkParser {
    override fun parseMetadata(filePath: String): ApkMetadata =
        when {
            filePath.endsWith(".apk", ignoreCase = true) -> parseApk(filePath)
            filePath.endsWith(".aab", ignoreCase = true) -> parseAab(filePath)
            else -> throw IllegalArgumentException(
                "Unsupported file format: $filePath. Only .apk and .aab are supported.",
            )
        }

    private fun parseApk(filePath: String): ApkMetadata {
        ZipFile(filePath).use { zipFile ->
            val entry =
                zipFile.getEntry("AndroidManifest.xml")
                    ?: throw IllegalStateException("AndroidManifest.xml not found in APK")
            val bytes = zipFile.getInputStream(entry).use { it.readAllBytes() }

            val binaryFile = BinaryResourceFile(bytes)
            val xmlChunk =
                binaryFile.chunks.filterIsInstance<XmlChunk>().firstOrNull()
                    ?: throw IllegalStateException("No XML chunk found in AndroidManifest.xml")

            var packageName = ""
            var versionName = ""
            var versionCode = 0L
            var minSdk = 0
            var targetSdk = 0

            for (chunk in xmlChunk.chunks.values) {
                if (chunk is XmlStartElementChunk) {
                    when (chunk.name) {
                        "manifest" -> {
                            for (attr in chunk.attributes) {
                                when (attr.name()) {
                                    "package" -> packageName = attr.rawValue()
                                    "versionCode" -> versionCode = attr.typedValue().data().toLong()
                                    "versionName" -> versionName = attr.rawValue()
                                }
                            }
                        }
                        "uses-sdk" -> {
                            for (attr in chunk.attributes) {
                                when (attr.name()) {
                                    "minSdkVersion" -> minSdk = attr.typedValue().data()
                                    "targetSdkVersion" -> targetSdk = attr.typedValue().data()
                                }
                            }
                        }
                    }
                }
            }

            return ApkMetadata(packageName, versionName, versionCode, minSdk, targetSdk)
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
