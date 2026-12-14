@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.provider

import kotlinx.cinterop.*
import windows.runtime.*

object CachedFileOptions {
    const val None: Int = 0
    const val RequireUpdateOnAccess: Int = 1
    const val UseCachedFileWhenOffline: Int = 2
    const val DenyAccessWhenOffline: Int = 4
}

object CachedFileTarget {
    const val Local: Int = 0
    const val Remote: Int = 1
}

private fun abiICachedFileUpdaterStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4.toInt())

class CachedFileUpdater(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun setUpdateInformation(file: Inspectable?, contentId: String, readMode: Int, writeMode: Int, options: UInt): Unit = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val h1 = hstringOf(contentId)
            checkHresult(abiICachedFileUpdaterStatics_6(factory("Windows.Storage.Provider.CachedFileUpdater", guidOf(0x9fc90920u, 0x7bcfu, 0x4888u, 0xa81e102d7034d7ceuL)), q0, h1, readMode, writeMode, options))
            Unit
        }
    
    }
}

private fun abiICachedFileUpdaterUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterUI_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterUI2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterUI2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CachedFileUpdaterUI(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterUI_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICachedFileUpdaterUI_7(ptr, h0))
        }
    val updateTarget: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICachedFileUpdaterUI_8(ptr, out.ptr))
        out.value
    }
    fun onFileUpdateRequested(handler: (windows.storage.provider.CachedFileUpdaterUI?, windows.storage.provider.FileUpdateRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xed56ab72u, 0xebd3u, 0x52c8u, 0xb0ac987d30090351uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.provider.CachedFileUpdaterUI(it) }
            val p1 = lent(a1) { windows.storage.provider.FileUpdateRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUIRequested(handler: (windows.storage.provider.CachedFileUpdaterUI?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x45fdd443u, 0xc0b9u, 0x57b0u, 0xa84f7d876edc3149uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.provider.CachedFileUpdaterUI(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val uIStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICachedFileUpdaterUI_13(ptr, out.ptr))
        out.value
    }
    val updateRequest: windows.storage.provider.FileUpdateRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterUI2_6(query(this@CachedFileUpdaterUI.ptr, guidOf(0x8856a21cu, 0x8699u, 0x4340u, 0x9f49f7cad7fe8991uL)), out.ptr))
        out.value?.let { windows.storage.provider.FileUpdateRequest(it) }
    }
    fun getDeferral(): windows.storage.provider.FileUpdateRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterUI2_7(query(this@CachedFileUpdaterUI.ptr, guidOf(0x8856a21cu, 0x8699u, 0x4340u, 0x9f49f7cad7fe8991uL)), out.ptr))
        out.value?.let { windows.storage.provider.FileUpdateRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6f41e6u, 0xbaf2u, 0x4a97u, 0xb6009333f5df80fduL)
    }
}

private fun abiIFileUpdateRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileUpdateRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUpdateRequest2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileUpdateRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileUpdateRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileUpdateRequest_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileUpdateRequest_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFileUpdateRequest_9(ptr, value))
        }
    fun getDeferral(): windows.storage.provider.FileUpdateRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileUpdateRequest_10(ptr, out.ptr))
        out.value?.let { windows.storage.provider.FileUpdateRequestDeferral(it) }
    }
    fun updateLocalFile(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        checkHresult(abiIFileUpdateRequest_11(ptr, q0))
        Unit
    }
    var userInputNeededMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileUpdateRequest2_6(query(this@FileUpdateRequest.ptr, guidOf(0x82484648u, 0xbdbeu, 0x447bu, 0xa2ee7afe6a032a94uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileUpdateRequest2_7(query(this@FileUpdateRequest.ptr, guidOf(0x82484648u, 0xbdbeu, 0x447bu, 0xa2ee7afe6a032a94uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40c82536u, 0xc1feu, 0x4d93u, 0xa7921e736bc70837uL)
    }
}

private fun abiIFileUpdateRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class FileUpdateRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIFileUpdateRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffcedb2bu, 0x8adeu, 0x44a5u, 0xbb00164c4e72f13auL)
    }
}

private fun abiIFileUpdateRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileUpdateRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.storage.provider.FileUpdateRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileUpdateRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.FileUpdateRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b0a9342u, 0x3905u, 0x438du, 0xaaef78ae265f8dd2uL)
    }
}

object FileUpdateStatus {
    const val Incomplete: Int = 0
    const val Complete: Int = 1
    const val UserInputNeeded: Int = 2
    const val CurrentlyUnavailable: Int = 3
    const val Failed: Int = 4
    const val CompleteAndRenamed: Int = 5
}

val IID_IIterable_StorageProviderItemProperty: CValue<GUID> get() = guidOf(0x4584cb69u, 0xee26u, 0x59e0u, 0xb05dc9a7851a7317uL)

val IID_IIterator_StorageProviderItemProperty: CValue<GUID> get() = guidOf(0xc6ddddeu, 0x1aa3u, 0x54f5u, 0xb139e4a237dc1c5fuL)

