@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAudioBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioBuffer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMemoryBuffer_6_11833(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_11834(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AudioBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    val capacity: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioBuffer_6(ptr, out.ptr))
        out.value
    }
    var length: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAudioBuffer_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioBuffer_8(ptr, value))
        }
    fun createReference(): windows.foundation.IMemoryBufferReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMemoryBuffer_6_11833(query(this@AudioBuffer.ptr, guidOf(0xfbc4dd2au, 0x245bu, 0x11e4u, 0xaf98689423260cf8uL)), out.ptr))
        out.value?.let { windows.foundation.IMemoryBufferReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_11834(query(this@AudioBuffer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35175827u, 0x724bu, 0x4c6au, 0xb130f6537f9ae0d0uL)
    }
}

object AudioBufferAccessMode {
    const val Read: Int = 0
    const val ReadWrite: Int = 1
    const val Write: Int = 2
}

private fun abiIAudioFrame_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_11838(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_11838(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIMediaFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrame_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaFrame_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFrameFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class AudioFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(capacity: UInt) : this(newAudioFrame0(capacity))
    fun lockBuffer(mode: Int): windows.media.AudioBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFrame_6(ptr, mode, out.ptr))
        out.value?.let { windows.media.AudioBuffer(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_6(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_7(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
    var relativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_9(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_8(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var systemRelativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_11(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_10(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var duration: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_13(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_12(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var isDiscontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_15(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrame_14(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), (if (value) 1 else 0).toUByte()))
        }
    val extendedProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_16(query(this@AudioFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_11834(query(this@AudioFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe36ac304u, 0xaab2u, 0x4277u, 0x9ed043cedf8e29c6uL)
    }
}

private fun newAudioFrame0(capacity: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioFrameFactory_6(factory("Windows.Media.AudioFrame", guidOf(0x91a90adeu, 0x2422u, 0x40a6u, 0xb9ad30d02404317duL)), capacity, out.ptr))
    out.value!!
}

object AudioProcessing {
    const val Default: Int = 0
    const val Raw: Int = 1
}

private fun abiIAutoRepeatModeChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutoRepeatModeChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedAutoRepeatMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutoRepeatModeChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea137efau, 0xd852u, 0x438eu, 0x882bc990109a78f4uL)
    }
}

private fun abiIMediaExtension_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMediaExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setProperties(configuration: Inspectable?): Unit = memScoped {
        val q0 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtension_6(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)
    }
}

class IMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var relativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_9(ptr, out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_8(ptr, q0))
        }
    var systemRelativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_11(ptr, out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_10(ptr, q0))
        }
    var duration: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_13(ptr, out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_12(ptr, q0))
        }
    var isDiscontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrame_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    val extendedProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_16(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)
    }
}

private fun abiIMediaMarker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaMarker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaMarker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMediaMarker(ptr: COpaquePointer) : Inspectable(ptr) {
    val time: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaMarker_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val mediaMarkerType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaMarker_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaMarker_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1803def8u, 0xdca5u, 0x4b6fu, 0x9c20e3d3c0643625uL)
    }
}

val IID_IVectorView_IMediaMarker: CValue<GUID> get() = guidOf(0xb543562cu, 0x2b1u, 0x5824u, 0x80a89854130cdadduL)

private fun abiIVectorView_1_6_11854(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11855(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IMediaMarker(ptr: COpaquePointer) : ComVector<windows.media.IMediaMarker?>(ptr) {
    override operator fun get(index: UInt): windows.media.IMediaMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11854(ptr, index, out.ptr))
        out.value?.let { windows.media.IMediaMarker(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb543562cu, 0x2b1u, 0x5824u, 0x80a89854130cdadduL)
    }
}

private fun abiIMediaMarkers_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMediaMarkers(ptr: COpaquePointer) : Inspectable(ptr) {
    val markers: windows.media.IVectorView_IMediaMarker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaMarkers_6(ptr, out.ptr))
        out.value?.let { windows.media.IVectorView_IMediaMarker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafeab189u, 0xf8ddu, 0x466eu, 0xaa10920b52353fdfuL)
    }
}

