@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.update

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPreviewBuildsManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPreviewBuildsManager_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPreviewBuildsManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPreviewBuildsManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPreviewBuildsManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPreviewBuildsManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PreviewBuildsManager(ptr: COpaquePointer) : Inspectable(ptr) {
    var arePreviewBuildsAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPreviewBuildsManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPreviewBuildsManager_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getCurrentState(): windows.management.update.PreviewBuildsState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPreviewBuildsManager_8(ptr, out.ptr))
        out.value?.let { windows.management.update.PreviewBuildsState(it) }
    }
    suspend fun syncAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPreviewBuildsManager_9(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xfa07dd61u, 0x7e4fu, 0x59f7u, 0x7c9fdef9051c5f62uL)
        fun getDefault(): windows.management.update.PreviewBuildsManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPreviewBuildsManagerStatics_6(factory("Windows.Management.Update.PreviewBuildsManager", guidOf(0x3e422887u, 0xb112u, 0x5a70u, 0x7da197d78d32aa29uL)), out.ptr))
            out.value?.let { windows.management.update.PreviewBuildsManager(it) }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPreviewBuildsManagerStatics_7(factory("Windows.Management.Update.PreviewBuildsManager", guidOf(0x3e422887u, 0xb112u, 0x5a70u, 0x7da197d78d32aa29uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIPreviewBuildsState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PreviewBuildsState(ptr: COpaquePointer) : Inspectable(ptr) {
    val properties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPreviewBuildsState_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2f2903eu, 0xb223u, 0x5f63u, 0x75463e8eac070a2euL)
    }
}

private fun abiIWindowsSoftwareUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsSoftwareUpdate_20(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWindowsSoftwareUpdate_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowsSoftwareUpdateActionType: CValue<GUID> get() = guidOf(0xa58d8c71u, 0x4c3fu, 0x5288u, 0xa2eb7ef1aa326b71uL)

private fun abiIVectorView_1_6_11474(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11475(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WindowsSoftwareUpdateActionType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa58d8c71u, 0x4c3fu, 0x5288u, 0xa2eb7ef1aa326b71uL)
    }
}

private fun abiIWindowsSoftwareUpdate_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_WindowsSoftwareUpdateRestartReason: CValue<GUID> get() = guidOf(0x10a8f99du, 0x91a9u, 0x54fcu, 0x87571af2de2d62b5uL)

private fun abiIReference_1_6_11479(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_WindowsSoftwareUpdateRestartReason(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_11479(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10a8f99du, 0x91a9u, 0x54fcu, 0x87571af2de2d62b5uL)
    }
}

private fun abiIWindowsSoftwareUpdate_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_11484(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_11485(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_11486(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_11484(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_11485(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_11486(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIWindowsSoftwareUpdate_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdate_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsSoftwareUpdateFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: ULong, a7: ULong, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), a6.toLong(), a7.toLong(), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13), address(a14))

class WindowsSoftwareUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(providerId: String, installationType: Int, updateId: String, title: String, description: String, moreInfoUrl: windows.foundation.Uri?, downloadSizeInBytes: ULong, installSizeInBytes: ULong, updateIdentity: windows.management.update.WindowsSoftwareUpdateIdentity?, sourceVersion: windows.management.update.WindowsSoftwareUpdateVersion?, targetVersion: windows.management.update.WindowsSoftwareUpdateVersion?, appPackageInfo: windows.management.update.WindowsSoftwareUpdateAppPackageInfo?, executionInfo: windows.management.update.WindowsSoftwareUpdateExecutionInfo?, optionalInfo: windows.management.update.WindowsSoftwareUpdateOptionalInfo?) : this(newWindowsSoftwareUpdate0(providerId, installationType, updateId, title, description, moreInfoUrl, downloadSizeInBytes, installSizeInBytes, updateIdentity, sourceVersion, targetVersion, appPackageInfo, executionInfo, optionalInfo))
    val installationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdate_6(ptr, out.ptr))
        out.value
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val moreInfoUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val isSeeker: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdate_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val updateCategory: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdate_13(ptr, out.ptr))
        out.value
    }
    val updateIdentity: windows.management.update.WindowsSoftwareUpdateIdentity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_14(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateIdentity(it) }
    }
    val downloadSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdate_15(ptr, out.ptr))
        out.value
    }
    val installSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdate_16(ptr, out.ptr))
        out.value
    }
    val sourceVersion: windows.management.update.WindowsSoftwareUpdateVersion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_17(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateVersion(it) }
    }
    val targetVersion: windows.management.update.WindowsSoftwareUpdateVersion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_18(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateVersion(it) }
    }
    fun approve(approvalInfo: windows.management.update.WindowsSoftwareUpdateApprovalInfo?): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_19(ptr, approvalInfo?.ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    fun approveCurrentAction(approve: Boolean): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_20(ptr, (if (approve) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    val currentAction: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_21(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionResultInfo: windows.management.update.WindowsSoftwareUpdateActionResultInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_22(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionResultInfo(it) }
    }
    val approvalInfo: windows.management.update.WindowsSoftwareUpdateApprovalInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_23(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateApprovalInfo(it) }
    }
    val approvedActions: windows.management.update.IVectorView_WindowsSoftwareUpdateActionType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_24(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsSoftwareUpdateActionType(it) }
    }
    val attentionRequiredInfo: windows.management.update.WindowsUpdateAttentionRequiredInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_25(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateAttentionRequiredInfo(it) }
    }
    val actionProgress: windows.management.update.WindowsSoftwareUpdateActionProgress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_26(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionProgress(it) }
    }
    val restartReason: windows.management.update.IReference_WindowsSoftwareUpdateRestartReason? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_27(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_WindowsSoftwareUpdateRestartReason(it) }
    }
    val appPackageInfo: windows.management.update.WindowsSoftwareUpdateAppPackageInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_28(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateAppPackageInfo(it) }
    }
    val executionInfo: windows.management.update.WindowsSoftwareUpdateExecutionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_29(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateExecutionInfo(it) }
    }
    val optionalInfo: windows.management.update.WindowsSoftwareUpdateOptionalInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_30(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateOptionalInfo(it) }
    }
    val properties: windows.management.update.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_31(ptr, out.ptr))
        out.value?.let { windows.management.update.IMapView_String_Object(it) }
    }
    fun getPropertyValue(name: String): Inspectable? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdate_32(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bcd30beu, 0xa5eu, 0x540fu, 0x9bd8b8b665980b8buL)
    }
}

