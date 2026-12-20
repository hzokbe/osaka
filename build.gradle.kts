plugins {
  id("net.fabricmc.fabric-loom")

  `maven-publish`
}

loom {
  splitEnvironmentSourceSets()

  mods {
    register("osaka") {

      sourceSet(sourceSets.main.get())

      sourceSet(sourceSets.getByName("client"))
    }
  }
}

fabricApi {
  configureDataGeneration {
    client = true

    modId = "osaka"
  }
}

dependencies {
  implementation("net.fabricmc.fabric-api:fabric-api:0.170.0+26.4.1")

  implementation("net.fabricmc:fabric-loader:0.20.1")

  minecraft("com.mojang:minecraft:26.4.1")
}

tasks.processResources {
  val version = version

  inputs.property("version", version)

  filesMatching("fabric.mod.json") {
    expand("version" to version)
  }
}

tasks.withType<JavaCompile>().configureEach {
  options.release = 25
}

java {
  sourceCompatibility = JavaVersion.VERSION_25

  targetCompatibility = JavaVersion.VERSION_25

  withSourcesJar()
}

tasks.jar {
  val projectName = project.name

  inputs.property("projectName", projectName)

  from("LICENSE") {
    rename { "${it}_$projectName" }
  }
}

publishing {
  publications {
    register<MavenPublication>("mavenJava") {
      from(components["java"])
    }
  }
}
