@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.applicationverifier

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

class AVRF_BACKTRACE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 8)

    var Depth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Index: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ReturnAddresses: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class AVRF_HANDLE_OPERATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var Handle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ThreadId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var OperationType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Spare0: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val BackTraceInformation: AVRF_BACKTRACE_INFORMATION get() = memberAt(24L)
}

class AVRF_HEAP_ALLOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var HeapHandle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var UserAllocation: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var UserAllocationSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Allocation: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var AllocationSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var UserAllocationState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var HeapState: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var HeapContext: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var BackTraceInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

const val AVRF_MAX_TRACES: UInt = 0x20u

fun VerifierEnumerateResource(Process: CPointer<*>?, Flags: UInt, ResourceType: UInt, ResourceCallback: CPointer<*>?, EnumerationContext: CPointer<*>?): UInt = proc(procs, 0, "verifier.dll", "VerifierEnumerateResource").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(Process), Flags.toInt(), ResourceType.toInt(), address(ResourceCallback), address(EnumerationContext)).toUInt()

fun VerifierEnumerateResource(Process: CValuesRef<*>?, Flags: UInt, ResourceType: UInt, ResourceCallback: CValuesRef<*>?, EnumerationContext: CValuesRef<*>?): UInt = memScoped { VerifierEnumerateResource(Process?.getPointer(this), Flags, ResourceType, ResourceCallback?.getPointer(this), EnumerationContext?.getPointer(this)) }

typealias VERIFIER_ENUM_RESOURCE_FLAGS = UInt

const val AVRF_ENUM_RESOURCES_FLAGS_DONT_RESOLVE_TRACES: UInt = 0x2u

const val AVRF_ENUM_RESOURCES_FLAGS_SUSPEND: UInt = 0x1u

typealias eAvrfResourceTypes = Int

const val AvrfResourceHeapAllocation: Int = 0

const val AvrfResourceHandleTrace: Int = 1

const val AvrfResourceMax: Int = 2

typealias eHANDLE_TRACE_OPERATIONS = Int

const val OperationDbUnused: Int = 0

const val OperationDbOPEN: Int = 1

const val OperationDbCLOSE: Int = 2

const val OperationDbBADREF: Int = 3

typealias eHeapAllocationState = Int

const val HeapFullPageHeap: Int = 1073741824

const val HeapMetadata: Int = -2147483648

const val HeapStateMask: Int = -65536

typealias eHeapEnumerationLevel = Int

const val HeapEnumerationEverything: Int = 0

const val HeapEnumerationStop: Int = -1

typealias eUserAllocationState = Int

const val AllocationStateUnknown: Int = 0

const val AllocationStateBusy: Int = 1

const val AllocationStateFree: Int = 2

