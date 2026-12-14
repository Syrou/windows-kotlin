@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDiagnosticActionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiagnosticActionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DiagnosticActionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDiagnosticActionResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val results: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDiagnosticActionResult_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc265a296u, 0xe73bu, 0x4097u, 0xb28f3442f03dd831uL)
    }
}

object DiagnosticActionState {
    const val Initializing: Int = 0
    const val Downloading: Int = 1
    const val VerifyingTrust: Int = 2
    const val Detecting: Int = 3
    const val Resolving: Int = 4
    const val VerifyingResolution: Int = 5
    const val Executing: Int = 6
}

val IID_IAsyncOperationWithProgress_DiagnosticActionResult_DiagnosticActionState: CValue<GUID> get() = guidOf(0xbb5d493eu, 0x74e9u, 0x57a1u, 0x8c4c923e0dc4565buL)

private fun abiIDiagnosticInvoker_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiagnosticInvoker2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiagnosticInvokerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiagnosticInvokerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiagnosticInvokerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DiagnosticInvoker(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun runDiagnosticActionAsync(context: windows.data.json.JsonObject?): windows.system.diagnostics.DiagnosticActionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticInvoker_6(ptr, context?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x390b0091u, 0xcaf7u, 0x5b64u, 0x839d4990ae7f753cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.system.diagnostics.DiagnosticActionResult(it) }
            }
        }
    }
    suspend fun runDiagnosticActionFromStringAsync(context: String): windows.system.diagnostics.DiagnosticActionResult? {
        val operation = memScoped {
            val h0 = hstringOf(context)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticInvoker2_6(query(this@DiagnosticInvoker.ptr, guidOf(0xe3bf945cu, 0x155au, 0x4b52u, 0xa8ec070c44f95000uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x390b0091u, 0xcaf7u, 0x5b64u, 0x839d4990ae7f753cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.system.diagnostics.DiagnosticActionResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x187b270au, 0x2e3u, 0x4f86u, 0x84fcfdd892b5940fuL)
        fun getDefault(): windows.system.diagnostics.DiagnosticInvoker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticInvokerStatics_6(factory("Windows.System.Diagnostics.DiagnosticInvoker", guidOf(0x5cfad8deu, 0xf15cu, 0x4554u, 0xa813c113c3881b09uL)), out.ptr))
            out.value?.let { windows.system.diagnostics.DiagnosticInvoker(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.system.diagnostics.DiagnosticInvoker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticInvokerStatics_7(factory("Windows.System.Diagnostics.DiagnosticInvoker", guidOf(0x5cfad8deu, 0xf15cu, 0x4554u, 0xa813c113c3881b09uL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.diagnostics.DiagnosticInvoker(it) }
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDiagnosticInvokerStatics_8(factory("Windows.System.Diagnostics.DiagnosticInvoker", guidOf(0x5cfad8deu, 0xf15cu, 0x4554u, 0xa813c113c3881b09uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIProcessCpuUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessCpuUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getReport(): windows.system.diagnostics.ProcessCpuUsageReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessCpuUsage_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessCpuUsageReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbb2472u, 0xc8bfu, 0x423au, 0xa810b559ae4354e2uL)
    }
}

private fun abiIProcessCpuUsageReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessCpuUsageReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessCpuUsageReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val kernelTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProcessCpuUsageReport_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val userTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProcessCpuUsageReport_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a6d9cacu, 0x3987u, 0x4e2fu, 0xa1196b5fa214f1b4uL)
    }
}

private fun abiIProcessDiagnosticInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AppDiagnosticInfo: CValue<GUID> get() = guidOf(0x9cffa2c3u, 0x7eebu, 0x599cu, 0xb94dc794b11f807fuL)

private fun abiIVector_1_6_19916(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19917(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppDiagnosticInfo: CValue<GUID> get() = guidOf(0xb0c2c7a4u, 0x78bau, 0x50fdu, 0x84fe00e02a6c1d42uL)

private fun abiIVectorView_1_6_19918(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19919(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.AppDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19918(ptr, index, out.ptr))
        out.value?.let { windows.system.AppDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19919(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0c2c7a4u, 0x78bau, 0x50fdu, 0x84fe00e02a6c1d42uL)
    }
}

private fun abiIVector_1_8_19920(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19921(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19922(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19923(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19924(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19925(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19926(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AppDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.AppDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19916(ptr, index, out.ptr))
        out.value?.let { windows.system.AppDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19917(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.diagnostics.IVectorView_AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19920(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.IVectorView_AppDiagnosticInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19921(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19922(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19923(ptr, index))
        Unit
    }
    fun append(value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19924(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19925(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19926(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cffa2c3u, 0x7eebu, 0x599cu, 0xb94dc794b11f807fuL)
    }
}

private fun abiIProcessDiagnosticInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ProcessDiagnosticInfo: CValue<GUID> get() = guidOf(0x74ab2473u, 0x9624u, 0x5a06u, 0x90256d91e622bf8euL)

class IVectorView_ProcessDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.diagnostics.ProcessDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.diagnostics.ProcessDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19918(ptr, index, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19919(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74ab2473u, 0x9624u, 0x5a06u, 0x90256d91e622bf8euL)
    }
}

private fun abiIProcessDiagnosticInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiagnosticInfoStatics2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ProcessDiagnosticInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val processId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIProcessDiagnosticInfo_6(ptr, out.ptr))
        out.value
    }
    val executableFileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val parent: windows.system.diagnostics.ProcessDiagnosticInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo_8(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
    }
    val processStartTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProcessDiagnosticInfo_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val diskUsage: windows.system.diagnostics.ProcessDiskUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo_10(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiskUsage(it) }
    }
    val memoryUsage: windows.system.diagnostics.ProcessMemoryUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo_11(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessMemoryUsage(it) }
    }
    val cpuUsage: windows.system.diagnostics.ProcessCpuUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo_12(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessCpuUsage(it) }
    }
    fun getAppDiagnosticInfos(): windows.system.diagnostics.IVector_AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiagnosticInfo2_6(query(this@ProcessDiagnosticInfo.ptr, guidOf(0x9558cb1au, 0x3d0bu, 0x49ecu, 0xab704f7a112805deuL)), out.ptr))
        out.value?.let { windows.system.diagnostics.IVector_AppDiagnosticInfo(it) }
    }
    val isPackaged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProcessDiagnosticInfo2_7(query(this@ProcessDiagnosticInfo.ptr, guidOf(0x9558cb1au, 0x3d0bu, 0x49ecu, 0xab704f7a112805deuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe830b04bu, 0x300eu, 0x4ee6u, 0xa0ab5b5f5231b434uL)
        fun getForProcesses(): windows.system.diagnostics.IVectorView_ProcessDiagnosticInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProcessDiagnosticInfoStatics_6(factory("Windows.System.Diagnostics.ProcessDiagnosticInfo", guidOf(0x2f41b260u, 0xb49fu, 0x428cu, 0xaa0e84744f49ca95uL)), out.ptr))
            out.value?.let { windows.system.diagnostics.IVectorView_ProcessDiagnosticInfo(it) }
        }
    
        fun getForCurrentProcess(): windows.system.diagnostics.ProcessDiagnosticInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProcessDiagnosticInfoStatics_7(factory("Windows.System.Diagnostics.ProcessDiagnosticInfo", guidOf(0x2f41b260u, 0xb49fu, 0x428cu, 0xaa0e84744f49ca95uL)), out.ptr))
            out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
        }
    
        fun tryGetForProcessId(processId: UInt): windows.system.diagnostics.ProcessDiagnosticInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProcessDiagnosticInfoStatics2_6(factory("Windows.System.Diagnostics.ProcessDiagnosticInfo", guidOf(0x4a869897u, 0x9899u, 0x4a44u, 0xa29b091663be09b6uL)), processId, out.ptr))
            out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
        }
    
    }
}

private fun abiIProcessDiskUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessDiskUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getReport(): windows.system.diagnostics.ProcessDiskUsageReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessDiskUsage_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiskUsageReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ad78bfdu, 0x7e51u, 0x4e53u, 0xbfaa5a6ee1aabbf8uL)
    }
}

private fun abiIProcessDiskUsageReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiskUsageReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiskUsageReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiskUsageReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiskUsageReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDiskUsageReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessDiskUsageReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val readOperationCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_6(ptr, out.ptr))
        out.value
    }
    val writeOperationCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_7(ptr, out.ptr))
        out.value
    }
    val otherOperationCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_8(ptr, out.ptr))
        out.value
    }
    val bytesReadCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_9(ptr, out.ptr))
        out.value
    }
    val bytesWrittenCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_10(ptr, out.ptr))
        out.value
    }
    val otherBytesCount: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIProcessDiskUsageReport_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x401627fdu, 0x535du, 0x4c1fu, 0x81b8da54e1be635euL)
    }
}

private fun abiIProcessMemoryUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessMemoryUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getReport(): windows.system.diagnostics.ProcessMemoryUsageReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessMemoryUsage_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessMemoryUsageReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf50b229bu, 0x827cu, 0x42b7u, 0xb07c0e32627e6b3euL)
    }
}

private fun abiIProcessMemoryUsageReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryUsageReport_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessMemoryUsageReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val nonPagedPoolSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_6(ptr, out.ptr))
        out.value
    }
    val pageFaultCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIProcessMemoryUsageReport_7(ptr, out.ptr))
        out.value
    }
    val pageFileSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_8(ptr, out.ptr))
        out.value
    }
    val pagedPoolSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_9(ptr, out.ptr))
        out.value
    }
    val peakNonPagedPoolSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_10(ptr, out.ptr))
        out.value
    }
    val peakPageFileSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_11(ptr, out.ptr))
        out.value
    }
    val peakPagedPoolSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_12(ptr, out.ptr))
        out.value
    }
    val peakVirtualMemorySizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_13(ptr, out.ptr))
        out.value
    }
    val peakWorkingSetSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_14(ptr, out.ptr))
        out.value
    }
    val privatePageCount: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_15(ptr, out.ptr))
        out.value
    }
    val virtualMemorySizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_16(ptr, out.ptr))
        out.value
    }
    val workingSetSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryUsageReport_17(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2c77cbau, 0x1951u, 0x4685u, 0x85327e749ecf8eebuL)
    }
}

