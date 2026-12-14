@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.performance.hardwarecounterprofiling

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

fun EnableThreadProfiling(ThreadHandle: CPointer<*>?, Flags: UInt, HardwareCounters: ULong, PerformanceDataHandle: CPointer<*>?): UInt = proc(procs, 0, "KERNEL32.dll", "EnableThreadProfiling").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ThreadHandle), Flags.toInt(), HardwareCounters.toLong(), address(PerformanceDataHandle)).toUInt()

fun EnableThreadProfiling(ThreadHandle: CValuesRef<*>?, Flags: UInt, HardwareCounters: ULong, PerformanceDataHandle: CValuesRef<*>?): UInt = memScoped { EnableThreadProfiling(ThreadHandle?.getPointer(this), Flags, HardwareCounters, PerformanceDataHandle?.getPointer(this)) }

fun DisableThreadProfiling(PerformanceDataHandle: CPointer<*>?): UInt = proc(procs, 1, "KERNEL32.dll", "DisableThreadProfiling").toCPointer<CFunction<(Long) -> Int>>()!!(address(PerformanceDataHandle)).toUInt()

fun DisableThreadProfiling(PerformanceDataHandle: CValuesRef<*>?): UInt = memScoped { DisableThreadProfiling(PerformanceDataHandle?.getPointer(this)) }

fun QueryThreadProfiling(ThreadHandle: CPointer<*>?, Enabled: CPointer<*>?): UInt = proc(procs, 2, "KERNEL32.dll", "QueryThreadProfiling").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ThreadHandle), address(Enabled)).toUInt()

fun QueryThreadProfiling(ThreadHandle: CValuesRef<*>?, Enabled: CValuesRef<*>?): UInt = memScoped { QueryThreadProfiling(ThreadHandle?.getPointer(this), Enabled?.getPointer(this)) }

fun ReadThreadProfilingData(PerformanceDataHandle: CPointer<*>?, Flags: UInt, PerformanceData: CPointer<*>?): UInt = proc(procs, 3, "KERNEL32.dll", "ReadThreadProfilingData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(PerformanceDataHandle), Flags.toInt(), address(PerformanceData)).toUInt()

fun ReadThreadProfilingData(PerformanceDataHandle: CValuesRef<*>?, Flags: UInt, PerformanceData: CValuesRef<*>?): UInt = memScoped { ReadThreadProfilingData(PerformanceDataHandle?.getPointer(this), Flags, PerformanceData?.getPointer(this)) }

class HARDWARE_COUNTER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias HARDWARE_COUNTER_TYPE = Int

const val PMCCounter: Int = 0

const val MaxHardwareCounterType: Int = 1

class PERFORMANCE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var Size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Version: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var HwCountersCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ContextSwitchCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WaitReasonBitMap: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CycleTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var RetryCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val HwCounters: CPointer<HARDWARE_COUNTER_DATA> get() = arrayMemberAt(32L)
}