private fun newWindowsSoftwareUpdate0(providerId: String, installationType: Int, updateId: String, title: String, description: String, moreInfoUrl: windows.foundation.Uri?, downloadSizeInBytes: ULong, installSizeInBytes: ULong, updateIdentity: windows.management.update.WindowsSoftwareUpdateIdentity?, sourceVersion: windows.management.update.WindowsSoftwareUpdateVersion?, targetVersion: windows.management.update.WindowsSoftwareUpdateVersion?, appPackageInfo: windows.management.update.WindowsSoftwareUpdateAppPackageInfo?, executionInfo: windows.management.update.WindowsSoftwareUpdateExecutionInfo?, optionalInfo: windows.management.update.WindowsSoftwareUpdateOptionalInfo?): COpaquePointer = memScoped {
    val h0 = hstringOf(providerId)
    val h2 = hstringOf(updateId)
    val h3 = hstringOf(title)
    val h4 = hstringOf(description)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdate", guidOf(0x2a6e4e2du, 0x3627u, 0x5943u, 0xb0adbf0b06ceae4cuL)), h0, installationType, h2, h3, h4, moreInfoUrl?.ptr, downloadSizeInBytes, installSizeInBytes, updateIdentity?.ptr, sourceVersion?.ptr, targetVersion?.ptr, appPackageInfo?.ptr, executionInfo?.ptr, optionalInfo?.ptr, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateActionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class WindowsSoftwareUpdateActionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(fileName: String, fileArguments: String, actionType: Int) : this(newWindowsSoftwareUpdateActionInfo0(fileName, fileArguments, actionType))
    val fileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fileArguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionInfo_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6723b5u, 0xf704u, 0x5362u, 0xb600d18808f3973euL)
    }
}

private fun newWindowsSoftwareUpdateActionInfo0(fileName: String, fileArguments: String, actionType: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(fileName)
    val h1 = hstringOf(fileArguments)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateActionInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateActionInfo", guidOf(0x5e83b58eu, 0xd982u, 0x5d93u, 0xa7cbbf6c9b6ee5a6uL)), h0, h1, actionType, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateActionProgress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionProgress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionProgress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsSoftwareUpdateActionProgress(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionProgress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currentProgress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionProgress_7(ptr, out.ptr))
        out.value
    }
    val totalProgress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionProgress_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17dc15fdu, 0x75f2u, 0x522bu, 0xb555359da8de5581uL)
    }
}

object WindowsSoftwareUpdateActionResult {
    const val Succeeded: Int = 0
    const val Continue: Int = 1
    const val Failed: Int = 2
    const val Canceled: Int = 3
    const val Removed: Int = 4
}

private fun abiIWindowsSoftwareUpdateActionResultInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionResultInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionResultInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionResultInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateActionResultInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsSoftwareUpdateActionResultInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsSoftwareUpdateActionResultInfo_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionResultInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val resultCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionResultInfo_8(ptr, out.ptr))
        out.value
    }
    val extendedError: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionResultInfo_9(ptr, out.ptr))
        out.value
    }
    val action: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateActionResultInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcf26fbau, 0x98c8u, 0x51cbu, 0x8b7e1eedc3d82a69uL)
    }
}

object WindowsSoftwareUpdateActionType {
    const val Download: Int = 0
    const val Install: Int = 1
    const val Deploy: Int = 2
    const val Reboot: Int = 3
    const val AppRestart: Int = 4
}

private fun abiIWindowsSoftwareUpdateAppPackageInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateAppPackageInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateAppPackageInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateAppPackageInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

class WindowsSoftwareUpdateAppPackageInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(packageFamilyName: String, packageArchitecture: Int, installUri: windows.foundation.Uri?) : this(newWindowsSoftwareUpdateAppPackageInfo0(packageFamilyName, packageArchitecture, installUri))
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateAppPackageInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageArchitecture: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateAppPackageInfo_7(ptr, out.ptr))
        out.value
    }
    val installUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateAppPackageInfo_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5bd59f4u, 0xe624u, 0x5552u, 0x82f9267a4574a203uL)
    }
}

private fun newWindowsSoftwareUpdateAppPackageInfo0(packageFamilyName: String, packageArchitecture: Int, installUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(packageFamilyName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateAppPackageInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateAppPackageInfo", guidOf(0xa8bda639u, 0xa4f6u, 0x5a4au, 0x8a5426c1c508cd0fuL)), h0, packageArchitecture, installUri?.ptr, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateApprovalInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateApprovalInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateApprovalInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateApprovalInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateApprovalInfoFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: UByte, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

class WindowsSoftwareUpdateApprovalInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(userInitiated: Boolean, appClosure: Boolean, meteredNetwork: Boolean, seeker: Boolean) : this(newWindowsSoftwareUpdateApprovalInfo0(userInitiated, appClosure, meteredNetwork, seeker))
    val userInitiated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateApprovalInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val appClosure: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateApprovalInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val meteredNetwork: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateApprovalInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val seeker: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateApprovalInfo_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x691e6b9eu, 0x80afu, 0x5882u, 0x940425437ecb791buL)
    }
}

private fun newWindowsSoftwareUpdateApprovalInfo0(userInitiated: Boolean, appClosure: Boolean, meteredNetwork: Boolean, seeker: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateApprovalInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateApprovalInfo", guidOf(0xab291c7cu, 0xd29fu, 0x5ac5u, 0xb4470bfcabdc2cc3uL)), (if (userInitiated) 1 else 0).toUByte(), (if (appClosure) 1 else 0).toUByte(), (if (meteredNetwork) 1 else 0).toUByte(), (if (seeker) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

object WindowsSoftwareUpdateArchitecture {
    const val Neutral: Int = 0
    const val X86: Int = 1
    const val X64: Int = 2
    const val Arm: Int = 3
    const val Arm64: Int = 4
}

object WindowsSoftwareUpdateCategory {
    const val Other: Int = 0
    const val Application: Int = 1
    const val Driver: Int = 2
    const val Firmware: Int = 3
    const val Definition: Int = 4
    const val Feature: Int = 5
    const val Quality: Int = 6
    const val AIComponent: Int = 7
}

private fun abiIWindowsSoftwareUpdateExecutionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateExecutionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateExecutionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateExecutionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateExecutionInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWindowsSoftwareUpdateExecutionInfoFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WindowsSoftwareUpdateExecutionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(downloadInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, installInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, actions: windows.management.update.WindowsSoftwareUpdateOptionalActionInfo?) : this(newWindowsSoftwareUpdateExecutionInfo0(downloadInfo, installInfo, actions))
    constructor(deployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, actions: windows.management.update.WindowsSoftwareUpdateOptionalActionInfo?) : this(newWindowsSoftwareUpdateExecutionInfo1(deployInfo, actions))
    val downloadInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateExecutionInfo_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }
    val installInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateExecutionInfo_7(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }
    val deployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateExecutionInfo_8(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }
    val optionalActionInfo: windows.management.update.WindowsSoftwareUpdateOptionalActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateExecutionInfo_9(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateOptionalActionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91aea19u, 0x9128u, 0x5f24u, 0xafc1a62252df55c0uL)
    }
}

private fun newWindowsSoftwareUpdateExecutionInfo0(downloadInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, installInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, actions: windows.management.update.WindowsSoftwareUpdateOptionalActionInfo?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateExecutionInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateExecutionInfo", guidOf(0x88596f7eu, 0xb9efu, 0x5583u, 0x813594d62ed66ed4uL)), downloadInfo?.ptr, installInfo?.ptr, actions?.ptr, out.ptr))
    out.value!!
}

