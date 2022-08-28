plugins {
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
}

dependencies {
    compileOnly(project(":Animatronics"))
    compileOnly("org.spigotmc:spigot-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("ru.spliterash:spring-spigot:1.0.0")
}

bukkit {
    main = "ru.wbjh.striptizersha.Main"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("Animatronics", "SpringSpigot")
}
