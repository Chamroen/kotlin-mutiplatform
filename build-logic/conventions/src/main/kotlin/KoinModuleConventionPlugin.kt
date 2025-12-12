import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * 🧩 Gradle plugin to configure a **Koin Module** in a Kotlin Multiplatform project.
 *
 * This plugin ensures that:
 * - Required plugins for Kotlin Multiplatform and Compose are applied.
 * - Koin dependencies are added to the common source sets.
 * - Optional Android device test dependencies are configured if the source set exists.
 *
 * ⚙️ Designed for **dependency injection modules**, making Koin setup consistent across multiple modules.
 */
class KoinModuleConventionPlugin : Plugin<Project> {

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
                    // 🌐 Common main dependencies (shared across platforms)
                    // ==========================
                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("koin-core").get().get()) // Koin core library
                        implementation(libs.findLibrary("koin-compose").get().get()) // Koin Compose integration
                        implementation(libs.findLibrary("koin-compose-viewmodel").get().get()) // Koin ViewModel support for Compose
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
