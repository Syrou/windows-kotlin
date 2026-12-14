@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.appextensions

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppExtension_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IPropertySet: CValue<GUID> get() = guidOf(0x490b0686u, 0xafd7u, 0x5037u, 0x9647d8fe248f182cuL)

private fun abiIAppExtension_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFolder: CValue<GUID> get() = guidOf(0x6be9e7d7u, 0xe83au, 0x5cbcu, 0x802c1768960b52c3uL)

private fun abiIAppExtension_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtension3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val appInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    suspend fun getExtensionPropertiesAsync(): windows.foundation.collections.IPropertySet? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppExtension_11(ptr, out.ptr))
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
    suspend fun getPublicFolderAsync(): windows.storage.StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppExtension_12(ptr, out.ptr))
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
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension2_6(query(this@AppExtension.ptr, guidOf(0xab3b15f0u, 0x14f9u, 0x4b9fu, 0x9419a349a242ef38uL)), out.ptr))
        takeHstring(out.value)
    }
    fun getExtensionProperties(): windows.foundation.collections.IPropertySet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension3_6(query(this@AppExtension.ptr, guidOf(0x5923c101u, 0xaa38u, 0x4009u, 0x84d95b54a0df30aeuL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun getPublicPath(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension3_7(query(this@AppExtension.ptr, guidOf(0x5923c101u, 0xaa38u, 0x4009u, 0x84d95b54a0df30aeuL)), out.ptr))
        takeHstring(out.value)
    }
    fun getPublicFolder(): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtension3_8(query(this@AppExtension.ptr, guidOf(0x5923c101u, 0xaa38u, 0x4009u, 0x84d95b54a0df30aeuL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8450902cu, 0x15edu, 0x4fafu, 0x93ea2237bbf8cbd6uL)
    }
}

val IID_IAsyncOperation_IVectorView_AppExtension: CValue<GUID> get() = guidOf(0x83295bb9u, 0x10dfu, 0x530fu, 0xa0d7be05ba80cb18uL)

private fun abiIAppExtensionCatalog_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_641(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_642(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppExtension(ptr: COpaquePointer) : ComVector<windows.applicationmodel.appextensions.AppExtension?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.appextensions.AppExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_641(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.appextensions.AppExtension(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_642(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94520810u, 0x7e9bu, 0x5efdu, 0xb74de9d4175fd94auL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppExtensionCatalog_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_AppExtension: CValue<GUID> get() = guidOf(0x94520810u, 0x7e9bu, 0x5efdu, 0xb74de9d4175fd94auL)

private fun abiIAppExtensionCatalog2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionCatalogStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppExtensionCatalog(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun findAllAsync(): windows.applicationmodel.appextensions.IVectorView_AppExtension? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppExtensionCatalog_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcbd3ea3bu, 0x1275u, 0x5688u, 0x86100ab1f83442fcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.appextensions.IVectorView_AppExtension(it) }
            }
        }
    }
    suspend fun requestRemovePackageAsync(packageFullName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppExtensionCatalog_7(ptr, h0, out.ptr))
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
    fun onPackageInstalled(handler: (windows.applicationmodel.appextensions.AppExtensionCatalog?, windows.applicationmodel.appextensions.AppExtensionPackageInstalledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x26460556u, 0x9f0au, 0x562eu, 0x91659eb9e1898b1euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.appextensions.AppExtensionPackageInstalledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUpdating(handler: (windows.applicationmodel.appextensions.AppExtensionCatalog?, windows.applicationmodel.appextensions.AppExtensionPackageUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x91f40910u, 0x6acfu, 0x510du, 0x8d7b0bd05b835883uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.appextensions.AppExtensionPackageUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUpdated(handler: (windows.applicationmodel.appextensions.AppExtensionCatalog?, windows.applicationmodel.appextensions.AppExtensionPackageUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xa7e0dc0bu, 0x525eu, 0x52b1u, 0xb1d92d5b4b5294a5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.appextensions.AppExtensionPackageUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUninstalling(handler: (windows.applicationmodel.appextensions.AppExtensionCatalog?, windows.applicationmodel.appextensions.AppExtensionPackageUninstallingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x60e847e8u, 0x2ecau, 0x54beu, 0x8b139e62dbd5b95duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.appextensions.AppExtensionPackageUninstallingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageStatusChanged(handler: (windows.applicationmodel.appextensions.AppExtensionCatalog?, windows.applicationmodel.appextensions.AppExtensionPackageStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x61a2a9c0u, 0xd3bbu, 0x5953u, 0x8df7591fdd5bd74auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.appextensions.AppExtensionPackageStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun findAll(): windows.applicationmodel.appextensions.IVectorView_AppExtension? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionCatalog2_6(query(this@AppExtensionCatalog.ptr, guidOf(0x50056ebau, 0x58b6u, 0x4147u, 0xb5a58feca6dfb49duL)), out.ptr))
        out.value?.let { windows.applicationmodel.appextensions.IVectorView_AppExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97872032u, 0x8426u, 0x4ad1u, 0x908492e88c2da200uL)
        fun open(appExtensionName: String): windows.applicationmodel.appextensions.AppExtensionCatalog? = memScoped {
            val h0 = hstringOf(appExtensionName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppExtensionCatalogStatics_6(factory("Windows.ApplicationModel.AppExtensions.AppExtensionCatalog", guidOf(0x3c36668au, 0x5f18u, 0x4f0bu, 0x9ce5cab61d196f11uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.appextensions.AppExtensionCatalog(it) }
        }
    
    }
}

private fun abiIAppExtensionPackageInstalledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageInstalledEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageInstalledEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtensionPackageInstalledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageInstalledEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageInstalledEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val extensions: windows.applicationmodel.appextensions.IVectorView_AppExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageInstalledEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appextensions.IVectorView_AppExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39e59234u, 0x3351u, 0x4a8du, 0x9745e7d3dd45bc48uL)
    }
}

private fun abiIAppExtensionPackageStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtensionPackageStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageStatusChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageStatusChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ce17433u, 0x1153u, 0x44fdu, 0x87b18ae1050303dfuL)
    }
}

private fun abiIAppExtensionPackageUninstallingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageUninstallingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtensionPackageUninstallingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUninstallingEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUninstallingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60f160c5u, 0x171eu, 0x40ffu, 0xae98ab2c20dd4d75uL)
    }
}

private fun abiIAppExtensionPackageUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageUpdatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtensionPackageUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUpdatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUpdatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val extensions: windows.applicationmodel.appextensions.IVectorView_AppExtension? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUpdatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appextensions.IVectorView_AppExtension(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a83c43fu, 0x797eu, 0x44b5u, 0xba24a4c8b5a543d7uL)
    }
}

private fun abiIAppExtensionPackageUpdatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppExtensionPackageUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExtensionPackageUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appExtensionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUpdatingEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppExtensionPackageUpdatingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed59329u, 0x1a65u, 0x4800u, 0xa700b321009e306auL)
    }
}

