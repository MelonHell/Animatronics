import ru.spliterash.shadowkotlinrelocate.shadowjar.kotlinRelocate

plugins {
    kotlin("jvm") version "1.7.20"
    id("com.github.johnrengelman.shadow") version "7.1.2"
    id("ru.spliterash.shadow-kotlin-relocate") version "1.0.0"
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
        maven("https://jitpack.io/")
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
        compileOnly("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.7.20")
        compileOnly("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4")
        compileOnly("org.jetbrains.kotlinx:kotlinx-coroutines-jdk8:1.6.4")

        compileOnly("org.springframework:spring-context:6.0.3")
        compileOnly("javax.annotation:javax.annotation-api:1.3.2")

        compileOnly("org.apache.commons:commons-geometry-euclidean:1.0")
        compileOnly("com.google.guava:guava:31.1-jre")
        compileOnly("org.apache.httpcomponents:httpclient:4.5.14")
        compileOnly("org.apache.httpcomponents:httpmime:4.5.14")

        compileOnly("com.fasterxml.jackson.core:jackson-core:2.14.0")
        compileOnly("com.fasterxml.jackson.core:jackson-databind:2.14.0")
        compileOnly("com.fasterxml.jackson.module:jackson-module-kotlin:2.14.0")
        compileOnly("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.14.0")
        compileOnly("com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.14.0")

        implementation("ru.melonhell:SkinLib:1.0.0") { isTransitive = false }

        implementation("ru.spliterash:sql-database-sqlite-simple:1.0.0-SNAPSHOT")
        implementation("ru.spliterash:sql-database-mysql-simple:1.0.0-SNAPSHOT")
    }
}

subprojects.forEach {
    dependencies.api(it)
}

configure(allprojects - project(":core")) {
    dependencies.api(project(":core"))
}

tasks {
    shadowJar {
        val shadowPath = "ru.melonhell.animatronics2.libs."
        kotlinRelocate("cloud.commandframework", shadowPath + "cloud.commandframework")
        kotlinRelocate("io.leangen.geantyref", shadowPath + "leangen.geantyref")
        kotlinRelocate("ru.spliterash.utils.database", shadowPath + "spliterash.database")
        archiveVersion.set("")
        archiveClassifier.set("")
        minimize()
    }
    assemble.get().dependsOn(relocateKotlinMetadata)
    jar.get().enabled = false
}