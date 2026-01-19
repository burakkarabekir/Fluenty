plugins {
    alias(libs.plugins.convention.cmp.feature)
}

kotlin {
    androidLibrary {
        namespace = "com.bksd.speaking.presentation"
        compileSdk = 36
        minSdk = 26
        androidResources.enable = true
    }
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)

                implementation(projects.core.domain)
                implementation(projects.core.designSystem)
                api(projects.feature.speaking.domain)

                implementation(libs.bundles.jetbrains.adaptive)
                implementation(libs.bundles.navigation3)
                implementation(libs.jetbrains.compose.backhandler)
                implementation(libs.kotlinx.datetime)
                implementation(libs.jetbrains.kotlinx.collections.immutable)
                implementation(libs.coil.compose)
            }
        }

        androidMain {
            dependencies {
            }
        }

        iosMain {
            dependencies {
            }
        }
    }
}

compose.resources {
    packageOfResClass = "com.bksd.speaking.presentation"
}