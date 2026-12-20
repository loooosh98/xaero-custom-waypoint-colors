plugins {
    id("net.fabricmc.fabric-loom") version "1.19.7" apply false
}

extra["MINECRAFT_VERSION"]     = "26.4"
extra["FABRIC_LOADER_VERSION"] = "0.20.1"
extra["FABRIC_API_VERSION"]    = "0.169.2+26.4"

extra["MINIMAP_VERSION"]       = "26.6.4"
extra["WORLDMAP_VERSION"]      = "1.47.5"
extra["MODMENU_VERSION"]       = "22.0.0-rc.1"

extra["MOD_VERSION"]           = "1.0.7-26.4"
extra["MAVEN_GROUP"]           = "com.xaerocustomcolors"
extra["ARCHIVE_NAME"]          = "xaero-custom-waypoint-colors"

subprojects {
    apply(plugin = "java")

    val MOD_VERSION: String by rootProject.extra
    val MAVEN_GROUP: String by rootProject.extra

    group = MAVEN_GROUP
    version = MOD_VERSION

    repositories {
        maven("https://maven.fabricmc.net/")
        maven("https://api.modrinth.com/maven")
    }

    tasks.withType<JavaCompile>().configureEach {
        options.release.set(25)
    }

    extensions.configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }
}
