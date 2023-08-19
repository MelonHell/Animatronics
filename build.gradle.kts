plugins {
    alias(libs.plugins.kotlin.jvm)
    `maven-publish`
}

subprojects {
    apply(plugin = "kotlin")
    apply(plugin = "maven-publish")

    version = "4.0.0-SNAPSHOT"

    repositories {
        mavenCentral()
        maven("https://maven.melonhell.ru/public/")
        melonhellPrivate()

        maven("https://jitpack.io/")
        maven("https://papermc.io/repo/repository/maven-public/") // Paper API
        maven("https://repo.dmulloy2.net/repository/public/") // ProtocolLib
        maven("https://repo.panda-lang.org/releases/") // LiteCommands
    }

    tasks.compileKotlin {
        kotlinOptions {
            jvmTarget = "17"
        }
    }

    tasks.withType<Jar> {
        archiveBaseName = "${rootProject.name}-${project.name}"
    }

    java {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        withSourcesJar()
    }

    publishing {
        publications {
            create<MavenPublication>("maven") {
                groupId = "ru.melonhell.animatronics"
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

fun AuthenticationSupported.melonhellCredentials() = credentials {
    credentials {
        username = extensions.extraProperties["melonhell.username"]?.toString()
        password = extensions.extraProperties["melonhell.password"]?.toString()
    }
}

fun RepositoryHandler.melonhellPrivate() =
    maven("https://maven.melonhell.ru/private/") { melonhellCredentials() }