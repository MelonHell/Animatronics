plugins {
    kotlin("jvm") version "1.7.20"
    id("com.github.johnrengelman.shadow") version "7.1.2"
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
}

bukkit {
    main = "ru.melonhell.animatronics2.app.AnimatronicsPlugin"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("SpringSpigot", "MelonCore", "ProtocolLib")
    softDepend = listOf("NoteBlockAPI")
}

allprojects {
    apply(plugin = "kotlin")

    version = "2.0.0-SNAPSHOT"

    java {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    repositories {
        mavenLocal()
        mavenCentral()
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") // Spigot API
        maven("https://jitpack.io/") // NoteBlockAPI
        maven("https://repo.aikar.co/content/groups/aikar/") // ACF
        maven("https://repo.dmulloy2.net/repository/public/") // ProtocolLib
        maven("https://repo.inventivetalent.org/repository/public/") // MineSkinClient
        maven {
            url = uri("https://nexus.spliterash.ru/repository/all/")
            credentials {
                username = findProperty("SPLITERASH_NEXUS_USR")?.toString()
                password = findProperty("SPLITERASH_NEXUS_PSW")?.toString()
            }
        }
    }
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("ru.spliterash:spring-spigot:1.0.5")
    compileOnly("ru.melonhell:MelonCore:1.0.0")

    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.0.0-SNAPSHOT")

    implementation("co.aikar:acf-paper:0.5.1-SNAPSHOT")
    implementation("de.exlll:configlib-bukkit:2.2.0")
    implementation("com.github.InventivetalentDev:MineskinClient:1.2.4-SNAPSHOT")
    implementation("ru.spliterash:sql-database-sqlite-simple:1.0.0-SNAPSHOT")
    implementation("ru.spliterash:sql-database-mysql-simple:1.0.0-SNAPSHOT")

    implementation("org.apache.commons:commons-geometry-euclidean:1.0")
}

tasks {
    register<com.github.jengelman.gradle.plugins.shadow.tasks.ConfigureShadowRelocation>("relocateShadowJar") {
        target = shadowJar.get()
        prefix = "ru.melonhell.animatronics2.libs"
    }

    shadowJar {
        dependsOn("relocateShadowJar")
        archiveVersion.set("")
        archiveClassifier.set("")
        minimize()
    }
    jar {
        enabled = false
    }
    assemble.get().dependsOn(shadowJar)
}