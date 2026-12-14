@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.packageextensions

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPackageExtension_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IPropertySet: CValue<GUID> get() = guidOf(0x490b0686u, 0xafd7u, 0x5037u, 0x9647d8fe248f182cuL)

private fun abiIPackageExtension_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtension_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIPackageExtension_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    fun getExtensionProperties(): windows.foundation.collections.IPropertySet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_10(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    suspend fun getExtensionPropertiesAsync(): windows.foundation.collections.IPropertySet? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageExtension_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5075a55fu, 0x68bau, 0x56f2u, 0x97e69b1cbfa2c5f2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.collections.IPropertySet(it) }
            }
        }
    }
    fun getPublicPath(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getPublicFolder(): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtension_13(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    suspend fun getPublicFolderAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageExtension_14(ptr, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda70c957u, 0x7eadu, 0x5c3bu, 0x9cf0cc43faf474b4uL)
    }
}

val IID_IVectorView_PackageExtension: CValue<GUID> get() = guidOf(0x6b8001c9u, 0x1f6du, 0x593fu, 0xa1632b78b20a65a3uL)

private fun abiIVectorView_1_6_3238(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3239(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PackageExtension(ptr: COpaquePointer) : ComVector<windows.applicationmodel.packageextensions.PackageExtension?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.packageextensions.PackageExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3238(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.packageextensions.PackageExtension(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3239(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b8001c9u, 0x1f6du, 0x593fu, 0xa1632b78b20a65a3uL)
    }
}

private fun abiIPackageExtensionCatalog_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PackageExtension: CValue<GUID> get() = guidOf(0x89631036u, 0x91d7u, 0x505bu, 0xbbfd4df6d97b6641uL)

private fun abiIPackageExtensionCatalog_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPackageExtensionCatalog_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageExtensionCatalogStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PackageExtensionCatalog(ptr: COpaquePointer) : Inspectable(ptr) {
    fun findAll(): windows.applicationmodel.packageextensions.IVectorView_PackageExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionCatalog_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.packageextensions.IVectorView_PackageExtension(it) }
    }
    suspend fun findAllAsync(): windows.applicationmodel.packageextensions.IVectorView_PackageExtension? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageExtensionCatalog_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfbafc98u, 0xe944u, 0x55e5u, 0x89bc20a2ab19f09euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.packageextensions.IVectorView_PackageExtension(it) }
            }
        }
    }
    suspend fun requestRemovePackageAsync(packageFullName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageExtensionCatalog_8(ptr, h0, out.ptr))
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
    fun onPackageInstalled(handler: (windows.applicationmodel.packageextensions.PackageExtensionCatalog?, windows.applicationmodel.packageextensions.PackageExtensionPackageInstalledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xf0d4b2ddu, 0x52deu, 0x5f3au, 0x93e33a04966b4cb3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.packageextensions.PackageExtensionPackageInstalledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUpdating(handler: (windows.applicationmodel.packageextensions.PackageExtensionCatalog?, windows.applicationmodel.packageextensions.PackageExtensionPackageUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xa5b1fde1u, 0xc415u, 0x5459u, 0xabb73271e06320c4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.packageextensions.PackageExtensionPackageUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUpdated(handler: (windows.applicationmodel.packageextensions.PackageExtensionCatalog?, windows.applicationmodel.packageextensions.PackageExtensionPackageUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x3451288eu, 0x8d64u, 0x5204u, 0xb06b0bb1b2537b4euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.packageextensions.PackageExtensionPackageUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUninstalling(handler: (windows.applicationmodel.packageextensions.PackageExtensionCatalog?, windows.applicationmodel.packageextensions.PackageExtensionPackageUninstallingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xd3c3aa82u, 0x8feau, 0x56e6u, 0xb02c75689b3c6cf4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.packageextensions.PackageExtensionPackageUninstallingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageStatusChanged(handler: (windows.applicationmodel.packageextensions.PackageExtensionCatalog?, windows.applicationmodel.packageextensions.PackageExtensionPackageStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x6a2f2758u, 0x898au, 0x5622u, 0x8a97bb2fc8a2d7dbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.packageextensions.PackageExtensionPackageStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x879dfe6u, 0xac30u, 0x58b2u, 0x97f9480b07e75bfauL)
        fun open(packageExtensionName: String): windows.applicationmodel.packageextensions.PackageExtensionCatalog? = memScoped {
            val h0 = hstringOf(packageExtensionName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageExtensionCatalogStatics_6(factory("Windows.ApplicationModel.PackageExtensions.PackageExtensionCatalog", guidOf(0x9588ece4u, 0x3183u, 0x5684u, 0x9e5f27759733ddfeuL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.packageextensions.PackageExtensionCatalog(it) }
        }
    
    }
}

private fun abiIPackageExtensionPackageInstalledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageInstalledEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageInstalledEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtensionPackageInstalledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageInstalledEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageInstalledEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val extensions: windows.applicationmodel.packageextensions.IVectorView_PackageExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageInstalledEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.packageextensions.IVectorView_PackageExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c9b0067u, 0x83cu, 0x5fe3u, 0xbdfb9feb156b4118uL)
    }
}

private fun abiIPackageExtensionPackageStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtensionPackageStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageStatusChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageStatusChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8fee20au, 0x680du, 0x5942u, 0x876c5de12df1083cuL)
    }
}

private fun abiIPackageExtensionPackageUninstallingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageUninstallingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtensionPackageUninstallingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUninstallingEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUninstallingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b8e9cb7u, 0xc539u, 0x554du, 0xbb33a84c0bfa3f50uL)
    }
}

private fun abiIPackageExtensionPackageUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageUpdatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtensionPackageUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUpdatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUpdatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val extensions: windows.applicationmodel.packageextensions.IVectorView_PackageExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUpdatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.packageextensions.IVectorView_PackageExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdc31addu, 0x16a7u, 0x509du, 0x8bc4fde22e856d2duL)
    }
}

private fun abiIPackageExtensionPackageUpdatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageExtensionPackageUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageExtensionPackageUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUpdatingEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageExtensionPackageUpdatingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27ae2ce1u, 0xa1d3u, 0x532eu, 0x8e7e8b43782fce09uL)
    }
}

