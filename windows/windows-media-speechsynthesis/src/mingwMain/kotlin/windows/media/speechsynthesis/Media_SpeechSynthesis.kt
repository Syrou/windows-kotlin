@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.speechsynthesis

import kotlinx.cinterop.*
import windows.runtime.*

object SpeechAppendedSilence {
    const val Default: Int = 0
    const val Min: Int = 1
}

object SpeechPunctuationSilence {
    const val Default: Int = 0
    const val Min: Int = 1
}

val IID_IVectorView_IMediaMarker: CValue<GUID> get() = guidOf(0xb543562cu, 0x2b1u, 0x5824u, 0x80a89854130cdadduL)

private fun abiIVectorView_1_6_15270(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15271(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IMediaMarker(ptr: COpaquePointer) : ComVector<windows.media.IMediaMarker?>(ptr) {
    override operator fun get(index: UInt): windows.media.IMediaMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15270(ptr, index, out.ptr))
        out.value?.let { windows.media.IMediaMarker(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15271(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb543562cu, 0x2b1u, 0x5824u, 0x80a89854130cdadduL)
    }
}

private fun abiISpeechSynthesisStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentTypeProvider_6_15273(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_6_15274(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7_15275(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8_15276(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9_15277(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10_15278(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11_15279(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12_15280(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13_15281(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14_15282(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_15283(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIOutputStream_7_15284(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_15285(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_15286(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

val IID_IVectorView_TimedMetadataTrack: CValue<GUID> get() = guidOf(0x313ae7au, 0x2803u, 0x5d45u, 0xb5a1a0fc5cd55e7cuL)

class IVectorView_TimedMetadataTrack(ptr: COpaquePointer) : ComVector<windows.media.core.TimedMetadataTrack?>(ptr) {
    override operator fun get(index: UInt): windows.media.core.TimedMetadataTrack? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15270(ptr, index, out.ptr))
        out.value?.let { windows.media.core.TimedMetadataTrack(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15271(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x313ae7au, 0x2803u, 0x5d45u, 0xb5a1a0fc5cd55e7cuL)
    }
}

private fun abiITimedMetadataTrackProvider_6_15287(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechSynthesisStream(ptr: COpaquePointer) : Inspectable(ptr) {
    val markers: windows.media.speechsynthesis.IVectorView_IMediaMarker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechSynthesisStream_6(ptr, out.ptr))
        out.value?.let { windows.media.speechsynthesis.IVectorView_IMediaMarker(it) }
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6_15273(query(this@SpeechSynthesisStream.ptr, guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)), out.ptr))
        takeHstring(out.value)
    }
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_15274(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_15275(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_15276(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_15277(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_15278(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_15279(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_15280(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_15281(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_15282(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_15283(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_15284(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15285(query(this@SpeechSynthesisStream.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_15286(query(this@SpeechSynthesisStream.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    val timedMetadataTracks: windows.media.speechsynthesis.IVectorView_TimedMetadataTrack? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimedMetadataTrackProvider_6_15287(query(this@SpeechSynthesisStream.ptr, guidOf(0x3b7f2024u, 0xf74eu, 0x4adeu, 0x93c5219da05b6856uL)), out.ptr))
        out.value?.let { windows.media.speechsynthesis.IVectorView_TimedMetadataTrack(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83e46e93u, 0x244cu, 0x4622u, 0xba0b6229c4d0d65duL)
    }
}

val IID_IAsyncOperation_SpeechSynthesisStream: CValue<GUID> get() = guidOf(0xdf9d48adu, 0x9ceau, 0x560cu, 0x9edccb8852cb55e3uL)

private fun abiISpeechSynthesizer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechSynthesizer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechSynthesizer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_VoiceInformation: CValue<GUID> get() = guidOf(0xee8d63ceu, 0x51acu, 0x5984u, 0x891bd232fa7f6453uL)

class IVectorView_VoiceInformation(ptr: COpaquePointer) : ComVector<windows.media.speechsynthesis.VoiceInformation?>(ptr) {
    override operator fun get(index: UInt): windows.media.speechsynthesis.VoiceInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15270(ptr, index, out.ptr))
        out.value?.let { windows.media.speechsynthesis.VoiceInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15271(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee8d63ceu, 0x51acu, 0x5984u, 0x891bd232fa7f6453uL)
    }
}

private fun abiIInstalledVoicesStatic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledVoicesStatic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledVoicesStatic2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpeechSynthesizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.SpeechSynthesis.SpeechSynthesizer"))
    suspend fun synthesizeTextToStreamAsync(text: String): windows.media.speechsynthesis.SpeechSynthesisStream? {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechSynthesizer_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc972b996u, 0x6165u, 0x50d4u, 0xaf60a8c3df51d092uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.speechsynthesis.SpeechSynthesisStream(it) }
            }
        }
    }
    suspend fun synthesizeSsmlToStreamAsync(Ssml: String): windows.media.speechsynthesis.SpeechSynthesisStream? {
        val operation = memScoped {
            val h0 = hstringOf(Ssml)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechSynthesizer_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc972b996u, 0x6165u, 0x50d4u, 0xaf60a8c3df51d092uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.speechsynthesis.SpeechSynthesisStream(it) }
            }
        }
    }
    var voice: windows.media.speechsynthesis.VoiceInformation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechSynthesizer_9(ptr, out.ptr))
        out.value?.let { windows.media.speechsynthesis.VoiceInformation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizer_8(ptr, value?.ptr))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15285(query(this@SpeechSynthesizer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val options: windows.media.speechsynthesis.SpeechSynthesizerOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechSynthesizer2_6(query(this@SpeechSynthesizer.ptr, guidOf(0xa7c5ecb2u, 0x4339u, 0x4d6au, 0xbbf8c7a4f1544c2euL)), out.ptr))
        out.value?.let { windows.media.speechsynthesis.SpeechSynthesizerOptions(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce9f7c76u, 0x97f4u, 0x4cedu, 0xad68d51c458e45c6uL)
        val allVoices: windows.media.speechsynthesis.IVectorView_VoiceInformation? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInstalledVoicesStatic_6(factory("Windows.Media.SpeechSynthesis.SpeechSynthesizer", guidOf(0x7d526eccu, 0x7533u, 0x4c3fu, 0x85be888c2baeebdcuL)), out.ptr))
            out.value?.let { windows.media.speechsynthesis.IVectorView_VoiceInformation(it) }
        }
    
        val defaultVoice: windows.media.speechsynthesis.VoiceInformation? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInstalledVoicesStatic_7(factory("Windows.Media.SpeechSynthesis.SpeechSynthesizer", guidOf(0x7d526eccu, 0x7533u, 0x4c3fu, 0x85be888c2baeebdcuL)), out.ptr))
            out.value?.let { windows.media.speechsynthesis.VoiceInformation(it) }
        }
    
        suspend fun trySetDefaultVoiceAsync(voice: windows.media.speechsynthesis.VoiceInformation?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIInstalledVoicesStatic2_6(factory("Windows.Media.SpeechSynthesis.SpeechSynthesizer", guidOf(0x64255f2eu, 0x358du, 0x4058u, 0xbe9afd3fcb423530uL)), voice?.ptr, out.ptr))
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
    
    }
}

private fun abiISpeechSynthesizerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechSynthesizerOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechSynthesizerOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions2_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISpeechSynthesizerOptions2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions2_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISpeechSynthesizerOptions2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions2_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISpeechSynthesizerOptions3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechSynthesizerOptions3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechSynthesizerOptions3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class SpeechSynthesizerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var includeWordBoundaryMetadata: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechSynthesizerOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var includeSentenceBoundaryMetadata: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechSynthesizerOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var audioVolume: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpeechSynthesizerOptions2_6(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions2_7(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), value))
        }
    var speakingRate: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpeechSynthesizerOptions2_8(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions2_9(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), value))
        }
    var audioPitch: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpeechSynthesizerOptions2_10(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions2_11(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x1cbef60eu, 0x119cu, 0x4bedu, 0xb118d250c3a25793uL)), value))
        }
    var appendedSilence: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechSynthesizerOptions3_6(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x401ed877u, 0x902cu, 0x4814u, 0xa582a5d0c0769fa8uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions3_7(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x401ed877u, 0x902cu, 0x4814u, 0xa582a5d0c0769fa8uL)), value))
        }
    var punctuationSilence: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechSynthesizerOptions3_8(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x401ed877u, 0x902cu, 0x4814u, 0xa582a5d0c0769fa8uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechSynthesizerOptions3_9(query(this@SpeechSynthesizerOptions.ptr, guidOf(0x401ed877u, 0x902cu, 0x4814u, 0xa582a5d0c0769fa8uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0e23871u, 0xcc3du, 0x43c9u, 0x91b1ee185324d83duL)
    }
}

object VoiceGender {
    const val Male: Int = 0
    const val Female: Int = 1
}

private fun abiIVoiceInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceInformation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val gender: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVoiceInformation_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb127d6a4u, 0x1291u, 0x4604u, 0xaa9c83134083352cuL)
    }
}

