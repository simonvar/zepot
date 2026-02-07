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
        }
    }
}
