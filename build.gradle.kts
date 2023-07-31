plugins {
//    alias(libs.plugins.kotlin)
    kotlin("jvm") version "1.9.0"
    `maven-publish`
}

allprojects {
    apply(plugin = "kotlin")
    apply(plugin = "maven-publish")

    group = "ru.melonhell.animatronics"
    version = "4.0.0-SNAPSHOT"

    java {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        withSourcesJar()
    }

    repositories {
        mavenCentral()
        maven("https://maven.melonhell.ru/public/")
        melonhellPrivate()

        maven("https://jitpack.io/")
        maven("https://papermc.io/repo/repository/maven-public/") // Paper API
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") // Spigot API
        maven("https://repo.aikar.co/content/groups/aikar/") // ACF
        maven("https://repo.dmulloy2.net/repository/public/") // ProtocolLib
        maven("https://repo.spliterash.ru/group/")
    }



    tasks.compileKotlin {
        kotlinOptions {
            jvmTarget = "17"
        }
    }

    publishing {
        publications {
            create<MavenPublication>("maven") {
                artifactId = project.name
                from(components["java"])
            }
        }

        repositories {
            mavenLocal()
            melonhellPrivate()
        }
    }
}

fun RepositoryHandler.melonhellPrivate() = maven {
    url = uri("https://maven.melonhell.ru/private/")
    credentials {
        username = findProperty("MELONHELL_REPO_USR")?.toString()
        password = findProperty("MELONHELL_REPO_PSW")?.toString()
    }
}