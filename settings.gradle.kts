enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("gradle/build-logic")
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        mavenLocal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        mavenLocal()
    }
    versionCatalogs {
        create("deps") {
            from("dev.sergiobelda.projectconfig.catalog:deps:2026.11.02")
        }
    }
}

rootProject.name = "Todometer-KMP"

include(":app:android")
include(":app:desktop")
include(":app:shared")

include(":app-common:designsystem")
include(":app-common:ui")
include(":app-common:ui-tooling")

include(":app-feature:about")
include(":app-feature:about:screenshot")
include(":app-feature:addtask")
include(":app-feature:addtask:screenshot")
include(":app-feature:addtasklist")
include(":app-feature:addtasklist:screenshot")
include(":app-feature:edittask")
include(":app-feature:edittask:screenshot")
include(":app-feature:edittasklist")
include(":app-feature:edittasklist:screenshot")
include(":app-feature:home")
include(":app-feature:settings")
include(":app-feature:settings:screenshot")
include(":app-feature:taskdetails")
include(":app-feature:taskdetails:screenshot")

include(":common-android:demo-database")
include(":common-android:extensions")
include(":common-android:resources")

include(":common:core")
include(":common:data")
include(":common:database")
include(":common:designsystem-resources")
include(":common:di")
include(":common:domain")
include(":common:resources")
include(":common:ui")
include(":common:ui-tooling")

include(":macrobenchmark")

include(":wearapp:wearos")
