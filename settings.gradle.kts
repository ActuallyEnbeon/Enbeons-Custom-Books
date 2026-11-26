pluginManagement {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
    }
}

plugins {
    id("dev.kikugie.loom-back-compat") version "0.4"
    id("dev.kikugie.stonecutter") version "0.8"
}

stonecutter {
    create(rootProject) {
        // See https://stonecutter.kikugie.dev/wiki/start/#choosing-minecraft-versions
        versions("1.21.4", "1.21.5", "1.21.6", "1.21.9", "26.1", "26.3")
        version("26.4", "26.4-pre-1")
        vcsVersion = "26.3"
    }
}

rootProject.name = "Enbeons-Custom-Books"
