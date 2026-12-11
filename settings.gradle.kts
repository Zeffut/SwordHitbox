pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9.4"
}

stonecutter {
    create(rootProject) {
        // Flat "split buildscript" multiloader setup (Stonecutter's recommended approach):
        // every (MC version x loader) pair is a Stonecutter node sharing a single `src/`,
        // each pointing at the matching loader buildscript.
        fun mc(version: String, vararg loaders: String) = loaders.forEach { loader ->
            version("$version-$loader", version).buildscript =
                if ((version == "26.3" || version == "26.4") && loader == "fabric") "build.fabric-modern.gradle.kts"
                else "build.$loader.gradle.kts"
        }

        mc("1.21.9", "fabric", "neoforge")
        mc("1.21.10", "fabric", "neoforge")
        mc("1.21.11", "fabric", "neoforge")
        mc("26.1.2", "fabric", "neoforge")

        // Active / default version (also the VCS / checked-out node).
        mc("26.1.1", "fabric", "neoforge")
        mc("26.2", "fabric")
        mc("26.3", "fabric", "neoforge")
        // NeoForge 26.4 is still beta-only (26.4.0.x-beta): Fabric only for now.
        mc("26.4", "fabric")
        vcsVersion = "1.21.11-fabric"
    }
}

rootProject.name = "swordhitbox"
