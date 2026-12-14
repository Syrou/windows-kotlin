@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.restartmanager

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

const val CCH_RM_SESSION_KEY: UInt = 0x20u

const val CCH_RM_MAX_APP_NAME: UInt = 0xffu

const val CCH_RM_MAX_SVC_NAME: UInt = 0x3fu

const val RM_INVALID_TS_SESSION: Int = -1

const val RM_INVALID_PROCESS: Int = -1

fun RmStartSession(pSessionHandle: CPointer<*>?, dwSessionFlags: UInt, strSessionKey: CPointer<*>?): UInt = proc(procs, 0, "rstrtmgr.dll", "RmStartSession").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pSessionHandle), dwSessionFlags.toInt(), address(strSessionKey)).toUInt()

fun RmStartSession(pSessionHandle: CValuesRef<*>?, dwSessionFlags: UInt, strSessionKey: CValuesRef<*>?): UInt = memScoped { RmStartSession(pSessionHandle?.getPointer(this), dwSessionFlags, strSessionKey?.getPointer(this)) }

fun RmJoinSession(pSessionHandle: CPointer<*>?, strSessionKey: CPointer<*>?): UInt = proc(procs, 1, "RstrtMgr.dll", "RmJoinSession").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSessionHandle), address(strSessionKey)).toUInt()

fun RmJoinSession(pSessionHandle: CValuesRef<*>?, strSessionKey: CValuesRef<*>?): UInt = memScoped { RmJoinSession(pSessionHandle?.getPointer(this), strSessionKey?.getPointer(this)) }

fun RmEndSession(dwSessionHandle: UInt): UInt = proc(procs, 2, "rstrtmgr.dll", "RmEndSession").toCPointer<CFunction<(Int) -> Int>>()!!(dwSessionHandle.toInt()).toUInt()

fun RmRegisterResources(dwSessionHandle: UInt, nFiles: UInt, rgsFileNames: CPointer<*>?, nApplications: UInt, rgApplications: CPointer<*>?, nServices: UInt, rgsServiceNames: CPointer<*>?): UInt = proc(procs, 3, "rstrtmgr.dll", "RmRegisterResources").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(dwSessionHandle.toInt(), nFiles.toInt(), address(rgsFileNames), nApplications.toInt(), address(rgApplications), nServices.toInt(), address(rgsServiceNames)).toUInt()

fun RmRegisterResources(dwSessionHandle: UInt, nFiles: UInt, rgsFileNames: CValuesRef<*>?, nApplications: UInt, rgApplications: CValuesRef<*>?, nServices: UInt, rgsServiceNames: CValuesRef<*>?): UInt = memScoped { RmRegisterResources(dwSessionHandle, nFiles, rgsFileNames?.getPointer(this), nApplications, rgApplications?.getPointer(this), nServices, rgsServiceNames?.getPointer(this)) }

fun RmGetList(dwSessionHandle: UInt, pnProcInfoNeeded: CPointer<*>?, pnProcInfo: CPointer<*>?, rgAffectedApps: CPointer<*>?, lpdwRebootReasons: CPointer<*>?): UInt = proc(procs, 4, "rstrtmgr.dll", "RmGetList").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwSessionHandle.toInt(), address(pnProcInfoNeeded), address(pnProcInfo), address(rgAffectedApps), address(lpdwRebootReasons)).toUInt()

fun RmGetList(dwSessionHandle: UInt, pnProcInfoNeeded: CValuesRef<*>?, pnProcInfo: CValuesRef<*>?, rgAffectedApps: CValuesRef<*>?, lpdwRebootReasons: CValuesRef<*>?): UInt = memScoped { RmGetList(dwSessionHandle, pnProcInfoNeeded?.getPointer(this), pnProcInfo?.getPointer(this), rgAffectedApps?.getPointer(this), lpdwRebootReasons?.getPointer(this)) }

fun RmShutdown(dwSessionHandle: UInt, lActionFlags: UInt, fnStatus: CPointer<*>?): UInt = proc(procs, 5, "rstrtmgr.dll", "RmShutdown").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwSessionHandle.toInt(), lActionFlags.toInt(), address(fnStatus)).toUInt()

fun RmShutdown(dwSessionHandle: UInt, lActionFlags: UInt, fnStatus: CValuesRef<*>?): UInt = memScoped { RmShutdown(dwSessionHandle, lActionFlags, fnStatus?.getPointer(this)) }

fun RmRestart(dwSessionHandle: UInt, dwRestartFlags: UInt, fnStatus: CPointer<*>?): UInt = proc(procs, 6, "rstrtmgr.dll", "RmRestart").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwSessionHandle.toInt(), dwRestartFlags.toInt(), address(fnStatus)).toUInt()

fun RmRestart(dwSessionHandle: UInt, dwRestartFlags: UInt, fnStatus: CValuesRef<*>?): UInt = memScoped { RmRestart(dwSessionHandle, dwRestartFlags, fnStatus?.getPointer(this)) }

fun RmCancelCurrentTask(dwSessionHandle: UInt): UInt = proc(procs, 7, "RstrtMgr.dll", "RmCancelCurrentTask").toCPointer<CFunction<(Int) -> Int>>()!!(dwSessionHandle.toInt()).toUInt()

