plugins {
    alias(libs.plugins.kmp.library)
    alias(libs.plugins.kmp.ktor)
    alias(libs.plugins.kmp.koin)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":features:authentication"))
                implementation(project(":features:home"))
                implementation(project(":libraries:network"))
                implementation(project(":libraries:datastore"))
                implementation(project(":core:data"))
            }
        }
    }
}