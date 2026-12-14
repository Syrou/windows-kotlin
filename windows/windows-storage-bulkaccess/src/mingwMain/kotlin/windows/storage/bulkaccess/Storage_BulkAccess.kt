@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.bulkaccess

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIStorageItemInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFile_6_18939(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFile_7_18940(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIStorageFile_8_18941(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_StorageStreamTransaction: CValue<GUID> get() = guidOf(0xd81405au, 0x9bd3u, 0x5e87u, 0x82f49b4128a887ebuL)

private fun abiIStorageFile_9_18942(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIStorageFile_10_18943(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_11_18944(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStorageFile_12_18945(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStorageFile_13_18946(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_14_18947(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_15_18948(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStorageFile_16_18949(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStorageFile_17_18950(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IInputStream: CValue<GUID> get() = guidOf(0xa8fe0732u, 0x556du, 0x5841u, 0xb7eeb3450fb52666uL)

private fun abiIInputStreamReference_6_18951(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIRandomAccessStreamReference_6_18952(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_6_18953(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItem_7_18954(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageItem_8_18955(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_9_18956(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_BasicProperties: CValue<GUID> get() = guidOf(0x5186131au, 0x4467u, 0x504bu, 0x977a0785a8230485uL)

private fun abiIStorageItem_10_18957(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_11_18958(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_12_18959(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_13_18960(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_14_18961(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_15_18962(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_StorageItemThumbnail: CValue<GUID> get() = guidOf(0x11c7cc5eu, 0xc04eu, 0x50e7u, 0xa65e6f6903690c16uL)

private fun abiIStorageItemProperties_6_18963(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageItemProperties_7_18964(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStorageItemProperties_8_18965(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageItemProperties_9_18966(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_10_18967(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_11_18968(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_12_18969(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIStorageItem2_6_18970(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem2_7_18971(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemPropertiesWithProvider_6_18972(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFilePropertiesWithAvailability_6_18973(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFile2_6_18974(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStorageFile2_7_18975(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class FileInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val musicProperties: windows.storage.fileproperties.MusicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_6(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.MusicProperties(it) }
    }
    val videoProperties: windows.storage.fileproperties.VideoProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_7(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.VideoProperties(it) }
    }
    val imageProperties: windows.storage.fileproperties.ImageProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_8(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.ImageProperties(it) }
    }
    val documentProperties: windows.storage.fileproperties.DocumentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_9(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.DocumentProperties(it) }
    }
    val basicProperties: windows.storage.fileproperties.BasicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_10(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.BasicProperties(it) }
    }
    val thumbnail: windows.storage.fileproperties.StorageItemThumbnail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_11(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
    }
    fun onThumbnailUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val fileType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_6_18939(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), out.ptr))
        takeHstring(out.value)
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_7_18940(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun openAsync(accessMode: Int): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_8_18941(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), accessMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
            }
        }
    }
    suspend fun openTransactedWriteAsync(): windows.storage.StorageStreamTransaction? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_9_18942(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageStreamTransaction(it) }
            }
        }
    }
    suspend fun copyAsync(destinationFolder: Inspectable?): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_10_18943(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun copyAsync(destinationFolder: Inspectable?, desiredNewName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredNewName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_11_18944(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun copyAsync(destinationFolder: Inspectable?, desiredNewName: String, option: Int): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredNewName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_12_18945(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, h1, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun copyAndReplaceAsync(fileToReplace: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = fileToReplace?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_13_18946(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun moveAsync(destinationFolder: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_14_18947(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun moveAsync(destinationFolder: Inspectable?, desiredNewName: String): Unit {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredNewName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_15_18948(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun moveAsync(destinationFolder: Inspectable?, desiredNewName: String, option: Int): Unit {
        val operation = memScoped {
            val q0 = destinationFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredNewName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_16_18949(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, h1, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun moveAndReplaceAsync(fileToReplace: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = fileToReplace?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_17_18950(query(this@FileInformation.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun openSequentialReadAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStreamReference_6_18951(query(this@FileInformation.ptr, guidOf(0x43929d18u, 0x5ec9u, 0x4b5au, 0x919c4205b0c804b6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0bd0125u, 0x9049u, 0x57a3u, 0xbd66e2525d98c814uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IInputStream(it) }
            }
        }
    }
    suspend fun openReadAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReference_6_18952(query(this@FileInformation.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }
    suspend fun renameAsync(desiredName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_6_18953(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun renameAsync(desiredName: String, option: Int): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_7_18954(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_8_18955(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(option: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_9_18956(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getBasicPropertiesAsync(): windows.storage.fileproperties.BasicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_10_18957(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc8659aaeu, 0x4926u, 0x52adu, 0x8f60d89fe5a8df5fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.BasicProperties(it) }
            }
        }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_11_18958(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_12_18959(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val attributes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItem_13_18960(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        out.value
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorageItem_14_18961(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out))
        windows.foundation.DateTime.read(out)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem_15_18962(query(this@FileInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), type, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_6_18963(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    suspend fun getThumbnailAsync(mode: Int, requestedSize: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_7_18964(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    suspend fun getThumbnailAsync(mode: Int, requestedSize: UInt, options: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_8_18965(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_9_18966(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val displayType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_10_18967(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val folderRelativeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_11_18968(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.storage.fileproperties.StorageItemContentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_12_18969(query(this@FileInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemContentProperties(it) }
    }
    suspend fun getParentAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem2_6_18970(query(this@FileInformation.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    fun isEqual(item: Inspectable?): Boolean = memScoped {
        val q0 = item?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem2_7_18971(query(this@FileInformation.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    val provider: windows.storage.StorageProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemPropertiesWithProvider_6_18972(query(this@FileInformation.ptr, guidOf(0x861bf39bu, 0x6368u, 0x4deeu, 0xb40e74684a5ce714uL)), out.ptr))
        out.value?.let { windows.storage.StorageProvider(it) }
    }
    val isAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFilePropertiesWithAvailability_6_18973(query(this@FileInformation.ptr, guidOf(0xafcbbe9bu, 0x582bu, 0x4133u, 0x9648e44ca46ee491uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun openAsync(accessMode: Int, options: UInt): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile2_6_18974(query(this@FileInformation.ptr, guidOf(0x954e4bcfu, 0xa77u, 0x42fbu, 0xb777c2ed58a52e44uL)), accessMode, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x398c4183u, 0x793du, 0x5b00u, 0x819b4aef92485e94uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
            }
        }
    }
    suspend fun openTransactedWriteAsync(options: UInt): windows.storage.StorageStreamTransaction? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile2_7_18975(query(this@FileInformation.ptr, guidOf(0x954e4bcfu, 0xa77u, 0x42fbu, 0xb777c2ed58a52e44uL)), options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd11739e6u, 0x2995u, 0x5d33u, 0xbfff51b6041f68c1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageStreamTransaction(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a5cb8bu, 0x8972u, 0x4f40u, 0x8de0d86fb179d8fauL)
    }
}

val IID_IAsyncOperation_IVectorView_IStorageItemInformation: CValue<GUID> get() = guidOf(0x413d160cu, 0x3e1au, 0x5603u, 0xacba1e176d6a6082uL)

private fun abiIFileInformationFactory_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIVectorView_1_6_18977(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18978(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItemInformation(ptr: COpaquePointer) : ComVector<windows.storage.bulkaccess.IStorageItemInformation?>(ptr) {
    override operator fun get(index: UInt): windows.storage.bulkaccess.IStorageItemInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.bulkaccess.IStorageItemInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda3a4ef8u, 0xd315u, 0x529bu, 0xa73b524490573f7euL)
    }
}

private fun abiIFileInformationFactory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_FileInformation: CValue<GUID> get() = guidOf(0x222f6bb6u, 0xe71eu, 0x55cbu, 0x885de051e35995dcuL)

private fun abiIFileInformationFactory_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class IVectorView_FileInformation(ptr: COpaquePointer) : ComVector<windows.storage.bulkaccess.FileInformation?>(ptr) {
    override operator fun get(index: UInt): windows.storage.bulkaccess.FileInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.bulkaccess.FileInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50bcd975u, 0x67bau, 0x53b7u, 0xa5a71fb59f04bbb3uL)
    }
}

private fun abiIFileInformationFactory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_FolderInformation: CValue<GUID> get() = guidOf(0x7f10e569u, 0x2bf7u, 0x5752u, 0x8f75602809a7d304uL)

private fun abiIFileInformationFactory_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class IVectorView_FolderInformation(ptr: COpaquePointer) : ComVector<windows.storage.bulkaccess.FolderInformation?>(ptr) {
    override operator fun get(index: UInt): windows.storage.bulkaccess.FolderInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.bulkaccess.FolderInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x506f1329u, 0xdbdcu, 0x5a37u, 0x91d5b047cb24276duL)
    }
}

private fun abiIFileInformationFactory_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileInformationFactory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileInformationFactory_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileInformationFactory_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileInformationFactoryFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFileInformationFactoryFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIFileInformationFactoryFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3.toInt(), address(a4))

private fun abiIFileInformationFactoryFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: UInt, a4: UByte, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

class FileInformationFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(queryResult: Inspectable?, mode: Int) : this(newFileInformationFactory0(queryResult, mode))
    constructor(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt) : this(newFileInformationFactory1(queryResult, mode, requestedThumbnailSize))
    constructor(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt, thumbnailOptions: UInt) : this(newFileInformationFactory2(queryResult, mode, requestedThumbnailSize, thumbnailOptions))
    constructor(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt, thumbnailOptions: UInt, delayLoad: Boolean) : this(newFileInformationFactory3(queryResult, mode, requestedThumbnailSize, thumbnailOptions, delayLoad))
    suspend fun getItemsAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_IStorageItemInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_6(ptr, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xff163034u, 0xece9u, 0x55beu, 0xa6f808c72aae56b4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_IStorageItemInformation(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.storage.bulkaccess.IVectorView_IStorageItemInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xff163034u, 0xece9u, 0x55beu, 0xa6f808c72aae56b4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_IStorageItemInformation(it) }
            }
        }
    }
    suspend fun getFilesAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_FileInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_8(ptr, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xebdb2c85u, 0xd27au, 0x5c93u, 0xa1b36ca3651ada5duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_FileInformation(it) }
            }
        }
    }
    suspend fun getFilesAsync(): windows.storage.bulkaccess.IVectorView_FileInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xebdb2c85u, 0xd27au, 0x5c93u, 0xa1b36ca3651ada5duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_FileInformation(it) }
            }
        }
    }
    suspend fun getFoldersAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_FolderInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_10(ptr, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x20713ecu, 0x604au, 0x5e45u, 0xb03f1b9e65253804uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_FolderInformation(it) }
            }
        }
    }
    suspend fun getFoldersAsync(): windows.storage.bulkaccess.IVectorView_FolderInformation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileInformationFactory_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x20713ecu, 0x604au, 0x5e45u, 0xb03f1b9e65253804uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_FolderInformation(it) }
            }
        }
    }
    fun getVirtualizedItemsVector(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileInformationFactory_12(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getVirtualizedFilesVector(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileInformationFactory_13(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getVirtualizedFoldersVector(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileInformationFactory_14(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x401d88beu, 0x960fu, 0x4d6du, 0xa7d01a3861e76c83uL)
    }
}

private fun newFileInformationFactory0(queryResult: Inspectable?, mode: Int): COpaquePointer = memScoped {
    val q0 = queryResult?.let { query(it.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileInformationFactoryFactory_6(factory("Windows.Storage.BulkAccess.FileInformationFactory", guidOf(0x84ea0e7du, 0xe4a2u, 0x4f00u, 0x8afaaf5e0f826bd5uL)), q0, mode, out.ptr))
    out.value!!
}

private fun newFileInformationFactory1(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt): COpaquePointer = memScoped {
    val q0 = queryResult?.let { query(it.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileInformationFactoryFactory_7(factory("Windows.Storage.BulkAccess.FileInformationFactory", guidOf(0x84ea0e7du, 0xe4a2u, 0x4f00u, 0x8afaaf5e0f826bd5uL)), q0, mode, requestedThumbnailSize, out.ptr))
    out.value!!
}

private fun newFileInformationFactory2(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt, thumbnailOptions: UInt): COpaquePointer = memScoped {
    val q0 = queryResult?.let { query(it.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileInformationFactoryFactory_8(factory("Windows.Storage.BulkAccess.FileInformationFactory", guidOf(0x84ea0e7du, 0xe4a2u, 0x4f00u, 0x8afaaf5e0f826bd5uL)), q0, mode, requestedThumbnailSize, thumbnailOptions, out.ptr))
    out.value!!
}

private fun newFileInformationFactory3(queryResult: Inspectable?, mode: Int, requestedThumbnailSize: UInt, thumbnailOptions: UInt, delayLoad: Boolean): COpaquePointer = memScoped {
    val q0 = queryResult?.let { query(it.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileInformationFactoryFactory_9(factory("Windows.Storage.BulkAccess.FileInformationFactory", guidOf(0x84ea0e7du, 0xe4a2u, 0x4f00u, 0x8afaaf5e0f826bd5uL)), q0, mode, requestedThumbnailSize, thumbnailOptions, (if (delayLoad) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIStorageFolder_6_18991(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_7_18992(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageFolder_8_18993(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_9_18994(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageFolder_10_18995(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_11_18996(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IStorageItem: CValue<GUID> get() = guidOf(0x5fc9c137u, 0xebb7u, 0x5e6cu, 0x9cba686f2ec2b0bbuL)

private fun abiIStorageFolder_12_18997(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x3362e33u, 0xe413u, 0x5f29u, 0x97d048a4780935f9uL)

private fun abiIStorageFolder_13_18998(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

val IID_IAsyncOperation_IVectorView_StorageFolder: CValue<GUID> get() = guidOf(0xca40b21bu, 0xaeb1u, 0x5a61u, 0x9e083bd5d9594023uL)

private fun abiIStorageFolder_14_18999(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFolder(ptr: COpaquePointer) : ComVector<windows.storage.StorageFolder?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20debc6u, 0xdc4eu, 0x542eu, 0xa2e7a24d19c8dd62uL)
    }
}

val IID_IAsyncOperation_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x4b1c0fd7u, 0x7a01u, 0x5e7au, 0xa6febe4500283f23uL)

private fun abiIStorageFolder_15_19000(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18977(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18978(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

val IID_IAsyncOperation_IndexedState: CValue<GUID> get() = guidOf(0x88694b1fu, 0xf380u, 0x574du, 0x8a054f67bd52cd11uL)

private fun abiIStorageFolderQueryOperations_6_19001(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_7_19002(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_8_19003(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_9_19004(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_10_19005(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_11_19006(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_12_19007(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_13_19008(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_14_19009(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_15_19010(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageFolderQueryOperations_16_19011(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_17_19012(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageFolderQueryOperations_18_19013(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_19_19014(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIStorageFolderQueryOperations_20_19015(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_21_19016(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_22_19017(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolder2_6_19018(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FolderInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val musicProperties: windows.storage.fileproperties.MusicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_6(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.MusicProperties(it) }
    }
    val videoProperties: windows.storage.fileproperties.VideoProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_7(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.VideoProperties(it) }
    }
    val imageProperties: windows.storage.fileproperties.ImageProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_8(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.ImageProperties(it) }
    }
    val documentProperties: windows.storage.fileproperties.DocumentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_9(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.DocumentProperties(it) }
    }
    val basicProperties: windows.storage.fileproperties.BasicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_10(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.BasicProperties(it) }
    }
    val thumbnail: windows.storage.fileproperties.StorageItemThumbnail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_11(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
    }
    fun onThumbnailUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createFileAsync(desiredName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_6_18991(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun createFileAsync(desiredName: String, options: Int): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_7_18992(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun createFolderAsync(desiredName: String): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_8_18993(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    suspend fun createFolderAsync(desiredName: String, options: Int): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_9_18994(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    suspend fun getFileAsync(name: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_10_18995(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun getFolderAsync(name: String): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_11_18996(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    suspend fun getItemAsync(name: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_12_18997(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92c3102fu, 0xa327u, 0x5318u, 0xa6c176f6b2a0abfbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IStorageItem(it) }
            }
        }
    }
    suspend fun getFilesAsync(): windows.storage.bulkaccess.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_13_18998(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(): windows.storage.bulkaccess.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_14_18999(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.storage.bulkaccess.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_15_19000(query(this@FolderInformation.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_IStorageItem(it) }
            }
        }
    }
    suspend fun renameAsync(desiredName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_6_18953(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun renameAsync(desiredName: String, option: Int): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_7_18954(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_8_18955(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(option: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_9_18956(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getBasicPropertiesAsync(): windows.storage.fileproperties.BasicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_10_18957(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc8659aaeu, 0x4926u, 0x52adu, 0x8f60d89fe5a8df5fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.BasicProperties(it) }
            }
        }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_11_18958(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_12_18959(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val attributes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItem_13_18960(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        out.value
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorageItem_14_18961(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out))
        windows.foundation.DateTime.read(out)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem_15_18962(query(this@FolderInformation.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), type, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_6_18963(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    suspend fun getThumbnailAsync(mode: Int, requestedSize: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_7_18964(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    suspend fun getThumbnailAsync(mode: Int, requestedSize: UInt, options: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_8_18965(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, options, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6d0036f2u, 0xa8a8u, 0x505du, 0xb042d087dc1fc1b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
            }
        }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_9_18966(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val displayType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_10_18967(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val folderRelativeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_11_18968(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.storage.fileproperties.StorageItemContentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_12_18969(query(this@FolderInformation.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemContentProperties(it) }
    }
    suspend fun getIndexedStateAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_6_19001(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb67a3cbau, 0xf5f7u, 0x5e51u, 0x968a385126d1f918uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun createFileQuery(): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_7_19002(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQuery(query: Int): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_8_19003(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_9_19004(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFolderQuery(): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_10_19005(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQuery(query: Int): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_11_19006(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_12_19007(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createItemQuery(): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_13_19008(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    fun createItemQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_14_19009(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    suspend fun getFilesAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_15_19010(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFilesAsync(query: Int): windows.storage.bulkaccess.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_16_19011(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_17_19012(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int): windows.storage.bulkaccess.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_18_19013(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.bulkaccess.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_19_19014(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.bulkaccess.IVectorView_IStorageItem(it) }
            }
        }
    }
    fun areQueryOptionsSupported(queryOptions: windows.storage.search.QueryOptions?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_20_19015(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFolderQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_21_19016(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFileQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_22_19017(query(this@FolderInformation.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getParentAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem2_6_18970(query(this@FolderInformation.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc211026eu, 0x9e63u, 0x5452u, 0xba543a07d6a96874uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFolder(it) }
            }
        }
    }
    fun isEqual(item: Inspectable?): Boolean = memScoped {
        val q0 = item?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem2_7_18971(query(this@FolderInformation.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryGetItemAsync(name: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder2_6_19018(query(this@FolderInformation.ptr, guidOf(0xe827e8b9u, 0x8d9u, 0x4a8eu, 0xa0acfe5ed3cbbbd3uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92c3102fu, 0xa327u, 0x5318u, 0xa6c176f6b2a0abfbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IStorageItem(it) }
            }
        }
    }
    val provider: windows.storage.StorageProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemPropertiesWithProvider_6_18972(query(this@FolderInformation.ptr, guidOf(0x861bf39bu, 0x6368u, 0x4deeu, 0xb40e74684a5ce714uL)), out.ptr))
        out.value?.let { windows.storage.StorageProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a5cb8bu, 0x8972u, 0x4f40u, 0x8de0d86fb179d8fauL)
    }
}

class IStorageItemInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val musicProperties: windows.storage.fileproperties.MusicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_6(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.MusicProperties(it) }
    }
    val videoProperties: windows.storage.fileproperties.VideoProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_7(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.VideoProperties(it) }
    }
    val imageProperties: windows.storage.fileproperties.ImageProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_8(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.ImageProperties(it) }
    }
    val documentProperties: windows.storage.fileproperties.DocumentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_9(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.DocumentProperties(it) }
    }
    val basicProperties: windows.storage.fileproperties.BasicProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_10(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.BasicProperties(it) }
    }
    val thumbnail: windows.storage.fileproperties.StorageItemThumbnail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemInformation_11(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemThumbnail(it) }
    }
    fun onThumbnailUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPropertiesUpdated(handler: (windows.storage.bulkaccess.IStorageItemInformation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x5b98b352u, 0xe0cfu, 0x58deu, 0xb2ec4fd786bbb5a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.bulkaccess.IStorageItemInformation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a5cb8bu, 0x8972u, 0x4f40u, 0x8de0d86fb179d8fauL)
    }
}

