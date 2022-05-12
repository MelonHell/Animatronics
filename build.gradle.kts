plugins {
    java
    id("io.freefair.lombok") version "6.3.0"
    id("com.github.johnrengelman.shadow") version "7.1.2"
    id("org.jetbrains.kotlin.jvm") version "1.7.0-Beta"
}

allprojects {
    apply(plugin = "java")
    apply(plugin = "io.freefair.lombok")

    group = "ru.melonhell"
    version = "SNAPSHOT"

    repositories {
        mavenLocal()
        mavenCentral()
        maven {
            name = "spigotmc-repo"
            url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        }
        maven {
            name = "sonatype"
            url = uri("https://oss.sonatype.org/content/groups/public/")
        }
        maven { // NoteBlockAPI
            url = uri("https://jitpack.io")
        }
        maven { // ACF
            url = uri("https://repo.aikar.co/content/groups/aikar/")
        }
        maven {
            name = "spliterashGroup"
            url = uri("https://nexus.spliterash.ru/repository/group/")
        }
        maven {
            name = "spliterashPrivate"
            url = uri("https://nexus.spliterash.ru/repository/group-private/")
            credentials(PasswordCredentials::class)
        }
    }

    tasks.withType<Jar>().configureEach {
        destinationDirectory.set(file("${rootDir}/jars"))
        archiveVersion.set("")
    }
}

tasks {
    jar {
        enabled = false
    }
    clean {
        file("${rootDir}/jars").deleteRecursively()
    }
}

gradle.buildFinished {
    project.buildDir.deleteRecursively()
}