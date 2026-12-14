@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.processsnapshotting

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val PSS_PERF_RESOLUTION: UInt = 0xf4240u

fun PssCaptureSnapshot(ProcessHandle: CPointer<*>?, CaptureFlags: UInt, ThreadContextFlags: UInt, SnapshotHandle: CPointer<*>?): UInt = proc(procs, 0, "KERNEL32.dll", "PssCaptureSnapshot").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ProcessHandle), CaptureFlags.toInt(), ThreadContextFlags.toInt(), address(SnapshotHandle)).toUInt()

fun PssCaptureSnapshot(ProcessHandle: CValuesRef<*>?, CaptureFlags: UInt, ThreadContextFlags: UInt, SnapshotHandle: CValuesRef<*>?): UInt = memScoped { PssCaptureSnapshot(ProcessHandle?.getPointer(this), CaptureFlags, ThreadContextFlags, SnapshotHandle?.getPointer(this)) }

fun PssFreeSnapshot(ProcessHandle: CPointer<*>?, SnapshotHandle: CPointer<*>?): UInt = proc(procs, 1, "KERNEL32.dll", "PssFreeSnapshot").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProcessHandle), address(SnapshotHandle)).toUInt()

fun PssFreeSnapshot(ProcessHandle: CValuesRef<*>?, SnapshotHandle: CValuesRef<*>?): UInt = memScoped { PssFreeSnapshot(ProcessHandle?.getPointer(this), SnapshotHandle?.getPointer(this)) }

fun PssQuerySnapshot(SnapshotHandle: CPointer<*>?, InformationClass: Int, Buffer: CPointer<*>?, BufferLength: UInt): UInt = proc(procs, 2, "KERNEL32.dll", "PssQuerySnapshot").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(SnapshotHandle), InformationClass, address(Buffer), BufferLength.toInt()).toUInt()

fun PssQuerySnapshot(SnapshotHandle: CValuesRef<*>?, InformationClass: Int, Buffer: CValuesRef<*>?, BufferLength: UInt): UInt = memScoped { PssQuerySnapshot(SnapshotHandle?.getPointer(this), InformationClass, Buffer?.getPointer(this), BufferLength) }

fun PssWalkSnapshot(SnapshotHandle: CPointer<*>?, InformationClass: Int, WalkMarkerHandle: CPointer<*>?, Buffer: CPointer<*>?, BufferLength: UInt): UInt = proc(procs, 3, "KERNEL32.dll", "PssWalkSnapshot").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(SnapshotHandle), InformationClass, address(WalkMarkerHandle), address(Buffer), BufferLength.toInt()).toUInt()

fun PssWalkSnapshot(SnapshotHandle: CValuesRef<*>?, InformationClass: Int, WalkMarkerHandle: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLength: UInt): UInt = memScoped { PssWalkSnapshot(SnapshotHandle?.getPointer(this), InformationClass, WalkMarkerHandle?.getPointer(this), Buffer?.getPointer(this), BufferLength) }

fun PssDuplicateSnapshot(SourceProcessHandle: CPointer<*>?, SnapshotHandle: CPointer<*>?, TargetProcessHandle: CPointer<*>?, TargetSnapshotHandle: CPointer<*>?, Flags: Int): UInt = proc(procs, 4, "KERNEL32.dll", "PssDuplicateSnapshot").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(SourceProcessHandle), address(SnapshotHandle), address(TargetProcessHandle), address(TargetSnapshotHandle), Flags).toUInt()

fun PssDuplicateSnapshot(SourceProcessHandle: CValuesRef<*>?, SnapshotHandle: CValuesRef<*>?, TargetProcessHandle: CValuesRef<*>?, TargetSnapshotHandle: CValuesRef<*>?, Flags: Int): UInt = memScoped { PssDuplicateSnapshot(SourceProcessHandle?.getPointer(this), SnapshotHandle?.getPointer(this), TargetProcessHandle?.getPointer(this), TargetSnapshotHandle?.getPointer(this), Flags) }

