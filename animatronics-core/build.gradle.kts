dependencies {
    api(libs.kotlinx.coroutines.core)
    api(libs.kotlinx.coroutines.jdk8)

    api(libs.cloud.core)
    api(libs.cloud.annotations)

    api("com.google.inject:guice:7.0.0")
    api("jakarta.annotation:jakarta.annotation-api:2.1.1")

    api("org.apache.commons:commons-geometry-euclidean:1.0")

    api("com.fasterxml.jackson.core:jackson-core:2.15.1")
    api("com.fasterxml.jackson.core:jackson-databind:2.15.1")
    api("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.1")
    api("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.15.1")

    api("ru.melonhell.skinlib:SkinLib:1.1.0-SNAPSHOT")
    api("ru.melonhell.datalib:DataLib:1.0.0-SNAPSHOT")

    api("org.jetbrains.exposed:exposed-core:0.40.1")
    api("org.jetbrains.exposed:exposed-dao:0.40.1")
    api("org.jetbrains.exposed:exposed-jdbc:0.40.1")

//    api("ru.melonhell.uma:uma-common-internal:1.0.0-SNAPSHOT")
}