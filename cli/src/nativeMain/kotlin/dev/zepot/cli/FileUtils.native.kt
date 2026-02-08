// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.cli

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UnsafeNumber
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.posix.*

@OptIn(ExperimentalForeignApi::class, UnsafeNumber::class)
actual fun readFileBytes(path: String): ByteArray {
    val file = fopen(path, "rb") ?: error("Cannot open file: $path")
    try {
        fseek(file, 0, SEEK_END)
        val size = ftell(file)
        fseek(file, 0, SEEK_SET)

        val buffer = ByteArray(size.toInt())
        buffer.usePinned { pinned ->
            fread(pinned.addressOf(0), 1u, size.toULong(), file)
        }
        return buffer
    } finally {
        fclose(file)
    }
}

actual fun extractFileName(path: String): String {
    return path.substringAfterLast('/').substringAfterLast('\\')
}