private fun abiIIterator_1_6_19281(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_19282(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_19283(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_StorageProviderItemProperty(ptr: COpaquePointer) : ComIterator<windows.storage.provider.StorageProviderItemProperty?>(ptr) {
    override val current: windows.storage.provider.StorageProviderItemProperty? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19281(ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderItemProperty(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19282(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19283(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6ddddeu, 0x1aa3u, 0x54f5u, 0xb139e4a237dc1c5fuL)
    }
}

private fun abiIIterable_1_6_19284(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_StorageProviderItemProperty(ptr: COpaquePointer) : ComIterable<windows.storage.provider.StorageProviderItemProperty?>(ptr) {
    override fun first(): windows.storage.provider.IIterator_StorageProviderItemProperty? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19284(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IIterator_StorageProviderItemProperty(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4584cb69u, 0xee26u, 0x59e0u, 0xb05dc9a7851a7317uL)
    }
}

private fun abiIStorageProviderItemPropertySource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderItemPropertySource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getItemProperties(itemPath: String): windows.storage.provider.IIterable_StorageProviderItemProperty? = memScoped {
        val h0 = hstringOf(itemPath)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderItemPropertySource_6(ptr, h0, out.ptr))
        out.value?.let { windows.storage.provider.IIterable_StorageProviderItemProperty(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f6f9c3eu, 0xf632u, 0x4a9bu, 0x8d99d2d7a11df56auL)
    }
}

private fun abiIStorageProviderKnownFolderSyncInfoSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageProviderKnownFolderSyncInfoSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getKnownFolderSyncInfo(): windows.storage.provider.StorageProviderKnownFolderSyncInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncInfoSource_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderKnownFolderSyncInfo(it) }
    }
    fun onKnownFolderSyncInfoChanged(handler: (windows.storage.provider.IStorageProviderKnownFolderSyncInfoSource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x80bce335u, 0x1bffu, 0x50e4u, 0xbc7a175f8bb70fe5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.provider.IStorageProviderKnownFolderSyncInfoSource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51359342u, 0xf7c0u, 0x53d0u, 0xbbb61cdc098ebda9uL)
    }
}

private fun abiIStorageProviderKnownFolderSyncInfoSourceFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageProviderKnownFolderSyncInfoSourceFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getKnownFolderSyncInfoSource(): windows.storage.provider.IStorageProviderKnownFolderSyncInfoSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncInfoSourceFactory_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderKnownFolderSyncInfoSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaee03a7u, 0xa7f6u, 0x50beu, 0xa9b08e82d0c81082uL)
    }
}

private fun abiIStorageProviderPropertyCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderPropertyCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isPropertySupported(propertyCanonicalName: String): Boolean = memScoped {
        val h0 = hstringOf(propertyCanonicalName)
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageProviderPropertyCapabilities_6(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x658d2f0eu, 0x63b7u, 0x4567u, 0xacf951abe301dda5uL)
    }
}

private fun abiIStorageProviderQueryResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderQueryResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageProviderQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderQueryResult_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQueryResult_7(ptr, value))
        }
    var resultId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_9(ptr, h0))
        }
    var remoteFileId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_11(ptr, h0))
        }
    var filePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_13(ptr, h0))
        }
    val requestedProperties: windows.foundation.collections.PropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_14(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.PropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)
    }
}

private fun abiIStorageProviderSearchHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageProviderSearchHandler_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3)

class IStorageProviderSearchHandler(ptr: COpaquePointer) : Inspectable(ptr) {
    fun find(options: windows.storage.provider.StorageProviderSearchQueryOptions?): windows.storage.provider.StorageProviderQueryResultSet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchHandler_6(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderQueryResultSet(it) }
    }
    fun reportUsage(resultUsageKind: Int, remoteFileId: String, resultId: String, latency: windows.foundation.TimeSpan): Unit = memScoped {
        val h1 = hstringOf(remoteFileId)
        val h2 = hstringOf(resultId)
        val s3 = allocArray<LongVar>(1)
        latency.write(s3)
        checkHresult(abiIStorageProviderSearchHandler_7(ptr, resultUsageKind, h1, h2, byValue(s3, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69cc977du, 0xadadu, 0x59c9u, 0x8fd1f30b6fae0fd9uL)
    }
}

private fun abiIStorageProviderSearchHandlerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderSearchHandlerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createSearchHandler(cloudProviderId: String): windows.storage.provider.IStorageProviderSearchHandler? = memScoped {
        val h0 = hstringOf(cloudProviderId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchHandlerFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderSearchHandler(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0dcad80u, 0xf3f5u, 0x516bu, 0x8ace4e77022c9598uL)
    }
}

val IID_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)

