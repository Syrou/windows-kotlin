@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.jobobjects

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(14)

fun IsProcessInJob(ProcessHandle: CPointer<*>?, JobHandle: CPointer<*>?, Result: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "IsProcessInJob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProcessHandle), address(JobHandle), address(Result))

fun IsProcessInJob(ProcessHandle: CValuesRef<*>?, JobHandle: CValuesRef<*>?, Result: CValuesRef<*>?): Int = memScoped { IsProcessInJob(ProcessHandle?.getPointer(this), JobHandle?.getPointer(this), Result?.getPointer(this)) }

fun CreateJobObjectW(lpJobAttributes: CPointer<*>?, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 1, "KERNEL32.dll", "CreateJobObjectW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpJobAttributes), address(lpName)).toCPointer<COpaque>()

fun CreateJobObjectW(lpJobAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateJobObjectW(lpJobAttributes?.getPointer(this), lpName?.getPointer(this)) }

fun FreeMemoryJobObject(Buffer: CPointer<*>?): Unit = proc(procs, 2, "KERNEL32.dll", "FreeMemoryJobObject").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun FreeMemoryJobObject(Buffer: CValuesRef<*>?): Unit = memScoped { FreeMemoryJobObject(Buffer?.getPointer(this)) }

fun OpenJobObjectW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 3, "KERNEL32.dll", "OpenJobObjectW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenJobObjectW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenJobObjectW(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun AssignProcessToJobObject(hJob: CPointer<*>?, hProcess: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "AssignProcessToJobObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hJob), address(hProcess))

fun AssignProcessToJobObject(hJob: CValuesRef<*>?, hProcess: CValuesRef<*>?): Int = memScoped { AssignProcessToJobObject(hJob?.getPointer(this), hProcess?.getPointer(this)) }

fun TerminateJobObject(hJob: CPointer<*>?, uExitCode: UInt): Int = proc(procs, 5, "KERNEL32.dll", "TerminateJobObject").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hJob), uExitCode.toInt())

fun TerminateJobObject(hJob: CValuesRef<*>?, uExitCode: UInt): Int = memScoped { TerminateJobObject(hJob?.getPointer(this), uExitCode) }

fun SetInformationJobObject(hJob: CPointer<*>?, JobObjectInformationClass: Int, lpJobObjectInformation: CPointer<*>?, cbJobObjectInformationLength: UInt): Int = proc(procs, 6, "KERNEL32.dll", "SetInformationJobObject").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hJob), JobObjectInformationClass, address(lpJobObjectInformation), cbJobObjectInformationLength.toInt())

fun SetInformationJobObject(hJob: CValuesRef<*>?, JobObjectInformationClass: Int, lpJobObjectInformation: CValuesRef<*>?, cbJobObjectInformationLength: UInt): Int = memScoped { SetInformationJobObject(hJob?.getPointer(this), JobObjectInformationClass, lpJobObjectInformation?.getPointer(this), cbJobObjectInformationLength) }

fun SetIoRateControlInformationJobObject(hJob: CPointer<*>?, IoRateControlInfo: CPointer<*>?): UInt = proc(procs, 7, "KERNEL32.dll", "SetIoRateControlInformationJobObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hJob), address(IoRateControlInfo)).toUInt()

fun SetIoRateControlInformationJobObject(hJob: CValuesRef<*>?, IoRateControlInfo: CValuesRef<*>?): UInt = memScoped { SetIoRateControlInformationJobObject(hJob?.getPointer(this), IoRateControlInfo?.getPointer(this)) }

fun QueryInformationJobObject(hJob: CPointer<*>?, JobObjectInformationClass: Int, lpJobObjectInformation: CPointer<*>?, cbJobObjectInformationLength: UInt, lpReturnLength: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "QueryInformationJobObject").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hJob), JobObjectInformationClass, address(lpJobObjectInformation), cbJobObjectInformationLength.toInt(), address(lpReturnLength))

