@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.update.cluster

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAcquireEnvironmentInfoResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcquireEnvironmentInfoResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcquireEnvironmentInfoResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class AcquireEnvironmentInfoResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, environmentInfo: String) : this(newAcquireEnvironmentInfoResult0(result, environmentInfo))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcquireEnvironmentInfoResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val environmentInfo: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcquireEnvironmentInfoResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb720e3a4u, 0x9a34u, 0x51c1u, 0xa1fa0c6673bef689uL)
    }
}

private fun newAcquireEnvironmentInfoResult0(result: windows.management.update.cluster.UpdateTaskResult?, environmentInfo: String): COpaquePointer = memScoped {
    val h1 = hstringOf(environmentInfo)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAcquireEnvironmentInfoResultFactory_6(factory("Windows.Management.Update.Cluster.AcquireEnvironmentInfoResult", guidOf(0xbbe87f45u, 0x125u, 0x5b6du, 0xb9de05effc98becbuL)), result?.ptr, h1, out.ptr))
    out.value!!
}

private fun abiIAreRebootsPendingResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAreRebootsPendingResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAreRebootsPendingResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class AreRebootsPendingResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateOperationResult?, isRebootPending: Boolean) : this(newAreRebootsPendingResult0(result, isRebootPending))
    val result: windows.management.update.cluster.UpdateOperationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAreRebootsPendingResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    val isRebootPending: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAreRebootsPendingResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0c93ffdu, 0x8409u, 0x5fe1u, 0x876bd59d5d9951b5uL)
    }
}

