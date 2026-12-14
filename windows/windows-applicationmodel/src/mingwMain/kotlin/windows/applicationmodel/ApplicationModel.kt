@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel

import kotlinx.cinterop.*
import windows.runtime.*

object AddResourcePackageOptions {
    const val None: Int = 0
    const val ForceTargetAppShutdown: Int = 1
    const val ApplyUpdateIfAvailable: Int = 2
}

private fun abiIAppDisplayInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDisplayInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDisplayInfo_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class AppDisplayInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDisplayInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDisplayInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getLogo(size: windows.foundation.Size): windows.storage.streams.RandomAccessStreamReference? = memScoped {
        val s0 = allocArray<LongVar>(1)
        size.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDisplayInfo_8(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1aeb1103u, 0xe4d4u, 0x41aau, 0xa4f6c4a276e79eacuL)
    }
}

object AppExecutionContext {
    const val Unknown: Int = 0
    const val Host: Int = 1
    const val Guest: Int = 2
}

private fun abiIAppInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfo3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class AppInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayInfo: windows.applicationmodel.AppDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInfo_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppDisplayInfo(it) }
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInfo2_6(query(this@AppInfo.ptr, guidOf(0xbe4b1f5au, 0x2098u, 0x431bu, 0xbd25b30878748d47uL)), out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val executionContext: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInfo3_6(query(this@AppInfo.ptr, guidOf(0x9a78e46u, 0x93a4u, 0x46deu, 0x93970843b57115eauL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf7f59b3u, 0x6a09u, 0x4de8u, 0xa6c05792d56880d1uL)
        val current: windows.applicationmodel.AppInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInfoStatics_6(factory("Windows.ApplicationModel.AppInfo", guidOf(0xcf1f782au, 0xe48bu, 0x4f0cu, 0x9b0b79c3f8957dd7uL)), out.ptr))
            out.value?.let { windows.applicationmodel.AppInfo(it) }
        }
    
        fun getFromAppUserModelId(appUserModelId: String): windows.applicationmodel.AppInfo? = memScoped {
            val h0 = hstringOf(appUserModelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInfoStatics_7(factory("Windows.ApplicationModel.AppInfo", guidOf(0xcf1f782au, 0xe48bu, 0x4f0cu, 0x9b0b79c3f8957dd7uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.AppInfo(it) }
        }
    
        fun getFromAppUserModelIdForUser(user: windows.system.User?, appUserModelId: String): windows.applicationmodel.AppInfo? = memScoped {
            val h1 = hstringOf(appUserModelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInfoStatics_8(factory("Windows.ApplicationModel.AppInfo", guidOf(0xcf1f782au, 0xe48bu, 0x4f0cu, 0x9b0b79c3f8957dd7uL)), user?.ptr, h1, out.ptr))
            out.value?.let { windows.applicationmodel.AppInfo(it) }
        }
    
    }
}

private fun abiIAppInstallerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class PackageVersion(val major: UShort, val minor: UShort, val build: UShort, val revision: UShort) {
    fun write(memory: COpaquePointer) {
        fieldAt<UShortVar>(memory, 0L).value = major
        fieldAt<UShortVar>(memory, 2L).value = minor
        fieldAt<UShortVar>(memory, 4L).value = build
        fieldAt<UShortVar>(memory, 6L).value = revision
    }

    companion object {
        fun read(memory: COpaquePointer): PackageVersion = PackageVersion(fieldAt<UShortVar>(memory, 0L).value, fieldAt<UShortVar>(memory, 2L).value, fieldAt<UShortVar>(memory, 4L).value, fieldAt<UShortVar>(memory, 6L).value)
    }
}

private fun abiIAppInstallerInfo2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_353(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_353(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppInstallerInfo2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

private fun abiIVectorView_1_6_355(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_356(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiIAppInstallerInfo2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallerInfo2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallerInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val onLaunch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_6(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val hoursBetweenUpdateChecks: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppInstallerInfo2_7(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value
    }
    val showPrompt: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_8(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val updateBlocksActivation: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_9(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val automaticBackgroundTask: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_10(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val forceUpdateFromAnyVersion: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_11(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val isAutoRepairEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallerInfo2_12(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value.toInt() != 0
    }
    val version: windows.applicationmodel.PackageVersion get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppInstallerInfo2_13(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out))
        windows.applicationmodel.PackageVersion.read(out)
    }
    val lastChecked: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppInstallerInfo2_14(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out))
        windows.foundation.DateTime.read(out)
    }
    val pausedUntil: windows.applicationmodel.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo2_15(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value?.let { windows.applicationmodel.IReference_DateTime(it) }
    }
    val updateUris: windows.applicationmodel.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo2_16(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Uri(it) }
    }
    val repairUris: windows.applicationmodel.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo2_17(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Uri(it) }
    }
    val dependencyPackageUris: windows.applicationmodel.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo2_18(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Uri(it) }
    }
    val optionalPackageUris: windows.applicationmodel.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallerInfo2_19(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Uri(it) }
    }
    val policySource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallerInfo2_20(query(this@AppInstallerInfo.ptr, guidOf(0xd20f1388u, 0x8256u, 0x597cu, 0x8511c84ec50d5e2buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29ab2ac0u, 0xd4f6u, 0x42a3u, 0xadcdd6583c659508uL)
    }
}

object AppInstallerPolicySource {
    const val Default: Int = 0
    const val System: Int = 1
}

private fun abiIAppInstance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstance_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppInstanceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstanceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstanceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstanceStatics_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IVector_AppInstance: CValue<GUID> get() = guidOf(0x7ff85c5eu, 0x7752u, 0x5ef0u, 0xbf29020648c199e4uL)

private fun abiIVector_1_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppInstance: CValue<GUID> get() = guidOf(0xd1864e26u, 0xb62bu, 0x5085u, 0x8e9360cbb6eb20d1uL)

class IVectorView_AppInstance(ptr: COpaquePointer) : ComVector<windows.applicationmodel.AppInstance?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.AppInstance? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.AppInstance(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1864e26u, 0xb62bu, 0x5085u, 0x8e9360cbb6eb20d1uL)
    }
}

private fun abiIVector_1_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AppInstance(ptr: COpaquePointer) : ComVector<windows.applicationmodel.AppInstance?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.AppInstance? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.AppInstance(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.IVectorView_AppInstance? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_AppInstance(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.AppInstance?): Unit = memScoped {
        checkHresult(abiIVector_1_10(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.AppInstance?): Unit = memScoped {
        checkHresult(abiIVector_1_11(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.AppInstance?): Unit = memScoped {
        checkHresult(abiIVector_1_13(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ff85c5eu, 0x7752u, 0x5ef0u, 0xbf29020648c199e4uL)
    }
}

private fun abiIAppInstanceStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstance(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstance_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isCurrentInstance: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstance_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun redirectActivationTo(): Unit = memScoped {
        checkHresult(abiIAppInstance_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x675f2b47u, 0xf25fu, 0x4532u, 0x9fd63633e0634d01uL)
        val recommendedInstance: windows.applicationmodel.AppInstance? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstanceStatics_6(factory("Windows.ApplicationModel.AppInstance", guidOf(0x9d11e77fu, 0x9ea6u, 0x47afu, 0xa6ec46784c5ba254uL)), out.ptr))
            out.value?.let { windows.applicationmodel.AppInstance(it) }
        }
    
        fun getActivatedEventArgs(): windows.applicationmodel.activation.IActivatedEventArgs? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstanceStatics_7(factory("Windows.ApplicationModel.AppInstance", guidOf(0x9d11e77fu, 0x9ea6u, 0x47afu, 0xa6ec46784c5ba254uL)), out.ptr))
            out.value?.let { windows.applicationmodel.activation.IActivatedEventArgs(it) }
        }
    
        fun findOrRegisterInstanceForKey(key: String): windows.applicationmodel.AppInstance? = memScoped {
            val h0 = hstringOf(key)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstanceStatics_8(factory("Windows.ApplicationModel.AppInstance", guidOf(0x9d11e77fu, 0x9ea6u, 0x47afu, 0xa6ec46784c5ba254uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.AppInstance(it) }
        }
    
        fun unregister(): Unit = memScoped {
            checkHresult(abiIAppInstanceStatics_9(factory("Windows.ApplicationModel.AppInstance", guidOf(0x9d11e77fu, 0x9ea6u, 0x47afu, 0xa6ec46784c5ba254uL))))
            Unit
        }
    
        fun getInstances(): windows.applicationmodel.IVector_AppInstance? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstanceStatics_10(factory("Windows.ApplicationModel.AppInstance", guidOf(0x9d11e77fu, 0x9ea6u, 0x47afu, 0xa6ec46784c5ba254uL)), out.ptr))
            out.value?.let { windows.applicationmodel.IVector_AppInstance(it) }
        }
    
    }
}

private fun abiIDesignModeStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDesignModeStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DesignMode(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val designModeEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDesignModeStatics_6(factory("Windows.ApplicationModel.DesignMode", guidOf(0x2c3893ccu, 0xf81au, 0x4e7au, 0xb85776a80887e185uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val designMode2Enabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDesignModeStatics2_6(factory("Windows.ApplicationModel.DesignMode", guidOf(0x80cf8137u, 0xb064u, 0x4858u, 0xbec83eba22357535uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIEnteredBackgroundEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EnteredBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnteredBackgroundEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf722dcc2u, 0x9827u, 0x403du, 0xaaedecca9ac17398uL)
    }
}

private fun abiIFindRelatedPackagesOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindRelatedPackagesOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFindRelatedPackagesOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindRelatedPackagesOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFindRelatedPackagesOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindRelatedPackagesOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFindRelatedPackagesOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindRelatedPackagesOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFindRelatedPackagesOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindRelatedPackagesOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFindRelatedPackagesOptionsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class FindRelatedPackagesOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(Relationship: Int) : this(newFindRelatedPackagesOptions0(Relationship))
    var relationship: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFindRelatedPackagesOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIFindRelatedPackagesOptions_7(ptr, value))
        }
    var includeFrameworks: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFindRelatedPackagesOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFindRelatedPackagesOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var includeHostRuntimes: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFindRelatedPackagesOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFindRelatedPackagesOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var includeOptionals: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFindRelatedPackagesOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFindRelatedPackagesOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var includeResources: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFindRelatedPackagesOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFindRelatedPackagesOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41dd7eeau, 0xb335u, 0x521fu, 0xb96c5ea07f5b7329uL)
    }
}

private fun newFindRelatedPackagesOptions0(Relationship: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFindRelatedPackagesOptionsFactory_6(factory("Windows.ApplicationModel.FindRelatedPackagesOptions", guidOf(0xd7d17254u, 0xa4fdu, 0x55c4u, 0x98cff2710b7d8be2uL)), Relationship, out.ptr))
    out.value!!
}