private fun abiIImageDisplayProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageDisplayProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageDisplayProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageDisplayProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageDisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageDisplayProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIImageDisplayProperties_7(ptr, h0))
        }
    var subtitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageDisplayProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIImageDisplayProperties_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd0bc7efu, 0x54e7u, 0x411fu, 0x9933f0e98b0a96d2uL)
    }
}

private fun abiIMediaControl_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_35(self: COpaquePointer?, a0: UByte): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaControl_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaControl_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaControl(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun onSoundLevelChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onPlayPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onPausePressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onStopPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 12, 13, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onPlayPauseTogglePressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 14, 15, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRecordPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 16, 17, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onNextTrackPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 18, 19, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onPreviousTrackPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 20, 21, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onFastForwardPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 22, 23, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRewindPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 24, 25, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onChannelUpPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 26, 27, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onChannelDownPressed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), 28, 29, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val soundLevel: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMediaControl_30(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), out.ptr))
            out.value
        }
    
        var trackName: String
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaControl_32(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), out.ptr))
            takeHstring(out.value)
        }
            set(value) = memScoped {
                val h0 = hstringOf(value)
                checkHresult(abiIMediaControl_31(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), h0))
            }
    
        var artistName: String
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaControl_34(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), out.ptr))
            takeHstring(out.value)
        }
            set(value) = memScoped {
                val h0 = hstringOf(value)
                checkHresult(abiIMediaControl_33(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), h0))
            }
    
        var isPlaying: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMediaControl_36(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIMediaControl_35(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var albumArt: windows.foundation.Uri?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaControl_38(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
            set(value) = memScoped {
                checkHresult(abiIMediaControl_37(factory("Windows.Media.MediaControl", guidOf(0x98f1fbe1u, 0x7a8du, 0x42cbu, 0xb6fe8fe698264f13uL)), value?.ptr))
            }
    
    }
}

private fun abiIMediaExtensionManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaExtensionManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaExtensionManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaExtensionManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaExtensionManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaExtensionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaExtensionManager"))
    fun registerSchemeHandler(activatableClassId: String, scheme: String): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val h1 = hstringOf(scheme)
        checkHresult(abiIMediaExtensionManager_6(ptr, h0, h1))
        Unit
    }
    fun registerSchemeHandler(activatableClassId: String, scheme: String, configuration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val h1 = hstringOf(scheme)
        val q2 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtensionManager_7(ptr, h0, h1, q2))
        Unit
    }
    fun registerByteStreamHandler(activatableClassId: String, fileExtension: String, mimeType: String): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val h1 = hstringOf(fileExtension)
        val h2 = hstringOf(mimeType)
        checkHresult(abiIMediaExtensionManager_8(ptr, h0, h1, h2))
        Unit
    }
    fun registerByteStreamHandler(activatableClassId: String, fileExtension: String, mimeType: String, configuration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val h1 = hstringOf(fileExtension)
        val h2 = hstringOf(mimeType)
        val q3 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaExtensionManager_9(ptr, h0, h1, h2, q3))
        Unit
    }
    fun registerMediaExtensionForAppService(extension: Inspectable?, connection: windows.applicationmodel.appservice.AppServiceConnection?): Unit = memScoped {
        val q0 = extension?.let { query(it.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)) }
        checkHresult(abiIMediaExtensionManager2_6(query(this@MediaExtensionManager.ptr, guidOf(0x5bcebf47u, 0x4043u, 0x4fedu, 0xacaf54ec29dfb1f7uL)), q0, connection?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a25eaf5u, 0x242du, 0x4dfbu, 0x97f469b7c42576ffuL)
    }
}

