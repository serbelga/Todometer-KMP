plugins {
    alias(deps.plugins.android.library)
    alias(libs.plugins.android.compose.screenshot)
    alias(deps.plugins.sergiobelda.convention.lint)
    alias(deps.plugins.jetbrains.compose)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
}

android {
    namespace = "dev.sergiobelda.todometer.app.feature.about.screenshot"
    compileSdk = deps.versions.android.compileSdk.get().toInt()
    defaultConfig {
        minSdk = deps.versions.android.minSdk.get().toInt()
    }

    kotlin {
        jvmToolchain(libs.versions.jdk.get().toInt())
    }

    experimentalProperties["android.experimental.enableScreenshotTest"] = true
}

dependencies {
    implementation(projects.appFeature.about)

    implementation(deps.jetbrains.compose.foundation)
    implementation(deps.jetbrains.compose.ui)

    implementation(projects.appCommon.uiTooling)
    debugImplementation(deps.jetbrains.compose.uiTooling)

    implementation(libs.sergiobelda.fonament.presentation)

    screenshotTestImplementation(libs.android.tools.screenshotValidationApi)
    screenshotTestImplementation(deps.jetbrains.compose.uiTooling)
}