fun QueryInformationJobObject(hJob: CValuesRef<*>?, JobObjectInformationClass: Int, lpJobObjectInformation: CValuesRef<*>?, cbJobObjectInformationLength: UInt, lpReturnLength: CValuesRef<*>?): Int = memScoped { QueryInformationJobObject(hJob?.getPointer(this), JobObjectInformationClass, lpJobObjectInformation?.getPointer(this), cbJobObjectInformationLength, lpReturnLength?.getPointer(this)) }

fun QueryIoRateControlInformationJobObject(hJob: CPointer<*>?, VolumeName: CPointer<*>?, InfoBlocks: CPointer<*>?, InfoBlockCount: CPointer<*>?): UInt = proc(procs, 9, "KERNEL32.dll", "QueryIoRateControlInformationJobObject").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hJob), address(VolumeName), address(InfoBlocks), address(InfoBlockCount)).toUInt()

fun QueryIoRateControlInformationJobObject(hJob: CValuesRef<*>?, VolumeName: CValuesRef<*>?, InfoBlocks: CValuesRef<*>?, InfoBlockCount: CValuesRef<*>?): UInt = memScoped { QueryIoRateControlInformationJobObject(hJob?.getPointer(this), VolumeName?.getPointer(this), InfoBlocks?.getPointer(this), InfoBlockCount?.getPointer(this)) }

fun UserHandleGrantAccess(hUserHandle: CPointer<*>?, hJob: CPointer<*>?, bGrant: Int): Int = proc(procs, 10, "USER32.dll", "UserHandleGrantAccess").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hUserHandle), address(hJob), bGrant)

fun UserHandleGrantAccess(hUserHandle: CValuesRef<*>?, hJob: CValuesRef<*>?, bGrant: Int): Int = memScoped { UserHandleGrantAccess(hUserHandle?.getPointer(this), hJob?.getPointer(this), bGrant) }