private fun abiIMediaMarkerTypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaMarkerTypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val bookmark: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaMarkerTypesStatics_6(factory("Windows.Media.MediaMarkerTypes", guidOf(0xbb198040u, 0x482fu, 0x4743u, 0x883245853821ece0uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object MediaPlaybackAutoRepeatMode {
    const val None: Int = 0
    const val Track: Int = 1
    const val List: Int = 2
}

object MediaPlaybackStatus {
    const val Closed: Int = 0
    const val Changing: Int = 1
    const val Stopped: Int = 2
    const val Playing: Int = 3
    const val Paused: Int = 4
}

object MediaPlaybackType {
    const val Unknown: Int = 0
    const val Music: Int = 1
    const val Video: Int = 2
    const val Image: Int = 3
}

private fun abiIMediaProcessingTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaProcessingTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaProcessingTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb8564acu, 0xa351u, 0x4f4eu, 0xb4f09bf2408993dbuL)
    }
}

data class MediaTimeRange(val start: windows.foundation.TimeSpan, val end: windows.foundation.TimeSpan) {
    fun write(memory: COpaquePointer) {
        start.write(shifted(memory, 0L))
        end.write(shifted(memory, 8L))
    }

    companion object {
        fun read(memory: COpaquePointer): MediaTimeRange = MediaTimeRange(windows.foundation.TimeSpan.read(shifted(memory, 0L)), windows.foundation.TimeSpan.read(shifted(memory, 8L)))
    }
}

private fun abiIMediaTimelineController_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaTimelineController_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaTimelineController_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaTimelineController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaTimelineController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaTimelineController_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTimelineController2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MediaTimelineController(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.MediaTimelineController"))
    fun start(): Unit = memScoped {
        checkHresult(abiIMediaTimelineController_6(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIMediaTimelineController_7(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIMediaTimelineController_8(ptr))
        Unit
    }
    var position: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaTimelineController_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaTimelineController_10(ptr, byValue(s0, 8L)))
        }
    var clockRate: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaTimelineController_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaTimelineController_12(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTimelineController_13(ptr, out.ptr))
        out.value
    }
    fun onPositionChanged(handler: (windows.media.MediaTimelineController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x5c43e195u, 0x7d39u, 0x5d0du, 0xa3091991e68acdb7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.MediaTimelineController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStateChanged(handler: (windows.media.MediaTimelineController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x5c43e195u, 0x7d39u, 0x5d0du, 0xa3091991e68acdb7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.MediaTimelineController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var duration: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTimelineController2_6(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaTimelineController2_7(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), q0))
        }
    var isLoopingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaTimelineController2_8(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaTimelineController2_9(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), (if (value) 1 else 0).toUByte()))
        }
    fun onFailed(handler: (windows.media.MediaTimelineController?, windows.media.MediaTimelineControllerFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), 10, 11, delegate2(guidOf(0x7cd62fbu, 0x578du, 0x56a6u, 0xa8efe653eb005d1buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.MediaTimelineController(it) }
            val p1 = lent(a1) { windows.media.MediaTimelineControllerFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnded(handler: (windows.media.MediaTimelineController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaTimelineController.ptr, guidOf(0xef74ea38u, 0x9e72u, 0x4df9u, 0x83556e90c81bbadduL)), 12, 13, delegate2(guidOf(0x5c43e195u, 0x7d39u, 0x5d0du, 0xa3091991e68acdb7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.MediaTimelineController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ed361f3u, 0xb78u, 0x4360u, 0xbf710c841999ea1buL)
    }
}

private fun abiIMediaTimelineControllerFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaTimelineControllerFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaTimelineControllerFailedEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8821f81du, 0x3e77u, 0x43fbu, 0xbe264fc87a044834uL)
    }
}

object MediaTimelineControllerState {
    const val Paused: Int = 0
    const val Running: Int = 1
    const val Stalled: Int = 2
    const val Error: Int = 3
}

