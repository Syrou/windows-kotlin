@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.setup

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAgentProvisioningProgressReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAgentProvisioningProgressReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAgentProvisioningProgressReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAgentProvisioningProgressReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_DeploymentWorkloadBatch: CValue<GUID> get() = guidOf(0xb1bd2b8u, 0xbbedu, 0x5d64u, 0x8712ee309a3bfad9uL)

private fun abiIVector_1_6_11397(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_11398(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DeploymentWorkloadBatch: CValue<GUID> get() = guidOf(0xd5be9795u, 0xa43cu, 0x597eu, 0xb02062ee328d2b56uL)

private fun abiIVectorView_1_6_11399(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_11400(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DeploymentWorkloadBatch(ptr: COpaquePointer) : ComVector<windows.management.setup.DeploymentWorkloadBatch?>(ptr) {
    override operator fun get(index: UInt): windows.management.setup.DeploymentWorkloadBatch? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11399(ptr, index, out.ptr))
        out.value?.let { windows.management.setup.DeploymentWorkloadBatch(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11400(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5be9795u, 0xa43cu, 0x597eu, 0xb02062ee328d2b56uL)
    }
}

private fun abiIVector_1_8_11401(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_11402(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_11403(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_11404(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_11405(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_11406(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_11407(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_DeploymentWorkloadBatch(ptr: COpaquePointer) : ComVector<windows.management.setup.DeploymentWorkloadBatch?>(ptr) {
    override operator fun get(index: UInt): windows.management.setup.DeploymentWorkloadBatch? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11397(ptr, index, out.ptr))
        out.value?.let { windows.management.setup.DeploymentWorkloadBatch(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11398(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.setup.IVectorView_DeploymentWorkloadBatch? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11401(ptr, out.ptr))
        out.value?.let { windows.management.setup.IVectorView_DeploymentWorkloadBatch(it) }
    }
    operator fun set(index: UInt, value0: windows.management.setup.DeploymentWorkloadBatch?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11402(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.management.setup.DeploymentWorkloadBatch?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11403(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11404(ptr, index))
        Unit
    }
    fun append(value0: windows.management.setup.DeploymentWorkloadBatch?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11405(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11406(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11407(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1bd2b8u, 0xbbedu, 0x5d64u, 0x8712ee309a3bfad9uL)
    }
}

private fun abiIAgentProvisioningProgressReport_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAgentProvisioningProgressReport_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AgentProvisioningProgressReport(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Management.Setup.AgentProvisioningProgressReport"))
    var state: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAgentProvisioningProgressReport_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAgentProvisioningProgressReport_7(ptr, value))
        }
    var progressPercentage: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAgentProvisioningProgressReport_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAgentProvisioningProgressReport_9(ptr, value))
        }
    var estimatedTimeRemaining: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAgentProvisioningProgressReport_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAgentProvisioningProgressReport_11(ptr, byValue(s0, 8L)))
        }
    var displayProgress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAgentProvisioningProgressReport_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAgentProvisioningProgressReport_13(ptr, h0))
        }
    var displayProgressSecondary: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAgentProvisioningProgressReport_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAgentProvisioningProgressReport_15(ptr, h0))
        }
    val batches: windows.management.setup.IVector_DeploymentWorkloadBatch? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAgentProvisioningProgressReport_16(ptr, out.ptr))
        out.value?.let { windows.management.setup.IVector_DeploymentWorkloadBatch(it) }
    }
    var currentBatchIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAgentProvisioningProgressReport_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAgentProvisioningProgressReport_18(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5097398au, 0x70ccu, 0x5181u, 0xa7afd31c167323d1uL)
    }
}

object DeploymentAgentProgressState {
    const val NotStarted: Int = 0
    const val Initializing: Int = 1
    const val InProgress: Int = 2
    const val Completed: Int = 3
    const val ErrorOccurred: Int = 4
    const val RebootRequired: Int = 5
    const val Canceled: Int = 6
}

object DeploymentSessionConnectionChange {
    const val NoChange: Int = 0
    const val HostConnectionLost: Int = 1
    const val HostConnectionRestored: Int = 2
    const val AgentConnectionLost: Int = 3
    const val AgentConnectionRestored: Int = 4
    const val InternetConnectionLost: Int = 5
    const val InternetConnectionRestored: Int = 6
}

private fun abiIDeploymentSessionConnectionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentSessionConnectionChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeploymentSessionConnectionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentSessionConnectionChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val change: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeploymentSessionConnectionChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d40c631u, 0x6e4bu, 0x5d59u, 0x92f80de54c2a3c6buL)
    }
}

private fun abiIDeploymentSessionHeartbeatRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentSessionHeartbeatRequestedEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DeploymentSessionHeartbeatRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeploymentSessionHeartbeatRequestedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeploymentSessionHeartbeatRequestedEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d81fa0u, 0x1036u, 0x58e6u, 0xb63bfe343c45005fuL)
    }
}

object DeploymentSessionStateChange {
    const val NoChange: Int = 0
    const val CancelRequestedByUser: Int = 1
    const val RetryRequestedByUser: Int = 2
}

private fun abiIDeploymentSessionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentSessionStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeploymentSessionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentSessionStateChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val change: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeploymentSessionStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbd3b7f3u, 0x88cbu, 0x5703u, 0xb8a50218de8fed81uL)
    }
}

private fun abiIDeploymentWorkload_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_11420(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_11420(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIDeploymentWorkload_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeploymentWorkload_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeploymentWorkload_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkload_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkloadFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DeploymentWorkload(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String) : this(newDeploymentWorkload0(id))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayFriendlyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkload_8(ptr, h0))
        }
    var startTime: windows.management.setup.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_9(ptr, out.ptr))
        out.value?.let { windows.management.setup.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIDeploymentWorkload_10(ptr, q0))
        }
    var endTime: windows.management.setup.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_11(ptr, out.ptr))
        out.value?.let { windows.management.setup.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIDeploymentWorkload_12(ptr, q0))
        }
    var errorCode: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDeploymentWorkload_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeploymentWorkload_14(ptr, value))
        }
    var errorMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkload_16(ptr, h0))
        }
    var possibleCause: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkload_18(ptr, h0))
        }
    var possibleResolution: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_19(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkload_20(ptr, h0))
        }
    var state: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeploymentWorkload_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeploymentWorkload_22(ptr, value))
        }
    var stateDetails: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkload_23(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkload_24(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cefd3d4u, 0x456cu, 0x50d1u, 0x9312cc5c818fc12euL)
    }
}

private fun newDeploymentWorkload0(id: String): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDeploymentWorkloadFactory_6(factory("Windows.Management.Setup.DeploymentWorkload", guidOf(0x41426c72u, 0x22a3u, 0x5339u, 0xbdf151268169aa61uL)), h0, out.ptr))
    out.value!!
}

private fun abiIDeploymentWorkloadBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkloadBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkloadBatch_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_DeploymentWorkload: CValue<GUID> get() = guidOf(0x61b531b2u, 0xc040u, 0x5f95u, 0x94237fe1aab69d8duL)

val IID_IVectorView_DeploymentWorkload: CValue<GUID> get() = guidOf(0x55013416u, 0xd0b5u, 0x544eu, 0xb16d95fcdb395f76uL)

class IVectorView_DeploymentWorkload(ptr: COpaquePointer) : ComVector<windows.management.setup.DeploymentWorkload?>(ptr) {
    override operator fun get(index: UInt): windows.management.setup.DeploymentWorkload? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_11399(ptr, index, out.ptr))
        out.value?.let { windows.management.setup.DeploymentWorkload(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_11400(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55013416u, 0xd0b5u, 0x544eu, 0xb16d95fcdb395f76uL)
    }
}

class IVector_DeploymentWorkload(ptr: COpaquePointer) : ComVector<windows.management.setup.DeploymentWorkload?>(ptr) {
    override operator fun get(index: UInt): windows.management.setup.DeploymentWorkload? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_11397(ptr, index, out.ptr))
        out.value?.let { windows.management.setup.DeploymentWorkload(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_11398(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.management.setup.IVectorView_DeploymentWorkload? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_11401(ptr, out.ptr))
        out.value?.let { windows.management.setup.IVectorView_DeploymentWorkload(it) }
    }
    operator fun set(index: UInt, value0: windows.management.setup.DeploymentWorkload?): Unit = memScoped {
        checkHresult(abiIVector_1_10_11402(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.management.setup.DeploymentWorkload?): Unit = memScoped {
        checkHresult(abiIVector_1_11_11403(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_11404(ptr, index))
        Unit
    }
    fun append(value0: windows.management.setup.DeploymentWorkload?): Unit = memScoped {
        checkHresult(abiIVector_1_13_11405(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_11406(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_11407(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61b531b2u, 0xc040u, 0x5f95u, 0x94237fe1aab69d8duL)
    }
}

private fun abiIDeploymentWorkloadBatch_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeploymentWorkloadBatchFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class DeploymentWorkloadBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: UInt) : this(newDeploymentWorkloadBatch0(id))
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDeploymentWorkloadBatch_6(ptr, out.ptr))
        out.value
    }
    var displayCategoryTitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkloadBatch_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeploymentWorkloadBatch_8(ptr, h0))
        }
    val batchWorkloads: windows.management.setup.IVector_DeploymentWorkload? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeploymentWorkloadBatch_9(ptr, out.ptr))
        out.value?.let { windows.management.setup.IVector_DeploymentWorkload(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e56e3dfu, 0xb9c0u, 0x5feeu, 0xba3fe89d800a9bf2uL)
    }
}

