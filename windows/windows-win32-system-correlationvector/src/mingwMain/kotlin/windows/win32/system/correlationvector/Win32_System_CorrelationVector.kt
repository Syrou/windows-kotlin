@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.correlationvector

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

const val RTL_CORRELATION_VECTOR_STRING_LENGTH: UInt = 0x81u

const val RTL_CORRELATION_VECTOR_V1_PREFIX_LENGTH: UInt = 0x10u

const val RTL_CORRELATION_VECTOR_V1_LENGTH: UInt = 0x40u

const val RTL_CORRELATION_VECTOR_V2_PREFIX_LENGTH: UInt = 0x16u

const val RTL_CORRELATION_VECTOR_V2_LENGTH: UInt = 0x80u

fun RtlInitializeCorrelationVector(CorrelationVector: CPointer<*>?, Version: Int, Guid: CPointer<*>?): UInt = proc(procs, 0, "ntdll.dll", "RtlInitializeCorrelationVector").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(CorrelationVector), Version, address(Guid)).toUInt()

fun RtlInitializeCorrelationVector(CorrelationVector: CValuesRef<*>?, Version: Int, Guid: CValuesRef<*>?): UInt = memScoped { RtlInitializeCorrelationVector(CorrelationVector?.getPointer(this), Version, Guid?.getPointer(this)) }

fun RtlIncrementCorrelationVector(CorrelationVector: CPointer<*>?): UInt = proc(procs, 1, "ntdll.dll", "RtlIncrementCorrelationVector").toCPointer<CFunction<(Long) -> Int>>()!!(address(CorrelationVector)).toUInt()

fun RtlIncrementCorrelationVector(CorrelationVector: CValuesRef<*>?): UInt = memScoped { RtlIncrementCorrelationVector(CorrelationVector?.getPointer(this)) }

fun RtlExtendCorrelationVector(CorrelationVector: CPointer<*>?): UInt = proc(procs, 2, "ntdll.dll", "RtlExtendCorrelationVector").toCPointer<CFunction<(Long) -> Int>>()!!(address(CorrelationVector)).toUInt()

fun RtlExtendCorrelationVector(CorrelationVector: CValuesRef<*>?): UInt = memScoped { RtlExtendCorrelationVector(CorrelationVector?.getPointer(this)) }

fun RtlValidateCorrelationVector(Vector: CPointer<*>?): UInt = proc(procs, 3, "ntdll.dll", "RtlValidateCorrelationVector").toCPointer<CFunction<(Long) -> Int>>()!!(address(Vector)).toUInt()

fun RtlValidateCorrelationVector(Vector: CValuesRef<*>?): UInt = memScoped { RtlValidateCorrelationVector(Vector?.getPointer(this)) }

class CORRELATION_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(130, 1)

    var Version: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    val Vector: CPointer<ByteVar> get() = arrayMemberAt(1L)
}

