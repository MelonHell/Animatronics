plugins {
    java
    id("io.freefair.lombok") version "6.5.0.3"
    id("com.github.johnrengelman.shadow") version "7.1.2"
}

allprojects {
    apply(plugin = "java")
    apply(plugin = "io.freefair.lombok")

    version = "SNAPSHOT"

    java {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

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
        maven { // ProtocolLib
            url = uri("https://repo.dmulloy2.net/repository/public/")
        }
        maven {
            name = "spliterashPrivate"
            url = uri("https://nexus.spliterash.ru/repository/all/")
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