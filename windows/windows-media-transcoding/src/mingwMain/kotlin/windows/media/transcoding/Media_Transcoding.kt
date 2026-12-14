@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.transcoding

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMediaTranscoder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaTranscoder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaTranscoder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaTranscoder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaTranscoder_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMediaTranscoder_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMediaTranscoder_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_PrepareTranscodeResult: CValue<GUID> get() = guidOf(0xf5f07c13u, 0x3047u, 0x5babu, 0x8eb76e5d7d14afaeuL)

private fun abiIMediaTranscoder_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaTranscoder_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaTranscoder2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaTranscoder2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTranscoder2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class MediaTranscoder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Transcoding.MediaTranscoder"))
    var trimStartTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaTranscoder_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaTranscoder_6(ptr, byValue(s0, 8L)))
        }
    var trimStopTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaTranscoder_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMediaTranscoder_8(ptr, byValue(s0, 8L)))
        }
    var alwaysReencode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaTranscoder_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaTranscoder_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var hardwareAccelerationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaTranscoder_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaTranscoder_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun addAudioEffect(activatableClassId: String): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        checkHresult(abiIMediaTranscoder_14(ptr, h0))
        Unit
    }
    fun addAudioEffect(activatableClassId: String, effectRequired: Boolean, configuration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val q2 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaTranscoder_15(ptr, h0, (if (effectRequired) 1 else 0).toUByte(), q2))
        Unit
    }
    fun addVideoEffect(activatableClassId: String): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        checkHresult(abiIMediaTranscoder_16(ptr, h0))
        Unit
    }
    fun addVideoEffect(activatableClassId: String, effectRequired: Boolean, configuration: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(activatableClassId)
        val q2 = configuration?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
        checkHresult(abiIMediaTranscoder_17(ptr, h0, (if (effectRequired) 1 else 0).toUByte(), q2))
        Unit
    }
    fun clearEffects(): Unit = memScoped {
        checkHresult(abiIMediaTranscoder_18(ptr))
        Unit
    }
    suspend fun prepareFileTranscodeAsync(source: Inspectable?, destination: Inspectable?, profile: windows.media.mediaproperties.MediaEncodingProfile?): windows.media.transcoding.PrepareTranscodeResult? {
        val operation = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val q1 = destination?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaTranscoder_19(ptr, q0, q1, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa44d7d07u, 0x8f74u, 0x52eeu, 0x9f02c2b244b4ff2auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.transcoding.PrepareTranscodeResult(it) }
            }
        }
    }
    suspend fun prepareStreamTranscodeAsync(source: Inspectable?, destination: Inspectable?, profile: windows.media.mediaproperties.MediaEncodingProfile?): windows.media.transcoding.PrepareTranscodeResult? {
        val operation = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = destination?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaTranscoder_20(ptr, q0, q1, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa44d7d07u, 0x8f74u, 0x52eeu, 0x9f02c2b244b4ff2auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.transcoding.PrepareTranscodeResult(it) }
            }
        }
    }
    suspend fun prepareMediaStreamSourceTranscodeAsync(source: Inspectable?, destination: Inspectable?, profile: windows.media.mediaproperties.MediaEncodingProfile?): windows.media.transcoding.PrepareTranscodeResult? {
        val operation = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)) }
            val q1 = destination?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaTranscoder2_6(query(this@MediaTranscoder.ptr, guidOf(0x40531d74u, 0x35e0u, 0x4f04u, 0x8574ca8bc4e5a082uL)), q0, q1, profile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa44d7d07u, 0x8f74u, 0x52eeu, 0x9f02c2b244b4ff2auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.transcoding.PrepareTranscodeResult(it) }
            }
        }
    }
    var videoProcessingAlgorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaTranscoder2_8(query(this@MediaTranscoder.ptr, guidOf(0x40531d74u, 0x35e0u, 0x4f04u, 0x8574ca8bc4e5a082uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaTranscoder2_7(query(this@MediaTranscoder.ptr, guidOf(0x40531d74u, 0x35e0u, 0x4f04u, 0x8574ca8bc4e5a082uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x190c99d2u, 0xa0aau, 0x4d34u, 0x86bceed1b12c2f5buL)
    }
}

object MediaVideoProcessingAlgorithm {
    const val Default: Int = 0
    const val MrfCrf444: Int = 1
}

private fun abiIPrepareTranscodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrepareTranscodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncActionWithProgress_Double: CValue<GUID> get() = guidOf(0x4f1430a6u, 0xa825u, 0x56cau, 0xb0471a9bad52ba67uL)

private fun abiIPrepareTranscodeResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrepareTranscodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val canTranscode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrepareTranscodeResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val failureReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrepareTranscodeResult_7(ptr, out.ptr))
        out.value
    }
    suspend fun transcodeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrepareTranscodeResult_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x94d64ac6u, 0x4491u, 0x53efu, 0x8be836481f3ff1e8uL)) { op ->
            results(op, 10)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f25dceu, 0x994fu, 0x4a34u, 0x9d6897ccce1730d6uL)
    }
}

object TranscodeFailureReason {
    const val None: Int = 0
    const val Unknown: Int = 1
    const val InvalidProfile: Int = 2
    const val CodecNotFound: Int = 3
}

