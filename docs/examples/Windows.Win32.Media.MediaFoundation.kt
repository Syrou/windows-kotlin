@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.runtime.WindowsException
import windows.runtime.checkHresult
import windows.win32.media.mediafoundation.IMFActivate
import windows.win32.media.mediafoundation.MFMediaType_Video
import windows.win32.media.mediafoundation.MFSTARTUP_LITE
import windows.win32.media.mediafoundation.MFShutdown
import windows.win32.media.mediafoundation.MFStartup
import windows.win32.media.mediafoundation.MFTEnumEx
import windows.win32.media.mediafoundation.MFT_CATEGORY_VIDEO_ENCODER
import windows.win32.media.mediafoundation.MFT_ENUM_FLAG_ASYNCMFT
import windows.win32.media.mediafoundation.MFT_ENUM_FLAG_HARDWARE
import windows.win32.media.mediafoundation.MFT_ENUM_FLAG_SORTANDFILTER
import windows.win32.media.mediafoundation.MFT_ENUM_FLAG_SYNCMFT
import windows.win32.media.mediafoundation.MFT_FRIENDLY_NAME_Attribute
import windows.win32.media.mediafoundation.MFT_REGISTER_TYPE_INFO
import windows.win32.media.mediafoundation.MFVideoFormat_H264
import windows.win32.media.mediafoundation.MF_VERSION
import windows.win32.system.com.COINIT_MULTITHREADED
import windows.win32.system.com.CoInitializeEx
import windows.win32.system.com.CoTaskMemFree
import windows.win32.system.com.CoUninitialize

fun main() {
    if (CoInitializeEx(null, COINIT_MULTITHREADED.toUInt()) < 0) {
        println("cannot start COM on this thread")
        return
    }
    if (MFStartup(MF_VERSION, MFSTARTUP_LITE) < 0) {
        println("Media Foundation does not start here")
    } else {
        try {
            val encoders = h264Encoders()
            println("${encoders.size} H.264 encoders, the preferred first:")
            for (name in encoders) println("  $name")
        } catch (e: WindowsException) {
            println("cannot list the encoders: ${e.message}")
        }
        MFShutdown()
    }
    CoUninitialize()
}

fun h264Encoders(): List<String> = memScoped {
    val output = alloc<MFT_REGISTER_TYPE_INFO>()
    MFMediaType_Video.place(output.guidMajorType.ptr)
    MFVideoFormat_H264.place(output.guidSubtype.ptr)
    val flags = MFT_ENUM_FLAG_SYNCMFT or MFT_ENUM_FLAG_ASYNCMFT or MFT_ENUM_FLAG_HARDWARE or MFT_ENUM_FLAG_SORTANDFILTER
    val found = alloc<CPointerVar<COpaquePointerVar>>()
    val count = alloc<UIntVar>()
    checkHresult(MFTEnumEx(MFT_CATEGORY_VIDEO_ENCODER, flags.toUInt(), null, output.ptr, found.ptr, count.ptr))
    val array = found.value ?: return emptyList()
    val encoders = (0 until count.value.toInt()).mapNotNull { array[it]?.let(::IMFActivate) }
    CoTaskMemFree(array)
    try {
        encoders.map(::nameOf)
    } finally {
        encoders.forEach { it.release() }
    }
}

fun nameOf(encoder: IMFActivate): String = memScoped {
    val name = alloc<CPointerVar<UShortVar>>()
    val length = alloc<UIntVar>()
    try {
        encoder.GetAllocatedString(MFT_FRIENDLY_NAME_Attribute, name.ptr, length.ptr)
    } catch (e: WindowsException) {
        return "an encoder with no name"
    }
    val text = name.value!!.toKString()
    CoTaskMemFree(name.value)
    text
}