private fun newAreRebootsPendingResult0(result: windows.management.update.cluster.UpdateOperationResult?, isRebootPending: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAreRebootsPendingResultFactory_6(factory("Windows.Management.Update.Cluster.AreRebootsPendingResult", guidOf(0x801c7304u, 0x1fdfu, 0x59b4u, 0x9ef6adbd0544d98fuL)), result?.ptr, (if (isRebootPending) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

object ClusterNativeUpdateCompletionStatus {
    const val Completed: Int = 0
    const val Failed: Int = 1
    const val Canceled: Int = 2
}

object ClusterNativeUpdateCredentialStatus {
    const val Success: Int = 0
    const val NoSuchCredential: Int = 1
    const val ErrorRetrievingCredential: Int = 2
}

object ClusterNativeUpdateEnvironmentValidationStatus {
    const val Approved: Int = 0
    const val ApprovedWithWarnings: Int = 1
    const val Rejected: Int = 2
}

object ClusterNativeUpdateLogLevel {
    const val Debug: Int = 0
    const val Verbose: Int = 1
    const val Info: Int = 2
    const val Warning: Int = 3
    const val Error: Int = 4
}

object ClusterNativeUpdateOperationStatus {
    const val Success: Int = 0
    const val Failed: Int = 1
    const val Pending: Int = 2
    const val Canceled: Int = 3
}

private fun abiIClusterUpdateServices_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIClusterUpdateServices_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIClusterUpdateServices_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClusterUpdateServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterUpdateServices_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterUpdateServices_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterUpdateServices_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterUpdateServices_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClusterUpdateServices(ptr: COpaquePointer) : Inspectable(ptr) {
    fun writeLogEntry(level: Int, message: String): Unit = memScoped {
        val h1 = hstringOf(message)
        checkHresult(abiIClusterUpdateServices_6(ptr, level, h1))
        Unit
    }
    fun reportProgress(currentStep: Int, maxSteps: Int, message: String): Unit = memScoped {
        val h2 = hstringOf(message)
        checkHresult(abiIClusterUpdateServices_7(ptr, currentStep, maxSteps, h2))
        Unit
    }
    fun getPluginCredential(credentialId: String): windows.management.update.cluster.UpdateCredential? = memScoped {
        val h0 = hstringOf(credentialId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterUpdateServices_8(ptr, h0, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateCredential(it) }
    }
    fun isOperationMarkedAsCanceled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClusterUpdateServices_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun saveRunStateInformation(persistentInformation: String): Unit = memScoped {
        val h0 = hstringOf(persistentInformation)
        checkHresult(abiIClusterUpdateServices_10(ptr, h0))
        Unit
    }
    fun getRunStateInformation(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterUpdateServices_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun saveRunIndependentInformation(persistentInformation: String): Unit = memScoped {
        val h0 = hstringOf(persistentInformation)
        checkHresult(abiIClusterUpdateServices_12(ptr, h0))
        Unit
    }
    fun getRunIndependentInformation(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterUpdateServices_13(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38461e68u, 0x1445u, 0x53e3u, 0xb914ce19e3b730c4uL)
    }
}

private fun abiIClusterNativeEnvironmentOperations_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_11703(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_11704(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_11705(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_11703(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_11704(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_11705(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIClusterNativeEnvironmentOperations_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClusterNativeEnvironmentOperations_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperations_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperations_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperations_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IClusterNativeEnvironmentOperations(ptr: COpaquePointer) : Inspectable(ptr) {
    fun acquireNodeEnvironmentInfo(): windows.management.update.cluster.AcquireEnvironmentInfoResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.AcquireEnvironmentInfoResult(it) }
    }
    fun validateClusterEnvironment(nodeEnvironmentInfo: Inspectable?): windows.management.update.cluster.ValidateClusterEnvironmentResult? = memScoped {
        val q0 = nodeEnvironmentInfo?.let { query(it.ptr, guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_7(ptr, q0, out.ptr))
        out.value?.let { windows.management.update.cluster.ValidateClusterEnvironmentResult(it) }
    }
    fun startPreUpdateRunOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_8(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPreUpdateRunOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_9(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPostUpdateRunOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_10(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPostUpdateRunOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperations_11(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6d3d05eu, 0x1cfeu, 0x5363u, 0xb745c6981d0e6b25uL)
    }
}

private fun abiIClusterNativeEnvironmentOperationsPlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperationsPlugin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperationsPlugin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperationsPlugin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeEnvironmentOperationsPlugin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_11716(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_11717(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_11718(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_9_11719(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_11720(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_11721(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_11722(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_11716(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_11717(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_11718(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.management.update.cluster.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_11719(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_11720(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_11721(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_11722(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIClusterNativeEnvironmentOperationsPlugin_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class IClusterNativeEnvironmentOperationsPlugin(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: windows.management.update.cluster.UpdatePluginVersionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_9(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePluginVersionInfo(it) }
    }
    val defaultOptions: windows.management.update.cluster.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_10(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IMapView_String_String(it) }
    }
    fun createEnvironmentOperations(clusterName: String, runId: String, options: Inspectable?, updateServices: windows.management.update.cluster.ClusterUpdateServices?): windows.management.update.cluster.IClusterNativeEnvironmentOperations? = memScoped {
        val h0 = hstringOf(clusterName)
        val h1 = hstringOf(runId)
        val q2 = options?.let { query(it.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeEnvironmentOperationsPlugin_11(ptr, h0, h1, q2, updateServices?.ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IClusterNativeEnvironmentOperations(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x534b9984u, 0x3201u, 0x5a90u, 0xa42b42d9c98c961auL)
    }
}

private fun abiIClusterNativeNodeOperations_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperations_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IClusterNativeNodeOperations(ptr: COpaquePointer) : Inspectable(ptr) {
    fun areAdditionalRebootsPending(): windows.management.update.cluster.AreRebootsPendingResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.AreRebootsPendingResult(it) }
    }
    fun startPreRebootOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_7(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPreRebootOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_8(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPostRebootOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_9(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPostRebootOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_10(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPreDrainOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_11(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPreDrainOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_12(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPostResumeOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_13(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPostResumeOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_14(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPreUpdateRunOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_15(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPreUpdateRunOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_16(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }
    fun startPostUpdateRunOperation(): windows.management.update.cluster.UpdateOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_17(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    fun isPostUpdateRunOperationComplete(): windows.management.update.cluster.UpdatePendingOperationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperations_18(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePendingOperationResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce23db69u, 0xb72bu, 0x5204u, 0x9d1cc53d0b2d803duL)
    }
}

private fun abiIClusterNativeNodeOperationsPlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperationsPlugin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperationsPlugin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperationsPlugin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperationsPlugin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClusterNativeNodeOperationsPlugin_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class IClusterNativeNodeOperationsPlugin(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: windows.management.update.cluster.UpdatePluginVersionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_9(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePluginVersionInfo(it) }
    }
    val defaultOptions: windows.management.update.cluster.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_10(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IMapView_String_String(it) }
    }
    fun createNodeOperations(clusterName: String, runId: String, options: Inspectable?, updateServices: windows.management.update.cluster.ClusterUpdateServices?): windows.management.update.cluster.IClusterNativeNodeOperations? = memScoped {
        val h0 = hstringOf(clusterName)
        val h1 = hstringOf(runId)
        val q2 = options?.let { query(it.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClusterNativeNodeOperationsPlugin_11(ptr, h0, h1, q2, updateServices?.ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IClusterNativeNodeOperations(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f7a457cu, 0xe9d3u, 0x5cecu, 0xa9670da9d95fd6f4uL)
    }
}

private fun abiIUpdateInstaller_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UpdateScanRecord: CValue<GUID> get() = guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)

private fun abiIVectorView_1_6_11744(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11745(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UpdateScanRecord(ptr: COpaquePointer) : ComVector<windows.management.update.cluster.UpdateScanRecord?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.cluster.UpdateScanRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11744(ptr, index, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateScanRecord(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11745(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)
    }
}

private fun abiIUpdateInstaller_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UpdateRecipeNodeValidationInfoRecord: CValue<GUID> get() = guidOf(0xa2fa4879u, 0x3e6bu, 0x5c2bu, 0x9c265d445930ad92uL)

class IVectorView_UpdateRecipeNodeValidationInfoRecord(ptr: COpaquePointer) : ComVector<windows.management.update.cluster.UpdateRecipeNodeValidationInfoRecord?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.cluster.UpdateRecipeNodeValidationInfoRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11744(ptr, index, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateRecipeNodeValidationInfoRecord(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11745(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2fa4879u, 0x3e6bu, 0x5c2bu, 0x9c265d445930ad92uL)
    }
}

private fun abiIUpdateInstaller_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IUpdateInstaller(ptr: COpaquePointer) : Inspectable(ptr) {
    fun scan(): windows.management.update.cluster.ScanUpdateTaskResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.ScanUpdateTaskResult(it) }
    }
    fun stage(updatesToStage: Inspectable?): windows.management.update.cluster.StageUpdateTaskResult? = memScoped {
        val q0 = updatesToStage?.let { query(it.ptr, guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_7(ptr, q0, out.ptr))
        out.value?.let { windows.management.update.cluster.StageUpdateTaskResult(it) }
    }
    fun install(updatesToInstall: Inspectable?): windows.management.update.cluster.InstallUpdateTaskResult? = memScoped {
        val q0 = updatesToInstall?.let { query(it.ptr, guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_8(ptr, q0, out.ptr))
        out.value?.let { windows.management.update.cluster.InstallUpdateTaskResult(it) }
    }
    fun rollback(updatesToRollback: Inspectable?): windows.management.update.cluster.RollbackUpdateTaskResult? = memScoped {
        val q0 = updatesToRollback?.let { query(it.ptr, guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_9(ptr, q0, out.ptr))
        out.value?.let { windows.management.update.cluster.RollbackUpdateTaskResult(it) }
    }
    fun rebootNode(): windows.management.update.cluster.UpdateTaskResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_11(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    fun validateAllNodesUpdateRecipe(allNodesRecipeValidationInfo: Inspectable?): windows.management.update.cluster.ValidateAllNodesUpdateRecipeResult? = memScoped {
        val q0 = allNodesRecipeValidationInfo?.let { query(it.ptr, guidOf(0xa2fa4879u, 0x3e6bu, 0x5c2bu, 0x9c265d445930ad92uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstaller_13(ptr, q0, out.ptr))
        out.value?.let { windows.management.update.cluster.ValidateAllNodesUpdateRecipeResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8cfe973u, 0xdaafu, 0x57d3u, 0x8d3b59eec0b082eauL)
    }
}

private fun abiIUpdateInstallerPlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallerPlugin_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class IUpdateInstallerPlugin(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: windows.management.update.cluster.UpdatePluginVersionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_9(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdatePluginVersionInfo(it) }
    }
    val isUpdateRollbackSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateInstallerPlugin_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val defaultOptions: windows.management.update.cluster.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_11(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IMapView_String_String(it) }
    }
    fun createUpdateInstaller(clusterName: String, runId: String, options: Inspectable?, updateServices: windows.management.update.cluster.ClusterUpdateServices?): windows.management.update.cluster.IUpdateInstaller? = memScoped {
        val h0 = hstringOf(clusterName)
        val h1 = hstringOf(runId)
        val q2 = options?.let { query(it.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallerPlugin_12(ptr, h0, h1, q2, updateServices?.ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IUpdateInstaller(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61122faau, 0xcd8u, 0x5a98u, 0x89385c1f88c632c6uL)
    }
}

private fun abiIInstallUpdateTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UpdateInstallRecord: CValue<GUID> get() = guidOf(0xf7d373c8u, 0xd6d9u, 0x5753u, 0x9abc4028149c5ba6uL)

class IVectorView_UpdateInstallRecord(ptr: COpaquePointer) : ComVector<windows.management.update.cluster.UpdateInstallRecord?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.cluster.UpdateInstallRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11744(ptr, index, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateInstallRecord(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11745(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7d373c8u, 0xd6d9u, 0x5753u, 0x9abc4028149c5ba6uL)
    }
}

private fun abiIInstallUpdateTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallUpdateTaskResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallUpdateTaskResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class InstallUpdateTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, installRecords: Inspectable?, shouldRollback: Boolean) : this(newInstallUpdateTaskResult0(result, installRecords, shouldRollback))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstallUpdateTaskResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val installRecords: windows.management.update.cluster.IVectorView_UpdateInstallRecord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstallUpdateTaskResult_7(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateInstallRecord(it) }
    }
    val shouldRollback: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInstallUpdateTaskResult_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd519090au, 0x4e93u, 0x5916u, 0x92bb9356da52344buL)
    }
}

private fun newInstallUpdateTaskResult0(result: windows.management.update.cluster.UpdateTaskResult?, installRecords: Inspectable?, shouldRollback: Boolean): COpaquePointer = memScoped {
    val q1 = installRecords?.let { query(it.ptr, guidOf(0xf7d373c8u, 0xd6d9u, 0x5753u, 0x9abc4028149c5ba6uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInstallUpdateTaskResultFactory_6(factory("Windows.Management.Update.Cluster.InstallUpdateTaskResult", guidOf(0x7473356u, 0x1a87u, 0x554du, 0x9c14489c0d69b258uL)), result?.ptr, q1, (if (shouldRollback) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIRollbackUpdateTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRollbackUpdateTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRollbackUpdateTaskResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RollbackUpdateTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, installRecords: Inspectable?) : this(newRollbackUpdateTaskResult0(result, installRecords))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRollbackUpdateTaskResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val installRecords: windows.management.update.cluster.IVectorView_UpdateInstallRecord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRollbackUpdateTaskResult_7(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateInstallRecord(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x477e2a95u, 0xbcb6u, 0x5044u, 0xad3de4180efcf1beuL)
    }
}

private fun newRollbackUpdateTaskResult0(result: windows.management.update.cluster.UpdateTaskResult?, installRecords: Inspectable?): COpaquePointer = memScoped {
    val q1 = installRecords?.let { query(it.ptr, guidOf(0xf7d373c8u, 0xd6d9u, 0x5753u, 0x9abc4028149c5ba6uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRollbackUpdateTaskResultFactory_6(factory("Windows.Management.Update.Cluster.RollbackUpdateTaskResult", guidOf(0x2dbd5bc3u, 0xefdfu, 0x5046u, 0x895478981796f016uL)), result?.ptr, q1, out.ptr))
    out.value!!
}

private fun abiIScanUpdateTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScanUpdateTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScanUpdateTaskResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ScanUpdateTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, scanRecords: Inspectable?) : this(newScanUpdateTaskResult0(result, scanRecords))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScanUpdateTaskResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val scanRecords: windows.management.update.cluster.IVectorView_UpdateScanRecord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScanUpdateTaskResult_7(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateScanRecord(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24e9f302u, 0xa976u, 0x5148u, 0xb1095100ac1a50eduL)
    }
}

private fun newScanUpdateTaskResult0(result: windows.management.update.cluster.UpdateTaskResult?, scanRecords: Inspectable?): COpaquePointer = memScoped {
    val q1 = scanRecords?.let { query(it.ptr, guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIScanUpdateTaskResultFactory_6(factory("Windows.Management.Update.Cluster.ScanUpdateTaskResult", guidOf(0x12594ad2u, 0x5312u, 0x5f8au, 0x8fa22da4a34e3319uL)), result?.ptr, q1, out.ptr))
    out.value!!
}

private fun abiIStageUpdateTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UpdateStageRecord: CValue<GUID> get() = guidOf(0x98f1e843u, 0x11feu, 0x5752u, 0x8a025e564258fa60uL)

class IVectorView_UpdateStageRecord(ptr: COpaquePointer) : ComVector<windows.management.update.cluster.UpdateStageRecord?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.cluster.UpdateStageRecord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11744(ptr, index, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateStageRecord(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11745(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98f1e843u, 0x11feu, 0x5752u, 0x8a025e564258fa60uL)
    }
}

private fun abiIStageUpdateTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStageUpdateTaskResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class StageUpdateTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, stageRecords: Inspectable?) : this(newStageUpdateTaskResult0(result, stageRecords))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStageUpdateTaskResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val stageRecords: windows.management.update.cluster.IVectorView_UpdateStageRecord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStageUpdateTaskResult_7(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateStageRecord(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc926add1u, 0x335cu, 0x57f7u, 0x8dac1ce2fce65060uL)
    }
}

private fun newStageUpdateTaskResult0(result: windows.management.update.cluster.UpdateTaskResult?, stageRecords: Inspectable?): COpaquePointer = memScoped {
    val q1 = stageRecords?.let { query(it.ptr, guidOf(0x98f1e843u, 0x11feu, 0x5752u, 0x8a025e564258fa60uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStageUpdateTaskResultFactory_6(factory("Windows.Management.Update.Cluster.StageUpdateTaskResult", guidOf(0x2256548au, 0xf175u, 0x5143u, 0x888af49f27a34ed3uL)), result?.ptr, q1, out.ptr))
    out.value!!
}

private fun abiIUpdateCredential_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCredential_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCredential_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCredentialFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

class UpdateCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(status: Int, userName: String, password: String) : this(newUpdateCredential0(status, userName, password))
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateCredential_6(ptr, out.ptr))
        out.value
    }
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateCredential_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val password: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateCredential_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde6d09b1u, 0xbcdbu, 0x5d6du, 0x9d467250b853fffeuL)
    }
}

private fun newUpdateCredential0(status: Int, userName: String, password: String): COpaquePointer = memScoped {
    val h1 = hstringOf(userName)
    val h2 = hstringOf(password)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateCredentialFactory_6(factory("Windows.Management.Update.Cluster.UpdateCredential", guidOf(0xe251a298u, 0x44b1u, 0x5455u, 0x8b445971bd516f09uL)), status, h1, h2, out.ptr))
    out.value!!
}

private fun abiIUpdateInstallRecord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallRecord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallRecord_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallRecord_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallRecordFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), address(a4))

class UpdateInstallRecord(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(updateId: String, isRebootRequired: Boolean, status: Int, failureMessage: String) : this(newUpdateInstallRecord0(updateId, isRebootRequired, status, failureMessage))
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallRecord_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isRebootRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateInstallRecord_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateInstallRecord_8(ptr, out.ptr))
        out.value
    }
    val failureMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateInstallRecord_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38118797u, 0xdc5du, 0x5727u, 0x89ff5b8a44b3f53buL)
    }
}

private fun newUpdateInstallRecord0(updateId: String, isRebootRequired: Boolean, status: Int, failureMessage: String): COpaquePointer = memScoped {
    val h0 = hstringOf(updateId)
    val h3 = hstringOf(failureMessage)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateInstallRecordFactory_6(factory("Windows.Management.Update.Cluster.UpdateInstallRecord", guidOf(0x9b6c54b5u, 0xd229u, 0x5147u, 0x9d6e16e47f2317dbuL)), h0, (if (isRebootRequired) 1 else 0).toUByte(), status, h3, out.ptr))
    out.value!!
}

private fun abiIUpdateOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateOperationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateOperationResultFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUpdateOperationResultFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

class UpdateOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(status: Int, reason: String) : this(newUpdateOperationResult0(status, reason))
    constructor(status: Int, reason: String, errorCode: Int) : this(newUpdateOperationResult1(status, reason, errorCode))
    val statusCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateOperationResult_6(ptr, out.ptr))
        out.value
    }
    val reason: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateOperationResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateOperationResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fc35275u, 0x3eb7u, 0x5785u, 0xbb320e37bb52cf41uL)
    }
}

private fun newUpdateOperationResult0(status: Int, reason: String): COpaquePointer = memScoped {
    val h1 = hstringOf(reason)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateOperationResultFactory_6(factory("Windows.Management.Update.Cluster.UpdateOperationResult", guidOf(0xff53c580u, 0xe92cu, 0x50a9u, 0x8811a057d5a2a523uL)), status, h1, out.ptr))
    out.value!!
}

private fun newUpdateOperationResult1(status: Int, reason: String, errorCode: Int): COpaquePointer = memScoped {
    val h1 = hstringOf(reason)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateOperationResultFactory_7(factory("Windows.Management.Update.Cluster.UpdateOperationResult", guidOf(0xff53c580u, 0xe92cu, 0x50a9u, 0x8811a057d5a2a523uL)), status, h1, errorCode, out.ptr))
    out.value!!
}

private fun abiIUpdatePendingOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdatePendingOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdatePendingOperationResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class UpdatePendingOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateOperationResult?, suggestedRecheckInterval: windows.foundation.TimeSpan) : this(newUpdatePendingOperationResult0(result, suggestedRecheckInterval))
    val result: windows.management.update.cluster.UpdateOperationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdatePendingOperationResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateOperationResult(it) }
    }
    val suggestedRecheckInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUpdatePendingOperationResult_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf83b557u, 0xe96au, 0x5f19u, 0x949299fc8bd83c5duL)
    }
}

private fun newUpdatePendingOperationResult0(result: windows.management.update.cluster.UpdateOperationResult?, suggestedRecheckInterval: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    suggestedRecheckInterval.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdatePendingOperationResultFactory_6(factory("Windows.Management.Update.Cluster.UpdatePendingOperationResult", guidOf(0x45a3b731u, 0xd513u, 0x5bafu, 0xbb4468b97a938308uL)), result?.ptr, byValue(s1, 8L), out.ptr))
    out.value!!
}

private fun abiIUpdatePluginVersionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdatePluginVersionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdatePluginVersionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdatePluginVersionInfoFactory_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class UpdatePluginVersionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(majorVersion: UInt, minorVersion: UInt, patchLevel: UInt) : this(newUpdatePluginVersionInfo0(majorVersion, minorVersion, patchLevel))
    val majorVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUpdatePluginVersionInfo_6(ptr, out.ptr))
        out.value
    }
    val minorVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUpdatePluginVersionInfo_7(ptr, out.ptr))
        out.value
    }
    val patchLevel: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUpdatePluginVersionInfo_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x901af2eu, 0xb340u, 0x5e7eu, 0x9898516fc96add89uL)
    }
}

private fun newUpdatePluginVersionInfo0(majorVersion: UInt, minorVersion: UInt, patchLevel: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdatePluginVersionInfoFactory_6(factory("Windows.Management.Update.Cluster.UpdatePluginVersionInfo", guidOf(0x56bb98ceu, 0x543cu, 0x59f2u, 0x810d4d2cf84ee40euL)), majorVersion, minorVersion, patchLevel, out.ptr))
    out.value!!
}

private fun abiIUpdateRecipeNodeValidationInfoRecord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateRecipeNodeValidationInfoRecord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateRecipeNodeValidationInfoRecord_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateRecipeNodeValidationInfoRecordFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class UpdateRecipeNodeValidationInfoRecord(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(nodeName: String, recipeValidationInfo: String, scanResults: Inspectable?) : this(newUpdateRecipeNodeValidationInfoRecord0(nodeName, recipeValidationInfo, scanResults))
    val nodeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateRecipeNodeValidationInfoRecord_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val recipeValidationInfo: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateRecipeNodeValidationInfoRecord_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val scanResults: windows.management.update.cluster.IVectorView_UpdateScanRecord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateRecipeNodeValidationInfoRecord_8(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateScanRecord(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55dfff15u, 0x5556u, 0x51c4u, 0x80c2af03f385d429uL)
    }
}

private fun newUpdateRecipeNodeValidationInfoRecord0(nodeName: String, recipeValidationInfo: String, scanResults: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(nodeName)
    val h1 = hstringOf(recipeValidationInfo)
    val q2 = scanResults?.let { query(it.ptr, guidOf(0x40677104u, 0x6feu, 0x5bf5u, 0xbb2cd69aa0fee0e4uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateRecipeNodeValidationInfoRecordFactory_6(factory("Windows.Management.Update.Cluster.UpdateRecipeNodeValidationInfoRecord", guidOf(0xe0fa2776u, 0xdd6cu, 0x5139u, 0xa93e23e2188921afuL)), h0, h1, q2, out.ptr))
    out.value!!
}

private fun abiIUpdateScanRecord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateScanRecord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateScanRecord_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateScanRecord_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateScanRecord_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateScanRecordFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

class UpdateScanRecord(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(updateId: String, updateTitle: String, updateDescription: String, isRebootRequired: Boolean, pluginSpecificData: String) : this(newUpdateScanRecord0(updateId, updateTitle, updateDescription, isRebootRequired, pluginSpecificData))
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateScanRecord_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updateTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateScanRecord_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updateDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateScanRecord_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isRebootRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateScanRecord_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val pluginSpecificData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateScanRecord_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc54af4fbu, 0xd316u, 0x5480u, 0x954fd1eb51961de5uL)
    }
}

private fun newUpdateScanRecord0(updateId: String, updateTitle: String, updateDescription: String, isRebootRequired: Boolean, pluginSpecificData: String): COpaquePointer = memScoped {
    val h0 = hstringOf(updateId)
    val h1 = hstringOf(updateTitle)
    val h2 = hstringOf(updateDescription)
    val h4 = hstringOf(pluginSpecificData)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateScanRecordFactory_6(factory("Windows.Management.Update.Cluster.UpdateScanRecord", guidOf(0xd9a3860eu, 0xa05au, 0x58c3u, 0xb36807bb350072d0uL)), h0, h1, h2, (if (isRebootRequired) 1 else 0).toUByte(), h4, out.ptr))
    out.value!!
}

private fun abiIUpdateStageRecord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateStageRecord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateStageRecord_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateStageRecord_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateStageRecordFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIUpdateStageRecordFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

class UpdateStageRecord(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(updateId: String, status: Int, failureMessage: String) : this(newUpdateStageRecord0(updateId, status, failureMessage))
    constructor(updateId: String, status: Int, failureMessage: String, updatedPluginSpecificData: String) : this(newUpdateStageRecord1(updateId, status, failureMessage, updatedPluginSpecificData))
    val updateId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateStageRecord_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateStageRecord_7(ptr, out.ptr))
        out.value
    }
    val failureMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateStageRecord_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val updatedPluginSpecificData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateStageRecord_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60d8edf9u, 0xeb18u, 0x59d1u, 0xbadb5d862f9352e9uL)
    }
}

private fun newUpdateStageRecord0(updateId: String, status: Int, failureMessage: String): COpaquePointer = memScoped {
    val h0 = hstringOf(updateId)
    val h2 = hstringOf(failureMessage)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateStageRecordFactory_6(factory("Windows.Management.Update.Cluster.UpdateStageRecord", guidOf(0xb5c12a84u, 0xebf5u, 0x505bu, 0x872f4de71fdda7e8uL)), h0, status, h2, out.ptr))
    out.value!!
}

