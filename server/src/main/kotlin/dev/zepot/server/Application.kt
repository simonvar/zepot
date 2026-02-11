package dev.zepot.server

import dev.zepot.core.apkparser.DefaultApkParser
import dev.zepot.server.plugins.configureSerialization
import dev.zepot.server.routes.uploadRoutes
import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

private const val SERVER_PORT = 8080

fun main() {
    embeddedServer(
        factory = Netty,
        port = SERVER_PORT,
        host = "0.0.0.0",
        module = Application::module,
    ).start(wait = true)
}

fun Application.module() {
    configureSerialization()

    routing {
        get("/") {
            call.respondText("Zepot server is running")
        }
        uploadRoutes(DefaultApkParser())
    }
}
