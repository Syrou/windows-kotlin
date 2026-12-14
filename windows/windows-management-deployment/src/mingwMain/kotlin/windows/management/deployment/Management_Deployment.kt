@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.deployment

import kotlinx.cinterop.*
import windows.runtime.*

object AddPackageByAppInstallerOptions {
    const val None: Int = 0
    const val InstallAllResources: Int = 32
    const val ForceTargetAppShutdown: Int = 64
    const val RequiredContentGroupOnly: Int = 256
    const val LimitToExistingPackages: Int = 512
}

val IID_IVector_Uri: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)

private fun abiIVector_1_6_11087(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_11088(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

private fun abiIVectorView_1_6_11089(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11090(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiIVector_1_8_11091(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_11092(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_11093(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_11094(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_11095(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_11096(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_11097(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11087(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11088(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.deployment.IVectorView_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11091(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVectorView_Uri(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11092(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11093(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11094(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11095(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11096(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11097(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)
    }
}

private fun abiIAddPackageOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11087(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11088(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.deployment.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11091(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_11092(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_11093(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11094(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_11095(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11096(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11097(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIAddPackageOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAddPackageOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_31(self: COpaquePointer?, a0: UByte): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_33(self: COpaquePointer?, a0: UByte): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions_35(self: COpaquePointer?, a0: UByte): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IMap_Uri_String: CValue<GUID> get() = guidOf(0x4c522071u, 0x1dau, 0x5f85u, 0x9d5229952578a301uL)

private fun abiIMap_2_6_11128(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_11129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_11130(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_Uri_String: CValue<GUID> get() = guidOf(0x87530605u, 0x8bd4u, 0x5f0au, 0x85f1751e8bd20446uL)

private fun abiIMapView_2_6_11131(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_11132(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_11133(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_Uri_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: windows.foundation.Uri?): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_11131(ptr, key?.ptr, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_11132(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: windows.foundation.Uri?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_11133(ptr, key?.ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87530605u, 0x8bd4u, 0x5f0au, 0x85f1751e8bd20446uL)
    }
}

private fun abiIMap_2_9_11134(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_11135(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_11136(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_11137(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_Uri_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: windows.foundation.Uri?): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_11128(ptr, key?.ptr, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_11129(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: windows.foundation.Uri?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_11130(ptr, key?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.management.deployment.IMapView_Uri_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_11134(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IMapView_Uri_String(it) }
    }
    fun insert(key: windows.foundation.Uri?, value0: String): Boolean = memScoped {
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_11135(ptr, key?.ptr, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIMap_2_11_11136(ptr, key?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_11137(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c522071u, 0x1dau, 0x5f85u, 0x9d5229952578a301uL)
    }
}

private fun abiIAddPackageOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddPackageOptions3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAddPackageOptions3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class AddPackageOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.AddPackageOptions"))
    val dependencyPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    var targetVolume: windows.management.deployment.PackageVolume?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_7(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_8(ptr, value?.ptr))
        }
    val optionalPackageFamilyNames: windows.management.deployment.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_9(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_String(it) }
    }
    val optionalPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_10(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    val relatedPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_11(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    var externalLocationUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_13(ptr, value?.ptr))
        }
    var stubPackageOption: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAddPackageOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_15(ptr, value))
        }
    var developerMode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceTargetAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceUpdateFromAnyVersion: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    var installAllResources: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var requiredContentGroupOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var retainFilesOnFailure: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_28(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_29(ptr, (if (value) 1 else 0).toUByte()))
        }
    var stageInPlace: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_30(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_31(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowUnsigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_33(ptr, (if (value) 1 else 0).toUByte()))
        }
    var deferRegistrationWhenPackagesAreInUse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions_34(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions_35(ptr, (if (value) 1 else 0).toUByte()))
        }
    val expectedDigests: windows.management.deployment.IMap_Uri_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPackageOptions2_6(query(this@AddPackageOptions.ptr, guidOf(0xee515828u, 0xbf33u, 0x40f7u, 0x84af1b6fad2919d7uL)), out.ptr))
        out.value?.let { windows.management.deployment.IMap_Uri_String(it) }
    }
    var limitToExistingPackages: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAddPackageOptions2_7(query(this@AddPackageOptions.ptr, guidOf(0xee515828u, 0xbf33u, 0x40f7u, 0x84af1b6fad2919d7uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions2_8(query(this@AddPackageOptions.ptr, guidOf(0xee515828u, 0xbf33u, 0x40f7u, 0x84af1b6fad2919d7uL)), (if (value) 1 else 0).toUByte()))
        }
    var packageOperationPriority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAddPackageOptions3_6(query(this@AddPackageOptions.ptr, guidOf(0xcba622a7u, 0xaa31u, 0x45abu, 0x8b8840d08b0a8b27uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAddPackageOptions3_7(query(this@AddPackageOptions.ptr, guidOf(0xcba622a7u, 0xaa31u, 0x45abu, 0x8b8840d08b0a8b27uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cee018u, 0xf68fu, 0x422bu, 0x95a466679ec77fc0uL)
    }
}

private fun abiIAppInstallerManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallerManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAppInstallerManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallerManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setAutoUpdateSettings(packageFamilyName: String, appInstallerInfo: windows.management.deployment.AutoUpdateSettingsOptions?): Unit = memScoped {
        val h0 = hstringOf(packageFamilyName)
        checkHresult(abiIAppInstallerManager_6(ptr, h0, appInstallerInfo?.ptr))
        Unit
    }
    fun clearAutoUpdateSettings(packageFamilyName: String): Unit = memScoped {
        val h0 = hstringOf(packageFamilyName)
        checkHresult(abiIAppInstallerManager_7(ptr, h0))
        Unit
    }
    fun pauseAutoUpdatesUntil(packageFamilyName: String, dateTime: windows.foundation.DateTime): Unit = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val s1 = allocArray<LongVar>(1)
        dateTime.write(s1)
        checkHresult(abiIAppInstallerManager_8(ptr, h0, byValue(s1, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ee21c3u, 0x2103u, 0x53eeu, 0x9b1868afeab0033duL)
        fun getDefault(): windows.management.deployment.AppInstallerManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallerManagerStatics_6(factory("Windows.Management.Deployment.AppInstallerManager", guidOf(0xc95a6ed5u, 0xfc59u, 0x5336u, 0x9b2e2b07c5e61434uL)), out.ptr))
            out.value?.let { windows.management.deployment.AppInstallerManager(it) }
        }
    
        fun getForSystem(): windows.management.deployment.AppInstallerManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallerManagerStatics_7(factory("Windows.Management.Deployment.AppInstallerManager", guidOf(0xc95a6ed5u, 0xfc59u, 0x5336u, 0x9b2e2b07c5e61434uL)), out.ptr))
            out.value?.let { windows.management.deployment.AppInstallerManager(it) }
        }
    
    }
}

private fun abiIAutoUpdateSettingsOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAutoUpdateSettingsOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutoUpdateSettingsOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptions_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutoUpdateSettingsOptionsStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AutoUpdateSettingsOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.AutoUpdateSettingsOptions"))
    var version: windows.applicationmodel.PackageVersion
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAutoUpdateSettingsOptions_6(ptr, out))
        windows.applicationmodel.PackageVersion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAutoUpdateSettingsOptions_7(ptr, byValue(s0, 8L)))
        }
    var appInstallerUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_9(ptr, value?.ptr))
        }
    var onLaunch: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var hoursBetweenUpdateChecks: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_13(ptr, value))
        }
    var showPrompt: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var updateBlocksActivation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var automaticBackgroundTask: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceUpdateFromAnyVersion: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isAutoRepairEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAutoUpdateSettingsOptions_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    val updateUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_24(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    val repairUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_25(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    val dependencyPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_26(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    val optionalPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutoUpdateSettingsOptions_27(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67491d87u, 0x35e1u, 0x512au, 0x89681ae88d1be6d3uL)
        fun createFromAppInstallerInfo(appInstallerInfo: windows.applicationmodel.AppInstallerInfo?): windows.management.deployment.AutoUpdateSettingsOptions? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutoUpdateSettingsOptionsStatics_6(factory("Windows.Management.Deployment.AutoUpdateSettingsOptions", guidOf(0x887b337du, 0xc05u, 0x54d0u, 0xbd493bb7a2c084cbuL)), appInstallerInfo?.ptr, out.ptr))
            out.value?.let { windows.management.deployment.AutoUpdateSettingsOptions(it) }
        }
    
    }
}

val IID_IVector_SharedPackageContainerMember: CValue<GUID> get() = guidOf(0x45787bb3u, 0x2770u, 0x5086u, 0x9546511141ef7289uL)

val IID_IVectorView_SharedPackageContainerMember: CValue<GUID> get() = guidOf(0x430cca14u, 0x916eu, 0x583du, 0xa944c2b283be1de1uL)

class IVectorView_SharedPackageContainerMember(ptr: COpaquePointer) : ComVector<windows.management.deployment.SharedPackageContainerMember?>(ptr) {
    override operator fun get(index: UInt): windows.management.deployment.SharedPackageContainerMember? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainerMember(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x430cca14u, 0x916eu, 0x583du, 0xa944c2b283be1de1uL)
    }
}

class IVector_SharedPackageContainerMember(ptr: COpaquePointer) : ComVector<windows.management.deployment.SharedPackageContainerMember?>(ptr) {
    override operator fun get(index: UInt): windows.management.deployment.SharedPackageContainerMember? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11087(ptr, index, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainerMember(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11088(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.deployment.IVectorView_SharedPackageContainerMember? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11091(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVectorView_SharedPackageContainerMember(it) }
    }
    operator fun set(index: UInt, value0: windows.management.deployment.SharedPackageContainerMember?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11092(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.management.deployment.SharedPackageContainerMember?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11093(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11094(ptr, index))
        Unit
    }
    fun append(value0: windows.management.deployment.SharedPackageContainerMember?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11095(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11096(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11097(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45787bb3u, 0x2770u, 0x5086u, 0x9546511141ef7289uL)
    }
}

private fun abiICreateSharedPackageContainerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateSharedPackageContainerOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateSharedPackageContainerOptions_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateSharedPackageContainerOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateSharedPackageContainerOptions_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class CreateSharedPackageContainerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.CreateSharedPackageContainerOptions"))
    val members: windows.management.deployment.IVector_SharedPackageContainerMember? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateSharedPackageContainerOptions_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_SharedPackageContainerMember(it) }
    }
    var forceAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICreateSharedPackageContainerOptions_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICreateSharedPackageContainerOptions_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var createCollisionOption: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateSharedPackageContainerOptions_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICreateSharedPackageContainerOptions_10(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2ab6eceu, 0xf664u, 0x5c8eu, 0xa4b32a33276d3ddeuL)
    }
}

private fun abiICreateSharedPackageContainerResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateSharedPackageContainerResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateSharedPackageContainerResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateSharedPackageContainerResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val container: windows.management.deployment.SharedPackageContainer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateSharedPackageContainerResult_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainer(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateSharedPackageContainerResult_7(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateSharedPackageContainerResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce8810bfu, 0x151cu, 0x5707u, 0xb936497e564afc7auL)
    }
}

private fun abiIDeleteSharedPackageContainerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeleteSharedPackageContainerOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeleteSharedPackageContainerOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeleteSharedPackageContainerOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DeleteSharedPackageContainerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.DeleteSharedPackageContainerOptions"))
    var forceAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeleteSharedPackageContainerOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeleteSharedPackageContainerOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allUsers: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeleteSharedPackageContainerOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeleteSharedPackageContainerOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d81865fu, 0x986eu, 0x5138u, 0x8b5d384d8e66ed6cuL)
    }
}

private fun abiIDeleteSharedPackageContainerResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeleteSharedPackageContainerResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeleteSharedPackageContainerResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeleteSharedPackageContainerResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDeleteSharedPackageContainerResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35398884u, 0x5736u, 0x517bu, 0x85bce598c81ab284uL)
    }
}

object DeploymentOptions {
    const val None: Int = 0
    const val ForceApplicationShutdown: Int = 1
    const val DevelopmentMode: Int = 2
    const val InstallAllResources: Int = 32
    const val ForceTargetApplicationShutdown: Int = 64
    const val RequiredContentGroupOnly: Int = 256
    const val ForceUpdateFromAnyVersion: Int = 262144
    const val RetainFilesOnFailure: Int = 2097152
    const val StageInPlace: Int = 4194304
}

data class DeploymentProgress(val state: Int, val percentage: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = state
        fieldAt<UIntVar>(memory, 4L).value = percentage
    }

    companion object {
        fun read(memory: COpaquePointer): DeploymentProgress = DeploymentProgress(fieldAt<IntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

object DeploymentProgressState {
    const val Queued: Int = 0
    const val Processing: Int = 1
}

private fun abiIDeploymentResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeploymentResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentResult_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extendedErrorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDeploymentResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val isRegistered: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeploymentResult2_6(query(this@DeploymentResult.ptr, guidOf(0xfc0e715cu, 0x5a01u, 0x4bd7u, 0xbcf1381c8c82e04auL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2563b9aeu, 0xb77du, 0x4c1fu, 0x8a7b20e6ad515ef3uL)
    }
}

private fun abiIFindSharedPackageContainerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindSharedPackageContainerOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindSharedPackageContainerOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindSharedPackageContainerOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FindSharedPackageContainerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.FindSharedPackageContainerOptions"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindSharedPackageContainerOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFindSharedPackageContainerOptions_7(ptr, h0))
        }
    var packageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFindSharedPackageContainerOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFindSharedPackageContainerOptions_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb40fc8feu, 0x8384u, 0x54ccu, 0x817dae09d3b6a606uL)
    }
}

private fun abiIPackageAllUserProvisioningOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageAllUserProvisioningOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageAllUserProvisioningOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageAllUserProvisioningOptions2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PackageAllUserProvisioningOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.PackageAllUserProvisioningOptions"))
    val optionalPackageFamilyNames: windows.management.deployment.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageAllUserProvisioningOptions_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_String(it) }
    }
    val projectionOrderPackageFamilyNames: windows.management.deployment.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageAllUserProvisioningOptions_7(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_String(it) }
    }
    var deferAutomaticRegistration: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageAllUserProvisioningOptions2_6(query(this@PackageAllUserProvisioningOptions.ptr, guidOf(0xb9e3cab5u, 0x2d97u, 0x579fu, 0x9368d10bb4d4542buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPackageAllUserProvisioningOptions2_7(query(this@PackageAllUserProvisioningOptions.ptr, guidOf(0xb9e3cab5u, 0x2d97u, 0x579fu, 0x9368d10bb4d4542buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda35aa22u, 0x1de0u, 0x5d3eu, 0x99ffd24f3118bf5euL)
    }
}

object PackageInstallState {
    const val NotInstalled: Int = 0
    const val Staged: Int = 1
    const val Installed: Int = 2
    const val Paused: Int = 6
}

val IID_IIterable_Uri: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)

val IID_IIterator_Uri: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)

private fun abiIIterator_1_6_11196(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_11197(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_11198(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Uri(ptr: COpaquePointer) : ComIterator<windows.foundation.Uri?>(ptr) {
    override val current: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11196(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11197(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11198(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)
    }
}

private fun abiIIterable_1_6_11199(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Uri(ptr: COpaquePointer) : ComIterable<windows.foundation.Uri?>(ptr) {
    override fun first(): windows.management.deployment.IIterator_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11199(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterator_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)
    }
}

val IID_IAsyncOperationWithProgress_DeploymentResult_DeploymentProgress: CValue<GUID> get() = guidOf(0x5a97aab7u, 0xb6eau, 0x55acu, 0xa5dcd5b164d94e94uL)

private fun abiIPackageManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPackageManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPackageManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

val IID_IIterable_Package: CValue<GUID> get() = guidOf(0x69ad6aa7u, 0xc49u, 0x5f27u, 0xa5ebef4d59467b6duL)

val IID_IIterator_Package: CValue<GUID> get() = guidOf(0x217f069u, 0x25cu, 0x5ee6u, 0xa87fe782e3b623aeuL)

class IIterator_Package(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.Package?>(ptr) {
    override val current: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11196(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11197(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11198(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217f069u, 0x25cu, 0x5ee6u, 0xa87fe782e3b623aeuL)
    }
}

class IIterable_Package(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.Package?>(ptr) {
    override fun first(): windows.management.deployment.IIterator_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11199(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterator_Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69ad6aa7u, 0xc49u, 0x5f27u, 0xa5ebef4d59467b6duL)
    }
}

private fun abiIPackageManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IIterable_PackageUserInformation: CValue<GUID> get() = guidOf(0x341348b9u, 0x52c8u, 0x5b57u, 0x9e91f19f2a05b188uL)

val IID_IIterator_PackageUserInformation: CValue<GUID> get() = guidOf(0x75660566u, 0xae43u, 0x5858u, 0xada6d57ddae90277uL)

class IIterator_PackageUserInformation(ptr: COpaquePointer) : ComIterator<windows.management.deployment.PackageUserInformation?>(ptr) {
    override val current: windows.management.deployment.PackageUserInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11196(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageUserInformation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11197(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11198(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75660566u, 0xae43u, 0x5858u, 0xada6d57ddae90277uL)
    }
}

class IIterable_PackageUserInformation(ptr: COpaquePointer) : ComIterable<windows.management.deployment.PackageUserInformation?>(ptr) {
    override fun first(): windows.management.deployment.IIterator_PackageUserInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11199(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterator_PackageUserInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x341348b9u, 0x52c8u, 0x5b57u, 0x9e91f19f2a05b188uL)
    }
}

private fun abiIPackageManager_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPackageManager_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPackageManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11196(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11197(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11198(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.management.deployment.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11199(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPackageManager2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPackageManager2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPackageManager2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPackageManager2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPackageManager2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIPackageManager2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPackageManager2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPackageManager2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PackageVolume: CValue<GUID> get() = guidOf(0x315edb6u, 0xdc58u, 0x51ccu, 0xa51944901ad2cf15uL)

private fun abiIPackageManager3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIPackageManager3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPackageManager3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIPackageManager3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_PackageVolume: CValue<GUID> get() = guidOf(0xa6199162u, 0xb163u, 0x56a1u, 0x9980db0c3f4e9284uL)

val IID_IIterator_PackageVolume: CValue<GUID> get() = guidOf(0xa8d5b736u, 0x4e68u, 0x5ef1u, 0x9f07f06837988c73uL)

class IIterator_PackageVolume(ptr: COpaquePointer) : ComIterator<windows.management.deployment.PackageVolume?>(ptr) {
    override val current: windows.management.deployment.PackageVolume? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11196(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11197(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11198(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8d5b736u, 0x4e68u, 0x5ef1u, 0x9f07f06837988c73uL)
    }
}

class IIterable_PackageVolume(ptr: COpaquePointer) : ComIterable<windows.management.deployment.PackageVolume?>(ptr) {
    override fun first(): windows.management.deployment.IIterator_PackageVolume? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11199(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterator_PackageVolume(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6199162u, 0xb163u, 0x56a1u, 0x9980db0c3f4e9284uL)
    }
}

private fun abiIPackageManager3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIPackageManager3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager3_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPackageManager3_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIPackageManager3_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IAsyncOperation_IVectorView_PackageVolume: CValue<GUID> get() = guidOf(0x1e357e07u, 0xd337u, 0x5c07u, 0xae06900c1b9a77c1uL)

private fun abiIPackageManager4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PackageVolume(ptr: COpaquePointer) : ComVector<windows.management.deployment.PackageVolume?>(ptr) {
    override operator fun get(index: UInt): windows.management.deployment.PackageVolume? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b5715au, 0xf077u, 0x53d1u, 0x896db132c48701f4uL)
    }
}

private fun abiIPackageManager5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIPackageManager5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIPackageManager5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIPackageManager5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager6_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager6_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIPackageManager6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIPackageManager6_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIPackageManager6_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIPackageManager6_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIPackageManager7_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIPackageManager8_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_Package: CValue<GUID> get() = guidOf(0xd1bb509eu, 0x6989u, 0x5c69u, 0xb1ffd1702fe8aca3uL)

val IID_IVectorView_Package: CValue<GUID> get() = guidOf(0x263c4d4u, 0x195cu, 0x5dc5u, 0xa7ca6806ceca420buL)

class IVectorView_Package(ptr: COpaquePointer) : ComVector<windows.applicationmodel.Package?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x263c4d4u, 0x195cu, 0x5dc5u, 0xa7ca6806ceca420buL)
    }
}

class IVector_Package(ptr: COpaquePointer) : ComVector<windows.applicationmodel.Package?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11087(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11088(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.deployment.IVectorView_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11091(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVectorView_Package(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11092(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11093(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11094(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11095(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11096(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11097(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1bb509eu, 0x6989u, 0x5c69u, 0xb1ffd1702fe8aca3uL)
    }
}

private fun abiIPackageManager9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageManager9_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager9_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager9_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager9_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager9_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPackageManager9_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager10_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager11_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager12_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager12_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageManager12_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageManager12_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PackageManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.PackageManager"))
    suspend fun addPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_6(ptr, packageUri?.ptr, q1, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun updatePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_7(ptr, packageUri?.ptr, q1, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun removePackageAsync(packageFullName: String): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_9(ptr, packageUri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun registerPackageAsync(manifestUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_10(ptr, manifestUri?.ptr, q1, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun findPackages(): windows.management.deployment.IIterable_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_11(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_12(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackages(packageName: String, packagePublisher: String): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(packageName)
        val h1 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_13(ptr, h0, h1, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String, packageName: String, packagePublisher: String): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageName)
        val h2 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_14(ptr, h0, h1, h2, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findUsers(packageFullName: String): windows.management.deployment.IIterable_PackageUserInformation? = memScoped {
        val h0 = hstringOf(packageFullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_15(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_PackageUserInformation(it) }
    }
    fun setPackageState(packageFullName: String, packageState: Int): Unit = memScoped {
        val h0 = hstringOf(packageFullName)
        checkHresult(abiIPackageManager_16(ptr, h0, packageState))
        Unit
    }
    fun findPackage(packageFullName: String): windows.applicationmodel.Package? = memScoped {
        val h0 = hstringOf(packageFullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_17(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    suspend fun cleanupPackageForUserAsync(packageName: String, userSecurityId: String): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageName)
            val h1 = hstringOf(userSecurityId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager_18(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun findPackages(packageFamilyName: String): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_19(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String, packageFamilyName: String): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_20(ptr, h0, h1, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackageForUser(userSecurityId: String, packageFullName: String): windows.applicationmodel.Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageFullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager_21(ptr, h0, h1, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    suspend fun removePackageAsync(packageFullName: String, removalOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager2_6(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, removalOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager2_7(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), packageUri?.ptr, q1, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun registerPackageByFullNameAsync(mainPackageFullName: String, dependencyPackageFullNames: Inspectable?, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(mainPackageFullName)
            val q1 = dependencyPackageFullNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager2_8(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, q1, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun findPackagesWithPackageTypes(packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_9(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_10(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesWithPackageTypes(packageName: String, packagePublisher: String, packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(packageName)
        val h1 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_11(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, h1, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageName: String, packagePublisher: String, packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageName)
        val h2 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_12(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, h1, h2, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesWithPackageTypes(packageFamilyName: String, packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_13(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageFamilyName: String, packageTypes: UInt): windows.management.deployment.IIterable_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager2_14(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, h1, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IIterable_Package(it) }
    }
    suspend fun stageUserDataAsync(packageFullName: String): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager2_15(query(this@PackageManager.ptr, guidOf(0xf7aad08du, 0x840u, 0x46f2u, 0xb5d8cad47693a095uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun addPackageVolumeAsync(packageStorePath: String): windows.management.deployment.PackageVolume? {
        val operation = memScoped {
            val h0 = hstringOf(packageStorePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_6(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x35fee361u, 0x6ceau, 0x5e5cu, 0x8eda34b3f22df4e7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.management.deployment.PackageVolume(it) }
            }
        }
    }
    suspend fun addPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_7(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun clearPackageStatus(packageFullName: String, status: UInt): Unit = memScoped {
        val h0 = hstringOf(packageFullName)
        checkHresult(abiIPackageManager3_8(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, status))
        Unit
    }
    suspend fun registerPackageAsync(manifestUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, appDataVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_9(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), manifestUri?.ptr, q1, deploymentOptions, appDataVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun findPackageVolume(volumeName: String): windows.management.deployment.PackageVolume? = memScoped {
        val h0 = hstringOf(volumeName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager3_10(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
    fun findPackageVolumes(): windows.management.deployment.IIterable_PackageVolume? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager3_11(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), out.ptr))
        out.value?.let { windows.management.deployment.IIterable_PackageVolume(it) }
    }
    fun getDefaultPackageVolume(): windows.management.deployment.PackageVolume? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager3_12(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
    suspend fun movePackageToVolumeAsync(packageFullName: String, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_13(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, deploymentOptions, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun removePackageVolumeAsync(volume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_14(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), volume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun setDefaultPackageVolume(volume: windows.management.deployment.PackageVolume?): Unit = memScoped {
        checkHresult(abiIPackageManager3_15(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), volume?.ptr))
        Unit
    }
    fun setPackageStatus(packageFullName: String, status: UInt): Unit = memScoped {
        val h0 = hstringOf(packageFullName)
        checkHresult(abiIPackageManager3_16(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, status))
        Unit
    }
    suspend fun setPackageVolumeOfflineAsync(packageVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_17(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), packageVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun setPackageVolumeOnlineAsync(packageVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_18(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), packageVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_19(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stageUserDataAsync(packageFullName: String, deploymentOptions: UInt): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager3_20(query(this@PackageManager.ptr, guidOf(0xdaad9948u, 0x36f1u, 0x41a7u, 0x9188bc263e0dcb72uL)), h0, deploymentOptions, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun getPackageVolumesAsync(): windows.management.deployment.IVectorView_PackageVolume? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager4_6(query(this@PackageManager.ptr, guidOf(0x3c719963u, 0xbab6u, 0x46bfu, 0x8ff7da4719230ae6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x721241c2u, 0xb83u, 0x594au, 0x9b61ce7f1492c415uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.management.deployment.IVectorView_PackageVolume(it) }
            }
        }
    }
    suspend fun addPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, externalPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = externalPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager5_6(query(this@PackageManager.ptr, guidOf(0x711f3117u, 0x1afdu, 0x4313u, 0x978c9bb6e1b864a7uL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, q4, q5, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, externalPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = externalPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager5_7(query(this@PackageManager.ptr, guidOf(0x711f3117u, 0x1afdu, 0x4313u, 0x978c9bb6e1b864a7uL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, q4, q5, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun registerPackageByFamilyNameAsync(mainPackageFamilyName: String, dependencyPackageFamilyNames: Inspectable?, deploymentOptions: UInt, appDataVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(mainPackageFamilyName)
            val q1 = dependencyPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager5_8(query(this@PackageManager.ptr, guidOf(0x711f3117u, 0x1afdu, 0x4313u, 0x978c9bb6e1b864a7uL)), h0, q1, deploymentOptions, appDataVolume?.ptr, q4, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    val debugSettings: windows.management.deployment.PackageManagerDebugSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager5_9(query(this@PackageManager.ptr, guidOf(0x711f3117u, 0x1afdu, 0x4313u, 0x978c9bb6e1b864a7uL)), out.ptr))
        out.value?.let { windows.management.deployment.PackageManagerDebugSettings(it) }
    }
    suspend fun provisionPackageForAllUsersAsync(packageFamilyName: String): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_6(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun addPackageByAppInstallerFileAsync(appInstallerFileUri: windows.foundation.Uri?, options: UInt, targetVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_7(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), appInstallerFileUri?.ptr, options, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun requestAddPackageByAppInstallerFileAsync(appInstallerFileUri: windows.foundation.Uri?, options: UInt, targetVolume: windows.management.deployment.PackageVolume?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_8(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), appInstallerFileUri?.ptr, options, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun addPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, options: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, packageUrisToInstall: Inspectable?, relatedPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = packageUrisToInstall?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q6 = relatedPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_9(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), packageUri?.ptr, q1, options, targetVolume?.ptr, q4, q5, q6, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, options: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, packageUrisToInstall: Inspectable?, relatedPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = packageUrisToInstall?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q6 = relatedPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_10(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), packageUri?.ptr, q1, options, targetVolume?.ptr, q4, q5, q6, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun requestAddPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, relatedPackageUris: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = relatedPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager6_11(query(this@PackageManager.ptr, guidOf(0x847e909u, 0x53cdu, 0x4e4fu, 0x832e57d180f6e447uL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, q4, q5, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun requestAddPackageAsync(packageUri: windows.foundation.Uri?, dependencyPackageUris: Inspectable?, deploymentOptions: UInt, targetVolume: windows.management.deployment.PackageVolume?, optionalPackageFamilyNames: Inspectable?, relatedPackageUris: Inspectable?, packageUrisToInstall: Inspectable?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q1 = dependencyPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q4 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q5 = relatedPackageUris?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val q6 = packageUrisToInstall?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager7_6(query(this@PackageManager.ptr, guidOf(0xf28654f4u, 0x2ba7u, 0x4b80u, 0x88d6be15f9a23fbauL)), packageUri?.ptr, q1, deploymentOptions, targetVolume?.ptr, q4, q5, q6, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun deprovisionPackageForAllUsersAsync(packageFamilyName: String): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager8_6(query(this@PackageManager.ptr, guidOf(0xb8575330u, 0x1298u, 0x4ee2u, 0x80ee7f659c5d2782uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun findProvisionedPackages(): windows.management.deployment.IVector_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageManager9_6(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    suspend fun addPackageByUriAsync(packageUri: windows.foundation.Uri?, options: windows.management.deployment.AddPackageOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager9_7(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), packageUri?.ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun stagePackageByUriAsync(packageUri: windows.foundation.Uri?, options: windows.management.deployment.StagePackageOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager9_8(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), packageUri?.ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun registerPackageByUriAsync(manifestUri: windows.foundation.Uri?, options: windows.management.deployment.RegisterPackageOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager9_9(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), manifestUri?.ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun registerPackagesByFullNameAsync(packageFullNames: Inspectable?, options: windows.management.deployment.RegisterPackageOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val q0 = packageFullNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager9_10(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), q0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun setPackageStubPreference(packageFamilyName: String, useStub: Int): Unit = memScoped {
        val h0 = hstringOf(packageFamilyName)
        checkHresult(abiIPackageManager9_11(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), h0, useStub))
        Unit
    }
    fun getPackageStubPreference(packageFamilyName: String): Int = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val out = alloc<IntVar>()
        checkHresult(abiIPackageManager9_12(query(this@PackageManager.ptr, guidOf(0x1aa79035u, 0xcc71u, 0x4b2eu, 0x80a6c7041d8579a7uL)), h0, out.ptr))
        out.value
    }
    suspend fun provisionPackageForAllUsersAsync(mainPackageFamilyName: String, options: windows.management.deployment.PackageAllUserProvisioningOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val h0 = hstringOf(mainPackageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager10_6(query(this@PackageManager.ptr, guidOf(0xa7d7d07eu, 0x2e66u, 0x4093u, 0xaed5e093ed87b3bbuL)), h0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    suspend fun removePackageByUriAsync(packageUri: windows.foundation.Uri?, options: windows.management.deployment.RemovePackageOptions?): windows.management.deployment.DeploymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManager11_6(query(this@PackageManager.ptr, guidOf(0x12950b24u, 0xc77eu, 0x4ea7u, 0x8859325318074e15uL)), packageUri?.ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6e1c7129u, 0x61e0u, 0x5d88u, 0x9fd4f3ce65a05719uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.management.deployment.DeploymentResult(it) }
            }
        }
    }
    fun isPackageRemovalPending(packageFullName: String): Boolean = memScoped {
        val h0 = hstringOf(packageFullName)
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageManager12_6(query(this@PackageManager.ptr, guidOf(0x5d233adfu, 0xf9e3u, 0x4d96u, 0xb40d96788e39539fuL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun isPackageRemovalPendingForUser(packageFullName: String, userSecurityId: String): Boolean = memScoped {
        val h0 = hstringOf(packageFullName)
        val h1 = hstringOf(userSecurityId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageManager12_7(query(this@PackageManager.ptr, guidOf(0x5d233adfu, 0xf9e3u, 0x4d96u, 0xb40d96788e39539fuL)), h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun isPackageRemovalPendingByUri(packageUri: windows.foundation.Uri?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageManager12_8(query(this@PackageManager.ptr, guidOf(0x5d233adfu, 0xf9e3u, 0x4d96u, 0xb40d96788e39539fuL)), packageUri?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isPackageRemovalPendingByUriForUser(packageUri: windows.foundation.Uri?, userSecurityId: String): Boolean = memScoped {
        val h1 = hstringOf(userSecurityId)
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageManager12_9(query(this@PackageManager.ptr, guidOf(0x5d233adfu, 0xf9e3u, 0x4d96u, 0xb40d96788e39539fuL)), packageUri?.ptr, h1, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a7d4b65u, 0x5e8fu, 0x4fc7u, 0xa2e57f6925cb8b53uL)
    }
}

private fun abiIPackageManagerDebugSettings_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPackageManagerDebugSettings_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Double, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Double, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

class PackageManagerDebugSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun setContentGroupStateAsync(`package`: windows.applicationmodel.Package?, contentGroupName: String, state: Int): Unit {
        val operation = memScoped {
            val h1 = hstringOf(contentGroupName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManagerDebugSettings_6(ptr, `package`?.ptr, h1, state, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setContentGroupStateAsync(`package`: windows.applicationmodel.Package?, contentGroupName: String, state: Int, completionPercentage: Double): Unit {
        val operation = memScoped {
            val h1 = hstringOf(contentGroupName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageManagerDebugSettings_7(ptr, `package`?.ptr, h1, state, completionPercentage, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a611683u, 0xa988u, 0x4fcfu, 0x8f0fce175898e8ebuL)
    }
}

object PackageOperationPriority {
    const val Low: Int = 0
    const val Normal: Int = 1
    const val High: Int = 2
}

object PackageState {
    const val Normal: Int = 0
    const val LicenseInvalid: Int = 1
    const val Modified: Int = 2
    const val Tampered: Int = 3
}

object PackageStatus {
    const val OK: Int = 0
    const val LicenseIssue: Int = 1
    const val Modified: Int = 2
    const val Tampered: Int = 4
    const val Disabled: Int = 8
}

object PackageStubPreference {
    const val Full: Int = 0
    const val Stub: Int = 1
}

object PackageTypes {
    const val None: Int = 0
    const val Main: Int = 1
    const val Framework: Int = 2
    const val Resource: Int = 4
    const val Bundle: Int = 8
    const val Xap: Int = 16
    const val Optional: Int = 32
    const val All: Int = -1
}

private fun abiIPackageUserInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUserInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageUserInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val userSecurityId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageUserInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val installState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPackageUserInformation_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6383423u, 0xfa09u, 0x4cbcu, 0x905515ca275e2e7euL)
    }
}

private fun abiIPackageVolume_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageVolume_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageVolume_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPackageVolume_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIPackageVolume_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPackageVolume_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageVolume_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageVolume_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPackageVolume_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageVolume_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPackageVolume_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIPackageVolume_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIPackageVolume_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPackageVolume2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageVolume2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UInt64: CValue<GUID> get() = guidOf(0x2a70d630u, 0x767u, 0x5f0au, 0xa1c2deb08126e26euL)

private fun abiIPackageVolume2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageVolume(ptr: COpaquePointer) : Inspectable(ptr) {
    val isOffline: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageVolume_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSystemVolume: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageVolume_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val mountPoint: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageStorePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportsHardLinks: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageVolume_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun findPackages(): windows.management.deployment.IVector_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_12(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackages(packageName: String, packagePublisher: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(packageName)
        val h1 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_13(ptr, h0, h1, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackages(packageFamilyName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_14(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesWithPackageTypes(packageTypes: UInt): windows.management.deployment.IVector_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_15(ptr, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesWithPackageTypes(packageTypes: UInt, packageName: String, packagePublisher: String): windows.management.deployment.IVector_Package? = memScoped {
        val h1 = hstringOf(packageName)
        val h2 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_16(ptr, packageTypes, h1, h2, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesWithPackageTypes(packageTypes: UInt, packageFamilyName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h1 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_17(ptr, packageTypes, h1, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackage(packageFullName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(packageFullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_18(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_19(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String, packageName: String, packagePublisher: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageName)
        val h2 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_20(ptr, h0, h1, h2, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUser(userSecurityId: String, packageFamilyName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_21(ptr, h0, h1, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageTypes: UInt): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_22(ptr, h0, packageTypes, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageTypes: UInt, packageName: String, packagePublisher: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h2 = hstringOf(packageName)
        val h3 = hstringOf(packagePublisher)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_23(ptr, h0, packageTypes, h2, h3, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackagesForUserWithPackageTypes(userSecurityId: String, packageTypes: UInt, packageFamilyName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h2 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_24(ptr, h0, packageTypes, h2, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    fun findPackageForUser(userSecurityId: String, packageFullName: String): windows.management.deployment.IVector_Package? = memScoped {
        val h0 = hstringOf(userSecurityId)
        val h1 = hstringOf(packageFullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageVolume_25(ptr, h0, h1, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Package(it) }
    }
    val isFullTrustPackageSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageVolume2_6(query(this@PackageVolume.ptr, guidOf(0x46abcf2eu, 0x9dd4u, 0x47a2u, 0xab8cc6408349bcd8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isAppxInstallSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageVolume2_7(query(this@PackageVolume.ptr, guidOf(0x46abcf2eu, 0x9dd4u, 0x47a2u, 0xab8cc6408349bcd8uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getAvailableSpaceAsync(): ULong {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageVolume2_8(query(this@PackageVolume.ptr, guidOf(0x46abcf2eu, 0x9dd4u, 0x47a2u, 0xab8cc6408349bcd8uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee8aeb02u, 0xfb00u, 0x51fau, 0x8f5732583ea241f9uL)) { op ->
            memScoped {
                val out = alloc<ULongVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf2672c3u, 0x1a40u, 0x4450u, 0x97392ace2e898853uL)
    }
}

private fun abiIRegisterPackageOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisterPackageOptions_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisterPackageOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RegisterPackageOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.RegisterPackageOptions"))
    val dependencyPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRegisterPackageOptions_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    var appDataVolume: windows.management.deployment.PackageVolume?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRegisterPackageOptions_7(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_8(ptr, value?.ptr))
        }
    val optionalPackageFamilyNames: windows.management.deployment.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRegisterPackageOptions_9(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_String(it) }
    }
    var externalLocationUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRegisterPackageOptions_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_11(ptr, value?.ptr))
        }
    var developerMode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceTargetAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceUpdateFromAnyVersion: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var installAllResources: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var stageInPlace: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowUnsigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var deferRegistrationWhenPackagesAreInUse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRegisterPackageOptions_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRegisterPackageOptions_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    val expectedDigests: windows.management.deployment.IMap_Uri_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRegisterPackageOptions2_6(query(this@RegisterPackageOptions.ptr, guidOf(0x3dfa9743u, 0x86ffu, 0x4a11u, 0xbc93434eb6be3a0buL)), out.ptr))
        out.value?.let { windows.management.deployment.IMap_Uri_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x677112a7u, 0x50d4u, 0x496cu, 0x84150602b4c6d3bfuL)
    }
}

object RemovalOptions {
    const val None: Int = 0
    const val PreserveApplicationData: Int = 4096
    const val PreserveRoamableApplicationData: Int = 128
    const val DeferRemovalWhenPackagesAreInUse: Int = 8192
    const val RemoveForAllUsers: Int = 524288
}

private fun abiIRemovePackageOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemovePackageOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemovePackageOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemovePackageOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemovePackageOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemovePackageOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemovePackageOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemovePackageOptions2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class RemovePackageOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.RemovePackageOptions"))
    var preserveApplicationData: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemovePackageOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemovePackageOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var preserveRoamableApplicationData: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemovePackageOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemovePackageOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var removeForAllUsers: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemovePackageOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemovePackageOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var deferRemovalWhenPackagesAreInUse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemovePackageOptions2_6(query(this@RemovePackageOptions.ptr, guidOf(0x3fcc61e5u, 0x22c5u, 0x423bu, 0xb4b4cf10bb50830cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemovePackageOptions2_7(query(this@RemovePackageOptions.ptr, guidOf(0x3fcc61e5u, 0x22c5u, 0x423bu, 0xb4b4cf10bb50830cuL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13cf01f3u, 0xc450u, 0x4f7cu, 0xa5a35e3c631b7462uL)
    }
}

private fun abiISharedPackageContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISharedPackageContainer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SharedPackageContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainer_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getMembers(): windows.management.deployment.IVector_SharedPackageContainerMember? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainer_8(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_SharedPackageContainerMember(it) }
    }
    fun removePackageFamily(packageFamilyName: String, options: windows.management.deployment.UpdateSharedPackageContainerOptions?): windows.management.deployment.UpdateSharedPackageContainerResult? = memScoped {
        val h0 = hstringOf(packageFamilyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainer_9(ptr, h0, options?.ptr, out.ptr))
        out.value?.let { windows.management.deployment.UpdateSharedPackageContainerResult(it) }
    }
    fun resetData(): windows.management.deployment.UpdateSharedPackageContainerResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainer_10(ptr, out.ptr))
        out.value?.let { windows.management.deployment.UpdateSharedPackageContainerResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x177f1aa9u, 0x151eu, 0x5ef7u, 0xb1d92fba0b4b0d17uL)
    }
}

object SharedPackageContainerCreationCollisionOptions {
    const val FailIfExists: Int = 0
    const val MergeWithExisting: Int = 1
    const val ReplaceExisting: Int = 2
}

private fun abiISharedPackageContainerManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISharedPackageContainerManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISharedPackageContainerManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_SharedPackageContainer: CValue<GUID> get() = guidOf(0x42135abfu, 0x1929u, 0x5d3bu, 0xa972e822f516aebcuL)

val IID_IVectorView_SharedPackageContainer: CValue<GUID> get() = guidOf(0xfbd55a40u, 0x1e67u, 0x5761u, 0x95421a3e7cb4b7d9uL)

class IVectorView_SharedPackageContainer(ptr: COpaquePointer) : ComVector<windows.management.deployment.SharedPackageContainer?>(ptr) {
    override operator fun get(index: UInt): windows.management.deployment.SharedPackageContainer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11089(ptr, index, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11090(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbd55a40u, 0x1e67u, 0x5761u, 0x95421a3e7cb4b7d9uL)
    }
}

class IVector_SharedPackageContainer(ptr: COpaquePointer) : ComVector<windows.management.deployment.SharedPackageContainer?>(ptr) {
    override operator fun get(index: UInt): windows.management.deployment.SharedPackageContainer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11087(ptr, index, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11088(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.deployment.IVectorView_SharedPackageContainer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11091(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVectorView_SharedPackageContainer(it) }
    }
    operator fun set(index: UInt, value0: windows.management.deployment.SharedPackageContainer?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11092(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.management.deployment.SharedPackageContainer?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11093(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11094(ptr, index))
        Unit
    }
    fun append(value0: windows.management.deployment.SharedPackageContainer?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11095(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11096(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11097(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42135abfu, 0x1929u, 0x5d3bu, 0xa972e822f516aebcuL)
    }
}

private fun abiISharedPackageContainerManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainerManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISharedPackageContainerManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainerManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISharedPackageContainerManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SharedPackageContainerManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createContainer(name: String, options: windows.management.deployment.CreateSharedPackageContainerOptions?): windows.management.deployment.CreateSharedPackageContainerResult? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerManager_6(ptr, h0, options?.ptr, out.ptr))
        out.value?.let { windows.management.deployment.CreateSharedPackageContainerResult(it) }
    }
    fun deleteContainer(id: String, options: windows.management.deployment.DeleteSharedPackageContainerOptions?): windows.management.deployment.DeleteSharedPackageContainerResult? = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerManager_7(ptr, h0, options?.ptr, out.ptr))
        out.value?.let { windows.management.deployment.DeleteSharedPackageContainerResult(it) }
    }
    fun getContainer(id: String): windows.management.deployment.SharedPackageContainer? = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerManager_8(ptr, h0, out.ptr))
        out.value?.let { windows.management.deployment.SharedPackageContainer(it) }
    }
    fun findContainers(): windows.management.deployment.IVector_SharedPackageContainer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerManager_9(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_SharedPackageContainer(it) }
    }
    fun findContainers(options: windows.management.deployment.FindSharedPackageContainerOptions?): windows.management.deployment.IVector_SharedPackageContainer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerManager_10(ptr, options?.ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_SharedPackageContainer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe353068u, 0x1ef7u, 0x5ac8u, 0xab3f0b9f612f0274uL)
        fun getDefault(): windows.management.deployment.SharedPackageContainerManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISharedPackageContainerManagerStatics_6(factory("Windows.Management.Deployment.SharedPackageContainerManager", guidOf(0x2ef56348u, 0x838au, 0x5f55u, 0xa89e1198a2c627e6uL)), out.ptr))
            out.value?.let { windows.management.deployment.SharedPackageContainerManager(it) }
        }
    
        fun getForUser(userSid: String): windows.management.deployment.SharedPackageContainerManager? = memScoped {
            val h0 = hstringOf(userSid)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISharedPackageContainerManagerStatics_7(factory("Windows.Management.Deployment.SharedPackageContainerManager", guidOf(0x2ef56348u, 0x838au, 0x5f55u, 0xa89e1198a2c627e6uL)), h0, out.ptr))
            out.value?.let { windows.management.deployment.SharedPackageContainerManager(it) }
        }
    
        fun getForProvisioning(): windows.management.deployment.SharedPackageContainerManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISharedPackageContainerManagerStatics_8(factory("Windows.Management.Deployment.SharedPackageContainerManager", guidOf(0x2ef56348u, 0x838au, 0x5f55u, 0xa89e1198a2c627e6uL)), out.ptr))
            out.value?.let { windows.management.deployment.SharedPackageContainerManager(it) }
        }
    
    }
}

private fun abiISharedPackageContainerMember_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedPackageContainerMemberFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SharedPackageContainerMember(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(packageFamilyName: String) : this(newSharedPackageContainerMember0(packageFamilyName))
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISharedPackageContainerMember_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe0d0438u, 0x43c9u, 0x5426u, 0xb89cf79bf85ddff4uL)
    }
}

private fun newSharedPackageContainerMember0(packageFamilyName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(packageFamilyName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISharedPackageContainerMemberFactory_6(factory("Windows.Management.Deployment.SharedPackageContainerMember", guidOf(0x49b0ceebu, 0x498fu, 0x5a62u, 0xb738b3ca0d436704uL)), h0, out.ptr))
    out.value!!
}

object SharedPackageContainerOperationStatus {
    const val Success: Int = 0
    const val BlockedByPolicy: Int = 1
    const val AlreadyExists: Int = 2
    const val PackageFamilyExistsInAnotherContainer: Int = 3
    const val NotFound: Int = 4
    const val UnknownFailure: Int = 5
}

private fun abiIStagePackageOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStagePackageOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStagePackageOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStagePackageOptions3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class StagePackageOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.StagePackageOptions"))
    val dependencyPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_6(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    var targetVolume: windows.management.deployment.PackageVolume?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_7(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_8(ptr, value?.ptr))
        }
    val optionalPackageFamilyNames: windows.management.deployment.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_9(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_String(it) }
    }
    val optionalPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_10(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    val relatedPackageUris: windows.management.deployment.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_11(ptr, out.ptr))
        out.value?.let { windows.management.deployment.IVector_Uri(it) }
    }
    var externalLocationUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_13(ptr, value?.ptr))
        }
    var stubPackageOption: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStagePackageOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_15(ptr, value))
        }
    var developerMode: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var forceUpdateFromAnyVersion: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var installAllResources: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var requiredContentGroupOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    var stageInPlace: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowUnsigned: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStagePackageOptions_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    val expectedDigests: windows.management.deployment.IMap_Uri_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStagePackageOptions2_6(query(this@StagePackageOptions.ptr, guidOf(0x990c4cccu, 0x6226u, 0x4192u, 0xba9279875fce0d9cuL)), out.ptr))
        out.value?.let { windows.management.deployment.IMap_Uri_String(it) }
    }
    var packageOperationPriority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStagePackageOptions3_6(query(this@StagePackageOptions.ptr, guidOf(0xce392e55u, 0x1743u, 0x4945u, 0xad439e5add4be96duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStagePackageOptions3_7(query(this@StagePackageOptions.ptr, guidOf(0xce392e55u, 0x1743u, 0x4945u, 0xad439e5add4be96duL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb110c9cu, 0xb95du, 0x4c56u, 0xbd366d656800d06buL)
    }
}

object StubPackageOption {
    const val Default: Int = 0
    const val InstallFull: Int = 1
    const val InstallStub: Int = 2
    const val UsePreference: Int = 3
}

private fun abiIUpdateSharedPackageContainerOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSharedPackageContainerOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateSharedPackageContainerOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSharedPackageContainerOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class UpdateSharedPackageContainerOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Deployment.UpdateSharedPackageContainerOptions"))
    var forceAppShutdown: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateSharedPackageContainerOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUpdateSharedPackageContainerOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var requirePackagesPresent: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateSharedPackageContainerOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUpdateSharedPackageContainerOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80672e83u, 0x7194u, 0x59f9u, 0xb5b9daa5375f130auL)
    }
}

private fun abiIUpdateSharedPackageContainerResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSharedPackageContainerResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UpdateSharedPackageContainerResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateSharedPackageContainerResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUpdateSharedPackageContainerResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa407df7u, 0xc72du, 0x5458u, 0xaea34645b6a8ee99uL)
    }
}

