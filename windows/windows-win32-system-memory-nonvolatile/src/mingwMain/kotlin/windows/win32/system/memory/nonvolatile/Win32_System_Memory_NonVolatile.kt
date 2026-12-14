@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.memory.nonvolatile

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

fun RtlGetNonVolatileToken(NvBuffer: CPointer<*>?, Size: ULong, NvToken: CPointer<*>?): UInt = proc(procs, 0, "ntdll.dll", "RtlGetNonVolatileToken").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(NvBuffer), Size.toLong(), address(NvToken)).toUInt()

fun RtlGetNonVolatileToken(NvBuffer: CValuesRef<*>?, Size: ULong, NvToken: CValuesRef<*>?): UInt = memScoped { RtlGetNonVolatileToken(NvBuffer?.getPointer(this), Size, NvToken?.getPointer(this)) }

fun RtlFreeNonVolatileToken(NvToken: CPointer<*>?): UInt = proc(procs, 1, "ntdll.dll", "RtlFreeNonVolatileToken").toCPointer<CFunction<(Long) -> Int>>()!!(address(NvToken)).toUInt()

fun RtlFreeNonVolatileToken(NvToken: CValuesRef<*>?): UInt = memScoped { RtlFreeNonVolatileToken(NvToken?.getPointer(this)) }

fun RtlFlushNonVolatileMemory(NvToken: CPointer<*>?, NvBuffer: CPointer<*>?, Size: ULong, Flags: UInt): UInt = proc(procs, 2, "ntdll.dll", "RtlFlushNonVolatileMemory").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(NvToken), address(NvBuffer), Size.toLong(), Flags.toInt()).toUInt()

fun RtlFlushNonVolatileMemory(NvToken: CValuesRef<*>?, NvBuffer: CValuesRef<*>?, Size: ULong, Flags: UInt): UInt = memScoped { RtlFlushNonVolatileMemory(NvToken?.getPointer(this), NvBuffer?.getPointer(this), Size, Flags) }

fun RtlDrainNonVolatileFlush(NvToken: CPointer<*>?): UInt = proc(procs, 3, "ntdll.dll", "RtlDrainNonVolatileFlush").toCPointer<CFunction<(Long) -> Int>>()!!(address(NvToken)).toUInt()

fun RtlDrainNonVolatileFlush(NvToken: CValuesRef<*>?): UInt = memScoped { RtlDrainNonVolatileFlush(NvToken?.getPointer(this)) }

fun RtlWriteNonVolatileMemory(NvToken: CPointer<*>?, NvDestination: CPointer<*>?, Source: CPointer<*>?, Size: ULong, Flags: UInt): UInt = proc(procs, 4, "ntdll.dll", "RtlWriteNonVolatileMemory").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(NvToken), address(NvDestination), address(Source), Size.toLong(), Flags.toInt()).toUInt()

fun RtlWriteNonVolatileMemory(NvToken: CValuesRef<*>?, NvDestination: CValuesRef<*>?, Source: CValuesRef<*>?, Size: ULong, Flags: UInt): UInt = memScoped { RtlWriteNonVolatileMemory(NvToken?.getPointer(this), NvDestination?.getPointer(this), Source?.getPointer(this), Size, Flags) }

fun RtlFillNonVolatileMemory(NvToken: CPointer<*>?, NvDestination: CPointer<*>?, Size: ULong, Value: UByte, Flags: UInt): UInt = proc(procs, 5, "ntdll.dll", "RtlFillNonVolatileMemory").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(NvToken), address(NvDestination), Size.toLong(), Value.toInt(), Flags.toInt()).toUInt()

fun RtlFillNonVolatileMemory(NvToken: CValuesRef<*>?, NvDestination: CValuesRef<*>?, Size: ULong, Value: UByte, Flags: UInt): UInt = memScoped { RtlFillNonVolatileMemory(NvToken?.getPointer(this), NvDestination?.getPointer(this), Size, Value, Flags) }

fun RtlFlushNonVolatileMemoryRanges(NvToken: CPointer<*>?, NvRanges: CPointer<*>?, NumRanges: ULong, Flags: UInt): UInt = proc(procs, 6, "ntdll.dll", "RtlFlushNonVolatileMemoryRanges").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(NvToken), address(NvRanges), NumRanges.toLong(), Flags.toInt()).toUInt()

fun RtlFlushNonVolatileMemoryRanges(NvToken: CValuesRef<*>?, NvRanges: CValuesRef<*>?, NumRanges: ULong, Flags: UInt): UInt = memScoped { RtlFlushNonVolatileMemoryRanges(NvToken?.getPointer(this), NvRanges?.getPointer(this), NumRanges, Flags) }

class NV_MEMORY_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

