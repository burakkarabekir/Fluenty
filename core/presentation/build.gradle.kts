plugins {
    alias(libs.plugins.convention.cmp.library)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                api(projects.core.domain)
                api(projects.core.designSystem)

                implementation(libs.kotlin.stdlib)
                implementation(libs.coil.compose)

                implementation(libs.bundles.jetbrains.adaptive)
                implementation(libs.bundles.lifecycle)
                implementation(libs.bundles.koin.core.bundle)

                implementation(libs.moko.permissions)
                implementation(libs.moko.permissions.compose)
                implementation(libs.moko.permissions.microphone)

                implementation(libs.components.resources)
                implementation(libs.ui.tooling.preview)
            }
        }
    }
}