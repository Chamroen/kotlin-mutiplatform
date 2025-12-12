plugins {
    alias(libs.plugins.kmp.feature)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":features:authentication"))
                implementation(project(":features:home"))
            }
        }
    }
}