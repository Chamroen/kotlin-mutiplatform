package extension

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.androidLibrary
import org.gradle.api.JavaVersion
import org.gradle.api.artifacts.VersionCatalog
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import java.io.File
import java.util.Properties

/**
 * ⚙️ Configures the **base name for all iOS frameworks** and sets the Android JVM target for a Kotlin Multiplatform project.
 *
 * This function ensures that:
 * - All iOS targets (`iosX64`, `iosArm64`, `iosSimulatorArm64`) produce frameworks with the same base name.
 * - The frameworks are configured as **static frameworks** for easier integration with Xcode.
 * - The Android target uses a consistent **JVM 11** compilation target for Kotlin/Java interoperability.
 *
 * 💡 Useful when you want consistent framework names across iOS architectures and a fixed JVM target for Android.
 *
 * @param name The base name to be applied to all iOS frameworks.
 */
fun KotlinMultiplatformExtension.setFrameworkBaseName(name: String) {
    // ==========================
    // 🍎 Configure all iOS targets
    // ==========================
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = name   // Set the base name for the framework
            isStatic = true   // Produce static frameworks for simpler linking
        }
    }

    // ==========================
    // 🤖 Configure Android target JVM
    // ==========================
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11) // Use JVM 11 for Android compilation
        }
    }
}


/**
 * ⚙️ Configures an Android library for a Kotlin Multiplatform project and sets up iOS frameworks.
 *
 * This function ensures that:
 * - The Android library namespace, SDK versions, and testing configurations are properly set.
 * - Android host and device test builders are configured, including the instrumentation runner for device tests.
 * - Experimental KMP Android resources are enabled.
 * - iOS targets (`iosX64`, `iosArm64`, `iosSimulatorArm64`) produce **static frameworks** with a consistent base name.
 *
 * 💡 Useful for **shared modules** that target both Android and iOS, standardizing SDKs, test configurations, and framework names.
 *
 * @param project The module/project name used for namespace and iOS framework base name.
 * @param libs [VersionCatalog] providing SDK versions and dependencies.
 */
fun KotlinMultiplatformExtension.androidLibrary(
    project: String,
    libs: VersionCatalog,
) {
    // ==========================
    // 🤖 Configure Android library
    // ==========================
    androidLibrary {
        namespace = "com.finig.$project"                         // Set Android namespace
        compileSdk = Integer.parseInt(libs.sdkCompile)           // Compile SDK version
        minSdk = Integer.parseInt(libs.sdkMin)                  // Minimum SDK version

        // ==========================
        // 🏠 Host tests configuration (optional)
        // ==========================
        withHostTestBuilder {} // Default configuration for host JVM tests

        // ==========================
        // 📱 Device tests configuration
        // ==========================
        withDeviceTestBuilder {
            sourceSetTreeName = "test" // Use "test" source set for device tests
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" // Instrumentation test runner
        }

        // Enable experimental Android resources support in KMP
        experimentalProperties["android.experimental.kmp.enableAndroidResources"] = true
    }

    // ==========================
    // 🍎 Configure iOS frameworks for all targets
    // ==========================
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = project + "Kit" // Set base name for the iOS framework
            isStatic = true            // Produce static framework for easier linking in Xcode
        }
    }
}

/**
 * ⚙️ Configures Android-specific settings for a Kotlin Multiplatform module.
 *
 * This function ensures that:
 * - The application namespace, ID, versioning, and target SDK are set.
 * - Default flavor is configured (e.g., staging or dev) via missing dimension strategy.
 * - Compile SDK, min SDK, Java compatibility, packaging options, and build features are configured.
 *
 * 💡 Useful for standardizing Android configurations across all KMP modules.
 *
 * @param commonExtension The [CommonExtension] instance used to configure Android build settings.
 * @param libs [VersionCatalog] providing SDK versions and other build constants.
 */
internal fun ApplicationExtension.configureKotlinAndroid(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
    libs: VersionCatalog,
) {
    // ==========================
    // 🏷 Set application namespace
    // ==========================
    namespace = AndroidBuildConfig.APPLICATION_ID

    // ==========================
    // 📦 Configure defaultConfig for Android application
    // ==========================
    defaultConfig {
        applicationId = AndroidBuildConfig.APPLICATION_ID          // Application ID
        versionCode = AndroidBuildConfig.VERSION_CODE             // Version code
        versionName = AndroidBuildConfig.VERSION_NAME             // Version name
        targetSdk = Integer.parseInt(libs.targetSdk)             // Target SDK version

        // ==========================
        // 🌐 Set default flavor dimension
        // ==========================
        missingDimensionStrategy(FlavorDimension.Environment.name, Flavor.DEV.name)
    }

    // ==========================
    // ⚙️ Apply common Android settings
    // ==========================
    commonExtension.apply {
        compileSdk = Integer.parseInt(libs.sdkCompile)            // Compile SDK version

        defaultConfig {
            minSdk = Integer.parseInt(libs.sdkMin)               // Minimum SDK version
        }

        // ==========================
        // 📦 Packaging options
        // ==========================
        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"         // Exclude license files from APK
            }
        }

        // ==========================
        // 🧩 Java/Kotlin compile options
        // ==========================
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11          // Java source compatibility
            targetCompatibility = JavaVersion.VERSION_11          // Java target compatibility
        }
    }

    // ==========================
    // 🔧 Enable build features
    // ==========================
    buildFeatures {
        buildConfig = true                                        // Generate BuildConfig class
    }
}

internal fun setUpConfigureFlavors(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
) {
    commonExtension.apply {
        configureFlavors(this)
    }
}

fun readProperties(propertiesFile: File) = Properties().apply {
    propertiesFile.inputStream().use { fis ->
        load(fis)
    }
}

fun getSigningKey(properties: Properties, secretKey: String, propertyKey: String): String = if (!System.getenv(secretKey).isNullOrEmpty()) {
    System.getenv(secretKey)
} else {
    properties.getProperty(propertyKey)
}