fun PssWalkMarkerCreate(Allocator: CPointer<*>?, WalkMarkerHandle: CPointer<*>?): UInt = proc(procs, 5, "KERNEL32.dll", "PssWalkMarkerCreate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Allocator), address(WalkMarkerHandle)).toUInt()

fun PssWalkMarkerCreate(Allocator: CValuesRef<*>?, WalkMarkerHandle: CValuesRef<*>?): UInt = memScoped { PssWalkMarkerCreate(Allocator?.getPointer(this), WalkMarkerHandle?.getPointer(this)) }

fun PssWalkMarkerFree(WalkMarkerHandle: CPointer<*>?): UInt = proc(procs, 6, "KERNEL32.dll", "PssWalkMarkerFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(WalkMarkerHandle)).toUInt()

fun PssWalkMarkerFree(WalkMarkerHandle: CValuesRef<*>?): UInt = memScoped { PssWalkMarkerFree(WalkMarkerHandle?.getPointer(this)) }

fun PssWalkMarkerGetPosition(WalkMarkerHandle: CPointer<*>?, Position: CPointer<*>?): UInt = proc(procs, 7, "KERNEL32.dll", "PssWalkMarkerGetPosition").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(WalkMarkerHandle), address(Position)).toUInt()

fun PssWalkMarkerGetPosition(WalkMarkerHandle: CValuesRef<*>?, Position: CValuesRef<*>?): UInt = memScoped { PssWalkMarkerGetPosition(WalkMarkerHandle?.getPointer(this), Position?.getPointer(this)) }

fun PssWalkMarkerSetPosition(WalkMarkerHandle: CPointer<*>?, Position: ULong): UInt = proc(procs, 8, "KERNEL32.dll", "PssWalkMarkerSetPosition").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(WalkMarkerHandle), Position.toLong()).toUInt()

fun PssWalkMarkerSetPosition(WalkMarkerHandle: CValuesRef<*>?, Position: ULong): UInt = memScoped { PssWalkMarkerSetPosition(WalkMarkerHandle?.getPointer(this), Position) }

fun PssWalkMarkerSeekToBeginning(WalkMarkerHandle: CPointer<*>?): UInt = proc(procs, 9, "KERNEL32.dll", "PssWalkMarkerSeekToBeginning").toCPointer<CFunction<(Long) -> Int>>()!!(address(WalkMarkerHandle)).toUInt()

fun PssWalkMarkerSeekToBeginning(WalkMarkerHandle: CValuesRef<*>?): UInt = memScoped { PssWalkMarkerSeekToBeginning(WalkMarkerHandle?.getPointer(this)) }

typealias HPSS = COpaquePointer?

typealias HPSSWALK = COpaquePointer?

class PSS_ALLOCATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AllocRoutine: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var FreeRoutine: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class PSS_AUXILIARY_PAGES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var AuxPagesCaptured: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PSS_AUXILIARY_PAGE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val BasicInformation: windows.win32.system.memory.MEMORY_BASIC_INFORMATION get() = memberAt(8L)
    val CaptureTime: platform.windows.FILETIME get() = memberAt(56L)
    var PageContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var PageSize: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias PSS_CAPTURE_FLAGS = UInt

const val PSS_CAPTURE_NONE: UInt = 0x0u

const val PSS_CAPTURE_VA_CLONE: UInt = 0x1u

const val PSS_CAPTURE_RESERVED_00000002: UInt = 0x2u

const val PSS_CAPTURE_HANDLES: UInt = 0x4u

const val PSS_CAPTURE_HANDLE_NAME_INFORMATION: UInt = 0x8u

const val PSS_CAPTURE_HANDLE_BASIC_INFORMATION: UInt = 0x10u

const val PSS_CAPTURE_HANDLE_TYPE_SPECIFIC_INFORMATION: UInt = 0x20u

const val PSS_CAPTURE_HANDLE_TRACE: UInt = 0x40u

const val PSS_CAPTURE_THREADS: UInt = 0x80u

const val PSS_CAPTURE_THREAD_CONTEXT: UInt = 0x100u

const val PSS_CAPTURE_THREAD_CONTEXT_EXTENDED: UInt = 0x200u

const val PSS_CAPTURE_RESERVED_00000400: UInt = 0x400u

const val PSS_CAPTURE_VA_SPACE: UInt = 0x800u

const val PSS_CAPTURE_VA_SPACE_SECTION_INFORMATION: UInt = 0x1000u

const val PSS_CAPTURE_IPT_TRACE: UInt = 0x2000u

