pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.spliterash.ru/group/")
    }
}

rootProject.name = "Animatronics"

include(
    "core",
    "impl-bukkit",
    "impl-minestom"
)