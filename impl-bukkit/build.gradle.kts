import ru.spliterash.shadowkotlinrelocate.shadowjar.kotlinRelocate

plugins {
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
    id("com.github.johnrengelman.shadow") version "7.1.2"
    id("ru.spliterash.shadow-kotlin-relocate") version "1.0.0"
}

bukkit {
    name = rootProject.name
    main = "ru.melonhell.animatronics.bukkit.app.AnimatronicsBukkitPlugin"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("SpringSpigot", "ProtocolLib", "MelonCore", "CosmeticsCore")
    softDepend = listOf("NoteBlockAPI")
    libraries = listOf(
        "org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.7.22",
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
        "com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.14.0",

        "cloud.commandframework:cloud-paper:1.8.2",
        "cloud.commandframework:cloud-annotations:1.8.2"
    )
}

dependencies {
    compileOnly("com.destroystokyo.paper:paper-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("org.spigotmc:spigot:1.16.5-R0.1-SNAPSHOT")

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0")

    compileOnly("ru.spliterash:spring-spigot:1.0.6")
    compileOnly("ru.melonhell:MelonCore:1.0.0")

    // Бля ну тут крч это ну крч косметикскор путь к жарнику впихуйнуть надо
    compileOnly(files("E:/Games_old/Minecraft/Servers/AnimXMine/plugins/CosmeticsCore_1.2.2f.jar"))

    implementation("cloud.commandframework:cloud-paper:1.8.0")
}

tasks {
    shadowJar {
        val shadowPath = "ru.melonhell.animatronics.libs."
        kotlinRelocate("ru.spliterash.utils.database", shadowPath + "spliterash.database")
        kotlinRelocate("ru.melonhell.skinlib", shadowPath + "melonhell.skinlib")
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
    jar.get().enabled = false
}