private fun newWindowsSoftwareUpdateExecutionInfo1(deployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, actions: windows.management.update.WindowsSoftwareUpdateOptionalActionInfo?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateExecutionInfoFactory_7(factory("Windows.Management.Update.WindowsSoftwareUpdateExecutionInfo", guidOf(0x88596f7eu, 0xb9efu, 0x5583u, 0x813594d62ed66ed4uL)), deployInfo?.ptr, actions?.ptr, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateIdentity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateIdentity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateIdentityFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class WindowsSoftwareUpdateIdentity(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(type: Int, identity: String) : this(newWindowsSoftwareUpdateIdentity0(type, identity))
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateIdentity_6(ptr, out.ptr))
        out.value
    }
    val identity: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateIdentity_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6040c757u, 0x5447u, 0x5c1fu, 0x8b258976bce12786uL)
    }
}

private fun newWindowsSoftwareUpdateIdentity0(type: Int, identity: String): COpaquePointer = memScoped {
    val h1 = hstringOf(identity)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateIdentityFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateIdentity", guidOf(0xc84999fcu, 0x8ce6u, 0x5711u, 0xb88cd5b926e2e5dbuL)), type, h1, out.ptr))
    out.value!!
}

object WindowsSoftwareUpdateIdentityType {
    const val ProductCode: Int = 0
    const val PackageFamilyName: Int = 1
}

object WindowsSoftwareUpdateInstallationType {
    const val WindowsUpdate: Int = 0
    const val AppPackage: Int = 1
    const val Executable: Int = 2
    const val Powershell: Int = 3
}

private fun abiIWindowsSoftwareUpdateLocalizationInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateLocalizationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateLocalizationInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateLocalizationInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateLocalizationInfoFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

class WindowsSoftwareUpdateLocalizationInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageId: UInt, title: String, description: String, moreInfoUrl: windows.foundation.Uri?) : this(newWindowsSoftwareUpdateLocalizationInfo0(languageId, title, description, moreInfoUrl))
    val languageId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateLocalizationInfo_6(ptr, out.ptr))
        out.value
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateLocalizationInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateLocalizationInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val moreInfoUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateLocalizationInfo_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadc2de4bu, 0x5966u, 0x5f9fu, 0xae0700d4a285d933uL)
    }
}

private fun newWindowsSoftwareUpdateLocalizationInfo0(languageId: UInt, title: String, description: String, moreInfoUrl: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h1 = hstringOf(title)
    val h2 = hstringOf(description)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateLocalizationInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateLocalizationInfo", guidOf(0x76979b24u, 0xf5bdu, 0x5c8cu, 0xbdb7a46187374affuL)), languageId, h1, h2, moreInfoUrl?.ptr, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateOptionalActionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateOptionalActionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateOptionalActionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateOptionalActionInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class WindowsSoftwareUpdateOptionalActionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(closeAndDeployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, closeAndInstallInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, closeAndRestartInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?) : this(newWindowsSoftwareUpdateOptionalActionInfo0(closeAndDeployInfo, closeAndInstallInfo, closeAndRestartInfo))
    val closeAndDeployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalActionInfo_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }
    val closeAndInstallInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalActionInfo_7(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }
    val closeAndRestartInfo: windows.management.update.WindowsSoftwareUpdateActionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalActionInfo_8(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateActionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ac035d0u, 0xe50eu, 0x5ccbu, 0xbfd8a303562891d2uL)
    }
}

private fun newWindowsSoftwareUpdateOptionalActionInfo0(closeAndDeployInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, closeAndInstallInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?, closeAndRestartInfo: windows.management.update.WindowsSoftwareUpdateActionInfo?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateOptionalActionInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateOptionalActionInfo", guidOf(0x88d2fcc1u, 0x4791u, 0x51b6u, 0xb988966ef93a180buL)), closeAndDeployInfo?.ptr, closeAndInstallInfo?.ptr, closeAndRestartInfo?.ptr, out.ptr))
    out.value!!
}

val IID_IVectorView_WindowsSoftwareUpdateLocalizationInfo: CValue<GUID> get() = guidOf(0x3145957du, 0x539fu, 0x5f3du, 0x8d5dbc8a95fc9037uL)

class IVectorView_WindowsSoftwareUpdateLocalizationInfo(ptr: COpaquePointer) : ComVector<windows.management.update.WindowsSoftwareUpdateLocalizationInfo?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.WindowsSoftwareUpdateLocalizationInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateLocalizationInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3145957du, 0x539fu, 0x5f3du, 0x8d5dbc8a95fc9037uL)
    }
}

private fun abiIWindowsSoftwareUpdateOptionalInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_11479(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIWindowsSoftwareUpdateOptionalInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateOptionalInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_WindowsSoftwareUpdateCategory: CValue<GUID> get() = guidOf(0x1d3605e0u, 0x713du, 0x531au, 0xb950b2a540b8b52cuL)

class IReference_WindowsSoftwareUpdateCategory(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_11479(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d3605e0u, 0x713du, 0x531au, 0xb950b2a540b8b52cuL)
    }
}

private fun abiIWindowsSoftwareUpdateOptionalInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_WindowsSoftwareUpdateLocalizationInfo: CValue<GUID> get() = guidOf(0x4e478bf8u, 0x753fu, 0x5845u, 0xb744717055593c23uL)

val IID_IIterator_WindowsSoftwareUpdateLocalizationInfo: CValue<GUID> get() = guidOf(0x6a80b1bau, 0xf6e3u, 0x5762u, 0x8efcc7744d9516a6uL)

private fun abiIIterator_1_6_11533(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_11534(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_11535(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_WindowsSoftwareUpdateLocalizationInfo(ptr: COpaquePointer) : ComIterator<windows.management.update.WindowsSoftwareUpdateLocalizationInfo?>(ptr) {
    override val current: windows.management.update.WindowsSoftwareUpdateLocalizationInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11533(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateLocalizationInfo(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11534(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11535(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a80b1bau, 0xf6e3u, 0x5762u, 0x8efcc7744d9516a6uL)
    }
}

private fun abiIIterable_1_6_11536(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_WindowsSoftwareUpdateLocalizationInfo(ptr: COpaquePointer) : ComIterable<windows.management.update.WindowsSoftwareUpdateLocalizationInfo?>(ptr) {
    override fun first(): windows.management.update.IIterator_WindowsSoftwareUpdateLocalizationInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11536(ptr, out.ptr))
        out.value?.let { windows.management.update.IIterator_WindowsSoftwareUpdateLocalizationInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e478bf8u, 0x753fu, 0x5845u, 0xb744717055593c23uL)
    }
}

private fun abiIWindowsSoftwareUpdateOptionalInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class WindowsSoftwareUpdateOptionalInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(category: Inspectable?, localizationInfo: Inspectable?, complianceDeadlineInDays: Inspectable?, complianceGracePeriodInDays: Inspectable?) : this(newWindowsSoftwareUpdateOptionalInfo0(category, localizationInfo, complianceDeadlineInDays, complianceGracePeriodInDays))
    val localizationInfo: windows.management.update.IVectorView_WindowsSoftwareUpdateLocalizationInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalInfo_6(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsSoftwareUpdateLocalizationInfo(it) }
    }
    val complianceDeadlineInDays: windows.management.update.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalInfo_7(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Int32(it) }
    }
    val complianceGracePeriodInDays: windows.management.update.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalInfo_8(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Int32(it) }
    }
    val category: windows.management.update.IReference_WindowsSoftwareUpdateCategory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateOptionalInfo_9(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_WindowsSoftwareUpdateCategory(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa755841cu, 0xed10u, 0x5a3cu, 0x85263fc1fd969618uL)
    }
}

