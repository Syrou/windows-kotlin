@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.editing

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBackgroundAudioTrack_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundAudioTrack_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundAudioTrack_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_14020(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_14021(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_14022(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_14023(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_14024(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_14025(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_14023(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_14024(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_14025(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_14026(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_14027(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_14028(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_14029(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_14020(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_14021(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_14022(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.media.editing.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_14026(ptr, out.ptr))
        out.value?.let { windows.media.editing.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_14027(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_14028(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_14029(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIBackgroundAudioTrack_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundAudioTrack_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundAudioTrack_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrack_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IAudioEffectDefinition: CValue<GUID> get() = guidOf(0x2828a982u, 0xd849u, 0x5fc9u, 0x84cef9a4b3b4d341uL)

private fun abiIVector_1_6_14037(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_14038(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IAudioEffectDefinition: CValue<GUID> get() = guidOf(0xde9e6a7fu, 0xd28eu, 0x5ef1u, 0x916aefa880b489d1uL)

private fun abiIVectorView_1_6_14039(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14040(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IAudioEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IAudioEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IAudioEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde9e6a7fu, 0xd28eu, 0x5ef1u, 0x916aefa880b489d1uL)
    }
}

private fun abiIVector_1_8_14041(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_14042(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_14043(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_14044(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_14045(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_14046(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_14047(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IAudioEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IAudioEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IAudioEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_IAudioEffectDefinition(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_10_14042(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_11_14043(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_13_14045(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2828a982u, 0xd849u, 0x5fc9u, 0x84cef9a4b3b4d341uL)
    }
}

private fun abiIBackgroundAudioTrack_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundAudioTrackStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_BackgroundAudioTrack: CValue<GUID> get() = guidOf(0x493dc898u, 0x6076u, 0x55f5u, 0xab84ccf973ac0397uL)

private fun abiIBackgroundAudioTrackStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BackgroundAudioTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    var trimTimeFromStart: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundAudioTrack_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBackgroundAudioTrack_7(ptr, byValue(s0, 8L)))
        }
    var trimTimeFromEnd: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundAudioTrack_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBackgroundAudioTrack_9(ptr, byValue(s0, 8L)))
        }
    val originalDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundAudioTrack_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val trimmedDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundAudioTrack_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val userData: windows.media.editing.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundAudioTrack_12(ptr, out.ptr))
        out.value?.let { windows.media.editing.IMap_String_String(it) }
    }
    var delay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundAudioTrack_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBackgroundAudioTrack_13(ptr, byValue(s0, 8L)))
        }
    var volume: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBackgroundAudioTrack_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundAudioTrack_15(ptr, value))
        }
    fun clone(): windows.media.editing.BackgroundAudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundAudioTrack_17(ptr, out.ptr))
        out.value?.let { windows.media.editing.BackgroundAudioTrack(it) }
    }
    fun getAudioEncodingProperties(): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundAudioTrack_18(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    val audioEffectDefinitions: windows.media.editing.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundAudioTrack_19(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_IAudioEffectDefinition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b91b3bdu, 0x9e21u, 0x4266u, 0xa9c267dd011a2357uL)
        fun createFromEmbeddedAudioTrack(embeddedAudioTrack: windows.media.editing.EmbeddedAudioTrack?): windows.media.editing.BackgroundAudioTrack? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundAudioTrackStatics_6(factory("Windows.Media.Editing.BackgroundAudioTrack", guidOf(0xd9b1c0d7u, 0xd018u, 0x42a8u, 0xa559cb4d9e97e664uL)), embeddedAudioTrack?.ptr, out.ptr))
            out.value?.let { windows.media.editing.BackgroundAudioTrack(it) }
        }
    
        suspend fun createFromFileAsync(file: Inspectable?): windows.media.editing.BackgroundAudioTrack? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundAudioTrackStatics_7(factory("Windows.Media.Editing.BackgroundAudioTrack", guidOf(0xd9b1c0d7u, 0xd018u, 0x42a8u, 0xa559cb4d9e97e664uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb8830bc7u, 0x188bu, 0x5c25u, 0xa3bb959052bcb740uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.editing.BackgroundAudioTrack(it) }
                }
            }
        }
    
    }
}

private fun abiIEmbeddedAudioTrack_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EmbeddedAudioTrack(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAudioEncodingProperties(): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEmbeddedAudioTrack_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ee5a7au, 0x2d30u, 0x3fbau, 0xa1904f1a6454f88fuL)
    }
}

private fun abiIMediaClip_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaClip_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaClip_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_EmbeddedAudioTrack: CValue<GUID> get() = guidOf(0x63d85bd5u, 0x4365u, 0x5e56u, 0x9e40e7cd3051aebfuL)

class IVectorView_EmbeddedAudioTrack(ptr: COpaquePointer) : ComVector<windows.media.editing.EmbeddedAudioTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.EmbeddedAudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.EmbeddedAudioTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63d85bd5u, 0x4365u, 0x5e56u, 0x9e40e7cd3051aebfuL)
    }
}

private fun abiIMediaClip_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaClip_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaClip_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClip_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IVideoEffectDefinition: CValue<GUID> get() = guidOf(0x7ca161edu, 0xe201u, 0x5615u, 0xaacc25348564f0b3uL)

val IID_IVectorView_IVideoEffectDefinition: CValue<GUID> get() = guidOf(0xa44b4f8eu, 0x7ca3u, 0x53b1u, 0xb68b098baf45c73euL)

class IVectorView_IVideoEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IVideoEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IVideoEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IVideoEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44b4f8eu, 0x7ca3u, 0x53b1u, 0xb68b098baf45c73euL)
    }
}

class IVector_IVideoEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IVideoEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IVideoEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IVideoEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_IVideoEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_IVideoEffectDefinition(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)) }
        checkHresult(abiIVector_1_10_14042(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)) }
        checkHresult(abiIVector_1_11_14043(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)) }
        checkHresult(abiIVector_1_13_14045(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ca161edu, 0xe201u, 0x5615u, 0xaacc25348564f0b3uL)
    }
}