object FullTrustLaunchResult {
    const val Success: Int = 0
    const val AccessDenied: Int = 1
    const val FileNotFound: Int = 2
    const val Unknown: Int = 3
}

private fun abiIFullTrustProcessLaunchResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFullTrustProcessLaunchResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FullTrustProcessLaunchResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val launchResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFullTrustProcessLaunchResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFullTrustProcessLaunchResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8917d888u, 0xedfbu, 0x515fu, 0x8e225ebceb69dfd9uL)
    }
}

private fun abiIFullTrustProcessLauncherStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFullTrustProcessLauncherStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFullTrustProcessLauncherStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFullTrustProcessLauncherStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_FullTrustProcessLaunchResult: CValue<GUID> get() = guidOf(0xe37e376eu, 0x965eu, 0x5fffu, 0xa66f18309b981ea5uL)

private fun abiIFullTrustProcessLauncherStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFullTrustProcessLauncherStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class FullTrustProcessLauncher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun launchFullTrustProcessForCurrentAppAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics_6(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0xd784837fu, 0x1100u, 0x3c6bu, 0xa455f6262cc331b6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun launchFullTrustProcessForCurrentAppAsync(parameterGroupId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(parameterGroupId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics_7(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0xd784837fu, 0x1100u, 0x3c6bu, 0xa455f6262cc331b6uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun launchFullTrustProcessForAppAsync(fullTrustPackageRelativeAppId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(fullTrustPackageRelativeAppId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics_8(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0xd784837fu, 0x1100u, 0x3c6bu, 0xa455f6262cc331b6uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun launchFullTrustProcessForAppAsync(fullTrustPackageRelativeAppId: String, parameterGroupId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(fullTrustPackageRelativeAppId)
                val h1 = hstringOf(parameterGroupId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics_9(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0xd784837fu, 0x1100u, 0x3c6bu, 0xa455f6262cc331b6uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun launchFullTrustProcessForCurrentAppWithArgumentsAsync(commandLine: String): windows.applicationmodel.FullTrustProcessLaunchResult? {
            val operation = memScoped {
                val h0 = hstringOf(commandLine)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics2_6(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0x8b8ed72fu, 0xb65cu, 0x56cfu, 0xa1a72bf77cbc6ea8uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc938b875u, 0xac86u, 0x5946u, 0xa7e0f2a147601adauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.FullTrustProcessLaunchResult(it) }
                }
            }
        }
    
        suspend fun launchFullTrustProcessForAppWithArgumentsAsync(fullTrustPackageRelativeAppId: String, commandLine: String): windows.applicationmodel.FullTrustProcessLaunchResult? {
            val operation = memScoped {
                val h0 = hstringOf(fullTrustPackageRelativeAppId)
                val h1 = hstringOf(commandLine)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFullTrustProcessLauncherStatics2_7(factory("Windows.ApplicationModel.FullTrustProcessLauncher", guidOf(0x8b8ed72fu, 0xb65cu, 0x56cfu, 0xa1a72bf77cbc6ea8uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc938b875u, 0xac86u, 0x5946u, 0xa7e0f2a147601adauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.FullTrustProcessLaunchResult(it) }
                }
            }
        }
    
    }
}

class IEnteredBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnteredBackgroundEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf722dcc2u, 0x9827u, 0x403du, 0xaaedecca9ac17398uL)
    }
}

private fun abiILeavingBackgroundEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILeavingBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILeavingBackgroundEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39c6ec9au, 0xae6eu, 0x46f9u, 0xa07acfc23f88733euL)
    }
}

private fun abiIPackageCatalogStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IPackageCatalogStatics2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun openForPackage(`package`: windows.applicationmodel.Package?): windows.applicationmodel.PackageCatalog? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageCatalogStatics2_6(ptr, `package`?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.PackageCatalog(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c11c159u, 0x9a28u, 0x598cu, 0xb18555e1899b2be4uL)
    }
}

private fun abiISuspendingDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ISuspendingDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISuspendingDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59140509u, 0x8bc9u, 0x4eb4u, 0xb636dabdc4f46f66uL)
    }
}

