plugins {
    kotlin("jvm") version "1.9.0"
    kotlin("plugin.spring") version "1.9.0"
    `maven-publish`
}

allprojects {
    apply(plugin = "kotlin")
    apply(plugin = "maven-publish")
    apply(plugin = "org.jetbrains.kotlin.plugin.spring")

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

    dependencies {
        implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.0")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.1")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-jdk8:1.7.1")

        implementation("org.springframework:spring-context:6.0.9")
        implementation("javax.annotation:javax.annotation-api:1.3.2")

        implementation("org.apache.commons:commons-geometry-euclidean:1.0")

        implementation("com.fasterxml.jackson.core:jackson-core:2.15.1")
        implementation("com.fasterxml.jackson.core:jackson-databind:2.15.1")
        implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.1")
        implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.15.1")

        implementation("ru.melonhell.skinlib:SkinLib:1.1.0-SNAPSHOT")
        implementation("ru.melonhell.datalib:DataLib:1.0.0-SNAPSHOT")

        implementation("org.jetbrains.exposed:exposed-core:0.40.1")
        implementation("org.jetbrains.exposed:exposed-dao:0.40.1")
        implementation("org.jetbrains.exposed:exposed-jdbc:0.40.1")

        implementation("ru.melonhell.uma:uma-common-internal:1.0.0-SNAPSHOT")

    }

    tasks.compileKotlin {
        kotlinOptions {
            jvmTarget = "17"
        }
    }

    publishing {
        publications {
            create<MavenPublication>("maven") {
                artifactId = "animatronics-${project.name}"
                from(components["java"])
            }
        }

        repositories {
            mavenLocal()
            melonhellPrivate()
        }
    }
}

configure(allprojects - project(":animatronics-core")) {
    dependencies.api(project(":animatronics-core"))
}

fun RepositoryHandler.melonhellPrivate() = maven {
    url = uri("https://maven.melonhell.ru/private/")
    credentials {
        username = findProperty("MELONHELL_REPO_USR")?.toString()
        password = findProperty("MELONHELL_REPO_PSW")?.toString()
    }
}