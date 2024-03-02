plugins {
    kotlin("jvm") version "1.7.22"
    kotlin("plugin.spring") version "1.7.22"
    `maven-publish`
}

allprojects {
    apply(plugin = "kotlin")
    apply(plugin = "maven-publish")
    apply(plugin = "org.jetbrains.kotlin.plugin.spring")

    group = "ru.melonhell.animatronics"
    version = "3.0.0-SNAPSHOT"

    java {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        withSourcesJar()
    }

    repositories {
        mavenLocal()
        mavenCentral()
        maven("https://jitpack.io/")
        maven("https://repo.codemc.io/repository/nms-local/") // NMS
        maven("https://papermc.io/repo/repository/maven-public/") // Paper API
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") // Spigot API
        maven("https://repo.aikar.co/content/groups/aikar/") // ACF
        maven("https://repo.dmulloy2.net/repository/public/") // ProtocolLib
        maven {
            url = uri("https://repo.spliterash.ru/all/")
            credentials {
                username = findProperty("SPLITERASH_NEXUS_USR")?.toString()
                password = findProperty("SPLITERASH_NEXUS_PSW")?.toString()
            }
        }
    }

    dependencies {
        implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.7.20")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-jdk8:1.6.4")

        implementation("org.springframework:spring-context:6.0.3")
        implementation("javax.annotation:javax.annotation-api:1.3.2")

        implementation("org.apache.commons:commons-geometry-euclidean:1.0")

        implementation("com.fasterxml.jackson.core:jackson-core:2.14.0")
        implementation("com.fasterxml.jackson.core:jackson-databind:2.14.0")
        implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.14.0")
        implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.14.0")
        implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.14.0")

        implementation("cloud.commandframework:cloud-core:1.8.2")
        implementation("cloud.commandframework:cloud-annotations:1.8.2")

        implementation("ru.melonhell:SkinLib:1.0.0")

        implementation("ru.spliterash:sql-database-sqlite-simple:1.0.0-SNAPSHOT")
        implementation("ru.spliterash:sql-database-mysql-simple:1.0.0-SNAPSHOT")
    }

    java.withSourcesJar()
    publishing {
        publications {
            create<MavenPublication>("maven") {
                artifactId = "animatronics-${project.name}"
                from(components["java"])
            }
        }

        repositories {
            mavenLocal()
            maven {
                name = "repo.spliterash"
                url = uri("https://repo.spliterash.ru/" + rootProject.name)
                credentials {
                    username = findProperty("SPLITERASH_NEXUS_USR")?.toString()
                    password = findProperty("SPLITERASH_NEXUS_PSW")?.toString()
                }
            }
        }
    }
}

configure(allprojects - project(":core")) {
    dependencies.api(project(":core"))
}

tasks.jar.get().enabled = false