private fun abiISuspendingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISuspendingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val suspendingOperation: windows.applicationmodel.SuspendingOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96061c05u, 0x2dbau, 0x4d08u, 0xb0bd2b30a131c6aauL)
    }
}

private fun abiISuspendingOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISuspendingOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISuspendingOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.SuspendingDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISuspendingOperation_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9da4ca41u, 0x20e1u, 0x4e9bu, 0x9f65a9f435340c3auL)
    }
}

class LeavingBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILeavingBackgroundEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39c6ec9au, 0xae6eu, 0x46f9u, 0xa07acfc23f88733euL)
    }
}

private fun abiILimitedAccessFeatureRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILimitedAccessFeatureRequestResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILimitedAccessFeatureRequestResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LimitedAccessFeatureRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val featureId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILimitedAccessFeatureRequestResult_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILimitedAccessFeatureRequestResult_7(ptr, out.ptr))
        out.value
    }
    val estimatedRemovalDate: windows.applicationmodel.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILimitedAccessFeatureRequestResult_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IReference_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45156a6u, 0x1e24u, 0x5dddu, 0xabb46188aba4d5bfuL)
    }
}

object LimitedAccessFeatureStatus {
    const val Unavailable: Int = 0
    const val Available: Int = 1
    const val AvailableWithoutToken: Int = 2
    const val Unknown: Int = 3
}

private fun abiILimitedAccessFeaturesStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class LimitedAccessFeatures(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun tryUnlockFeature(featureId: String, token: String, attestation: String): windows.applicationmodel.LimitedAccessFeatureRequestResult? = memScoped {
            val h0 = hstringOf(featureId)
            val h1 = hstringOf(token)
            val h2 = hstringOf(attestation)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILimitedAccessFeaturesStatics_6(factory("Windows.ApplicationModel.LimitedAccessFeatures", guidOf(0x8be612d4u, 0x302bu, 0x5fbfu, 0xa6321a99e43e8925uL)), h0, h1, h2, out.ptr))
            out.value?.let { windows.applicationmodel.LimitedAccessFeatureRequestResult(it) }
        }
    
    }
}