const val PSS_CAPTURE_RESERVED_00004000: UInt = 0x4000u

const val PSS_CREATE_BREAKAWAY_OPTIONAL: UInt = 0x4000000u

const val PSS_CREATE_BREAKAWAY: UInt = 0x8000000u

const val PSS_CREATE_FORCE_BREAKAWAY: UInt = 0x10000000u

const val PSS_CREATE_USE_VM_ALLOCATIONS: UInt = 0x20000000u

const val PSS_CREATE_MEASURE_PERFORMANCE: UInt = 0x40000000u

const val PSS_CREATE_RELEASE_SECTION: UInt = 0x80000000u

typealias PSS_DUPLICATE_FLAGS = Int

const val PSS_DUPLICATE_NONE: Int = 0

const val PSS_DUPLICATE_CLOSE_SOURCE: Int = 1

class PSS_HANDLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _TypeSpecificInformation_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _Process_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var ExitStatus: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PebBaseAddress: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var AffinityMask: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
            var BasePriority: Int
                get() = memberAt<IntVar>(24L).value
                set(value) {
                    memberAt<IntVar>(24L).value = value
                }
            var ProcessId: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
            var ParentProcessId: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(36L).value
                set(value) {
                    memberAt<UIntVar>(36L).value = value
                }
        }

        class _Thread_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var ExitStatus: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var TebBaseAddress: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var ProcessId: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ThreadId: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
            var AffinityMask: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var Priority: Int
                get() = memberAt<IntVar>(32L).value
                set(value) {
                    memberAt<IntVar>(32L).value = value
                }
            var BasePriority: Int
                get() = memberAt<IntVar>(36L).value
                set(value) {
                    memberAt<IntVar>(36L).value = value
                }
            var Win32StartAddress: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        class _Mutant_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var CurrentCount: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Abandoned: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var OwnerProcessId: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var OwnerThreadId: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        class _Event_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var ManualReset: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Signaled: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _Section_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var BaseAddress: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var AllocationAttributes: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var MaximumSize: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
        }

        class _Semaphore_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var CurrentCount: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var MaximumCount: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        val Process: _Process_e__Struct get() = memberAt(0L)
        val Thread: _Thread_e__Struct get() = memberAt(0L)
        val Mutant: _Mutant_e__Struct get() = memberAt(0L)
        val Event: _Event_e__Struct get() = memberAt(0L)
        val Section: _Section_e__Struct get() = memberAt(0L)
        val Semaphore: _Semaphore_e__Struct get() = memberAt(0L)
    }

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ObjectType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val CaptureTime: platform.windows.FILETIME get() = memberAt(16L)
    var Attributes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var GrantedAccess: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PointerCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PagedPoolCharge: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var NonPagedPoolCharge: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val CreationTime: platform.windows.FILETIME get() = memberAt(48L)
    var TypeNameLength: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var TypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ObjectNameLength: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var ObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val TypeSpecificInformation: _TypeSpecificInformation_e__Union get() = memberAt(88L)
}

typealias PSS_HANDLE_FLAGS = Int

const val PSS_HANDLE_NONE: Int = 0

const val PSS_HANDLE_HAVE_TYPE: Int = 1

const val PSS_HANDLE_HAVE_NAME: Int = 2

const val PSS_HANDLE_HAVE_BASIC_INFORMATION: Int = 4

const val PSS_HANDLE_HAVE_TYPE_SPECIFIC_INFORMATION: Int = 8

class PSS_HANDLE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var HandlesCaptured: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PSS_HANDLE_TRACE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SectionHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias PSS_OBJECT_TYPE = Int

const val PSS_OBJECT_TYPE_UNKNOWN: Int = 0

const val PSS_OBJECT_TYPE_PROCESS: Int = 1

const val PSS_OBJECT_TYPE_THREAD: Int = 2

const val PSS_OBJECT_TYPE_MUTANT: Int = 3

const val PSS_OBJECT_TYPE_EVENT: Int = 4

const val PSS_OBJECT_TYPE_SECTION: Int = 5

const val PSS_OBJECT_TYPE_SEMAPHORE: Int = 6

