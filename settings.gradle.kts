enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

//dependencyResolutionManagement {
//    repositories {
//        mavenCentral()
//        maven("https://maven.melonhell.ru/public/")
//        maven {
//            url = uri("https://maven.melonhell.ru/private/")
//            credentials {
//                username = findProperty("MELONHELL_REPO_USR")?.toString()
//                password = findProperty("MELONHELL_REPO_PSW")?.toString()
//            }
//        }
//
//        maven("https://jitpack.io/") {
//            name = "jitpack"
//            content { includeGroupByRegex("com\\.github\\..*") }
//        }
//        maven("https://papermc.io/repo/repository/maven-public/") {
//            name = "papermc"
//        }
//        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") // Spigot API
//        maven("https://repo.aikar.co/content/groups/aikar/") // ACF
//        maven("https://repo.dmulloy2.net/repository/public/") // ProtocolLib
//        maven("https://repo.spliterash.ru/group/")
//    }
//}

rootProject.name = "Animatronics"

include(
    "animatronics-core",
    "animatronics-bukkit",
//    "animatronics-minestom"
)