@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.accesscache

import kotlinx.cinterop.*
import windows.runtime.*

object AccessCacheOptions {
    const val None: Int = 0
    const val DisallowUserInput: Int = 1
    const val FastLocationsOnly: Int = 2
    const val UseReadOnlyCachedCopy: Int = 4
    const val SuppressAccessTimeUpdate: Int = 8
}

private fun abiIVectorView_1_7_18907(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_AccessListEntry: CValue<GUID> get() = guidOf(0xd1a0a6c4u, 0x889du, 0x519bu, 0x850826241b329b7euL)

private fun abiIIterator_1_7_18908(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_18909(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AccessListEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18908(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18909(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1a0a6c4u, 0x889du, 0x519bu, 0x850826241b329b7euL)
    }
}

private fun abiIIterable_1_6_18910(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccessListEntryView(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18907(ptr, out.ptr))
        out.value
    }
    fun first(): windows.storage.accesscache.IIterator_AccessListEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18910(query(this@AccessListEntryView.ptr, guidOf(0x4995c2b0u, 0x736bu, 0x588du, 0xae426f69b025b388uL)), out.ptr))
        out.value?.let { windows.storage.accesscache.IIterator_AccessListEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42b49b8au, 0x3014u, 0x5d27u, 0x8f2c1ef5ee89ec00uL)
    }
}

private fun abiIStorageItemAccessList_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemAccessList_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStorageItemAccessList_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemAccessList_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IStorageItem: CValue<GUID> get() = guidOf(0x5fc9c137u, 0xebb7u, 0x5e6cu, 0x9cba686f2ec2b0bbuL)

private fun abiIStorageItemAccessList_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIStorageItemAccessList_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIStorageItemAccessList_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemAccessList_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStorageItemAccessList_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStorageItemAccessList_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStorageItemAccessList_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemAccessList_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemAccessList_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStorageItemAccessList_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItemAccessList_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemAccessList_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageItemAccessList(ptr: COpaquePointer) : Inspectable(ptr) {
    fun add(file: Inspectable?): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_6(ptr, q0, out.ptr))
        takeHstring(out.value)
    }
    fun add(file: Inspectable?, metadata: String): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h1 = hstringOf(metadata)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_7(ptr, q0, h1, out.ptr))
        takeHstring(out.value)
    }
    fun addOrReplace(token: String, file: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIStorageItemAccessList_8(ptr, h0, q1))
        Unit
    }
    fun addOrReplace(token: String, file: Inspectable?, metadata: String): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h2 = hstringOf(metadata)
        checkHresult(abiIStorageItemAccessList_9(ptr, h0, q1, h2))
        Unit
    }
    suspend fun getItemAsync(token: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_10(ptr, h0, out.ptr))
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
    suspend fun getFileAsync(token: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_11(ptr, h0, out.ptr))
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
    suspend fun getFolderAsync(token: String): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_12(ptr, h0, out.ptr))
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
    suspend fun getItemAsync(token: String, options: UInt): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_13(ptr, h0, options, out.ptr))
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
    suspend fun getFileAsync(token: String, options: UInt): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_14(ptr, h0, options, out.ptr))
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
    suspend fun getFolderAsync(token: String, options: UInt): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_15(ptr, h0, options, out.ptr))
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
    fun remove(token: String): Unit = memScoped {
        val h0 = hstringOf(token)
        checkHresult(abiIStorageItemAccessList_16(ptr, h0))
        Unit
    }
    fun containsItem(token: String): Boolean = memScoped {
        val h0 = hstringOf(token)
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_17(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIStorageItemAccessList_18(ptr))
        Unit
    }
    fun checkAccess(file: Inspectable?): Boolean = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_19(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    val entries: windows.storage.accesscache.AccessListEntryView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_20(ptr, out.ptr))
        out.value?.let { windows.storage.accesscache.AccessListEntryView(it) }
    }
    val maximumItemsAllowed: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItemAccessList_21(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)
    }
}

class ItemRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59677e5cu, 0x55beu, 0x4c66u, 0xba665eaea79d2631uL)
    }
}

object RecentStorageItemVisibility {
    const val AppOnly: Int = 0
    const val AppAndSystem: Int = 1
}

private fun abiIStorageApplicationPermissionsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageApplicationPermissionsStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageApplicationPermissionsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageApplicationPermissionsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageApplicationPermissions(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getFutureAccessListForUser(user: windows.system.User?): windows.storage.accesscache.StorageItemAccessList? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageApplicationPermissionsStatics2_6(factory("Windows.Storage.AccessCache.StorageApplicationPermissions", guidOf(0x72716ecu, 0xaa05u, 0x4294u, 0x9a111a3d04519ad0uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.accesscache.StorageItemAccessList(it) }
        }
    
        fun getMostRecentlyUsedListForUser(user: windows.system.User?): windows.storage.accesscache.StorageItemMostRecentlyUsedList? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageApplicationPermissionsStatics2_7(factory("Windows.Storage.AccessCache.StorageApplicationPermissions", guidOf(0x72716ecu, 0xaa05u, 0x4294u, 0x9a111a3d04519ad0uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.accesscache.StorageItemMostRecentlyUsedList(it) }
        }
    
        val futureAccessList: windows.storage.accesscache.StorageItemAccessList? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageApplicationPermissionsStatics_6(factory("Windows.Storage.AccessCache.StorageApplicationPermissions", guidOf(0x4391dfaau, 0xd033u, 0x48f9u, 0x80603ec847d2e3f1uL)), out.ptr))
            out.value?.let { windows.storage.accesscache.StorageItemAccessList(it) }
        }
    
        val mostRecentlyUsedList: windows.storage.accesscache.StorageItemMostRecentlyUsedList? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageApplicationPermissionsStatics_7(factory("Windows.Storage.AccessCache.StorageApplicationPermissions", guidOf(0x4391dfaau, 0xd033u, 0x48f9u, 0x80603ec847d2e3f1uL)), out.ptr))
            out.value?.let { windows.storage.accesscache.StorageItemMostRecentlyUsedList(it) }
        }
    
    }
}

class StorageItemAccessList(ptr: COpaquePointer) : Inspectable(ptr) {
    fun add(file: Inspectable?): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_6(ptr, q0, out.ptr))
        takeHstring(out.value)
    }
    fun add(file: Inspectable?, metadata: String): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h1 = hstringOf(metadata)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_7(ptr, q0, h1, out.ptr))
        takeHstring(out.value)
    }
    fun addOrReplace(token: String, file: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIStorageItemAccessList_8(ptr, h0, q1))
        Unit
    }
    fun addOrReplace(token: String, file: Inspectable?, metadata: String): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h2 = hstringOf(metadata)
        checkHresult(abiIStorageItemAccessList_9(ptr, h0, q1, h2))
        Unit
    }
    suspend fun getItemAsync(token: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_10(ptr, h0, out.ptr))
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
    suspend fun getFileAsync(token: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_11(ptr, h0, out.ptr))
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
    suspend fun getFolderAsync(token: String): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_12(ptr, h0, out.ptr))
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
    suspend fun getItemAsync(token: String, options: UInt): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_13(ptr, h0, options, out.ptr))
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
    suspend fun getFileAsync(token: String, options: UInt): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_14(ptr, h0, options, out.ptr))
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
    suspend fun getFolderAsync(token: String, options: UInt): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_15(ptr, h0, options, out.ptr))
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
    fun remove(token: String): Unit = memScoped {
        val h0 = hstringOf(token)
        checkHresult(abiIStorageItemAccessList_16(ptr, h0))
        Unit
    }
    fun containsItem(token: String): Boolean = memScoped {
        val h0 = hstringOf(token)
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_17(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIStorageItemAccessList_18(ptr))
        Unit
    }
    fun checkAccess(file: Inspectable?): Boolean = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_19(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    val entries: windows.storage.accesscache.AccessListEntryView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_20(ptr, out.ptr))
        out.value?.let { windows.storage.accesscache.AccessListEntryView(it) }
    }
    val maximumItemsAllowed: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItemAccessList_21(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)
    }
}