private fun newUpdateStageRecord1(updateId: String, status: Int, failureMessage: String, updatedPluginSpecificData: String): COpaquePointer = memScoped {
    val h0 = hstringOf(updateId)
    val h2 = hstringOf(failureMessage)
    val h3 = hstringOf(updatedPluginSpecificData)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateStageRecordFactory_7(factory("Windows.Management.Update.Cluster.UpdateStageRecord", guidOf(0xb5c12a84u, 0xebf5u, 0x505bu, 0x872f4de71fdda7e8uL)), h0, status, h2, h3, out.ptr))
    out.value!!
}

private fun abiIUpdateTaskResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateTaskResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateTaskResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateTaskResultFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIUpdateTaskResultFactory_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

class UpdateTaskResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(succeeded: Boolean, reason: String) : this(newUpdateTaskResult0(succeeded, reason))
    constructor(succeeded: Boolean, reason: String, errorCode: Int) : this(newUpdateTaskResult1(succeeded, reason, errorCode))
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUpdateTaskResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val reason: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateTaskResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val errorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateTaskResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fdd9274u, 0x7686u, 0x5cb9u, 0x89e46d618ed3a47auL)
    }
}

private fun newUpdateTaskResult0(succeeded: Boolean, reason: String): COpaquePointer = memScoped {
    val h1 = hstringOf(reason)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateTaskResultFactory_6(factory("Windows.Management.Update.Cluster.UpdateTaskResult", guidOf(0xc5ae4ce3u, 0x7d1eu, 0x50bfu, 0xa64a95f34783fc8cuL)), (if (succeeded) 1 else 0).toUByte(), h1, out.ptr))
    out.value!!
}

