import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import kotlin.text.toInt

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)

    kotlin("plugin.serialization") version "2.2.20"

    id("com.google.devtools.ksp")
    id("androidx.room")
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    jvm()
    
    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)

            implementation ("com.google.accompanist:accompanist-systemuicontroller:0.31.0-alpha")
            implementation("io.coil-kt.coil3:coil-network-okhttp:3.0.0-alpha06")
            implementation("io.ktor:ktor-client-okhttp:3.0.0")
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            implementation("org.jetbrains.androidx.navigation:navigation-compose:2.9.1")
            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
            implementation("androidx.datastore:datastore-preferences-core:1.1.0-alpha07")

            implementation("io.coil-kt.coil3:coil:3.0.0-alpha06")
            implementation("io.coil-kt.coil3:coil-compose:3.0.0-alpha06")
            implementation("io.coil-kt.coil3:coil-network-ktor:3.0.0-alpha06")

            // room
            implementation("androidx.room:room-runtime:2.7.0-alpha11")
            // implementation("androidx.room:room-compiler:2.7.0-alpha01")
            implementation("androidx.sqlite:sqlite-bundled:2.5.0-SNAPSHOT")

            implementation("io.ktor:ktor-client-core:3.0.0")
            implementation("io.ktor:ktor-client-logging:3.0.0")
            implementation("ch.qos.logback:logback-classic:1.5.6")
        }

        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutinesSwing)

            implementation("io.coil-kt.coil3:coil-network-okhttp:3.0.0-alpha06")
            implementation("androidx.room:room-compiler:2.7.0-alpha01")
            implementation("io.ktor:ktor-client-cio:3.0.0")
        }
    }
}

dependencies {
    ksp("androidx.room:room-compiler:2.7.0-alpha11")

    // add("kspAndroid", "androidx.room:room-compiler:2.7.0-alpha01")
    // add("kspJvm", "androidx.room:room-compiler:2.7.0-alpha01")
}

room {
    schemaDirectory("$projectDir/schemas")
}

android {
    namespace = "org.dev.chat"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.dev.chat"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/INDEX.LIST"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
}

compose.desktop {
    application {
        mainClass = "org.dev.chat.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "org.dev.chat"
            packageVersion = "1.0.0"
        }
    }
}
