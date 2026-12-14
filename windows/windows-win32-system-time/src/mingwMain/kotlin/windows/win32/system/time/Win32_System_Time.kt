@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.time

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(15)

const val wszW32TimeRegKeyTimeProviders: String = "System\\CurrentControlSet\\Services\\W32Time\\TimeProviders"

const val wszW32TimeRegKeyPolicyTimeProviders: String = "Software\\Policies\\Microsoft\\W32Time\\TimeProviders"

const val wszW32TimeRegValueEnabled: String = "Enabled"

const val wszW32TimeRegValueDllName: String = "DllName"

const val wszW32TimeRegValueInputProvider: String = "InputProvider"

const val wszW32TimeRegValueMetaDataProvider: String = "MetaDataProvider"

const val TSF_Hardware: UInt = 0x1u

const val TSF_Authenticated: UInt = 0x2u

const val TSF_IPv6: UInt = 0x4u

const val TSF_SignatureAuthenticated: UInt = 0x8u

const val TIME_ZONE_ID_INVALID: UInt = 0xffffffffu

fun SystemTimeToTzSpecificLocalTime(lpTimeZoneInformation: CPointer<*>?, lpUniversalTime: CPointer<*>?, lpLocalTime: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "SystemTimeToTzSpecificLocalTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeZoneInformation), address(lpUniversalTime), address(lpLocalTime))

fun SystemTimeToTzSpecificLocalTime(lpTimeZoneInformation: CValuesRef<*>?, lpUniversalTime: CValuesRef<*>?, lpLocalTime: CValuesRef<*>?): Int = memScoped { SystemTimeToTzSpecificLocalTime(lpTimeZoneInformation?.getPointer(this), lpUniversalTime?.getPointer(this), lpLocalTime?.getPointer(this)) }

fun TzSpecificLocalTimeToSystemTime(lpTimeZoneInformation: CPointer<*>?, lpLocalTime: CPointer<*>?, lpUniversalTime: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "TzSpecificLocalTimeToSystemTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeZoneInformation), address(lpLocalTime), address(lpUniversalTime))

fun TzSpecificLocalTimeToSystemTime(lpTimeZoneInformation: CValuesRef<*>?, lpLocalTime: CValuesRef<*>?, lpUniversalTime: CValuesRef<*>?): Int = memScoped { TzSpecificLocalTimeToSystemTime(lpTimeZoneInformation?.getPointer(this), lpLocalTime?.getPointer(this), lpUniversalTime?.getPointer(this)) }

fun FileTimeToSystemTime(lpFileTime: CPointer<*>?, lpSystemTime: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "FileTimeToSystemTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileTime), address(lpSystemTime))

fun FileTimeToSystemTime(lpFileTime: CValuesRef<*>?, lpSystemTime: CValuesRef<*>?): Int = memScoped { FileTimeToSystemTime(lpFileTime?.getPointer(this), lpSystemTime?.getPointer(this)) }

fun SystemTimeToFileTime(lpSystemTime: CPointer<*>?, lpFileTime: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "SystemTimeToFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpSystemTime), address(lpFileTime))

fun SystemTimeToFileTime(lpSystemTime: CValuesRef<*>?, lpFileTime: CValuesRef<*>?): Int = memScoped { SystemTimeToFileTime(lpSystemTime?.getPointer(this), lpFileTime?.getPointer(this)) }

fun GetTimeZoneInformation(lpTimeZoneInformation: CPointer<*>?): UInt = proc(procs, 4, "KERNEL32.dll", "GetTimeZoneInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpTimeZoneInformation)).toUInt()

fun GetTimeZoneInformation(lpTimeZoneInformation: CValuesRef<*>?): UInt = memScoped { GetTimeZoneInformation(lpTimeZoneInformation?.getPointer(this)) }

fun SetTimeZoneInformation(lpTimeZoneInformation: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "SetTimeZoneInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpTimeZoneInformation))

fun SetTimeZoneInformation(lpTimeZoneInformation: CValuesRef<*>?): Int = memScoped { SetTimeZoneInformation(lpTimeZoneInformation?.getPointer(this)) }

fun SetDynamicTimeZoneInformation(lpTimeZoneInformation: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "SetDynamicTimeZoneInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpTimeZoneInformation))

fun SetDynamicTimeZoneInformation(lpTimeZoneInformation: CValuesRef<*>?): Int = memScoped { SetDynamicTimeZoneInformation(lpTimeZoneInformation?.getPointer(this)) }

fun GetDynamicTimeZoneInformation(pTimeZoneInformation: CPointer<*>?): UInt = proc(procs, 7, "KERNEL32.dll", "GetDynamicTimeZoneInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTimeZoneInformation)).toUInt()

fun GetDynamicTimeZoneInformation(pTimeZoneInformation: CValuesRef<*>?): UInt = memScoped { GetDynamicTimeZoneInformation(pTimeZoneInformation?.getPointer(this)) }

fun GetTimeZoneInformationForYear(wYear: UShort, pdtzi: CPointer<*>?, ptzi: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "GetTimeZoneInformationForYear").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(wYear.toInt(), address(pdtzi), address(ptzi))

fun GetTimeZoneInformationForYear(wYear: UShort, pdtzi: CValuesRef<*>?, ptzi: CValuesRef<*>?): Int = memScoped { GetTimeZoneInformationForYear(wYear, pdtzi?.getPointer(this), ptzi?.getPointer(this)) }

fun EnumDynamicTimeZoneInformation(dwIndex: UInt, lpTimeZoneInformation: CPointer<*>?): UInt = proc(procs, 9, "ADVAPI32.dll", "EnumDynamicTimeZoneInformation").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwIndex.toInt(), address(lpTimeZoneInformation)).toUInt()

fun EnumDynamicTimeZoneInformation(dwIndex: UInt, lpTimeZoneInformation: CValuesRef<*>?): UInt = memScoped { EnumDynamicTimeZoneInformation(dwIndex, lpTimeZoneInformation?.getPointer(this)) }

fun GetDynamicTimeZoneInformationEffectiveYears(lpTimeZoneInformation: CPointer<*>?, FirstYear: CPointer<*>?, LastYear: CPointer<*>?): UInt = proc(procs, 10, "ADVAPI32.dll", "GetDynamicTimeZoneInformationEffectiveYears").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeZoneInformation), address(FirstYear), address(LastYear)).toUInt()

fun GetDynamicTimeZoneInformationEffectiveYears(lpTimeZoneInformation: CValuesRef<*>?, FirstYear: CValuesRef<*>?, LastYear: CValuesRef<*>?): UInt = memScoped { GetDynamicTimeZoneInformationEffectiveYears(lpTimeZoneInformation?.getPointer(this), FirstYear?.getPointer(this), LastYear?.getPointer(this)) }

fun SystemTimeToTzSpecificLocalTimeEx(lpTimeZoneInformation: CPointer<*>?, lpUniversalTime: CPointer<*>?, lpLocalTime: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "SystemTimeToTzSpecificLocalTimeEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeZoneInformation), address(lpUniversalTime), address(lpLocalTime))

fun SystemTimeToTzSpecificLocalTimeEx(lpTimeZoneInformation: CValuesRef<*>?, lpUniversalTime: CValuesRef<*>?, lpLocalTime: CValuesRef<*>?): Int = memScoped { SystemTimeToTzSpecificLocalTimeEx(lpTimeZoneInformation?.getPointer(this), lpUniversalTime?.getPointer(this), lpLocalTime?.getPointer(this)) }

fun TzSpecificLocalTimeToSystemTimeEx(lpTimeZoneInformation: CPointer<*>?, lpLocalTime: CPointer<*>?, lpUniversalTime: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "TzSpecificLocalTimeToSystemTimeEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeZoneInformation), address(lpLocalTime), address(lpUniversalTime))

fun TzSpecificLocalTimeToSystemTimeEx(lpTimeZoneInformation: CValuesRef<*>?, lpLocalTime: CValuesRef<*>?, lpUniversalTime: CValuesRef<*>?): Int = memScoped { TzSpecificLocalTimeToSystemTimeEx(lpTimeZoneInformation?.getPointer(this), lpLocalTime?.getPointer(this), lpUniversalTime?.getPointer(this)) }

fun LocalFileTimeToLocalSystemTime(timeZoneInformation: CPointer<*>?, localFileTime: CPointer<*>?, localSystemTime: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "LocalFileTimeToLocalSystemTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(timeZoneInformation), address(localFileTime), address(localSystemTime))

fun LocalFileTimeToLocalSystemTime(timeZoneInformation: CValuesRef<*>?, localFileTime: CValuesRef<*>?, localSystemTime: CValuesRef<*>?): Int = memScoped { LocalFileTimeToLocalSystemTime(timeZoneInformation?.getPointer(this), localFileTime?.getPointer(this), localSystemTime?.getPointer(this)) }

fun LocalSystemTimeToLocalFileTime(timeZoneInformation: CPointer<*>?, localSystemTime: CPointer<*>?, localFileTime: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "LocalSystemTimeToLocalFileTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(timeZoneInformation), address(localSystemTime), address(localFileTime))

fun LocalSystemTimeToLocalFileTime(timeZoneInformation: CValuesRef<*>?, localSystemTime: CValuesRef<*>?, localFileTime: CValuesRef<*>?): Int = memScoped { LocalSystemTimeToLocalFileTime(timeZoneInformation?.getPointer(this), localSystemTime?.getPointer(this), localFileTime?.getPointer(this)) }

class DYNAMIC_TIME_ZONE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(432, 4)

    var Bias: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val StandardName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val StandardDate: platform.windows.SYSTEMTIME get() = memberAt(68L)
    var StandardBias: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    val DaylightName: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val DaylightDate: platform.windows.SYSTEMTIME get() = memberAt(152L)
    var DaylightBias: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
    val TimeZoneKeyName: CPointer<UShortVar> get() = arrayMemberAt(172L)
    var DynamicDaylightTimeDisabled: UByte
        get() = memberAt<UByteVar>(428L).value
        set(value) {
            memberAt<UByteVar>(428L).value = value
        }
}

class TIME_ZONE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    var Bias: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val StandardName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val StandardDate: platform.windows.SYSTEMTIME get() = memberAt(68L)
    var StandardBias: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    val DaylightName: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val DaylightDate: platform.windows.SYSTEMTIME get() = memberAt(152L)
    var DaylightBias: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
}

