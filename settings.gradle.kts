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
    id("dev.kikugie.loom-back-compat") version "0.4.3"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

stonecutter {
    create(rootProject) {
        // See https://stonecutter.kikugie.dev/wiki/start/#choosing-minecraft-versions
        versions("1.21.4", "1.21.5", "1.21.6", "1.21.9", "26.1", "26.3", "26.4")
        vcsVersion = "26.4"
    }
}

rootProject.name = "Enbeons-Custom-Books"