private fun abiIVectorView_1_6_19301(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19302(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

val IID_IAsyncOperation_Uri: CValue<GUID> get() = guidOf(0x641cb9ddu, 0xa28du, 0x59e2u, 0xb8dba227eda6cf2euL)

private fun abiIStorageProviderShareLinkSource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIStorageProviderShareLinkSource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StorageProviderShareLinkState: CValue<GUID> get() = guidOf(0x40a3489u, 0x1a31u, 0x556du, 0x8668235b64167751uL)

private fun abiIStorageProviderShareLinkSource_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderShareLinkSource(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createLinkAsync(storageItemList: Inspectable?): windows.foundation.Uri? {
        val operation = memScoped {
            val q0 = storageItemList?.let { query(it.ptr, guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderShareLinkSource_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad46f1ccu, 0x2bb0u, 0x585cu, 0x988503c2780d4d58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.Uri(it) }
            }
        }
    }
    suspend fun getDefaultAccessControlStringAsync(storageItemList: Inspectable?): String {
        val operation = memScoped {
            val q0 = storageItemList?.let { query(it.ptr, guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderShareLinkSource_7(ptr, q0, out.ptr))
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
    suspend fun getState(storageItemList: Inspectable?): Int {
        val operation = memScoped {
            val q0 = storageItemList?.let { query(it.ptr, guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderShareLinkSource_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf9d9f31fu, 0xffc5u, 0x5c37u, 0xac7ac103a14f3246uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6055e2u, 0x29cu, 0x5539u, 0x8e51a1afc838b5cbuL)
    }
}

private fun abiIStorageProviderStatusUISource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageProviderStatusUISource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getStatusUI(): windows.storage.provider.StorageProviderStatusUI? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUISource_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderStatusUI(it) }
    }
    fun onStatusUIChanged(handler: (windows.storage.provider.IStorageProviderStatusUISource?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x2beff916u, 0xed7du, 0x5a2fu, 0x834373fe169e31d2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.provider.IStorageProviderStatusUISource(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa306c249u, 0x3d66u, 0x5e70u, 0x9007e43df96051ffuL)
    }
}

private fun abiIStorageProviderStatusUISourceFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderStatusUISourceFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getStatusUISource(syncRootId: String): windows.storage.provider.IStorageProviderStatusUISource? = memScoped {
        val h0 = hstringOf(syncRootId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUISourceFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderStatusUISource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12e46b74u, 0x4e5au, 0x58d1u, 0xa62f0376e8ee7dd8uL)
    }
}

private fun abiIStorageProviderSuggestionsHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageProviderSuggestionsHandler_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageProviderSuggestionsHandler_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageProviderSuggestionsHandler_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3)

class IStorageProviderSuggestionsHandler(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getSuggestions(options: windows.storage.provider.StorageProviderSuggestionsQueryOptions?): windows.storage.provider.StorageProviderQueryResultSet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSuggestionsHandler_6(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderQueryResultSet(it) }
    }
    fun add(kind: Int, remoteFileId: String): Unit = memScoped {
        val h1 = hstringOf(remoteFileId)
        checkHresult(abiIStorageProviderSuggestionsHandler_7(ptr, kind, h1))
        Unit
    }
    fun remove(kind: Int, remoteFileId: String): Unit = memScoped {
        val h1 = hstringOf(remoteFileId)
        checkHresult(abiIStorageProviderSuggestionsHandler_8(ptr, kind, h1))
        Unit
    }
    fun reportUsage(resultUsageKind: Int, remoteFileId: String, resultId: String, latency: windows.foundation.TimeSpan): Unit = memScoped {
        val h1 = hstringOf(remoteFileId)
        val h2 = hstringOf(resultId)
        val s3 = allocArray<LongVar>(1)
        latency.write(s3)
        checkHresult(abiIStorageProviderSuggestionsHandler_10(ptr, resultUsageKind, h1, h2, byValue(s3, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaff493f6u, 0xe1fdu, 0x5d03u, 0xb480f1849c83ef4auL)
    }
}

private fun abiIStorageProviderSuggestionsHandlerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderSuggestionsHandlerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createSuggestionsHandler(cloudProviderId: String): windows.storage.provider.IStorageProviderSuggestionsHandler? = memScoped {
        val h0 = hstringOf(cloudProviderId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSuggestionsHandlerFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderSuggestionsHandler(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7b35d8u, 0xa25bu, 0x58a3u, 0xace7b3543106a2aauL)
    }
}

private fun abiIStorageProviderUICommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderUICommand_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderUICommand_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderUICommand_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderUICommand_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IStorageProviderUICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    val label: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderUICommand_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderUICommand_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val icon: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderUICommand_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderUICommand_9(ptr, out.ptr))
        out.value
    }
    fun invoke(): Unit = memScoped {
        checkHresult(abiIStorageProviderUICommand_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)
    }
}

private fun abiIStorageProviderUriSource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageProviderUriSource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IStorageProviderUriSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPathForContentUri(contentUri: String, result: windows.storage.provider.StorageProviderGetPathForContentUriResult?): Unit = memScoped {
        val h0 = hstringOf(contentUri)
        checkHresult(abiIStorageProviderUriSource_6(ptr, h0, result?.ptr))
        Unit
    }
    fun getContentInfoForPath(path: String, result: windows.storage.provider.StorageProviderGetContentInfoForPathResult?): Unit = memScoped {
        val h0 = hstringOf(path)
        checkHresult(abiIStorageProviderUriSource_7(ptr, h0, result?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb29806d1u, 0x8be0u, 0x4962u, 0x8bb60d4c2e14d47auL)
    }
}

object ReadActivationMode {
    const val NotNeeded: Int = 0
    const val BeforeAccess: Int = 1
}

private fun abiIStorageProviderFileTypeInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderFileTypeInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderFileTypeInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class StorageProviderFileTypeInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(fileExtension: String, iconResource: String) : this(newStorageProviderFileTypeInfo0(fileExtension, iconResource))
    val fileExtension: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderFileTypeInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val iconResource: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderFileTypeInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1955b9c1u, 0x184u, 0x5a88u, 0x87df4544f464365duL)
    }
}

