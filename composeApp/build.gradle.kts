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
            implementation(libs.ui.tooling.preview)
            implementation(libs.androidx.activity.compose)
        }
        commonMain.dependencies {
            implementation(projects.core.data)
            implementation(projects.core.presentation)

            implementation(projects.feature.speaking.presentation)

            implementation(projects.feature.journal.data)
            implementation(projects.feature.journal.presentation)

            implementation(libs.bundles.compose)
            implementation(libs.coil.compose)

            implementation(libs.bundles.lifecycle)
            implementation(libs.bundles.navigation3)

            implementation(libs.bundles.koin.compose)
            implementation(libs.kotlinx.datetime)

            implementation(libs.kotlinx.serialization.json)
            implementation(libs.jetbrains.kotlinx.collections.immutable)
            implementation(libs.kotzilla.sdk.compose)
            implementation(libs.components.resources)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
