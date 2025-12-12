import extension.androidLibrary
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * 🧩 Gradle plugin to configure a **Feature Module** in a Kotlin Multiplatform project.
 *
 * This plugin ensures that:
 * - Required plugins for Kotlin Multiplatform, Compose, and Android library support are applied.
 * - Source sets (`commonMain`, `androidMain`, `iosMain`, `commonTest`) are configured with the proper dependencies.
 * - Optional Android device test dependencies are added if the source set exists.
 *
 * ⚙️ Designed for **modular KMP feature modules**, to standardize configuration across multiple modules.
 */
class FeatureModuleConventionPlugin : Plugin<Project> {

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
        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)            // Kotlin Multiplatform
        plugins.apply(libs.findPlugin("androidKotlinMultiplatformLibrary").get().get().pluginId) // Android library support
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
                    // 🤖 Android-specific dependencies
                    // ==========================
                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("androidx.activity.compose").get().get())
                    }

                    // ==========================
                    // 🌐 Common main dependencies (shared across platforms)
                    // ==========================
                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("kotlin.stdlib").get().get()) // Kotlin standard library
                        implementation(libs.findLibrary("kotlinx.serialization").get().get()) // Serialization
                        implementation(libs.findLibrary("androidx.lifecycle.viewmodel.compose").get().get()) // ViewModel for Compose
                        implementation(libs.findLibrary("androidx.lifecycle.runtime.compose").get().get()) // Lifecycle runtime
                        implementation(libs.findLibrary("navigation.compose").get().get()) // Compose Navigation
                        implementation(libs.findLibrary("krypto").get().get()) // Crypto library
                    }

                    // ==========================
                    // 🍎 iOS-specific dependencies
                    // ==========================
                    "iosMain" -> dependencies {
                        implementation(libs.findLibrary("ktor.client.darwin").get().get())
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