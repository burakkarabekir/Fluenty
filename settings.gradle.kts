rootProject.name = "Fluenty"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("build-logic")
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

include(":composeApp")
include(":androidApp")
include(":core:presentation")
include(":core:domain")
include(":core:design_system")
include(":core:data")

include(":feature:speaking:data")
include(":feature:speaking:domain")
include(":feature:speaking:presentation")

include(":feature:journal:data")
include(":feature:journal:domain")
include(":feature:journal:presentation")