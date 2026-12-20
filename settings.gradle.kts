pluginManagement {
  repositories {
    gradlePluginPortal()

    maven {
      name = "Fabric"

      url = uri("https://maven.fabricmc.net/")
    }
  }

  plugins {
    id("net.fabricmc.fabric-loom") version "1.20-SNAPSHOT"
  }
}

rootProject.name = "osaka"