private fun abiIPackage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Package: CValue<GUID> get() = guidOf(0x263c4d4u, 0x195cu, 0x5dc5u, 0xa7ca6806ceca420buL)

class IVectorView_Package(ptr: COpaquePointer) : ComVector<windows.applicationmodel.Package?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x263c4d4u, 0x195cu, 0x5dc5u, 0xa7ca6806ceca420buL)
    }
}

private fun abiIPackage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_AppListEntry: CValue<GUID> get() = guidOf(0xd3bcf8a0u, 0x3538u, 0x5daeu, 0x98d71f2ab88c3f01uL)

private fun abiIPackage3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppListEntry(ptr: COpaquePointer) : ComVector<windows.applicationmodel.core.AppListEntry?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.core.AppListEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.core.AppListEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x920c8b92u, 0xd5efu, 0x5899u, 0x87762ad97aca6e1duL)
    }
}

private fun abiIPackageWithMetadata_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageWithMetadata_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageWithMetadata_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPackage4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVector_PackageContentGroup: CValue<GUID> get() = guidOf(0x929e3c29u, 0xbf29u, 0x5594u, 0xbc6367db43a539eauL)

private fun abiIPackage5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PackageContentGroup: CValue<GUID> get() = guidOf(0xdeae10f1u, 0x546u, 0x5e61u, 0xbd3fe05da30078acuL)

class IVectorView_PackageContentGroup(ptr: COpaquePointer) : ComVector<windows.applicationmodel.PackageContentGroup?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.PackageContentGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.PackageContentGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdeae10f1u, 0x546u, 0x5e61u, 0xbd3fe05da30078acuL)
    }
}

