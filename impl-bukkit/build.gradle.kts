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
        "org.apache.commons:commons-geometry-euclidean:1.0",
        "com.google.guava:guava:31.1-jre",
        "com.google.code.gson:gson:2.10",
        "org.jsoup:jsoup:1.15.3"
    )
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("ru.spliterash:spring-spigot:1.0.5")
    compileOnly("ru.melonhell:MelonCore:1.0.0")
    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")

    implementation("co.aikar:acf-paper:0.5.1-SNAPSHOT")
    implementation("de.exlll:configlib-bukkit:2.2.0")

}