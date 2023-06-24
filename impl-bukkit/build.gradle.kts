plugins {
    id("net.minecrell.plugin-yml.bukkit") version "0.5.3"
    id("com.github.johnrengelman.shadow") version "7.1.2"
}

bukkit {
    name = rootProject.name
    main = "ru.melonhell.animatronics.bukkit.app.AnimatronicsBukkitPlugin"
    apiVersion = "1.19"
    authors = listOf("MelonHell")
    softDepend = listOf(
        "GlobalLibraryLoader",
        "Uma",
        "SpringSpigot",
        "ProtocolLib",
        "NoteBlockAPI",
        "NmsEntityLib"
    )
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.19.4-R0.1-SNAPSHOT")

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0")

    compileOnly("ru.spliterash:spring-spigot:1.0.6")
    compileOnly("ru.melonhell.nmsentitylib:NmsEntityLib:1.0.2")

    compileOnly("ru.melonhell.uma:uma-bukkit-external:1.0.0-SNAPSHOT")
}

tasks {
    shadowJar {
        archiveBaseName.set(rootProject.name)
        archiveClassifier.set("bukkit")
        minimize()

        dependencies {
            rootProject.allprojects.forEach {
                include(dependency(it))
            }
        }
    }
    assemble.get().dependsOn(shadowJar)
}