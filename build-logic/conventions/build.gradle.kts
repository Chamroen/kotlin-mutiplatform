plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.kotlin.gradle.plugin)
    compileOnly(libs.android.gradle.plugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("KotlinMultiplatformConventionPlugin") {
            id = libs.plugins.kmp.kotlinMultiplatform.get().pluginId
            implementationClass = "KotlinMultiplatformConventionPlugin"
        }

        register("FeatureModuleConventionPlugin") {
            id = libs.plugins.kmp.feature.get().pluginId
            implementationClass = "FeatureModuleConventionPlugin"
        }

        register("KtorModuleConventionPlugin") {
            id = libs.plugins.kmp.ktor.get().pluginId
            implementationClass = "KtorModuleConventionPlugin"
        }
        register("KoinModuleConventionPlugin") {
            id = libs.plugins.kmp.koin.get().pluginId
            implementationClass = "KoinModuleConventionPlugin"
        }
        register("LibraryModuleConventionPlugin") {
            id = libs.plugins.kmp.library.get().pluginId
            implementationClass = "LibraryModuleConventionPlugin"
        }
        register("SharedKmpFlavorsPlugin") {
            id = libs.plugins.kmp.flavors.get().pluginId
            implementationClass = "SharedKmpFlavorsPlugin"
        }
    }
}