fun CreateJobObjectA(lpJobAttributes: CPointer<*>?, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 11, "KERNEL32.dll", "CreateJobObjectA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpJobAttributes), address(lpName)).toCPointer<COpaque>()

fun CreateJobObjectA(lpJobAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateJobObjectA(lpJobAttributes?.getPointer(this), lpName?.getPointer(this)) }

fun OpenJobObjectA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 12, "KERNEL32.dll", "OpenJobObjectA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenJobObjectA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenJobObjectA(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun CreateJobSet(NumJob: UInt, UserJobSet: CPointer<*>?, Flags: UInt): Int = proc(procs, 13, "KERNEL32.dll", "CreateJobSet").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(NumJob.toInt(), address(UserJobSet), Flags.toInt())

fun CreateJobSet(NumJob: UInt, UserJobSet: CValuesRef<*>?, Flags: UInt): Int = memScoped { CreateJobSet(NumJob, UserJobSet?.getPointer(this), Flags) }

typealias JOBOBJECTINFOCLASS = Int

const val JobObjectBasicAccountingInformation: Int = 1

const val JobObjectBasicLimitInformation: Int = 2

const val JobObjectBasicProcessIdList: Int = 3

const val JobObjectBasicUIRestrictions: Int = 4

const val JobObjectSecurityLimitInformation: Int = 5

const val JobObjectEndOfJobTimeInformation: Int = 6

const val JobObjectAssociateCompletionPortInformation: Int = 7

const val JobObjectBasicAndIoAccountingInformation: Int = 8

const val JobObjectExtendedLimitInformation: Int = 9

const val JobObjectJobSetInformation: Int = 10

const val JobObjectGroupInformation: Int = 11

const val JobObjectNotificationLimitInformation: Int = 12

const val JobObjectLimitViolationInformation: Int = 13

const val JobObjectGroupInformationEx: Int = 14

const val JobObjectCpuRateControlInformation: Int = 15

const val JobObjectCompletionFilter: Int = 16

const val JobObjectCompletionCounter: Int = 17

const val JobObjectReserved1Information: Int = 18

const val JobObjectReserved2Information: Int = 19

const val JobObjectReserved3Information: Int = 20

const val JobObjectReserved4Information: Int = 21

const val JobObjectReserved5Information: Int = 22

const val JobObjectReserved6Information: Int = 23

const val JobObjectReserved7Information: Int = 24

const val JobObjectReserved8Information: Int = 25

const val JobObjectReserved9Information: Int = 26

const val JobObjectReserved10Information: Int = 27

const val JobObjectReserved11Information: Int = 28

const val JobObjectReserved12Information: Int = 29

const val JobObjectReserved13Information: Int = 30

const val JobObjectReserved14Information: Int = 31

const val JobObjectNetRateControlInformation: Int = 32

const val JobObjectNotificationLimitInformation2: Int = 33

const val JobObjectLimitViolationInformation2: Int = 34

const val JobObjectCreateSilo: Int = 35

const val JobObjectSiloBasicInformation: Int = 36

const val JobObjectReserved15Information: Int = 37

const val JobObjectReserved16Information: Int = 38

const val JobObjectReserved17Information: Int = 39

const val JobObjectReserved18Information: Int = 40

const val JobObjectReserved19Information: Int = 41

const val JobObjectReserved20Information: Int = 42

const val JobObjectReserved21Information: Int = 43

const val JobObjectReserved22Information: Int = 44

const val JobObjectReserved23Information: Int = 45

const val JobObjectReserved24Information: Int = 46

const val JobObjectReserved25Information: Int = 47

const val JobObjectReserved26Information: Int = 48

const val JobObjectReserved27Information: Int = 49

const val JobObjectReserved28Information: Int = 50

const val JobObjectNetworkAccountingInformation: Int = 51

const val JobObjectCpuPartition: Int = 52

const val MaxJobObjectInfoClass: Int = 53

class JOBOBJECT_ASSOCIATE_COMPLETION_PORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CompletionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CompletionPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class JOBOBJECT_BASIC_ACCOUNTING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var TotalUserTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var TotalKernelTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ThisPeriodTotalUserTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ThisPeriodTotalKernelTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var TotalPageFaultCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TotalProcesses: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ActiveProcesses: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var TotalTerminatedProcesses: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class JOBOBJECT_BASIC_AND_IO_ACCOUNTING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val BasicInfo: JOBOBJECT_BASIC_ACCOUNTING_INFORMATION get() = memberAt(0L)
    val IoInfo: windows.win32.system.threading.IO_COUNTERS get() = memberAt(48L)
}

class JOBOBJECT_BASIC_LIMIT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var PerProcessUserTimeLimit: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var PerJobUserTimeLimit: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LimitFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MinimumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var MaximumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ActiveProcessLimit: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Affinity: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var PriorityClass: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SchedulingClass: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class JOBOBJECT_BASIC_PROCESS_ID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumberOfAssignedProcesses: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfProcessIdsInList: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ProcessIdList: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class JOBOBJECT_BASIC_UI_RESTRICTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UIRestrictionsClass: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class JOBOBJECT_CPU_RATE_CONTROL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var MinRate: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var MaxRate: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var CpuRate: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Weight: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var ControlFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class JOBOBJECT_END_OF_JOB_TIME_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var EndOfJobTimeAction: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class JOBOBJECT_EXTENDED_LIMIT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    val BasicLimitInformation: JOBOBJECT_BASIC_LIMIT_INFORMATION get() = memberAt(0L)
    val IoInfo: windows.win32.system.threading.IO_COUNTERS get() = memberAt(64L)
    var ProcessMemoryLimit: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var JobMemoryLimit: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var PeakProcessMemoryUsed: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var PeakJobMemoryUsed: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
}

typealias JOBOBJECT_IO_ATTRIBUTION_CONTROL_FLAGS = Int

