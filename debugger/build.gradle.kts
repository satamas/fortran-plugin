plugins {
    id("org.jetbrains.intellij.platform.module")
    alias(libs.plugins.kotlin)
}

kotlin {
    jvmToolchain(25)
}

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        val version = providers.gradleProperty("clionVersion")
        bundledPlugins("com.intellij.clion")
        clion(version) {
            useInstaller = !version.get().contains("EAP")
        }
    }
    implementation(project(":core"))
}