private fun newWindowsSoftwareUpdateOptionalInfo0(category: Inspectable?, localizationInfo: Inspectable?, complianceDeadlineInDays: Inspectable?, complianceGracePeriodInDays: Inspectable?): COpaquePointer = memScoped {
    val q0 = category?.let { query(it.ptr, guidOf(0x1d3605e0u, 0x713du, 0x531au, 0xb950b2a540b8b52cuL)) }
    val q1 = localizationInfo?.let { query(it.ptr, guidOf(0x4e478bf8u, 0x753fu, 0x5845u, 0xb744717055593c23uL)) }
    val q2 = complianceDeadlineInDays?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
    val q3 = complianceGracePeriodInDays?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateOptionalInfoFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateOptionalInfo", guidOf(0xbe28a884u, 0x5b20u, 0x5b8bu, 0x96a21c528c441acduL)), q0, q1, q2, q3, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowsSoftwareUpdateProviderPayloadFileInfo: CValue<GUID> get() = guidOf(0xbdcc8fffu, 0x5e1du, 0x5a57u, 0x874d6910054cc43euL)

class IVectorView_WindowsSoftwareUpdateProviderPayloadFileInfo(ptr: COpaquePointer) : ComVector<windows.management.update.WindowsSoftwareUpdateProviderPayloadFileInfo?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.WindowsSoftwareUpdateProviderPayloadFileInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateProviderPayloadFileInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdcc8fffu, 0x5e1du, 0x5a57u, 0x874d6910054cc43euL)
    }
}

private fun abiIWindowsSoftwareUpdateProvider_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProvider_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsSoftwareUpdateProviderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WindowsSoftwareUpdateProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(folderPath: String) : this(newWindowsSoftwareUpdateProvider0(folderPath))
    fun register(): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    fun unregister(): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_7(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    fun validate(): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_8(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    val schemaVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val folderPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val catalogFile: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val scanFileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val scanFileArguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_16(ptr, out.ptr))
        out.value
    }
    val payloadFiles: windows.management.update.IVectorView_WindowsSoftwareUpdateProviderPayloadFileInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_17(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsSoftwareUpdateProviderPayloadFileInfo(it) }
    }
    val trustState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_18(ptr, out.ptr))
        out.value
    }
    val registrationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_19(ptr, out.ptr))
        out.value
    }
    val properties: windows.management.update.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_20(ptr, out.ptr))
        out.value?.let { windows.management.update.IMapView_String_Object(it) }
    }
    fun getPropertyValue(name: String): Inspectable? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProvider_21(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd6f6d8cu, 0xc6fdu, 0x58e0u, 0x949ea344717a8166uL)
    }
}

private fun newWindowsSoftwareUpdateProvider0(folderPath: String): COpaquePointer = memScoped {
    val h0 = hstringOf(folderPath)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateProviderFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateProvider", guidOf(0xfc0d5fc4u, 0xe15eu, 0x5116u, 0xb2eddb0a64997ffauL)), h0, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateProviderActionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderActionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderActionResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderActionResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderActionResultFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: ULong, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3.toLong(), address(a4))

class WindowsSoftwareUpdateProviderActionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(actionResult: Int, restartReason: Int, resultCode: UInt, extendedError: ULong) : this(newWindowsSoftwareUpdateProviderActionResult0(actionResult, restartReason, resultCode, extendedError))
    val result: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderActionResult_6(ptr, out.ptr))
        out.value
    }
    val restartReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderActionResult_7(ptr, out.ptr))
        out.value
    }
    val resultCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderActionResult_8(ptr, out.ptr))
        out.value
    }
    val extendedError: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderActionResult_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafd92b50u, 0x6bb9u, 0x54deu, 0xbdda9dfb6cc17c16uL)
    }
}

private fun newWindowsSoftwareUpdateProviderActionResult0(actionResult: Int, restartReason: Int, resultCode: UInt, extendedError: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateProviderActionResultFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateProviderActionResult", guidOf(0xc002684u, 0x30c9u, 0x59e9u, 0xb53f8846a85d2dc6uL)), actionResult, restartReason, resultCode, extendedError, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateProviderPayloadFileInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderPayloadFileInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderPayloadFileInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateProviderPayloadFileInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsSoftwareUpdateProviderPayloadFileInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val filename: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderPayloadFileInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fileHash: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderPayloadFileInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val catalogFile: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderPayloadFileInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trustState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderPayloadFileInfo_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1da16dau, 0x1b01u, 0x5367u, 0xb4ae20db8cae1e9buL)
    }
}

object WindowsSoftwareUpdateProviderRegistrationType {
    const val None: Int = 0
    const val System: Int = 1
    const val Windows: Int = 2
    const val Pending: Int = 3
    const val Registered: Int = 4
    const val Unregistered: Int = 5
}

val IID_IIterable_WindowsSoftwareUpdate: CValue<GUID> get() = guidOf(0xd8f7fafbu, 0x5e3eu, 0x5121u, 0xa46be6475eef341euL)

val IID_IIterator_WindowsSoftwareUpdate: CValue<GUID> get() = guidOf(0x9505a5d9u, 0xfaa2u, 0x5a48u, 0xb000711c1da73060uL)

class IIterator_WindowsSoftwareUpdate(ptr: COpaquePointer) : ComIterator<windows.management.update.WindowsSoftwareUpdate?>(ptr) {
    override val current: windows.management.update.WindowsSoftwareUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_11533(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdate(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_11534(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_11535(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9505a5d9u, 0xfaa2u, 0x5a48u, 0xb000711c1da73060uL)
    }
}

class IIterable_WindowsSoftwareUpdate(ptr: COpaquePointer) : ComIterable<windows.management.update.WindowsSoftwareUpdate?>(ptr) {
    override fun first(): windows.management.update.IIterator_WindowsSoftwareUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_11536(ptr, out.ptr))
        out.value?.let { windows.management.update.IIterator_WindowsSoftwareUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f7fafbu, 0x5e3eu, 0x5121u, 0xa46be6475eef341euL)
    }
}

private fun abiIWindowsSoftwareUpdateProviderStatus_8(self: COpaquePointer?, a0: UByte, a1: UInt, a2: ULong, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong(), address(a3), address(a4))

