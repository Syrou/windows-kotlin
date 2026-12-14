@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppDataPaths_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPaths_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDataPathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppDataPathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppDataPaths(ptr: COpaquePointer) : Inspectable(ptr) {
    val cookies: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val desktop: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val documents: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val favorites: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val history: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val internetCache: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAppData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val programData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roamingAppData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDataPaths_14(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7301d60au, 0x79a2u, 0x48c9u, 0x9ec03fda092f79e1uL)
        fun getForUser(user: windows.system.User?): windows.storage.AppDataPaths? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppDataPathsStatics_6(factory("Windows.Storage.AppDataPaths", guidOf(0xd8eb2afeu, 0xa9d9u, 0x4b14u, 0xb999e3921379d903uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.AppDataPaths(it) }
        }
    
        fun getDefault(): windows.storage.AppDataPaths? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppDataPathsStatics_7(factory("Windows.Storage.AppDataPaths", guidOf(0xd8eb2afeu, 0xa9d9u, 0x4b14u, 0xb999e3921379d903uL)), out.ptr))
            out.value?.let { windows.storage.AppDataPaths(it) }
        }
    
    }
}

private fun abiIApplicationData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIApplicationData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIApplicationData_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationData_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationData3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationData3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationData3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_18620(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_ApplicationData: CValue<GUID> get() = guidOf(0x31456b58u, 0xa5cbu, 0x5c5bu, 0xbd6eccce3a7bf4b4uL)

private fun abiIApplicationDataStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationDataStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationData(ptr: COpaquePointer) : Inspectable(ptr) {
    val version: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIApplicationData_6(ptr, out.ptr))
        out.value
    }
    suspend fun setVersionAsync(desiredVersion: UInt, handler0: (windows.storage.SetVersionRequest?) -> Unit): Unit {
        val operation = memScoped {
            val d1 = delegate1(guidOf(0xa05791e6u, 0xcc9fu, 0x4687u, 0xacaba364fd785463uL)) { a0 ->
                val p0 = lent(a0) { windows.storage.SetVersionRequest(it) }
                handler0(p0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationData_7(ptr, desiredVersion, d1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationData_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearAsync(locality: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationData_9(ptr, locality, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val localSettings: windows.storage.ApplicationDataContainer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData_10(ptr, out.ptr))
        out.value?.let { windows.storage.ApplicationDataContainer(it) }
    }
    val roamingSettings: windows.storage.ApplicationDataContainer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData_11(ptr, out.ptr))
        out.value?.let { windows.storage.ApplicationDataContainer(it) }
    }
    val localFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData_12(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val roamingFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData_13(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val temporaryFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData_14(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onDataChanged(handler: (windows.storage.ApplicationData?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xb5348b3bu, 0x5081u, 0x5ae9u, 0x8fa34d22d68fb0eauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.ApplicationData(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun signalDataChanged(): Unit = memScoped {
        checkHresult(abiIApplicationData_17(ptr))
        Unit
    }
    val roamingStorageQuota: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIApplicationData_18(ptr, out.ptr))
        out.value
    }
    val localCacheFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData2_6(query(this@ApplicationData.ptr, guidOf(0x9e65cd69u, 0xba3u, 0x4e32u, 0xbe29b02de6607638uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun getPublisherCacheFolder(folderName: String): windows.storage.StorageFolder? = memScoped {
        val h0 = hstringOf(folderName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData3_6(query(this@ApplicationData.ptr, guidOf(0xdc222cf4u, 0x2772u, 0x4c1du, 0xaa2cc9f743ade8d1uL)), h0, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    suspend fun clearPublisherCacheFolderAsync(folderName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(folderName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationData3_7(query(this@ApplicationData.ptr, guidOf(0xdc222cf4u, 0x2772u, 0x4c1du, 0xaa2cc9f743ade8d1uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val sharedLocalFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationData3_8(query(this@ApplicationData.ptr, guidOf(0xdc222cf4u, 0x2772u, 0x4c1du, 0xaa2cc9f743ade8d1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_18620(query(this@ApplicationData.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3da6fb7u, 0xb744u, 0x4b45u, 0xb0b8223a0938d0dcuL)
        suspend fun getForUserAsync(user: windows.system.User?): windows.storage.ApplicationData? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIApplicationDataStatics2_6(factory("Windows.Storage.ApplicationData", guidOf(0xcd606211u, 0xcf49u, 0x40a4u, 0xa47cc7f0dbba8107uL)), user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xabafe590u, 0x65feu, 0x520au, 0x9d7c6ab5f1882237uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.ApplicationData(it) }
                }
            }
        }
    
        val current: windows.storage.ApplicationData? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationDataStatics_6(factory("Windows.Storage.ApplicationData", guidOf(0x5612147bu, 0xe843u, 0x45e3u, 0x94d806169e3c8e17uL)), out.ptr))
            out.value?.let { windows.storage.ApplicationData(it) }
        }
    
    }
}

private fun abiIMapChangedEventArgs_1_6_18623(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapChangedEventArgs_1_7_18624(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapChangedEventArgs_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val collectionChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapChangedEventArgs_1_6_18623(ptr, out.ptr))
        out.value
    }
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapChangedEventArgs_1_7_18624(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60141efbu, 0xf2f9u, 0x5377u, 0x96fdf8c60d9558b5uL)
    }
}

class IObservableMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMapChanged(handler: (windows.storage.IObservableMap_String_Object?, windows.storage.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.storage.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)
    }
}

private fun abiIMap_2_6_18625(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_18626(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_18627(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_18628(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_18629(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_18630(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18628(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18629(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18630(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMap_2_9_18631(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_18632(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_18633(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_18634(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_18635(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_18636(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_18635(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_18636(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6_18637(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_18638(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_18639(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.storage.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.storage.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18637(ptr, out.ptr))
        out.value?.let { windows.storage.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18639(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6_18640(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationDataCompositeValue(ptr: COpaquePointer) : ComIterable<windows.storage.IKeyValuePair_String_Object?>(ptr) {
    constructor() : this(activate("Windows.Storage.ApplicationDataCompositeValue"))
    fun onMapChanged(handler: (windows.storage.IObservableMap_String_Object?, windows.storage.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)), 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.storage.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_18625(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_18626(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_18627(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_18631(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.storage.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_18632(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_18633(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_18634(query(this@ApplicationDataCompositeValue.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.storage.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18640(query(this@ApplicationDataCompositeValue.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.storage.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

private fun abiIApplicationDataContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationDataContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationDataContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_ApplicationDataContainer: CValue<GUID> get() = guidOf(0x13624f8du, 0x85ccu, 0x5780u, 0xa78d64dba58f2c3cuL)

class IMapView_String_ApplicationDataContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.ApplicationDataContainer? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18628(ptr, h0, out.ptr))
        out.value?.let { windows.storage.ApplicationDataContainer(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18629(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18630(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13624f8du, 0x85ccu, 0x5780u, 0xa78d64dba58f2c3cuL)
    }
}

private fun abiIApplicationDataContainer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationDataContainer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIApplicationDataContainer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationDataContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationDataContainer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val locality: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationDataContainer_7(ptr, out.ptr))
        out.value
    }
    val values: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationDataContainer_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val containers: windows.storage.IMapView_String_ApplicationDataContainer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationDataContainer_9(ptr, out.ptr))
        out.value?.let { windows.storage.IMapView_String_ApplicationDataContainer(it) }
    }
    fun createContainer(name: String, disposition: Int): windows.storage.ApplicationDataContainer? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationDataContainer_10(ptr, h0, disposition, out.ptr))
        out.value?.let { windows.storage.ApplicationDataContainer(it) }
    }
    fun deleteContainer(name: String): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIApplicationDataContainer_11(ptr, h0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_18620(query(this@ApplicationDataContainer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5aefd1eu, 0xf467u, 0x40bau, 0x8566ab640a441e1duL)
    }
}

class ApplicationDataContainerSettings(ptr: COpaquePointer) : ComIterable<windows.storage.IKeyValuePair_String_Object?>(ptr) {
    fun onMapChanged(handler: (windows.storage.IObservableMap_String_Object?, windows.storage.IMapChangedEventArgs_String?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x236aac9du, 0xfb12u, 0x5c4du, 0xa41c9e445fb4d7ecuL)), 6, 7, delegate2(guidOf(0x24f981e5u, 0xddcau, 0x538du, 0xaadaa59906084cf1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.IObservableMap_String_Object(it) }
            val p1 = lent(a1) { windows.storage.IMapChangedEventArgs_String(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_18625(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_18626(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_18627(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_18631(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.storage.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_18632(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_18633(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_18634(query(this@ApplicationDataContainerSettings.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.storage.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18640(query(this@ApplicationDataContainerSettings.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.storage.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)
    }
}

object ApplicationDataCreateDisposition {
    const val Always: Int = 0
    const val Existing: Int = 1
}

object ApplicationDataLocality {
    const val Local: Int = 0
    const val Roaming: Int = 1
    const val Temporary: Int = 2
    const val LocalCache: Int = 3
    const val SharedLocal: Int = 4
}

private fun abiICachedFileManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_FileUpdateStatus: CValue<GUID> get() = guidOf(0x8f0f439eu, 0x87d0u, 0x531fu, 0x85b154f4528f29c3uL)

private fun abiICachedFileManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CachedFileManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun deferUpdates(file: Inspectable?): Unit = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            checkHresult(abiICachedFileManagerStatics_6(factory("Windows.Storage.CachedFileManager", guidOf(0x8ffc224au, 0xe782u, 0x495du, 0xb614654c4f0b2370uL)), q0))
            Unit
        }
    
        suspend fun completeUpdatesAsync(file: Inspectable?): Int {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICachedFileManagerStatics_7(factory("Windows.Storage.CachedFileManager", guidOf(0x8ffc224au, 0xe782u, 0x495du, 0xb614654c4f0b2370uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb185a07u, 0x285u, 0x5f37u, 0x9c7d2fc6a3e0e6e5uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object CreationCollisionOption {
    const val GenerateUniqueName: Int = 0
    const val ReplaceExisting: Int = 1
    const val FailIfExists: Int = 2
    const val OpenIfExists: Int = 3
}

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIDownloadsFolderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIDownloadsFolderStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDownloadsFolderStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIDownloadsFolderStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIDownloadsFolderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDownloadsFolderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDownloadsFolderStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDownloadsFolderStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class DownloadsFolder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun createFileForUserAsync(user: windows.system.User?, desiredName: String): windows.storage.StorageFile? {
            val operation = memScoped {
                val h1 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics2_6(factory("Windows.Storage.DownloadsFolder", guidOf(0xe93045bdu, 0x8ef8u, 0x4f8eu, 0x8d15ac0e265f390duL)), user?.ptr, h1, out.ptr))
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
    
        suspend fun createFolderForUserAsync(user: windows.system.User?, desiredName: String): windows.storage.StorageFolder? {
            val operation = memScoped {
                val h1 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics2_7(factory("Windows.Storage.DownloadsFolder", guidOf(0xe93045bdu, 0x8ef8u, 0x4f8eu, 0x8d15ac0e265f390duL)), user?.ptr, h1, out.ptr))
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
    
        suspend fun createFileForUserAsync(user: windows.system.User?, desiredName: String, option: Int): windows.storage.StorageFile? {
            val operation = memScoped {
                val h1 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics2_8(factory("Windows.Storage.DownloadsFolder", guidOf(0xe93045bdu, 0x8ef8u, 0x4f8eu, 0x8d15ac0e265f390duL)), user?.ptr, h1, option, out.ptr))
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
    
        suspend fun createFolderForUserAsync(user: windows.system.User?, desiredName: String, option: Int): windows.storage.StorageFolder? {
            val operation = memScoped {
                val h1 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics2_9(factory("Windows.Storage.DownloadsFolder", guidOf(0xe93045bdu, 0x8ef8u, 0x4f8eu, 0x8d15ac0e265f390duL)), user?.ptr, h1, option, out.ptr))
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
    
        suspend fun createFileAsync(desiredName: String): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics_6(factory("Windows.Storage.DownloadsFolder", guidOf(0x27862ed0u, 0x404eu, 0x47dfu, 0xa1e2e37308be7b37uL)), h0, out.ptr))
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
                checkHresult(abiIDownloadsFolderStatics_7(factory("Windows.Storage.DownloadsFolder", guidOf(0x27862ed0u, 0x404eu, 0x47dfu, 0xa1e2e37308be7b37uL)), h0, out.ptr))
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
    
        suspend fun createFileAsync(desiredName: String, option: Int): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics_8(factory("Windows.Storage.DownloadsFolder", guidOf(0x27862ed0u, 0x404eu, 0x47dfu, 0xa1e2e37308be7b37uL)), h0, option, out.ptr))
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
    
        suspend fun createFolderAsync(desiredName: String, option: Int): windows.storage.StorageFolder? {
            val operation = memScoped {
                val h0 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDownloadsFolderStatics_9(factory("Windows.Storage.DownloadsFolder", guidOf(0x27862ed0u, 0x404eu, 0x47dfu, 0xa1e2e37308be7b37uL)), h0, option, out.ptr))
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
    
    }
}

object FileAccessMode {
    const val Read: Int = 0
    const val ReadWrite: Int = 1
}

object FileAttributes {
    const val Normal: Int = 0
    const val ReadOnly: Int = 1
    const val Directory: Int = 16
    const val Archive: Int = 32
    const val Temporary: Int = 256
    const val LocallyIncomplete: Int = 512
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIFileIOStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileIOStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFileIOStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileIOStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIFileIOStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileIOStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

val IID_IAsyncOperation_IVector_String: CValue<GUID> get() = guidOf(0x92b02cd3u, 0xaa6eu, 0x573du, 0xbc038d2309cba3ebuL)

private fun abiIFileIOStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVector_1_6_18664(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_18665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_18666(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18667(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18666(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18667(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_18668(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_18669(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_18670(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_18671(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_18672(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_18673(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_18674(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_18664(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_18665(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_18668(ptr, out.ptr))
        out.value?.let { windows.storage.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_18669(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_18670(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_18671(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_18672(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_18673(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_18674(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIFileIOStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18637(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18638(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18639(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.storage.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18640(ptr, out.ptr))
        out.value?.let { windows.storage.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIFileIOStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileIOStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIFileIOStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileIOStatics_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIFileIOStatics_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileIOStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class FileIO(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun readTextAsync(file: Inspectable?): String {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_6(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun readTextAsync(file: Inspectable?, encoding: Int): String {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_7(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun writeTextAsync(file: Inspectable?, contents: String): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_8(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun writeTextAsync(file: Inspectable?, contents: String, encoding: Int): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_9(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, h1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendTextAsync(file: Inspectable?, contents: String): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_10(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendTextAsync(file: Inspectable?, contents: String, encoding: Int): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_11(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, h1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun readLinesAsync(file: Inspectable?): windows.storage.IVector_String? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_12(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfae4b396u, 0x97c8u, 0x5cc3u, 0xbf88ea3098edf6b2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.IVector_String(it) }
                }
            }
        }
    
        suspend fun readLinesAsync(file: Inspectable?, encoding: Int): windows.storage.IVector_String? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_13(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfae4b396u, 0x97c8u, 0x5cc3u, 0xbf88ea3098edf6b2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.IVector_String(it) }
                }
            }
        }
    
        suspend fun writeLinesAsync(file: Inspectable?, lines: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_14(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun writeLinesAsync(file: Inspectable?, lines: Inspectable?, encoding: Int): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_15(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, q1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendLinesAsync(file: Inspectable?, lines: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_16(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendLinesAsync(file: Inspectable?, lines: Inspectable?, encoding: Int): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_17(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, q1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun readBufferAsync(file: Inspectable?): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_18(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IBuffer(it) }
                }
            }
        }
    
        suspend fun writeBufferAsync(file: Inspectable?, buffer: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileIOStatics_19(factory("Windows.Storage.FileIO", guidOf(0x887411ebu, 0x7f54u, 0x4732u, 0xa5f05e43e3b8c2f5uL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIStorageFile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStream: CValue<GUID> get() = guidOf(0x430ececeu, 0x1418u, 0x5d19u, 0x81b25ddb381603ccuL)

private fun abiIStorageFile_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_StorageStreamTransaction: CValue<GUID> get() = guidOf(0xd81405au, 0x9bd3u, 0x5e87u, 0x82f49b4128a887ebuL)

private fun abiIStorageFile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFile_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStorageFile_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStorageFile_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFile_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStorageFile_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStorageFile_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageFile(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun openAsync(accessMode: Int): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_8(ptr, accessMode, out.ptr))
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
            checkHresult(abiIStorageFile_9(ptr, out.ptr))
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
            checkHresult(abiIStorageFile_10(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_11(ptr, q0, h1, out.ptr))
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
            checkHresult(abiIStorageFile_12(ptr, q0, h1, option, out.ptr))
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
            checkHresult(abiIStorageFile_13(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_14(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_15(ptr, q0, h1, out.ptr))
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
            checkHresult(abiIStorageFile_16(ptr, q0, h1, option, out.ptr))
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
            checkHresult(abiIStorageFile_17(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)
    }
}

private fun abiIStorageFile2_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStorageFile2_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IStorageFile2(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun openAsync(accessMode: Int, options: UInt): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile2_6(ptr, accessMode, options, out.ptr))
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
            checkHresult(abiIStorageFile2_7(ptr, options, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x954e4bcfu, 0xa77u, 0x42fbu, 0xb777c2ed58a52e44uL)
    }
}

private fun abiIStorageFilePropertiesWithAvailability_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageFilePropertiesWithAvailability(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFilePropertiesWithAvailability_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafcbbe9bu, 0x582bu, 0x4133u, 0x9648e44ca46ee491uL)
    }
}

private fun abiIStorageFolder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageFolder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageFolder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IStorageItem: CValue<GUID> get() = guidOf(0x5fc9c137u, 0xebb7u, 0x5e6cu, 0x9cba686f2ec2b0bbuL)

private fun abiIStorageFolder_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x3362e33u, 0xe413u, 0x5f29u, 0x97d048a4780935f9uL)

private fun abiIStorageFolder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18666(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18667(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

val IID_IAsyncOperation_IVectorView_StorageFolder: CValue<GUID> get() = guidOf(0xca40b21bu, 0xaeb1u, 0x5a61u, 0x9e083bd5d9594023uL)

private fun abiIStorageFolder_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFolder(ptr: COpaquePointer) : ComVector<windows.storage.StorageFolder?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18666(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18667(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20debc6u, 0xdc4eu, 0x542eu, 0xa2e7a24d19c8dd62uL)
    }
}

val IID_IAsyncOperation_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x4b1c0fd7u, 0x7a01u, 0x5e7au, 0xa6febe4500283f23uL)

private fun abiIStorageFolder_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18666(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18667(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

class IStorageFolder(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createFileAsync(desiredName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_6(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_7(ptr, h0, options, out.ptr))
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
            checkHresult(abiIStorageFolder_8(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_9(ptr, h0, options, out.ptr))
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
            checkHresult(abiIStorageFolder_10(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_11(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_12(ptr, h0, out.ptr))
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
    suspend fun getFilesAsync(): windows.storage.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(): windows.storage.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.storage.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_IStorageItem(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)
    }
}

private fun abiIStorageFolder2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageFolder2(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun tryGetItemAsync(name: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder2_6(ptr, h0, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe827e8b9u, 0x8d9u, 0x4a8eu, 0xa0acfe5ed3cbbbd3uL)
    }
}

private fun abiIStorageItem_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageItem_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_BasicProperties: CValue<GUID> get() = guidOf(0x5186131au, 0x4467u, 0x504bu, 0x977a0785a8230485uL)

private fun abiIStorageItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IStorageItem(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun renameAsync(desiredName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_6(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageItem_7(ptr, h0, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(option: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_9(ptr, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getBasicPropertiesAsync(): windows.storage.fileproperties.BasicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_10(ptr, out.ptr))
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
        checkHresult(abiIStorageItem_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val attributes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItem_13(ptr, out.ptr))
        out.value
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorageItem_14(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem_15(ptr, type, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)
    }
}

private fun abiIStorageItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItem2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageItem2(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getParentAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem2_6(ptr, out.ptr))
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
        checkHresult(abiIStorageItem2_7(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)
    }
}

val IID_IAsyncOperation_StorageItemThumbnail: CValue<GUID> get() = guidOf(0x11c7cc5eu, 0xc04eu, 0x50e7u, 0xa65e6f6903690c16uL)

private fun abiIStorageItemProperties_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageItemProperties_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStorageItemProperties_8(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageItemProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageItemProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageItemProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_6(ptr, mode, out.ptr))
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
            checkHresult(abiIStorageItemProperties_7(ptr, mode, requestedSize, out.ptr))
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
            checkHresult(abiIStorageItemProperties_8(ptr, mode, requestedSize, options, out.ptr))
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
        checkHresult(abiIStorageItemProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val folderRelativeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.storage.fileproperties.StorageItemContentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_12(ptr, out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemContentProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)
    }
}

private fun abiIStorageItemProperties2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageItemProperties2_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIStorageItemProperties2_8(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

class IStorageItemProperties2(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getScaledImageAsThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_6(ptr, mode, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_7(ptr, mode, requestedSize, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt, options: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_8(ptr, mode, requestedSize, options, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)
    }
}

private fun abiIStorageItemPropertiesWithProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageItemPropertiesWithProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val provider: windows.storage.StorageProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemPropertiesWithProvider_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x861bf39bu, 0x6368u, 0x4deeu, 0xb40e74684a5ce714uL)
    }
}

private fun abiIStreamedFileDataRequest_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IStreamedFileDataRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    fun failAndClose(failureMode: Int): Unit = memScoped {
        checkHresult(abiIStreamedFileDataRequest_6(ptr, failureMode))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1673fcceu, 0xdabdu, 0x4d50u, 0xbeee180b8a8191b6uL)
    }
}

object KnownFolderId {
    const val AppCaptures: Int = 0
    const val CameraRoll: Int = 1
    const val DocumentsLibrary: Int = 2
    const val HomeGroup: Int = 3
    const val MediaServerDevices: Int = 4
    const val MusicLibrary: Int = 5
    const val Objects3D: Int = 6
    const val PicturesLibrary: Int = 7
    const val Playlists: Int = 8
    const val RecordedCalls: Int = 9
    const val RemovableDevices: Int = 10
    const val SavedPictures: Int = 11
    const val Screenshots: Int = 12
    const val VideosLibrary: Int = 13
    const val AllAppMods: Int = 14
    const val CurrentAppMods: Int = 15
    const val DownloadsFolder: Int = 16
}

private fun abiIKnownFoldersCameraRollStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_KnownFoldersAccessStatus: CValue<GUID> get() = guidOf(0xd7f094b5u, 0xea2u, 0x5654u, 0x85b938ee5de90ffauL)

private fun abiIKnownFoldersStatics4_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKnownFoldersStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIKnownFoldersStatics4_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKnownFoldersPlaylistsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersSavedPicturesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownFoldersStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class KnownFolders(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val cameraRoll: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersCameraRollStatics_6(factory("Windows.Storage.KnownFolders", guidOf(0x5d115e66u, 0x27e8u, 0x492fu, 0xb8e52f90896cd4cduL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        suspend fun requestAccessAsync(folderId: Int): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKnownFoldersStatics4_6(factory("Windows.Storage.KnownFolders", guidOf(0x1722e6bfu, 0x9ff9u, 0x4b21u, 0xbed590ecb13a192euL)), folderId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa2f87fc6u, 0x4ea5u, 0x58cfu, 0x9490181604fbd6a2uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessForUserAsync(user: windows.system.User?, folderId: Int): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKnownFoldersStatics4_7(factory("Windows.Storage.KnownFolders", guidOf(0x1722e6bfu, 0x9ff9u, 0x4b21u, 0xbed590ecb13a192euL)), user?.ptr, folderId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa2f87fc6u, 0x4ea5u, 0x58cfu, 0x9490181604fbd6a2uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun getFolderAsync(folderId: Int): windows.storage.StorageFolder? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKnownFoldersStatics4_8(factory("Windows.Storage.KnownFolders", guidOf(0x1722e6bfu, 0x9ff9u, 0x4b21u, 0xbed590ecb13a192euL)), folderId, out.ptr))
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
    
        val playlists: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersPlaylistsStatics_6(factory("Windows.Storage.KnownFolders", guidOf(0xdad5ecd6u, 0x306fu, 0x4d6au, 0xb49646ba8eb106ceuL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val objects3D: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics2_6(factory("Windows.Storage.KnownFolders", guidOf(0x194bd0cdu, 0xcf6eu, 0x4d07u, 0x9d53e9163a2536e9uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val appCaptures: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics2_7(factory("Windows.Storage.KnownFolders", guidOf(0x194bd0cdu, 0xcf6eu, 0x4d07u, 0x9d53e9163a2536e9uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val recordedCalls: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics2_8(factory("Windows.Storage.KnownFolders", guidOf(0x194bd0cdu, 0xcf6eu, 0x4d07u, 0x9d53e9163a2536e9uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val savedPictures: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersSavedPicturesStatics_6(factory("Windows.Storage.KnownFolders", guidOf(0x55c93eau, 0x253du, 0x467cu, 0xb6caa97da1e9a18duL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val musicLibrary: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_6(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val picturesLibrary: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_7(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val videosLibrary: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_8(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val documentsLibrary: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_9(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val homeGroup: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_10(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val removableDevices: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_11(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        val mediaServerDevices: windows.storage.StorageFolder? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownFoldersStatics_12(factory("Windows.Storage.KnownFolders", guidOf(0x5a2a7520u, 0x4802u, 0x452du, 0x9ad94351ada7ec35uL)), out.ptr))
            out.value?.let { windows.storage.StorageFolder(it) }
        }
    
        suspend fun getFolderForUserAsync(user: windows.system.User?, folderId: Int): windows.storage.StorageFolder? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIKnownFoldersStatics3_6(factory("Windows.Storage.KnownFolders", guidOf(0xc5194341u, 0x9742u, 0x4ed5u, 0x823dfc1401148764uL)), user?.ptr, folderId, out.ptr))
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
    
    }
}

object KnownFoldersAccessStatus {
    const val DeniedBySystem: Int = 0
    const val NotDeclaredByApp: Int = 1
    const val DeniedByUser: Int = 2
    const val UserPromptRequired: Int = 3
    const val Allowed: Int = 4
    const val AllowedPerAppFolder: Int = 5
}

object KnownLibraryId {
    const val Music: Int = 0
    const val Pictures: Int = 1
    const val Videos: Int = 2
    const val Documents: Int = 3
}

object NameCollisionOption {
    const val GenerateUniqueName: Int = 0
    const val ReplaceExisting: Int = 1
    const val FailIfExists: Int = 2
}

private fun abiIPathIOStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPathIOStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPathIOStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPathIOStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPathIOStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPathIOStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPathIOStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPathIOStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPathIOStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPathIOStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPathIOStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPathIOStatics_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPathIOStatics_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPathIOStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PathIO(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun readTextAsync(absolutePath: String): String {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_6(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun readTextAsync(absolutePath: String, encoding: Int): String {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_7(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun writeTextAsync(absolutePath: String, contents: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_8(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun writeTextAsync(absolutePath: String, contents: String, encoding: Int): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_9(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, h1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendTextAsync(absolutePath: String, contents: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_10(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendTextAsync(absolutePath: String, contents: String, encoding: Int): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val h1 = hstringOf(contents)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_11(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, h1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun readLinesAsync(absolutePath: String): windows.storage.IVector_String? {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_12(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfae4b396u, 0x97c8u, 0x5cc3u, 0xbf88ea3098edf6b2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.IVector_String(it) }
                }
            }
        }
    
        suspend fun readLinesAsync(absolutePath: String, encoding: Int): windows.storage.IVector_String? {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_13(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfae4b396u, 0x97c8u, 0x5cc3u, 0xbf88ea3098edf6b2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.IVector_String(it) }
                }
            }
        }
    
        suspend fun writeLinesAsync(absolutePath: String, lines: Inspectable?): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_14(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun writeLinesAsync(absolutePath: String, lines: Inspectable?, encoding: Int): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_15(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, q1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendLinesAsync(absolutePath: String, lines: Inspectable?): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_16(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun appendLinesAsync(absolutePath: String, lines: Inspectable?, encoding: Int): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val q1 = lines?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_17(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, q1, encoding, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun readBufferAsync(absolutePath: String): windows.storage.streams.IBuffer? {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_18(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IBuffer(it) }
                }
            }
        }
    
        suspend fun writeBufferAsync(absolutePath: String, buffer: Inspectable?): Unit {
            val operation = memScoped {
                val h0 = hstringOf(absolutePath)
                val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPathIOStatics_19(factory("Windows.Storage.PathIO", guidOf(0xf2f3758u, 0x8ec7u, 0x4381u, 0x922b8f6c07d288f3uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiISetVersionDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SetVersionDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISetVersionDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33508a2u, 0x781au, 0x437au, 0xb0783f32badcfe47uL)
    }
}

private fun abiISetVersionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetVersionRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISetVersionRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SetVersionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISetVersionRequest_6(ptr, out.ptr))
        out.value
    }
    val desiredVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISetVersionRequest_7(ptr, out.ptr))
        out.value
    }
    fun getDeferral(): windows.storage.SetVersionDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISetVersionRequest_8(ptr, out.ptr))
        out.value?.let { windows.storage.SetVersionDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9c76b9bu, 0x1056u, 0x4e69u, 0x8330162619956f9buL)
    }
}

object StorageDeleteOption {
    const val Default: Int = 0
    const val PermanentDelete: Int = 1
}

val IID_IAsyncOperation_IInputStream: CValue<GUID> get() = guidOf(0xa8fe0732u, 0x556du, 0x5841u, 0xb7eeb3450fb52666uL)

private fun abiIInputStreamReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIRandomAccessStreamReference_6_18768(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFileStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFileStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFileStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIStorageFileStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIStorageFileStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIStorageFileStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIStorageFileStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class StorageFile(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun openAsync(accessMode: Int): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile_8(ptr, accessMode, out.ptr))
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
            checkHresult(abiIStorageFile_9(ptr, out.ptr))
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
            checkHresult(abiIStorageFile_10(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_11(ptr, q0, h1, out.ptr))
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
            checkHresult(abiIStorageFile_12(ptr, q0, h1, option, out.ptr))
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
            checkHresult(abiIStorageFile_13(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_14(ptr, q0, out.ptr))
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
            checkHresult(abiIStorageFile_15(ptr, q0, h1, out.ptr))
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
            checkHresult(abiIStorageFile_16(ptr, q0, h1, option, out.ptr))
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
            checkHresult(abiIStorageFile_17(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun openSequentialReadAsync(): windows.storage.streams.IInputStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStreamReference_6(query(this@StorageFile.ptr, guidOf(0x43929d18u, 0x5ec9u, 0x4b5au, 0x919c4205b0c804b6uL)), out.ptr))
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
            checkHresult(abiIRandomAccessStreamReference_6_18768(query(this@StorageFile.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)), out.ptr))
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
            checkHresult(abiIStorageItem_6(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, out.ptr))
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
            checkHresult(abiIStorageItem_7(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_8(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(option: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_9(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getBasicPropertiesAsync(): windows.storage.fileproperties.BasicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_10(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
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
        checkHresult(abiIStorageItem_11(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_12(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val attributes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItem_13(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        out.value
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorageItem_14(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out))
        windows.foundation.DateTime.read(out)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem_15(query(this@StorageFile.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), type, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_6(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, out.ptr))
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
            checkHresult(abiIStorageItemProperties_7(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, out.ptr))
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
            checkHresult(abiIStorageItemProperties_8(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, options, out.ptr))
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
        checkHresult(abiIStorageItemProperties_9(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val displayType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_10(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val folderRelativeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_11(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.storage.fileproperties.StorageItemContentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_12(query(this@StorageFile.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemContentProperties(it) }
    }
    suspend fun getScaledImageAsThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_6(query(this@StorageFile.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_7(query(this@StorageFile.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, requestedSize, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt, options: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_8(query(this@StorageFile.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, requestedSize, options, out.ptr))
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
    suspend fun getParentAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem2_6(query(this@StorageFile.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), out.ptr))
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
        checkHresult(abiIStorageItem2_7(query(this@StorageFile.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    val provider: windows.storage.StorageProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemPropertiesWithProvider_6(query(this@StorageFile.ptr, guidOf(0x861bf39bu, 0x6368u, 0x4deeu, 0xb40e74684a5ce714uL)), out.ptr))
        out.value?.let { windows.storage.StorageProvider(it) }
    }
    val isAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFilePropertiesWithAvailability_6(query(this@StorageFile.ptr, guidOf(0xafcbbe9bu, 0x582bu, 0x4133u, 0x9648e44ca46ee491uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun openAsync(accessMode: Int, options: UInt): windows.storage.streams.IRandomAccessStream? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFile2_6(query(this@StorageFile.ptr, guidOf(0x954e4bcfu, 0xa77u, 0x42fbu, 0xb777c2ed58a52e44uL)), accessMode, options, out.ptr))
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
            checkHresult(abiIStorageFile2_7(query(this@StorageFile.ptr, guidOf(0x954e4bcfu, 0xa77u, 0x42fbu, 0xb777c2ed58a52e44uL)), options, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)
        suspend fun getFileFromPathAsync(path: String): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_6(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), h0, out.ptr))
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
    
        suspend fun getFileFromApplicationUriAsync(uri: windows.foundation.Uri?): windows.storage.StorageFile? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_7(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), uri?.ptr, out.ptr))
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
    
        suspend fun createStreamedFileAsync(displayNameWithExtension: String, dataRequested: (windows.storage.StreamedFileDataRequest?) -> Unit, thumbnail: Inspectable?): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(displayNameWithExtension)
                val d1 = delegate1(guidOf(0xfef6a824u, 0x2fe1u, 0x4d07u, 0xa35bb77c50b5f4ccuL)) { a0 ->
                    val p0 = lent(a0) { windows.storage.StreamedFileDataRequest(it) }
                    dataRequested(p0)
                    p0?.release()
                }
                defer { releaseRef(d1) }
                val q2 = thumbnail?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_8(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), h0, d1, q2, out.ptr))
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
    
        suspend fun replaceWithStreamedFileAsync(fileToReplace: Inspectable?, dataRequested: (windows.storage.StreamedFileDataRequest?) -> Unit, thumbnail: Inspectable?): windows.storage.StorageFile? {
            val operation = memScoped {
                val q0 = fileToReplace?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val d1 = delegate1(guidOf(0xfef6a824u, 0x2fe1u, 0x4d07u, 0xa35bb77c50b5f4ccuL)) { a0 ->
                    val p0 = lent(a0) { windows.storage.StreamedFileDataRequest(it) }
                    dataRequested(p0)
                    p0?.release()
                }
                defer { releaseRef(d1) }
                val q2 = thumbnail?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_9(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), q0, d1, q2, out.ptr))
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
    
        suspend fun createStreamedFileFromUriAsync(displayNameWithExtension: String, uri: windows.foundation.Uri?, thumbnail: Inspectable?): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(displayNameWithExtension)
                val q2 = thumbnail?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_10(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), h0, uri?.ptr, q2, out.ptr))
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
    
        suspend fun replaceWithStreamedFileFromUriAsync(fileToReplace: Inspectable?, uri: windows.foundation.Uri?, thumbnail: Inspectable?): windows.storage.StorageFile? {
            val operation = memScoped {
                val q0 = fileToReplace?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q2 = thumbnail?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics_11(factory("Windows.Storage.StorageFile", guidOf(0x5984c710u, 0xdaf2u, 0x43c8u, 0x8bb4a4d3eacfd03fuL)), q0, uri?.ptr, q2, out.ptr))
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
    
        suspend fun getFileFromPathForUserAsync(user: windows.system.User?, path: String): windows.storage.StorageFile? {
            val operation = memScoped {
                val h1 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFileStatics2_6(factory("Windows.Storage.StorageFile", guidOf(0x5c76a781u, 0x212eu, 0x4af9u, 0x8f04740cae108974uL)), user?.ptr, h1, out.ptr))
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
    
    }
}

val IID_IAsyncOperation_IndexedState: CValue<GUID> get() = guidOf(0x88694b1fu, 0xf380u, 0x574du, 0x8a054f67bd52cd11uL)

private fun abiIStorageFolderQueryOperations_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_15(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageFolderQueryOperations_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_17(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIStorageFolderQueryOperations_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_19(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIStorageFolderQueryOperations_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolder3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class StorageFolder(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createFileAsync(desiredName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_6(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_7(ptr, h0, options, out.ptr))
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
            checkHresult(abiIStorageFolder_8(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_9(ptr, h0, options, out.ptr))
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
            checkHresult(abiIStorageFolder_10(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_11(ptr, h0, out.ptr))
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
            checkHresult(abiIStorageFolder_12(ptr, h0, out.ptr))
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
    suspend fun getFilesAsync(): windows.storage.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(): windows.storage.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.storage.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_IStorageItem(it) }
            }
        }
    }
    suspend fun renameAsync(desiredName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_6(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, out.ptr))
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
            checkHresult(abiIStorageItem_7(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), h0, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_8(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(option: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_9(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getBasicPropertiesAsync(): windows.storage.fileproperties.BasicProperties? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem_10(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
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
        checkHresult(abiIStorageItem_11(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItem_12(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        takeHstring(out.value)
    }
    val attributes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageItem_13(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out.ptr))
        out.value
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorageItem_14(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), out))
        windows.foundation.DateTime.read(out)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageItem_15(query(this@StorageFolder.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)), type, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getIndexedStateAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_6(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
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
        checkHresult(abiIStorageFolderQueryOperations_7(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQuery(query: Int): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_8(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_9(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFolderQuery(): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_10(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQuery(query: Int): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_11(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_12(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createItemQuery(): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_13(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    fun createItemQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_14(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    suspend fun getFilesAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_15(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFilesAsync(query: Int): windows.storage.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_16(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_17(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int): windows.storage.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_18(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_19(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_IStorageItem(it) }
            }
        }
    }
    fun areQueryOptionsSupported(queryOptions: windows.storage.search.QueryOptions?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_20(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), queryOptions?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFolderQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_21(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFileQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_22(query(this@StorageFolder.ptr, guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)), query, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties_6(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, out.ptr))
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
            checkHresult(abiIStorageItemProperties_7(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, out.ptr))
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
            checkHresult(abiIStorageItemProperties_8(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), mode, requestedSize, options, out.ptr))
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
        checkHresult(abiIStorageItemProperties_9(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val displayType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_10(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val folderRelativeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_11(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.storage.fileproperties.StorageItemContentProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageItemProperties_12(query(this@StorageFolder.ptr, guidOf(0x86664478u, 0x8029u, 0x46feu, 0xa7891c2f3e2ffb5cuL)), out.ptr))
        out.value?.let { windows.storage.fileproperties.StorageItemContentProperties(it) }
    }
    suspend fun getScaledImageAsThumbnailAsync(mode: Int): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_6(query(this@StorageFolder.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_7(query(this@StorageFolder.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, requestedSize, out.ptr))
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
    suspend fun getScaledImageAsThumbnailAsync(mode: Int, requestedSize: UInt, options: UInt): windows.storage.fileproperties.StorageItemThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemProperties2_8(query(this@StorageFolder.ptr, guidOf(0x8e86a951u, 0x4b9u, 0x4bd2u, 0x929dfef3f71621d0uL)), mode, requestedSize, options, out.ptr))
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
    suspend fun getParentAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItem2_6(query(this@StorageFolder.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), out.ptr))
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
        checkHresult(abiIStorageItem2_7(query(this@StorageFolder.ptr, guidOf(0x53f926d2u, 0x83cu, 0x4283u, 0xb45b81c007237e44uL)), q0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun tryGetItemAsync(name: String): windows.storage.IStorageItem? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolder2_6(query(this@StorageFolder.ptr, guidOf(0xe827e8b9u, 0x8d9u, 0x4a8eu, 0xa0acfe5ed3cbbbd3uL)), h0, out.ptr))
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
        checkHresult(abiIStorageItemPropertiesWithProvider_6(query(this@StorageFolder.ptr, guidOf(0x861bf39bu, 0x6368u, 0x4deeu, 0xb40e74684a5ce714uL)), out.ptr))
        out.value?.let { windows.storage.StorageProvider(it) }
    }
    fun tryGetChangeTracker(): windows.storage.StorageLibraryChangeTracker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolder3_6(query(this@StorageFolder.ptr, guidOf(0x9f617899u, 0xbde1u, 0x4124u, 0xaeb3b06ad96f98d4uL)), out.ptr))
        out.value?.let { windows.storage.StorageLibraryChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)
        suspend fun getFolderFromPathAsync(path: String): windows.storage.StorageFolder? {
            val operation = memScoped {
                val h0 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFolderStatics_6(factory("Windows.Storage.StorageFolder", guidOf(0x8f327ffu, 0x85d5u, 0x48b9u, 0xaee928511e339f9fuL)), h0, out.ptr))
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
    
        suspend fun getFolderFromPathForUserAsync(user: windows.system.User?, path: String): windows.storage.StorageFolder? {
            val operation = memScoped {
                val h1 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageFolderStatics2_6(factory("Windows.Storage.StorageFolder", guidOf(0xb4656dc3u, 0x71d2u, 0x467du, 0x8b29371f0f62bf6fuL)), user?.ptr, h1, out.ptr))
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
    
    }
}

object StorageItemTypes {
    const val None: Int = 0
    const val File: Int = 1
    const val Folder: Int = 2
}

private fun abiIStorageLibrary_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIStorageLibrary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IObservableVector_StorageFolder: CValue<GUID> get() = guidOf(0x358f44dfu, 0x2a45u, 0x5cb8u, 0x93851ff66808cde0uL)

class IObservableVector_StorageFolder(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.storage.IObservableVector_StorageFolder?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x2057b641u, 0x4b9bu, 0x5338u, 0xa19ae9a951916775uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.IObservableVector_StorageFolder(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x358f44dfu, 0x2a45u, 0x5cb8u, 0x93851ff66808cde0uL)
    }
}

private fun abiIStorageLibrary_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibrary_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibrary2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibrary3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageLibrary: CValue<GUID> get() = guidOf(0x2f160a19u, 0x99c1u, 0x52b9u, 0x8dca14e4ab79f287uL)

private fun abiIStorageLibraryStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIStorageLibraryStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class StorageLibrary(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestAddFolderAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibrary_6(ptr, out.ptr))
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
    suspend fun requestRemoveFolderAsync(folder: windows.storage.StorageFolder?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibrary_7(ptr, folder?.ptr, out.ptr))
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
    val folders: windows.storage.IObservableVector_StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibrary_8(ptr, out.ptr))
        out.value?.let { windows.storage.IObservableVector_StorageFolder(it) }
    }
    val saveFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibrary_9(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onDefinitionChanged(handler: (windows.storage.StorageLibrary?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xedc09538u, 0xbbaeu, 0x5b2bu, 0x9e81b449ea7e48feuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.StorageLibrary(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val changeTracker: windows.storage.StorageLibraryChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibrary2_6(query(this@StorageLibrary.ptr, guidOf(0x5b0ce348u, 0xfcb3u, 0x4031u, 0xafb0a68d7bd44534uL)), out.ptr))
        out.value?.let { windows.storage.StorageLibraryChangeTracker(it) }
    }
    suspend fun areFolderSuggestionsAvailableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibrary3_6(query(this@StorageLibrary.ptr, guidOf(0x8a281291u, 0x2154u, 0x4201u, 0x8113d2c05ce1ad23uL)), out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1edd7103u, 0xe5eu, 0x4d6cu, 0xb5e89318983d6a03uL)
        suspend fun getLibraryForUserAsync(user: windows.system.User?, libraryId: Int): windows.storage.StorageLibrary? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageLibraryStatics2_6(factory("Windows.Storage.StorageLibrary", guidOf(0xffb08ddcu, 0xfa75u, 0x4695u, 0xb9d17f81f97832e3uL)), user?.ptr, libraryId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x36d560c3u, 0x731fu, 0x5c70u, 0xb90730bc99bc300fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageLibrary(it) }
                }
            }
        }
    
        suspend fun getLibraryAsync(libraryId: Int): windows.storage.StorageLibrary? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageLibraryStatics_6(factory("Windows.Storage.StorageLibrary", guidOf(0x4208a6dbu, 0x684au, 0x49c6u, 0x9e5990121ee050d6uL)), libraryId, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x36d560c3u, 0x731fu, 0x5c70u, 0xb90730bc99bc300fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageLibrary(it) }
                }
            }
        }
    
    }
}

private fun abiIStorageLibraryChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChange_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIStorageLibraryChange_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageLibraryChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageLibraryChange_6(ptr, out.ptr))
        out.value
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryChange_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val previousPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryChange_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun isOfType(type: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageLibraryChange_9(ptr, type, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getStorageItemAsync(): windows.storage.IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibraryChange_10(ptr, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x980b23u, 0x2be2u, 0x4909u, 0xaa48159f5203a51euL)
    }
}

val IID_IAsyncOperation_IVectorView_StorageLibraryChange: CValue<GUID> get() = guidOf(0x66e11b8au, 0x9003u, 0x52c9u, 0x84a8ae5ccebe8cf9uL)

private fun abiIStorageLibraryChangeReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageLibraryChange(ptr: COpaquePointer) : ComVector<windows.storage.StorageLibraryChange?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageLibraryChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18666(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageLibraryChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18667(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3879e2u, 0x5c7eu, 0x5b6cu, 0x954d10c6da95fbffuL)
    }
}

private fun abiIStorageLibraryChangeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChangeReader2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageLibraryChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.storage.IVectorView_StorageLibraryChange? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibraryChangeReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xab9cea41u, 0x6df8u, 0x535du, 0x817146aff187158fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.IVectorView_StorageLibraryChange(it) }
            }
        }
    }
    suspend fun acceptChangesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibraryChangeReader_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getLastChangeId(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIStorageLibraryChangeReader2_6(query(this@StorageLibraryChangeReader.ptr, guidOf(0xabf4868bu, 0xfbccu, 0x4a4fu, 0x999ee7ab7c646dbeuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf205bc83u, 0xfca2u, 0x41f9u, 0x8954ee2e991eb96fuL)
    }
}

private fun abiIStorageLibraryChangeTracker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChangeTracker_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStorageLibraryChangeTracker_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStorageLibraryChangeTracker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChangeTracker2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class StorageLibraryChangeTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getChangeReader(): windows.storage.StorageLibraryChangeReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryChangeTracker_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageLibraryChangeReader(it) }
    }
    fun enable(): Unit = memScoped {
        checkHresult(abiIStorageLibraryChangeTracker_7(ptr))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIStorageLibraryChangeTracker_8(ptr))
        Unit
    }
    fun enable(options: windows.storage.StorageLibraryChangeTrackerOptions?): Unit = memScoped {
        checkHresult(abiIStorageLibraryChangeTracker2_6(query(this@StorageLibraryChangeTracker.ptr, guidOf(0xcd051c3bu, 0xf9fu, 0x42f9u, 0x8fb3158d82e13821uL)), options?.ptr))
        Unit
    }
    fun disable(): Unit = memScoped {
        checkHresult(abiIStorageLibraryChangeTracker2_7(query(this@StorageLibraryChangeTracker.ptr, guidOf(0xcd051c3bu, 0xf9fu, 0x42f9u, 0x8fb3158d82e13821uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e157316u, 0x6073u, 0x44f6u, 0x96817492d1286c90uL)
    }
}

private fun abiIStorageLibraryChangeTrackerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChangeTrackerOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class StorageLibraryChangeTrackerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.StorageLibraryChangeTrackerOptions"))
    var trackChangeDetails: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageLibraryChangeTrackerOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStorageLibraryChangeTrackerOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb52bcd4u, 0x1a6du, 0x59c0u, 0xad2a823a20532483uL)
    }
}

object StorageLibraryChangeType {
    const val Created: Int = 0
    const val Deleted: Int = 1
    const val MovedOrRenamed: Int = 2
    const val ContentsChanged: Int = 3
    const val MovedOutOfLibrary: Int = 4
    const val MovedIntoLibrary: Int = 5
    const val ContentsReplaced: Int = 6
    const val IndexingStatusChanged: Int = 7
    const val EncryptionChanged: Int = 8
    const val ChangeTrackingLost: Int = 9
}

private fun abiIStorageLibraryLastChangeIdStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageLibraryLastChangeId(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5281826au, 0xbbe1u, 0x53bcu, 0x82ca81cc7f039329uL)
        val unknown: ULong get() = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIStorageLibraryLastChangeIdStatics_6(factory("Windows.Storage.StorageLibraryLastChangeId", guidOf(0x81a49128u, 0x2ca3u, 0x5309u, 0xb0d1cf0788e40762uL)), out.ptr))
            out.value
        }
    
    }
}

object StorageOpenOptions {
    const val None: Int = 0
    const val AllowOnlyReaders: Int = 1
    const val AllowReadersAndWriters: Int = 2
}

private fun abiIStorageProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProvider2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StorageProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProvider_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun isPropertySupportedForPartialFileAsync(propertyCanonicalName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(propertyCanonicalName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProvider2_6(query(this@StorageProvider.ptr, guidOf(0x10d1917u, 0x3404u, 0x414bu, 0x9fd7cd44472eaa39uL)), h0, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe705eed4u, 0xd478u, 0x47d6u, 0xba461a8ebe114a20uL)
    }
}

private fun abiIStorageStreamTransaction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageStreamTransaction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageStreamTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    val stream: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageStreamTransaction_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    suspend fun commitAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageStreamTransaction_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_18620(query(this@StorageStreamTransaction.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf67cf363u, 0xa53du, 0x4d94u, 0xae2c67232d93acdduL)
    }
}

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_18825(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOutputStream_7_18826(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StreamedFileDataRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_18825(ptr, q0, out.ptr))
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
            checkHresult(abiIOutputStream_7_18826(ptr, out.ptr))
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
        checkHresult(abiIClosable_6_18620(query(this@StreamedFileDataRequest.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun failAndClose(failureMode: Int): Unit = memScoped {
        checkHresult(abiIStreamedFileDataRequest_6(query(this@StreamedFileDataRequest.ptr, guidOf(0x1673fcceu, 0xdabdu, 0x4d50u, 0xbeee180b8a8191b6uL)), failureMode))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)
    }
}

object StreamedFileFailureMode {
    const val Failed: Int = 0
    const val CurrentlyUnavailable: Int = 1
    const val Incomplete: Int = 2
}

private fun abiISystemAudioProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemAudioProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val encodingBitrate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemAudioProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f8f38b7u, 0x308cu, 0x47e1u, 0x924d8645348e5db7uL)
    }
}

private fun abiISystemDataPaths_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPaths_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDataPathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemDataPaths(ptr: COpaquePointer) : Inspectable(ptr) {
    val fonts: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val programData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val public: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicDesktop: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicDocuments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicDownloads: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicMusic: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicPictures: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publicVideos: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val system: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemHost: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemX86: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemX64: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemArm: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userProfiles: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    val windows: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDataPaths_21(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe32abf70u, 0xd8fau, 0x45ecu, 0xa942d2e26fb60ba5uL)
        fun getDefault(): windows.storage.SystemDataPaths? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemDataPathsStatics_6(factory("Windows.Storage.SystemDataPaths", guidOf(0xe0f96fd0u, 0x9920u, 0x4bcau, 0xb379f96fdf7caad8uL)), out.ptr))
            out.value?.let { windows.storage.SystemDataPaths(it) }
        }
    
    }
}

private fun abiISystemGPSProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemGPSProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemGPSProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val latitudeDecimal: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemGPSProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val longitudeDecimal: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemGPSProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0f46eb4u, 0xc174u, 0x481au, 0xbc25921986f6a6f3uL)
    }
}

private fun abiISystemImageProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemImageProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemImageProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val horizontalSize: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemImageProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verticalSize: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemImageProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11b2e30u, 0x8b39u, 0x4308u, 0xbea1e8aa61e47826uL)
    }
}

private fun abiISystemMediaProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMediaProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMediaProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val duration: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val producer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publisher: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val writer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val year: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMediaProperties_11(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa42b3316u, 0x8415u, 0x40dcu, 0x8c4498361d235430uL)
    }
}

private fun abiISystemMusicProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMusicProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMusicProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val albumArtist: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val albumTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val artist: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val composer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val conductor: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayArtist: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val genre: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trackNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMusicProperties_13(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb47988d5u, 0x67afu, 0x4bc3u, 0x8d395b89022026a1uL)
    }
}

private fun abiISystemPhotoProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemPhotoProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemPhotoProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemPhotoProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemPhotoProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemPhotoProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val cameraManufacturer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemPhotoProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cameraModel: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemPhotoProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dateTaken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemPhotoProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val orientation: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemPhotoProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val peopleNames: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemPhotoProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4734fc3du, 0xab21u, 0x4424u, 0xb735f4353a56c8fcuL)
    }
}

private fun abiISystemProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val author: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_6(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val comment: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_7(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val itemNameDisplay: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_8(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val keywords: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_9(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rating: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_10(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val title: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_11(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val audio: windows.storage.SystemAudioProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_12(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemAudioProperties(it) }
        }
    
        val gPS: windows.storage.SystemGPSProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_13(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemGPSProperties(it) }
        }
    
        val media: windows.storage.SystemMediaProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_14(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemMediaProperties(it) }
        }
    
        val music: windows.storage.SystemMusicProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_15(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemMusicProperties(it) }
        }
    
        val photo: windows.storage.SystemPhotoProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_16(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemPhotoProperties(it) }
        }
    
        val video: windows.storage.SystemVideoProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_17(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemVideoProperties(it) }
        }
    
        val image: windows.storage.SystemImageProperties? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemProperties_18(factory("Windows.Storage.SystemProperties", guidOf(0x917a71c1u, 0x85f3u, 0x4dd1u, 0xb001a50bfd21c8d2uL)), out.ptr))
            out.value?.let { windows.storage.SystemImageProperties(it) }
        }
    
    }
}

private fun abiISystemVideoProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemVideoProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemVideoProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemVideoProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemVideoProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemVideoProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val director: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemVideoProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val frameHeight: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemVideoProperties_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val frameWidth: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemVideoProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val orientation: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemVideoProperties_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val totalBitrate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemVideoProperties_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2040f715u, 0x67f8u, 0x4322u, 0x9b804fa9fefb83e8uL)
    }
}

private fun abiIUserDataPaths_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPaths_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDataPathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataPathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDataPaths(ptr: COpaquePointer) : Inspectable(ptr) {
    val cameraRoll: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cookies: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val desktop: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val documents: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val downloads: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val favorites: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val history: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val internetCache: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAppData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val localAppDataLow: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val music: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val pictures: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val profile: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val recent: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roamingAppData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    val savedPictures: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_21(ptr, out.ptr))
        takeHstring(out.value)
    }
    val screenshots: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_22(ptr, out.ptr))
        takeHstring(out.value)
    }
    val templates: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_23(ptr, out.ptr))
        takeHstring(out.value)
    }
    val videos: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataPaths_24(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9c53912u, 0xabc4u, 0x46ffu, 0x8a2bdc9d7fa6e52fuL)
        fun getForUser(user: windows.system.User?): windows.storage.UserDataPaths? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataPathsStatics_6(factory("Windows.Storage.UserDataPaths", guidOf(0x1b29defu, 0xe062u, 0x48a1u, 0x8b0cf2c7a9ca56c0uL)), user?.ptr, out.ptr))
            out.value?.let { windows.storage.UserDataPaths(it) }
        }
    
        fun getDefault(): windows.storage.UserDataPaths? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDataPathsStatics_7(factory("Windows.Storage.UserDataPaths", guidOf(0x1b29defu, 0xe062u, 0x48a1u, 0x8b0cf2c7a9ca56c0uL)), out.ptr))
            out.value?.let { windows.storage.UserDataPaths(it) }
        }
    
    }
}