private fun abiIMediaClip_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaClipStatics_6(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IAsyncOperation_MediaClip: CValue<GUID> get() = guidOf(0xb5e699ddu, 0xb6f1u, 0x51c0u, 0xb752e02fa0068d79uL)

private fun abiIMediaClipStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaClipStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMediaClipStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MediaClip(ptr: COpaquePointer) : Inspectable(ptr) {
    var trimTimeFromStart: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaClip_7(ptr, byValue(s0, 8L)))
        }
    var trimTimeFromEnd: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaClip_9(ptr, byValue(s0, 8L)))
        }
    val originalDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val trimmedDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val userData: windows.media.editing.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_12(ptr, out.ptr))
        out.value?.let { windows.media.editing.IMap_String_String(it) }
    }
    fun clone(): windows.media.editing.MediaClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_13(ptr, out.ptr))
        out.value?.let { windows.media.editing.MediaClip(it) }
    }
    val startTimeInComposition: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val endTimeInComposition: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaClip_15(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val embeddedAudioTracks: windows.media.editing.IVectorView_EmbeddedAudioTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_16(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_EmbeddedAudioTrack(it) }
    }
    var selectedEmbeddedAudioTrackIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaClip_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaClip_18(ptr, value))
        }
    var volume: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaClip_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaClip_19(ptr, value))
        }
    fun getVideoEncodingProperties(): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_21(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
    val audioEffectDefinitions: windows.media.editing.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_22(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_IAudioEffectDefinition(it) }
    }
    val videoEffectDefinitions: windows.media.editing.IVector_IVideoEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaClip_23(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_IVideoEffectDefinition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53f25366u, 0x5fbau, 0x3ea4u, 0x869324761811140auL)
        fun createFromColor(color: windows.ui.Color, originalDuration: windows.foundation.TimeSpan): windows.media.editing.MediaClip? = memScoped {
            val s0 = allocArray<LongVar>(1)
            color.write(s0)
            val s1 = allocArray<LongVar>(1)
            originalDuration.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaClipStatics_6(factory("Windows.Media.Editing.MediaClip", guidOf(0xfa402b68u, 0x928fu, 0x43c4u, 0xbc6e783a1a359656uL)), byValue(s0, 4L), byValue(s1, 8L), out.ptr))
            out.value?.let { windows.media.editing.MediaClip(it) }
        }
    
        suspend fun createFromFileAsync(file: Inspectable?): windows.media.editing.MediaClip? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaClipStatics_7(factory("Windows.Media.Editing.MediaClip", guidOf(0xfa402b68u, 0x928fu, 0x43c4u, 0xbc6e783a1a359656uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x60cde3bcu, 0x119fu, 0x50a8u, 0x9ccb9ea57ea96bfduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.editing.MediaClip(it) }
                }
            }
        }
    
        suspend fun createFromImageFileAsync(file: Inspectable?, originalDuration: windows.foundation.TimeSpan): windows.media.editing.MediaClip? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val s1 = allocArray<LongVar>(1)
                originalDuration.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaClipStatics_8(factory("Windows.Media.Editing.MediaClip", guidOf(0xfa402b68u, 0x928fu, 0x43c4u, 0xbc6e783a1a359656uL)), q0, byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x60cde3bcu, 0x119fu, 0x50a8u, 0x9ccb9ea57ea96bfduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.editing.MediaClip(it) }
                }
            }
        }
    
        fun createFromSurface(surface: Inspectable?, originalDuration: windows.foundation.TimeSpan): windows.media.editing.MediaClip? = memScoped {
            val q0 = surface?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
            val s1 = allocArray<LongVar>(1)
            originalDuration.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaClipStatics2_6(factory("Windows.Media.Editing.MediaClip", guidOf(0x5b1dd7b3u, 0x854eu, 0x4d9bu, 0x877d4774a556cd12uL)), q0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.media.editing.MediaClip(it) }
        }
    
    }
}

