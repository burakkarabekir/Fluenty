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
            implementation(projects.core.database)
            implementation(projects.core.domain)
            implementation(projects.core.presentation)
            implementation(projects.core.designSystem)

            implementation(projects.feature.speaking.domain)

            /*implementation(projects.feature.auth.domain)
            implementation(projects.feature.auth.presentation)*/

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
