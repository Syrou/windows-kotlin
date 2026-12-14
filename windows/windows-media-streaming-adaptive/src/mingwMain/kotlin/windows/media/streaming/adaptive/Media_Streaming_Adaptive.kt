@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.streaming.adaptive

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdaptiveMediaSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAdaptiveMediaSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAdaptiveMediaSource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

private fun abiIVectorView_1_6_15322(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15323(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_15322(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15323(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIAdaptiveMediaSource_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_15325(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_15325(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIAdaptiveMediaSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAdaptiveMediaSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15325(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIAdaptiveMediaSource3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSource3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_15341(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAdaptiveMediaSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_AdaptiveMediaSourceCreationResult: CValue<GUID> get() = guidOf(0xbe0bcc1du, 0xd606u, 0x59d2u, 0xb2f9ff204543da12uL)

private fun abiIAdaptiveMediaSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAdaptiveMediaSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAdaptiveMediaSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAdaptiveMediaSourceStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class AdaptiveMediaSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val isLive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdaptiveMediaSource_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var desiredLiveOffset: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdaptiveMediaSource_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAdaptiveMediaSource_8(ptr, byValue(s0, 8L)))
        }
    var initialBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSource_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveMediaSource_10(ptr, value))
        }
    val currentDownloadBitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSource_11(ptr, out.ptr))
        out.value
    }
    val currentPlaybackBitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSource_12(ptr, out.ptr))
        out.value
    }
    val availableBitrates: windows.media.streaming.adaptive.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource_13(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IVectorView_UInt32(it) }
    }
    var desiredMinBitrate: windows.media.streaming.adaptive.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource_14(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIAdaptiveMediaSource_15(ptr, q0))
        }
    var desiredMaxBitrate: windows.media.streaming.adaptive.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource_16(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIAdaptiveMediaSource_17(ptr, q0))
        }
    val audioOnlyPlayback: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdaptiveMediaSource_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val inboundBitsPerSecond: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAdaptiveMediaSource_19(ptr, out.ptr))
        out.value
    }
    var inboundBitsPerSecondWindow: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdaptiveMediaSource_20(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAdaptiveMediaSource_21(ptr, byValue(s0, 8L)))
        }
    fun onDownloadBitrateChanged(handler: (windows.media.streaming.adaptive.AdaptiveMediaSource?, windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadBitrateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0xad268cafu, 0x7da0u, 0x5ad4u, 0x8585ceeb903dbd50uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadBitrateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlaybackBitrateChanged(handler: (windows.media.streaming.adaptive.AdaptiveMediaSource?, windows.media.streaming.adaptive.AdaptiveMediaSourcePlaybackBitrateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0xdf4f4e89u, 0x6173u, 0x539bu, 0x94d869b7cb7578a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourcePlaybackBitrateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadRequested(handler: (windows.media.streaming.adaptive.AdaptiveMediaSource?, windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0xd3b7dbf1u, 0xfd8eu, 0x589eu, 0x9c7fba67397e50cduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadCompleted(handler: (windows.media.streaming.adaptive.AdaptiveMediaSource?, windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0xcef775ddu, 0x25b2u, 0x5588u, 0x8d51dacdea660a7duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDownloadFailed(handler: (windows.media.streaming.adaptive.AdaptiveMediaSource?, windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0x6ee5cc44u, 0x49adu, 0x5138u, 0xab47f5c075a2bc34uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val advancedSettings: windows.media.streaming.adaptive.AdaptiveMediaSourceAdvancedSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource2_6(query(this@AdaptiveMediaSource.ptr, guidOf(0x17890342u, 0x6760u, 0x4bb9u, 0xa58af7aa98b08c0euL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceAdvancedSettings(it) }
    }
    val minLiveOffset: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource3_6(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val maxSeekableWindowSize: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource3_7(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    var desiredSeekableWindowSize: windows.media.streaming.adaptive.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource3_8(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIAdaptiveMediaSource3_9(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), q0))
        }
    val diagnostics: windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnostics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource3_10(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnostics(it) }
    }
    fun getCorrelatedTimes(): windows.media.streaming.adaptive.AdaptiveMediaSourceCorrelatedTimes? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSource3_11(query(this@AdaptiveMediaSource.ptr, guidOf(0xba7023fdu, 0xc334u, 0x461bu, 0xa36ec99f54f7174auL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceCorrelatedTimes(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15341(query(this@AdaptiveMediaSource.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c7332efu, 0xd39fu, 0x4396u, 0xb4d9043957a7c964uL)
        fun isContentTypeSupported(contentType: String): Boolean = memScoped {
            val h0 = hstringOf(contentType)
            val out = alloc<UByteVar>()
            checkHresult(abiIAdaptiveMediaSourceStatics_6(factory("Windows.Media.Streaming.Adaptive.AdaptiveMediaSource", guidOf(0x50a6bd5du, 0x66efu, 0x4cd3u, 0x95799e660507dc3fuL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun createFromUriAsync(uri: windows.foundation.Uri?): windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdaptiveMediaSourceStatics_7(factory("Windows.Media.Streaming.Adaptive.AdaptiveMediaSource", guidOf(0x50a6bd5du, 0x66efu, 0x4cd3u, 0x95799e660507dc3fuL)), uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd68cc00u, 0x724cu, 0x5a76u, 0xa4371464ebdda4acuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult(it) }
                }
            }
        }
    
        suspend fun createFromUriAsync(uri: windows.foundation.Uri?, httpClient: windows.web.http.HttpClient?): windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdaptiveMediaSourceStatics_8(factory("Windows.Media.Streaming.Adaptive.AdaptiveMediaSource", guidOf(0x50a6bd5du, 0x66efu, 0x4cd3u, 0x95799e660507dc3fuL)), uri?.ptr, httpClient?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd68cc00u, 0x724cu, 0x5a76u, 0xa4371464ebdda4acuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult(it) }
                }
            }
        }
    
        suspend fun createFromStreamAsync(stream: Inspectable?, uri: windows.foundation.Uri?, contentType: String): windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val h2 = hstringOf(contentType)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdaptiveMediaSourceStatics_9(factory("Windows.Media.Streaming.Adaptive.AdaptiveMediaSource", guidOf(0x50a6bd5du, 0x66efu, 0x4cd3u, 0x95799e660507dc3fuL)), q0, uri?.ptr, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd68cc00u, 0x724cu, 0x5a76u, 0xa4371464ebdda4acuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult(it) }
                }
            }
        }
    
        suspend fun createFromStreamAsync(stream: Inspectable?, uri: windows.foundation.Uri?, contentType: String, httpClient: windows.web.http.HttpClient?): windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val h2 = hstringOf(contentType)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdaptiveMediaSourceStatics_10(factory("Windows.Media.Streaming.Adaptive.AdaptiveMediaSource", guidOf(0x50a6bd5du, 0x66efu, 0x4cd3u, 0x95799e660507dc3fuL)), q0, uri?.ptr, h2, httpClient?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd68cc00u, 0x724cu, 0x5a76u, 0xa4371464ebdda4acuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceCreationResult(it) }
                }
            }
        }
    
    }
}

private fun abiIAdaptiveMediaSourceAdvancedSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceAdvancedSettings_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_15325(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIAdaptiveMediaSourceAdvancedSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceAdvancedSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceAdvancedSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceAdvancedSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceAdvancedSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var allSegmentsIndependent: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var desiredBitrateHeadroomRatio: windows.media.streaming.adaptive.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_9(ptr, q0))
        }
    var bitrateDowngradeTriggerRatio: windows.media.streaming.adaptive.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_10(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIAdaptiveMediaSourceAdvancedSettings_11(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55db1680u, 0x1aebu, 0x47dcu, 0xaa089a11610ba45auL)
    }
}

private fun abiIAdaptiveMediaSourceCorrelatedTimes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceCorrelatedTimes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15325(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAdaptiveMediaSourceCorrelatedTimes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceCorrelatedTimes(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceCorrelatedTimes_6(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val presentationTimeStamp: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceCorrelatedTimes_7(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val programDateTime: windows.media.streaming.adaptive.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceCorrelatedTimes_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5108787u, 0xe032u, 0x48e1u, 0xab8d002b0b3051dfuL)
    }
}

private fun abiIAdaptiveMediaSourceCreationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceCreationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceCreationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceCreationResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceCreationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceCreationResult_6(ptr, out.ptr))
        out.value
    }
    val mediaSource: windows.media.streaming.adaptive.AdaptiveMediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceCreationResult_7(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSource(it) }
    }
    val httpResponseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceCreationResult_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdaptiveMediaSourceCreationResult2_6(query(this@AdaptiveMediaSourceCreationResult.ptr, guidOf(0x1c3243bfu, 0x1c44u, 0x404bu, 0xa201df45ac7898e8uL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4686b6b2u, 0x800fu, 0x4e31u, 0x909376d4782013e7uL)
    }
}

object AdaptiveMediaSourceCreationStatus {
    const val Success: Int = 0
    const val ManifestDownloadFailure: Int = 1
    const val ManifestParseFailure: Int = 2
    const val UnsupportedManifestContentType: Int = 3
    const val UnsupportedManifestVersion: Int = 4
    const val UnsupportedManifestProfile: Int = 5
    const val UnknownFailure: Int = 6
}

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_15325(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt64: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)

class IReference_UInt64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIReference_1_6_15325(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)
    }
}

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_AdaptiveMediaSourceResourceType: CValue<GUID> get() = guidOf(0x74c8c3aau, 0xde03u, 0x5bf0u, 0xaae8aa8b692066b3uL)

