pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://repo.spliterash.ru/group/")
    }
}

rootProject.name = "Animatronics"

include(
    "core",
    "impl-bukkit"
)