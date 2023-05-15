import ru.spliterash.shadowkotlinrelocate.shadowjar.kotlinRelocate

plugins {
    id("net.minecrell.plugin-yml.paper") version "0.6.0-SNAPSHOT"
    id("com.github.johnrengelman.shadow") version "7.1.2"
    id("ru.spliterash.shadow-kotlin-relocate") version "1.0.0"
}

paper {
    name = rootProject.name
    main = "ru.melonhell.animatronics.bukkit.app.AnimatronicsBukkitPlugin"
    apiVersion = "1.19"
    authors = listOf("MelonHell")

    depends {
        register("GlobalLibraryLoader")
        register("Uma")
        register("SpringSpigot")
        register("ProtocolLib")
        register("NoteBlockAPI")
        register("NmsEntityLib")
    }

    loadAfter {
        register("GlobalLibraryLoader")
        register("Uma")
        register("SpringSpigot")
        register("ProtocolLib")
        register("NoteBlockAPI")
        register("NmsEntityLib")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.19.4-R0.1-SNAPSHOT")

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0-SNAPSHOT")

    compileOnly("ru.spliterash:spring-spigot:1.0.6")
    compileOnly("ru.melonhell:NmsEntityLib:1.0.2")

    compileOnly("ru.melonhell.uma:uma-bukkit-external:1.0.0-SNAPSHOT")
}

tasks {
    shadowJar {
        val shadowPath = "ru.melonhell.animatronics.libs"
        kotlinRelocate("ru.spliterash.utils.database", "$shadowPath.spliterash.database")
//        kotlinRelocate("ru.melonhell.skinlib", "$shadowPath.melonhell.skinlib")
        archiveBaseName.set(rootProject.name)
        archiveClassifier.set("bukkit")
        minimize()

        dependencies {
            rootProject.allprojects.forEach {
                include(dependency(it))
            }

            include(dependency("ru.melonhell:SkinLib"))

            include(dependency("ru.spliterash:sql-database-base"))
            include(dependency("ru.spliterash:sql-database-jdbc"))
            include(dependency("ru.spliterash:sql-database-sqlite-abstract"))
            include(dependency("ru.spliterash:sql-database-sqlite-simple"))
            include(dependency("ru.spliterash:sql-database-mysql-abstract"))
            include(dependency("ru.spliterash:sql-database-mysql-simple"))
        }
    }
    assemble.get().dependsOn(relocateKotlinMetadata)
}