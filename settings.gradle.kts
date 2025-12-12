rootProject.name = "kotlin-multiplatform"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}
includeBuild("build-logic")

include(":composeApp")
include(":shared")
include(":core:domain")
include(":core:data")
include(":core:model")

include(":libraries:designsystem")
include(":libraries:navigation")
include(":libraries:network")
include(":libraries:datastore")

include(":features:authentication")
include(":features:home")
