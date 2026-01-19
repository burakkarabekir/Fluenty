plugins {
    alias(libs.plugins.convention.cmp.application)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    androidLibrary {
        namespace = "com.bksd.fluenty.shared"
        compileSdk = 36
        minSdk = 26
        androidResources.enable = true
    }
    sourceSets {
        androidMain.dependencies {
            implementation(libs.androidx.activity.compose)
        }
        commonMain.dependencies {
            implementation(projects.core.data)
            implementation(projects.core.presentation)

            implementation(projects.feature.speaking.presentation)

            implementation(projects.feature.journal.data)
            implementation(projects.feature.journal.presentation)

            implementation(libs.bundles.compose)

            implementation(libs.bundles.lifecycle)
            implementation(libs.bundles.navigation3)

            implementation(libs.bundles.koin.compose)

            implementation(libs.jetbrains.kotlinx.collections.immutable)
            implementation(libs.kotzilla.sdk.compose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

compose.resources {
    packageOfResClass = "com.bksd.fluenty"
}
