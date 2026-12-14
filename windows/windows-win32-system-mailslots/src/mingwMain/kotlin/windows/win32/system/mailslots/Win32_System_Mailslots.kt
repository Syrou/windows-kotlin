@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.mailslots

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

fun CreateMailslotA(lpName: CPointer<*>?, nMaxMessageSize: UInt, lReadTimeout: UInt, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 0, "KERNEL32.dll", "CreateMailslotA").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpName), nMaxMessageSize.toInt(), lReadTimeout.toInt(), address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateMailslotA(lpName: CValuesRef<*>?, nMaxMessageSize: UInt, lReadTimeout: UInt, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMailslotA(lpName?.getPointer(this), nMaxMessageSize, lReadTimeout, lpSecurityAttributes?.getPointer(this)) }

fun CreateMailslotW(lpName: CPointer<*>?, nMaxMessageSize: UInt, lReadTimeout: UInt, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 1, "KERNEL32.dll", "CreateMailslotW").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpName), nMaxMessageSize.toInt(), lReadTimeout.toInt(), address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateMailslotW(lpName: CValuesRef<*>?, nMaxMessageSize: UInt, lReadTimeout: UInt, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMailslotW(lpName?.getPointer(this), nMaxMessageSize, lReadTimeout, lpSecurityAttributes?.getPointer(this)) }

fun GetMailslotInfo(hMailslot: CPointer<*>?, lpMaxMessageSize: CPointer<*>?, lpNextSize: CPointer<*>?, lpMessageCount: CPointer<*>?, lpReadTimeout: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "GetMailslotInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hMailslot), address(lpMaxMessageSize), address(lpNextSize), address(lpMessageCount), address(lpReadTimeout))

fun GetMailslotInfo(hMailslot: CValuesRef<*>?, lpMaxMessageSize: CValuesRef<*>?, lpNextSize: CValuesRef<*>?, lpMessageCount: CValuesRef<*>?, lpReadTimeout: CValuesRef<*>?): Int = memScoped { GetMailslotInfo(hMailslot?.getPointer(this), lpMaxMessageSize?.getPointer(this), lpNextSize?.getPointer(this), lpMessageCount?.getPointer(this), lpReadTimeout?.getPointer(this)) }

fun SetMailslotInfo(hMailslot: CPointer<*>?, lReadTimeout: UInt): Int = proc(procs, 3, "KERNEL32.dll", "SetMailslotInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMailslot), lReadTimeout.toInt())

fun SetMailslotInfo(hMailslot: CValuesRef<*>?, lReadTimeout: UInt): Int = memScoped { SetMailslotInfo(hMailslot?.getPointer(this), lReadTimeout) }

