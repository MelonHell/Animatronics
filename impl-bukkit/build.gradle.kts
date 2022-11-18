plugins {
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
}

bukkit {
    name = rootProject.name
    main = "ru.melonhell.animatronics2.bukkit.app.AnimatronicsPlugin"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("SpringSpigot", "MelonCore", "ProtocolLib")
    softDepend = listOf("NoteBlockAPI")
    libraries = listOf(
        "org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.7.20",
        "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4",
        "org.jetbrains.kotlinx:kotlinx-coroutines-jdk8:1.6.4",

        "org.apache.commons:commons-geometry-euclidean:1.0",
        "com.google.guava:guava:31.1-jre",
        "org.apache.httpcomponents:httpclient:4.5.13",
        "org.apache.httpcomponents:httpmime:4.5.13",

        "com.fasterxml.jackson.core:jackson-core:2.14.0",
        "com.fasterxml.jackson.core:jackson-databind:2.14.0",
        "com.fasterxml.jackson.module:jackson-module-kotlin:2.14.0",
        "com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.14.0"
    )
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("ru.spliterash:spring-spigot:1.0.5")
    compileOnly("ru.melonhell:MelonCore:1.0.0")
    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")

    implementation("cloud.commandframework:cloud-paper:1.7.1")
    implementation("cloud.commandframework:cloud-annotations:1.7.1")
}