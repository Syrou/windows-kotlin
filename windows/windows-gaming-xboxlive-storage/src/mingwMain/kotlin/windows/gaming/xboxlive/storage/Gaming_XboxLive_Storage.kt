@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.xboxlive.storage

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGameSaveBlobGetResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_IBuffer: CValue<GUID> get() = guidOf(0x2cfeec4fu, 0xe261u, 0x5f4cu, 0xaee1c78518e9d5b9uL)

private fun abiIMapView_2_6_9413(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_9414(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_9415(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.streams.IBuffer? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_9413(ptr, h0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_9414(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_9415(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cfeec4fu, 0xe261u, 0x5f4cu, 0xaee1c78518e9d5b9uL)
    }
}

private fun abiIGameSaveBlobGetResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveBlobGetResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameSaveBlobGetResult_6(ptr, out.ptr))
        out.value
    }
    val value: windows.gaming.xboxlive.storage.IMapView_String_IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveBlobGetResult_7(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.IMapView_String_IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x917281e0u, 0x7201u, 0x4953u, 0xaa2c4008f03aef45uL)
    }
}

private fun abiIGameSaveBlobInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveBlobInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveBlobInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveBlobInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGameSaveBlobInfo_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadd38034u, 0xbaf0u, 0x4645u, 0xb6d046edaffb3c2buL)
    }
}

private fun abiIGameSaveBlobInfoGetResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GameSaveBlobInfo: CValue<GUID> get() = guidOf(0xb9c466a0u, 0x2a3fu, 0x5f28u, 0xa1c19cb192f6c786uL)

private fun abiIVectorView_1_6_9420(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9421(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_GameSaveBlobInfo(ptr: COpaquePointer) : ComVector<windows.gaming.xboxlive.storage.GameSaveBlobInfo?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.xboxlive.storage.GameSaveBlobInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9420(ptr, index, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveBlobInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9421(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c466a0u, 0x2a3fu, 0x5f28u, 0xa1c19cb192f6c786uL)
    }
}

private fun abiIGameSaveBlobInfoGetResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveBlobInfoGetResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameSaveBlobInfoGetResult_6(ptr, out.ptr))
        out.value
    }
    val value: windows.gaming.xboxlive.storage.IVectorView_GameSaveBlobInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveBlobInfoGetResult_7(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.IVectorView_GameSaveBlobInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7578582u, 0x3697u, 0x42bfu, 0x989c665d923b5231uL)
    }
}

val IID_IAsyncOperation_GameSaveBlobInfoGetResult: CValue<GUID> get() = guidOf(0xd7b7f3b4u, 0x6028u, 0x522fu, 0x849da69495e4dcd0uL)

private fun abiIGameSaveBlobInfoQuery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveBlobInfoQuery_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIGameSaveBlobInfoQuery_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveBlobInfoQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getBlobInfoAsync(): windows.gaming.xboxlive.storage.GameSaveBlobInfoGetResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveBlobInfoQuery_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9331e53au, 0xa414u, 0x51e7u, 0xbfbc7784df83dc8euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveBlobInfoGetResult(it) }
            }
        }
    }
    suspend fun getBlobInfoAsync(startIndex: UInt, maxNumberOfItems: UInt): windows.gaming.xboxlive.storage.GameSaveBlobInfoGetResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveBlobInfoQuery_7(ptr, startIndex, maxNumberOfItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9331e53au, 0xa414u, 0x51e7u, 0xbfbc7784df83dc8euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveBlobInfoGetResult(it) }
            }
        }
    }
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveBlobInfoQuery_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fdd74b2u, 0xeeeeu, 0x447bu, 0xa9d27f96c0f83208uL)
    }
}

