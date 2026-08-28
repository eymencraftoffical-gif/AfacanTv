plugins {
    kotlin("jvm") version "1.9.22"
    id("com.lagradost.cloudstream3.gradle") version "3.0.0"
}

cloudstream {
    setRepoUrl("https://github.com/eymencraftoffical-gif/AfacanTv")
    iconUrl = "https://raw.githubusercontent.com/eymencraftoffical-gif/AfacanTv/main/icon.png"
    authors = listOf("eymencraftoffical-gif")
    description = "AfacanTv Cloudstream eklenti paketi."
}

dependencies {
    compileOnly("com.lagradost:cloudstream3:pre-release")
}
