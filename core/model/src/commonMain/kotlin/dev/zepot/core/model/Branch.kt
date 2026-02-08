// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.core.model

import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class Branch(
    val id: String,
    val appId: String,
    val name: String,
    val createdAt: Instant,
)
