import extension.androidLibrary
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class LibraryModuleConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins.apply(libs.findPlugin("androidKotlinMultiplatformLibrary").get().get().pluginId)
        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId)

        extensions.configure<KotlinMultiplatformExtension> {
            androidLibrary(moduleName, libs)

            sourceSets.configureEach {
                when (name) {
                    "commonTest" -> dependencies {
                        implementation(libs.findLibrary("kotlin.test").get().get())
                    }

                    "commonMain" -> dependencies {}
                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("kotlin.stdlib").get().get())
                    }

                    "iosMain" -> dependencies {}
                }
            }

            sourceSets.findByName("androidDeviceTest")?.let { androidDeviceTest ->
                androidDeviceTest.dependencies {
                    implementation(libs.findLibrary("androidx.runner").get().get())
                    implementation(libs.findLibrary("androidx.core").get().get())
                    implementation(libs.findLibrary("androidx.testExt.junit").get().get())
                }
            }
        }
    }
}