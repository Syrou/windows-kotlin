@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.runtime.WindowsException
import windows.runtime.checkHresult
import windows.win32.devices.functiondiscovery.PKEY_Device_FriendlyName
import windows.win32.media.audio.DEVICE_STATE_ACTIVE
import windows.win32.media.audio.IMMDevice
import windows.win32.media.audio.IMMDeviceCollection
import windows.win32.media.audio.IMMDeviceEnumerator
import windows.win32.media.audio.MMDeviceEnumerator
import windows.win32.media.audio.eRender
import windows.win32.system.com.CLSCTX_ALL
import windows.win32.system.com.COINIT_MULTITHREADED
import windows.win32.system.com.CoCreateInstance
import windows.win32.system.com.CoInitializeEx
import windows.win32.system.com.CoUninitialize
import windows.win32.system.com.STGM_READ
import windows.win32.system.com.structuredstorage.PROPVARIANT
import windows.win32.system.com.structuredstorage.PropVariantClear
import windows.win32.system.variant.VT_LPWSTR
import windows.win32.ui.shell.propertiessystem.IPropertyStore

fun main() {
    if (CoInitializeEx(null, COINIT_MULTITHREADED.toUInt()) < 0) {
        println("cannot start COM on this thread")
        return
    }
    try {
        val names = outputDevices()
        if (names.isEmpty()) println("no audio output is active")
        names.forEach(::println)
    } catch (e: WindowsException) {
        println("cannot list the audio outputs: ${e.message}")
    }
    CoUninitialize()
}

fun outputDevices(): List<String> = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(CoCreateInstance(MMDeviceEnumerator, null, CLSCTX_ALL, IMMDeviceEnumerator.IID, out.ptr))
    val enumerator = IMMDeviceEnumerator(out.value!!)
    try {
        enumerator.EnumAudioEndpoints(eRender, DEVICE_STATE_ACTIVE, out.ptr)
    } finally {
        enumerator.release()
    }
    val devices = IMMDeviceCollection(out.value!!)
    try {
        val count = alloc<UIntVar>()
        devices.GetCount(count.ptr)
        List(count.value.toInt()) { i ->
            devices.Item(i.toUInt(), out.ptr)
            friendlyName(IMMDevice(out.value!!))
        }
    } finally {
        devices.release()
    }
}

fun friendlyName(device: IMMDevice): String = memScoped {
    val out = alloc<COpaquePointerVar>()
    try {
        device.OpenPropertyStore(STGM_READ, out.ptr)
    } finally {
        device.release()
    }
    val properties = IPropertyStore(out.value!!)
    try {
        val value = alloc<PROPVARIANT>()
        properties.GetValue(PKEY_Device_FriendlyName, value.ptr)
        try {
            val fields = value.Anonymous.Anonymous
            if (fields.vt == VT_LPWSTR) fields.Anonymous.pwszVal!!.reinterpret<UShortVar>().toKString() else "an output with no name"
        } finally {
            PropVariantClear(value.ptr)
        }
    } finally {
        properties.release()
    }
}
