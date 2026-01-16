plugins {
    alias(libs.plugins.convention.cmp.library)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.core.domain)
                implementation(projects.core.presentation)
                implementation(projects.core.designSystem)
                api(projects.feature.journal.domain)
                implementation(projects.feature.speaking.domain)
                implementation(libs.kotlin.stdlib)
                implementation(libs.bundles.jetbrains.adaptive)
                implementation(libs.bundles.lifecycle)
                implementation(libs.bundles.koin.core.bundle)
                implementation(libs.bundles.koin.compose)
                implementation(libs.jetbrains.compose.backhandler)
                implementation(libs.kotlinx.datetime)

                implementation(libs.jetbrains.kotlinx.collections.immutable)
                implementation(libs.moko.permissions)
                implementation(libs.moko.permissions.compose)
                implementation(libs.moko.permissions.microphone)

                implementation(libs.components.resources)
                implementation(libs.ui.tooling.preview)
            }
        }
    }
}