private fun abiIStorageItemMostRecentlyUsedList2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStorageItemMostRecentlyUsedList2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

class StorageItemMostRecentlyUsedList(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onItemRemoved(handler: (windows.storage.accesscache.StorageItemMostRecentlyUsedList?, windows.storage.accesscache.ItemRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x29dace8u, 0x98d1u, 0x5bf7u, 0xb7809717e95027ffuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.accesscache.StorageItemMostRecentlyUsedList(it) }
            val p1 = lent(a1) { windows.storage.accesscache.ItemRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun add(file: Inspectable?): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_6(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), q0, out.ptr))
        takeHstring(out.value)
    }
    fun add(file: Inspectable?, metadata: String): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h1 = hstringOf(metadata)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_7(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), q0, h1, out.ptr))
        takeHstring(out.value)
    }
    fun addOrReplace(token: String, file: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIStorageItemAccessList_8(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, q1))
        Unit
    }
    fun addOrReplace(token: String, file: Inspectable?, metadata: String): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h2 = hstringOf(metadata)
        checkHresult(abiIStorageItemAccessList_9(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, q1, h2))
        Unit
    }
    suspend fun getItemAsync(token: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_10(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, out.ptr))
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
    suspend fun getFileAsync(token: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_11(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, out.ptr))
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
    suspend fun getFolderAsync(token: String): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_12(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, out.ptr))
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
    suspend fun getItemAsync(token: String, options: UInt): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_13(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, options, out.ptr))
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
    suspend fun getFileAsync(token: String, options: UInt): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_14(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, options, out.ptr))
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
    suspend fun getFolderAsync(token: String, options: UInt): windows.storage.StorageFolder? {
        val operation = memScoped {
            val h0 = hstringOf(token)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemAccessList_15(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, options, out.ptr))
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
    fun remove(token: String): Unit = memScoped {
        val h0 = hstringOf(token)
        checkHresult(abiIStorageItemAccessList_16(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0))
        Unit
    }
    fun containsItem(token: String): Boolean = memScoped {
        val h0 = hstringOf(token)
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_17(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIStorageItemAccessList_18(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL))))
        Unit
    }
    fun checkAccess(file: Inspectable?): Boolean = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItemAccessList_19(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    val entries: windows.storage.accesscache.AccessListEntryView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemAccessList_20(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), out.ptr))
        out.value?.let { windows.storage.accesscache.AccessListEntryView(it) }
    }
    val maximumItemsAllowed: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItemAccessList_21(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0x2caff6adu, 0xde90u, 0x47f5u, 0xb2c3dd36c9fdd453uL)), out.ptr))
        out.value
    }
    fun add(file: Inspectable?, metadata: String, visibility: Int): String = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h1 = hstringOf(metadata)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemMostRecentlyUsedList2_6(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0xda481ea0u, 0xed8du, 0x4731u, 0xa1dbe44ee2204093uL)), q0, h1, visibility, out.ptr))
        takeHstring(out.value)
    }
    fun addOrReplace(token: String, file: Inspectable?, metadata: String, visibility: Int): Unit = memScoped {
        val h0 = hstringOf(token)
        val q1 = file?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        val h2 = hstringOf(metadata)
        checkHresult(abiIStorageItemMostRecentlyUsedList2_7(query(this@StorageItemMostRecentlyUsedList.ptr, guidOf(0xda481ea0u, 0xed8du, 0x4731u, 0xa1dbe44ee2204093uL)), h0, q1, h2, visibility))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16239d5u, 0x510du, 0x411eu, 0x8cf1c3d1effa4c33uL)
    }
}

