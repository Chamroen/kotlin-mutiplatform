import extension.androidLibrary
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * 🧩 Gradle plugin to configure a **Library Module** in a Kotlin Multiplatform project.
 *
 * This plugin ensures that:
 * - Required plugins for Kotlin Multiplatform, Compose, and Android library support are applied.
 * - Android library settings are configured via [androidLibrary].
 * - Source sets (`commonMain`, `androidMain`, `iosMain`, `commonTest`) are configured with the proper dependencies.
 * - Optional Android device test dependencies are added if the source set exists.
 *
 * ⚙️ Designed for **shared library modules**, providing a consistent baseline configuration across all modules.
 */
class LibraryModuleConventionPlugin : Plugin<Project> {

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
        plugins.apply(libs.findPlugin("androidKotlinMultiplatformLibrary").get().get().pluginId) // Android library support for KMP
        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)            // Kotlin Multiplatform
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)          // Compose Multiplatform
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId)               // Compose Compiler plugin

        // ==========================
        // 🏗 Configure Kotlin Multiplatform
        // ==========================
        extensions.configure<KotlinMultiplatformExtension> {

            // ⚙️ Configure Android library settings (compileSdk, minSdk, targetSdk)
            androidLibrary(moduleName, libs)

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
                    // 🌐 Common main dependencies (shared across platforms)
                    // ==========================
                    "commonMain" -> dependencies {
                        // No default dependencies; can be extended per library module
                    }

                    // ==========================
                    // 🤖 Android-specific dependencies
                    // ==========================
                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("kotlin.stdlib").get().get()) // Kotlin standard library for Android
                    }

                    // ==========================
                    // 🍎 iOS-specific dependencies
                    // ==========================
                    "iosMain" -> dependencies {
                        // No default dependencies; can be extended per library module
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
