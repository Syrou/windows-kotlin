@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.diagnostics.tracereporting

import kotlinx.cinterop.*
import windows.runtime.*

object PlatformDiagnosticActionState {
    const val Success: Int = 0
    const val FreeNetworkNotAvailable: Int = 1
    const val ACPowerNotAvailable: Int = 2
}

private fun abiIPlatformDiagnosticActionsStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: UByte, a4: UByte, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

val IID_IVectorView_Guid: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)

private fun abiIVectorView_1_7_19987(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Guid(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19987(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)
    }
}

private fun abiIPlatformDiagnosticActionsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticActionsStatics_10(self: COpaquePointer?, a0: UInt, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIPlatformDiagnosticActionsStatics_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_PlatformDiagnosticTraceInfo: CValue<GUID> get() = guidOf(0x8f1b3397u, 0x4dc3u, 0x5b72u, 0x91fa0fdc915d950cuL)

private fun abiIVectorView_1_6_19991(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IVectorView_PlatformDiagnosticTraceInfo(ptr: COpaquePointer) : ComVector<windows.system.diagnostics.tracereporting.PlatformDiagnosticTraceInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.diagnostics.tracereporting.PlatformDiagnosticTraceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19991(ptr, index, out.ptr))
        out.value?.let { windows.system.diagnostics.tracereporting.PlatformDiagnosticTraceInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19987(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1b3397u, 0x4dc3u, 0x5b72u, 0x91fa0fdc915d950cuL)
    }
}

private fun abiIPlatformDiagnosticActionsStatics_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PlatformDiagnosticActions(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun downloadLatestSettingsForNamespace(partner: String, feature: String, isScenarioNamespace: Boolean, downloadOverCostedNetwork: Boolean, downloadOverBattery: Boolean): Int = memScoped {
            val h0 = hstringOf(partner)
            val h1 = hstringOf(feature)
            val out = alloc<IntVar>()
            checkHresult(abiIPlatformDiagnosticActionsStatics_8(factory("Windows.System.Diagnostics.TraceReporting.PlatformDiagnosticActions", guidOf(0xc1145cfau, 0x9292u, 0x4267u, 0x890a9ea3ed072312uL)), h0, h1, (if (isScenarioNamespace) 1 else 0).toUByte(), (if (downloadOverCostedNetwork) 1 else 0).toUByte(), (if (downloadOverBattery) 1 else 0).toUByte(), out.ptr))
            out.value
        }
    
        fun getActiveScenarioList(): windows.system.diagnostics.tracereporting.IVectorView_Guid? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlatformDiagnosticActionsStatics_9(factory("Windows.System.Diagnostics.TraceReporting.PlatformDiagnosticActions", guidOf(0xc1145cfau, 0x9292u, 0x4267u, 0x890a9ea3ed072312uL)), out.ptr))
            out.value?.let { windows.system.diagnostics.tracereporting.IVectorView_Guid(it) }
        }
    
        fun forceUpload(latency: UInt, uploadOverCostedNetwork: Boolean, uploadOverBattery: Boolean): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPlatformDiagnosticActionsStatics_10(factory("Windows.System.Diagnostics.TraceReporting.PlatformDiagnosticActions", guidOf(0xc1145cfau, 0x9292u, 0x4267u, 0x890a9ea3ed072312uL)), latency, (if (uploadOverCostedNetwork) 1 else 0).toUByte(), (if (uploadOverBattery) 1 else 0).toUByte(), out.ptr))
            out.value
        }
    
        fun getActiveTraceRuntime(slotType: Int): windows.system.diagnostics.tracereporting.PlatformDiagnosticTraceRuntimeInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlatformDiagnosticActionsStatics_12(factory("Windows.System.Diagnostics.TraceReporting.PlatformDiagnosticActions", guidOf(0xc1145cfau, 0x9292u, 0x4267u, 0x890a9ea3ed072312uL)), slotType, out.ptr))
            out.value?.let { windows.system.diagnostics.tracereporting.PlatformDiagnosticTraceRuntimeInfo(it) }
        }
    
        fun getKnownTraceList(slotType: Int): windows.system.diagnostics.tracereporting.IVectorView_PlatformDiagnosticTraceInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlatformDiagnosticActionsStatics_13(factory("Windows.System.Diagnostics.TraceReporting.PlatformDiagnosticActions", guidOf(0xc1145cfau, 0x9292u, 0x4267u, 0x890a9ea3ed072312uL)), slotType, out.ptr))
            out.value?.let { windows.system.diagnostics.tracereporting.IVectorView_PlatformDiagnosticTraceInfo(it) }
        }
    
    }
}

object PlatformDiagnosticEscalationType {
    const val OnCompletion: Int = 0
    const val OnFailure: Int = 1
}

object PlatformDiagnosticEventBufferLatencies {
    const val Normal: Int = 1
    const val CostDeferred: Int = 2
    const val Realtime: Int = 4
}

private fun abiIPlatformDiagnosticTraceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticTraceInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticTraceInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticTraceInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticTraceInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlatformDiagnosticTraceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val profileHash: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPlatformDiagnosticTraceInfo_7(ptr, out.ptr))
        out.value
    }
    val isExclusive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlatformDiagnosticTraceInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAutoLogger: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPlatformDiagnosticTraceInfo_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxTraceDurationFileTime: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIPlatformDiagnosticTraceInfo_10(ptr, out.ptr))
        out.value
    }
    val priority: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlatformDiagnosticTraceInfo_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf870ed97u, 0xd597u, 0x4bf7u, 0x88dccf5c7dc2a1d2uL)
    }
}

object PlatformDiagnosticTracePriority {
    const val Normal: Int = 0
    const val UserElevated: Int = 1
}

private fun abiIPlatformDiagnosticTraceRuntimeInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticTraceRuntimeInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlatformDiagnosticTraceRuntimeInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val runtimeFileTime: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIPlatformDiagnosticTraceRuntimeInfo_6(ptr, out.ptr))
        out.value
    }
    val etwRuntimeFileTime: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIPlatformDiagnosticTraceRuntimeInfo_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d4d5e2du, 0x1d8u, 0x4768u, 0x85541eb1ca610986uL)
    }
}

object PlatformDiagnosticTraceSlotState {
    const val NotRunning: Int = 0
    const val Running: Int = 1
    const val Throttled: Int = 2
}

object PlatformDiagnosticTraceSlotType {
    const val Alternative: Int = 0
    const val AlwaysOn: Int = 1
    const val Mini: Int = 2
}

