import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * 🧩 Gradle plugin to configure a **Ktor Module** in a Kotlin Multiplatform project.
 *
 * This plugin ensures that:
 * - Required plugins for Kotlin Multiplatform and Compose are applied.
 * - Source sets (`commonMain`, `androidMain`, `iosMain`, `commonTest`) are configured with the correct Ktor, Coil, and Koin dependencies.
 * - Optional Android device test dependencies are added if the source set exists.
 *
 * ⚙️ Designed for **networking and image loading modules**, making Ktor and Coil setup consistent across multiple modules.
 */
class KtorModuleConventionPlugin : Plugin<Project> {

    /**
     * 🔌 Entry point for the plugin — invoked when applied to a project.
     *
     * @param target [Project] that this plugin is applied to.
     */
    override fun apply(target: Project): Unit = with(target) {

        // ==========================
        // 📦 Access version catalog
        // ==========================
        val libs = getLibs() // Retrieve plugins and library versions from libs.versions.toml

        // ==========================
        // 🧩 Apply required Gradle plugins
        // ==========================
        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId) // Kotlin Multiplatform
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId) // Compose Multiplatform
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId) // Compose Compiler plugin

        // ==========================
        // 🏗 Configure Kotlin Multiplatform
        // ==========================
        extensions.configure<KotlinMultiplatformExtension> {

            // ==========================
            // 🧩 Configure source set dependencies
            // ==========================
            sourceSets.configureEach {
                when (name) {

                    // ==========================
                    // 🧪 Common test dependencies
                    // ==========================
                    "commonTest" -> dependencies {
                        implementation(libs.findLibrary("kotlin.test").get().get())
                    }

                    // ==========================
                    // 🤖 Android-specific dependencies
                    // ==========================
                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("ktor-client-android").get().get()) // Ktor client for Android
                        implementation(libs.findLibrary("koin-android").get().get())        // Koin Android integration
                    }

                    // ==========================
                    // 🌐 Common main dependencies (shared across platforms)
                    // ==========================
                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("coil-compose").get().get())               // Coil image loader for Compose
                        implementation(libs.findLibrary("coil-network-ktor3").get().get())         // Coil Ktor integration
                        implementation(libs.findLibrary("ktor-client-core").get().get())           // Ktor client core
                        implementation(libs.findLibrary("ktor-client-content-negotiation").get().get()) // Ktor content negotiation
                        implementation(libs.findLibrary("ktor-serialization-kotlinx-json").get().get()) // JSON serialization
                        implementation(libs.findLibrary("ktor-client-logging").get().get())        // Ktor client logging
                    }

                    // ==========================
                    // 🍎 iOS-specific dependencies
                    // ==========================
                    "iosMain" -> dependencies {
                        implementation(libs.findLibrary("ktor-client-darwin").get().get()) // Ktor client for iOS
                    }
                }
            }

            // ==========================
            // 📱 Android device test dependencies (optional)
            // ==========================
            sourceSets.findByName("androidDeviceTest")?.let { androidDeviceTest ->
                androidDeviceTest.dependencies {
                    implementation(libs.findLibrary("androidx.runner").get().get()) // Test runner
                    implementation(libs.findLibrary("androidx.core").get().get())   // Core AndroidX library
                    implementation(libs.findLibrary("androidx.testExt.junit").get().get()) // JUnit extensions
                }
            }
        }
    }
}