private fun newStorageProviderFileTypeInfo0(fileExtension: String, iconResource: String): COpaquePointer = memScoped {
    val h0 = hstringOf(fileExtension)
    val h1 = hstringOf(iconResource)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStorageProviderFileTypeInfoFactory_6(factory("Windows.Storage.Provider.StorageProviderFileTypeInfo", guidOf(0x3fa12c6fu, 0xcce6u, 0x5d5du, 0x80b1389e7cf92dbfuL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIStorageProviderGetContentInfoForPathResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetContentInfoForPathResult_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderGetContentInfoForPathResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetContentInfoForPathResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetContentInfoForPathResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetContentInfoForPathResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderGetContentInfoForPathResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderGetContentInfoForPathResult"))
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderGetContentInfoForPathResult_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderGetContentInfoForPathResult_7(ptr, value))
        }
    var contentUri: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderGetContentInfoForPathResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderGetContentInfoForPathResult_9(ptr, h0))
        }
    var contentId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderGetContentInfoForPathResult_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderGetContentInfoForPathResult_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2564711du, 0xaa89u, 0x4d12u, 0x82e3f72a92e33966uL)
    }
}

private fun abiIStorageProviderGetPathForContentUriResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetPathForContentUriResult_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderGetPathForContentUriResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderGetPathForContentUriResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderGetPathForContentUriResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderGetPathForContentUriResult"))
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderGetPathForContentUriResult_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderGetPathForContentUriResult_7(ptr, value))
        }
    var path: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderGetPathForContentUriResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderGetPathForContentUriResult_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63711a9du, 0x4118u, 0x45a6u, 0xacb622c49d019f40uL)
    }
}

object StorageProviderHardlinkPolicy {
    const val None: Int = 0
    const val Allowed: Int = 1
}

object StorageProviderHydrationPolicy {
    const val Partial: Int = 0
    const val Progressive: Int = 1
    const val Full: Int = 2
    const val AlwaysFull: Int = 3
}

object StorageProviderHydrationPolicyModifier {
    const val None: Int = 0
    const val ValidationRequired: Int = 1
    const val StreamingAllowed: Int = 2
    const val AutoDehydrationAllowed: Int = 4
    const val AllowFullRestartHydration: Int = 8
}

object StorageProviderInSyncPolicy {
    const val Default: Int = 0
    const val FileCreationTime: Int = 1
    const val FileReadOnlyAttribute: Int = 2
    const val FileHiddenAttribute: Int = 4
    const val FileSystemAttribute: Int = 8
    const val DirectoryCreationTime: Int = 16
    const val DirectoryReadOnlyAttribute: Int = 32
    const val DirectoryHiddenAttribute: Int = 64
    const val DirectorySystemAttribute: Int = 128
    const val FileLastWriteTime: Int = 256
    const val DirectoryLastWriteTime: Int = 512
    const val PreserveInsyncForSyncEngine: Int = -2147483648
}

private fun abiIStorageProviderItemPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class StorageProviderItemProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun setAsync(item: Inspectable?, itemProperties: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = item?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val q1 = itemProperties?.let { query(it.ptr, guidOf(0x4584cb69u, 0xee26u, 0x59e0u, 0xb05dc9a7851a7317uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorageProviderItemPropertiesStatics_6(factory("Windows.Storage.Provider.StorageProviderItemProperties", guidOf(0x2d2c1c97u, 0x2704u, 0x4729u, 0x8fa97e6b8e158c2fuL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIStorageProviderItemProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemProperty_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderItemProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemProperty_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderItemProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderItemProperty"))
    var id: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderItemProperty_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderItemProperty_6(ptr, value))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderItemProperty_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderItemProperty_8(ptr, h0))
        }
    var iconResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderItemProperty_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderItemProperty_10(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476cb558u, 0x730bu, 0x4188u, 0xb7b563b716ed476duL)
    }
}

private fun abiIStorageProviderItemPropertyDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemPropertyDefinition_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderItemPropertyDefinition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderItemPropertyDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderItemPropertyDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderItemPropertyDefinition"))
    var id: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderItemPropertyDefinition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderItemPropertyDefinition_7(ptr, value))
        }
    var displayNameResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderItemPropertyDefinition_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderItemPropertyDefinition_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5b383bbu, 0xff1fu, 0x4298u, 0x831eff1c08089690uL)
    }
}

private fun abiIStorageProviderKnownFolderEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderKnownFolderEntry_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class StorageProviderKnownFolderEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderKnownFolderEntry"))
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderKnownFolderEntry_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderKnownFolderEntry_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeffa7db0u, 0x1d44u, 0x596bu, 0x8464928800c5e2d8uL)
    }
}

private fun abiIStorageProviderKnownFolderSyncInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderKnownFolderSyncInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_StorageProviderKnownFolderEntry: CValue<GUID> get() = guidOf(0xb4ea581cu, 0x4b58u, 0x5a27u, 0x848ec33d153ece60uL)

