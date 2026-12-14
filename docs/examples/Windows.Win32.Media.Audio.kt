@file:OptIn(ExperimentalForeignApi::class)

import kotlin.math.roundToInt
import kotlinx.cinterop.*
import windows.runtime.WindowsException
import windows.runtime.checkHresult
import windows.win32.media.audio.IMMDevice
import windows.win32.media.audio.IMMDeviceEnumerator
import windows.win32.media.audio.MMDeviceEnumerator
import windows.win32.media.audio.eConsole
import windows.win32.media.audio.eRender
import windows.win32.media.audio.endpoints.IAudioEndpointVolume
import windows.win32.system.com.CLSCTX_ALL
import windows.win32.system.com.COINIT_MULTITHREADED
import windows.win32.system.com.CoCreateInstance
import windows.win32.system.com.CoInitializeEx
import windows.win32.system.com.CoUninitialize

fun main() {
    if (CoInitializeEx(null, COINIT_MULTITHREADED.toUInt()) < 0) {
        println("cannot start COM on this thread")
        return
    }
    try {
        println(speakerVolume())
    } catch (e: WindowsException) {
        println("cannot read the volume: ${e.message}")
    }
    CoUninitialize()
}

fun speakerVolume(): String = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(CoCreateInstance(MMDeviceEnumerator, null, CLSCTX_ALL, IMMDeviceEnumerator.IID, out.ptr))
    val devices = IMMDeviceEnumerator(out.value!!)
    try {
        devices.GetDefaultAudioEndpoint(eRender, eConsole, out.ptr)
    } finally {
        devices.release()
    }
    val speakers = IMMDevice(out.value!!)
    try {
        speakers.Activate(IAudioEndpointVolume.IID, CLSCTX_ALL, null, out.ptr)
    } finally {
        speakers.release()
    }
    val volume = IAudioEndpointVolume(out.value!!)
    try {
        val level = alloc<FloatVar>()
        val muted = alloc<IntVar>()
        volume.GetMasterVolumeLevelScalar(level.ptr)
        volume.GetMute(muted.ptr)
        "the speakers are at ${(level.value * 100).roundToInt()}%" + if (muted.value != 0) ", muted" else ""
    } finally {
        volume.release()
    }
}