private fun newUpdateTaskResult1(succeeded: Boolean, reason: String, errorCode: Int): COpaquePointer = memScoped {
    val h1 = hstringOf(reason)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateTaskResultFactory_7(factory("Windows.Management.Update.Cluster.UpdateTaskResult", guidOf(0xc5ae4ce3u, 0x7d1eu, 0x50bfu, 0xa64a95f34783fc8cuL)), (if (succeeded) 1 else 0).toUByte(), h1, errorCode, out.ptr))
    out.value!!
}

private fun abiIUpdateValidationLogMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateValidationLogMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateValidationLogMessageFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class UpdateValidationLogMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(severity: Int, message: String) : this(newUpdateValidationLogMessage0(severity, message))
    val severity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUpdateValidationLogMessage_6(ptr, out.ptr))
        out.value
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUpdateValidationLogMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e55bbd5u, 0x648fu, 0x584cu, 0x904dae6a053e80c8uL)
    }
}

private fun newUpdateValidationLogMessage0(severity: Int, message: String): COpaquePointer = memScoped {
    val h1 = hstringOf(message)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUpdateValidationLogMessageFactory_6(factory("Windows.Management.Update.Cluster.UpdateValidationLogMessage", guidOf(0x9005a873u, 0x4c0bu, 0x5c78u, 0xa433be5095b0226euL)), severity, h1, out.ptr))
    out.value!!
}