private fun abiIMusicDisplayProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties2_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_11900(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_11901(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11854(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11855(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_11902(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_11903(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_11904(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_11905(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_11906(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_11907(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_11908(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11900(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11901(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11902(ptr, out.ptr))
        out.value?.let { windows.media.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_11903(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_11904(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11905(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_11906(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11907(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11908(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIMusicDisplayProperties2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMusicDisplayProperties3_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class MusicDisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicDisplayProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicDisplayProperties_7(ptr, h0))
        }
    var albumArtist: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicDisplayProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicDisplayProperties_9(ptr, h0))
        }
    var artist: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicDisplayProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicDisplayProperties_11(ptr, h0))
        }
    var albumTitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicDisplayProperties2_6(query(this@MusicDisplayProperties.ptr, guidOf(0x368462u, 0x97d3u, 0x44b9u, 0xb00f008afcefaf18uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMusicDisplayProperties2_7(query(this@MusicDisplayProperties.ptr, guidOf(0x368462u, 0x97d3u, 0x44b9u, 0xb00f008afcefaf18uL)), h0))
        }
    var trackNumber: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicDisplayProperties2_8(query(this@MusicDisplayProperties.ptr, guidOf(0x368462u, 0x97d3u, 0x44b9u, 0xb00f008afcefaf18uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMusicDisplayProperties2_9(query(this@MusicDisplayProperties.ptr, guidOf(0x368462u, 0x97d3u, 0x44b9u, 0xb00f008afcefaf18uL)), value))
        }
    val genres: windows.media.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMusicDisplayProperties2_10(query(this@MusicDisplayProperties.ptr, guidOf(0x368462u, 0x97d3u, 0x44b9u, 0xb00f008afcefaf18uL)), out.ptr))
        out.value?.let { windows.media.IVector_String(it) }
    }
    var albumTrackCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMusicDisplayProperties3_6(query(this@MusicDisplayProperties.ptr, guidOf(0x4db51ac1u, 0x681u, 0x4e8cu, 0x9401b8159d9eefc7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMusicDisplayProperties3_7(query(this@MusicDisplayProperties.ptr, guidOf(0x4db51ac1u, 0x681u, 0x4e8cu, 0x9401b8159d9eefc7uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bbf0c59u, 0xd0a0u, 0x4d26u, 0x92a0f978e1d18e7buL)
    }
}

private fun abiIPlaybackPositionChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaybackPositionChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedPlaybackPosition: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPlaybackPositionChangeRequestedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4493f88u, 0xeb28u, 0x4961u, 0x9c14335e44f3e125uL)
    }
}

private fun abiIPlaybackRateChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaybackRateChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedPlaybackRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaybackRateChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ce2c41fu, 0x3cd6u, 0x4f77u, 0x9ba7eb27c26a2140uL)
    }
}

private fun abiIShuffleEnabledChangeRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShuffleEnabledChangeRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedShuffleEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIShuffleEnabledChangeRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49b593feu, 0x4fd0u, 0x4666u, 0xa314c0e01940d302uL)
    }
}

object SoundLevel {
    const val Muted: Int = 0
    const val Low: Int = 1
    const val Full: Int = 2
}

private fun abiISystemMediaTransportControls_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControls_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls_31(self: COpaquePointer?, a0: UByte): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControls2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMediaTransportControls2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControls2_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControls2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMediaTransportControls(ptr: COpaquePointer) : Inspectable(ptr) {
    var playbackStatus: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControls_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_7(ptr, value))
        }
    val displayUpdater: windows.media.SystemMediaTransportControlsDisplayUpdater? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControls_8(ptr, out.ptr))
        out.value?.let { windows.media.SystemMediaTransportControlsDisplayUpdater(it) }
    }
    val soundLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControls_9(ptr, out.ptr))
        out.value
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPlayEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isStopEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPauseEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRecordEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isFastForwardEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRewindEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPreviousEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isNextEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isChannelUpEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_28(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_29(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isChannelDownEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls_30(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls_31(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onButtonPressed(handler: (windows.media.SystemMediaTransportControls?, windows.media.SystemMediaTransportControlsButtonPressedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0x557e996u, 0x7b23u, 0x5baeu, 0xaa81ea0d671143a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.SystemMediaTransportControlsButtonPressedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertyChanged(handler: (windows.media.SystemMediaTransportControls?, windows.media.SystemMediaTransportControlsPropertyChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0x9fd61dadu, 0x1746u, 0x5fa1u, 0xa908ef7cb4603c85uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.SystemMediaTransportControlsPropertyChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var autoRepeatMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControls2_6(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls2_7(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), value))
        }
    var shuffleEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemMediaTransportControls2_8(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls2_9(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), (if (value) 1 else 0).toUByte()))
        }
    var playbackRate: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISystemMediaTransportControls2_10(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControls2_11(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), value))
        }
    fun updateTimelineProperties(timelineProperties: windows.media.SystemMediaTransportControlsTimelineProperties?): Unit = memScoped {
        checkHresult(abiISystemMediaTransportControls2_12(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), timelineProperties?.ptr))
        Unit
    }
    fun onPlaybackPositionChangeRequested(handler: (windows.media.SystemMediaTransportControls?, windows.media.PlaybackPositionChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), 13, 14, delegate2(guidOf(0x44e34f15u, 0xbdc0u, 0x50a7u, 0xace439e91fb753f1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.PlaybackPositionChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackRateChangeRequested(handler: (windows.media.SystemMediaTransportControls?, windows.media.PlaybackRateChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), 15, 16, delegate2(guidOf(0x15eb0182u, 0x6366u, 0x5b9fu, 0xbd8c8ab4fa9d7cd9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.PlaybackRateChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShuffleEnabledChangeRequested(handler: (windows.media.SystemMediaTransportControls?, windows.media.ShuffleEnabledChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), 17, 18, delegate2(guidOf(0x17ecea80u, 0x27e4u, 0x5daeu, 0xabb4c858ad1c5307uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.ShuffleEnabledChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAutoRepeatModeChangeRequested(handler: (windows.media.SystemMediaTransportControls?, windows.media.AutoRepeatModeChangeRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SystemMediaTransportControls.ptr, guidOf(0xea98d2f6u, 0x7f3cu, 0x4af2u, 0xa58672889808efb1uL)), 19, 20, delegate2(guidOf(0xa6214bdeu, 0x2d5u, 0x55b3u, 0xab0dc6031be70da1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.SystemMediaTransportControls(it) }
            val p1 = lent(a1) { windows.media.AutoRepeatModeChangeRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99fa3ff4u, 0x1742u, 0x42a6u, 0x902e087d41f965ecuL)
        fun getForCurrentView(): windows.media.SystemMediaTransportControls? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemMediaTransportControlsStatics_6(factory("Windows.Media.SystemMediaTransportControls", guidOf(0x43ba380au, 0xeca4u, 0x4832u, 0x91abd415fae484c6uL)), out.ptr))
            out.value?.let { windows.media.SystemMediaTransportControls(it) }
        }
    
    }
}

object SystemMediaTransportControlsButton {
    const val Play: Int = 0
    const val Pause: Int = 1
    const val Stop: Int = 2
    const val Record: Int = 3
    const val FastForward: Int = 4
    const val Rewind: Int = 5
    const val Next: Int = 6
    const val Previous: Int = 7
    const val ChannelUp: Int = 8
    const val ChannelDown: Int = 9
}

private fun abiISystemMediaTransportControlsButtonPressedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMediaTransportControlsButtonPressedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val button: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControlsButtonPressedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7f47116u, 0xa56fu, 0x4dc8u, 0x9e1192031f4a87c2uL)
    }
}

private fun abiISystemMediaTransportControlsDisplayUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControlsDisplayUpdater_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsDisplayUpdater_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISystemMediaTransportControlsDisplayUpdater_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISystemMediaTransportControlsDisplayUpdater_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMediaTransportControlsDisplayUpdater_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SystemMediaTransportControlsDisplayUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControlsDisplayUpdater_7(ptr, value))
        }
    var appMediaId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISystemMediaTransportControlsDisplayUpdater_9(ptr, h0))
        }
    var thumbnail: windows.storage.streams.RandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISystemMediaTransportControlsDisplayUpdater_11(ptr, value?.ptr))
        }
    val musicProperties: windows.media.MusicDisplayProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_12(ptr, out.ptr))
        out.value?.let { windows.media.MusicDisplayProperties(it) }
    }
    val videoProperties: windows.media.VideoDisplayProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_13(ptr, out.ptr))
        out.value?.let { windows.media.VideoDisplayProperties(it) }
    }
    val imageProperties: windows.media.ImageDisplayProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_14(ptr, out.ptr))
        out.value?.let { windows.media.ImageDisplayProperties(it) }
    }
    suspend fun copyFromFileAsync(type: Int, source: windows.storage.StorageFile?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemMediaTransportControlsDisplayUpdater_15(ptr, type, source?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun clearAll(): Unit = memScoped {
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_16(ptr))
        Unit
    }
    fun update(): Unit = memScoped {
        checkHresult(abiISystemMediaTransportControlsDisplayUpdater_17(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8abbc53eu, 0xfa55u, 0x4ecfu, 0xad8ec984e5dd1550uL)
    }
}

object SystemMediaTransportControlsProperty {
    const val SoundLevel: Int = 0
}

private fun abiISystemMediaTransportControlsPropertyChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMediaTransportControlsPropertyChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val property: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemMediaTransportControlsPropertyChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0ca0936u, 0x339bu, 0x4cb3u, 0x8eeb737607f56e08uL)
    }
}

