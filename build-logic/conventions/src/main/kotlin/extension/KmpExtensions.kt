package extension

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.androidLibrary
import org.gradle.api.JavaVersion
import org.gradle.api.artifacts.VersionCatalog
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

fun KotlinMultiplatformExtension.setFrameworkBaseName(name: String) {
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach {
        it.binaries.framework {
            baseName = name
            isStatic = true
        }
    }

    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
}

fun KotlinMultiplatformExtension.androidLibrary(
    project: String, libs: VersionCatalog,
) {
    androidLibrary {
        namespace = "com.finig.$project"
        compileSdk = Integer.parseInt(libs.sdkCompile)
        minSdk = Integer.parseInt(libs.sdkMin)

        withHostTestBuilder {}

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        experimentalProperties["android.experimental.kmp.enableAndroidResources"] = true
    }
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach {
        it.binaries.framework {
            baseName = project + "Kit"
            isStatic = true
        }
    }
}

internal fun ApplicationExtension.configureKotlinAndroid(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
    libs: VersionCatalog,
) {
    namespace = AndroidBuildConfig.APPLICATION_ID

    defaultConfig {
        applicationId = AndroidBuildConfig.APPLICATION_ID
        versionCode = AndroidBuildConfig.VERSION_CODE
        versionName = AndroidBuildConfig.VERSION_NAME
        targetSdk = Integer.parseInt(libs.targetSdk)

        /**
         * set default flavor to staging
         */
        missingDimensionStrategy(FlavorDimension.Environment.name, Flavor.DEV.name)
    }

    commonExtension.apply {
        compileSdk = Integer.parseInt(libs.sdkCompile)

        defaultConfig {
            minSdk = Integer.parseInt(libs.sdkMin)
        }

        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
            }
        }

        buildTypes {
            getByName("release") {
                isMinifyEnabled = false
            }
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }

    buildFeatures {
        buildConfig = true
    }
}

internal fun setUpConfigureFlavors(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
) {
    commonExtension.apply {
        configureFlavors(this)
    }
}