const val JOBOBJECT_IO_ATTRIBUTION_CONTROL_ENABLE: Int = 1

const val JOBOBJECT_IO_ATTRIBUTION_CONTROL_DISABLE: Int = 2

const val JOBOBJECT_IO_ATTRIBUTION_CONTROL_VALID_FLAGS: Int = 3

class JOBOBJECT_IO_ATTRIBUTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ControlFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ReadStats: JOBOBJECT_IO_ATTRIBUTION_STATS get() = memberAt(8L)
    val WriteStats: JOBOBJECT_IO_ATTRIBUTION_STATS get() = memberAt(40L)
}

class JOBOBJECT_IO_ATTRIBUTION_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var IoCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TotalNonOverlappedQueueTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TotalNonOverlappedServiceTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var TotalSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class JOBOBJECT_IO_RATE_CONTROL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MaxIops: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var MaxBandwidth: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ReservationIops: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var VolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BaseIoSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ControlFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class JOBOBJECT_IO_RATE_CONTROL_INFORMATION_NATIVE_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MaxIops: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var MaxBandwidth: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ReservationIops: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var VolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BaseIoSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ControlFlags: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var VolumeNameLength: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
}

class JOBOBJECT_IO_RATE_CONTROL_INFORMATION_NATIVE_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var MaxIops: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var MaxBandwidth: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ReservationIops: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var VolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BaseIoSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ControlFlags: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var VolumeNameLength: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var CriticalReservationIops: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var ReservationBandwidth: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var CriticalReservationBandwidth: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var MaxTimePercent: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var ReservationTimePercent: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var CriticalReservationTimePercent: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
}

class JOBOBJECT_IO_RATE_CONTROL_INFORMATION_NATIVE_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var MaxIops: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var MaxBandwidth: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ReservationIops: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var VolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BaseIoSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ControlFlags: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var VolumeNameLength: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var CriticalReservationIops: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var ReservationBandwidth: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var CriticalReservationBandwidth: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var MaxTimePercent: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var ReservationTimePercent: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var CriticalReservationTimePercent: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var SoftMaxIops: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var SoftMaxBandwidth: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var SoftMaxTimePercent: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var LimitExcessNotifyIops: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var LimitExcessNotifyBandwidth: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var LimitExcessNotifyTimePercent: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
}

class JOBOBJECT_JOBSET_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MemberLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class JOBOBJECT_LIMIT_VIOLATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var LimitFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ViolationLimitFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IoReadBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var IoReadBytesLimit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IoWriteBytes: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var IoWriteBytesLimit: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var PerJobUserTime: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var PerJobUserTimeLimit: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var JobMemory: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var JobMemoryLimit: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var RateControlTolerance: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var RateControlToleranceLimit: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
}

class JOBOBJECT_LIMIT_VIOLATION_INFORMATION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var JobHighMemoryLimit: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var JobMemoryLimit: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var RateControlTolerance: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var CpuRateControlTolerance: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var RateControlToleranceLimit: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var CpuRateControlToleranceLimit: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var LimitFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ViolationLimitFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IoReadBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var IoReadBytesLimit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IoWriteBytes: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var IoWriteBytesLimit: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var PerJobUserTime: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var PerJobUserTimeLimit: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var JobMemory: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(64L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(72L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(76L)
    var JobLowMemoryLimit: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var IoRateControlTolerance: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var IoRateControlToleranceLimit: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var NetRateControlTolerance: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var NetRateControlToleranceLimit: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
}

class JOBOBJECT_NET_RATE_CONTROL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MaxBandwidth: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ControlFlags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var DscpTag: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
}

