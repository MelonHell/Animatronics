dependencies {
    api(libs.kotlinx.coroutines.core)
    api(libs.kotlinx.coroutines.jdk8)

    api(libs.cloud.core)
    api(libs.cloud.annotations)

    api("com.google.inject:guice:7.0.0")
    api("jakarta.annotation:jakarta.annotation-api:2.1.1")

    api("org.apache.commons:commons-geometry-euclidean:1.0")

    api("ru.melonhell.skinlib:SkinLib:1.1.0-SNAPSHOT")
    api("ru.melonhell.datalib:DataLib:1.0.0-SNAPSHOT")
}