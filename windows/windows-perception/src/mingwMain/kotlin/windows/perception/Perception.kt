@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPerceptionTimestamp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionTimestamp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionTimestamp2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionTimestamp(ptr: COpaquePointer) : Inspectable(ptr) {
    val targetTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionTimestamp_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val predictionAmount: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionTimestamp_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val systemRelativeTargetTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionTimestamp2_6(query(this@PerceptionTimestamp.ptr, guidOf(0xe354b7edu, 0x2bd1u, 0x41b7u, 0x9ed074a15c354537uL)), out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87c24804u, 0xa22eu, 0x4adbu, 0xba26d78ef639bcf4uL)
    }
}

private fun abiIPerceptionTimestampHelperStatics2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerceptionTimestampHelperStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class PerceptionTimestampHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun fromSystemRelativeTargetTime(targetTime: windows.foundation.TimeSpan): windows.perception.PerceptionTimestamp? = memScoped {
            val s0 = allocArray<LongVar>(1)
            targetTime.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionTimestampHelperStatics2_6(factory("Windows.Perception.PerceptionTimestampHelper", guidOf(0x73d1a7feu, 0x3fb9u, 0x4571u, 0x87d43c920a5e86ebuL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.perception.PerceptionTimestamp(it) }
        }
    
        fun fromHistoricalTargetTime(targetTime: windows.foundation.DateTime): windows.perception.PerceptionTimestamp? = memScoped {
            val s0 = allocArray<LongVar>(1)
            targetTime.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPerceptionTimestampHelperStatics_6(factory("Windows.Perception.PerceptionTimestampHelper", guidOf(0x47a611d4u, 0xa9dfu, 0x4edcu, 0x855df4d339d967acuL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.perception.PerceptionTimestamp(it) }
        }
    
    }
}