fun RmAddFilter(dwSessionHandle: UInt, strModuleName: CPointer<*>?, pProcess: CPointer<*>?, strServiceShortName: CPointer<*>?, FilterAction: Int): UInt = proc(procs, 8, "RstrtMgr.dll", "RmAddFilter").toCPointer<CFunction<(Int, Long, Long, Long, Int) -> Int>>()!!(dwSessionHandle.toInt(), address(strModuleName), address(pProcess), address(strServiceShortName), FilterAction).toUInt()

fun RmAddFilter(dwSessionHandle: UInt, strModuleName: CValuesRef<*>?, pProcess: CValuesRef<*>?, strServiceShortName: CValuesRef<*>?, FilterAction: Int): UInt = memScoped { RmAddFilter(dwSessionHandle, strModuleName?.getPointer(this), pProcess?.getPointer(this), strServiceShortName?.getPointer(this), FilterAction) }

fun RmRemoveFilter(dwSessionHandle: UInt, strModuleName: CPointer<*>?, pProcess: CPointer<*>?, strServiceShortName: CPointer<*>?): UInt = proc(procs, 9, "RstrtMgr.dll", "RmRemoveFilter").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwSessionHandle.toInt(), address(strModuleName), address(pProcess), address(strServiceShortName)).toUInt()

fun RmRemoveFilter(dwSessionHandle: UInt, strModuleName: CValuesRef<*>?, pProcess: CValuesRef<*>?, strServiceShortName: CValuesRef<*>?): UInt = memScoped { RmRemoveFilter(dwSessionHandle, strModuleName?.getPointer(this), pProcess?.getPointer(this), strServiceShortName?.getPointer(this)) }

fun RmGetFilterList(dwSessionHandle: UInt, pbFilterBuf: CPointer<*>?, cbFilterBuf: UInt, cbFilterBufNeeded: CPointer<*>?): UInt = proc(procs, 10, "RstrtMgr.dll", "RmGetFilterList").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dwSessionHandle.toInt(), address(pbFilterBuf), cbFilterBuf.toInt(), address(cbFilterBufNeeded)).toUInt()

fun RmGetFilterList(dwSessionHandle: UInt, pbFilterBuf: CValuesRef<*>?, cbFilterBuf: UInt, cbFilterBufNeeded: CValuesRef<*>?): UInt = memScoped { RmGetFilterList(dwSessionHandle, pbFilterBuf?.getPointer(this), cbFilterBuf, cbFilterBufNeeded?.getPointer(this)) }

typealias RM_APP_STATUS = Int

const val RmStatusUnknown: Int = 0

const val RmStatusRunning: Int = 1

const val RmStatusStopped: Int = 2

const val RmStatusStoppedOther: Int = 4

const val RmStatusRestarted: Int = 8

const val RmStatusErrorOnStop: Int = 16

const val RmStatusErrorOnRestart: Int = 32

const val RmStatusShutdownMasked: Int = 64

const val RmStatusRestartMasked: Int = 128

typealias RM_APP_TYPE = Int

const val RmUnknownApp: Int = 0

const val RmMainWindow: Int = 1

const val RmOtherWindow: Int = 2

const val RmService: Int = 3

const val RmExplorer: Int = 4

const val RmConsole: Int = 5

const val RmCritical: Int = 1000

typealias RM_FILTER_ACTION = Int

const val RmInvalidFilterAction: Int = 0

const val RmNoRestart: Int = 1

const val RmNoShutdown: Int = 2

class RM_FILTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var strFilename: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Process: RM_UNIQUE_PROCESS get() = memberAt(0L)
        var strServiceShortName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var FilterAction: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var FilterTrigger: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cbNextOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias RM_FILTER_TRIGGER = Int

const val RmFilterTriggerInvalid: Int = 0

const val RmFilterTriggerFile: Int = 1

const val RmFilterTriggerProcess: Int = 2

const val RmFilterTriggerService: Int = 3

class RM_PROCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(668, 4)

    val Process: RM_UNIQUE_PROCESS get() = memberAt(0L)
    val strAppName: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val strServiceShortName: CPointer<UShortVar> get() = arrayMemberAt(524L)
    var ApplicationType: Int
        get() = memberAt<IntVar>(652L).value
        set(value) {
            memberAt<IntVar>(652L).value = value
        }
    var AppStatus: UInt
        get() = memberAt<UIntVar>(656L).value
        set(value) {
            memberAt<UIntVar>(656L).value = value
        }
    var TSSessionId: UInt
        get() = memberAt<UIntVar>(660L).value
        set(value) {
            memberAt<UIntVar>(660L).value = value
        }
    var bRestartable: Int
        get() = memberAt<IntVar>(664L).value
        set(value) {
            memberAt<IntVar>(664L).value = value
        }
}

typealias RM_REBOOT_REASON = Int

const val RmRebootReasonNone: Int = 0

const val RmRebootReasonPermissionDenied: Int = 1

const val RmRebootReasonSessionMismatch: Int = 2

const val RmRebootReasonCriticalProcess: Int = 4

const val RmRebootReasonCriticalService: Int = 8

const val RmRebootReasonDetectedSelf: Int = 16

typealias RM_SHUTDOWN_TYPE = Int

const val RmForceShutdown: Int = 1

const val RmShutdownOnlyRegistered: Int = 16

class RM_UNIQUE_PROCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwProcessId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProcessStartTime: platform.windows.FILETIME get() = memberAt(4L)
}