private fun abiISystemMediaTransportControlsTimelineProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsTimelineProperties_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControlsTimelineProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsTimelineProperties_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControlsTimelineProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsTimelineProperties_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControlsTimelineProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsTimelineProperties_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISystemMediaTransportControlsTimelineProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaTransportControlsTimelineProperties_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SystemMediaTransportControlsTimelineProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.SystemMediaTransportControlsTimelineProperties"))
    var startTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemMediaTransportControlsTimelineProperties_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISystemMediaTransportControlsTimelineProperties_7(ptr, byValue(s0, 8L)))
        }
    var endTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemMediaTransportControlsTimelineProperties_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISystemMediaTransportControlsTimelineProperties_9(ptr, byValue(s0, 8L)))
        }
    var minSeekTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemMediaTransportControlsTimelineProperties_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISystemMediaTransportControlsTimelineProperties_11(ptr, byValue(s0, 8L)))
        }
    var maxSeekTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemMediaTransportControlsTimelineProperties_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISystemMediaTransportControlsTimelineProperties_13(ptr, byValue(s0, 8L)))
        }
    var position: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemMediaTransportControlsTimelineProperties_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISystemMediaTransportControlsTimelineProperties_15(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5125316au, 0xc3a2u, 0x475bu, 0x850793534dc88f15uL)
    }
}

