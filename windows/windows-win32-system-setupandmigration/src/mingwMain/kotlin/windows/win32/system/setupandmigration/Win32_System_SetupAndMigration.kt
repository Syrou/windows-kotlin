@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.setupandmigration

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

fun OOBEComplete(isOOBEComplete: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "OOBEComplete").toCPointer<CFunction<(Long) -> Int>>()!!(address(isOOBEComplete))

fun OOBEComplete(isOOBEComplete: CValuesRef<*>?): Int = memScoped { OOBEComplete(isOOBEComplete?.getPointer(this)) }

fun RegisterWaitUntilOOBECompleted(OOBECompletedCallback: CPointer<*>?, CallbackContext: CPointer<*>?, WaitHandle: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "RegisterWaitUntilOOBECompleted").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(OOBECompletedCallback), address(CallbackContext), address(WaitHandle))

fun RegisterWaitUntilOOBECompleted(OOBECompletedCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, WaitHandle: CValuesRef<*>?): Int = memScoped { RegisterWaitUntilOOBECompleted(OOBECompletedCallback?.getPointer(this), CallbackContext?.getPointer(this), WaitHandle?.getPointer(this)) }

fun UnregisterWaitUntilOOBECompleted(WaitHandle: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "UnregisterWaitUntilOOBECompleted").toCPointer<CFunction<(Long) -> Int>>()!!(address(WaitHandle))

fun UnregisterWaitUntilOOBECompleted(WaitHandle: CValuesRef<*>?): Int = memScoped { UnregisterWaitUntilOOBECompleted(WaitHandle?.getPointer(this)) }

