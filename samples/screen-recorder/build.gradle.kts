plugins {
    kotlin("multiplatform") version "2.4.21"
}

val winrt = providers.gradleProperty("winrtVersion").get()

repositories {
    providers.gradleProperty("winrtRepo").orNull?.let { maven { url = uri(it) } }
    mavenCentral()
}

kotlin {
    mingwX64 {
        binaries {
            executable {
                entryPoint = "recorder.main"
            }
        }
    }
    sourceSets {
        mingwX64Main {
            dependencies {
                implementation("io.github.syrou:windows-graphics-capture:$winrt")
                implementation("io.github.syrou:windows-graphics-directx:$winrt")
                implementation("io.github.syrou:windows-win32-graphics-direct3d:$winrt")
                implementation("io.github.syrou:windows-win32-graphics-direct3d10:$winrt")
                implementation("io.github.syrou:windows-win32-graphics-direct3d11:$winrt")
                implementation("io.github.syrou:windows-win32-graphics-dxgi:$winrt")
                implementation("io.github.syrou:windows-win32-media-mediafoundation:$winrt")
                implementation("io.github.syrou:windows-win32-system-winrt-direct3d11:$winrt")
                implementation("io.github.syrou:windows-win32-system-winrt-graphics-capture:$winrt")
                implementation("io.github.syrou:windows-win32-ui-windowsandmessaging:$winrt")
            }
        }
    }
}
