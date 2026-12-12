/*
 * Copyright 2026 Sergio Belda
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

plugins {
    alias(deps.plugins.android.library)
    alias(libs.plugins.android.compose.screenshot)
    alias(deps.plugins.sergiobelda.convention.lint)
    alias(deps.plugins.jetbrains.compose)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
}

android {
    namespace = "dev.sergiobelda.todometer.app.feature.addtask.screenshot"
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
    implementation(projects.appFeature.addtask)

    implementation(deps.jetbrains.compose.foundation)
    implementation(deps.jetbrains.compose.material3)
    implementation(deps.jetbrains.compose.ui)

    implementation(projects.appCommon.uiTooling)
    debugImplementation(deps.jetbrains.compose.uiTooling)

    implementation(libs.sergiobelda.fonament.presentation)

    screenshotTestImplementation(libs.android.tools.screenshotValidationApi)
    screenshotTestImplementation(deps.jetbrains.compose.uiTooling)
}
