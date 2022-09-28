import com.github.jengelman.gradle.plugins.shadow.tasks.ConfigureShadowRelocation

plugins {
    id("com.github.johnrengelman.shadow")
    id("net.minecrell.plugin-yml.bukkit") version "0.5.2"
}

dependencies {
//    compileOnly fileTree(include: ["*.jar"], dir: "../libs")
//    implementation fileTree(include: ["*.jar"], dir: "impl")
    compileOnly("org.spigotmc:spigot:1.16.5-R0.1-SNAPSHOT")
    compileOnly("com.github.koca2000:NoteBlockAPI:1.6.1")
    compileOnly("ru.spliterash:spring-spigot:1.0.2")
    compileOnly("com.comphenix.protocol:ProtocolLib:4.7.0")

    compileOnly("ru.melonhell:melon-packet-lib:1.0-SNAPSHOT")

    implementation("co.aikar:acf-paper:0.5.1-SNAPSHOT")
    implementation("de.exlll:configlib-bukkit:2.2.0")

    implementation("org.apache.commons:commons-math3:3.6.1")
    implementation("org.apache.httpcomponents:httpclient:4.5.13")
    implementation("org.apache.httpcomponents:httpmime:4.5.13")
}

bukkit {
    main = "ru.melonhell.animatronics.init.AnimatronicsPlugin"
    apiVersion = "1.13"
    authors = listOf("MelonHell")
    depend = listOf("SpringSpigot", "MelonPacketLib", "ProtocolLib")
    softDepend = listOf("NoteBlockAPI", "SyncEngine")
}

tasks {
    register<ConfigureShadowRelocation>("relocateShadowJar") {
        target = shadowJar.get()
        prefix = "ru.melonhell.animatronics.libs"
    }

    shadowJar {
        dependsOn("relocateShadowJar")
        archiveClassifier.set("")
        minimize()
    }

    jar {
        dependsOn(shadowJar)
        destinationDirectory.set(rootProject.buildDir)
    }
}