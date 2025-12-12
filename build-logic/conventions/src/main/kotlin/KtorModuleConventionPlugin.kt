import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KtorModuleConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId)

        extensions.configure<KotlinMultiplatformExtension> {

            sourceSets.configureEach {
                when (name) {
                    "commonTest" -> dependencies {
                        implementation(libs.findLibrary("kotlin.test").get().get())
                    }

                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("ktor-client-android").get().get())
                        implementation(libs.findLibrary("koin-android").get().get())
                    }

                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("coil-compose").get().get())
                        implementation(libs.findLibrary("coil-network-ktor3").get().get())
                        implementation(libs.findLibrary("ktor-client-core").get().get())
                        implementation(libs.findLibrary("ktor-client-content-negotiation").get().get())
                        implementation(libs.findLibrary("ktor-serialization-kotlinx-json").get().get())
                        implementation(libs.findLibrary("ktor-client-logging").get().get())
                    }

                    "iosMain" -> dependencies {
                        implementation(libs.findLibrary("ktor-client-darwin").get().get())
                    }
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