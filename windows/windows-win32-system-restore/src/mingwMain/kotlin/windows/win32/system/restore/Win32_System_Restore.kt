@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.restore

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

const val MIN_EVENT: UInt = 0x64u

const val BEGIN_NESTED_SYSTEM_CHANGE_NORP: UInt = 0x68u

const val MAX_EVENT: UInt = 0x68u

const val MIN_RPT: UInt = 0x0u

const val DESKTOP_SETTING: UInt = 0x2u

const val ACCESSIBILITY_SETTING: UInt = 0x3u

const val OE_SETTING: UInt = 0x4u

const val APPLICATION_RUN: UInt = 0x5u

const val RESTORE: UInt = 0x6u

const val CHECKPOINT: UInt = 0x7u

const val WINDOWS_SHUTDOWN: UInt = 0x8u

const val WINDOWS_BOOT: UInt = 0x9u

const val FIRSTRUN: UInt = 0xbu

const val BACKUP_RECOVERY: UInt = 0xeu

const val BACKUP: UInt = 0xfu

const val MANUAL_CHECKPOINT: UInt = 0x10u

const val WINDOWS_UPDATE: UInt = 0x11u

const val CRITICAL_UPDATE: UInt = 0x12u

const val MAX_RPT: UInt = 0x12u

const val MAX_DESC: UInt = 0x40u

const val MAX_DESC_W: UInt = 0x100u

fun SRSetRestorePointA(pRestorePtSpec: CPointer<*>?, pSMgrStatus: CPointer<*>?): Int = proc(procs, 0, "sfc.dll", "SRSetRestorePointA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRestorePtSpec), address(pSMgrStatus))

fun SRSetRestorePointA(pRestorePtSpec: CValuesRef<*>?, pSMgrStatus: CValuesRef<*>?): Int = memScoped { SRSetRestorePointA(pRestorePtSpec?.getPointer(this), pSMgrStatus?.getPointer(this)) }

fun SRSetRestorePointW(pRestorePtSpec: CPointer<*>?, pSMgrStatus: CPointer<*>?): Int = proc(procs, 1, "sfc.dll", "SRSetRestorePointW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRestorePtSpec), address(pSMgrStatus))

fun SRSetRestorePointW(pRestorePtSpec: CValuesRef<*>?, pSMgrStatus: CValuesRef<*>?): Int = memScoped { SRSetRestorePointW(pRestorePtSpec?.getPointer(this), pSMgrStatus?.getPointer(this)) }

fun SRRemoveRestorePoint(dwRPNum: UInt): UInt = proc(procs, 2, "SrClient.dll", "SRRemoveRestorePoint").toCPointer<CFunction<(Int) -> Int>>()!!(dwRPNum.toInt()).toUInt()

class RESTOREPOINTINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    var dwEventType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRestorePtType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var llSequenceNumber: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(16L)
}

class RESTOREPOINTINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 1)

    val ftCreation: platform.windows.FILETIME get() = memberAt(0L)
    var dwEventType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRestorePtType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRPNum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class RESTOREPOINTINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 1)

    var dwEventType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRestorePtType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var llSequenceNumber: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

typealias RESTOREPOINTINFO_EVENT_TYPE = UInt

const val BEGIN_NESTED_SYSTEM_CHANGE: UInt = 0x66u

const val BEGIN_SYSTEM_CHANGE: UInt = 0x64u

const val END_NESTED_SYSTEM_CHANGE: UInt = 0x67u

const val END_SYSTEM_CHANGE: UInt = 0x65u

typealias RESTOREPOINTINFO_TYPE = UInt

const val APPLICATION_INSTALL: UInt = 0x0u

const val APPLICATION_UNINSTALL: UInt = 0x1u

const val DEVICE_DRIVER_INSTALL: UInt = 0xau

const val MODIFY_SETTINGS: UInt = 0xcu

const val CANCELLED_OPERATION: UInt = 0xdu

class STATEMGRSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var nStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var llSequenceNumber: Long
        get() = memberAt<LongVar>(4L).value
        set(value) {
            memberAt<LongVar>(4L).value = value
        }
}