private fun abiIMediaComposition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_MediaClip: CValue<GUID> get() = guidOf(0xe805688eu, 0x3508u, 0x57f3u, 0xbf95617f2d7a6f1auL)

val IID_IVectorView_MediaClip: CValue<GUID> get() = guidOf(0xeabf18a6u, 0xf438u, 0x53b0u, 0xbe3caf21e67bc8c7uL)

class IVectorView_MediaClip(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaClip?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaClip(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeabf18a6u, 0xf438u, 0x53b0u, 0xbe3caf21e67bc8c7uL)
    }
}

class IVector_MediaClip(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaClip?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaClip(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_MediaClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_MediaClip(it) }
    }
    operator fun set(index: UInt, value0: windows.media.editing.MediaClip?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14042(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.editing.MediaClip?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14043(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: windows.media.editing.MediaClip?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14045(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe805688eu, 0x3508u, 0x57f3u, 0xbf95617f2d7a6f1auL)
    }
}

private fun abiIMediaComposition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_BackgroundAudioTrack: CValue<GUID> get() = guidOf(0x56d62145u, 0x6978u, 0x5ebau, 0x83c9fc4ad6d443bfuL)

val IID_IVectorView_BackgroundAudioTrack: CValue<GUID> get() = guidOf(0x7fe52e32u, 0x867cu, 0x52a3u, 0xb3b7d4dd4d573794uL)

class IVectorView_BackgroundAudioTrack(ptr: COpaquePointer) : ComVector<windows.media.editing.BackgroundAudioTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.BackgroundAudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.BackgroundAudioTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fe52e32u, 0x867cu, 0x52a3u, 0xb3b7d4dd4d573794uL)
    }
}

