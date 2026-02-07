plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = "zepot.kmp.library"
            implementationClass = "KmpLibraryConventionPlugin"
        }
        register("composeMultiplatform") {
            id = "zepot.compose.multiplatform"
            implementationClass = "ComposeMultiplatformConventionPlugin"
        }
        register("jvmLibrary") {
            id = "zepot.jvm.library"
            implementationClass = "JvmLibraryConventionPlugin"
        }
    }
}
