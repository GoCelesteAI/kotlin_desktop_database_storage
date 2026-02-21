plugins {
  kotlin("jvm") version "2.1.0"
  id("org.jetbrains.compose") version "1.7.3"
  id("org.jetbrains.kotlin.plugin.compose") version "2.1.0"
}

repositories {
  mavenCentral()
  maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
  google()
}

dependencies {
  implementation(compose.desktop.currentOs)
  implementation(compose.material3)
  implementation(compose.materialIconsExtended)
  implementation("org.jetbrains.exposed:exposed-core:0.56.0")
  implementation("org.jetbrains.exposed:exposed-jdbc:0.56.0")
  implementation("org.xerial:sqlite-jdbc:3.47.1.0")
}

compose.desktop {
  application {
    mainClass = "MainKt"
  }
}
