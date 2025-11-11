plugins {
    id("java")
    id("fabric-loom") version "1.11-SNAPSHOT"
}

group = "com.danrus"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.terraformersmc.com/releases/")
    maven("https://maven.parchmentmc.org")
}

dependencies {
    minecraft("com.mojang:minecraft:${property("deps.mc")}")
    mappings(loom.layered() {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-${property("deps.mc")}:${property("deps.parchment")}@zip")
    })
    modImplementation("net.fabricmc:fabric-loader:${property("deps.fabric")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fapi")}")
    modImplementation("com.terraformersmc:modmenu:${property("deps.modmenu")}")
    implementation(project(":common"))
    include(project(":common"))
}