private fun abiIWindowsSoftwareUpdateProviderStatus_9(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2))

private fun abiIWindowsSoftwareUpdateProviderStatus_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsSoftwareUpdateProviderStatusFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WindowsSoftwareUpdateProviderStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(providerId: String) : this(newWindowsSoftwareUpdateProviderStatus0(providerId))
    fun onCancelRequested(handler: (windows.management.update.WindowsSoftwareUpdateProviderStatus?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x94ca7cf1u, 0x4a6u, 0x5f11u, 0x81cf5402d7712713uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsSoftwareUpdateProviderStatus(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setScanResult(succeeded: Boolean, resultCode: UInt, extendedError: ULong, updates: Inspectable?): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val q3 = updates?.let { query(it.ptr, guidOf(0xd8f7fafbu, 0x5e3eu, 0x5121u, 0xa46be6475eef341euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderStatus_8(ptr, (if (succeeded) 1 else 0).toUByte(), resultCode, extendedError, q3, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    fun setActionProgress(current: ULong, total: ULong): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderStatus_9(ptr, current, total, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }
    fun setActionResult(actionResult: windows.management.update.WindowsSoftwareUpdateProviderActionResult?): windows.management.update.WindowsSoftwareUpdateResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateProviderStatus_10(ptr, actionResult?.ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76741b8u, 0x7a8eu, 0x53b6u, 0x9fb7e290b13c52e9uL)
    }
}

private fun newWindowsSoftwareUpdateProviderStatus0(providerId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(providerId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateProviderStatusFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateProviderStatus", guidOf(0xd1e1b416u, 0x7dfdu, 0x55efu, 0x9e3c18d1459e3123uL)), h0, out.ptr))
    out.value!!
}

object WindowsSoftwareUpdateProviderTrustState {
    const val SignedTrusted: Int = 0
    const val SignedUntrusted: Int = 1
    const val Unsigned: Int = 2
}

object WindowsSoftwareUpdateProviderType {
    const val WindowsUpdate: Int = 0
    const val Executable: Int = 1
    const val Powershell: Int = 2
}

object WindowsSoftwareUpdateRestartReason {
    const val None: Int = 0
    const val System: Int = 1
    const val AppClose: Int = 2
    const val AppRestart: Int = 3
}

private fun abiIWindowsSoftwareUpdateResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateResultFactory_6(self: COpaquePointer?, a0: UByte, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWindowsSoftwareUpdateResultFactory_7(self: COpaquePointer?, a0: UByte, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong(), address(a3))

private fun abiIWindowsSoftwareUpdateResultFactory_8(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UInt, a3: ULong, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toLong(), address(a4))

class WindowsSoftwareUpdateResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(succeeded: Boolean, resultCode: UInt) : this(newWindowsSoftwareUpdateResult0(succeeded, resultCode))
    constructor(succeeded: Boolean, resultCode: UInt, extendedError: ULong) : this(newWindowsSoftwareUpdateResult1(succeeded, resultCode, extendedError))
    constructor(succeeded: Boolean, cancelRequested: Boolean, resultCode: UInt, extendedError: ULong) : this(newWindowsSoftwareUpdateResult2(succeeded, cancelRequested, resultCode, extendedError))
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val cancelRequested: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val resultCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateResult_8(ptr, out.ptr))
        out.value
    }
    val extendedError: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateResult_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6d7ed98u, 0x6212u, 0x5ad3u, 0xaa9d15e83bb85ee4uL)
    }
}

private fun newWindowsSoftwareUpdateResult0(succeeded: Boolean, resultCode: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateResultFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateResult", guidOf(0x512ce0bfu, 0x9977u, 0x5301u, 0x9b299e5042c8cf7duL)), (if (succeeded) 1 else 0).toUByte(), resultCode, out.ptr))
    out.value!!
}

private fun newWindowsSoftwareUpdateResult1(succeeded: Boolean, resultCode: UInt, extendedError: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateResultFactory_7(factory("Windows.Management.Update.WindowsSoftwareUpdateResult", guidOf(0x512ce0bfu, 0x9977u, 0x5301u, 0x9b299e5042c8cf7duL)), (if (succeeded) 1 else 0).toUByte(), resultCode, extendedError, out.ptr))
    out.value!!
}

private fun newWindowsSoftwareUpdateResult2(succeeded: Boolean, cancelRequested: Boolean, resultCode: UInt, extendedError: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateResultFactory_8(factory("Windows.Management.Update.WindowsSoftwareUpdateResult", guidOf(0x512ce0bfu, 0x9977u, 0x5301u, 0x9b299e5042c8cf7duL)), (if (succeeded) 1 else 0).toUByte(), (if (cancelRequested) 1 else 0).toUByte(), resultCode, extendedError, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateScanResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateScanResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateScanResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowsSoftwareUpdate: CValue<GUID> get() = guidOf(0xb3cde7dfu, 0xcbc6u, 0x59dfu, 0xa36e2dba5ca8a684uL)

class IVectorView_WindowsSoftwareUpdate(ptr: COpaquePointer) : ComVector<windows.management.update.WindowsSoftwareUpdate?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.WindowsSoftwareUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3cde7dfu, 0xcbc6u, 0x59dfu, 0xa36e2dba5ca8a684uL)
    }
}

private fun abiIWindowsSoftwareUpdateScanResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateScanResultFactory_6(self: COpaquePointer?, a0: UByte, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIWindowsSoftwareUpdateScanResultFactory_7(self: COpaquePointer?, a0: UByte, a1: UInt, a2: ULong, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong(), address(a3), address(a4))

class WindowsSoftwareUpdateScanResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(succeeded: Boolean, resultCode: UInt, updates: Inspectable?) : this(newWindowsSoftwareUpdateScanResult0(succeeded, resultCode, updates))
    constructor(succeeded: Boolean, resultCode: UInt, extendedError: ULong, updates: Inspectable?) : this(newWindowsSoftwareUpdateScanResult1(succeeded, resultCode, extendedError, updates))
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsSoftwareUpdateScanResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val resultCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateScanResult_7(ptr, out.ptr))
        out.value
    }
    val extendedError: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowsSoftwareUpdateScanResult_8(ptr, out.ptr))
        out.value
    }
    val updates: windows.management.update.IVectorView_WindowsSoftwareUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsSoftwareUpdateScanResult_9(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsSoftwareUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43ca6d96u, 0x3e6du, 0x56dau, 0xa90365d4ab729299uL)
    }
}