private fun abiIVideoDisplayProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDisplayProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDisplayProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDisplayProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoDisplayProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoDisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDisplayProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVideoDisplayProperties_7(ptr, h0))
        }
    var subtitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDisplayProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVideoDisplayProperties_9(ptr, h0))
        }
    val genres: windows.media.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoDisplayProperties2_6(query(this@VideoDisplayProperties.ptr, guidOf(0xb410e1ceu, 0xab52u, 0x41abu, 0xa486cc10fab152f9uL)), out.ptr))
        out.value?.let { windows.media.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5609fdb1u, 0x5d2du, 0x4872u, 0x817045dee5bc2f5cuL)
    }
}

private fun abiIVideoEffectsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoEffects(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val videoStabilization: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoEffectsStatics_6(factory("Windows.Media.VideoEffects", guidOf(0x1fcda5e8u, 0xbaf1u, 0x4521u, 0x980c3bcebb44cf38uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIVideoFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoFrame_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_BitmapBounds: CValue<GUID> get() = guidOf(0xaa19da70u, 0xdee6u, 0x5b42u, 0xb5622fcd218c34cauL)

class IReference_BitmapBounds(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.graphics.imaging.BitmapBounds get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_11838(ptr, out))
        windows.graphics.imaging.BitmapBounds.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa19da70u, 0xdee6u, 0x5b42u, 0xb5622fcd218c34cauL)
    }
}

private fun abiIVideoFrame2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIVideoFrameStatics_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIVideoFrameStatics_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4))

private fun abiIVideoFrameStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoFrameStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoFrameFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIVideoFrameFactory_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

class VideoFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(format: Int, width: Int, height: Int) : this(newVideoFrame0(format, width, height))
    constructor(format: Int, width: Int, height: Int, alpha: Int) : this(newVideoFrame1(format, width, height, alpha))
    val softwareBitmap: windows.graphics.imaging.SoftwareBitmap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoFrame_6(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    suspend fun copyToAsync(frame: windows.media.VideoFrame?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrame_7(ptr, frame?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val direct3DSurface: windows.graphics.directx.direct3d11.IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoFrame_8(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    val type: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_6(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_7(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
    var relativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_9(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_8(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var systemRelativeTime: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_11(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_10(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var duration: windows.media.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_13(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.media.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaFrame_12(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), q0))
        }
    var isDiscontinuous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrame_15(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrame_14(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), (if (value) 1 else 0).toUByte()))
        }
    val extendedProperties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrame_16(query(this@VideoFrame.ptr, guidOf(0xbfb52f8cu, 0x5943u, 0x47d8u, 0x8e1005308aa5fbd0uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_11834(query(this@VideoFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun copyToAsync(frame: windows.media.VideoFrame?, sourceBounds: Inspectable?, destinationBounds: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = sourceBounds?.let { query(it.ptr, guidOf(0xaa19da70u, 0xdee6u, 0x5b42u, 0xb5622fcd218c34cauL)) }
            val q2 = destinationBounds?.let { query(it.ptr, guidOf(0xaa19da70u, 0xdee6u, 0x5b42u, 0xb5622fcd218c34cauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrame2_6(query(this@VideoFrame.ptr, guidOf(0x3837840du, 0x336cu, 0x4366u, 0x8d46060798736c5duL)), frame?.ptr, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc06625u, 0x90fcu, 0x4c92u, 0xbd957ded21819d1cuL)
        fun createAsDirect3D11SurfaceBacked(format: Int, width: Int, height: Int): windows.media.VideoFrame? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrameStatics_6(factory("Windows.Media.VideoFrame", guidOf(0xab2a556fu, 0x6111u, 0x4b33u, 0x8ec32b209a02e17auL)), format, width, height, out.ptr))
            out.value?.let { windows.media.VideoFrame(it) }
        }
    
        fun createAsDirect3D11SurfaceBacked(format: Int, width: Int, height: Int, device: Inspectable?): windows.media.VideoFrame? = memScoped {
            val q3 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrameStatics_7(factory("Windows.Media.VideoFrame", guidOf(0xab2a556fu, 0x6111u, 0x4b33u, 0x8ec32b209a02e17auL)), format, width, height, q3, out.ptr))
            out.value?.let { windows.media.VideoFrame(it) }
        }
    
        fun createWithSoftwareBitmap(bitmap: windows.graphics.imaging.SoftwareBitmap?): windows.media.VideoFrame? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrameStatics_8(factory("Windows.Media.VideoFrame", guidOf(0xab2a556fu, 0x6111u, 0x4b33u, 0x8ec32b209a02e17auL)), bitmap?.ptr, out.ptr))
            out.value?.let { windows.media.VideoFrame(it) }
        }
    
        fun createWithDirect3D11Surface(surface: Inspectable?): windows.media.VideoFrame? = memScoped {
            val q0 = surface?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVideoFrameStatics_9(factory("Windows.Media.VideoFrame", guidOf(0xab2a556fu, 0x6111u, 0x4b33u, 0x8ec32b209a02e17auL)), q0, out.ptr))
            out.value?.let { windows.media.VideoFrame(it) }
        }
    
    }
}

private fun newVideoFrame0(format: Int, width: Int, height: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoFrameFactory_6(factory("Windows.Media.VideoFrame", guidOf(0x14b6d69u, 0x2228u, 0x4c92u, 0x92ff50c380d3e776uL)), format, width, height, out.ptr))
    out.value!!
}

private fun newVideoFrame1(format: Int, width: Int, height: Int, alpha: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoFrameFactory_7(factory("Windows.Media.VideoFrame", guidOf(0x14b6d69u, 0x2228u, 0x4c92u, 0x92ff50c380d3e776uL)), format, width, height, alpha, out.ptr))
    out.value!!
}

