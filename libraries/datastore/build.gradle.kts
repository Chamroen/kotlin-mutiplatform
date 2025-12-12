plugins {
    alias(libs.plugins.kmp.feature)
    alias(libs.plugins.kmp.koin)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.androidx.datastore)
            }
        }
    }
}