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
        "ProtocolLib",
        "NoteBlockAPI",
        "NmsEntityLib"
    )
}

dependencies {
    api(projects.animatronicsCore)

    compileOnly(libs.paper.api)

    api(libs.survival.platform.bukkit)

    api(libs.litecommands.bukkit.adventure)

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0")
    compileOnly("ru.melonhell.nmsentitylib:NmsEntityLib:1.0.3")
}

tasks {
    shadowJar {
        dependencies {
            rootProject.allprojects.forEach { include(dependency(it)) }
        }
    }
    assemble.get().dependsOn(shadowJar)
}