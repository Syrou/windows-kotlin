@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.useraccesslogging

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

fun UalStart(Data: CPointer<*>?): Int = proc(procs, 0, "ualapi.dll", "UalStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(Data))

fun UalStart(Data: CValuesRef<*>?): Int = memScoped { UalStart(Data?.getPointer(this)) }

fun UalStop(Data: CPointer<*>?): Int = proc(procs, 1, "ualapi.dll", "UalStop").toCPointer<CFunction<(Long) -> Int>>()!!(address(Data))

fun UalStop(Data: CValuesRef<*>?): Int = memScoped { UalStop(Data?.getPointer(this)) }

fun UalInstrument(Data: CPointer<*>?): Int = proc(procs, 2, "ualapi.dll", "UalInstrument").toCPointer<CFunction<(Long) -> Int>>()!!(address(Data))

fun UalInstrument(Data: CValuesRef<*>?): Int = memScoped { UalInstrument(Data?.getPointer(this)) }

fun UalRegisterProduct(wszProductName: CPointer<*>?, wszRoleName: CPointer<*>?, wszGuid: CPointer<*>?): Int = proc(procs, 3, "ualapi.dll", "UalRegisterProduct").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(wszProductName), address(wszRoleName), address(wszGuid))

fun UalRegisterProduct(wszProductName: CValuesRef<*>?, wszRoleName: CValuesRef<*>?, wszGuid: CValuesRef<*>?): Int = memScoped { UalRegisterProduct(wszProductName?.getPointer(this), wszRoleName?.getPointer(this), wszGuid?.getPointer(this)) }

class UAL_DATA_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(688, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RoleGuid: GUID get() = memberAt(4L)
    val TenantId: GUID get() = memberAt(20L)
    val Address: windows.win32.networking.winsock.SOCKADDR_STORAGE get() = memberAt(40L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(168L)
}

