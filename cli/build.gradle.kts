plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    macosArm64 { binaries.executable { entryPoint = "dev.zepot.cli.main" } }
    macosX64 { binaries.executable { entryPoint = "dev.zepot.cli.main" } }
    linuxX64 { binaries.executable { entryPoint = "dev.zepot.cli.main" } }
    linuxArm64 { binaries.executable { entryPoint = "dev.zepot.cli.main" } }
    mingwX64 { binaries.executable { entryPoint = "dev.zepot.cli.main" } }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.model)
            implementation(projects.core.apiClient)
            implementation(libs.clikt)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
        }
        macosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
        linuxMain.dependencies {
            implementation(libs.ktor.client.curl)
        }
        mingwMain.dependencies {
            implementation(libs.ktor.client.curl)
        }
    }
}
