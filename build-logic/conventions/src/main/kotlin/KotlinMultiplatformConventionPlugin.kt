import com.android.build.api.dsl.ApplicationExtension
import extension.configureKotlinAndroid
import extension.setFrameworkBaseName
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KotlinMultiplatformConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins.apply(libs.findPlugin("kotlinMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeMultiplatform").get().get().pluginId)
        plugins.apply(libs.findPlugin("composeCompiler").get().get().pluginId)
        plugins.apply(libs.findPlugin("androidApplication").get().get().pluginId)
        plugins.apply(libs.findPlugin("kmp.ktor").get().get().pluginId)
        plugins.apply(libs.findPlugin("kmp.koin").get().get().pluginId)
        plugins.apply(libs.findPlugin("kmp.flavors").get().get().pluginId)

        extensions.configure<ApplicationExtension> {
            configureKotlinAndroid(this, libs)
        }



        extensions.configure<KotlinMultiplatformExtension> {
            setFrameworkBaseName(moduleName)
            sourceSets.configureEach {
                when (name) {

                    "commonTest" -> dependencies {
                        implementation(libs.findLibrary("kotlin.test").get().get())
                    }

                    "androidMain" -> dependencies {
                        implementation(libs.findLibrary("androidx.activity.compose").get().get())
                    }

                    "commonMain" -> dependencies {
                        implementation(libs.findLibrary("kotlinx.serialization").get().get())
                        implementation(libs.findLibrary("androidx.lifecycle.viewmodel.compose").get().get())
                        implementation(libs.findLibrary("androidx.lifecycle.runtime.compose").get().get())
                        implementation(libs.findLibrary("navigation.compose").get().get())
                        implementation(libs.findLibrary("krypto").get().get())
                    }

                    "iosMain" -> dependencies {
                        implementation(libs.findLibrary("ktor.client.darwin").get().get())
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