private fun newWindowsSoftwareUpdateScanResult0(succeeded: Boolean, resultCode: UInt, updates: Inspectable?): COpaquePointer = memScoped {
    val q2 = updates?.let { query(it.ptr, guidOf(0xd8f7fafbu, 0x5e3eu, 0x5121u, 0xa46be6475eef341euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateScanResultFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateScanResult", guidOf(0x21148e4cu, 0xe7ceu, 0x574eu, 0xbfa769dc77457d21uL)), (if (succeeded) 1 else 0).toUByte(), resultCode, q2, out.ptr))
    out.value!!
}

private fun newWindowsSoftwareUpdateScanResult1(succeeded: Boolean, resultCode: UInt, extendedError: ULong, updates: Inspectable?): COpaquePointer = memScoped {
    val q3 = updates?.let { query(it.ptr, guidOf(0xd8f7fafbu, 0x5e3eu, 0x5121u, 0xa46be6475eef341euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateScanResultFactory_7(factory("Windows.Management.Update.WindowsSoftwareUpdateScanResult", guidOf(0x21148e4cu, 0xe7ceu, 0x574eu, 0xbfa769dc77457d21uL)), (if (succeeded) 1 else 0).toUByte(), resultCode, extendedError, q3, out.ptr))
    out.value!!
}

private fun abiIWindowsSoftwareUpdateVersion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateVersion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateVersion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateVersion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsSoftwareUpdateVersionFactory_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

class WindowsSoftwareUpdateVersion(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(major: UInt, minor: UInt, revisionMajor: UInt, revisionMinor: UInt) : this(newWindowsSoftwareUpdateVersion0(major, minor, revisionMajor, revisionMinor))
    val major: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateVersion_6(ptr, out.ptr))
        out.value
    }
    val minor: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateVersion_7(ptr, out.ptr))
        out.value
    }
    val revisionMajor: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateVersion_8(ptr, out.ptr))
        out.value
    }
    val revisionMinor: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWindowsSoftwareUpdateVersion_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x215e22e7u, 0x6d57u, 0x5305u, 0x9c794ecd4a4d7871uL)
    }
}

private fun newWindowsSoftwareUpdateVersion0(major: UInt, minor: UInt, revisionMajor: UInt, revisionMinor: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsSoftwareUpdateVersionFactory_6(factory("Windows.Management.Update.WindowsSoftwareUpdateVersion", guidOf(0x650ed994u, 0x858u, 0x5528u, 0xa1f2f73ca64dabc9uL)), major, minor, revisionMajor, revisionMinor, out.ptr))
    out.value!!
}

private fun abiIWindowsUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_11479(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIWindowsUpdate_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdate_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdate_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WindowsUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isFeatureUpdate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMinorImpact: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSecurity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCritical: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isForOS: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDriver: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMandatory: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUrgent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSeeker: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val moreInfoUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_19(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val supportUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_20(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val isEulaAccepted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdate_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val eulaText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_22(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deadline: windows.management.update.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_23(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_DateTime(it) }
    }
    val attentionRequiredInfo: windows.management.update.WindowsUpdateAttentionRequiredInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_24(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateAttentionRequiredInfo(it) }
    }
    val actionResult: windows.management.update.WindowsUpdateActionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_25(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateActionResult(it) }
    }
    val currentAction: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_26(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionProgress: windows.management.update.WindowsUpdateActionProgress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_27(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateActionProgress(it) }
    }
    fun getPropertyValue(propertyName: String): Inspectable? = memScoped {
        val h0 = hstringOf(propertyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdate_28(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun acceptEula(): Unit = memScoped {
        checkHresult(abiIWindowsUpdate_29(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3c88dd7u, 0xef3u, 0x52b2u, 0xa9ad66bfc6bd9582uL)
    }
}

private fun abiIWindowsUpdateActionCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionCompletedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateActionCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val update: windows.management.update.WindowsUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateActionCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdate(it) }
    }
    val action: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateActionCompletedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateActionCompletedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsUpdateActionCompletedEventArgs_9(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c44b950u, 0xa655u, 0x5321u, 0xaec1aee762922131uL)
    }
}

private fun abiIWindowsUpdateActionProgress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionProgress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateActionProgress(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateActionProgress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val progress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIWindowsUpdateActionProgress_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83b22d8au, 0x4bb0u, 0x549fu, 0xba3959724882d137uL)
    }
}

private fun abiIWindowsUpdateActionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateActionResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateActionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsUpdateActionResult_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateActionResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsUpdateActionResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val action: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateActionResult_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6692c62u, 0xf697u, 0x51b7u, 0xab7fe73e5e688f12uL)
    }
}

private fun abiIWindowsUpdateAdministrator_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindowsUpdateAdministrator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministrator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministrator_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministrator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowsUpdate: CValue<GUID> get() = guidOf(0x1eef9339u, 0x6038u, 0x5751u, 0xb5aebd89c17a8741uL)

class IVectorView_WindowsUpdate(ptr: COpaquePointer) : ComVector<windows.management.update.WindowsUpdate?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.WindowsUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1eef9339u, 0x6038u, 0x5751u, 0xb5aebd89c17a8741uL)
    }
}

private fun abiIWindowsUpdateAdministrator_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateAdministratorStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministratorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWindowsUpdateAdministratorStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministratorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateAdministratorStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateAdministratorStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateAdministrator(ptr: COpaquePointer) : Inspectable(ptr) {
    fun startAdministratorScan(): Unit = memScoped {
        checkHresult(abiIWindowsUpdateAdministrator_6(ptr))
        Unit
    }
    fun approveWindowsUpdateAction(updateId: String, action: String): Unit = memScoped {
        val h0 = hstringOf(updateId)
        val h1 = hstringOf(action)
        checkHresult(abiIWindowsUpdateAdministrator_7(ptr, h0, h1))
        Unit
    }
    fun revokeWindowsUpdateActionApproval(updateId: String, action: String): Unit = memScoped {
        val h0 = hstringOf(updateId)
        val h1 = hstringOf(action)
        checkHresult(abiIWindowsUpdateAdministrator_8(ptr, h0, h1))
        Unit
    }
    fun approveWindowsUpdate(updateId: String, approvalData: windows.management.update.WindowsUpdateApprovalData?): Unit = memScoped {
        val h0 = hstringOf(updateId)
        checkHresult(abiIWindowsUpdateAdministrator_9(ptr, h0, approvalData?.ptr))
        Unit
    }
    fun revokeWindowsUpdateApproval(updateId: String): Unit = memScoped {
        val h0 = hstringOf(updateId)
        checkHresult(abiIWindowsUpdateAdministrator_10(ptr, h0))
        Unit
    }
    fun getUpdates(): windows.management.update.IVectorView_WindowsUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateAdministrator_11(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a60181cu, 0xba1eu, 0x5cf9u, 0xaa65304120b73d72uL)
        fun getRegisteredAdministrator(organizationName: String): windows.management.update.WindowsUpdateGetAdministratorResult? = memScoped {
            val h0 = hstringOf(organizationName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowsUpdateAdministratorStatics_6(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), h0, out.ptr))
            out.value?.let { windows.management.update.WindowsUpdateGetAdministratorResult(it) }
        }
    
        fun registerForAdministration(organizationName: String, options: UInt): Int = memScoped {
            val h0 = hstringOf(organizationName)
            val out = alloc<IntVar>()
            checkHresult(abiIWindowsUpdateAdministratorStatics_7(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), h0, options, out.ptr))
            out.value
        }
    
        fun unregisterForAdministration(organizationName: String): Int = memScoped {
            val h0 = hstringOf(organizationName)
            val out = alloc<IntVar>()
            checkHresult(abiIWindowsUpdateAdministratorStatics_8(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), h0, out.ptr))
            out.value
        }
    
        fun getRegisteredAdministratorName(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowsUpdateAdministratorStatics_9(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun requestRestart(restartOptions: windows.management.update.WindowsUpdateRestartRequestOptions?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowsUpdateAdministratorStatics_10(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), restartOptions?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun cancelRestartRequest(requestRestartToken: String): Unit = memScoped {
            val h0 = hstringOf(requestRestartToken)
            checkHresult(abiIWindowsUpdateAdministratorStatics_11(factory("Windows.Management.Update.WindowsUpdateAdministrator", guidOf(0x13e6d36u, 0xef69u, 0x53bcu, 0x8db8c403bca550eduL)), h0))
            Unit
        }
    
    }
}

object WindowsUpdateAdministratorOptions {
    const val None: Int = 0
    const val RequireAdministratorApprovalForScans: Int = 1
    const val RequireAdministratorApprovalForUpdates: Int = 2
    const val RequireAdministratorApprovalForActions: Int = 4
}

object WindowsUpdateAdministratorStatus {
    const val Succeeded: Int = 0
    const val NoAdministratorRegistered: Int = 1
    const val OtherAdministratorIsRegistered: Int = 2
}

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_11479(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIWindowsUpdateApprovalData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateApprovalData_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateApprovalData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Update.WindowsUpdateApprovalData"))
    var seeker: windows.management.update.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateApprovalData_6(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIWindowsUpdateApprovalData_7(ptr, q0))
        }
    var allowDownloadOnMetered: windows.management.update.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateApprovalData_8(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIWindowsUpdateApprovalData_9(ptr, q0))
        }
    var complianceDeadlineInDays: windows.management.update.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateApprovalData_10(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIWindowsUpdateApprovalData_11(ptr, q0))
        }
    var complianceGracePeriodInDays: windows.management.update.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateApprovalData_12(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIWindowsUpdateApprovalData_13(ptr, q0))
        }
    var optOutOfAutoReboot: windows.management.update.IReference_Boolean?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateApprovalData_14(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_Boolean(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)) }
            checkHresult(abiIWindowsUpdateApprovalData_15(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaadf5bfdu, 0x84dbu, 0x59bcu, 0x85e2ad4fc1f62f7cuL)
    }
}

