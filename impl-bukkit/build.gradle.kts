plugins {
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
}

bukkit {
    name = rootProject.name
    main = "ru.melonhell.animatronics2.bukkit.app.AnimatronicsPlugin"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("SpringSpigot", "ProtocolLib")
    softDepend = listOf("NoteBlockAPI", "MelonCore", "NmsEntityLib")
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
        "com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.14.0",
        "com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.14.0"
    )
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.19.2-R0.1-SNAPSHOT")

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0-SNAPSHOT")

    compileOnly("ru.spliterash:spring-spigot:1.0.6")
    compileOnly("ru.melonhell:MelonCore:1.0.0")
    compileOnly("ru.melonhell:NmsEntityLib:1.0-SNAPSHOT")
    compileOnly("ru.melonhell:RandomShitAPI:1.0.0-SNAPSHOT")

    implementation("cloud.commandframework:cloud-paper:1.8.0")
    implementation("cloud.commandframework:cloud-annotations:1.8.0")

}