class IVector_BackgroundAudioTrack(ptr: COpaquePointer) : ComVector<windows.media.editing.BackgroundAudioTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.BackgroundAudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.BackgroundAudioTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_BackgroundAudioTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_BackgroundAudioTrack(it) }
    }
    operator fun set(index: UInt, value0: windows.media.editing.BackgroundAudioTrack?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14042(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.editing.BackgroundAudioTrack?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14043(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: windows.media.editing.BackgroundAudioTrack?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14045(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56d62145u, 0x6978u, 0x5ebau, 0x83c9fc4ad6d443bfuL)
    }
}

private fun abiIMediaComposition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaComposition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaComposition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaComposition_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ImageStream: CValue<GUID> get() = guidOf(0x684165beu, 0x11u, 0x56d6u, 0xbebf430016d51b7auL)

private fun abiIMediaComposition_12(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

val IID_IIterable_TimeSpan: CValue<GUID> get() = guidOf(0xe9f78726u, 0x829au, 0x5f67u, 0x8d1995ef154b7742uL)

val IID_IIterator_TimeSpan: CValue<GUID> get() = guidOf(0x67e9eadbu, 0x324bu, 0x5661u, 0xa405ded8445b1eeauL)

private fun abiIIterator_1_6_14081(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_14082(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_14083(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_TimeSpan(ptr: COpaquePointer) : ComIterator<windows.foundation.TimeSpan>(ptr) {
    override val current: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_14081(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_14082(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_14083(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67e9eadbu, 0x324bu, 0x5661u, 0xa405ded8445b1eeauL)
    }
}

private fun abiIIterable_1_6_14084(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_TimeSpan(ptr: COpaquePointer) : ComIterable<windows.foundation.TimeSpan>(ptr) {
    override fun first(): windows.media.editing.IIterator_TimeSpan? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_14084(ptr, out.ptr))
        out.value?.let { windows.media.editing.IIterator_TimeSpan(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9f78726u, 0x829au, 0x5f67u, 0x8d1995ef154b7742uL)
    }
}

val IID_IAsyncOperation_IVectorView_ImageStream: CValue<GUID> get() = guidOf(0xa58d867eu, 0xbeefu, 0x5f17u, 0xb7cfe4c87be22ee4uL)

private fun abiIMediaComposition_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

class IVectorView_ImageStream(ptr: COpaquePointer) : ComVector<windows.graphics.imaging.ImageStream?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.imaging.ImageStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.graphics.imaging.ImageStream(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab10f3e5u, 0x2a3eu, 0x5f81u, 0xb5e88ddddc23cca2uL)
    }
}

val IID_IAsyncOperationWithProgress_TranscodeFailureReason_Double: CValue<GUID> get() = guidOf(0x272eec20u, 0x4b64u, 0x5d53u, 0xa644f9917b3d19d8uL)

private fun abiIMediaComposition_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaComposition_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMediaComposition_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIMediaComposition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaComposition_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaComposition_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaComposition_20(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IVector_MediaOverlayLayer: CValue<GUID> get() = guidOf(0x6564eb2cu, 0x2210u, 0x5dfcu, 0xa84c266c4349c2c6uL)

val IID_IVectorView_MediaOverlayLayer: CValue<GUID> get() = guidOf(0x8bcc3ff4u, 0x6139u, 0x52c1u, 0x966953da5033185euL)

class IVectorView_MediaOverlayLayer(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaOverlayLayer?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaOverlayLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlayLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bcc3ff4u, 0x6139u, 0x52c1u, 0x966953da5033185euL)
    }
}

class IVector_MediaOverlayLayer(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaOverlayLayer?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaOverlayLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlayLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_MediaOverlayLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_MediaOverlayLayer(it) }
    }
    operator fun set(index: UInt, value0: windows.media.editing.MediaOverlayLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14042(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.editing.MediaOverlayLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14043(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: windows.media.editing.MediaOverlayLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14045(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6564eb2cu, 0x2210u, 0x5dfcu, 0xa84c266c4349c2c6uL)
    }
}

private fun abiIMediaComposition2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MediaComposition: CValue<GUID> get() = guidOf(0xe170e898u, 0xd11fu, 0x5054u, 0xab131080a4807636uL)

private fun abiIMediaCompositionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaComposition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Editing.MediaComposition"))
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaComposition_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val clips: windows.media.editing.IVector_MediaClip? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_7(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_MediaClip(it) }
    }
    val backgroundAudioTracks: windows.media.editing.IVector_BackgroundAudioTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_8(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_BackgroundAudioTrack(it) }
    }
    val userData: windows.media.editing.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_9(ptr, out.ptr))
        out.value?.let { windows.media.editing.IMap_String_String(it) }
    }
    fun clone(): windows.media.editing.MediaComposition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_10(ptr, out.ptr))
        out.value?.let { windows.media.editing.MediaComposition(it) }
    }
    suspend fun saveAsync(file: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getThumbnailAsync(timeFromStart: windows.foundation.TimeSpan, scaledWidth: Int, scaledHeight: Int, framePrecision: Int): windows.graphics.imaging.ImageStream? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeFromStart.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_12(ptr, byValue(s0, 8L), scaledWidth, scaledHeight, framePrecision, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29bb8288u, 0x4462u, 0x516eu, 0xa6758c9235c42994uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.imaging.ImageStream(it) }
            }
        }
    }
    suspend fun getThumbnailsAsync(timesFromStart: Inspectable?, scaledWidth: Int, scaledHeight: Int, framePrecision: Int): windows.media.editing.IVectorView_ImageStream? {
        val operation = memScoped {
            val q0 = timesFromStart?.let { query(it.ptr, guidOf(0xe9f78726u, 0x829au, 0x5f67u, 0x8d1995ef154b7742uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_13(ptr, q0, scaledWidth, scaledHeight, framePrecision, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6683d49cu, 0x9fd5u, 0x5b08u, 0x899fe2d7dc5cf9c4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.editing.IVectorView_ImageStream(it) }
            }
        }
    }
    suspend fun renderToFileAsync(destination: Inspectable?): Int {
        val operation = memScoped {
            val q0 = destination?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x80f1890u, 0x4fcau, 0x5165u, 0xa9894b07da8e0b53uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun renderToFileAsync(destination: Inspectable?, trimmingPreference: Int): Int {
        val operation = memScoped {
            val q0 = destination?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_15(ptr, q0, trimmingPreference, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x80f1890u, 0x4fcau, 0x5165u, 0xa9894b07da8e0b53uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun renderToFileAsync(destination: Inspectable?, trimmingPreference: Int, encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?): Int {
        val operation = memScoped {
            val q0 = destination?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaComposition_16(ptr, q0, trimmingPreference, encodingProfile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x80f1890u, 0x4fcau, 0x5165u, 0xa9894b07da8e0b53uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun createDefaultEncodingProfile(): windows.media.mediaproperties.MediaEncodingProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_17(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
    }
    fun generateMediaStreamSource(): windows.media.core.MediaStreamSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_18(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }
    fun generateMediaStreamSource(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?): windows.media.core.MediaStreamSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_19(ptr, encodingProfile?.ptr, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }
    fun generatePreviewMediaStreamSource(scaledWidth: Int, scaledHeight: Int): windows.media.core.MediaStreamSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition_20(ptr, scaledWidth, scaledHeight, out.ptr))
        out.value?.let { windows.media.core.MediaStreamSource(it) }
    }
    val overlayLayers: windows.media.editing.IVector_MediaOverlayLayer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaComposition2_6(query(this@MediaComposition.ptr, guidOf(0xa59e5372u, 0x2366u, 0x492cu, 0xbec8e6dfba6d0281uL)), out.ptr))
        out.value?.let { windows.media.editing.IVector_MediaOverlayLayer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e06e605u, 0xdc71u, 0x41d6u, 0xb8372d2bc14a2947uL)
        suspend fun loadAsync(file: windows.storage.StorageFile?): windows.media.editing.MediaComposition? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaCompositionStatics_6(factory("Windows.Media.Editing.MediaComposition", guidOf(0x87a08f04u, 0xe32au, 0x45ceu, 0x8f66a30df0766224uL)), file?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xedd253f8u, 0x4ebdu, 0x56e5u, 0x95923c09375ebdc4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.editing.MediaComposition(it) }
                }
            }
        }
    
    }
}

private fun abiIMediaOverlay_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaOverlay_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaOverlay_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaOverlay_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlay_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaOverlayFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaOverlayFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Double, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class MediaOverlay(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(clip: windows.media.editing.MediaClip?) : this(newMediaOverlay0(clip))
    constructor(clip: windows.media.editing.MediaClip?, position: windows.foundation.Rect, opacity: Double) : this(newMediaOverlay1(clip, position, opacity))
    var position: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIMediaOverlay_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIMediaOverlay_7(ptr, byValue(s0, 16L)))
        }
    var delay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaOverlay_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaOverlay_8(ptr, byValue(s0, 8L)))
        }
    var opacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaOverlay_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaOverlay_11(ptr, value))
        }
    fun clone(): windows.media.editing.MediaOverlay? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaOverlay_12(ptr, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlay(it) }
    }
    val clip: windows.media.editing.MediaClip? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaOverlay_13(ptr, out.ptr))
        out.value?.let { windows.media.editing.MediaClip(it) }
    }
    var audioEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaOverlay_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaOverlay_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa902ae5du, 0x7869u, 0x4830u, 0x8ab194dc01c05fa4uL)
    }
}