private fun abiISystemCpuUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemCpuUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getReport(): windows.system.diagnostics.SystemCpuUsageReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemCpuUsage_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.SystemCpuUsageReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6037b3acu, 0x2d6u, 0x4234u, 0x83627fe3adc81f5fuL)
    }
}

private fun abiISystemCpuUsageReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemCpuUsageReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemCpuUsageReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemCpuUsageReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val kernelTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemCpuUsageReport_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val userTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemCpuUsageReport_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val idleTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemCpuUsageReport_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c26d0b2u, 0x9483u, 0x4f62u, 0xab5782b29d9719b8uL)
    }
}

private fun abiISystemDiagnosticInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDiagnosticInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDiagnosticInfoStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISystemDiagnosticInfoStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemDiagnosticInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemDiagnosticInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val memoryUsage: windows.system.diagnostics.SystemMemoryUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDiagnosticInfo_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.SystemMemoryUsage(it) }
    }
    val cpuUsage: windows.system.diagnostics.SystemCpuUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemDiagnosticInfo_7(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.SystemCpuUsage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa290fe05u, 0xdff3u, 0x407fu, 0x9a1b0b2b317ca800uL)
        fun isArchitectureSupported(type: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISystemDiagnosticInfoStatics2_6(factory("Windows.System.Diagnostics.SystemDiagnosticInfo", guidOf(0x79ded189u, 0x6af9u, 0x4da9u, 0xa42215f73255b3ebuL)), type, out.ptr))
            out.value.toInt() != 0
        }
    
        val preferredArchitecture: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISystemDiagnosticInfoStatics2_7(factory("Windows.System.Diagnostics.SystemDiagnosticInfo", guidOf(0x79ded189u, 0x6af9u, 0x4da9u, 0xa42215f73255b3ebuL)), out.ptr))
            out.value
        }
    
        fun getForCurrentSystem(): windows.system.diagnostics.SystemDiagnosticInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemDiagnosticInfoStatics_6(factory("Windows.System.Diagnostics.SystemDiagnosticInfo", guidOf(0xd404ac21u, 0xfc7du, 0x45f0u, 0x9a3f39203aed9f7euL)), out.ptr))
            out.value?.let { windows.system.diagnostics.SystemDiagnosticInfo(it) }
        }
    
    }
}

private fun abiISystemMemoryUsage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMemoryUsage(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getReport(): windows.system.diagnostics.SystemMemoryUsageReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemMemoryUsage_6(ptr, out.ptr))
        out.value?.let { windows.system.diagnostics.SystemMemoryUsageReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17ffc595u, 0x1702u, 0x49cfu, 0xaa272f0a32591404uL)
    }
}

private fun abiISystemMemoryUsageReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMemoryUsageReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMemoryUsageReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemMemoryUsageReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val totalPhysicalSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemMemoryUsageReport_6(ptr, out.ptr))
        out.value
    }
    val availableSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemMemoryUsageReport_7(ptr, out.ptr))
        out.value
    }
    val committedSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemMemoryUsageReport_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38663c87u, 0x2a9fu, 0x403au, 0xbd192cf3e8169500uL)
    }
}

