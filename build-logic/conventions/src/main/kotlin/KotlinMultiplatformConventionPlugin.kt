import com.android.build.api.dsl.ApplicationExtension
import extension.configureKotlinAndroid
import extension.getSigningKey
import extension.readProperties
import extension.setFrameworkBaseName
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

// Custom Gradle plugin for configuring Kotlin Multiplatform projects
class KotlinMultiplatformConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        // Access the version catalog (libs.versions.toml)
        val libs = getLibs()

        // Apply common plugins from the version catalog
        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)  // Kotlin Multiplatform
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId) // Compose Multiplatform
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId)      // Compose Compiler
        plugins.apply(libs.findPlugin("androidApplication").get().get().pluginId)   // Android Application plugin
        plugins.apply(libs.findPlugin("kmp.ktor").get().get().pluginId)            // Ktor for KMP
        plugins.apply(libs.findPlugin("kmp.koin").get().get().pluginId)            // Koin for KMP
        plugins.apply(libs.findPlugin("kmp.flavors").get().get().pluginId)         // Flavor support for KMP

        // Configure Android-specific settings
        extensions.configure<ApplicationExtension> {
            configureKotlinAndroid(this, libs) // Helper function to configure Kotlin Android settings

            // Read signing properties from an external file
            val properties = readProperties(file("../config/signing/signing.properties"))

            // Configure signing for release builds
            signingConfigs {
                create("release") {
                    keyAlias = getSigningKey(properties, "KEY_ALIAS", "keyAlias")
                    keyPassword = getSigningKey(properties, "KEY_PASSWORD", "keyPassword")
                    storeFile = file(getSigningKey(properties, "STORE_PATH", "storePath"))
                    storePassword = getSigningKey(properties, "KEY_STORE_PASSWORD", "storePassword")
                }
            }

            // Configure release build type
            buildTypes {
                getByName("release") {
                    isMinifyEnabled = true // Enable code shrinking/obfuscation
                    proguardFiles("proguard-android.txt", "proguard-rules.pro") // Proguard rules
                    signingConfig = signingConfigs.getByName("release") // Apply release signing config
                }
            }

            // Configure lint options
            lint {
                warningsAsErrors = true // Treat warnings as errors
                checkDependencies = true // Check lint on dependencies
                lintConfig = file("$rootDir/config/filters/lint.xml") // Custom lint rules
            }
        }

        // Configure Kotlin Multiplatform settings
        extensions.configure<KotlinMultiplatformExtension> {
            setFrameworkBaseName(moduleName) // Set base name for frameworks (iOS)

            // Configure dependencies for each source set
            sourceSets.configureEach {
                when (name) {
                    "commonTest" -> dependencies {
                        implementation(libs.findLibrary("kotlin.test").get().get()) // Kotlin Test library
                    }

                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("androidx.activity.compose").get().get()) // Android Compose Activity
                    }

                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("kotlinx.serialization").get().get()) // Serialization
                        implementation(libs.findLibrary("androidx.lifecycle.viewmodel.compose").get().get()) // Lifecycle ViewModel Compose
                        implementation(libs.findLibrary("androidx.lifecycle.runtime.compose").get().get()) // Lifecycle runtime Compose
                        implementation(libs.findLibrary("navigation.compose").get().get()) // Compose navigation
                        implementation(libs.findLibrary("krypto").get().get()) // Crypto library
                    }

                    "iosMain" -> dependencies {
                        implementation(libs.findLibrary("ktor.client.darwin").get().get()) // Ktor Darwin client
                    }
                }
            }

            // Optional Android device test source set
            sourceSets.findByName("androidDeviceTest")?.let { androidDeviceTest ->
                androidDeviceTest.dependencies {
                    implementation(libs.findLibrary("androidx.runner").get().get()) // Android Test Runner
                    implementation(libs.findLibrary("androidx.core").get().get()) // Core AndroidX library
                    implementation(libs.findLibrary("androidx.testExt.junit").get().get()) // JUnit AndroidX extensions
                }
            }
        }
    }
}