class JOBOBJECT_NOTIFICATION_LIMIT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var IoReadBytesLimit: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IoWriteBytesLimit: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PerJobUserTimeLimit: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var JobMemoryLimit: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var RateControlTolerance: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var RateControlToleranceInterval: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var LimitFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class JOBOBJECT_NOTIFICATION_LIMIT_INFORMATION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var JobHighMemoryLimit: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var JobMemoryLimit: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var RateControlTolerance: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var CpuRateControlTolerance: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var RateControlToleranceInterval: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var CpuRateControlToleranceInterval: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var IoReadBytesLimit: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IoWriteBytesLimit: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PerJobUserTimeLimit: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(32L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(36L)
    var LimitFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var IoRateControlTolerance: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var JobLowMemoryLimit: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var IoRateControlToleranceInterval: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var NetRateControlTolerance: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var NetRateControlToleranceInterval: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

typealias JOBOBJECT_RATE_CONTROL_TOLERANCE = Int

const val ToleranceLow: Int = 1

const val ToleranceMedium: Int = 2

const val ToleranceHigh: Int = 3

typealias JOBOBJECT_RATE_CONTROL_TOLERANCE_INTERVAL = Int

const val ToleranceIntervalShort: Int = 1

const val ToleranceIntervalMedium: Int = 2

const val ToleranceIntervalLong: Int = 3

class JOBOBJECT_SECURITY_LIMIT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SecurityLimitFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JobToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SidsToDisable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PrivilegesToDelete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RestrictedSids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias JOB_OBJECT_CPU_RATE_CONTROL = UInt

const val JOB_OBJECT_CPU_RATE_CONTROL_ENABLE: UInt = 0x1u

const val JOB_OBJECT_CPU_RATE_CONTROL_WEIGHT_BASED: UInt = 0x2u

const val JOB_OBJECT_CPU_RATE_CONTROL_HARD_CAP: UInt = 0x4u

const val JOB_OBJECT_CPU_RATE_CONTROL_NOTIFY: UInt = 0x8u

const val JOB_OBJECT_CPU_RATE_CONTROL_MIN_MAX_RATE: UInt = 0x10u

const val JOB_OBJECT_CPU_RATE_CONTROL_VALID_FLAGS: UInt = 0x3fu

typealias JOB_OBJECT_IO_RATE_CONTROL_FLAGS = Int

const val JOB_OBJECT_IO_RATE_CONTROL_ENABLE: Int = 1

const val JOB_OBJECT_IO_RATE_CONTROL_STANDALONE_VOLUME: Int = 2

const val JOB_OBJECT_IO_RATE_CONTROL_FORCE_UNIT_ACCESS_ALL: Int = 4

const val JOB_OBJECT_IO_RATE_CONTROL_FORCE_UNIT_ACCESS_ON_SOFT_CAP: Int = 8

const val JOB_OBJECT_IO_RATE_CONTROL_VALID_FLAGS: Int = 15

typealias JOB_OBJECT_LIMIT = UInt

const val JOB_OBJECT_LIMIT_WORKINGSET: UInt = 0x1u

const val JOB_OBJECT_LIMIT_PROCESS_TIME: UInt = 0x2u

const val JOB_OBJECT_LIMIT_JOB_TIME: UInt = 0x4u

const val JOB_OBJECT_LIMIT_ACTIVE_PROCESS: UInt = 0x8u

const val JOB_OBJECT_LIMIT_AFFINITY: UInt = 0x10u

const val JOB_OBJECT_LIMIT_PRIORITY_CLASS: UInt = 0x20u

const val JOB_OBJECT_LIMIT_PRESERVE_JOB_TIME: UInt = 0x40u

const val JOB_OBJECT_LIMIT_SCHEDULING_CLASS: UInt = 0x80u

const val JOB_OBJECT_LIMIT_PROCESS_MEMORY: UInt = 0x100u

const val JOB_OBJECT_LIMIT_JOB_MEMORY: UInt = 0x200u

const val JOB_OBJECT_LIMIT_JOB_MEMORY_HIGH: UInt = 0x200u

const val JOB_OBJECT_LIMIT_DIE_ON_UNHANDLED_EXCEPTION: UInt = 0x400u

const val JOB_OBJECT_LIMIT_BREAKAWAY_OK: UInt = 0x800u

const val JOB_OBJECT_LIMIT_SILENT_BREAKAWAY_OK: UInt = 0x1000u

const val JOB_OBJECT_LIMIT_KILL_ON_JOB_CLOSE: UInt = 0x2000u

const val JOB_OBJECT_LIMIT_SUBSET_AFFINITY: UInt = 0x4000u

const val JOB_OBJECT_LIMIT_JOB_MEMORY_LOW: UInt = 0x8000u

const val JOB_OBJECT_LIMIT_JOB_READ_BYTES: UInt = 0x10000u

const val JOB_OBJECT_LIMIT_JOB_WRITE_BYTES: UInt = 0x20000u

const val JOB_OBJECT_LIMIT_RATE_CONTROL: UInt = 0x40000u

const val JOB_OBJECT_LIMIT_CPU_RATE_CONTROL: UInt = 0x40000u

const val JOB_OBJECT_LIMIT_IO_RATE_CONTROL: UInt = 0x80000u

const val JOB_OBJECT_LIMIT_NET_RATE_CONTROL: UInt = 0x100000u

const val JOB_OBJECT_LIMIT_VALID_FLAGS: UInt = 0x7ffffu

const val JOB_OBJECT_BASIC_LIMIT_VALID_FLAGS: UInt = 0xffu

const val JOB_OBJECT_EXTENDED_LIMIT_VALID_FLAGS: UInt = 0x7fffu

const val JOB_OBJECT_NOTIFICATION_LIMIT_VALID_FLAGS: UInt = 0x1f8204u

typealias JOB_OBJECT_NET_RATE_CONTROL_FLAGS = Int

const val JOB_OBJECT_NET_RATE_CONTROL_ENABLE: Int = 1

const val JOB_OBJECT_NET_RATE_CONTROL_MAX_BANDWIDTH: Int = 2

const val JOB_OBJECT_NET_RATE_CONTROL_DSCP_TAG: Int = 4

const val JOB_OBJECT_NET_RATE_CONTROL_VALID_FLAGS: Int = 7

typealias JOB_OBJECT_SECURITY = UInt

const val JOB_OBJECT_SECURITY_NO_ADMIN: UInt = 0x1u

const val JOB_OBJECT_SECURITY_RESTRICTED_TOKEN: UInt = 0x2u

const val JOB_OBJECT_SECURITY_ONLY_TOKEN: UInt = 0x4u

const val JOB_OBJECT_SECURITY_FILTER_TOKENS: UInt = 0x8u

const val JOB_OBJECT_SECURITY_VALID_FLAGS: UInt = 0xfu

typealias JOB_OBJECT_TERMINATE_AT_END_ACTION = UInt

const val JOB_OBJECT_TERMINATE_AT_END_OF_JOB: UInt = 0x0u

const val JOB_OBJECT_POST_AT_END_OF_JOB: UInt = 0x1u

typealias JOB_OBJECT_UILIMIT = UInt

const val JOB_OBJECT_UILIMIT_NONE: UInt = 0x0u

const val JOB_OBJECT_UILIMIT_HANDLES: UInt = 0x1u

const val JOB_OBJECT_UILIMIT_READCLIPBOARD: UInt = 0x2u

const val JOB_OBJECT_UILIMIT_WRITECLIPBOARD: UInt = 0x4u

const val JOB_OBJECT_UILIMIT_SYSTEMPARAMETERS: UInt = 0x8u

const val JOB_OBJECT_UILIMIT_DISPLAYSETTINGS: UInt = 0x10u

const val JOB_OBJECT_UILIMIT_GLOBALATOMS: UInt = 0x20u

const val JOB_OBJECT_UILIMIT_DESKTOP: UInt = 0x40u

const val JOB_OBJECT_UILIMIT_EXITWINDOWS: UInt = 0x80u

class JOB_SET_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var JobHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MemberLevel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