private fun abiIValidateAllNodesUpdateRecipeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidateAllNodesUpdateRecipeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UpdateValidationLogMessage: CValue<GUID> get() = guidOf(0x4f374506u, 0x49c2u, 0x5718u, 0x876c3d1df2990311uL)

class IVectorView_UpdateValidationLogMessage(ptr: COpaquePointer) : ComVector<windows.management.update.cluster.UpdateValidationLogMessage?>(ptr) {
    override operator fun get(index: UInt): windows.management.update.cluster.UpdateValidationLogMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11744(ptr, index, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateValidationLogMessage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11745(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f374506u, 0x49c2u, 0x5718u, 0x876c3d1df2990311uL)
    }
}

private fun abiIValidateAllNodesUpdateRecipeResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidateAllNodesUpdateRecipeResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

class ValidateAllNodesUpdateRecipeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, areUpdatesApproved: Boolean, validationMessages: Inspectable?) : this(newValidateAllNodesUpdateRecipeResult0(result, areUpdatesApproved, validationMessages))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValidateAllNodesUpdateRecipeResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val areUpdatesApproved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIValidateAllNodesUpdateRecipeResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val validationMessages: windows.management.update.cluster.IVectorView_UpdateValidationLogMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValidateAllNodesUpdateRecipeResult_8(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateValidationLogMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a6adcd4u, 0xb621u, 0x5ca6u, 0xb82e6ce96d2a3b93uL)
    }
}

