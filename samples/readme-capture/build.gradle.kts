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
                implementation("io.github.syrou:windows-graphics-capture:2026.12.14.1")
                implementation("io.github.syrou:windows-graphics-directx:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-graphics-direct3d:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-graphics-direct3d11:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-graphics-dxgi:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-graphics-gdi:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-system-winrt-direct3d11:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-system-winrt-graphics-capture:2026.12.14.1")
                implementation("io.github.syrou:windows-win32-ui-windowsandmessaging:2026.12.14.1")
            }
        }
    }
}
