@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.shutdown

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(14)

const val MAX_REASON_NAME_LEN: UInt = 0x40u

const val MAX_REASON_DESC_LEN: UInt = 0x100u

const val MAX_REASON_BUGID_LEN: UInt = 0x20u

const val MAX_REASON_COMMENT_LEN: UInt = 0x200u

const val SHUTDOWN_TYPE_LEN: UInt = 0x20u

const val POLICY_SHOWREASONUI_NEVER: UInt = 0x0u

const val POLICY_SHOWREASONUI_ALWAYS: UInt = 0x1u

const val POLICY_SHOWREASONUI_WORKSTATIONONLY: UInt = 0x2u

const val POLICY_SHOWREASONUI_SERVERONLY: UInt = 0x3u

const val SNAPSHOT_POLICY_NEVER: UInt = 0x0u

const val SNAPSHOT_POLICY_ALWAYS: UInt = 0x1u

const val SNAPSHOT_POLICY_UNPLANNED: UInt = 0x2u

const val MAX_NUM_REASONS: UInt = 0x100u

fun InitiateSystemShutdownA(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int): Int = proc(procs, 0, "ADVAPI32.dll", "InitiateSystemShutdownA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwTimeout.toInt(), bForceAppsClosed, bRebootAfterShutdown)

fun InitiateSystemShutdownA(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int): Int = memScoped { InitiateSystemShutdownA(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwTimeout, bForceAppsClosed, bRebootAfterShutdown) }

fun InitiateSystemShutdownW(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int): Int = proc(procs, 1, "ADVAPI32.dll", "InitiateSystemShutdownW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwTimeout.toInt(), bForceAppsClosed, bRebootAfterShutdown)

fun InitiateSystemShutdownW(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int): Int = memScoped { InitiateSystemShutdownW(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwTimeout, bForceAppsClosed, bRebootAfterShutdown) }

fun AbortSystemShutdownA(lpMachineName: CPointer<*>?): Int = proc(procs, 2, "ADVAPI32.dll", "AbortSystemShutdownA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpMachineName))

fun AbortSystemShutdownA(lpMachineName: CValuesRef<*>?): Int = memScoped { AbortSystemShutdownA(lpMachineName?.getPointer(this)) }

fun AbortSystemShutdownW(lpMachineName: CPointer<*>?): Int = proc(procs, 3, "ADVAPI32.dll", "AbortSystemShutdownW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpMachineName))

fun AbortSystemShutdownW(lpMachineName: CValuesRef<*>?): Int = memScoped { AbortSystemShutdownW(lpMachineName?.getPointer(this)) }

fun InitiateSystemShutdownExA(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int, dwReason: UInt): Int = proc(procs, 4, "ADVAPI32.dll", "InitiateSystemShutdownExA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwTimeout.toInt(), bForceAppsClosed, bRebootAfterShutdown, dwReason.toInt())

fun InitiateSystemShutdownExA(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int, dwReason: UInt): Int = memScoped { InitiateSystemShutdownExA(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwTimeout, bForceAppsClosed, bRebootAfterShutdown, dwReason) }

fun InitiateSystemShutdownExW(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int, dwReason: UInt): Int = proc(procs, 5, "ADVAPI32.dll", "InitiateSystemShutdownExW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwTimeout.toInt(), bForceAppsClosed, bRebootAfterShutdown, dwReason.toInt())

fun InitiateSystemShutdownExW(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwTimeout: UInt, bForceAppsClosed: Int, bRebootAfterShutdown: Int, dwReason: UInt): Int = memScoped { InitiateSystemShutdownExW(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwTimeout, bForceAppsClosed, bRebootAfterShutdown, dwReason) }

fun InitiateShutdownA(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwGracePeriod: UInt, dwShutdownFlags: UInt, dwReason: UInt): UInt = proc(procs, 6, "ADVAPI32.dll", "InitiateShutdownA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwGracePeriod.toInt(), dwShutdownFlags.toInt(), dwReason.toInt()).toUInt()

fun InitiateShutdownA(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwGracePeriod: UInt, dwShutdownFlags: UInt, dwReason: UInt): UInt = memScoped { InitiateShutdownA(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwGracePeriod, dwShutdownFlags, dwReason) }

fun InitiateShutdownW(lpMachineName: CPointer<*>?, lpMessage: CPointer<*>?, dwGracePeriod: UInt, dwShutdownFlags: UInt, dwReason: UInt): UInt = proc(procs, 7, "ADVAPI32.dll", "InitiateShutdownW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMachineName), address(lpMessage), dwGracePeriod.toInt(), dwShutdownFlags.toInt(), dwReason.toInt()).toUInt()

fun InitiateShutdownW(lpMachineName: CValuesRef<*>?, lpMessage: CValuesRef<*>?, dwGracePeriod: UInt, dwShutdownFlags: UInt, dwReason: UInt): UInt = memScoped { InitiateShutdownW(lpMachineName?.getPointer(this), lpMessage?.getPointer(this), dwGracePeriod, dwShutdownFlags, dwReason) }

fun CheckForHiberboot(pHiberboot: CPointer<*>?, bClearFlag: UByte): UInt = proc(procs, 8, "ADVAPI32.dll", "CheckForHiberboot").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pHiberboot), bClearFlag.toInt()).toUInt()

fun CheckForHiberboot(pHiberboot: CValuesRef<*>?, bClearFlag: UByte): UInt = memScoped { CheckForHiberboot(pHiberboot?.getPointer(this), bClearFlag) }

fun ExitWindowsEx(uFlags: UInt, dwReason: UInt): Int = proc(procs, 9, "USER32.dll", "ExitWindowsEx").toCPointer<CFunction<(Int, Int) -> Int>>()!!(uFlags.toInt(), dwReason.toInt())

fun LockWorkStation(): Int = proc(procs, 10, "USER32.dll", "LockWorkStation").toCPointer<CFunction<() -> Int>>()!!()

fun ShutdownBlockReasonCreate(hWnd: CPointer<*>?, pwszReason: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "ShutdownBlockReasonCreate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(pwszReason))

fun ShutdownBlockReasonCreate(hWnd: CValuesRef<*>?, pwszReason: CValuesRef<*>?): Int = memScoped { ShutdownBlockReasonCreate(hWnd?.getPointer(this), pwszReason?.getPointer(this)) }

fun ShutdownBlockReasonQuery(hWnd: CPointer<*>?, pwszBuff: CPointer<*>?, pcchBuff: CPointer<*>?): Int = proc(procs, 12, "USER32.dll", "ShutdownBlockReasonQuery").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(pwszBuff), address(pcchBuff))

fun ShutdownBlockReasonQuery(hWnd: CValuesRef<*>?, pwszBuff: CValuesRef<*>?, pcchBuff: CValuesRef<*>?): Int = memScoped { ShutdownBlockReasonQuery(hWnd?.getPointer(this), pwszBuff?.getPointer(this), pcchBuff?.getPointer(this)) }

fun ShutdownBlockReasonDestroy(hWnd: CPointer<*>?): Int = proc(procs, 13, "USER32.dll", "ShutdownBlockReasonDestroy").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun ShutdownBlockReasonDestroy(hWnd: CValuesRef<*>?): Int = memScoped { ShutdownBlockReasonDestroy(hWnd?.getPointer(this)) }

typealias EXIT_WINDOWS_FLAGS = UInt

const val EWX_LOGOFF: UInt = 0x0u

const val EWX_SHUTDOWN: UInt = 0x1u

const val EWX_REBOOT: UInt = 0x2u

const val EWX_FORCE: UInt = 0x4u

const val EWX_POWEROFF: UInt = 0x8u

const val EWX_FORCEIFHUNG: UInt = 0x10u

const val EWX_QUICKRESOLVE: UInt = 0x20u

const val EWX_RESTARTAPPS: UInt = 0x40u

const val EWX_HYBRID_SHUTDOWN: UInt = 0x400000u

const val EWX_BOOTOPTIONS: UInt = 0x1000000u

const val EWX_ARSO: UInt = 0x4000000u

const val EWX_CHECK_SAFE_FOR_SERVER: UInt = 0x8000000u

const val EWX_SYSTEM_INITIATED: UInt = 0x10000000u

typealias SHUTDOWN_FLAGS = UInt

const val SHUTDOWN_FORCE_OTHERS: UInt = 0x1u

const val SHUTDOWN_FORCE_SELF: UInt = 0x2u

const val SHUTDOWN_RESTART: UInt = 0x4u

const val SHUTDOWN_POWEROFF: UInt = 0x8u

const val SHUTDOWN_NOREBOOT: UInt = 0x10u

const val SHUTDOWN_GRACE_OVERRIDE: UInt = 0x20u

const val SHUTDOWN_INSTALL_UPDATES: UInt = 0x40u

const val SHUTDOWN_RESTARTAPPS: UInt = 0x80u

const val SHUTDOWN_SKIP_SVC_PRESHUTDOWN: UInt = 0x100u

const val SHUTDOWN_HYBRID: UInt = 0x200u

const val SHUTDOWN_RESTART_BOOTOPTIONS: UInt = 0x400u

const val SHUTDOWN_SOFT_REBOOT: UInt = 0x800u

const val SHUTDOWN_MOBILE_UI: UInt = 0x1000u

const val SHUTDOWN_ARSO: UInt = 0x2000u

const val SHUTDOWN_CHECK_SAFE_FOR_SERVER: UInt = 0x4000u

const val SHUTDOWN_VAIL_CONTAINER: UInt = 0x8000u

const val SHUTDOWN_SYSTEM_INITIATED: UInt = 0x10000u

const val SHUTDOWN_UPDATE_POWEROFF: UInt = 0x20000u

typealias SHUTDOWN_REASON = UInt

const val SHTDN_REASON_NONE: UInt = 0x0u

const val SHTDN_REASON_FLAG_COMMENT_REQUIRED: UInt = 0x1000000u

const val SHTDN_REASON_FLAG_DIRTY_PROBLEM_ID_REQUIRED: UInt = 0x2000000u

const val SHTDN_REASON_FLAG_CLEAN_UI: UInt = 0x4000000u

const val SHTDN_REASON_FLAG_DIRTY_UI: UInt = 0x8000000u

const val SHTDN_REASON_FLAG_MOBILE_UI_RESERVED: UInt = 0x10000000u

const val SHTDN_REASON_FLAG_USER_DEFINED: UInt = 0x40000000u

const val SHTDN_REASON_FLAG_PLANNED: UInt = 0x80000000u

const val SHTDN_REASON_MAJOR_OTHER: UInt = 0x0u

const val SHTDN_REASON_MAJOR_NONE: UInt = 0x0u

const val SHTDN_REASON_MAJOR_HARDWARE: UInt = 0x10000u

const val SHTDN_REASON_MAJOR_OPERATINGSYSTEM: UInt = 0x20000u

const val SHTDN_REASON_MAJOR_SOFTWARE: UInt = 0x30000u

const val SHTDN_REASON_MAJOR_APPLICATION: UInt = 0x40000u

const val SHTDN_REASON_MAJOR_SYSTEM: UInt = 0x50000u

const val SHTDN_REASON_MAJOR_POWER: UInt = 0x60000u

const val SHTDN_REASON_MAJOR_LEGACY_API: UInt = 0x70000u

const val SHTDN_REASON_MINOR_OTHER: UInt = 0x0u

const val SHTDN_REASON_MINOR_NONE: UInt = 0xffu

const val SHTDN_REASON_MINOR_MAINTENANCE: UInt = 0x1u

const val SHTDN_REASON_MINOR_INSTALLATION: UInt = 0x2u

const val SHTDN_REASON_MINOR_UPGRADE: UInt = 0x3u

const val SHTDN_REASON_MINOR_RECONFIG: UInt = 0x4u

const val SHTDN_REASON_MINOR_HUNG: UInt = 0x5u

const val SHTDN_REASON_MINOR_UNSTABLE: UInt = 0x6u

const val SHTDN_REASON_MINOR_DISK: UInt = 0x7u

const val SHTDN_REASON_MINOR_PROCESSOR: UInt = 0x8u

const val SHTDN_REASON_MINOR_NETWORKCARD: UInt = 0x9u

const val SHTDN_REASON_MINOR_POWER_SUPPLY: UInt = 0xau

const val SHTDN_REASON_MINOR_CORDUNPLUGGED: UInt = 0xbu

const val SHTDN_REASON_MINOR_ENVIRONMENT: UInt = 0xcu

const val SHTDN_REASON_MINOR_HARDWARE_DRIVER: UInt = 0xdu

const val SHTDN_REASON_MINOR_OTHERDRIVER: UInt = 0xeu

const val SHTDN_REASON_MINOR_BLUESCREEN: UInt = 0xfu

const val SHTDN_REASON_MINOR_SERVICEPACK: UInt = 0x10u

const val SHTDN_REASON_MINOR_HOTFIX: UInt = 0x11u

const val SHTDN_REASON_MINOR_SECURITYFIX: UInt = 0x12u

const val SHTDN_REASON_MINOR_SECURITY: UInt = 0x13u

const val SHTDN_REASON_MINOR_NETWORK_CONNECTIVITY: UInt = 0x14u

const val SHTDN_REASON_MINOR_WMI: UInt = 0x15u

const val SHTDN_REASON_MINOR_SERVICEPACK_UNINSTALL: UInt = 0x16u

const val SHTDN_REASON_MINOR_HOTFIX_UNINSTALL: UInt = 0x17u

const val SHTDN_REASON_MINOR_SECURITYFIX_UNINSTALL: UInt = 0x18u

const val SHTDN_REASON_MINOR_MMC: UInt = 0x19u

const val SHTDN_REASON_MINOR_SYSTEMRESTORE: UInt = 0x1au

const val SHTDN_REASON_MINOR_TERMSRV: UInt = 0x20u

const val SHTDN_REASON_MINOR_DC_PROMOTION: UInt = 0x21u

const val SHTDN_REASON_MINOR_DC_DEMOTION: UInt = 0x22u

const val SHTDN_REASON_UNKNOWN: UInt = 0xffu

const val SHTDN_REASON_LEGACY_API: UInt = 0x80070000u

const val SHTDN_REASON_VALID_BIT_MASK: UInt = 0xc0ffffffu

