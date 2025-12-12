plugins {
    alias(libs.plugins.kmp.library)
    alias(libs.plugins.kmp.koin)
    alias(libs.plugins.kmp.ktor)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":libraries:network"))
                implementation(project(":core:model"))
            }
        }
    }
}