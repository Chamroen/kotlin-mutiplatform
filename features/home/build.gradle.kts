plugins {
    alias(libs.plugins.kmp.feature)
    alias(libs.plugins.kmp.koin)
    alias(libs.plugins.kmp.ktor)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.materialIconsExtended)

            implementation(project(":libraries:designsystem"))
            implementation(project(":core:data"))
            implementation(project(":core:model"))
        }
    }
}