private fun abiIWindowsUpdateAttentionRequiredInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateAttentionRequiredInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateAttentionRequiredInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsUpdateAttentionRequiredInfo_6(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.management.update.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateAttentionRequiredInfo_7(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44df2579u, 0x74d3u, 0x5ffau, 0xb6ce09e187e1e0eduL)
    }
}

object WindowsUpdateAttentionRequiredReason {
    const val None: Int = 0
    const val SeekerUpdate: Int = 1
    const val ReadyToReboot: Int = 2
    const val NeedNonMeteredNetwork: Int = 3
    const val NeedUserAgreementForMeteredNetwork: Int = 4
    const val NeedNetwork: Int = 5
    const val NeedMoreSpace: Int = 6
    const val BatterySaverEnabled: Int = 7
    const val NeedUserInteraction: Int = 8
    const val NeedUserAgreementForPolicy: Int = 9
    const val CompatibilityError: Int = 10
    const val NeedUserInteractionForEula: Int = 11
    const val NeedUserInteractionForCta: Int = 12
    const val Regulated: Int = 13
    const val ExternalReboot: Int = 14
    const val OtherUpdate: Int = 15
    const val BlockedByProvider: Int = 16
    const val BlockedByPostRebootFailure: Int = 17
    const val UserEngaged: Int = 18
    const val BlockedByBattery: Int = 19
    const val Exclusivity: Int = 20
    const val BlockedBySerialization: Int = 21
    const val ConflictClass: Int = 22
    const val BlockedByAdminApproval: Int = 23
    const val BlockedByTooManyAttempts: Int = 24
    const val BlockedByFailure: Int = 25
    const val Demotion: Int = 26
    const val BlockedByActiveHours: Int = 27
    const val ScheduledForMaintenance: Int = 28
    const val PolicyScheduledInstallTime: Int = 29
    const val BlockedByOobe: Int = 30
    const val DeferredDuringOobe: Int = 31
    const val DeferredForSustainableTime: Int = 32
    const val BlockedByAppClose: Int = 33
    const val BlockedByAppRestart: Int = 34
    const val OtherUpdateReverting: Int = 35
    const val RepairInProgress: Int = 36
    const val WaitingForLeadingUpdate: Int = 37
    const val Undefined: Int = 38
}

private fun abiIWindowsUpdateAttentionRequiredReasonChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateAttentionRequiredReasonChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateAttentionRequiredReasonChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val update: windows.management.update.WindowsUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateAttentionRequiredReasonChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdate(it) }
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsUpdateAttentionRequiredReasonChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x627abcau, 0xdbb8u, 0x524au, 0xb1d2d9df004eeb31uL)
    }
}

private fun abiIWindowsUpdateGetAdministratorResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateGetAdministratorResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateGetAdministratorResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val administrator: windows.management.update.WindowsUpdateAdministrator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateGetAdministratorResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateAdministrator(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsUpdateGetAdministratorResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb39ffc4u, 0x2c42u, 0x5b1cu, 0x8995343341c92c50uL)
    }
}

private fun abiIWindowsUpdateItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsUpdateItem_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val moreInfoUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val category: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val operation: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateItem_13(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb222e44au, 0x49b6u, 0x59bfu, 0xa033ef617cd73a98uL)
    }
}

private fun abiIWindowsUpdateManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateManager_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateManager_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateManager_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowsUpdateItem: CValue<GUID> get() = guidOf(0x8faa5cdfu, 0x6b97u, 0x5d4fu, 0x804d443b4fbbdc53uL)

class IVectorView_WindowsUpdateItem(ptr: COpaquePointer) : ComVector<windows.management.update.WindowsUpdateItem?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.WindowsUpdateItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11474(ptr, index, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11475(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8faa5cdfu, 0x6b97u, 0x5d4fu, 0x804d443b4fbbdc53uL)
    }
}

private fun abiIWindowsUpdateManager_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_IVectorView_WindowsUpdateItem: CValue<GUID> get() = guidOf(0x6fe7014fu, 0x431au, 0x5203u, 0x95745246fc49d6bbuL)

