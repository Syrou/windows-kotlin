@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.capture.frames

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAudioMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioMediaFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameReference: windows.media.capture.frames.MediaFrameReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioMediaFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    val audioEncodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioMediaFrame_7(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    fun getAudioFrame(): windows.media.AudioFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioMediaFrame_8(ptr, out.ptr))
        out.value?.let { windows.media.AudioFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3a9feffu, 0x8021u, 0x441bu, 0x9a46e7f0137b7981uL)
    }
}

private fun abiIBufferMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBufferMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BufferMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameReference: windows.media.capture.frames.MediaFrameReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBufferMediaFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    val buffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBufferMediaFrame_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5b153c7u, 0x9b84u, 0x4062u, 0xb79ca365b2596854uL)
    }
}

private fun abiIDepthMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDepthMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDepthMediaFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDepthMediaFrame_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDepthMediaFrame2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDepthMediaFrame2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DepthMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameReference: windows.media.capture.frames.MediaFrameReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDepthMediaFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    val videoMediaFrame: windows.media.capture.frames.VideoMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDepthMediaFrame_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrame(it) }
    }
    val depthFormat: windows.media.capture.frames.DepthMediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDepthMediaFrame_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.DepthMediaFrameFormat(it) }
    }
    fun tryCreateCoordinateMapper(cameraIntrinsics: windows.media.devices.core.CameraIntrinsics?, coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.media.devices.core.DepthCorrelatedCoordinateMapper? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDepthMediaFrame_9(ptr, cameraIntrinsics?.ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.media.devices.core.DepthCorrelatedCoordinateMapper(it) }
    }
    val maxReliableDepth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDepthMediaFrame2_6(query(this@DepthMediaFrame.ptr, guidOf(0x6cca473du, 0xc4a4u, 0x4176u, 0xb0cd33eae3b35aa3uL)), out.ptr))
        out.value
    }
    val minReliableDepth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDepthMediaFrame2_7(query(this@DepthMediaFrame.ptr, guidOf(0x6cca473du, 0xc4a4u, 0x4176u, 0xb0cd33eae3b35aa3uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47135e4fu, 0x8549u, 0x45c0u, 0x925b80d35efdb10auL)
    }
}

private fun abiIDepthMediaFrameFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDepthMediaFrameFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DepthMediaFrameFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoFormat: windows.media.capture.frames.VideoMediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDepthMediaFrameFormat_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrameFormat(it) }
    }
    val depthScaleInMeters: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDepthMediaFrameFormat_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc312cf40u, 0xd729u, 0x453eu, 0x87802e04f140d28euL)
    }
}

private fun abiIInfraredMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInfraredMediaFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InfraredMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameReference: windows.media.capture.frames.MediaFrameReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInfraredMediaFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    val videoMediaFrame: windows.media.capture.frames.VideoMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInfraredMediaFrame_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrame(it) }
    }
    val isIlluminated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInfraredMediaFrame_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fd13503u, 0x4bu, 0x4f0eu, 0x91ac465299b41658uL)
    }
}

class MediaFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb430addu, 0xa490u, 0x4435u, 0xada19affd55239f7uL)
    }
}

private fun abiIMediaFrameFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_Object: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)

private fun abiIMapView_2_7_12895(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_12895(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)
    }
}

private fun abiIMediaFrameFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameFormat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameFormat2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    val majorType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subtype: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val frameRate: windows.media.mediaproperties.MediaRatio? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat_8(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    val properties: windows.media.capture.frames.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IMapView_Guid_Object(it) }
    }
    val videoFormat: windows.media.capture.frames.VideoMediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat_10(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrameFormat(it) }
    }
    val audioEncodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameFormat2_6(query(this@MediaFrameFormat.ptr, guidOf(0x63856340u, 0x5e87u, 0x4c10u, 0x86d16df097a6c6a8uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71902b4eu, 0xb279u, 0x4a97u, 0xa9dbbd5a2fb78f39uL)
    }
}

private fun abiIMediaFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MediaFrameReaderStartStatus: CValue<GUID> get() = guidOf(0xdb8e251au, 0xadc6u, 0x5753u, 0x8784c44b4d7c5b07uL)

