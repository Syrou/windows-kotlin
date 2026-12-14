# Kotlin for Windows
A library to make usage of the Windows API, both Win32 and WinRT, easy
on Kotlin Native for target mingwX64.

[![Kotlin](https://img.shields.io/badge/kotlin-2.4.21-blue.svg?logo=kotlin)](http://kotlinlang.org)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.syrou/windows.svg)](https://central.sonatype.com/artifact/io.github.syrou/windows)

It covers all of Windows, every namespace Microsoft describes in its metadata.
The code is generated from that metadata and committed to this repository,
so you only need Gradle and Kotlin Native to use it, or to build it yourself.

# Dependencies
You don't need to install anything extra, no msys2 and no headers.
Every function is looked up in its DLL the first time you call it.

Each Windows namespace is its own artifact, so you only download what you use.
`Windows.Graphics.Capture` is `windows-graphics-capture` and
`Windows.Win32.Media.MediaFoundation` is `windows-win32-media-mediafoundation`.
Put the ones you need into your gradle mingwX64 dependencies, Gradle takes care
of what they depend on. If you wish to have everything, use
`io.github.syrou:windows`.

Namespaces that need each other share one module. When a namespace moves into
another module, its old artifact is still published, with no code of its own
and a dependency on the module that holds the namespace now, so your build
keeps working.

The packages are named the same way, `Windows.Data.Json` is `windows.data.json`,
so Microsoft's own documentation on learn.microsoft.com applies as it is.

In order to try the examples below, create a project with these three files.
`settings.gradle.kts`:

```kotlin
rootProject.name = "hello-windows"
```

`build.gradle.kts`, with the dependencies of the example you want to try:

```kotlin
plugins {
    kotlin("multiplatform") version "2.4.21"
}

repositories {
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
```

and put the example in `src/mingwX64Main/kotlin/Main.kt`. Then run it with gradle
(or `./gradlew` if your project has a wrapper):

```shell
$ gradle runDebugExecutableMingwX64
```

# Usage
Win32 functions are called the same way as in C. This opens a message box:

```kotlin
implementation("io.github.syrou:windows-win32-ui-windowsandmessaging:2026.12.14.1")
```

```kotlin
@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.wcstr
import windows.win32.ui.windowsandmessaging.MB_ICONINFORMATION
import windows.win32.ui.windowsandmessaging.MB_OK
import windows.win32.ui.windowsandmessaging.MessageBoxW

fun main() {
    MessageBoxW(null, "Hello from Kotlin Native".wcstr, "Kotlin for Windows".wcstr, MB_OK or MB_ICONINFORMATION)
}
```

WinRT classes are normal Kotlin classes and take and return Kotlin strings.
This reads some JSON:

```kotlin
implementation("io.github.syrou:windows-data-json:2026.12.14.1")
```

```kotlin
import windows.data.json.JsonObject

fun main() {
    val json = JsonObject.parse("""{"name": "windows-kotlin", "stars": 5}""")!!
    println(json.getNamedString("name"))
    println(json.getNamedNumber("stars"))
    json.release()
}
```

Windows objects are reference counted, remember to call `release()` when you
are done with them.

WinRT's vectors and iterables are Kotlin `Iterable`s, so `for (gamepad in
Gamepad.gamepads ?: return)`, `gamepads[0u]` and `gamepads.filterNotNull()`
work as on any collection, and a map answers `key in map`.

Win32 and WinRT are often used together. This captures one frame of your
primary screen with `Windows.Graphics.Capture`, using a Direct3D 11 device
and a monitor handle from Win32:

```kotlin
implementation("io.github.syrou:windows-graphics-capture:2026.12.14.1")
implementation("io.github.syrou:windows-graphics-directx:2026.12.14.1")
implementation("io.github.syrou:windows-win32-graphics-direct3d:2026.12.14.1")
implementation("io.github.syrou:windows-win32-graphics-direct3d11:2026.12.14.1")
implementation("io.github.syrou:windows-win32-graphics-dxgi:2026.12.14.1")
implementation("io.github.syrou:windows-win32-graphics-gdi:2026.12.14.1")
implementation("io.github.syrou:windows-win32-system-winrt-direct3d11:2026.12.14.1")
implementation("io.github.syrou:windows-win32-system-winrt-graphics-capture:2026.12.14.1")
implementation("io.github.syrou:windows-win32-ui-windowsandmessaging:2026.12.14.1")
```

```kotlin
@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.COpaquePointerVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import platform.windows.Sleep
import windows.graphics.capture.Direct3D11CaptureFramePool
import windows.graphics.capture.GraphicsCaptureItem
import windows.graphics.directx.DirectXPixelFormat
import windows.runtime.Inspectable
import windows.runtime.activationFactory
import windows.runtime.checkHresult
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_HARDWARE
import windows.win32.graphics.direct3d11.D3D11CreateDevice
import windows.win32.graphics.direct3d11.D3D11_CREATE_DEVICE_BGRA_SUPPORT
import windows.win32.graphics.direct3d11.D3D11_SDK_VERSION
import windows.win32.graphics.direct3d11.ID3D11Device
import windows.win32.graphics.dxgi.IDXGIDevice
import windows.win32.graphics.gdi.MONITOR_DEFAULTTOPRIMARY
import windows.win32.graphics.gdi.MonitorFromWindow
import windows.win32.system.winrt.direct3d11.CreateDirect3D11DeviceFromDXGIDevice
import windows.win32.system.winrt.graphics.capture.IGraphicsCaptureItemInterop
import windows.win32.ui.windowsandmessaging.GetDesktopWindow

fun main() {
    val device = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(D3D11CreateDevice(null, D3D_DRIVER_TYPE_HARDWARE, null, D3D11_CREATE_DEVICE_BGRA_SUPPORT, null, 0u, D3D11_SDK_VERSION, out.ptr, null, null))
        ID3D11Device(out.value!!)
    }
    val dxgi = IDXGIDevice(device.queryInterface(IDXGIDevice.IID))
    val direct3d = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(CreateDirect3D11DeviceFromDXGIDevice(dxgi.ptr, out.ptr))
        Inspectable(out.value!!)
    }
    dxgi.release()

    val interop = IGraphicsCaptureItemInterop(
        activationFactory("Windows.Graphics.Capture.GraphicsCaptureItem", IGraphicsCaptureItemInterop.IID)
    )
    val item = memScoped {
        val out = alloc<COpaquePointerVar>()
        val monitor = MonitorFromWindow(GetDesktopWindow(), MONITOR_DEFAULTTOPRIMARY)
        checkHresult(interop.CreateForMonitor(monitor, GraphicsCaptureItem.IID.getPointer(this), out.ptr))
        GraphicsCaptureItem(out.value!!)
    }
    interop.release()

    val pool = Direct3D11CaptureFramePool.createFreeThreaded(direct3d, DirectXPixelFormat.B8G8R8A8UIntNormalized, 2, item.size)!!
    val session = pool.createCaptureSession(item)!!
    session.startCapture()

    var frame = pool.tryGetNextFrame()
    var waited = 0
    while (frame == null && waited < 3000) {
        Sleep(10u)
        waited += 10
        frame = pool.tryGetNextFrame()
    }
    if (frame == null) {
        println("no frame arrived")
    } else {
        val size = frame.contentSize
        println("captured a ${size.width} x ${size.height} frame of the primary screen")
        frame.close()
        frame.release()
    }

    session.close()
    pool.close()
    session.release()
    pool.release()
    item.release()
    direct3d.release()
    device.release()
}
```

# Samples
`samples/screen-recorder` is a normal Kotlin Native gradle project that records
a window, or the whole screen, to an MP4 file. It uses `Windows.Graphics.Capture`,
Direct3D 11 and the Media Foundation sink writer:

```shell
$ cd samples/screen-recorder
$ gradle linkReleaseExecutableMingwX64
$ build/bin/mingwX64/releaseExecutable/screen-recorder.exe --window "Untitled - Notepad" --seconds 10 --out notepad.mp4
$ build/bin/mingwX64/releaseExecutable/screen-recorder.exe --screen --fps 60
```

# Building
`windows/` holds the generated code, one folder per artifact, and
`windows/modules.txt` lists them with their namespaces and what they depend on.
`published.txt` lists every artifact ever published with the packages it held.
A publication that adds to it refuses to go ahead until it is committed.
`runtime/` is the hand-written part every module calls, `metadata/` reads
Windows' `.winmd` files and `bindgen/` turns them into `windows/`.

Gradle builds and publishes all of it into `build/repo`:

```shell
$ gradle publish -Pversion=2026.12.14.1
```

You only need to generate the code again for a newer Windows SDK. Change the
two NuGet packages and their sha256 in `build.gradle.kts`, then run

```shell
$ gradle generate
```

It downloads the packages, checks them, links bindgen and writes `windows/`
from scratch.

bindgen puts every namespace under the package `windows`, so
`Windows.Win32.UI.Accessibility` becomes `windows.win32.ui.accessibility` in
the module `windows-win32-ui-accessibility`. `--package ROOT` puts them under
ROOT instead and names the modules after it, when you run the bindgen that
`gradle generate` links yourself. The code it writes still calls
the runtime in `windows.runtime`.

# License
Licensed under either of the [Apache License, Version 2.0](LICENSE-APACHE) or
the [MIT license](LICENSE-MIT), at your option.
