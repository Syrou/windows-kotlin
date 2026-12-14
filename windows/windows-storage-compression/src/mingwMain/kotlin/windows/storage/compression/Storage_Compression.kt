@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.compression

import kotlinx.cinterop.*
import windows.runtime.*

object CompressAlgorithm {
    const val InvalidAlgorithm: Int = 0
    const val NullAlgorithm: Int = 1
    const val Mszip: Int = 2
    const val Xpress: Int = 3
    const val XpressHuff: Int = 4
    const val Lzms: Int = 5
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICompressor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompressor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_19021(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOutputStream_7_19022(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_19023(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompressorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompressorFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

class Compressor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(underlyingStream: Inspectable?) : this(newCompressor0(underlyingStream))
    constructor(underlyingStream: Inspectable?, algorithm: Int, blockSize: UInt) : this(newCompressor1(underlyingStream, algorithm, blockSize))
    suspend fun finishAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompressor_6(ptr, out.ptr))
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
    fun detachStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompressor_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_19021(query(this@Compressor.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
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
            checkHresult(abiIOutputStream_7_19022(query(this@Compressor.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
        checkHresult(abiIClosable_6_19023(query(this@Compressor.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac3645au, 0x57acu, 0x4ee1u, 0xb70284d39d5424e0uL)
    }
}

private fun newCompressor0(underlyingStream: Inspectable?): COpaquePointer = memScoped {
    val q0 = underlyingStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICompressorFactory_6(factory("Windows.Storage.Compression.Compressor", guidOf(0x5f3d96a4u, 0x2cfbu, 0x442cu, 0xa8bad7d11b039da0uL)), q0, out.ptr))
    out.value!!
}

private fun newCompressor1(underlyingStream: Inspectable?, algorithm: Int, blockSize: UInt): COpaquePointer = memScoped {
    val q0 = underlyingStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICompressorFactory_7(factory("Windows.Storage.Compression.Compressor", guidOf(0x5f3d96a4u, 0x2cfbu, 0x442cu, 0xa8bad7d11b039da0uL)), q0, algorithm, blockSize, out.ptr))
    out.value!!
}

private fun abiIDecompressor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_19027(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDecompressorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Decompressor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(underlyingStream: Inspectable?) : this(newDecompressor0(underlyingStream))
    fun detachStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDecompressor_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_19027(query(this@Decompressor.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_19023(query(this@Decompressor.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb883fe46u, 0xd68au, 0x4c8bu, 0xada04ee813fc5283uL)
    }
}

private fun newDecompressor0(underlyingStream: Inspectable?): COpaquePointer = memScoped {
    val q0 = underlyingStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDecompressorFactory_6(factory("Windows.Storage.Compression.Decompressor", guidOf(0x5337e252u, 0x1da2u, 0x42e1u, 0x88340379d28d742fuL)), q0, out.ptr))
    out.value!!
}

