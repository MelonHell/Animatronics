pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.spliterash.ru/group/")
    }
}

rootProject.name = "Animatronics2"

include(
    "core",
    "impl-bukkit",
    "impl-minestom"
)