private fun newMediaOverlay0(clip: windows.media.editing.MediaClip?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaOverlayFactory_6(factory("Windows.Media.Editing.MediaOverlay", guidOf(0xb584828au, 0x6188u, 0x4f8fu, 0xa2e0aa552d598e18uL)), clip?.ptr, out.ptr))
    out.value!!
}

private fun newMediaOverlay1(clip: windows.media.editing.MediaClip?, position: windows.foundation.Rect, opacity: Double): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(2)
    position.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaOverlayFactory_7(factory("Windows.Media.Editing.MediaOverlay", guidOf(0xb584828au, 0x6188u, 0x4f8fu, 0xa2e0aa552d598e18uL)), clip?.ptr, byValue(s1, 16L), opacity, out.ptr))
    out.value!!
}

private fun abiIMediaOverlayLayer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_MediaOverlay: CValue<GUID> get() = guidOf(0x5b913ec8u, 0xed52u, 0x5b2cu, 0xa71052c6e7ab3cb2uL)

val IID_IVectorView_MediaOverlay: CValue<GUID> get() = guidOf(0x6bba8a56u, 0x2f18u, 0x5a68u, 0x83cd9aa9d7f8f757uL)

class IVectorView_MediaOverlay(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaOverlay?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaOverlay? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14039(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlay(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bba8a56u, 0x2f18u, 0x5a68u, 0x83cd9aa9d7f8f757uL)
    }
}

