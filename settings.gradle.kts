pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://jitpack.io")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "AfacanTv"

include(":InternetArchiveProvider")
include(":YoutubeProvider")
include(":DailymotionProvider")
include(":TwitchProvider")
include(":InvidiousProvider")
