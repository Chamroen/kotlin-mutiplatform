plugins {
    alias(libs.plugins.kmp.kotlinMultiplatform)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)

            implementation(project(":shared"))
            implementation(project(":features:authentication"))
            implementation(project(":libraries:designsystem"))
            implementation(project(":libraries:navigation"))
        }
    }
}

tasks.withType<JavaCompile>().configureEach {
    sourceCompatibility = JavaVersion.VERSION_11.name
    targetCompatibility = JavaVersion.VERSION_11.name
}

dependencies {
    debugImplementation(compose.uiTooling)
}