class IVector_MediaOverlay(ptr: COpaquePointer) : ComVector<windows.media.editing.MediaOverlay?>(ptr) {
    override operator fun get(index: UInt): windows.media.editing.MediaOverlay? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14037(ptr, index, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlay(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14038(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.editing.IVectorView_MediaOverlay? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14041(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVectorView_MediaOverlay(it) }
    }
    operator fun set(index: UInt, value0: windows.media.editing.MediaOverlay?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14042(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.editing.MediaOverlay?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14043(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14044(ptr, index))
        Unit
    }
    fun append(value0: windows.media.editing.MediaOverlay?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14045(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14046(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14047(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b913ec8u, 0xed52u, 0x5b2cu, 0xa71052c6e7ab3cb2uL)
    }
}

private fun abiIMediaOverlayLayer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlayLayer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaOverlayLayerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaOverlayLayer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(compositorDefinition: Inspectable?) : this(newMediaOverlayLayer0(compositorDefinition))
    constructor() : this(activate("Windows.Media.Editing.MediaOverlayLayer"))
    fun clone(): windows.media.editing.MediaOverlayLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaOverlayLayer_6(ptr, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlayLayer(it) }
    }
    val overlays: windows.media.editing.IVector_MediaOverlay? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaOverlayLayer_7(ptr, out.ptr))
        out.value?.let { windows.media.editing.IVector_MediaOverlay(it) }
    }
    val customCompositorDefinition: windows.media.effects.IVideoCompositorDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaOverlayLayer_8(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVideoCompositorDefinition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6d9ba57u, 0xeedau, 0x46c6u, 0xbbe5e398c84168acuL)
    }
}

private fun newMediaOverlayLayer0(compositorDefinition: Inspectable?): COpaquePointer = memScoped {
    val q0 = compositorDefinition?.let { query(it.ptr, guidOf(0x7946b8d0u, 0x2010u, 0x4ae3u, 0x9ab22cef42edd4d2uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMediaOverlayLayerFactory_6(factory("Windows.Media.Editing.MediaOverlayLayer", guidOf(0x947cb473u, 0xa39eu, 0x4362u, 0xabbf9f8b5070a062uL)), q0, out.ptr))
    out.value!!
}

object MediaTrimmingPreference {
    const val Fast: Int = 0
    const val Precise: Int = 1
}

object VideoFramePrecision {
    const val NearestFrame: Int = 0
    const val NearestKeyFrame: Int = 1
}

