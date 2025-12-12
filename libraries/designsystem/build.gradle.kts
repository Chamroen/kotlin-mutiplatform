plugins {
    alias(libs.plugins.kmp.feature)
    alias(libs.plugins.kmp.koin)
}

kotlin {

    sourceSets {
        commonMain {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.ui)
                implementation(compose.materialIconsExtended)
                implementation(compose.components.uiToolingPreview)

                implementation(project.dependencies.platform(libs.compose.bom))
                implementation(libs.krypto)
            }
        }
    }
}