class IReference_AdaptiveMediaSourceResourceType(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_15325(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c8c3aau, 0xde03u, 0x5bf0u, 0xaae8aa8b692066b3uL)
    }
}

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDiagnosticAvailableEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val diagnosticType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_6(ptr, out.ptr))
        out.value
    }
    val requestId: windows.media.streaming.adaptive.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_Int32(it) }
    }
    val position: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val segmentId: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val resourceType: windows.media.streaming.adaptive.IReference_AdaptiveMediaSourceResourceType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_AdaptiveMediaSourceResourceType(it) }
    }
    val resourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val resourceByteRangeOffset: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val resourceByteRangeLength: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_13(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val bitrate: windows.media.streaming.adaptive.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs_14(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt32(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs2_6(query(this@AdaptiveMediaSourceDiagnosticAvailableEventArgs.ptr, guidOf(0x8c6dd857u, 0x16a5u, 0x4d9fu, 0x810e00bd901b3ef9uL)), out))
        windows.foundation.HResult.read(out)
    }
    val resourceDuration: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs3_6(query(this@AdaptiveMediaSourceDiagnosticAvailableEventArgs.ptr, guidOf(0xc3650cd5u, 0xdaebu, 0x4103u, 0x84da68769ad513ffuL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceContentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDiagnosticAvailableEventArgs3_7(query(this@AdaptiveMediaSourceDiagnosticAvailableEventArgs.ptr, guidOf(0xc3650cd5u, 0xdaebu, 0x4103u, 0x84da68769ad513ffuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af64f06u, 0x6d9cu, 0x494au, 0xb7a9b3a5dee6ad68uL)
    }
}

object AdaptiveMediaSourceDiagnosticType {
    const val ManifestUnchangedUponReload: Int = 0
    const val ManifestMismatchUponReload: Int = 1
    const val ManifestSignaledEndOfLiveEventUponReload: Int = 2
    const val MediaSegmentSkipped: Int = 3
    const val ResourceNotFound: Int = 4
    const val ResourceTimedOut: Int = 5
    const val ResourceParsingError: Int = 6
    const val BitrateDisabled: Int = 7
    const val FatalMediaSourceError: Int = 8
}

class AdaptiveMediaSourceDiagnostics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onDiagnosticAvailable(handler: (windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnostics?, windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnosticAvailableEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xfd4ce6b5u, 0x7c3bu, 0x58f4u, 0x9efc1d9ee6a09d21uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnostics(it) }
            val p1 = lent(a1) { windows.media.streaming.adaptive.AdaptiveMediaSourceDiagnosticAvailableEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b24ee68u, 0x962eu, 0x448cu, 0xaebfb29b56098e23uL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadBitrateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadBitrateChangedEventArgs2_6(query(this@AdaptiveMediaSourceDownloadBitrateChangedEventArgs.ptr, guidOf(0xf3f1f444u, 0x96aeu, 0x4de0u, 0xb5402b3246e6968cuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x670c0a44u, 0xe04eu, 0x4effu, 0x816a17399f78f4bauL)
    }
}

object AdaptiveMediaSourceDownloadBitrateChangedReason {
    const val SufficientInboundBitsPerSecond: Int = 0
    const val InsufficientInboundBitsPerSecond: Int = 1
    const val LowBufferLevel: Int = 2
    const val PositionChanged: Int = 3
    const val TrackSelectionChanged: Int = 4
    const val DesiredBitratesChanged: Int = 5
    const val ErrorInPreviousBitrate: Int = 6
}

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadCompletedEventArgs3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val resourceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val resourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val resourceByteRangeOffset: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val resourceByteRangeLength: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val httpResponseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_6(query(this@AdaptiveMediaSourceDownloadCompletedEventArgs.ptr, guidOf(0x704744c4u, 0x964au, 0x40e4u, 0xaf959177dd6dfa00uL)), out.ptr))
        out.value
    }
    val statistics: windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadStatistics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_7(query(this@AdaptiveMediaSourceDownloadCompletedEventArgs.ptr, guidOf(0x704744c4u, 0x964au, 0x40e4u, 0xaf959177dd6dfa00uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadStatistics(it) }
    }
    val position: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs2_8(query(this@AdaptiveMediaSourceDownloadCompletedEventArgs.ptr, guidOf(0x704744c4u, 0x964au, 0x40e4u, 0xaf959177dd6dfa00uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceDuration: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs3_6(query(this@AdaptiveMediaSourceDownloadCompletedEventArgs.ptr, guidOf(0xf8a8bd1u, 0x93b2u, 0x47c6u, 0xbadc8be2c8f7f6e8uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceContentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadCompletedEventArgs3_7(query(this@AdaptiveMediaSourceDownloadCompletedEventArgs.ptr, guidOf(0xf8a8bd1u, 0x93b2u, 0x47c6u, 0xbadc8be2c8f7f6e8uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19240dc3u, 0x5b37u, 0x4a1au, 0x8970d621cb6ca83buL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadFailedEventArgs3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val resourceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val resourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val resourceByteRangeOffset: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val resourceByteRangeLength: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val httpResponseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs2_6(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0x70919568u, 0x967cu, 0x4986u, 0x90c5c6fc4b31e2d8uL)), out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs2_7(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0x70919568u, 0x967cu, 0x4986u, 0x90c5c6fc4b31e2d8uL)), out))
        windows.foundation.HResult.read(out)
    }
    val statistics: windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadStatistics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs2_8(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0x70919568u, 0x967cu, 0x4986u, 0x90c5c6fc4b31e2d8uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadStatistics(it) }
    }
    val position: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs2_9(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0x70919568u, 0x967cu, 0x4986u, 0x90c5c6fc4b31e2d8uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceDuration: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs3_6(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0xd0354549u, 0x1132u, 0x4a10u, 0x915ac2211b5b9409uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceContentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadFailedEventArgs3_7(query(this@AdaptiveMediaSourceDownloadFailedEventArgs.ptr, guidOf(0xd0354549u, 0x1132u, 0x4a10u, 0x915ac2211b5b9409uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37739048u, 0xf4abu, 0x40a4u, 0xb135c6dfd8bd7ff1uL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadRequestedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AdaptiveMediaSourceDownloadRequestedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c68f64u, 0xfa20u, 0x4dbdu, 0x98214bf4c9bf77abuL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadRequestedEventArgs3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val resourceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val resourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val resourceByteRangeOffset: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val resourceByteRangeLength: windows.media.streaming.adaptive.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
    val result: windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadResult(it) }
    }
    fun getDeferral(): windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadRequestedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.AdaptiveMediaSourceDownloadRequestedDeferral(it) }
    }
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs2_6(query(this@AdaptiveMediaSourceDownloadRequestedEventArgs.ptr, guidOf(0xb37d8bfeu, 0xaa44u, 0x4d82u, 0x825b611de3bcfecbuL)), out.ptr))
        out.value
    }
    val position: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs2_7(query(this@AdaptiveMediaSourceDownloadRequestedEventArgs.ptr, guidOf(0xb37d8bfeu, 0xaa44u, 0x4d82u, 0x825b611de3bcfecbuL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceDuration: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs3_6(query(this@AdaptiveMediaSourceDownloadRequestedEventArgs.ptr, guidOf(0x333c50fdu, 0x4f62u, 0x4481u, 0xab441e47b0574225uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val resourceContentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadRequestedEventArgs3_7(query(this@AdaptiveMediaSourceDownloadRequestedEventArgs.ptr, guidOf(0x333c50fdu, 0x4f62u, 0x4481u, 0xab441e47b0574225uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc83fdffdu, 0x44a9u, 0x47a2u, 0xbf9603398b4bfaafuL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAdaptiveMediaSourceDownloadResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadResult2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadResult(ptr: COpaquePointer) : Inspectable(ptr) {
    var resourceUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveMediaSourceDownloadResult_7(ptr, value?.ptr))
        }
    var inputStream: windows.storage.streams.IInputStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIAdaptiveMediaSourceDownloadResult_9(ptr, q0))
        }
    var buffer: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIAdaptiveMediaSourceDownloadResult_11(ptr, q0))
        }
    var contentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAdaptiveMediaSourceDownloadResult_13(ptr, h0))
        }
    var extendedStatus: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveMediaSourceDownloadResult_15(ptr, value))
        }
    var resourceByteRangeOffset: windows.media.streaming.adaptive.IReference_UInt64?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult2_6(query(this@AdaptiveMediaSourceDownloadResult.ptr, guidOf(0x15552cb7u, 0x7b80u, 0x4ac4u, 0x8660a4b97f7c70f0uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)) }
            checkHresult(abiIAdaptiveMediaSourceDownloadResult2_7(query(this@AdaptiveMediaSourceDownloadResult.ptr, guidOf(0x15552cb7u, 0x7b80u, 0x4ac4u, 0x8660a4b97f7c70f0uL)), q0))
        }
    var resourceByteRangeLength: windows.media.streaming.adaptive.IReference_UInt64?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadResult2_8(query(this@AdaptiveMediaSourceDownloadResult.ptr, guidOf(0x15552cb7u, 0x7b80u, 0x4ac4u, 0x8660a4b97f7c70f0uL)), out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_UInt64(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)) }
            checkHresult(abiIAdaptiveMediaSourceDownloadResult2_9(query(this@AdaptiveMediaSourceDownloadResult.ptr, guidOf(0x15552cb7u, 0x7b80u, 0x4ac4u, 0x8660a4b97f7c70f0uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4afdc73u, 0xbceeu, 0x4a6au, 0x9f0afec41e2339b0uL)
    }
}

private fun abiIAdaptiveMediaSourceDownloadStatistics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadStatistics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadStatistics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourceDownloadStatistics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourceDownloadStatistics(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentBytesReceivedCount: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadStatistics_6(ptr, out.ptr))
        out.value
    }
    val timeToHeadersReceived: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadStatistics_7(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val timeToFirstByteReceived: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadStatistics_8(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }
    val timeToLastByteReceived: windows.media.streaming.adaptive.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveMediaSourceDownloadStatistics_9(ptr, out.ptr))
        out.value?.let { windows.media.streaming.adaptive.IReference_TimeSpan(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa306cefbu, 0xe96au, 0x4dffu, 0xa9b81ae08c01ae98uL)
    }
}

private fun abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveMediaSourcePlaybackBitrateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val audioOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdaptiveMediaSourcePlaybackBitrateChangedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23a29f6du, 0x7ddau, 0x4a51u, 0x87a96fa8c5b292beuL)
    }
}

object AdaptiveMediaSourceResourceType {
    const val Manifest: Int = 0
    const val InitializationSegment: Int = 1
    const val MediaSegment: Int = 2
    const val Key: Int = 3
    const val InitializationVector: Int = 4
    const val MediaSegmentIndex: Int = 5
}

