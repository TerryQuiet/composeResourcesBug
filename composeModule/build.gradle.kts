plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLib)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    android {
        namespace = "ua.pp.qdev.resbughunt.resources"
        minSdk = libs.versions.android.minSdk.get().toInt()
        compileSdk = libs.versions.android.targetSdk.get().toInt()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            api(compose.components.resources)
        }
    }
}

compose.resources {
    publicResClass = true
}
