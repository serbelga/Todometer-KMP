package dev.sergiobelda.todometer.gradle.buildlogic.convention.android.tools

import com.android.build.api.dsl.LibraryExtension
import dev.sergiobelda.projectconfig.buildlogic.convention.extensions.deps
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidToolsScreenshotConventionPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        with(project) {
            with(pluginManager) {
                apply(deps.findPlugin("android-library").get().get().pluginId)
            }

            extensions.configure<LibraryExtension> {
                compileSdk = deps.findVersion("android-compileSdk").get().toString().toInt()

                defaultConfig.apply {
                    minSdk = deps.findVersion("android-minSdk").get().toString().toInt()
                }

                experimentalProperties["android.experimental.enableScreenshotTest"] = true
            }
        }
    }
}