private fun newValidateAllNodesUpdateRecipeResult0(result: windows.management.update.cluster.UpdateTaskResult?, areUpdatesApproved: Boolean, validationMessages: Inspectable?): COpaquePointer = memScoped {
    val q2 = validationMessages?.let { query(it.ptr, guidOf(0x4f374506u, 0x49c2u, 0x5718u, 0x876c3d1df2990311uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIValidateAllNodesUpdateRecipeResultFactory_6(factory("Windows.Management.Update.Cluster.ValidateAllNodesUpdateRecipeResult", guidOf(0xa73e76u, 0x643u, 0x5793u, 0xba1c6e7aa89fdba6uL)), result?.ptr, (if (areUpdatesApproved) 1 else 0).toUByte(), q2, out.ptr))
    out.value!!
}

private fun abiIValidateClusterEnvironmentResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidateClusterEnvironmentResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidateClusterEnvironmentResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidateClusterEnvironmentResultFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

class ValidateClusterEnvironmentResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(result: windows.management.update.cluster.UpdateTaskResult?, approvalStatus: Int, validationMessages: Inspectable?) : this(newValidateClusterEnvironmentResult0(result, approvalStatus, validationMessages))
    val result: windows.management.update.cluster.UpdateTaskResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValidateClusterEnvironmentResult_6(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.UpdateTaskResult(it) }
    }
    val approvalStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIValidateClusterEnvironmentResult_7(ptr, out.ptr))
        out.value
    }
    val validationMessages: windows.management.update.cluster.IVectorView_UpdateValidationLogMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValidateClusterEnvironmentResult_8(ptr, out.ptr))
        out.value?.let { windows.management.update.cluster.IVectorView_UpdateValidationLogMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4df22928u, 0x9fdeu, 0x5c16u, 0x961caab26f4a7780uL)
    }
}

private fun newValidateClusterEnvironmentResult0(result: windows.management.update.cluster.UpdateTaskResult?, approvalStatus: Int, validationMessages: Inspectable?): COpaquePointer = memScoped {
    val q2 = validationMessages?.let { query(it.ptr, guidOf(0x4f374506u, 0x49c2u, 0x5718u, 0x876c3d1df2990311uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIValidateClusterEnvironmentResultFactory_6(factory("Windows.Management.Update.Cluster.ValidateClusterEnvironmentResult", guidOf(0x9222e2a5u, 0x7106u, 0x5dc4u, 0x860e6634e47299fcuL)), result?.ptr, approvalStatus, q2, out.ptr))
    out.value!!
}

