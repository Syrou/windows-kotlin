@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.operationrecorder

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

fun OperationStart(OperationStartParams: CPointer<*>?): Int = proc(procs, 0, "ADVAPI32.dll", "OperationStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(OperationStartParams))

fun OperationStart(OperationStartParams: CValuesRef<*>?): Int = memScoped { OperationStart(OperationStartParams?.getPointer(this)) }

fun OperationEnd(OperationEndParams: CPointer<*>?): Int = proc(procs, 1, "ADVAPI32.dll", "OperationEnd").toCPointer<CFunction<(Long) -> Int>>()!!(address(OperationEndParams))

fun OperationEnd(OperationEndParams: CValuesRef<*>?): Int = memScoped { OperationEnd(OperationEndParams?.getPointer(this)) }

class OPERATION_END_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias OPERATION_END_PARAMETERS_FLAGS = UInt

const val OPERATION_END_DISCARD: UInt = 0x1u

typealias OPERATION_START_FLAGS = UInt

const val OPERATION_START_TRACE_CURRENT_THREAD: UInt = 0x1u

class OPERATION_START_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