private fun abiIWindowsUpdateManager_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowsUpdateManager_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsUpdateManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsUpdateManager2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateManager2_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowsUpdateManagerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WindowsUpdateManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(clientId: String) : this(newWindowsUpdateManager0(clientId))
    fun onScanningStateChanged(handler: (windows.management.update.WindowsUpdateManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb95a0a5du, 0x28f1u, 0x50f5u, 0x914ab55a1a84dcd8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWorkingStateChanged(handler: (windows.management.update.WindowsUpdateManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb95a0a5du, 0x28f1u, 0x50f5u, 0x914ab55a1a84dcd8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProgressChanged(handler: (windows.management.update.WindowsUpdateManager?, windows.management.update.WindowsUpdateProgressChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x61f35a11u, 0x50a1u, 0x5199u, 0xac1775206872fc4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { windows.management.update.WindowsUpdateProgressChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAttentionRequiredReasonChanged(handler: (windows.management.update.WindowsUpdateManager?, windows.management.update.WindowsUpdateAttentionRequiredReasonChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x1b44e3b5u, 0xe822u, 0x5c75u, 0x85a94a3983bebdd8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { windows.management.update.WindowsUpdateAttentionRequiredReasonChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActionCompleted(handler: (windows.management.update.WindowsUpdateManager?, windows.management.update.WindowsUpdateActionCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xa4f8bb0au, 0x4633u, 0x5c2cu, 0xb4a25047e201cf07uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { windows.management.update.WindowsUpdateActionCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onScanCompleted(handler: (windows.management.update.WindowsUpdateManager?, windows.management.update.WindowsUpdateScanCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x74625656u, 0x399bu, 0x5686u, 0xb24d349f57880690uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.update.WindowsUpdateManager(it) }
            val p1 = lent(a1) { windows.management.update.WindowsUpdateScanCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val isScanning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateManager_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isWorking: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateManager_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val lastSuccessfulScanTimestamp: windows.management.update.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager_20(ptr, out.ptr))
        out.value?.let { windows.management.update.IReference_DateTime(it) }
    }
    fun getApplicableUpdates(): windows.management.update.IVectorView_WindowsUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager_21(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsUpdate(it) }
    }
    fun getMostRecentCompletedUpdates(count: Int): windows.management.update.IVectorView_WindowsUpdateItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager_22(ptr, count, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsUpdateItem(it) }
    }
    suspend fun getMostRecentCompletedUpdatesAsync(count: Int): windows.management.update.IVectorView_WindowsUpdateItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowsUpdateManager_23(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x958afbc1u, 0x54dbu, 0x5352u, 0xa899d4fca044a6d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.management.update.IVectorView_WindowsUpdateItem(it) }
            }
        }
    }
    fun startScan(userInitiated: Boolean): Unit = memScoped {
        checkHresult(abiIWindowsUpdateManager_24(ptr, (if (userInitiated) 1 else 0).toUByte()))
        Unit
    }
    fun getProvider(id: String): windows.management.update.WindowsSoftwareUpdateProvider? = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager2_6(query(this@WindowsUpdateManager.ptr, guidOf(0xb8ba4965u, 0x423cu, 0x5e71u, 0xb89e0b7940e7390fuL)), h0, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateProvider(it) }
    }
    fun getApplicableSoftwareUpdates(): windows.management.update.IVectorView_WindowsSoftwareUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager2_8(query(this@WindowsUpdateManager.ptr, guidOf(0xb8ba4965u, 0x423cu, 0x5e71u, 0xb89e0b7940e7390fuL)), out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsSoftwareUpdate(it) }
    }
    fun performScan(scanMode: Int): windows.management.update.WindowsSoftwareUpdateScanResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateManager2_9(query(this@WindowsUpdateManager.ptr, guidOf(0xb8ba4965u, 0x423cu, 0x5e71u, 0xb89e0b7940e7390fuL)), scanMode, out.ptr))
        out.value?.let { windows.management.update.WindowsSoftwareUpdateScanResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dd966c0u, 0xa71au, 0x5602u, 0xbbd009a70e4573fauL)
    }
}

private fun newWindowsUpdateManager0(clientId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(clientId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsUpdateManagerFactory_6(factory("Windows.Management.Update.WindowsUpdateManager", guidOf(0x1b394df8u, 0xdecbu, 0x5f44u, 0xb47c6ccf3bcfdb37uL)), h0, out.ptr))
    out.value!!
}

object WindowsUpdateManagerScanMode {
    const val Default: Int = 0
    const val BypassScanDeferrals: Int = 1
    const val UserInitiated: Int = 2
    const val WhatIf: Int = 100
}

private fun abiIWindowsUpdateProgressChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateProgressChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateProgressChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val update: windows.management.update.WindowsUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateProgressChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdate(it) }
    }
    val actionProgress: windows.management.update.WindowsUpdateActionProgress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateProgressChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.management.update.WindowsUpdateActionProgress(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbfbdeebu, 0x94c8u, 0x5aa7u, 0xb0fb66c67c233b0auL)
    }
}

private fun abiIWindowsUpdateRestartRequestOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowsUpdateRestartRequestOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowsUpdateRestartRequestOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateRestartRequestOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsUpdateRestartRequestOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4, address(a5))

class WindowsUpdateRestartRequestOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(title: String, description: String, moreInfoUrl: windows.foundation.Uri?, complianceDeadlineInDays: Int, complianceGracePeriodInDays: Int) : this(newWindowsUpdateRestartRequestOptions0(title, description, moreInfoUrl, complianceDeadlineInDays, complianceGracePeriodInDays))
    constructor() : this(activate("Windows.Management.Update.WindowsUpdateRestartRequestOptions"))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowsUpdateRestartRequestOptions_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowsUpdateRestartRequestOptions_9(ptr, h0))
        }
    var moreInfoUrl: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindowsUpdateRestartRequestOptions_11(ptr, value?.ptr))
        }
    var complianceDeadlineInDays: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWindowsUpdateRestartRequestOptions_13(ptr, value))
        }
    var complianceGracePeriodInDays: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWindowsUpdateRestartRequestOptions_15(ptr, value))
        }
    var organizationName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowsUpdateRestartRequestOptions_17(ptr, h0))
        }
    var optOutOfAutoReboot: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateRestartRequestOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWindowsUpdateRestartRequestOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38cfb7d3u, 0x4188u, 0x5222u, 0x905c6c4443c951eeuL)
    }
}

private fun newWindowsUpdateRestartRequestOptions0(title: String, description: String, moreInfoUrl: windows.foundation.Uri?, complianceDeadlineInDays: Int, complianceGracePeriodInDays: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(title)
    val h1 = hstringOf(description)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWindowsUpdateRestartRequestOptionsFactory_6(factory("Windows.Management.Update.WindowsUpdateRestartRequestOptions", guidOf(0x75f41d04u, 0xe17u, 0x50d0u, 0x8c156b9d0539b3a9uL)), h0, h1, moreInfoUrl?.ptr, complianceDeadlineInDays, complianceGracePeriodInDays, out.ptr))
    out.value!!
}

private fun abiIWindowsUpdateScanCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateScanCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateScanCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsUpdateScanCompletedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsUpdateScanCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateScanCompletedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowsUpdateScanCompletedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowsUpdateScanCompletedEventArgs_8(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val updates: windows.management.update.IVectorView_WindowsUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowsUpdateScanCompletedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.management.update.IVectorView_WindowsUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95b6953eu, 0xba5cu, 0x5fe8u, 0xb11512de184a6bb0uL)
    }
}