private fun newDeploymentWorkloadBatch0(id: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDeploymentWorkloadBatchFactory_6(factory("Windows.Management.Setup.DeploymentWorkloadBatch", guidOf(0xd0209697u, 0x9560u, 0x5a05u, 0xbdf6f1af535cb0d4uL)), id, out.ptr))
    out.value!!
}

object DeploymentWorkloadState {
    const val NotStarted: Int = 0
    const val InProgress: Int = 1
    const val Completed: Int = 2
    const val Failed: Int = 3
    const val Canceled: Int = 4
    const val Skipped: Int = 5
    const val Uninstalled: Int = 6
    const val RebootRequired: Int = 7
}

private fun abiIDevicePreparationExecutionContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePreparationExecutionContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val context: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePreparationExecutionContext_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f221bu, 0x2484u, 0x5e81u, 0xa4e783f6caf19dc4uL)
    }
}

private fun abiIMachineProvisioningProgressReporter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMachineProvisioningProgressReporter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMachineProvisioningProgressReporter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DevicePreparationExecutionContext: CValue<GUID> get() = guidOf(0x7275b4feu, 0xba33u, 0x55bdu, 0x830f470f0f6d9a78uL)

private fun abiIMachineProvisioningProgressReporter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMachineProvisioningProgressReporterStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MachineProvisioningProgressReporter(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionConnection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMachineProvisioningProgressReporter_7(ptr, out.ptr))
        out.value
    }
    val sessionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMachineProvisioningProgressReporter_8(ptr, out.ptr))
        out.value
    }
    fun onSessionStateChanged(handler: (windows.management.setup.MachineProvisioningProgressReporter?, windows.management.setup.DeploymentSessionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xb0ab7b86u, 0xbb33u, 0x5a2cu, 0x941761dc56e65665uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.setup.MachineProvisioningProgressReporter(it) }
            val p1 = lent(a1) { windows.management.setup.DeploymentSessionStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSessionConnectionChanged(handler: (windows.management.setup.MachineProvisioningProgressReporter?, windows.management.setup.DeploymentSessionConnectionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x3091fe0bu, 0x29c3u, 0x596cu, 0xbae3aca1aed1a4dcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.management.setup.MachineProvisioningProgressReporter(it) }
            val p1 = lent(a1) { windows.management.setup.DeploymentSessionConnectionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun reportProgress(updateReport: windows.management.setup.AgentProvisioningProgressReport?): Unit = memScoped {
        checkHresult(abiIMachineProvisioningProgressReporter_13(ptr, updateReport?.ptr))
        Unit
    }
    suspend fun getDevicePreparationExecutionContextAsync(): windows.management.setup.DevicePreparationExecutionContext? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMachineProvisioningProgressReporter_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc28c0ea5u, 0xd507u, 0x55d2u, 0x867ea92213e563beuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.management.setup.DevicePreparationExecutionContext(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebd8677fu, 0xdfd2u, 0x59dau, 0xac3d753ee1667cbbuL)
        fun getForLaunchUri(launchUri: windows.foundation.Uri?, heartbeatHandler: (windows.management.setup.DeploymentSessionHeartbeatRequestedEventArgs?) -> Unit): windows.management.setup.MachineProvisioningProgressReporter? = memScoped {
            val d1 = delegate1(guidOf(0xc94a770bu, 0x5b05u, 0x4595u, 0x9e6979070484377euL)) { a0 ->
                val p0 = lent(a0) { windows.management.setup.DeploymentSessionHeartbeatRequestedEventArgs(it) }
                heartbeatHandler(p0)
                p0?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMachineProvisioningProgressReporterStatics_6(factory("Windows.Management.Setup.MachineProvisioningProgressReporter", guidOf(0x77682c17u, 0x5da3u, 0x51fcu, 0xa042c7b53458ddb5uL)), launchUri?.ptr, d1, out.ptr))
            out.value?.let { windows.management.setup.MachineProvisioningProgressReporter(it) }
        }
    
    }
}

