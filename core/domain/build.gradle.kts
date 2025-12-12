plugins {
    alias(libs.plugins.kmp.feature)
    alias(libs.plugins.kmp.ktor)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":core:data"))
            }
        }
    }
}