private fun abiIVector_1_6_19348(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19349(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StorageProviderKnownFolderEntry: CValue<GUID> get() = guidOf(0xc51e36e2u, 0x4c23u, 0x5192u, 0xa5fd2b2fd72d7c8cuL)

class IVectorView_StorageProviderKnownFolderEntry(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderKnownFolderEntry?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderKnownFolderEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderKnownFolderEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc51e36e2u, 0x4c23u, 0x5192u, 0xa5fd2b2fd72d7c8cuL)
    }
}

private fun abiIVector_1_8_19350(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19351(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19352(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19353(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19354(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19355(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19356(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_StorageProviderKnownFolderEntry(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderKnownFolderEntry?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderKnownFolderEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19348(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderKnownFolderEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19349(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.provider.IVectorView_StorageProviderKnownFolderEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19350(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_StorageProviderKnownFolderEntry(it) }
    }
    operator fun set(index: UInt, value0: windows.storage.provider.StorageProviderKnownFolderEntry?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19351(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.storage.provider.StorageProviderKnownFolderEntry?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19352(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19353(ptr, index))
        Unit
    }
    fun append(value0: windows.storage.provider.StorageProviderKnownFolderEntry?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19354(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19355(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19356(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4ea581cu, 0x4b58u, 0x5a27u, 0x848ec33d153ece60uL)
    }
}

private fun abiIStorageProviderKnownFolderSyncInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderKnownFolderSyncInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderKnownFolderSyncInfo"))
    var providerDisplayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderKnownFolderSyncInfo_7(ptr, h0))
        }
    val knownFolderEntries: windows.storage.provider.IVector_StorageProviderKnownFolderEntry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncInfo_8(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVector_StorageProviderKnownFolderEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b017ceu, 0xffc1u, 0x5b11u, 0xae77cc17afec1049uL)
    }
}

val IID_IVectorView_Guid: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)

class IVectorView_Guid(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)
    }
}

private fun abiIStorageProviderKnownFolderSyncRequestArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderKnownFolderSyncRequestArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderKnownFolderSyncRequestArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val knownFolders: windows.storage.provider.IVectorView_Guid? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncRequestArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_Guid(it) }
    }
    val source: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderKnownFolderSyncRequestArgs_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeda6d569u, 0xb4e8u, 0x542fu, 0xab8df3613f250a4auL)
    }
}

object StorageProviderKnownFolderSyncStatus {
    const val Available: Int = 0
    const val Enrolling: Int = 1
    const val Enrolled: Int = 2
}

private fun abiIStorageProviderMoreInfoUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderMoreInfoUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderMoreInfoUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderMoreInfoUI_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderMoreInfoUI(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderMoreInfoUI"))
    var message: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderMoreInfoUI_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderMoreInfoUI_7(ptr, h0))
        }
    var command: windows.storage.provider.IStorageProviderUICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderMoreInfoUI_8(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderUICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
            checkHresult(abiIStorageProviderMoreInfoUI_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef38e591u, 0xa7cbu, 0x5e7du, 0x9b5e22749842697cuL)
    }
}

object StorageProviderPopulationPolicy {
    const val Full: Int = 1
    const val AlwaysFull: Int = 2
}

object StorageProviderProtectionMode {
    const val Unknown: Int = 0
    const val Personal: Int = 1
}

private fun abiIStorageProviderQueryResultSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResultSet_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResultSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQueryResultSet_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class StorageProviderQueryResultSet(ptr: COpaquePointer) : Inspectable(ptr) {
    var queryResultId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResultSet_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResultSet_8(ptr, h0))
        }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderQueryResultSet_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQueryResultSet_10(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57c28407u, 0x7d21u, 0x5f98u, 0xac520926a97f3259uL)
    }
}

private fun abiIStorageProviderQuotaUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQuotaUI_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIStorageProviderQuotaUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQuotaUI_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIStorageProviderQuotaUI_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQuotaUI_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

private fun abiIReference_1_6_19374(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_19374(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIStorageProviderQuotaUI_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderQuotaUI_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderQuotaUI(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderQuotaUI"))
    var quotaTotalInBytes: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIStorageProviderQuotaUI_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQuotaUI_7(ptr, value))
        }
    var quotaUsedInBytes: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIStorageProviderQuotaUI_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQuotaUI_9(ptr, value))
        }
    var quotaUsedLabel: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQuotaUI_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQuotaUI_11(ptr, h0))
        }
    var quotaUsedColor: windows.storage.provider.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQuotaUI_12(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIStorageProviderQuotaUI_13(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba6295c3u, 0x312eu, 0x544fu, 0x9fd51f81b21f3649uL)
    }
}

object StorageProviderResultKind {
    const val Search: Int = 0
    const val Recommended: Int = 1
    const val Favorites: Int = 2
    const val Recent: Int = 3
    const val Shared: Int = 4
    const val RelatedFiles: Int = 5
    const val RelatedConversations: Int = 6
}

object StorageProviderResultUsageKind {
    const val Rendered: Int = 0
    const val Opened: Int = 1
    const val SuggestionResponseReceived: Int = 2
}

object StorageProviderSearchMatchKind {
    const val Lexical: Int = 0
    const val Semantic: Int = 1
}

private fun abiIStorageProviderSearchQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SortEntry: CValue<GUID> get() = guidOf(0x823c7604u, 0xb37bu, 0x5465u, 0xa16929497893cdb9uL)

class IVectorView_SortEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x823c7604u, 0xb37bu, 0x5465u, 0xa16929497893cdb9uL)
    }
}

private fun abiIStorageProviderSearchQueryOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchQueryOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchQueryOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchQueryOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchQueryOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIStorageProviderSearchQueryOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderSearchQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    val userQuery: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sortOrder: windows.storage.provider.IVectorView_SortEntry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_8(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_SortEntry(it) }
    }
    val programmaticQuery: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxResults: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_10(ptr, out.ptr))
        out.value
    }
    val folderScope: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val queryId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val propertiesToFetch: windows.storage.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchQueryOptions_13(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93d854ebu, 0x1007u, 0x563cu, 0xb213cc44bd88fef2uL)
    }
}

object StorageProviderSearchQueryStatus {
    const val Success: Int = 0
    const val Error: Int = 1
    const val Timeout: Int = 2
    const val NoNetwork: Int = 3
    const val NetworkError: Int = 4
    const val NotSignedIn: Int = 5
    const val QueryNotSupported: Int = 6
    const val SortOrderNotSupported: Int = 7
}

private fun abiIStorageProviderSearchResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchResult_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderSearchResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchResult_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderSearchResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSearchResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderSearchResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderSearchResult"))
    var matchScore: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIStorageProviderSearchResult_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSearchResult_7(ptr, value))
        }
    var matchKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderSearchResult_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSearchResult_9(ptr, value))
        }
    var matchedPropertyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSearchResult_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderSearchResult_11(ptr, h0))
        }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderQueryResult_6(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQueryResult_7(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), value))
        }
    var resultId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_8(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_9(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), h0))
        }
    var remoteFileId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_10(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_11(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), h0))
        }
    var filePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_12(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_13(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), h0))
        }
    val requestedProperties: windows.foundation.collections.PropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_14(query(this@StorageProviderSearchResult.ptr, guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)), out.ptr))
        out.value?.let { windows.foundation.collections.PropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc161049u, 0x995u, 0x535fu, 0x99b7fe292cbabaf5uL)
    }
}

object StorageProviderShareLinkState {
    const val Enabled: Int = 0
    const val Disabled: Int = 1
}

object StorageProviderState {
    const val InSync: Int = 0
    const val Syncing: Int = 1
    const val Paused: Int = 2
    const val Error: Int = 3
    const val Warning: Int = 4
    const val Offline: Int = 5
}

private fun abiIStorageProviderStatusUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderStatusUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IStorageProviderUICommand: CValue<GUID> get() = guidOf(0x12974ca5u, 0x6ab5u, 0x5f80u, 0xa3796638f9734f3auL)

val IID_IVectorView_IStorageProviderUICommand: CValue<GUID> get() = guidOf(0x42e170a8u, 0xd66au, 0x55b1u, 0xbab59e4c650d7ffbuL)

class IVectorView_IStorageProviderUICommand(ptr: COpaquePointer) : ComVector<windows.storage.provider.IStorageProviderUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.IStorageProviderUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42e170a8u, 0xd66au, 0x55b1u, 0xbab59e4c650d7ffbuL)
    }
}

class IVector_IStorageProviderUICommand(ptr: COpaquePointer) : ComVector<windows.storage.provider.IStorageProviderUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.IStorageProviderUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19348(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19349(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.provider.IVectorView_IStorageProviderUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19350(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_IStorageProviderUICommand(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
        checkHresult(abiIVector_1_10_19351(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
        checkHresult(abiIVector_1_11_19352(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19353(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
        checkHresult(abiIVector_1_13_19354(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19355(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19356(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12974ca5u, 0x6ab5u, 0x5f80u, 0xa3796638f9734f3auL)
    }
}

private fun abiIStorageProviderStatusUI_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderStatusUI_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderStatusUI(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderStatusUI"))
    var providerState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderStatusUI_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderStatusUI_7(ptr, value))
        }
    var providerStateLabel: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderStatusUI_9(ptr, h0))
        }
    var providerStateIcon: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderStatusUI_11(ptr, value?.ptr))
        }
    var syncStatusCommand: windows.storage.provider.IStorageProviderUICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_12(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderUICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
            checkHresult(abiIStorageProviderStatusUI_13(ptr, q0))
        }
    var quotaUI: windows.storage.provider.StorageProviderQuotaUI?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_14(ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderQuotaUI(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderStatusUI_15(ptr, value?.ptr))
        }
    var moreInfoUI: windows.storage.provider.StorageProviderMoreInfoUI?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_16(ptr, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderMoreInfoUI(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderStatusUI_17(ptr, value?.ptr))
        }
    var providerPrimaryCommand: windows.storage.provider.IStorageProviderUICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_18(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IStorageProviderUICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xc3e0760u, 0xd846u, 0x568fu, 0x9484105cc57b502buL)) }
            checkHresult(abiIStorageProviderStatusUI_19(ptr, q0))
        }
    var providerSecondaryCommands: windows.storage.provider.IVector_IStorageProviderUICommand?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderStatusUI_20(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVector_IStorageProviderUICommand(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x12974ca5u, 0x6ab5u, 0x5f80u, 0xa3796638f9734f3auL)) }
            checkHresult(abiIStorageProviderStatusUI_21(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b6a758u, 0x198du, 0x5b80u, 0x977f5ff73da33118uL)
    }
}

class StorageProviderSuggestionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderSuggestionResult"))
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderQueryResult_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderQueryResult_7(ptr, value))
        }
    var resultId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_9(ptr, h0))
        }
    var remoteFileId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_11(ptr, h0))
        }
    var filePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderQueryResult_13(ptr, h0))
        }
    val requestedProperties: windows.foundation.collections.PropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderQueryResult_14(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.PropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1cd00aeu, 0xb4a9u, 0x5d20u, 0xa5983eb4dd8ff8f4uL)
    }
}

private fun abiIStorageProviderSuggestionsQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSuggestionsQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSuggestionsQueryOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSuggestionsQueryOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSuggestionsQueryOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderSuggestionsQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    val suggestionsKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderSuggestionsQueryOptions_6(ptr, out.ptr))
        out.value
    }
    val remoteFileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSuggestionsQueryOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxResults: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageProviderSuggestionsQueryOptions_8(ptr, out.ptr))
        out.value
    }
    val queryId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSuggestionsQueryOptions_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val propertiesToFetch: windows.storage.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSuggestionsQueryOptions_10(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefb8b74du, 0xd84u, 0x579cu, 0xb137ea730635d9bbuL)
    }
}

private fun abiIStorageProviderSyncRootInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderSyncRootInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStorageProviderSyncRootInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderSyncRootInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStorageProviderSyncRootInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_25(self: COpaquePointer?, a0: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStorageProviderSyncRootInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStorageProviderSyncRootInfo_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStorageProviderSyncRootInfo_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_33(self: COpaquePointer?, a0: UByte): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_StorageProviderItemPropertyDefinition: CValue<GUID> get() = guidOf(0xf839fcffu, 0x87dfu, 0x53a7u, 0x94d4b507101e7e63uL)

val IID_IVectorView_StorageProviderItemPropertyDefinition: CValue<GUID> get() = guidOf(0x327544cau, 0x45dcu, 0x5c83u, 0xb0540a91e5fa0a29uL)

class IVectorView_StorageProviderItemPropertyDefinition(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderItemPropertyDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderItemPropertyDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderItemPropertyDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x327544cau, 0x45dcu, 0x5c83u, 0xb0540a91e5fa0a29uL)
    }
}

class IVector_StorageProviderItemPropertyDefinition(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderItemPropertyDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderItemPropertyDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19348(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderItemPropertyDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19349(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.provider.IVectorView_StorageProviderItemPropertyDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19350(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_StorageProviderItemPropertyDefinition(it) }
    }
    operator fun set(index: UInt, value0: windows.storage.provider.StorageProviderItemPropertyDefinition?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19351(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.storage.provider.StorageProviderItemPropertyDefinition?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19352(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19353(ptr, index))
        Unit
    }
    fun append(value0: windows.storage.provider.StorageProviderItemPropertyDefinition?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19354(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19355(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19356(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf839fcffu, 0x87dfu, 0x53a7u, 0x94d4b507101e7e63uL)
    }
}

private fun abiIStorageProviderSyncRootInfo_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootInfo_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_StorageProviderFileTypeInfo: CValue<GUID> get() = guidOf(0x9172e4abu, 0xa9cau, 0x5cc4u, 0x9311363f9f097da5uL)

val IID_IVectorView_StorageProviderFileTypeInfo: CValue<GUID> get() = guidOf(0x8ac5508fu, 0x9fc5u, 0x5ab4u, 0x99279d7a25c1d0d2uL)

class IVectorView_StorageProviderFileTypeInfo(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderFileTypeInfo?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderFileTypeInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderFileTypeInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ac5508fu, 0x9fc5u, 0x5ab4u, 0x99279d7a25c1d0d2uL)
    }
}

class IVector_StorageProviderFileTypeInfo(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderFileTypeInfo?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderFileTypeInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19348(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderFileTypeInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19349(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.provider.IVectorView_StorageProviderFileTypeInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19350(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVectorView_StorageProviderFileTypeInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.storage.provider.StorageProviderFileTypeInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19351(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.storage.provider.StorageProviderFileTypeInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19352(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19353(ptr, index))
        Unit
    }
    fun append(value0: windows.storage.provider.StorageProviderFileTypeInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19354(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19355(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19356(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9172e4abu, 0xa9cau, 0x5cc4u, 0x9311363f9f097da5uL)
    }
}

private fun abiIStorageProviderSyncRootInfo3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderSyncRootInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Provider.StorageProviderSyncRootInfo"))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderSyncRootInfo_7(ptr, h0))
        }
    var context: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIStorageProviderSyncRootInfo_9(ptr, q0))
        }
    var path: windows.storage.IStorageFolder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_10(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFolder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            checkHresult(abiIStorageProviderSyncRootInfo_11(ptr, q0))
        }
    var displayNameResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderSyncRootInfo_13(ptr, h0))
        }
    var iconResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderSyncRootInfo_15(ptr, h0))
        }
    var hydrationPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_17(ptr, value))
        }
    var hydrationPolicyModifier: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_19(ptr, value))
        }
    var populationPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_21(ptr, value))
        }
    var inSyncPolicy: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_23(ptr, value))
        }
    var hardlinkPolicy: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_25(ptr, value))
        }
    var showSiblingsAsGroup: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var version: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_28(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorageProviderSyncRootInfo_29(ptr, h0))
        }
    var protectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_30(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_31(ptr, value))
        }
    var allowPinning: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_33(ptr, (if (value) 1 else 0).toUByte()))
        }
    val storageProviderItemPropertyDefinitions: windows.storage.provider.IVector_StorageProviderItemPropertyDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_34(ptr, out.ptr))
        out.value?.let { windows.storage.provider.IVector_StorageProviderItemPropertyDefinition(it) }
    }
    var recycleBinUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo_35(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStorageProviderSyncRootInfo_36(ptr, value?.ptr))
        }
    val fallbackFileTypeInfo: windows.storage.provider.IVector_StorageProviderFileTypeInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageProviderSyncRootInfo3_6(query(this@StorageProviderSyncRootInfo.ptr, guidOf(0x507a6617u, 0xbef6u, 0x56fdu, 0x855e75ace2e45cf5uL)), out.ptr))
        out.value?.let { windows.storage.provider.IVector_StorageProviderFileTypeInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c1305c4u, 0x99f9u, 0x41acu, 0x8904ab055d654926uL)
    }
}

private fun abiIStorageProviderSyncRootManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageProviderSyncRootManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_StorageProviderSyncRootInfo: CValue<GUID> get() = guidOf(0x211521e5u, 0x217cu, 0x5ff3u, 0xbf9e8dc4d675177fuL)

class IVectorView_StorageProviderSyncRootInfo(ptr: COpaquePointer) : ComVector<windows.storage.provider.StorageProviderSyncRootInfo?>(ptr) {
    override operator fun get(index: UInt): windows.storage.provider.StorageProviderSyncRootInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19301(ptr, index, out.ptr))
        out.value?.let { windows.storage.provider.StorageProviderSyncRootInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19302(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x211521e5u, 0x217cu, 0x5ff3u, 0xbf9e8dc4d675177fuL)
    }
}

private fun abiIStorageProviderSyncRootManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageProviderSyncRootManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageProviderSyncRootManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun register(syncRootInformation: windows.storage.provider.StorageProviderSyncRootInfo?): Unit = memScoped {
            checkHresult(abiIStorageProviderSyncRootManagerStatics_6(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0x3e99fbbfu, 0x8fe3u, 0x4b40u, 0xabc7f6fc3d74c98euL)), syncRootInformation?.ptr))
            Unit
        }
    
        fun unregister(id: String): Unit = memScoped {
            val h0 = hstringOf(id)
            checkHresult(abiIStorageProviderSyncRootManagerStatics_7(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0x3e99fbbfu, 0x8fe3u, 0x4b40u, 0xabc7f6fc3d74c98euL)), h0))
            Unit
        }
    
        fun getSyncRootInformationForFolder(folder: Inspectable?): windows.storage.provider.StorageProviderSyncRootInfo? = memScoped {
            val q0 = folder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderSyncRootManagerStatics_8(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0x3e99fbbfu, 0x8fe3u, 0x4b40u, 0xabc7f6fc3d74c98euL)), q0, out.ptr))
            out.value?.let { windows.storage.provider.StorageProviderSyncRootInfo(it) }
        }
    
        fun getSyncRootInformationForId(id: String): windows.storage.provider.StorageProviderSyncRootInfo? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderSyncRootManagerStatics_9(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0x3e99fbbfu, 0x8fe3u, 0x4b40u, 0xabc7f6fc3d74c98euL)), h0, out.ptr))
            out.value?.let { windows.storage.provider.StorageProviderSyncRootInfo(it) }
        }
    
        fun getCurrentSyncRoots(): windows.storage.provider.IVectorView_StorageProviderSyncRootInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageProviderSyncRootManagerStatics_10(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0x3e99fbbfu, 0x8fe3u, 0x4b40u, 0xabc7f6fc3d74c98euL)), out.ptr))
            out.value?.let { windows.storage.provider.IVectorView_StorageProviderSyncRootInfo(it) }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStorageProviderSyncRootManagerStatics2_6(factory("Windows.Storage.Provider.StorageProviderSyncRootManager", guidOf(0xefb6cfeeu, 0x1374u, 0x544eu, 0x9df15598d2e9cfdduL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object StorageProviderUICommandState {
    const val Enabled: Int = 0
    const val Disabled: Int = 1
    const val Hidden: Int = 2
}

object StorageProviderUriSourceStatus {
    const val Success: Int = 0
    const val NoSyncRoot: Int = 1
    const val FileNotFound: Int = 2
}

object UIStatus {
    const val Unavailable: Int = 0
    const val Hidden: Int = 1
    const val Visible: Int = 2
    const val Complete: Int = 3
}

object WriteActivationMode {
    const val ReadOnly: Int = 0
    const val NotNeeded: Int = 1
    const val AfterWrite: Int = 2
}

