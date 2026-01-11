plugins {
    kotlin("jvm") version "1.9.22"
    application
}

group = "org.keuangan"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.xerial:sqlite-jdbc:3.45.1.0")
}

application {
    mainClass.set("AppKt")
}

kotlin {
    jvmToolchain(21)
}