private fun abiIGameSaveContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_9428(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9429(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9430(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9428(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9429(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9430(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_9431(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.gaming.xboxlive.storage.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9431(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_GameSaveOperationResult: CValue<GUID> get() = guidOf(0x1c27fb97u, 0x1e1au, 0x516fu, 0xabb212c18e18218duL)

private fun abiIGameSaveContainer_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIGameSaveContainer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_GameSaveBlobGetResult: CValue<GUID> get() = guidOf(0x7023b023u, 0x7aedu, 0x526cu, 0xb3bcbe12e35ce1cfuL)

private fun abiIGameSaveContainer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameSaveContainer_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIGameSaveContainer_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GameSaveContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val provider: windows.gaming.xboxlive.storage.GameSaveProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainer_7(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveProvider(it) }
    }
    suspend fun submitUpdatesAsync(blobsToWrite: Inspectable?, blobsToDelete: Inspectable?, displayName: String): windows.gaming.xboxlive.storage.GameSaveOperationResult? {
        val operation = memScoped {
            val q0 = blobsToWrite?.let { query(it.ptr, guidOf(0x2cfeec4fu, 0xe261u, 0x5f4cu, 0xaee1c78518e9d5b9uL)) }
            val q1 = blobsToDelete?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val h2 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainer_8(ptr, q0, q1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee53e64fu, 0x5319u, 0x56fdu, 0xa28a2c474fc42e48uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveOperationResult(it) }
            }
        }
    }
    suspend fun readAsync(blobsToRead: Inspectable?): windows.gaming.xboxlive.storage.GameSaveOperationResult? {
        val operation = memScoped {
            val q0 = blobsToRead?.let { query(it.ptr, guidOf(0x2cfeec4fu, 0xe261u, 0x5f4cu, 0xaee1c78518e9d5b9uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainer_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee53e64fu, 0x5319u, 0x56fdu, 0xa28a2c474fc42e48uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveOperationResult(it) }
            }
        }
    }
    suspend fun getAsync(blobsToRead: Inspectable?): windows.gaming.xboxlive.storage.GameSaveBlobGetResult? {
        val operation = memScoped {
            val q0 = blobsToRead?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainer_10(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9d96282cu, 0xb6abu, 0x5cd3u, 0x991ba358c531bcb6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveBlobGetResult(it) }
            }
        }
    }
    suspend fun submitPropertySetUpdatesAsync(blobsToWrite: Inspectable?, blobsToDelete: Inspectable?, displayName: String): windows.gaming.xboxlive.storage.GameSaveOperationResult? {
        val operation = memScoped {
            val q0 = blobsToWrite?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
            val q1 = blobsToDelete?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val h2 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainer_11(ptr, q0, q1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee53e64fu, 0x5319u, 0x56fdu, 0xa28a2c474fc42e48uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveOperationResult(it) }
            }
        }
    }
    fun createBlobInfoQuery(blobNamePrefix: String): windows.gaming.xboxlive.storage.GameSaveBlobInfoQuery? = memScoped {
        val h0 = hstringOf(blobNamePrefix)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainer_12(ptr, h0, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveBlobInfoQuery(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3c08f89u, 0x563fu, 0x4ecdu, 0x9c6f33fd0e323d10uL)
    }
}

private fun abiIGameSaveContainerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainerInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainerInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainerInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainerInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveContainerInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainerInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val totalSize: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIGameSaveContainerInfo_7(ptr, out.ptr))
        out.value
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainerInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val lastModifiedTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameSaveContainerInfo_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val needsSync: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameSaveContainerInfo_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e27300u, 0x155du, 0x4bb4u, 0xb2ba930306f391b5uL)
    }
}

private fun abiIGameSaveContainerInfoGetResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GameSaveContainerInfo: CValue<GUID> get() = guidOf(0x9c490594u, 0x846u, 0x50f5u, 0xb2efc6f03ee6868auL)

class IVectorView_GameSaveContainerInfo(ptr: COpaquePointer) : ComVector<windows.gaming.xboxlive.storage.GameSaveContainerInfo?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.xboxlive.storage.GameSaveContainerInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9420(ptr, index, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainerInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9421(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c490594u, 0x846u, 0x50f5u, 0xb2efc6f03ee6868auL)
    }
}

private fun abiIGameSaveContainerInfoGetResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveContainerInfoGetResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameSaveContainerInfoGetResult_6(ptr, out.ptr))
        out.value
    }
    val value: windows.gaming.xboxlive.storage.IVectorView_GameSaveContainerInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveContainerInfoGetResult_7(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.IVectorView_GameSaveContainerInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffc50d74u, 0xc581u, 0x4f9du, 0x9e3930a10c1e4c50uL)
    }
}

val IID_IAsyncOperation_GameSaveContainerInfoGetResult: CValue<GUID> get() = guidOf(0xcff8afebu, 0x5a18u, 0x5f51u, 0xb61b943887f729eeuL)

private fun abiIGameSaveContainerInfoQuery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveContainerInfoQuery_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIGameSaveContainerInfoQuery_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveContainerInfoQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getContainerInfoAsync(): windows.gaming.xboxlive.storage.GameSaveContainerInfoGetResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainerInfoQuery_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5f86a80u, 0xbe5bu, 0x5e7eu, 0xb9778257c5e48accuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainerInfoGetResult(it) }
            }
        }
    }
    suspend fun getContainerInfoAsync(startIndex: UInt, maxNumberOfItems: UInt): windows.gaming.xboxlive.storage.GameSaveContainerInfoGetResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainerInfoQuery_7(ptr, startIndex, maxNumberOfItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5f86a80u, 0xbe5bu, 0x5e7eu, 0xb9778257c5e48accuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainerInfoGetResult(it) }
            }
        }
    }
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveContainerInfoQuery_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c94e863u, 0x6f80u, 0x4327u, 0x9327ffc11afd42b3uL)
    }
}