class PSS_PERFORMANCE_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var TotalCycleCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TotalWallClockPeriod: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var VaCloneCycleCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var VaCloneWallClockPeriod: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var VaSpaceCycleCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var VaSpaceWallClockPeriod: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var AuxPagesCycleCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var AuxPagesWallClockPeriod: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var HandlesCycleCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var HandlesWallClockPeriod: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ThreadsCycleCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ThreadsWallClockPeriod: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

typealias PSS_PROCESS_FLAGS = Int

const val PSS_PROCESS_FLAGS_NONE: Int = 0

const val PSS_PROCESS_FLAGS_PROTECTED: Int = 1

const val PSS_PROCESS_FLAGS_WOW64: Int = 2

const val PSS_PROCESS_FLAGS_RESERVED_03: Int = 4

const val PSS_PROCESS_FLAGS_RESERVED_04: Int = 8

const val PSS_PROCESS_FLAGS_FROZEN: Int = 16

class PSS_PROCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(704, 8)

    var ExitStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PebBaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AffinityMask: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var BasePriority: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ParentProcessId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val CreateTime: platform.windows.FILETIME get() = memberAt(40L)
    val ExitTime: platform.windows.FILETIME get() = memberAt(48L)
    val KernelTime: platform.windows.FILETIME get() = memberAt(56L)
    val UserTime: platform.windows.FILETIME get() = memberAt(64L)
    var PriorityClass: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var PeakVirtualSize: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var VirtualSize: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var PeakWorkingSetSize: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var WorkingSetSize: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var QuotaPeakPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var QuotaPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var QuotaPeakNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var QuotaNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var PagefileUsage: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    var PeakPagefileUsage: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var PrivateUsage: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
    var ExecuteFlags: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    val ImageFileName: CPointer<UShortVar> get() = arrayMemberAt(180L)
}

typealias PSS_QUERY_INFORMATION_CLASS = Int

const val PSS_QUERY_PROCESS_INFORMATION: Int = 0

const val PSS_QUERY_VA_CLONE_INFORMATION: Int = 1

const val PSS_QUERY_AUXILIARY_PAGES_INFORMATION: Int = 2

const val PSS_QUERY_VA_SPACE_INFORMATION: Int = 3

const val PSS_QUERY_HANDLE_INFORMATION: Int = 4

const val PSS_QUERY_THREAD_INFORMATION: Int = 5

const val PSS_QUERY_HANDLE_TRACE_INFORMATION: Int = 6

const val PSS_QUERY_PERFORMANCE_COUNTERS: Int = 7

class PSS_THREAD_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var ExitStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TebBaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ThreadId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AffinityMask: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var Priority: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var BasePriority: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var LastSyscallFirstArgument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var LastSyscallNumber: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    val CreateTime: platform.windows.FILETIME get() = memberAt(52L)
    val ExitTime: platform.windows.FILETIME get() = memberAt(60L)
    val KernelTime: platform.windows.FILETIME get() = memberAt(68L)
    val UserTime: platform.windows.FILETIME get() = memberAt(76L)
    var Win32StartAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    val CaptureTime: platform.windows.FILETIME get() = memberAt(96L)
    var Flags: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var SuspendCount: UShort
        get() = memberAt<UShortVar>(108L).value
        set(value) {
            memberAt<UShortVar>(108L).value = value
        }
    var SizeOfContextRecord: UShort
        get() = memberAt<UShortVar>(110L).value
        set(value) {
            memberAt<UShortVar>(110L).value = value
        }
    var ContextRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

typealias PSS_THREAD_FLAGS = Int

const val PSS_THREAD_FLAGS_NONE: Int = 0

const val PSS_THREAD_FLAGS_TERMINATED: Int = 1

class PSS_THREAD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ThreadsCaptured: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ContextLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PSS_THREAD_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ThreadNameSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ThreadName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PSS_VA_CLONE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var VaCloneHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PSS_VA_SPACE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var BaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AllocationBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AllocationProtect: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var RegionSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Protect: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ImageBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var MappedFileNameLength: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var MappedFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class PSS_VA_SPACE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var RegionCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias PSS_WALK_INFORMATION_CLASS = Int

const val PSS_WALK_AUXILIARY_PAGES: Int = 0

const val PSS_WALK_VA_SPACE: Int = 1

const val PSS_WALK_HANDLES: Int = 2

const val PSS_WALK_THREADS: Int = 3

const val PSS_WALK_THREAD_NAME: Int = 4

