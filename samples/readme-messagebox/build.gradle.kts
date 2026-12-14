plugins {
    kotlin("multiplatform") version "2.4.21"
}

repositories {
    providers.gradleProperty("winrtRepo").orNull?.let { maven { url = uri(it) } }
    mavenCentral()
}

kotlin {
    mingwX64 {
        binaries {
            executable()
        }
    }
    sourceSets {
        mingwX64Main {
            dependencies {
                implementation("io.github.syrou:windows-win32-ui-windowsandmessaging:2026.12.14.1")
            }
        }
    }
}