object GameSaveErrorStatus {
    const val Ok: Int = 0
    const val Abort: Int = -2147467260
    const val InvalidContainerName: Int = -2138898431
    const val NoAccess: Int = -2138898430
    const val OutOfLocalStorage: Int = -2138898429
    const val UserCanceled: Int = -2138898428
    const val UpdateTooBig: Int = -2138898427
    const val QuotaExceeded: Int = -2138898426
    const val ProvidedBufferTooSmall: Int = -2138898425
    const val BlobNotFound: Int = -2138898424
    const val NoXboxLiveInfo: Int = -2138898423
    const val ContainerNotInSync: Int = -2138898422
    const val ContainerSyncFailed: Int = -2138898421
    const val UserHasNoXboxLiveInfo: Int = -2138898420
    const val ObjectExpired: Int = -2138898419
}

private fun abiIGameSaveOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameSaveOperationResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf0f1a05u, 0x24a0u, 0x4582u, 0x9a55b1bbbb9388d8uL)
    }
}

private fun abiIGameSaveProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameSaveProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameSaveProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveProvider_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Int64: CValue<GUID> get() = guidOf(0xcc468085u, 0x4befu, 0x5584u, 0x907c9223d2679019uL)

private fun abiIGameSaveProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9420(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9421(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIGameSaveProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GameSaveProviderGetResult: CValue<GUID> get() = guidOf(0x3dc36085u, 0x5fecu, 0x541bu, 0x96cf627b2ad80d36uL)

private fun abiIGameSaveProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGameSaveProviderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class GameSaveProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProvider_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun createContainer(name: String): windows.gaming.xboxlive.storage.GameSaveContainer? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProvider_7(ptr, h0, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainer(it) }
    }
    suspend fun deleteContainerAsync(name: String): windows.gaming.xboxlive.storage.GameSaveOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveProvider_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee53e64fu, 0x5319u, 0x56fdu, 0xa28a2c474fc42e48uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.gaming.xboxlive.storage.GameSaveOperationResult(it) }
            }
        }
    }
    fun createContainerInfoQuery(): windows.gaming.xboxlive.storage.GameSaveContainerInfoQuery? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProvider_9(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainerInfoQuery(it) }
    }
    fun createContainerInfoQuery(containerNamePrefix: String): windows.gaming.xboxlive.storage.GameSaveContainerInfoQuery? = memScoped {
        val h0 = hstringOf(containerNamePrefix)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProvider_10(ptr, h0, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveContainerInfoQuery(it) }
    }
    suspend fun getRemainingBytesInQuotaAsync(): Long {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameSaveProvider_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd3ef5872u, 0x7d4eu, 0x59bbu, 0x95ed79fe0f0dbe89uL)) { op ->
            memScoped {
                val out = alloc<LongVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val containersChangedSinceLastSync: windows.gaming.xboxlive.storage.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProvider_12(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90a60394u, 0x80feu, 0x4211u, 0x97f8a5de14dd95d2uL)
        suspend fun getForUserAsync(user: windows.system.User?, serviceConfigId: String): windows.gaming.xboxlive.storage.GameSaveProviderGetResult? {
            val operation = memScoped {
                val h1 = hstringOf(serviceConfigId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameSaveProviderStatics_6(factory("Windows.Gaming.XboxLive.Storage.GameSaveProvider", guidOf(0xd01d3ed0u, 0x7b03u, 0x449du, 0x8cbd3402842a1048uL)), user?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7617548du, 0x8e60u, 0x50cbu, 0xa11e120fa2082e5buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.xboxlive.storage.GameSaveProviderGetResult(it) }
                }
            }
        }
    
        suspend fun getSyncOnDemandForUserAsync(user: windows.system.User?, serviceConfigId: String): windows.gaming.xboxlive.storage.GameSaveProviderGetResult? {
            val operation = memScoped {
                val h1 = hstringOf(serviceConfigId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameSaveProviderStatics_7(factory("Windows.Gaming.XboxLive.Storage.GameSaveProvider", guidOf(0xd01d3ed0u, 0x7b03u, 0x449du, 0x8cbd3402842a1048uL)), user?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7617548du, 0x8e60u, 0x50cbu, 0xa11e120fa2082e5buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.xboxlive.storage.GameSaveProviderGetResult(it) }
                }
            }
        }
    
    }
}

private fun abiIGameSaveProviderGetResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameSaveProviderGetResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameSaveProviderGetResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameSaveProviderGetResult_6(ptr, out.ptr))
        out.value
    }
    val value: windows.gaming.xboxlive.storage.GameSaveProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameSaveProviderGetResult_7(ptr, out.ptr))
        out.value?.let { windows.gaming.xboxlive.storage.GameSaveProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ab90816u, 0xd393u, 0x4d65u, 0xac1641c3e67ab945uL)
    }
}

