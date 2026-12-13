plugins {
    alias(libs.plugins.sergiobelda.todometer.android.tools.screenshot)
    alias(libs.plugins.android.compose.screenshot)
    alias(deps.plugins.sergiobelda.convention.lint)
    alias(deps.plugins.jetbrains.compose)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
}

android {
    namespace = "dev.sergiobelda.todometer.app.feature.about.screenshot"

    kotlin {
        jvmToolchain(libs.versions.jdk.get().toInt())
    }
}

dependencies {
    implementation(projects.appFeature.about)
    implementation(projects.appCommon.ui)
    implementation(projects.appCommon.uiTooling)

    debugImplementation(deps.jetbrains.compose.uiTooling)

    implementation(libs.sergiobelda.fonament.presentation)

    screenshotTestImplementation(libs.android.tools.screenshotValidationApi)
    screenshotTestImplementation(deps.jetbrains.compose.uiTooling)
}
