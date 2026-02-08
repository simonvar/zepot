// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.cli

expect fun readFileBytes(path: String): ByteArray

expect fun extractFileName(path: String): String