private fun abiIMediaFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_12902(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaFrameReader2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReader2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MediaFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onFrameArrived(handler: (windows.media.capture.frames.MediaFrameReader?, windows.media.capture.frames.MediaFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd3dd49cbu, 0x8d25u, 0x591au, 0x80f78363d5c03ec9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.frames.MediaFrameReader(it) }
            val p1 = lent(a1) { windows.media.capture.frames.MediaFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryAcquireLatestFrame(): windows.media.capture.frames.MediaFrameReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReader_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    suspend fun startAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameReader_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9f49b2e5u, 0x2f68u, 0x5c58u, 0x8d8b12176ff6ea50uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameReader_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12902(query(this@MediaFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    var acquisitionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameReader2_7(query(this@MediaFrameReader.ptr, guidOf(0x871127b3u, 0x8531u, 0x4050u, 0x87cca13733cf3e9buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaFrameReader2_6(query(this@MediaFrameReader.ptr, guidOf(0x871127b3u, 0x8531u, 0x4050u, 0x87cca13733cf3e9buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4c94395u, 0x2028u, 0x48edu, 0x90b0d1c1b162e24cuL)
    }
}

object MediaFrameReaderAcquisitionMode {
    const val Realtime: Int = 0
    const val Buffered: Int = 1
}

object MediaFrameReaderStartStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val DeviceNotAvailable: Int = 2
    const val OutputFormatNotSupported: Int = 3
    const val ExclusiveControlNotAvailable: Int = 4
}

private fun abiIMediaFrameReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_12907(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_12907(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIMediaFrameReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameReference2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameReference(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameReference_6(ptr, out.ptr))
        out.value
    }
    val format: windows.media.capture.frames.MediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameFormat(it) }
    }
    val systemRelativeTime: windows.media.capture.frames.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IReference_TimeSpan(it) }
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaFrameReference_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val properties: windows.media.capture.frames.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_10(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IMapView_Guid_Object(it) }
    }
    val bufferMediaFrame: windows.media.capture.frames.BufferMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.BufferMediaFrame(it) }
    }
    val videoMediaFrame: windows.media.capture.frames.VideoMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_12(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrame(it) }
    }
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference_13(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12902(query(this@MediaFrameReference.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val audioMediaFrame: windows.media.capture.frames.AudioMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameReference2_6(query(this@MediaFrameReference.ptr, guidOf(0xddbc3eccu, 0xd5b2u, 0x49efu, 0x836a947d989b80c1uL)), out.ptr))
        out.value?.let { windows.media.capture.frames.AudioMediaFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6b88641u, 0xf0dcu, 0x4044u, 0x8dc9961cedd05baduL)
    }
}

private fun abiIMediaFrameSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaFrameFormat: CValue<GUID> get() = guidOf(0xbae2547du, 0x3faeu, 0x55cdu, 0xb20945c3b5b2f816uL)

private fun abiIVectorView_1_6_12917(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_12918(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MediaFrameFormat(ptr: COpaquePointer) : ComVector<windows.media.capture.frames.MediaFrameFormat?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.frames.MediaFrameFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12917(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameFormat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12918(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae2547du, 0x3faeu, 0x55cdu, 0xb20945c3b5b2f816uL)
    }
}

private fun abiIMediaFrameSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSource_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaFrameSource_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaFrameSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val info: windows.media.capture.frames.MediaFrameSourceInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSource_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceInfo(it) }
    }
    val controller: windows.media.capture.frames.MediaFrameSourceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSource_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceController(it) }
    }
    val supportedFormats: windows.media.capture.frames.IVectorView_MediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSource_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IVectorView_MediaFrameFormat(it) }
    }
    val currentFormat: windows.media.capture.frames.MediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSource_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameFormat(it) }
    }
    suspend fun setFormatAsync(format: windows.media.capture.frames.MediaFrameFormat?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameSource_10(ptr, format?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onFormatChanged(handler: (windows.media.capture.frames.MediaFrameSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xc7e61aa7u, 0x4716u, 0x5514u, 0xa913ef1796b98dbduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.frames.MediaFrameSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryGetCameraIntrinsics(format: windows.media.capture.frames.MediaFrameFormat?): windows.media.devices.core.CameraIntrinsics? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSource_13(ptr, format?.ptr, out.ptr))
        out.value?.let { windows.media.devices.core.CameraIntrinsics(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6782953u, 0x90dbu, 0x46a8u, 0x8add2aa884a8d253uL)
    }
}

val IID_IAsyncOperation_MediaFrameSourceGetPropertyResult: CValue<GUID> get() = guidOf(0x80003979u, 0x4986u, 0x52a7u, 0xb227ae6be4d2b5cduL)

private fun abiIMediaFrameSourceController_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_MediaFrameSourceSetPropertyStatus: CValue<GUID> get() = guidOf(0xa1507c16u, 0x5f84u, 0x586eu, 0x8ca9224f37e0e0deuL)

private fun abiIMediaFrameSourceController_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaFrameSourceController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceController3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameSourceController(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getPropertyAsync(propertyId: String): windows.media.capture.frames.MediaFrameSourceGetPropertyResult? {
        val operation = memScoped {
            val h0 = hstringOf(propertyId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameSourceController_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0577f0du, 0xce46u, 0x5c47u, 0x8f7c4ae5626cc76duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.frames.MediaFrameSourceGetPropertyResult(it) }
            }
        }
    }
    suspend fun setPropertyAsync(propertyId: String, propertyValue: Inspectable?): Int {
        val operation = memScoped {
            val h0 = hstringOf(propertyId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameSourceController_7(ptr, h0, propertyValue?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf613663au, 0xc685u, 0x5dc0u, 0xb13360d94303a6e3uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val videoDeviceController: windows.media.devices.VideoDeviceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceController_8(ptr, out.ptr))
        out.value?.let { windows.media.devices.VideoDeviceController(it) }
    }
    val audioDeviceController: windows.media.devices.AudioDeviceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceController3_6(query(this@MediaFrameSourceController.ptr, guidOf(0x1f0cf815u, 0x2464u, 0x4651u, 0xb1e84a82dbdb54deuL)), out.ptr))
        out.value?.let { windows.media.devices.AudioDeviceController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d076635u, 0x316du, 0x4b8fu, 0xb7b6eeb04a8c6525uL)
    }
}

private fun abiIMediaFrameSourceGetPropertyResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceGetPropertyResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameSourceGetPropertyResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameSourceGetPropertyResult_6(ptr, out.ptr))
        out.value
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceGetPropertyResult_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88616c2u, 0x3a64u, 0x4bd5u, 0xbd2be7c898d2f37auL)
    }
}

object MediaFrameSourceGetPropertyStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val NotSupported: Int = 2
    const val DeviceNotAvailable: Int = 3
    const val MaxPropertyValueSizeTooSmall: Int = 4
    const val MaxPropertyValueSizeRequired: Int = 5
}

private fun abiIMediaFrameSourceGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaFrameSourceInfo: CValue<GUID> get() = guidOf(0xdbdb7946u, 0x9b30u, 0x51d0u, 0x9c8cc7105af690e0uL)

class IVectorView_MediaFrameSourceInfo(ptr: COpaquePointer) : ComVector<windows.media.capture.frames.MediaFrameSourceInfo?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.frames.MediaFrameSourceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12917(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12918(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbdb7946u, 0x9b30u, 0x51d0u, 0x9c8cc7105af690e0uL)
    }
}

private fun abiIMediaFrameSourceGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_MediaFrameSourceGroup: CValue<GUID> get() = guidOf(0xa795889fu, 0x6d49u, 0x5687u, 0xaabef2fc6237fa1auL)

private fun abiIMediaFrameSourceGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MediaFrameSourceGroup(ptr: COpaquePointer) : ComVector<windows.media.capture.frames.MediaFrameSourceGroup?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.frames.MediaFrameSourceGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12917(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12918(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd01148aeu, 0xcccdu, 0x56ebu, 0xb2b4a7d2acce14ecuL)
    }
}

val IID_IAsyncOperation_MediaFrameSourceGroup: CValue<GUID> get() = guidOf(0xf3256a87u, 0xb1cfu, 0x5943u, 0xb6649f19367d2779uL)

private fun abiIMediaFrameSourceGroupStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaFrameSourceGroupStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameSourceGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceGroup_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sourceInfos: windows.media.capture.frames.IVectorView_MediaFrameSourceInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceGroup_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IVectorView_MediaFrameSourceInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f605b87u, 0x4832u, 0x4b5fu, 0xae3d412faab37d34uL)
        suspend fun findAllAsync(): windows.media.capture.frames.IVectorView_MediaFrameSourceGroup? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaFrameSourceGroupStatics_6(factory("Windows.Media.Capture.Frames.MediaFrameSourceGroup", guidOf(0x1c48bfc5u, 0x436fu, 0x4508u, 0x94cfd5d8b7326445uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcff78a64u, 0xbd44u, 0x5638u, 0xaf2f540c23b322e7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.capture.frames.IVectorView_MediaFrameSourceGroup(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(id: String): windows.media.capture.frames.MediaFrameSourceGroup? {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMediaFrameSourceGroupStatics_7(factory("Windows.Media.Capture.Frames.MediaFrameSourceGroup", guidOf(0x1c48bfc5u, 0x436fu, 0x4508u, 0x94cfd5d8b7326445uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xadf10eebu, 0x9fc5u, 0x553bu, 0x9164294246992a2auL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.capture.frames.MediaFrameSourceGroup(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaFrameSourceGroupStatics_8(factory("Windows.Media.Capture.Frames.MediaFrameSourceGroup", guidOf(0x1c48bfc5u, 0x436fu, 0x4508u, 0x94cfd5d8b7326445uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMediaFrameSourceInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaCaptureVideoProfileMediaDescription: CValue<GUID> get() = guidOf(0x726c7c8cu, 0x789eu, 0x5fcbu, 0xb31ff9d9d4a3ac42uL)

class IVectorView_MediaCaptureVideoProfileMediaDescription(ptr: COpaquePointer) : ComVector<windows.media.capture.MediaCaptureVideoProfileMediaDescription?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.MediaCaptureVideoProfileMediaDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12917(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfileMediaDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12918(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x726c7c8cu, 0x789eu, 0x5fcbu, 0xb31ff9d9d4a3ac42uL)
    }
}

private fun abiIMediaFrameSourceInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaFrameSourceInfo3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaFrameSourceInfo4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaFrameSourceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mediaStreamType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameSourceInfo_7(ptr, out.ptr))
        out.value
    }
    val sourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameSourceInfo_8(ptr, out.ptr))
        out.value
    }
    val sourceGroup: windows.media.capture.frames.MediaFrameSourceGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceGroup(it) }
    }
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo_10(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val properties: windows.media.capture.frames.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.IMapView_Guid_Object(it) }
    }
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo_12(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val profileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo2_6(query(this@MediaFrameSourceInfo.ptr, guidOf(0x195a7855u, 0x6457u, 0x42c6u, 0xa76919b65bd32e6euL)), out.ptr))
        takeHstring(out.value)
    }
    val videoProfileMediaDescription: windows.media.capture.frames.IVectorView_MediaCaptureVideoProfileMediaDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaFrameSourceInfo2_7(query(this@MediaFrameSourceInfo.ptr, guidOf(0x195a7855u, 0x6457u, 0x42c6u, 0xa76919b65bd32e6euL)), out.ptr))
        out.value?.let { windows.media.capture.frames.IVectorView_MediaCaptureVideoProfileMediaDescription(it) }
    }
    fun getRelativePanel(displayRegion: windows.ui.windowmanagement.DisplayRegion?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaFrameSourceInfo3_6(query(this@MediaFrameSourceInfo.ptr, guidOf(0xca824ab6u, 0x66eau, 0x5885u, 0xa2b626c0eeec3c7buL)), displayRegion?.ptr, out.ptr))
        out.value
    }
    val isShareable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaFrameSourceInfo4_6(query(this@MediaFrameSourceInfo.ptr, guidOf(0x4817d721u, 0x85ebu, 0x470cu, 0x8f3743ca5498e41duL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87bdc9cdu, 0x4601u, 0x408fu, 0x91cf038318cd0af3uL)
    }
}

object MediaFrameSourceKind {
    const val Custom: Int = 0
    const val Color: Int = 1
    const val Infrared: Int = 2
    const val Depth: Int = 3
    const val Audio: Int = 4
    const val Image: Int = 5
    const val Metadata: Int = 6
}

object MediaFrameSourceSetPropertyStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val NotSupported: Int = 2
    const val InvalidValue: Int = 3
    const val DeviceNotAvailable: Int = 4
    const val NotInControl: Int = 5
}

class MultiSourceMediaFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63115e01u, 0xcf51u, 0x48fdu, 0xaab06d693eb48127uL)
    }
}

private fun abiIMultiSourceMediaFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MultiSourceMediaFrameReaderStartStatus: CValue<GUID> get() = guidOf(0xa242b952u, 0x76aau, 0x54e5u, 0xa13ba8707c1098e1uL)

private fun abiIMultiSourceMediaFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiSourceMediaFrameReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiSourceMediaFrameReader2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiSourceMediaFrameReader2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MultiSourceMediaFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onFrameArrived(handler: (windows.media.capture.frames.MultiSourceMediaFrameReader?, windows.media.capture.frames.MultiSourceMediaFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x82b1ad4du, 0x9887u, 0x56f4u, 0x9a9e3ab18b02198cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.frames.MultiSourceMediaFrameReader(it) }
            val p1 = lent(a1) { windows.media.capture.frames.MultiSourceMediaFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryAcquireLatestFrame(): windows.media.capture.frames.MultiSourceMediaFrameReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMultiSourceMediaFrameReader_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MultiSourceMediaFrameReference(it) }
    }
    suspend fun startAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMultiSourceMediaFrameReader_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x18eef24au, 0x3332u, 0x5feeu, 0xa0f072ceed330645uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMultiSourceMediaFrameReader_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12902(query(this@MultiSourceMediaFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    var acquisitionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMultiSourceMediaFrameReader2_7(query(this@MultiSourceMediaFrameReader.ptr, guidOf(0xef5c8abdu, 0xfc5cu, 0x4c6bu, 0x9d813cb9cc637c26uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMultiSourceMediaFrameReader2_6(query(this@MultiSourceMediaFrameReader.ptr, guidOf(0xef5c8abdu, 0xfc5cu, 0x4c6bu, 0x9d813cb9cc637c26uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d144402u, 0xf763u, 0x488du, 0x98f2b437bcf075e7uL)
    }
}

object MultiSourceMediaFrameReaderStartStatus {
    const val Success: Int = 0
    const val NotSupported: Int = 1
    const val InsufficientResources: Int = 2
    const val DeviceNotAvailable: Int = 3
    const val UnknownFailure: Int = 4
}

private fun abiIMultiSourceMediaFrameReference_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MultiSourceMediaFrameReference(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryGetFrameReferenceBySourceId(sourceId: String): windows.media.capture.frames.MediaFrameReference? = memScoped {
        val h0 = hstringOf(sourceId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMultiSourceMediaFrameReference_6(ptr, h0, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12902(query(this@MultiSourceMediaFrameReference.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21964b1au, 0x7fe2u, 0x44d6u, 0x92e5298e6d2810e9uL)
    }
}

private fun abiIVideoMediaFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrame_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoMediaFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameReference: windows.media.capture.frames.MediaFrameReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameReference(it) }
    }
    val videoFormat: windows.media.capture.frames.VideoMediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.VideoMediaFrameFormat(it) }
    }
    val softwareBitmap: windows.graphics.imaging.SoftwareBitmap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_8(ptr, out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    val direct3DSurface: windows.graphics.directx.direct3d11.IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_9(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    val cameraIntrinsics: windows.media.devices.core.CameraIntrinsics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_10(ptr, out.ptr))
        out.value?.let { windows.media.devices.core.CameraIntrinsics(it) }
    }
    val infraredMediaFrame: windows.media.capture.frames.InfraredMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.InfraredMediaFrame(it) }
    }
    val depthMediaFrame: windows.media.capture.frames.DepthMediaFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_12(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.DepthMediaFrame(it) }
    }
    fun getVideoFrame(): windows.media.VideoFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrame_13(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd4ccbu, 0x32bdu, 0x4fe1u, 0xa0137cc13cf5dbcfuL)
    }
}

private fun abiIVideoMediaFrameFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrameFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrameFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoMediaFrameFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoMediaFrameFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaFrameFormat: windows.media.capture.frames.MediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrameFormat_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameFormat(it) }
    }
    val depthFormat: windows.media.capture.frames.DepthMediaFrameFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoMediaFrameFormat_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.DepthMediaFrameFormat(it) }
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoMediaFrameFormat_8(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoMediaFrameFormat_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46027fc0u, 0xd71bu, 0x45c7u, 0x8f146d9a0ae604e4uL)
    }
}

