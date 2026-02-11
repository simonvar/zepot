// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.cli

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.options.default
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required
import dev.zepot.core.api.ZepotApiClient
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json

class PushCommand : CliktCommand(name = "push") {
    private val file by option("-f", "--file", help = "Path to the APK or AAB file").required()
    private val branch by option("-b", "--branch", help = "Branch name").required()
    private val server by option("-s", "--server", help = "Server URL").default("http://localhost:8080")

    override fun run() {
        val fileName = extractFileName(file)
        val ext = fileName.substringAfterLast('.', "").lowercase()
        if (ext != "apk" && ext != "aab") {
            echo("Error: Unsupported file format '.$ext'. Only .apk and .aab are supported.", err = true)
            return
        }

        echo("Reading $fileName...")
        val fileBytes =
            try {
                readFileBytes(file)
            } catch (e: Exception) {
                echo("Error: Cannot read file '$file': ${e.message}", err = true)
                return
            }

        val httpClient =
            HttpClient {
                install(ContentNegotiation) {
                    json(
                        Json {
                            ignoreUnknownKeys = true
                            isLenient = true
                        },
                    )
                }
            }

        val api = ZepotApiClient(httpClient, server)

        echo("Uploading to $server...")
        runBlocking {
            try {
                val response = api.uploadBuild(fileName, fileBytes, branch)
                echo("")
                echo("Upload successful!")
                echo("  Package:  ${response.app.packageName}")
                echo("  Version:  ${response.build.versionName} (${response.build.versionCode})")
                echo("  Branch:   ${response.branch.name}")
                echo("  Build ID: ${response.build.id}")
            } catch (e: Exception) {
                echo("Error: Upload failed: ${e.message}", err = true)
                val cause = e.cause
                if (cause != null && cause.message != e.message) {
                    echo("  Cause: ${cause::class.simpleName}: ${cause.message}", err = true)
                }
            } finally {
                httpClient.close()
            }
        }
    }
}
