import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

// Type-safe `libs.` accessors are not generated for precompiled script plugins.
val libs = the<VersionCatalogsExtension>().named("libs")
fun v(name: String) = libs.findVersion(name).get().requiredVersion.toInt()

kotlin {
    iosArm64()
    iosSimulatorArm64()

    android {
        namespace = "com.vasfourapps.habitcoach" + project.path.replace(':', '.')
        compileSdk {
            version = release(v("android-compileSdk")) { minorApiLevel = 2 }
        }
        minSdk = v("android-minSdk")
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        withHostTest {}
    }
}
