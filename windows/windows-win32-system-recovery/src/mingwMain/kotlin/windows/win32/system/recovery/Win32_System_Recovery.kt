@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.recovery

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(8)

fun RegisterApplicationRecoveryCallback(pRecoveyCallback: CPointer<*>?, pvParameter: CPointer<*>?, dwPingInterval: UInt, dwFlags: UInt): Int = proc(procs, 0, "KERNEL32.dll", "RegisterApplicationRecoveryCallback").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pRecoveyCallback), address(pvParameter), dwPingInterval.toInt(), dwFlags.toInt())

fun RegisterApplicationRecoveryCallback(pRecoveyCallback: CValuesRef<*>?, pvParameter: CValuesRef<*>?, dwPingInterval: UInt, dwFlags: UInt): Int = memScoped { RegisterApplicationRecoveryCallback(pRecoveyCallback?.getPointer(this), pvParameter?.getPointer(this), dwPingInterval, dwFlags) }

fun UnregisterApplicationRecoveryCallback(): Int = proc(procs, 1, "KERNEL32.dll", "UnregisterApplicationRecoveryCallback").toCPointer<CFunction<() -> Int>>()!!()

fun RegisterApplicationRestart(pwzCommandline: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 2, "KERNEL32.dll", "RegisterApplicationRestart").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pwzCommandline), dwFlags.toInt())

fun RegisterApplicationRestart(pwzCommandline: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RegisterApplicationRestart(pwzCommandline?.getPointer(this), dwFlags) }

fun UnregisterApplicationRestart(): Int = proc(procs, 3, "KERNEL32.dll", "UnregisterApplicationRestart").toCPointer<CFunction<() -> Int>>()!!()

fun GetApplicationRecoveryCallback(hProcess: CPointer<*>?, pRecoveryCallback: CPointer<*>?, ppvParameter: CPointer<*>?, pdwPingInterval: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "GetApplicationRecoveryCallback").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(pRecoveryCallback), address(ppvParameter), address(pdwPingInterval), address(pdwFlags))

fun GetApplicationRecoveryCallback(hProcess: CValuesRef<*>?, pRecoveryCallback: CValuesRef<*>?, ppvParameter: CValuesRef<*>?, pdwPingInterval: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { GetApplicationRecoveryCallback(hProcess?.getPointer(this), pRecoveryCallback?.getPointer(this), ppvParameter?.getPointer(this), pdwPingInterval?.getPointer(this), pdwFlags?.getPointer(this)) }

fun GetApplicationRestartSettings(hProcess: CPointer<*>?, pwzCommandline: CPointer<*>?, pcchSize: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "GetApplicationRestartSettings").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(pwzCommandline), address(pcchSize), address(pdwFlags))

fun GetApplicationRestartSettings(hProcess: CValuesRef<*>?, pwzCommandline: CValuesRef<*>?, pcchSize: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { GetApplicationRestartSettings(hProcess?.getPointer(this), pwzCommandline?.getPointer(this), pcchSize?.getPointer(this), pdwFlags?.getPointer(this)) }

fun ApplicationRecoveryInProgress(pbCancelled: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "ApplicationRecoveryInProgress").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbCancelled))

fun ApplicationRecoveryInProgress(pbCancelled: CValuesRef<*>?): Int = memScoped { ApplicationRecoveryInProgress(pbCancelled?.getPointer(this)) }

fun ApplicationRecoveryFinished(bSuccess: Int): Unit = proc(procs, 7, "KERNEL32.dll", "ApplicationRecoveryFinished").toCPointer<CFunction<(Int) -> Unit>>()!!(bSuccess)

typealias REGISTER_APPLICATION_RESTART_FLAGS = UInt

const val RESTART_NO_CRASH: UInt = 0x1u

const val RESTART_NO_HANG: UInt = 0x2u

const val RESTART_NO_PATCH: UInt = 0x4u

const val RESTART_NO_REBOOT: UInt = 0x8u

