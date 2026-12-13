plugins {
    `kotlin-dsl`
}

group = "dev.sergiobelda.gradle.buildlogic.convention"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.jdk.get().toInt())
    }
}

dependencies {
    implementation(deps.android.gradlePlugin)
    implementation(deps.jetbrains.kotlin.gradlePlugin)
    implementation(libs.sergiobelda.projectconfig.convention)
}

gradlePlugin {
    plugins {
        val conventionPluginsPath = "dev.sergiobelda.todometer.gradle.buildlogic.convention."

        val conventionPluginsAndroidPath = conventionPluginsPath + "android."

        val conventionPluginsAndroidToolsPath = conventionPluginsAndroidPath + "tools."
        register("androidToolsScreenshot") {
            id = libs.plugins.sergiobelda.todometer.android.tools.screenshot.get().pluginId
            implementationClass = conventionPluginsAndroidToolsPath + "AndroidToolsScreenshotConventionPlugin"
        }

        val conventionPluginsMultiplatformPath = conventionPluginsPath + "multiplatform."

        val conventionPluginsMultiplatformAndroidPath = conventionPluginsMultiplatformPath + "android."
        register("commonLibraryAndroid") {
            id = libs.plugins.sergiobelda.todometer.common.library.android.get().pluginId
            implementationClass = conventionPluginsMultiplatformAndroidPath + "CommonLibraryAndroidConventionPlugin"
        }

        val conventionPluginsMultiplatformUiPath = conventionPluginsMultiplatformPath + "ui."
        register("commonUi") {
            id = libs.plugins.sergiobelda.todometer.common.ui.get().pluginId
            implementationClass = conventionPluginsMultiplatformUiPath + "CommonUiConventionPlugin"
        }
        register("commonUiToolingPreview") {
            id = libs.plugins.sergiobelda.todometer.common.uiToolingPreview.get().pluginId
            implementationClass = conventionPluginsMultiplatformUiPath + "CommonUiToolingPreviewConventionPlugin"
        }
    }
}
