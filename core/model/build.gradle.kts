plugins {
    alias(libs.plugins.kmp.feature)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kmp.ktor)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(compose.runtime)
            }
        }
    }
}