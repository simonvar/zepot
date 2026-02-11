package dev.zepot.core.domain

import dev.zepot.core.model.App
import dev.zepot.core.model.Build
import dev.zepot.core.model.Channel

interface AppRepository {
    suspend fun getAll(): List<App>

    suspend fun getById(id: String): App?
}

interface BuildRepository {
    suspend fun getByApp(appId: String): List<Build>

    suspend fun getById(id: String): Build?
}

interface ChannelRepository {
    suspend fun getByApp(appId: String): List<Channel>

    suspend fun getById(id: String): Channel?
}
