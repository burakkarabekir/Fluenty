plugins {
    alias(libs.plugins.convention.cmp.application)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    sourceSets {
        androidMain.dependencies {
            implementation(libs.ui.tooling.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.androidx.splashscreen)
            implementation(libs.bundles.koin.android)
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
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
