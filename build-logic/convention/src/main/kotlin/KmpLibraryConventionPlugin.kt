import com.android.build.api.dsl.androidLibrary
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpLibraryConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalWasmDsl::class)
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("com.android.kotlin.multiplatform.library")

        val libs = project.extensions.getByType(
            org.gradle.api.artifacts.VersionCatalogsExtension::class.java
        ).named("libs")

        extensions.configure<KotlinMultiplatformExtension> {
            androidLibrary {
                namespace = "dev.zepot.${project.name.replace("-", ".")}"
                compileSdk = libs.findVersion("android-compileSdk").get().requiredVersion.toInt()
                minSdk = libs.findVersion("android-minSdk").get().requiredVersion.toInt()
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_11)
                }
            }
            jvm()
            js { browser() }
            wasmJs { browser() }

            // Native targets (for CLI and future native consumers)
            macosArm64()
            macosX64()
            linuxX64()
            linuxArm64()
            mingwX64()

            sourceSets.named("commonTest") {
                dependencies {
                    implementation(kotlin("test"))
                }
            }
        }
    }
}
