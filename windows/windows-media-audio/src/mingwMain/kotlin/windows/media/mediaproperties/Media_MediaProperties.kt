@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.mediaproperties

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAudioEncodingProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioEncodingProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioEncodingProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioEncodingProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaEncodingProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingProperties3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEncodingPropertiesStatics_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics2_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIAudioEncodingPropertiesStatics2_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class AudioEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.AudioEncodingProperties"))
    var bitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioEncodingProperties_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioEncodingProperties_6(ptr, value))
        }
    var channelCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioEncodingProperties_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioEncodingProperties_8(ptr, value))
        }
    var sampleRate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioEncodingProperties_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioEncodingProperties_10(ptr, value))
        }
    var bitsPerSample: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioEncodingProperties_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioEncodingProperties_12(ptr, value))
        }
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(query(this@AudioEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(query(this@AudioEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(query(this@AudioEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(query(this@AudioEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), h0))
        }
    val isSpatial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioEncodingProperties2_6(query(this@AudioEncodingProperties.ptr, guidOf(0xc45d54dau, 0x80bdu, 0x4c23u, 0x80d572d4a181e894uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun copy(): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEncodingProperties3_6(query(this@AudioEncodingProperties.ptr, guidOf(0x87600341u, 0x748cu, 0x4f8du, 0xb0fd10caf08ff087uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62bc7a16u, 0x5cu, 0x4b3bu, 0x8a0b0a090e9687f3uL)
        fun createAac(sampleRate: UInt, channelCount: UInt, bitrate: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics_6(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0xcad332cu, 0xebe9u, 0x4527u, 0xb36de42a13cf38dbuL)), sampleRate, channelCount, bitrate, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createAacAdts(sampleRate: UInt, channelCount: UInt, bitrate: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics_7(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0xcad332cu, 0xebe9u, 0x4527u, 0xb36de42a13cf38dbuL)), sampleRate, channelCount, bitrate, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createMp3(sampleRate: UInt, channelCount: UInt, bitrate: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics_8(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0xcad332cu, 0xebe9u, 0x4527u, 0xb36de42a13cf38dbuL)), sampleRate, channelCount, bitrate, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createPcm(sampleRate: UInt, channelCount: UInt, bitsPerSample: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics_9(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0xcad332cu, 0xebe9u, 0x4527u, 0xb36de42a13cf38dbuL)), sampleRate, channelCount, bitsPerSample, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createWma(sampleRate: UInt, channelCount: UInt, bitrate: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics_10(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0xcad332cu, 0xebe9u, 0x4527u, 0xb36de42a13cf38dbuL)), sampleRate, channelCount, bitrate, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createAlac(sampleRate: UInt, channelCount: UInt, bitsPerSample: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics2_6(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0x7489316fu, 0x77a0u, 0x433du, 0x8ed54040280e8665uL)), sampleRate, channelCount, bitsPerSample, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
        fun createFlac(sampleRate: UInt, channelCount: UInt, bitsPerSample: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEncodingPropertiesStatics2_7(factory("Windows.Media.MediaProperties.AudioEncodingProperties", guidOf(0x7489316fu, 0x77a0u, 0x433du, 0x8ed54040280e8665uL)), sampleRate, channelCount, bitsPerSample, out.ptr))
            out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
        }
    
    }
}

object AudioEncodingQuality {
    const val Auto: Int = 0
    const val High: Int = 1
    const val Medium: Int = 2
    const val Low: Int = 3
}

private fun abiIAv1ProfileIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAv1ProfileIdsStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Av1ProfileIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val mainChromaSubsampling420BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_6(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling420BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_7(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling400BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_8(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling400BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_9(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val highChromaSubsampling444BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_10(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val highChromaSubsampling444BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_11(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling420BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_12(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling400BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_13(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling444BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_14(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling422BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_15(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling422BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_16(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
        val professionalChromaSubsampling422BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAv1ProfileIdsStatics_17(factory("Windows.Media.MediaProperties.Av1ProfileIds", guidOf(0x9105812bu, 0x7c09u, 0x5882u, 0x88a4678008a5174duL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIContainerEncodingProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContainerEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.ContainerEncodingProperties"))
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(query(this@ContainerEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(query(this@ContainerEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(query(this@ContainerEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(query(this@ContainerEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), h0))
        }
    fun copy(): windows.media.mediaproperties.ContainerEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContainerEncodingProperties2_6(query(this@ContainerEncodingProperties.ptr, guidOf(0xb272c029u, 0xae26u, 0x4819u, 0xbaadad7a49b0a876uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.ContainerEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59ac2a57u, 0xb32au, 0x479eu, 0x8a614b7f2e9e7ea0uL)
    }
}

private fun abiIH264ProfileIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIH264ProfileIdsStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class H264ProfileIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val constrainedBaseline: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_6(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val baseline: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_7(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val extended: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_8(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val main: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_9(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val high: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_10(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val high10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_11(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val high422: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_12(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val high444: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_13(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val stereoHigh: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_14(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
        val multiviewHigh: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIH264ProfileIdsStatics_15(factory("Windows.Media.MediaProperties.H264ProfileIds", guidOf(0x38654ca7u, 0x846au, 0x4f97u, 0xa2e5c3a15bbf70fduL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIHevcProfileIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHevcProfileIdsStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HevcProfileIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val mainChromaSubsampling420BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_6(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling420BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_7(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling420BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_8(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling422BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_9(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling422BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_10(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling444BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_11(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling444BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_12(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainChromaSubsampling444BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_13(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val monochromeBitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_14(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val monochromeBitDepth16: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_15(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling420BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_16(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling420BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_17(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling420BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_18(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling422BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_19(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling422BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_20(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling444BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_21(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling444BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_22(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling444BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_23(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainIntraChromaSubsampling444BitDepth16: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_24(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainStillChromaSubsampling420BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_25(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainStillChromaSubsampling444BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_26(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
        val mainStillChromaSubsampling444BitDepth16: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIHevcProfileIdsStatics_27(factory("Windows.Media.MediaProperties.HevcProfileIds", guidOf(0x1e50d280u, 0x2aa7u, 0x53c1u, 0x973f2189fa656f53uL)), out.ptr))
            out.value
        }
    
    }
}

class IMediaEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)
    }
}

private fun abiIImageEncodingProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingProperties_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageEncodingProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingProperties_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageEncodingProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingPropertiesStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingPropertiesStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageEncodingPropertiesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageEncodingPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.ImageEncodingProperties"))
    var width: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageEncodingProperties_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageEncodingProperties_6(ptr, value))
        }
    var height: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIImageEncodingProperties_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIImageEncodingProperties_8(ptr, value))
        }
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(query(this@ImageEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(query(this@ImageEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(query(this@ImageEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(query(this@ImageEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), h0))
        }
    fun copy(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageEncodingProperties2_6(query(this@ImageEncodingProperties.ptr, guidOf(0xc854a2dfu, 0xc923u, 0x469bu, 0xac8e6a9f3c1cd9e3uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78625635u, 0xf331u, 0x4189u, 0xb1c3b48d5ae034f1uL)
        fun createHeif(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics3_6(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0x48f4814du, 0xa2ffu, 0x48dcu, 0x8ea0e90680663656uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
        fun createUncompressed(format: Int): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics2_6(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0xf6c25b29u, 0x3824u, 0x46b0u, 0x956e501329e1be3cuL)), format, out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
        fun createBmp(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics2_7(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0xf6c25b29u, 0x3824u, 0x46b0u, 0x956e501329e1be3cuL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
        fun createJpeg(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics_6(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0x257c68dcu, 0x8b99u, 0x439eu, 0xaa59913a36161297uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
        fun createPng(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics_7(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0x257c68dcu, 0x8b99u, 0x439eu, 0xaa59913a36161297uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
        fun createJpegXR(): windows.media.mediaproperties.ImageEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageEncodingPropertiesStatics_8(factory("Windows.Media.MediaProperties.ImageEncodingProperties", guidOf(0x257c68dcu, 0x8b99u, 0x439eu, 0xaa59913a36161297uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.ImageEncodingProperties(it) }
        }
    
    }
}

private fun abiIMediaEncodingProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0xa3e2c972u, 0xa171u, 0x5b94u, 0x8389e983ebc3f3b9uL)

val IID_IIterator_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0xa61a11cdu, 0xb32eu, 0x518bu, 0xa6a75472cbe00e83uL)

private fun abiIIterator_1_6_14438(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_14439(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_14440(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AudioStreamDescriptor(ptr: COpaquePointer) : ComIterator<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override val current: windows.media.core.AudioStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14438(ptr, out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14439(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14440(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa61a11cdu, 0xb32eu, 0x518bu, 0xa6a75472cbe00e83uL)
    }
}

private fun abiIIterable_1_6_14441(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_AudioStreamDescriptor(ptr: COpaquePointer) : ComIterable<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override fun first(): windows.media.mediaproperties.IIterator_AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14441(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IIterator_AudioStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3e2c972u, 0xa171u, 0x5b94u, 0x8389e983ebc3f3b9uL)
    }
}

private fun abiIMediaEncodingProfile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)

private fun abiIVector_1_6_14443(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_14444(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AudioStreamDescriptor: CValue<GUID> get() = guidOf(0x340f4fedu, 0x1288u, 0x5b89u, 0xbe7cc355fe1ce4d9uL)

private fun abiIVectorView_1_6_14445(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14446(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AudioStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14445(ptr, index, out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14446(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x340f4fedu, 0x1288u, 0x5b89u, 0xbe7cc355fe1ce4d9uL)
    }
}

private fun abiIVector_1_8_14447(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_14448(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_14449(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_14450(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_14451(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_14452(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_14453(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AudioStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.AudioStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14443(ptr, index, out.ptr))
        out.value?.let { windows.media.core.AudioStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14444(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.mediaproperties.IVectorView_AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14447(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IVectorView_AudioStreamDescriptor(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14448(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14449(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14450(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.AudioStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14451(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14452(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14453(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45afc129u, 0x988cu, 0x5f1eu, 0x9c176e34b917cd1buL)
    }
}

private fun abiIMediaEncodingProfile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0x3acbf03cu, 0xa79u, 0x5823u, 0xaaa9d88bc3f8f594uL)

val IID_IIterator_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0xda51ab3cu, 0x3c64u, 0x545cu, 0xa3f4f9b055aaf7d9uL)

class IIterator_VideoStreamDescriptor(ptr: COpaquePointer) : ComIterator<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override val current: windows.media.core.VideoStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14438(ptr, out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14439(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14440(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda51ab3cu, 0x3c64u, 0x545cu, 0xa3f4f9b055aaf7d9uL)
    }
}

class IIterable_VideoStreamDescriptor(ptr: COpaquePointer) : ComIterable<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override fun first(): windows.media.mediaproperties.IIterator_VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14441(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IIterator_VideoStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3acbf03cu, 0xa79u, 0x5823u, 0xaaa9d88bc3f8f594uL)
    }
}

private fun abiIMediaEncodingProfile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)

val IID_IVectorView_VideoStreamDescriptor: CValue<GUID> get() = guidOf(0xe965c8afu, 0xd211u, 0x52f0u, 0x838b4637469da7afuL)

class IVectorView_VideoStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14445(ptr, index, out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14446(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe965c8afu, 0xd211u, 0x52f0u, 0x838b4637469da7afuL)
    }
}

class IVector_VideoStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.VideoStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14443(ptr, index, out.ptr))
        out.value?.let { windows.media.core.VideoStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14444(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.mediaproperties.IVectorView_VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14447(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IVectorView_VideoStreamDescriptor(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14448(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14449(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14450(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.VideoStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14451(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14452(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14453(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fb064b3u, 0x636cu, 0x5988u, 0x9c9702a9b76150f6uL)
    }
}

private fun abiIMediaEncodingProfile2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_TimedMetadataStreamDescriptor: CValue<GUID> get() = guidOf(0xf3d07841u, 0x3852u, 0x509du, 0xa12ba9f2ac89da93uL)

val IID_IIterator_TimedMetadataStreamDescriptor: CValue<GUID> get() = guidOf(0x68475671u, 0xf53bu, 0x57ffu, 0x92ac28bfd46573d7uL)

class IIterator_TimedMetadataStreamDescriptor(ptr: COpaquePointer) : ComIterator<windows.media.core.TimedMetadataStreamDescriptor?>(ptr) {
    override val current: windows.media.core.TimedMetadataStreamDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14438(ptr, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataStreamDescriptor(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14439(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14440(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68475671u, 0xf53bu, 0x57ffu, 0x92ac28bfd46573d7uL)
    }
}

class IIterable_TimedMetadataStreamDescriptor(ptr: COpaquePointer) : ComIterable<windows.media.core.TimedMetadataStreamDescriptor?>(ptr) {
    override fun first(): windows.media.mediaproperties.IIterator_TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14441(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IIterator_TimedMetadataStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3d07841u, 0x3852u, 0x509du, 0xa12ba9f2ac89da93uL)
    }
}

private fun abiIMediaEncodingProfile3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_TimedMetadataStreamDescriptor: CValue<GUID> get() = guidOf(0x1ebdbbcfu, 0x4f75u, 0x5645u, 0xb8bc31a716978bccuL)

val IID_IVectorView_TimedMetadataStreamDescriptor: CValue<GUID> get() = guidOf(0x62e7b4edu, 0xc95u, 0x5743u, 0xa142054f4bdea0a4uL)

class IVectorView_TimedMetadataStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.TimedMetadataStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14445(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14446(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62e7b4edu, 0xc95u, 0x5743u, 0xa142054f4bdea0a4uL)
    }
}

class IVector_TimedMetadataStreamDescriptor(ptr: COpaquePointer) : ComVector<windows.media.core.TimedMetadataStreamDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14443(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataStreamDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14444(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.mediaproperties.IVectorView_TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14447(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IVectorView_TimedMetadataStreamDescriptor(it) }
    }
    operator fun set(index: UInt, value0: windows.media.core.TimedMetadataStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14448(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.core.TimedMetadataStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14449(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14450(ptr, index))
        Unit
    }
    fun append(value0: windows.media.core.TimedMetadataStreamDescriptor?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14451(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14452(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14453(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ebdbbcfu, 0x4f75u, 0x5645u, 0xb8bc31a716978bccuL)
    }
}

private fun abiIMediaEncodingProfile3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingProfileStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics3_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics4_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics4_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaEncodingProfileStatics_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_MediaEncodingProfile: CValue<GUID> get() = guidOf(0xd4f86f16u, 0xc6cfu, 0x57c8u, 0x97435ec20c31ab79uL)

private fun abiIMediaEncodingProfileStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaEncodingProfileStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaEncodingProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.MediaEncodingProfile"))
    var audio: windows.media.mediaproperties.AudioEncodingProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile_7(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaEncodingProfile_6(ptr, value?.ptr))
        }
    var video: windows.media.mediaproperties.VideoEncodingProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile_9(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaEncodingProfile_8(ptr, value?.ptr))
        }
    var container: windows.media.mediaproperties.ContainerEncodingProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile_11(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.ContainerEncodingProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaEncodingProfile_10(ptr, value?.ptr))
        }
    fun setAudioTracks(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xa3e2c972u, 0xa171u, 0x5b94u, 0x8389e983ebc3f3b9uL)) }
        checkHresult(abiIMediaEncodingProfile2_6(query(this@MediaEncodingProfile.ptr, guidOf(0x349b3e0au, 0x4035u, 0x488eu, 0x987785632865ed10uL)), q0))
        Unit
    }
    fun getAudioTracks(): windows.media.mediaproperties.IVector_AudioStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile2_7(query(this@MediaEncodingProfile.ptr, guidOf(0x349b3e0au, 0x4035u, 0x488eu, 0x987785632865ed10uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.IVector_AudioStreamDescriptor(it) }
    }
    fun setVideoTracks(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x3acbf03cu, 0xa79u, 0x5823u, 0xaaa9d88bc3f8f594uL)) }
        checkHresult(abiIMediaEncodingProfile2_8(query(this@MediaEncodingProfile.ptr, guidOf(0x349b3e0au, 0x4035u, 0x488eu, 0x987785632865ed10uL)), q0))
        Unit
    }
    fun getVideoTracks(): windows.media.mediaproperties.IVector_VideoStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile2_9(query(this@MediaEncodingProfile.ptr, guidOf(0x349b3e0au, 0x4035u, 0x488eu, 0x987785632865ed10uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.IVector_VideoStreamDescriptor(it) }
    }
    fun setTimedMetadataTracks(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xf3d07841u, 0x3852u, 0x509du, 0xa12ba9f2ac89da93uL)) }
        checkHresult(abiIMediaEncodingProfile3_6(query(this@MediaEncodingProfile.ptr, guidOf(0xba6ebe88u, 0x7570u, 0x4e69u, 0xaccf5611ad015f88uL)), q0))
        Unit
    }
    fun getTimedMetadataTracks(): windows.media.mediaproperties.IVector_TimedMetadataStreamDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProfile3_7(query(this@MediaEncodingProfile.ptr, guidOf(0xba6ebe88u, 0x7570u, 0x4e69u, 0xaccf5611ad015f88uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.IVector_TimedMetadataStreamDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7dbf5a8u, 0x1db9u, 0x4783u, 0x876b3dfe12acfdb3uL)
        fun createWav(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics2_6(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0xce8de74fu, 0x6af4u, 0x4288u, 0x8fe279adf1f79a43uL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createAvi(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics2_7(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0xce8de74fu, 0x6af4u, 0x4288u, 0x8fe279adf1f79a43uL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createAlac(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics3_6(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x90dac5aau, 0xcf76u, 0x4294u, 0xa9ed1a1420f51f6buL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createFlac(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics3_7(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x90dac5aau, 0xcf76u, 0x4294u, 0xa9ed1a1420f51f6buL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createHevc(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics3_8(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x90dac5aau, 0xcf76u, 0x4294u, 0xa9ed1a1420f51f6buL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createVp9(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics4_6(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x6fafd7b5u, 0x9404u, 0x514au, 0x81ddc9444d648af0uL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createAv1(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics4_7(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x6fafd7b5u, 0x9404u, 0x514au, 0x81ddc9444d648af0uL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createM4a(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics_6(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createMp3(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics_7(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createWma(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics_8(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createMp4(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics_9(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        fun createWmv(quality: Int): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingProfileStatics_10(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), quality, out.ptr))
            out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
        }
    
        suspend fun createFromFileAsync(file: Inspectable?): windows.media.mediaproperties.MediaEncodingProfile? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaEncodingProfileStatics_11(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x37296fc1u, 0x86dau, 0x58a0u, 0x90c0c807bd94395euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
                }
            }
        }
    
        suspend fun createFromStreamAsync(stream: Inspectable?): windows.media.mediaproperties.MediaEncodingProfile? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaEncodingProfileStatics_12(factory("Windows.Media.MediaProperties.MediaEncodingProfile", guidOf(0x197f352cu, 0x2edeu, 0x4a45u, 0xa896817a4854f8feuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x37296fc1u, 0x86dau, 0x58a0u, 0x90c0c807bd94395euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
                }
            }
        }
    
    }
}

private fun abiIMediaEncodingSubtypesStatics7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics6_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics6_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics6_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaEncodingSubtypesStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaEncodingSubtypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val av1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics7_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x92f2dca7u, 0x9937u, 0x52a1u, 0xb619ddfad81cd99cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pgs: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics6_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xa1252973u, 0xa984u, 0x5912u, 0x93bb54e7e569e053uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val srt: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics6_7(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xa1252973u, 0xa984u, 0x5912u, 0x93bb54e7e569e053uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ssa: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics6_8(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xa1252973u, 0xa984u, 0x5912u, 0x93bb54e7e569e053uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vobSub: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics6_9(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xa1252973u, 0xa984u, 0x5912u, 0x93bb54e7e569e053uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val p010: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics4_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xddece58au, 0x3949u, 0x4644u, 0x8a2c59ef02c642fauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val alac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics3_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xba2414e4u, 0x883du, 0x464eu, 0xa44f097da08ef7ffuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val flac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics3_7(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0xba2414e4u, 0x883du, 0x464eu, 0xa44f097da08ef7ffuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vp9: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics2_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x4b7cd23du, 0x42ffu, 0x4d33u, 0x85310626bee4b52duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val l8: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics2_7(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x4b7cd23du, 0x42ffu, 0x4d33u, 0x85310626bee4b52duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val l16: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics2_8(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x4b7cd23du, 0x42ffu, 0x4d33u, 0x85310626bee4b52duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val d16: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics2_9(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x4b7cd23du, 0x42ffu, 0x4d33u, 0x85310626bee4b52duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aac: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aacAdts: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_7(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ac3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_8(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val amrNb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_9(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val amrWb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_10(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val argb32: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_11(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val asf: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_12(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val avi: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_13(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bgra8: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_14(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bmp: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_15(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eac3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_16(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val float: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_17(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gif: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_18(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val h263: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_19(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val h264: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_20(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val h264Es: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_21(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hevc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_22(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hevcEs: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_23(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iyuv: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_24(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val jpeg: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_25(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val jpegXr: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_26(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mjpg: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_27(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mpeg: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_28(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mpeg1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_29(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mpeg2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_30(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mp3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_31(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mpeg4: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_32(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nv12: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_33(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pcm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_34(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val png: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_35(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rgb24: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_36(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rgb32: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_37(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tiff: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_38(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wave: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_39(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wma8: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_40(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wma9: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_41(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wmv3: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_42(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wvc1: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_43(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val yuy2: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_44(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val yv12: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics_45(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x37b6580eu, 0xa171u, 0x4464u, 0xba5a53189e48c1c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val heif: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaEncodingSubtypesStatics5_6(factory("Windows.Media.MediaProperties.MediaEncodingSubtypes", guidOf(0x5ad4a007u, 0xffceu, 0x4760u, 0x98285d0c99637e6auL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object MediaMirroringOptions {
    const val None: Int = 0
    const val Horizontal: Int = 1
    const val Vertical: Int = 2
}

object MediaPixelFormat {
    const val Nv12: Int = 0
    const val Bgra8: Int = 1
    const val P010: Int = 2
}

private fun abiIMap_2_7_14526(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_Object: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)

private fun abiIMapView_2_7_14527(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_14527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)
    }
}

private fun abiIMap_2_9_14528(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_14529(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)

val IID_IKeyValuePair_Guid_Object: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)

private fun abiIKeyValuePair_2_7_14530(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_14530(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bda1540u, 0xd089u, 0x5a1au, 0x8f0d94eba8068e58uL)
    }
}

class IIterator_IKeyValuePair_Guid_Object(ptr: COpaquePointer) : ComIterator<windows.media.mediaproperties.IKeyValuePair_Guid_Object?>(ptr) {
    override val current: windows.media.mediaproperties.IKeyValuePair_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_14438(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IKeyValuePair_Guid_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14439(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14440(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f25059au, 0xb9au, 0x5f25u, 0x9b9e4b9f1d22ff65uL)
    }
}

class MediaPropertySet(ptr: COpaquePointer) : ComIterable<windows.media.mediaproperties.IKeyValuePair_Guid_Object?>(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.MediaPropertySet"))
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_14526(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.mediaproperties.IMapView_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_14528(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.IMapView_Guid_Object(it) }
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_14529(ptr))
        Unit
    }
    override fun first(): windows.media.mediaproperties.IIterator_IKeyValuePair_Guid_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14441(query(this@MediaPropertySet.ptr, guidOf(0xf3b20528u, 0xe3b3u, 0x5331u, 0xb2d00c2623aee785uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.IIterator_IKeyValuePair_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee3189cu, 0x7dbfu, 0x5998u, 0xad075414fb82567cuL)
    }
}

private fun abiIMediaRatio_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaRatio_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaRatio_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaRatio_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MediaRatio(ptr: COpaquePointer) : Inspectable(ptr) {
    var numerator: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaRatio_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaRatio_6(ptr, value))
        }
    var denominator: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaRatio_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaRatio_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2d0fee5u, 0x8929u, 0x401du, 0xac787d357e378163uL)
    }
}

object MediaRotation {
    const val None: Int = 0
    const val Clockwise90Degrees: Int = 1
    const val Clockwise180Degrees: Int = 2
    const val Clockwise270Degrees: Int = 3
}

object MediaThumbnailFormat {
    const val Bmp: Int = 0
    const val Bgra8: Int = 1
}

private fun abiIMpeg2ProfileIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMpeg2ProfileIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMpeg2ProfileIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMpeg2ProfileIdsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMpeg2ProfileIdsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Mpeg2ProfileIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val simple: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMpeg2ProfileIdsStatics_6(factory("Windows.Media.MediaProperties.Mpeg2ProfileIds", guidOf(0xa461ff85u, 0xe57au, 0x4128u, 0x9b21d5331b04235cuL)), out.ptr))
            out.value
        }
    
        val main: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMpeg2ProfileIdsStatics_7(factory("Windows.Media.MediaProperties.Mpeg2ProfileIds", guidOf(0xa461ff85u, 0xe57au, 0x4128u, 0x9b21d5331b04235cuL)), out.ptr))
            out.value
        }
    
        val signalNoiseRatioScalable: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMpeg2ProfileIdsStatics_8(factory("Windows.Media.MediaProperties.Mpeg2ProfileIds", guidOf(0xa461ff85u, 0xe57au, 0x4128u, 0x9b21d5331b04235cuL)), out.ptr))
            out.value
        }
    
        val spatiallyScalable: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMpeg2ProfileIdsStatics_9(factory("Windows.Media.MediaProperties.Mpeg2ProfileIds", guidOf(0xa461ff85u, 0xe57au, 0x4128u, 0x9b21d5331b04235cuL)), out.ptr))
            out.value
        }
    
        val high: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMpeg2ProfileIdsStatics_10(factory("Windows.Media.MediaProperties.Mpeg2ProfileIds", guidOf(0xa461ff85u, 0xe57au, 0x4128u, 0x9b21d5331b04235cuL)), out.ptr))
            out.value
        }
    
    }
}

object SphericalVideoFrameFormat {
    const val None: Int = 0
    const val Unsupported: Int = 1
    const val Equirectangular: Int = 2
}

object StereoscopicVideoPackingMode {
    const val None: Int = 0
    const val SideBySide: Int = 1
    const val TopBottom: Int = 2
}

private fun abiITimedMetadataEncodingProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataEncodingPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimedMetadataEncodingPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimedMetadataEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.TimedMetadataEncodingProperties"))
    fun copy(): windows.media.mediaproperties.TimedMetadataEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataEncodingProperties_8(query(this@TimedMetadataEncodingProperties.ptr, guidOf(0x51cd30d3u, 0xd690u, 0x4cfau, 0x97f44a398e9db420uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.TimedMetadataEncodingProperties(it) }
    }
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)
        fun createPgs(): windows.media.mediaproperties.TimedMetadataEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedMetadataEncodingPropertiesStatics_6(factory("Windows.Media.MediaProperties.TimedMetadataEncodingProperties", guidOf(0x6629bb67u, 0x6e55u, 0x5643u, 0x89a07a7e8d85b52cuL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.TimedMetadataEncodingProperties(it) }
        }
    
        fun createSrt(): windows.media.mediaproperties.TimedMetadataEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimedMetadataEncodingPropertiesStatics_7(factory("Windows.Media.MediaProperties.TimedMetadataEncodingProperties", guidOf(0x6629bb67u, 0x6e55u, 0x5643u, 0x89a07a7e8d85b52cuL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.TimedMetadataEncodingProperties(it) }
        }
    
    }
}

private fun abiIVideoEncodingProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoEncodingProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoEncodingProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoEncodingProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoEncodingProperties3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingProperties5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEncodingPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class VideoEncodingProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaProperties.VideoEncodingProperties"))
    var bitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoEncodingProperties_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoEncodingProperties_6(ptr, value))
        }
    var width: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoEncodingProperties_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoEncodingProperties_8(ptr, value))
        }
    var height: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoEncodingProperties_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoEncodingProperties_10(ptr, value))
        }
    val frameRate: windows.media.mediaproperties.MediaRatio? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEncodingProperties_12(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    val pixelAspectRatio: windows.media.mediaproperties.MediaRatio? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEncodingProperties_13(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    val properties: windows.media.mediaproperties.MediaPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_6(query(this@VideoEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaPropertySet(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_7(query(this@VideoEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
    var subtype: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaEncodingProperties_9(query(this@VideoEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaEncodingProperties_8(query(this@VideoEncodingProperties.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)), h0))
        }
    var profileId: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoEncodingProperties2_9(query(this@VideoEncodingProperties.ptr, guidOf(0xf743a1efu, 0xd465u, 0x4290u, 0xa94bef0f1528f8e3uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoEncodingProperties2_8(query(this@VideoEncodingProperties.ptr, guidOf(0xf743a1efu, 0xd465u, 0x4290u, 0xa94bef0f1528f8e3uL)), value))
        }
    val stereoscopicVideoPackingMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoEncodingProperties3_6(query(this@VideoEncodingProperties.ptr, guidOf(0x386bcdc4u, 0x873au, 0x479fu, 0xb3eb56c1fcbec6d7uL)), out.ptr))
        out.value
    }
    val sphericalVideoFrameFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoEncodingProperties4_6(query(this@VideoEncodingProperties.ptr, guidOf(0x724ef014u, 0xc10cu, 0x40f2u, 0x9d723ee13b45fa8euL)), out.ptr))
        out.value
    }
    fun copy(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEncodingProperties5_6(query(this@VideoEncodingProperties.ptr, guidOf(0x4959080fu, 0x272fu, 0x4eceu, 0xa4dfc0ccdb33d840uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76ee6c9au, 0x37c2u, 0x4f2au, 0x880a1282bbb4373duL)
        fun createVp9(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics3_6(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0x65b46685u, 0x60dau, 0x5e51u, 0x91a2b38c4763b872uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
        fun createAv1(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics3_7(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0x65b46685u, 0x60dau, 0x5e51u, 0x91a2b38c4763b872uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
        fun createHevc(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics2_6(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0xcf1ebd5du, 0x49feu, 0x4d00u, 0xb59acfa4dfc51944uL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
        fun createH264(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics_6(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0x3ce14d44u, 0x1dc5u, 0x43dbu, 0x9f38ebebf90152cbuL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
        fun createMpeg2(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics_7(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0x3ce14d44u, 0x1dc5u, 0x43dbu, 0x9f38ebebf90152cbuL)), out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
        fun createUncompressed(subtype: String, width: UInt, height: UInt): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
            val h0 = hstringOf(subtype)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEncodingPropertiesStatics_8(factory("Windows.Media.MediaProperties.VideoEncodingProperties", guidOf(0x3ce14d44u, 0x1dc5u, 0x43dbu, 0x9f38ebebf90152cbuL)), h0, width, height, out.ptr))
            out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
        }
    
    }
}

object VideoEncodingQuality {
    const val Auto: Int = 0
    const val HD1080p: Int = 1
    const val HD720p: Int = 2
    const val Wvga: Int = 3
    const val Ntsc: Int = 4
    const val Pal: Int = 5
    const val Vga: Int = 6
    const val Qvga: Int = 7
    const val Uhd2160p: Int = 8
    const val Uhd4320p: Int = 9
}

private fun abiIVp9ProfileIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVp9ProfileIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVp9ProfileIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Vp9ProfileIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val profile0ChromaSubsampling420BitDepth8: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIVp9ProfileIdsStatics_6(factory("Windows.Media.MediaProperties.Vp9ProfileIds", guidOf(0x20311a55u, 0xfe06u, 0x5883u, 0x92d96080c97743e5uL)), out.ptr))
            out.value
        }
    
        val profile2ChromaSubsampling420BitDepth10: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIVp9ProfileIdsStatics_7(factory("Windows.Media.MediaProperties.Vp9ProfileIds", guidOf(0x20311a55u, 0xfe06u, 0x5883u, 0x92d96080c97743e5uL)), out.ptr))
            out.value
        }
    
        val profile2ChromaSubsampling420BitDepth12: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIVp9ProfileIdsStatics_8(factory("Windows.Media.MediaProperties.Vp9ProfileIds", guidOf(0x20311a55u, 0xfe06u, 0x5883u, 0x92d96080c97743e5uL)), out.ptr))
            out.value
        }
    
    }
}