class IVector_PackageContentGroup(ptr: COpaquePointer) : ComVector<windows.applicationmodel.PackageContentGroup?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.PackageContentGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.PackageContentGroup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.IVectorView_PackageContentGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_PackageContentGroup(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.PackageContentGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_10(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.PackageContentGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_11(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.PackageContentGroup?): Unit = memScoped {
        checkHresult(abiIVector_1_13(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29adc699u, 0x5848u, 0x5a98u, 0xa51623feb0fa2c4buL)
    }
}

val IID_IAsyncOperation_PackageContentGroup: CValue<GUID> get() = guidOf(0xbbd292e3u, 0xdb9fu, 0x5802u, 0xa48840f156332c04uL)

private fun abiIPackage5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_433(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_434(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_435(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_433(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_434(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_435(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_436(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_436(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPackage5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackage5_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPackage5_10(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPackage6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PackageUpdateAvailabilityResult: CValue<GUID> get() = guidOf(0x10bd015u, 0x43efu, 0x576cu, 0xbe1ebc38c5b6b66buL)

private fun abiIPackage6_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_15(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_AppListEntry: CValue<GUID> get() = guidOf(0x920c8b92u, 0xd5efu, 0x5899u, 0x87762ad97aca6e1duL)

private fun abiIPackage8_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackage8_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Package: CValue<GUID> get() = guidOf(0xd1bb509eu, 0x6989u, 0x5c69u, 0xb1ffd1702fe8aca3uL)

class IVector_Package(ptr: COpaquePointer) : ComVector<windows.applicationmodel.Package?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.IVectorView_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Package(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_10(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_11(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.Package?): Unit = memScoped {
        checkHresult(abiIVector_1_13(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1bb509eu, 0x6989u, 0x5c69u, 0xb1ffd1702fe8aca3uL)
    }
}

private fun abiIPackage9_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackage9_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Package(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.applicationmodel.PackageId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.PackageId(it) }
    }
    val installedLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val isFramework: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val dependencies: windows.applicationmodel.IVectorView_Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Package(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage2_6(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        takeHstring(out.value)
    }
    val publisherDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage2_7(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage2_8(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        takeHstring(out.value)
    }
    val logo: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage2_9(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val isResourcePackage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage2_10(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isBundle: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage2_11(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDevelopmentMode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage2_12(query(this@Package.ptr, guidOf(0xa6612fb6u, 0x7688u, 0x4aceu, 0x95fb359538e7aa01uL)), out.ptr))
        out.value.toInt() != 0
    }
    val status: windows.applicationmodel.PackageStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage3_6(query(this@Package.ptr, guidOf(0x5f738b61u, 0xf86au, 0x4917u, 0x93d1f1ee9d3b35d9uL)), out.ptr))
        out.value?.let { windows.applicationmodel.PackageStatus(it) }
    }
    val installedDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackage3_7(query(this@Package.ptr, guidOf(0x5f738b61u, 0xf86au, 0x4917u, 0x93d1f1ee9d3b35d9uL)), out))
        windows.foundation.DateTime.read(out)
    }
    suspend fun getAppListEntriesAsync(): windows.applicationmodel.IVectorView_AppListEntry? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage3_8(query(this@Package.ptr, guidOf(0x5f738b61u, 0xf86au, 0x4917u, 0x93d1f1ee9d3b35d9uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c74372u, 0x9452u, 0x57ceu, 0x9270762009fbfe4duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.IVectorView_AppListEntry(it) }
            }
        }
    }
    val installDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageWithMetadata_6(query(this@Package.ptr, guidOf(0x95949780u, 0x1de9u, 0x40f2u, 0xb4520de9f1910012uL)), out))
        windows.foundation.DateTime.read(out)
    }
    fun getThumbnailToken(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageWithMetadata_7(query(this@Package.ptr, guidOf(0x95949780u, 0x1de9u, 0x40f2u, 0xb4520de9f1910012uL)), out.ptr))
        takeHstring(out.value)
    }
    fun launch(parameters: String): Unit = memScoped {
        val h0 = hstringOf(parameters)
        checkHresult(abiIPackageWithMetadata_8(query(this@Package.ptr, guidOf(0x95949780u, 0x1de9u, 0x40f2u, 0xb4520de9f1910012uL)), h0))
        Unit
    }
    val signatureKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPackage4_6(query(this@Package.ptr, guidOf(0x65aed1aeu, 0xb95bu, 0x450cu, 0x882b6255187f397euL)), out.ptr))
        out.value
    }
    val isOptional: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage4_7(query(this@Package.ptr, guidOf(0x65aed1aeu, 0xb95bu, 0x450cu, 0x882b6255187f397euL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun verifyContentIntegrityAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage4_8(query(this@Package.ptr, guidOf(0x65aed1aeu, 0xb95bu, 0x450cu, 0x882b6255187f397euL)), out.ptr))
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
    suspend fun getContentGroupsAsync(): windows.applicationmodel.IVector_PackageContentGroup? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage5_6(query(this@Package.ptr, guidOf(0xe842dd4u, 0xd9acu, 0x45edu, 0x9a1e74ce056b2635uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x52465bf3u, 0x3ca6u, 0x5681u, 0xa7b491847757b5fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.IVector_PackageContentGroup(it) }
            }
        }
    }
    suspend fun getContentGroupAsync(name: String): windows.applicationmodel.PackageContentGroup? {
        val operation = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage5_7(query(this@Package.ptr, guidOf(0xe842dd4u, 0xd9acu, 0x45edu, 0x9a1e74ce056b2635uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2253dc38u, 0x9a1au, 0x5364u, 0x9a3b03a7da615499uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageContentGroup(it) }
            }
        }
    }
    suspend fun stageContentGroupsAsync(names: Inspectable?): windows.applicationmodel.IVector_PackageContentGroup? {
        val operation = memScoped {
            val q0 = names?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage5_8(query(this@Package.ptr, guidOf(0xe842dd4u, 0xd9acu, 0x45edu, 0x9a1e74ce056b2635uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x52465bf3u, 0x3ca6u, 0x5681u, 0xa7b491847757b5fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.IVector_PackageContentGroup(it) }
            }
        }
    }
    suspend fun stageContentGroupsAsync(names: Inspectable?, moveToHeadOfQueue: Boolean): windows.applicationmodel.IVector_PackageContentGroup? {
        val operation = memScoped {
            val q0 = names?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage5_9(query(this@Package.ptr, guidOf(0xe842dd4u, 0xd9acu, 0x45edu, 0x9a1e74ce056b2635uL)), q0, (if (moveToHeadOfQueue) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x52465bf3u, 0x3ca6u, 0x5681u, 0xa7b491847757b5fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.IVector_PackageContentGroup(it) }
            }
        }
    }
    suspend fun setInUseAsync(inUse: Boolean): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage5_10(query(this@Package.ptr, guidOf(0xe842dd4u, 0xd9acu, 0x45edu, 0x9a1e74ce056b2635uL)), (if (inUse) 1 else 0).toUByte(), out.ptr))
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
    fun getAppInstallerInfo(): windows.applicationmodel.AppInstallerInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage6_6(query(this@Package.ptr, guidOf(0x8b1ad942u, 0x12d7u, 0x4754u, 0xae4e638cbc0e3a2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.AppInstallerInfo(it) }
    }
    suspend fun checkUpdateAvailabilityAsync(): windows.applicationmodel.PackageUpdateAvailabilityResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackage6_7(query(this@Package.ptr, guidOf(0x8b1ad942u, 0x12d7u, 0x4754u, 0xae4e638cbc0e3a2euL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4020c034u, 0xc762u, 0x5152u, 0xbeeff03471e885b9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageUpdateAvailabilityResult(it) }
            }
        }
    }
    val mutableLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage7_6(query(this@Package.ptr, guidOf(0x86ff8d31u, 0xa2e4u, 0x45e0u, 0x9732283a6d88fde1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val effectiveLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage7_7(query(this@Package.ptr, guidOf(0x86ff8d31u, 0xa2e4u, 0x45e0u, 0x9732283a6d88fde1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val effectiveExternalLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_6(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val machineExternalLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_7(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val userExternalLocation: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_8(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val installedPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_9(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    val mutablePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_10(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    val effectivePath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_11(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    val effectiveExternalPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_12(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    val machineExternalPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_13(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    val userExternalPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_14(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        takeHstring(out.value)
    }
    fun getLogoAsRandomAccessStreamReference(size: windows.foundation.Size): windows.storage.streams.RandomAccessStreamReference? = memScoped {
        val s0 = allocArray<LongVar>(1)
        size.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_15(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), byValue(s0, 8L), out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
    fun getAppListEntries(): windows.applicationmodel.IVectorView_AppListEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage8_16(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_AppListEntry(it) }
    }
    val isStub: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackage8_17(query(this@Package.ptr, guidOf(0x2c584f7bu, 0xce2au, 0x4be6u, 0xa09377cfbb2a7ea1uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun findRelatedPackages(options: windows.applicationmodel.FindRelatedPackagesOptions?): windows.applicationmodel.IVector_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage9_6(query(this@Package.ptr, guidOf(0xd5ab224fu, 0xd7e1u, 0x49ecu, 0x90ce720cdbd02e9cuL)), options?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVector_Package(it) }
    }
    val sourceUriSchemeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackage9_7(query(this@Package.ptr, guidOf(0xd5ab224fu, 0xd7e1u, 0x49ecu, 0x90ce720cdbd02e9cuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x163c792fu, 0xbd75u, 0x413cu, 0xbf23b1fe7b95d825uL)
        val current: windows.applicationmodel.Package? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageStatics_6(factory("Windows.ApplicationModel.Package", guidOf(0x4e534bdfu, 0x2960u, 0x4878u, 0x97a49624deb72f2duL)), out.ptr))
            out.value?.let { windows.applicationmodel.Package(it) }
        }
    
    }
}

val IID_IAsyncOperation_PackageCatalogAddOptionalPackageResult: CValue<GUID> get() = guidOf(0x59b2497fu, 0x86ebu, 0x542fu, 0xbea61be53e93e13duL)

private fun abiIPackageCatalog2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PackageCatalogRemoveOptionalPackagesResult: CValue<GUID> get() = guidOf(0xcfc179aau, 0xfb98u, 0x54efu, 0x8ea864499347b7f7uL)

private fun abiIPackageCatalog3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_PackageCatalogAddResourcePackageResult_PackageInstallProgress: CValue<GUID> get() = guidOf(0xb147e038u, 0xcc1fu, 0x567fu, 0xb1f164d5d4003309uL)

private fun abiIPackageCatalog4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

val IID_IIterable_Package: CValue<GUID> get() = guidOf(0x69ad6aa7u, 0xc49u, 0x5f27u, 0xa5ebef4d59467b6duL)

val IID_IIterator_Package: CValue<GUID> get() = guidOf(0x217f069u, 0x25cu, 0x5ee6u, 0xa87fe782e3b623aeuL)

class IIterator_Package(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.Package?>(ptr) {
    override val current: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_433(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_434(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_435(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217f069u, 0x25cu, 0x5ee6u, 0xa87fe782e3b623aeuL)
    }
}

class IIterable_Package(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.Package?>(ptr) {
    override fun first(): windows.applicationmodel.IIterator_Package? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_436(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IIterator_Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69ad6aa7u, 0xc49u, 0x5f27u, 0xa5ebef4d59467b6duL)
    }
}

val IID_IAsyncOperation_PackageCatalogRemoveResourcePackagesResult: CValue<GUID> get() = guidOf(0x342ee07cu, 0x8d6eu, 0x53a4u, 0xb746c5b74bb61f6duL)

private fun abiIPackageCatalog4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPackageCatalogStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageCatalog(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPackageStaging(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageStagingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x1726f52du, 0x2b8cu, 0x524au, 0x98c6f2cf0893c0f2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageStagingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageInstalling(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageInstallingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xa8a900c6u, 0xda0bu, 0x5bccu, 0xa71abe0b9265d87auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageInstallingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUpdating(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc23e15f6u, 0xc618u, 0x522au, 0x82ab4fab36665ce5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageUninstalling(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageUninstallingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xbd636cf1u, 0x541fu, 0x53eau, 0x8efce1604a395b1auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageUninstallingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageStatusChanged(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xb32d7d63u, 0xcd0eu, 0x5c2eu, 0xa251fb8d290824e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPackageContentGroupStaging(handler: (windows.applicationmodel.PackageCatalog?, windows.applicationmodel.PackageContentGroupStagingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PackageCatalog.ptr, guidOf(0x96a60c36u, 0x8ff7u, 0x4344u, 0xb6bfee64c2207ed2uL)), 6, 7, delegate2(guidOf(0xdf206861u, 0x9d30u, 0x5739u, 0x88b297e0717cc5f0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.PackageCatalog(it) }
            val p1 = lent(a1) { windows.applicationmodel.PackageContentGroupStagingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun addOptionalPackageAsync(optionalPackageFamilyName: String): windows.applicationmodel.PackageCatalogAddOptionalPackageResult? {
        val operation = memScoped {
            val h0 = hstringOf(optionalPackageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalog2_8(query(this@PackageCatalog.ptr, guidOf(0x96a60c36u, 0x8ff7u, 0x4344u, 0xb6bfee64c2207ed2uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6c5f9b5du, 0x3c24u, 0x5087u, 0xae156ab4942c4639uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageCatalogAddOptionalPackageResult(it) }
            }
        }
    }
    suspend fun removeOptionalPackagesAsync(optionalPackageFamilyNames: Inspectable?): windows.applicationmodel.PackageCatalogRemoveOptionalPackagesResult? {
        val operation = memScoped {
            val q0 = optionalPackageFamilyNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalog3_6(query(this@PackageCatalog.ptr, guidOf(0x96dd5c88u, 0x8837u, 0x43f9u, 0x9015033434ba14f3uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf168612cu, 0x6882u, 0x5c8cu, 0xa4647ea25e269876uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageCatalogRemoveOptionalPackagesResult(it) }
            }
        }
    }
    suspend fun addResourcePackageAsync(resourcePackageFamilyName: String, resourceID: String, options: UInt): windows.applicationmodel.PackageCatalogAddResourcePackageResult? {
        val operation = memScoped {
            val h0 = hstringOf(resourcePackageFamilyName)
            val h1 = hstringOf(resourceID)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalog4_6(query(this@PackageCatalog.ptr, guidOf(0xc37c399bu, 0x44ccu, 0x4b7bu, 0x8baf796c04ead3b9uL)), h0, h1, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x76fd3482u, 0x764cu, 0x5806u, 0x8758035aefb6a548uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageCatalogAddResourcePackageResult(it) }
            }
        }
    }
    suspend fun removeResourcePackagesAsync(resourcePackages: Inspectable?): windows.applicationmodel.PackageCatalogRemoveResourcePackagesResult? {
        val operation = memScoped {
            val q0 = resourcePackages?.let { query(it.ptr, guidOf(0x69ad6aa7u, 0xc49u, 0x5f27u, 0xa5ebef4d59467b6duL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalog4_7(query(this@PackageCatalog.ptr, guidOf(0xc37c399bu, 0x44ccu, 0x4b7bu, 0x8baf796c04ead3b9uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x142b78d7u, 0x5cc3u, 0x5b40u, 0xa58d43a582ca83eauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.PackageCatalogRemoveResourcePackagesResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x230a3751u, 0x9de3u, 0x4445u, 0xbe7491fb325abefeuL)
        fun openForCurrentPackage(): windows.applicationmodel.PackageCatalog? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalogStatics_6(factory("Windows.ApplicationModel.PackageCatalog", guidOf(0xa18c9696u, 0xe65bu, 0x4634u, 0xba215e63eb7244a7uL)), out.ptr))
            out.value?.let { windows.applicationmodel.PackageCatalog(it) }
        }
    
        fun openForCurrentUser(): windows.applicationmodel.PackageCatalog? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalogStatics_7(factory("Windows.ApplicationModel.PackageCatalog", guidOf(0xa18c9696u, 0xe65bu, 0x4634u, 0xba215e63eb7244a7uL)), out.ptr))
            out.value?.let { windows.applicationmodel.PackageCatalog(it) }
        }
    
        fun openForPackage(`package`: windows.applicationmodel.Package?): windows.applicationmodel.PackageCatalog? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageCatalogStatics2_6(factory("Windows.ApplicationModel.PackageCatalog", guidOf(0x4c11c159u, 0x9a28u, 0x598cu, 0xb18555e1899b2be4uL)), `package`?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.PackageCatalog(it) }
        }
    
    }
}

private fun abiIPackageCatalogAddOptionalPackageResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogAddOptionalPackageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageCatalogAddOptionalPackageResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageCatalogAddOptionalPackageResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageCatalogAddOptionalPackageResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bf10cd4u, 0xb4dfu, 0x47b3u, 0xa963e2fa832f7dd3uL)
    }
}

private fun abiIPackageCatalogAddResourcePackageResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogAddResourcePackageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogAddResourcePackageResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageCatalogAddResourcePackageResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageCatalogAddResourcePackageResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageCatalogAddResourcePackageResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageCatalogAddResourcePackageResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9636ce0du, 0x3e17u, 0x493fu, 0xaa08ccec6fdef699uL)
    }
}

private fun abiIPackageCatalogRemoveOptionalPackagesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogRemoveOptionalPackagesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageCatalogRemoveOptionalPackagesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val packagesRemoved: windows.applicationmodel.IVectorView_Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageCatalogRemoveOptionalPackagesResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Package(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageCatalogRemoveOptionalPackagesResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29d2f97bu, 0xd974u, 0x4e64u, 0x935922cadfd79828uL)
    }
}

private fun abiIPackageCatalogRemoveResourcePackagesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageCatalogRemoveResourcePackagesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageCatalogRemoveResourcePackagesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val packagesRemoved: windows.applicationmodel.IVectorView_Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageCatalogRemoveResourcePackagesResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.IVectorView_Package(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageCatalogRemoveResourcePackagesResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae719709u, 0x1a52u, 0x4321u, 0x87b3e5a1a17981a7uL)
    }
}

private fun abiIPackageContentGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageContentGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageContentGroup_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageContentGroup_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPackageContentGroup_8(ptr, out.ptr))
        out.value
    }
    val isRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageContentGroup_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f62695du, 0x120au, 0x4798u, 0xb5e15800dda8f2e1uL)
        val requiredGroupName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPackageContentGroupStatics_6(factory("Windows.ApplicationModel.PackageContentGroup", guidOf(0x70ee7619u, 0x5f12u, 0x4b92u, 0xb9ea6ccada13bc75uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPackageContentGroupStagingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStagingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStagingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStagingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStagingEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageContentGroupStagingEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageContentGroupStagingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageContentGroupStagingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPackageContentGroupStagingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageContentGroupStagingEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageContentGroupStagingEventArgs_10(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val contentGroupName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageContentGroupStagingEventArgs_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isContentGroupRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageContentGroupStagingEventArgs_12(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d7bc27eu, 0x6f27u, 0x446cu, 0x986ed4733d4d9113uL)
    }
}

object PackageContentGroupState {
    const val NotStaged: Int = 0
    const val Queued: Int = 1
    const val Staging: Int = 2
    const val Staged: Int = 3
}

private fun abiIPackageId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageId_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageIdWithMetadata_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageIdWithMetadata_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageId(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: windows.applicationmodel.PackageVersion get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageId_7(ptr, out))
        windows.applicationmodel.PackageVersion.read(out)
    }
    val architecture: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPackageId_8(ptr, out.ptr))
        out.value
    }
    val resourceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publisher: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publisherId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fullName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val familyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageId_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageIdWithMetadata_6(query(this@PackageId.ptr, guidOf(0x40577a7cu, 0xc9eu, 0x443du, 0x9074855f5ce0a08duL)), out.ptr))
        takeHstring(out.value)
    }
    val author: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageIdWithMetadata_7(query(this@PackageId.ptr, guidOf(0x40577a7cu, 0xc9eu, 0x443du, 0x9074855f5ce0a08duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1adb665eu, 0x37c7u, 0x4790u, 0x9980dd7ae74e8bb2uL)
    }
}

data class PackageInstallProgress(val percentComplete: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = percentComplete
    }

    companion object {
        fun read(memory: COpaquePointer): PackageInstallProgress = PackageInstallProgress(fieldAt<UIntVar>(memory, 0L).value)
    }
}

private fun abiIPackageInstallingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageInstallingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageInstallingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageInstallingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageInstallingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageInstallingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPackageInstallingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageInstallingEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageInstallingEventArgs_10(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97741eb7u, 0xab7au, 0x401au, 0x8b61eb0e7faff237uL)
    }
}

object PackageRelationship {
    const val Dependencies: Int = 0
    const val Dependents: Int = 1
    const val All: Int = 2
}

object PackageSignatureKind {
    const val None: Int = 0
    const val Developer: Int = 1
    const val Enterprise: Int = 2
    const val Store: Int = 3
    const val System: Int = 4
}

private fun abiIPackageStagingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStagingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStagingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStagingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageStagingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageStagingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPackageStagingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStagingEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageStagingEventArgs_10(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1041682du, 0x54e2u, 0x4f51u, 0xb8289ef7046c210fuL)
    }
}

private fun abiIPackageStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageStatus2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    fun verifyIsOK(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val notAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val packageOffline: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val dataOffline: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val disabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val needsRemediation: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val licenseIssue: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val modified: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val tampered: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val dependencyIssue: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val servicing: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val deploymentInProgress: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPartiallyStaged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageStatus2_6(query(this@PackageStatus.ptr, guidOf(0xf428fa93u, 0x7c56u, 0x4862u, 0xacfaabaedcc0694duL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fe74f71u, 0xa365u, 0x4c09u, 0xa02d046d525ea1dauL)
    }
}

private fun abiIPackageStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageStatusChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x437d714du, 0xbd80u, 0x4a70u, 0xbc50f6e796509575uL)
    }
}

private fun abiIPackageUninstallingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUninstallingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUninstallingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUninstallingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageUninstallingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageUninstallingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPackageUninstallingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageUninstallingEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageUninstallingEventArgs_10(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4443aa52u, 0xab22u, 0x44cdu, 0x82bb4ec9b827367auL)
    }
}

object PackageUpdateAvailability {
    const val Unknown: Int = 0
    const val NoUpdates: Int = 1
    const val Available: Int = 2
    const val Required: Int = 3
    const val Error: Int = 4
}

private fun abiIPackageUpdateAvailabilityResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUpdateAvailabilityResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageUpdateAvailabilityResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val availability: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPackageUpdateAvailabilityResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageUpdateAvailabilityResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x114e5009u, 0x199au, 0x48a1u, 0xa079313c45634a71uL)
    }
}

private fun abiIPackageUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUpdatingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUpdatingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUpdatingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPackageUpdatingEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PackageUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourcePackage: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageUpdatingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val targetPackage: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPackageUpdatingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPackageUpdatingEventArgs_9(ptr, out.ptr))
        out.value
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPackageUpdatingEventArgs_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPackageUpdatingEventArgs_11(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd7b4228u, 0xfd74u, 0x443eu, 0xb11423e677b0e86fuL)
    }
}

val IID_IAsyncOperation_StartupTaskState: CValue<GUID> get() = guidOf(0x5239a934u, 0x80e2u, 0x518fu, 0xb8191f316f379a3fuL)

private fun abiIStartupTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupTask_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStartupTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartupTask_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_StartupTask: CValue<GUID> get() = guidOf(0x16543165u, 0x5b65u, 0x5683u, 0x8a02c385659158bduL)

private fun abiIStartupTaskStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StartupTask(ptr: COpaquePointer) : ComVector<windows.applicationmodel.StartupTask?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.StartupTask? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_355(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.StartupTask(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_356(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea3b1b7au, 0x5071u, 0x5986u, 0x88fc912dbbf845fbuL)
    }
}

val IID_IAsyncOperation_StartupTask: CValue<GUID> get() = guidOf(0xcbec7a4eu, 0xa046u, 0x5330u, 0x873d0fce228792fauL)

private fun abiIStartupTaskStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StartupTask(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestEnableAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartupTask_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x70a0bf67u, 0x19e8u, 0x5a86u, 0xa32e3c9863825a04uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun disable(): Unit = memScoped {
        checkHresult(abiIStartupTask_7(ptr))
        Unit
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStartupTask_8(ptr, out.ptr))
        out.value
    }
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupTask_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75c23c8u, 0xb5f2u, 0x4f6cu, 0x88dd36cb1d599d17uL)
        suspend fun getForCurrentPackageAsync(): windows.applicationmodel.IVectorView_StartupTask? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStartupTaskStatics_6(factory("Windows.ApplicationModel.StartupTask", guidOf(0xee5b60bdu, 0xa148u, 0x41a7u, 0xb26ee8b88a1e62f8uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x15d40795u, 0x41f9u, 0x50d7u, 0xa39e5390981af651uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.IVectorView_StartupTask(it) }
                }
            }
        }
    
        suspend fun getAsync(taskId: String): windows.applicationmodel.StartupTask? {
            val operation = memScoped {
                val h0 = hstringOf(taskId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStartupTaskStatics_7(factory("Windows.ApplicationModel.StartupTask", guidOf(0xee5b60bdu, 0xa148u, 0x41a7u, 0xb26ee8b88a1e62f8uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x741f7697u, 0x2452u, 0x5c80u, 0x83c63b6f822b904cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.StartupTask(it) }
                }
            }
        }
    
    }
}

object StartupTaskState {
    const val Disabled: Int = 0
    const val DisabledByUser: Int = 1
    const val Enabled: Int = 2
    const val DisabledByPolicy: Int = 3
    const val EnabledByPolicy: Int = 4
}

class SuspendingDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISuspendingDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59140509u, 0x8bc9u, 0x4eb4u, 0xb636dabdc4f46f66uL)
    }
}

class SuspendingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val suspendingOperation: windows.applicationmodel.SuspendingOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96061c05u, 0x2dbau, 0x4d08u, 0xb0bd2b30a131c6aauL)
    }
}

class SuspendingOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.SuspendingDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISuspendingOperation_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9da4ca41u, 0x20e1u, 0x4e9bu, 0x9f65a9f435340c3auL)
    }
}

