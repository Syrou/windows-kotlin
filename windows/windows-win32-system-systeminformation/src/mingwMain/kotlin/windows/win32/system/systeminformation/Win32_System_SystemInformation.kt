@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.systeminformation

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(64)

const val NTDDI_WIN2K: UInt = 0x5000000u

const val NTDDI_WINXP: UInt = 0x5010000u

const val NTDDI_WINXPSP2: UInt = 0x5010200u

const val NTDDI_WS03SP1: UInt = 0x5020100u

const val NTDDI_VISTA: UInt = 0x6000000u

const val NTDDI_VISTASP1: UInt = 0x6000100u

const val NTDDI_WIN7: UInt = 0x6010000u

const val NTDDI_WIN8: UInt = 0x6020000u

const val NTDDI_WINBLUE: UInt = 0x6030000u

const val NTDDI_WINTHRESHOLD: UInt = 0xa000000u

const val SYSTEM_CPU_SET_INFORMATION_PARKED: UInt = 0x1u

const val SYSTEM_CPU_SET_INFORMATION_ALLOCATED: UInt = 0x2u

const val SYSTEM_CPU_SET_INFORMATION_ALLOCATED_TO_TARGET_PROCESS: UInt = 0x4u

const val SYSTEM_CPU_SET_INFORMATION_REALTIME: UInt = 0x8u

const val _WIN32_WINNT_NT4: UInt = 0x400u

const val _WIN32_WINNT_WIN2K: UInt = 0x500u

const val _WIN32_WINNT_WINXP: UInt = 0x501u

const val _WIN32_WINNT_WS03: UInt = 0x502u

const val _WIN32_WINNT_WIN6: UInt = 0x600u

const val _WIN32_WINNT_VISTA: UInt = 0x600u

const val _WIN32_WINNT_WS08: UInt = 0x600u

const val _WIN32_WINNT_LONGHORN: UInt = 0x600u

const val _WIN32_WINNT_WIN7: UInt = 0x601u

const val _WIN32_WINNT_WIN8: UInt = 0x602u

const val _WIN32_WINNT_WINBLUE: UInt = 0x603u

const val _WIN32_WINNT_WINTHRESHOLD: UInt = 0xa00u

const val _WIN32_WINNT_WIN10: UInt = 0xa00u

const val _WIN32_IE_IE20: UInt = 0x200u

const val _WIN32_IE_IE30: UInt = 0x300u

const val _WIN32_IE_IE302: UInt = 0x302u

const val _WIN32_IE_IE40: UInt = 0x400u

const val _WIN32_IE_IE401: UInt = 0x401u

const val _WIN32_IE_IE50: UInt = 0x500u

const val _WIN32_IE_IE501: UInt = 0x501u

const val _WIN32_IE_IE55: UInt = 0x550u

const val _WIN32_IE_IE60: UInt = 0x600u

const val _WIN32_IE_IE60SP1: UInt = 0x601u

const val _WIN32_IE_IE60SP2: UInt = 0x603u

const val _WIN32_IE_IE70: UInt = 0x700u

const val _WIN32_IE_IE80: UInt = 0x800u

const val _WIN32_IE_IE90: UInt = 0x900u

const val _WIN32_IE_IE100: UInt = 0xa00u

const val _WIN32_IE_IE110: UInt = 0xa00u

const val _WIN32_IE_NT4: UInt = 0x200u

const val _WIN32_IE_NT4SP1: UInt = 0x200u

const val _WIN32_IE_NT4SP2: UInt = 0x200u

const val _WIN32_IE_NT4SP3: UInt = 0x302u

const val _WIN32_IE_NT4SP4: UInt = 0x401u

const val _WIN32_IE_NT4SP5: UInt = 0x401u

const val _WIN32_IE_NT4SP6: UInt = 0x500u

const val _WIN32_IE_WIN98: UInt = 0x401u

const val _WIN32_IE_WIN98SE: UInt = 0x500u

const val _WIN32_IE_WINME: UInt = 0x550u

const val _WIN32_IE_WIN2K: UInt = 0x501u

const val _WIN32_IE_WIN2KSP1: UInt = 0x501u

const val _WIN32_IE_WIN2KSP2: UInt = 0x501u

const val _WIN32_IE_WIN2KSP3: UInt = 0x501u

const val _WIN32_IE_WIN2KSP4: UInt = 0x501u

const val _WIN32_IE_XP: UInt = 0x600u

const val _WIN32_IE_XPSP1: UInt = 0x601u

const val _WIN32_IE_XPSP2: UInt = 0x603u

const val _WIN32_IE_WS03: UInt = 0x602u

const val _WIN32_IE_WS03SP1: UInt = 0x603u

const val _WIN32_IE_WIN6: UInt = 0x700u

const val _WIN32_IE_LONGHORN: UInt = 0x700u

const val _WIN32_IE_WIN7: UInt = 0x800u

const val _WIN32_IE_WIN8: UInt = 0xa00u

const val _WIN32_IE_WINBLUE: UInt = 0xa00u

const val _WIN32_IE_WINTHRESHOLD: UInt = 0xa00u

const val _WIN32_IE_WIN10: UInt = 0xa00u

const val NTDDI_WIN4: UInt = 0x4000000u

const val NTDDI_WIN2KSP1: UInt = 0x5000100u

const val NTDDI_WIN2KSP2: UInt = 0x5000200u

const val NTDDI_WIN2KSP3: UInt = 0x5000300u

const val NTDDI_WIN2KSP4: UInt = 0x5000400u

const val NTDDI_WINXPSP1: UInt = 0x5010100u

const val NTDDI_WINXPSP3: UInt = 0x5010300u

const val NTDDI_WINXPSP4: UInt = 0x5010400u

const val NTDDI_WS03: UInt = 0x5020000u

const val NTDDI_WS03SP2: UInt = 0x5020200u

const val NTDDI_WS03SP3: UInt = 0x5020300u

const val NTDDI_WS03SP4: UInt = 0x5020400u

const val NTDDI_WIN6: UInt = 0x6000000u

const val NTDDI_WIN6SP1: UInt = 0x6000100u

const val NTDDI_WIN6SP2: UInt = 0x6000200u

const val NTDDI_WIN6SP3: UInt = 0x6000300u

const val NTDDI_WIN6SP4: UInt = 0x6000400u

const val NTDDI_VISTASP2: UInt = 0x6000200u

const val NTDDI_VISTASP3: UInt = 0x6000300u

const val NTDDI_VISTASP4: UInt = 0x6000400u

const val NTDDI_LONGHORN: UInt = 0x6000000u

const val NTDDI_WS08: UInt = 0x6000100u

const val NTDDI_WS08SP2: UInt = 0x6000200u

const val NTDDI_WS08SP3: UInt = 0x6000300u

const val NTDDI_WS08SP4: UInt = 0x6000400u

const val NTDDI_WIN10: UInt = 0xa000000u

const val NTDDI_WIN10_TH2: UInt = 0xa000001u

const val NTDDI_WIN10_RS1: UInt = 0xa000002u

const val NTDDI_WIN10_RS2: UInt = 0xa000003u

const val NTDDI_WIN10_RS3: UInt = 0xa000004u

const val NTDDI_WIN10_RS4: UInt = 0xa000005u

const val NTDDI_WIN10_RS5: UInt = 0xa000006u

const val NTDDI_WIN10_19H1: UInt = 0xa000007u

const val NTDDI_WIN10_VB: UInt = 0xa000008u

const val NTDDI_WIN10_MN: UInt = 0xa000009u

const val NTDDI_WIN10_FE: UInt = 0xa00000au

const val NTDDI_WIN10_CO: UInt = 0xa00000bu

const val NTDDI_WIN10_NI: UInt = 0xa00000cu

const val NTDDI_WIN10_CU: UInt = 0xa00000du

const val NTDDI_WIN11_ZN: UInt = 0xa00000eu

const val NTDDI_WIN11_GA: UInt = 0xa00000fu

const val NTDDI_WIN11_GE: UInt = 0xa000010u

const val NTDDI_WIN11_DT: UInt = 0xa000011u

const val NTDDI_WIN11_BR: UInt = 0xa000012u

const val WDK_NTDDI_VERSION: UInt = 0xa000012u

const val OSVERSION_MASK: UInt = 0xffff0000u

const val SPVERSION_MASK: UInt = 0xff00u

const val SUBVERSION_MASK: UInt = 0xffu

const val NTDDI_VERSION: UInt = 0xa000012u

const val SCEX2_ALT_NETBIOS_NAME: UInt = 0x1u

fun GlobalMemoryStatusEx(lpBuffer: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "GlobalMemoryStatusEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpBuffer))

fun GlobalMemoryStatusEx(lpBuffer: CValuesRef<*>?): Int = memScoped { GlobalMemoryStatusEx(lpBuffer?.getPointer(this)) }

fun GetSystemInfo(lpSystemInfo: CPointer<*>?): Unit = proc(procs, 1, "KERNEL32.dll", "GetSystemInfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemInfo))

fun GetSystemInfo(lpSystemInfo: CValuesRef<*>?): Unit = memScoped { GetSystemInfo(lpSystemInfo?.getPointer(this)) }

fun GetSystemTime(lpSystemTime: CPointer<*>?): Unit = proc(procs, 2, "KERNEL32.dll", "GetSystemTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemTime))

fun GetSystemTime(lpSystemTime: CValuesRef<*>?): Unit = memScoped { GetSystemTime(lpSystemTime?.getPointer(this)) }

fun GetSystemTimeAsFileTime(lpSystemTimeAsFileTime: CPointer<*>?): Unit = proc(procs, 3, "KERNEL32.dll", "GetSystemTimeAsFileTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemTimeAsFileTime))

fun GetSystemTimeAsFileTime(lpSystemTimeAsFileTime: CValuesRef<*>?): Unit = memScoped { GetSystemTimeAsFileTime(lpSystemTimeAsFileTime?.getPointer(this)) }

fun GetLocalTime(lpSystemTime: CPointer<*>?): Unit = proc(procs, 4, "KERNEL32.dll", "GetLocalTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemTime))

fun GetLocalTime(lpSystemTime: CValuesRef<*>?): Unit = memScoped { GetLocalTime(lpSystemTime?.getPointer(this)) }

fun IsUserCetAvailableInEnvironment(UserCetEnvironment: UInt): Int = proc(procs, 5, "KERNEL32.dll", "IsUserCetAvailableInEnvironment").toCPointer<CFunction<(Int) -> Int>>()!!(UserCetEnvironment.toInt())

fun GetSystemLeapSecondInformation(Enabled: CPointer<*>?, Flags: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "GetSystemLeapSecondInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Enabled), address(Flags))

fun GetSystemLeapSecondInformation(Enabled: CValuesRef<*>?, Flags: CValuesRef<*>?): Int = memScoped { GetSystemLeapSecondInformation(Enabled?.getPointer(this), Flags?.getPointer(this)) }

fun GetVersion(): UInt = proc(procs, 7, "KERNEL32.dll", "GetVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetLocalTime(lpSystemTime: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "SetLocalTime").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpSystemTime))

fun SetLocalTime(lpSystemTime: CValuesRef<*>?): Int = memScoped { SetLocalTime(lpSystemTime?.getPointer(this)) }

fun GetTickCount(): UInt = proc(procs, 9, "KERNEL32.dll", "GetTickCount").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetTickCount64(): ULong = proc(procs, 10, "KERNEL32.dll", "GetTickCount64").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun GetSystemTimeAdjustment(lpTimeAdjustment: CPointer<*>?, lpTimeIncrement: CPointer<*>?, lpTimeAdjustmentDisabled: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "GetSystemTimeAdjustment").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeAdjustment), address(lpTimeIncrement), address(lpTimeAdjustmentDisabled))

fun GetSystemTimeAdjustment(lpTimeAdjustment: CValuesRef<*>?, lpTimeIncrement: CValuesRef<*>?, lpTimeAdjustmentDisabled: CValuesRef<*>?): Int = memScoped { GetSystemTimeAdjustment(lpTimeAdjustment?.getPointer(this), lpTimeIncrement?.getPointer(this), lpTimeAdjustmentDisabled?.getPointer(this)) }

fun GetSystemTimeAdjustmentPrecise(lpTimeAdjustment: CPointer<*>?, lpTimeIncrement: CPointer<*>?, lpTimeAdjustmentDisabled: CPointer<*>?): Int = proc(procs, 12, "api-ms-win-core-sysinfo-l1-2-4.dll", "GetSystemTimeAdjustmentPrecise").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTimeAdjustment), address(lpTimeIncrement), address(lpTimeAdjustmentDisabled))

fun GetSystemTimeAdjustmentPrecise(lpTimeAdjustment: CValuesRef<*>?, lpTimeIncrement: CValuesRef<*>?, lpTimeAdjustmentDisabled: CValuesRef<*>?): Int = memScoped { GetSystemTimeAdjustmentPrecise(lpTimeAdjustment?.getPointer(this), lpTimeIncrement?.getPointer(this), lpTimeAdjustmentDisabled?.getPointer(this)) }

fun GetSystemDirectoryA(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 13, "KERNEL32.dll", "GetSystemDirectoryA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemDirectoryA(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemDirectoryA(lpBuffer?.getPointer(this), uSize) }

fun GetSystemDirectoryW(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 14, "KERNEL32.dll", "GetSystemDirectoryW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemDirectoryW(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemDirectoryW(lpBuffer?.getPointer(this), uSize) }

fun GetWindowsDirectoryA(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 15, "KERNEL32.dll", "GetWindowsDirectoryA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetWindowsDirectoryA(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetWindowsDirectoryA(lpBuffer?.getPointer(this), uSize) }

fun GetWindowsDirectoryW(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 16, "KERNEL32.dll", "GetWindowsDirectoryW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetWindowsDirectoryW(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetWindowsDirectoryW(lpBuffer?.getPointer(this), uSize) }

fun GetSystemWindowsDirectoryA(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 17, "KERNEL32.dll", "GetSystemWindowsDirectoryA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemWindowsDirectoryA(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemWindowsDirectoryA(lpBuffer?.getPointer(this), uSize) }

fun GetSystemWindowsDirectoryW(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 18, "KERNEL32.dll", "GetSystemWindowsDirectoryW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemWindowsDirectoryW(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemWindowsDirectoryW(lpBuffer?.getPointer(this), uSize) }

fun GetComputerNameExA(NameType: Int, lpBuffer: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 19, "KERNEL32.dll", "GetComputerNameExA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameType, address(lpBuffer), address(nSize))

fun GetComputerNameExA(NameType: Int, lpBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { GetComputerNameExA(NameType, lpBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun GetComputerNameExW(NameType: Int, lpBuffer: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 20, "KERNEL32.dll", "GetComputerNameExW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(NameType, address(lpBuffer), address(nSize))

fun GetComputerNameExW(NameType: Int, lpBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { GetComputerNameExW(NameType, lpBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun SetComputerNameExW(NameType: Int, lpBuffer: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "SetComputerNameExW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(NameType, address(lpBuffer))

fun SetComputerNameExW(NameType: Int, lpBuffer: CValuesRef<*>?): Int = memScoped { SetComputerNameExW(NameType, lpBuffer?.getPointer(this)) }

fun SetSystemTime(lpSystemTime: CPointer<*>?): Int = proc(procs, 22, "KERNEL32.dll", "SetSystemTime").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpSystemTime))

fun SetSystemTime(lpSystemTime: CValuesRef<*>?): Int = memScoped { SetSystemTime(lpSystemTime?.getPointer(this)) }

fun GetVersionExA(lpVersionInformation: CPointer<*>?): Int = proc(procs, 23, "KERNEL32.dll", "GetVersionExA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpVersionInformation))

fun GetVersionExA(lpVersionInformation: CValuesRef<*>?): Int = memScoped { GetVersionExA(lpVersionInformation?.getPointer(this)) }

fun GetVersionExW(lpVersionInformation: CPointer<*>?): Int = proc(procs, 24, "KERNEL32.dll", "GetVersionExW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpVersionInformation))

fun GetVersionExW(lpVersionInformation: CValuesRef<*>?): Int = memScoped { GetVersionExW(lpVersionInformation?.getPointer(this)) }

fun GetLogicalProcessorInformation(Buffer: CPointer<*>?, ReturnedLength: CPointer<*>?): Int = proc(procs, 25, "KERNEL32.dll", "GetLogicalProcessorInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Buffer), address(ReturnedLength))

fun GetLogicalProcessorInformation(Buffer: CValuesRef<*>?, ReturnedLength: CValuesRef<*>?): Int = memScoped { GetLogicalProcessorInformation(Buffer?.getPointer(this), ReturnedLength?.getPointer(this)) }

fun GetLogicalProcessorInformationEx(RelationshipType: Int, Buffer: CPointer<*>?, ReturnedLength: CPointer<*>?): Int = proc(procs, 26, "KERNEL32.dll", "GetLogicalProcessorInformationEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(RelationshipType, address(Buffer), address(ReturnedLength))

fun GetLogicalProcessorInformationEx(RelationshipType: Int, Buffer: CValuesRef<*>?, ReturnedLength: CValuesRef<*>?): Int = memScoped { GetLogicalProcessorInformationEx(RelationshipType, Buffer?.getPointer(this), ReturnedLength?.getPointer(this)) }

fun GetNativeSystemInfo(lpSystemInfo: CPointer<*>?): Unit = proc(procs, 27, "KERNEL32.dll", "GetNativeSystemInfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemInfo))

fun GetNativeSystemInfo(lpSystemInfo: CValuesRef<*>?): Unit = memScoped { GetNativeSystemInfo(lpSystemInfo?.getPointer(this)) }

fun GetSystemTimePreciseAsFileTime(lpSystemTimeAsFileTime: CPointer<*>?): Unit = proc(procs, 28, "KERNEL32.dll", "GetSystemTimePreciseAsFileTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpSystemTimeAsFileTime))

fun GetSystemTimePreciseAsFileTime(lpSystemTimeAsFileTime: CValuesRef<*>?): Unit = memScoped { GetSystemTimePreciseAsFileTime(lpSystemTimeAsFileTime?.getPointer(this)) }

fun GetProductInfo(dwOSMajorVersion: UInt, dwOSMinorVersion: UInt, dwSpMajorVersion: UInt, dwSpMinorVersion: UInt, pdwReturnedProductType: CPointer<*>?): Int = proc(procs, 29, "KERNEL32.dll", "GetProductInfo").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Int>>()!!(dwOSMajorVersion.toInt(), dwOSMinorVersion.toInt(), dwSpMajorVersion.toInt(), dwSpMinorVersion.toInt(), address(pdwReturnedProductType))

fun GetProductInfo(dwOSMajorVersion: UInt, dwOSMinorVersion: UInt, dwSpMajorVersion: UInt, dwSpMinorVersion: UInt, pdwReturnedProductType: CValuesRef<*>?): Int = memScoped { GetProductInfo(dwOSMajorVersion, dwOSMinorVersion, dwSpMajorVersion, dwSpMinorVersion, pdwReturnedProductType?.getPointer(this)) }

fun VerSetConditionMask(ConditionMask: ULong, TypeMask: UInt, Condition: UByte): ULong = proc(procs, 30, "KERNEL32.dll", "VerSetConditionMask").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(ConditionMask.toLong(), TypeMask.toInt(), Condition.toInt()).toULong()

fun GetOsSafeBootMode(Flags: CPointer<*>?): Int = proc(procs, 31, "api-ms-win-core-sysinfo-l1-2-0.dll", "GetOsSafeBootMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(Flags))

fun GetOsSafeBootMode(Flags: CValuesRef<*>?): Int = memScoped { GetOsSafeBootMode(Flags?.getPointer(this)) }

fun EnumSystemFirmwareTables(FirmwareTableProviderSignature: UInt, pFirmwareTableEnumBuffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 32, "KERNEL32.dll", "EnumSystemFirmwareTables").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(FirmwareTableProviderSignature.toInt(), address(pFirmwareTableEnumBuffer), BufferSize.toInt()).toUInt()

fun EnumSystemFirmwareTables(FirmwareTableProviderSignature: UInt, pFirmwareTableEnumBuffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { EnumSystemFirmwareTables(FirmwareTableProviderSignature, pFirmwareTableEnumBuffer?.getPointer(this), BufferSize) }

fun GetSystemFirmwareTable(FirmwareTableProviderSignature: UInt, FirmwareTableID: UInt, pFirmwareTableBuffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 33, "KERNEL32.dll", "GetSystemFirmwareTable").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(FirmwareTableProviderSignature.toInt(), FirmwareTableID.toInt(), address(pFirmwareTableBuffer), BufferSize.toInt()).toUInt()

fun GetSystemFirmwareTable(FirmwareTableProviderSignature: UInt, FirmwareTableID: UInt, pFirmwareTableBuffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { GetSystemFirmwareTable(FirmwareTableProviderSignature, FirmwareTableID, pFirmwareTableBuffer?.getPointer(this), BufferSize) }

fun DnsHostnameToComputerNameExW(Hostname: CPointer<*>?, ComputerName: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 34, "KERNEL32.dll", "DnsHostnameToComputerNameExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Hostname), address(ComputerName), address(nSize))

fun DnsHostnameToComputerNameExW(Hostname: CValuesRef<*>?, ComputerName: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { DnsHostnameToComputerNameExW(Hostname?.getPointer(this), ComputerName?.getPointer(this), nSize?.getPointer(this)) }

fun GetPhysicallyInstalledSystemMemory(TotalMemoryInKilobytes: CPointer<*>?): Int = proc(procs, 35, "KERNEL32.dll", "GetPhysicallyInstalledSystemMemory").toCPointer<CFunction<(Long) -> Int>>()!!(address(TotalMemoryInKilobytes))

fun GetPhysicallyInstalledSystemMemory(TotalMemoryInKilobytes: CValuesRef<*>?): Int = memScoped { GetPhysicallyInstalledSystemMemory(TotalMemoryInKilobytes?.getPointer(this)) }

fun SetComputerNameEx2W(NameType: Int, Flags: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 36, "KERNEL32.dll", "SetComputerNameEx2W").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(NameType, Flags.toInt(), address(lpBuffer))

fun SetComputerNameEx2W(NameType: Int, Flags: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { SetComputerNameEx2W(NameType, Flags, lpBuffer?.getPointer(this)) }

fun SetSystemTimeAdjustment(dwTimeAdjustment: UInt, bTimeAdjustmentDisabled: Int): Int = proc(procs, 37, "KERNEL32.dll", "SetSystemTimeAdjustment").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwTimeAdjustment.toInt(), bTimeAdjustmentDisabled)

fun SetSystemTimeAdjustmentPrecise(dwTimeAdjustment: ULong, bTimeAdjustmentDisabled: Int): Int = proc(procs, 38, "api-ms-win-core-sysinfo-l1-2-4.dll", "SetSystemTimeAdjustmentPrecise").toCPointer<CFunction<(Long, Int) -> Int>>()!!(dwTimeAdjustment.toLong(), bTimeAdjustmentDisabled)

fun GetProcessorSystemCycleTime(Group: UShort, Buffer: CPointer<*>?, ReturnedLength: CPointer<*>?): Int = proc(procs, 39, "KERNEL32.dll", "GetProcessorSystemCycleTime").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Group.toInt(), address(Buffer), address(ReturnedLength))

fun GetProcessorSystemCycleTime(Group: UShort, Buffer: CValuesRef<*>?, ReturnedLength: CValuesRef<*>?): Int = memScoped { GetProcessorSystemCycleTime(Group, Buffer?.getPointer(this), ReturnedLength?.getPointer(this)) }

fun GetOsManufacturingMode(pbEnabled: CPointer<*>?): Int = proc(procs, 40, "api-ms-win-core-sysinfo-l1-2-3.dll", "GetOsManufacturingMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbEnabled))

fun GetOsManufacturingMode(pbEnabled: CValuesRef<*>?): Int = memScoped { GetOsManufacturingMode(pbEnabled?.getPointer(this)) }

fun GetIntegratedDisplaySize(sizeInInches: CPointer<*>?): Int = proc(procs, 41, "api-ms-win-core-sysinfo-l1-2-3.dll", "GetIntegratedDisplaySize").toCPointer<CFunction<(Long) -> Int>>()!!(address(sizeInInches))

fun GetIntegratedDisplaySize(sizeInInches: CValuesRef<*>?): Int = memScoped { GetIntegratedDisplaySize(sizeInInches?.getPointer(this)) }

fun SetComputerNameA(lpComputerName: CPointer<*>?): Int = proc(procs, 42, "KERNEL32.dll", "SetComputerNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpComputerName))

fun SetComputerNameA(lpComputerName: CValuesRef<*>?): Int = memScoped { SetComputerNameA(lpComputerName?.getPointer(this)) }

fun SetComputerNameW(lpComputerName: CPointer<*>?): Int = proc(procs, 43, "KERNEL32.dll", "SetComputerNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpComputerName))

fun SetComputerNameW(lpComputerName: CValuesRef<*>?): Int = memScoped { SetComputerNameW(lpComputerName?.getPointer(this)) }

fun SetComputerNameExA(NameType: Int, lpBuffer: CPointer<*>?): Int = proc(procs, 44, "KERNEL32.dll", "SetComputerNameExA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(NameType, address(lpBuffer))

fun SetComputerNameExA(NameType: Int, lpBuffer: CValuesRef<*>?): Int = memScoped { SetComputerNameExA(NameType, lpBuffer?.getPointer(this)) }

fun GetDeveloperDriveEnablementState(): Int = proc(procs, 45, "api-ms-win-core-sysinfo-l1-2-6.dll", "GetDeveloperDriveEnablementState").toCPointer<CFunction<() -> Int>>()!!()

fun GetRuntimeAttestationReport(Nonce: CPointer<*>?, PackageVersion: UShort, ReportTypesBitmap: ULong, ReportBuffer: CPointer<*>?, ReportBufferSize: CPointer<*>?): Int = proc(procs, 46, "KERNEL32.dll", "GetRuntimeAttestationReport").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Nonce), PackageVersion.toInt(), ReportTypesBitmap.toLong(), address(ReportBuffer), address(ReportBufferSize))

fun GetRuntimeAttestationReport(Nonce: CValuesRef<*>?, PackageVersion: UShort, ReportTypesBitmap: ULong, ReportBuffer: CValuesRef<*>?, ReportBufferSize: CValuesRef<*>?): Int = memScoped { GetRuntimeAttestationReport(Nonce?.getPointer(this), PackageVersion, ReportTypesBitmap, ReportBuffer?.getPointer(this), ReportBufferSize?.getPointer(this)) }

fun GetSystemCpuSetInformation(Information: CPointer<*>?, BufferLength: UInt, ReturnedLength: CPointer<*>?, Process: CPointer<*>?, Flags: UInt): Int = proc(procs, 47, "KERNEL32.dll", "GetSystemCpuSetInformation").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(Information), BufferLength.toInt(), address(ReturnedLength), address(Process), Flags.toInt())

fun GetSystemCpuSetInformation(Information: CValuesRef<*>?, BufferLength: UInt, ReturnedLength: CValuesRef<*>?, Process: CValuesRef<*>?, Flags: UInt): Int = memScoped { GetSystemCpuSetInformation(Information?.getPointer(this), BufferLength, ReturnedLength?.getPointer(this), Process?.getPointer(this), Flags) }

fun GetSystemWow64DirectoryA(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 48, "KERNEL32.dll", "GetSystemWow64DirectoryA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemWow64DirectoryA(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemWow64DirectoryA(lpBuffer?.getPointer(this), uSize) }

fun GetSystemWow64DirectoryW(lpBuffer: CPointer<*>?, uSize: UInt): UInt = proc(procs, 49, "KERNEL32.dll", "GetSystemWow64DirectoryW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt()).toUInt()

fun GetSystemWow64DirectoryW(lpBuffer: CValuesRef<*>?, uSize: UInt): UInt = memScoped { GetSystemWow64DirectoryW(lpBuffer?.getPointer(this), uSize) }

fun GetSystemWow64Directory2A(lpBuffer: CPointer<*>?, uSize: UInt, ImageFileMachineType: UShort): UInt = proc(procs, 50, "api-ms-win-core-wow64-l1-1-1.dll", "GetSystemWow64Directory2A").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt(), ImageFileMachineType.toInt()).toUInt()

fun GetSystemWow64Directory2A(lpBuffer: CValuesRef<*>?, uSize: UInt, ImageFileMachineType: UShort): UInt = memScoped { GetSystemWow64Directory2A(lpBuffer?.getPointer(this), uSize, ImageFileMachineType) }

fun GetSystemWow64Directory2W(lpBuffer: CPointer<*>?, uSize: UInt, ImageFileMachineType: UShort): UInt = proc(procs, 51, "api-ms-win-core-wow64-l1-1-1.dll", "GetSystemWow64Directory2W").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpBuffer), uSize.toInt(), ImageFileMachineType.toInt()).toUInt()

fun GetSystemWow64Directory2W(lpBuffer: CValuesRef<*>?, uSize: UInt, ImageFileMachineType: UShort): UInt = memScoped { GetSystemWow64Directory2W(lpBuffer?.getPointer(this), uSize, ImageFileMachineType) }

fun IsWow64GuestMachineSupported(WowGuestMachine: UShort, MachineIsSupported: CPointer<*>?): Int = proc(procs, 52, "KERNEL32.dll", "IsWow64GuestMachineSupported").toCPointer<CFunction<(Int, Long) -> Int>>()!!(WowGuestMachine.toInt(), address(MachineIsSupported))

fun IsWow64GuestMachineSupported(WowGuestMachine: UShort, MachineIsSupported: CValuesRef<*>?): Int = memScoped { IsWow64GuestMachineSupported(WowGuestMachine, MachineIsSupported?.getPointer(this)) }

fun RtlGetProductInfo(OSMajorVersion: UInt, OSMinorVersion: UInt, SpMajorVersion: UInt, SpMinorVersion: UInt, ReturnedProductType: CPointer<*>?): UByte = proc(procs, 53, "ntdll.dll", "RtlGetProductInfo").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Int>>()!!(OSMajorVersion.toInt(), OSMinorVersion.toInt(), SpMajorVersion.toInt(), SpMinorVersion.toInt(), address(ReturnedProductType)).toUByte()

fun RtlGetProductInfo(OSMajorVersion: UInt, OSMinorVersion: UInt, SpMajorVersion: UInt, SpMinorVersion: UInt, ReturnedProductType: CValuesRef<*>?): UByte = memScoped { RtlGetProductInfo(OSMajorVersion, OSMinorVersion, SpMajorVersion, SpMinorVersion, ReturnedProductType?.getPointer(this)) }

fun RtlOsDeploymentState(Flags: UInt): Int = proc(procs, 54, "ntdll.dll", "RtlOsDeploymentState").toCPointer<CFunction<(Int) -> Int>>()!!(Flags.toInt())

fun RtlGetSystemGlobalData(DataId: Int, Buffer: CPointer<*>?, Size: UInt): UInt = proc(procs, 55, "ntdllk.dll", "RtlGetSystemGlobalData").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(DataId, address(Buffer), Size.toInt()).toUInt()

fun RtlGetSystemGlobalData(DataId: Int, Buffer: CValuesRef<*>?, Size: UInt): UInt = memScoped { RtlGetSystemGlobalData(DataId, Buffer?.getPointer(this), Size) }

fun RtlGetDeviceFamilyInfoEnum(pullUAPInfo: CPointer<*>?, pulDeviceFamily: CPointer<*>?, pulDeviceForm: CPointer<*>?): Unit = proc(procs, 56, "ntdll.dll", "RtlGetDeviceFamilyInfoEnum").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pullUAPInfo), address(pulDeviceFamily), address(pulDeviceForm))

fun RtlGetDeviceFamilyInfoEnum(pullUAPInfo: CValuesRef<*>?, pulDeviceFamily: CValuesRef<*>?, pulDeviceForm: CValuesRef<*>?): Unit = memScoped { RtlGetDeviceFamilyInfoEnum(pullUAPInfo?.getPointer(this), pulDeviceFamily?.getPointer(this), pulDeviceForm?.getPointer(this)) }

fun RtlConvertDeviceFamilyInfoToString(pulDeviceFamilyBufferSize: CPointer<*>?, pulDeviceFormBufferSize: CPointer<*>?, DeviceFamily: CPointer<*>?, DeviceForm: CPointer<*>?): UInt = proc(procs, 57, "ntdll.dll", "RtlConvertDeviceFamilyInfoToString").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pulDeviceFamilyBufferSize), address(pulDeviceFormBufferSize), address(DeviceFamily), address(DeviceForm)).toUInt()

fun RtlConvertDeviceFamilyInfoToString(pulDeviceFamilyBufferSize: CValuesRef<*>?, pulDeviceFormBufferSize: CValuesRef<*>?, DeviceFamily: CValuesRef<*>?, DeviceForm: CValuesRef<*>?): UInt = memScoped { RtlConvertDeviceFamilyInfoToString(pulDeviceFamilyBufferSize?.getPointer(this), pulDeviceFormBufferSize?.getPointer(this), DeviceFamily?.getPointer(this), DeviceForm?.getPointer(this)) }

fun RtlSwitchedVVI(VersionInfo: CPointer<*>?, TypeMask: UInt, ConditionMask: ULong): UInt = proc(procs, 58, "ntdll.dll", "RtlSwitchedVVI").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(VersionInfo), TypeMask.toInt(), ConditionMask.toLong()).toUInt()

fun RtlSwitchedVVI(VersionInfo: CValuesRef<*>?, TypeMask: UInt, ConditionMask: ULong): UInt = memScoped { RtlSwitchedVVI(VersionInfo?.getPointer(this), TypeMask, ConditionMask) }

fun GlobalMemoryStatus(lpBuffer: CPointer<*>?): Unit = proc(procs, 59, "KERNEL32.dll", "GlobalMemoryStatus").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpBuffer))

fun GlobalMemoryStatus(lpBuffer: CValuesRef<*>?): Unit = memScoped { GlobalMemoryStatus(lpBuffer?.getPointer(this)) }

fun GetSystemDEPPolicy(): Int = proc(procs, 60, "KERNEL32.dll", "GetSystemDEPPolicy").toCPointer<CFunction<() -> Int>>()!!()

fun GetFirmwareType(FirmwareType: CPointer<*>?): Int = proc(procs, 61, "KERNEL32.dll", "GetFirmwareType").toCPointer<CFunction<(Long) -> Int>>()!!(address(FirmwareType))

fun GetFirmwareType(FirmwareType: CValuesRef<*>?): Int = memScoped { GetFirmwareType(FirmwareType?.getPointer(this)) }

fun VerifyVersionInfoA(lpVersionInformation: CPointer<*>?, dwTypeMask: UInt, dwlConditionMask: ULong): Int = proc(procs, 62, "KERNEL32.dll", "VerifyVersionInfoA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpVersionInformation), dwTypeMask.toInt(), dwlConditionMask.toLong())

fun VerifyVersionInfoA(lpVersionInformation: CValuesRef<*>?, dwTypeMask: UInt, dwlConditionMask: ULong): Int = memScoped { VerifyVersionInfoA(lpVersionInformation?.getPointer(this), dwTypeMask, dwlConditionMask) }

fun VerifyVersionInfoW(lpVersionInformation: CPointer<*>?, dwTypeMask: UInt, dwlConditionMask: ULong): Int = proc(procs, 63, "KERNEL32.dll", "VerifyVersionInfoW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpVersionInformation), dwTypeMask.toInt(), dwlConditionMask.toLong())

fun VerifyVersionInfoW(lpVersionInformation: CValuesRef<*>?, dwTypeMask: UInt, dwlConditionMask: ULong): Int = memScoped { VerifyVersionInfoW(lpVersionInformation?.getPointer(this), dwTypeMask, dwlConditionMask) }

class CACHE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Level: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Associativity: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LineSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CACHE_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val GroupMask: GROUP_AFFINITY get() = memberAt(0L)
        val GroupMasks: CPointer<GROUP_AFFINITY> get() = arrayMemberAt(0L)
    }

    var Level: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Associativity: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LineSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var CacheSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var GroupCount: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

typealias COMPUTER_NAME_FORMAT = Int

const val ComputerNameNetBIOS: Int = 0

const val ComputerNameDnsHostname: Int = 1

const val ComputerNameDnsDomain: Int = 2

const val ComputerNameDnsFullyQualified: Int = 3

const val ComputerNamePhysicalNetBIOS: Int = 4

const val ComputerNamePhysicalDnsHostname: Int = 5

const val ComputerNamePhysicalDnsDomain: Int = 6

const val ComputerNamePhysicalDnsFullyQualified: Int = 7

const val ComputerNameMax: Int = 8

typealias CPU_SET_INFORMATION_TYPE = Int

const val CpuSetInformation: Int = 0

typealias DEP_SYSTEM_POLICY_TYPE = Int

const val DEPPolicyAlwaysOff: Int = 0

const val DEPPolicyAlwaysOn: Int = 1

const val DEPPolicyOptIn: Int = 2

const val DEPPolicyOptOut: Int = 3

const val DEPTotalPolicyCount: Int = 4

typealias DEVELOPER_DRIVE_ENABLEMENT_STATE = Int

const val DeveloperDriveEnablementStateError: Int = 0

const val DeveloperDriveEnabled: Int = 1

const val DeveloperDriveDisabledBySystemPolicy: Int = 2

const val DeveloperDriveDisabledByGroupPolicy: Int = 3

typealias DEVICEFAMILYDEVICEFORM = UInt

const val DEVICEFAMILYDEVICEFORM_UNKNOWN: UInt = 0x0u

const val DEVICEFAMILYDEVICEFORM_PHONE: UInt = 0x1u

const val DEVICEFAMILYDEVICEFORM_TABLET: UInt = 0x2u

const val DEVICEFAMILYDEVICEFORM_DESKTOP: UInt = 0x3u

const val DEVICEFAMILYDEVICEFORM_NOTEBOOK: UInt = 0x4u

const val DEVICEFAMILYDEVICEFORM_CONVERTIBLE: UInt = 0x5u

const val DEVICEFAMILYDEVICEFORM_DETACHABLE: UInt = 0x6u

const val DEVICEFAMILYDEVICEFORM_ALLINONE: UInt = 0x7u

const val DEVICEFAMILYDEVICEFORM_STICKPC: UInt = 0x8u

const val DEVICEFAMILYDEVICEFORM_PUCK: UInt = 0x9u

const val DEVICEFAMILYDEVICEFORM_LARGESCREEN: UInt = 0xau

const val DEVICEFAMILYDEVICEFORM_HMD: UInt = 0xbu

const val DEVICEFAMILYDEVICEFORM_INDUSTRY_HANDHELD: UInt = 0xcu

const val DEVICEFAMILYDEVICEFORM_INDUSTRY_TABLET: UInt = 0xdu

const val DEVICEFAMILYDEVICEFORM_BANKING: UInt = 0xeu

const val DEVICEFAMILYDEVICEFORM_BUILDING_AUTOMATION: UInt = 0xfu

const val DEVICEFAMILYDEVICEFORM_DIGITAL_SIGNAGE: UInt = 0x10u

const val DEVICEFAMILYDEVICEFORM_GAMING: UInt = 0x11u

const val DEVICEFAMILYDEVICEFORM_HOME_AUTOMATION: UInt = 0x12u

const val DEVICEFAMILYDEVICEFORM_INDUSTRIAL_AUTOMATION: UInt = 0x13u

const val DEVICEFAMILYDEVICEFORM_KIOSK: UInt = 0x14u

const val DEVICEFAMILYDEVICEFORM_MAKER_BOARD: UInt = 0x15u

const val DEVICEFAMILYDEVICEFORM_MEDICAL: UInt = 0x16u

const val DEVICEFAMILYDEVICEFORM_NETWORKING: UInt = 0x17u

const val DEVICEFAMILYDEVICEFORM_POINT_OF_SERVICE: UInt = 0x18u

const val DEVICEFAMILYDEVICEFORM_PRINTING: UInt = 0x19u

const val DEVICEFAMILYDEVICEFORM_THIN_CLIENT: UInt = 0x1au

const val DEVICEFAMILYDEVICEFORM_TOY: UInt = 0x1bu

const val DEVICEFAMILYDEVICEFORM_VENDING: UInt = 0x1cu

const val DEVICEFAMILYDEVICEFORM_INDUSTRY_OTHER: UInt = 0x1du

const val DEVICEFAMILYDEVICEFORM_XBOX_ONE: UInt = 0x1eu

const val DEVICEFAMILYDEVICEFORM_XBOX_ONE_S: UInt = 0x1fu

const val DEVICEFAMILYDEVICEFORM_XBOX_ONE_X: UInt = 0x20u

const val DEVICEFAMILYDEVICEFORM_XBOX_ONE_X_DEVKIT: UInt = 0x21u

const val DEVICEFAMILYDEVICEFORM_XBOX_SERIES_X: UInt = 0x22u

const val DEVICEFAMILYDEVICEFORM_XBOX_SERIES_X_DEVKIT: UInt = 0x23u

const val DEVICEFAMILYDEVICEFORM_XBOX_SERIES_S: UInt = 0x24u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_01: UInt = 0x25u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_02: UInt = 0x26u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_03: UInt = 0x27u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_04: UInt = 0x28u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_05: UInt = 0x29u

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_06: UInt = 0x2au

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_07: UInt = 0x2bu

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_08: UInt = 0x2cu

const val DEVICEFAMILYDEVICEFORM_XBOX_RESERVED_09: UInt = 0x2du

const val DEVICEFAMILYDEVICEFORM_GAMING_HANDHELD: UInt = 0x2eu

const val DEVICEFAMILYDEVICEFORM_GAMING_CONSOLE: UInt = 0x2fu

const val DEVICEFAMILYDEVICEFORM_MAX: UInt = 0x2fu

typealias DEVICEFAMILYINFOENUM = UInt

const val DEVICEFAMILYINFOENUM_UAP: UInt = 0x0u

const val DEVICEFAMILYINFOENUM_WINDOWS_8X: UInt = 0x1u

const val DEVICEFAMILYINFOENUM_WINDOWS_PHONE_8X: UInt = 0x2u

const val DEVICEFAMILYINFOENUM_DESKTOP: UInt = 0x3u

const val DEVICEFAMILYINFOENUM_MOBILE: UInt = 0x4u

const val DEVICEFAMILYINFOENUM_XBOX: UInt = 0x5u

const val DEVICEFAMILYINFOENUM_TEAM: UInt = 0x6u

const val DEVICEFAMILYINFOENUM_IOT: UInt = 0x7u

const val DEVICEFAMILYINFOENUM_IOT_HEADLESS: UInt = 0x8u

const val DEVICEFAMILYINFOENUM_SERVER: UInt = 0x9u

const val DEVICEFAMILYINFOENUM_HOLOGRAPHIC: UInt = 0xau

const val DEVICEFAMILYINFOENUM_XBOXSRA: UInt = 0xbu

const val DEVICEFAMILYINFOENUM_XBOXERA: UInt = 0xcu

const val DEVICEFAMILYINFOENUM_SERVER_NANO: UInt = 0xdu

const val DEVICEFAMILYINFOENUM_8828080: UInt = 0xeu

const val DEVICEFAMILYINFOENUM_7067329: UInt = 0xfu

const val DEVICEFAMILYINFOENUM_WINDOWS_CORE: UInt = 0x10u

const val DEVICEFAMILYINFOENUM_WINDOWS_CORE_HEADLESS: UInt = 0x11u

const val DEVICEFAMILYINFOENUM_MAX: UInt = 0x11u

typealias FIRMWARE_TABLE_PROVIDER = UInt

const val ACPI: UInt = 0x41435049u

const val FIRM: UInt = 0x4649524du

const val RSMB: UInt = 0x52534d42u

typealias FIRMWARE_TYPE = Int

const val FirmwareTypeUnknown: Int = 0

const val FirmwareTypeBios: Int = 1

const val FirmwareTypeUefi: Int = 2

const val FirmwareTypeMax: Int = 3

class GROUP_AFFINITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Mask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Group: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Reserved: CPointer<UShortVar> get() = arrayMemberAt(10L)
}

class GROUP_AFFINITY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Group: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Reserved: CPointer<UShortVar> get() = arrayMemberAt(6L)
}

class GROUP_AFFINITY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Mask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Group: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Reserved: CPointer<UShortVar> get() = arrayMemberAt(10L)
}

class GROUP_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var MaximumGroupCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ActiveGroupCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val GroupInfo: CPointer<PROCESSOR_GROUP_INFO> get() = arrayMemberAt(24L)
}

typealias IMAGE_FILE_MACHINE = UShort

const val IMAGE_FILE_MACHINE_AXP64: UShort = 644u

const val IMAGE_FILE_MACHINE_I386: UShort = 332u

const val IMAGE_FILE_MACHINE_IA64: UShort = 512u

const val IMAGE_FILE_MACHINE_AMD64: UShort = 34404u

const val IMAGE_FILE_MACHINE_UNKNOWN: UShort = 0u

const val IMAGE_FILE_MACHINE_TARGET_HOST: UShort = 1u

const val IMAGE_FILE_MACHINE_R3000: UShort = 354u

const val IMAGE_FILE_MACHINE_R4000: UShort = 358u

const val IMAGE_FILE_MACHINE_R10000: UShort = 360u

const val IMAGE_FILE_MACHINE_WCEMIPSV2: UShort = 361u

const val IMAGE_FILE_MACHINE_ALPHA: UShort = 388u

const val IMAGE_FILE_MACHINE_SH3: UShort = 418u

const val IMAGE_FILE_MACHINE_SH3DSP: UShort = 419u

const val IMAGE_FILE_MACHINE_SH3E: UShort = 420u

const val IMAGE_FILE_MACHINE_SH4: UShort = 422u

const val IMAGE_FILE_MACHINE_SH5: UShort = 424u

const val IMAGE_FILE_MACHINE_ARM: UShort = 448u

const val IMAGE_FILE_MACHINE_THUMB: UShort = 450u

const val IMAGE_FILE_MACHINE_ARMNT: UShort = 452u

const val IMAGE_FILE_MACHINE_AM33: UShort = 467u

const val IMAGE_FILE_MACHINE_POWERPC: UShort = 496u

const val IMAGE_FILE_MACHINE_POWERPCFP: UShort = 497u

const val IMAGE_FILE_MACHINE_MIPS16: UShort = 614u

const val IMAGE_FILE_MACHINE_ALPHA64: UShort = 644u

const val IMAGE_FILE_MACHINE_MIPSFPU: UShort = 870u

const val IMAGE_FILE_MACHINE_MIPSFPU16: UShort = 1126u

const val IMAGE_FILE_MACHINE_TRICORE: UShort = 1312u

const val IMAGE_FILE_MACHINE_CEF: UShort = 3311u

const val IMAGE_FILE_MACHINE_EBC: UShort = 3772u

const val IMAGE_FILE_MACHINE_M32R: UShort = 36929u

const val IMAGE_FILE_MACHINE_ARM64: UShort = 43620u

const val IMAGE_FILE_MACHINE_CEE: UShort = 49390u

typealias LOGICAL_PROCESSOR_RELATIONSHIP = Int

const val RelationProcessorCore: Int = 0

const val RelationNumaNode: Int = 1

const val RelationCache: Int = 2

const val RelationProcessorPackage: Int = 3

const val RelationGroup: Int = 4

const val RelationProcessorDie: Int = 5

const val RelationNumaNodeEx: Int = 6

const val RelationProcessorModule: Int = 7

const val RelationProcessorSharedComputeUnit: Int = 8

const val RelationAll: Int = 65535

class MEMORYSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMemoryLoad: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwTotalPhys: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwAvailPhys: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwTotalPageFile: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwAvailPageFile: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var dwTotalVirtual: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var dwAvailVirtual: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

class MEMORYSTATUSEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMemoryLoad: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullTotalPhys: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullAvailPhys: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullTotalPageFile: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullAvailPageFile: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullTotalVirtual: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullAvailVirtual: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullAvailExtendedVirtual: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class NUMA_NODE_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val GroupMask: GROUP_AFFINITY get() = memberAt(0L)
        val GroupMasks: CPointer<GROUP_AFFINITY> get() = arrayMemberAt(0L)
    }

    var NodeNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var GroupCount: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class OSVERSIONINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(148, 4)

    var dwOSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPlatformId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szCSDVersion: CPointer<ByteVar> get() = arrayMemberAt(20L)
}

class OSVERSIONINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 4)

    var dwOSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPlatformId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szCSDVersion: CPointer<ByteVar> get() = arrayMemberAt(20L)
    var wServicePackMajor: UShort
        get() = memberAt<UShortVar>(148L).value
        set(value) {
            memberAt<UShortVar>(148L).value = value
        }
    var wServicePackMinor: UShort
        get() = memberAt<UShortVar>(150L).value
        set(value) {
            memberAt<UShortVar>(150L).value = value
        }
    var wSuiteMask: UShort
        get() = memberAt<UShortVar>(152L).value
        set(value) {
            memberAt<UShortVar>(152L).value = value
        }
    var wProductType: UByte
        get() = memberAt<UByteVar>(154L).value
        set(value) {
            memberAt<UByteVar>(154L).value = value
        }
    var wReserved: UByte
        get() = memberAt<UByteVar>(155L).value
        set(value) {
            memberAt<UByteVar>(155L).value = value
        }
}

class OSVERSIONINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    var dwOSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPlatformId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szCSDVersion: CPointer<UShortVar> get() = arrayMemberAt(20L)
    var wServicePackMajor: UShort
        get() = memberAt<UShortVar>(276L).value
        set(value) {
            memberAt<UShortVar>(276L).value = value
        }
    var wServicePackMinor: UShort
        get() = memberAt<UShortVar>(278L).value
        set(value) {
            memberAt<UShortVar>(278L).value = value
        }
    var wSuiteMask: UShort
        get() = memberAt<UShortVar>(280L).value
        set(value) {
            memberAt<UShortVar>(280L).value = value
        }
    var wProductType: UByte
        get() = memberAt<UByteVar>(282L).value
        set(value) {
            memberAt<UByteVar>(282L).value = value
        }
    var wReserved: UByte
        get() = memberAt<UByteVar>(283L).value
        set(value) {
            memberAt<UByteVar>(283L).value = value
        }
}

class OSVERSIONINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    var dwOSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPlatformId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val szCSDVersion: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

typealias OS_DEPLOYEMENT_STATE_VALUES = Int

const val OS_DEPLOYMENT_STANDARD: Int = 1

const val OS_DEPLOYMENT_COMPACT: Int = 2

typealias OS_PRODUCT_TYPE = UInt

const val PRODUCT_UNDEFINED: UInt = 0x0u

const val PRODUCT_ULTIMATE: UInt = 0x1u

const val PRODUCT_HOME_BASIC: UInt = 0x2u

const val PRODUCT_HOME_PREMIUM: UInt = 0x3u

const val PRODUCT_ENTERPRISE: UInt = 0x4u

const val PRODUCT_HOME_BASIC_N: UInt = 0x5u

const val PRODUCT_BUSINESS: UInt = 0x6u

const val PRODUCT_STANDARD_SERVER: UInt = 0x7u

const val PRODUCT_DATACENTER_SERVER: UInt = 0x8u

const val PRODUCT_SMALLBUSINESS_SERVER: UInt = 0x9u

const val PRODUCT_ENTERPRISE_SERVER: UInt = 0xau

const val PRODUCT_STARTER: UInt = 0xbu

const val PRODUCT_DATACENTER_SERVER_CORE: UInt = 0xcu

const val PRODUCT_STANDARD_SERVER_CORE: UInt = 0xdu

const val PRODUCT_ENTERPRISE_SERVER_CORE: UInt = 0xeu

const val PRODUCT_ENTERPRISE_SERVER_IA64: UInt = 0xfu

const val PRODUCT_BUSINESS_N: UInt = 0x10u

const val PRODUCT_WEB_SERVER: UInt = 0x11u

const val PRODUCT_CLUSTER_SERVER: UInt = 0x12u

const val PRODUCT_HOME_SERVER: UInt = 0x13u

const val PRODUCT_STORAGE_EXPRESS_SERVER: UInt = 0x14u

const val PRODUCT_STORAGE_STANDARD_SERVER: UInt = 0x15u

const val PRODUCT_STORAGE_WORKGROUP_SERVER: UInt = 0x16u

const val PRODUCT_STORAGE_ENTERPRISE_SERVER: UInt = 0x17u

const val PRODUCT_SERVER_FOR_SMALLBUSINESS: UInt = 0x18u

const val PRODUCT_SMALLBUSINESS_SERVER_PREMIUM: UInt = 0x19u

const val PRODUCT_HOME_PREMIUM_N: UInt = 0x1au

const val PRODUCT_ENTERPRISE_N: UInt = 0x1bu

const val PRODUCT_ULTIMATE_N: UInt = 0x1cu

const val PRODUCT_WEB_SERVER_CORE: UInt = 0x1du

const val PRODUCT_MEDIUMBUSINESS_SERVER_MANAGEMENT: UInt = 0x1eu

const val PRODUCT_MEDIUMBUSINESS_SERVER_SECURITY: UInt = 0x1fu

const val PRODUCT_MEDIUMBUSINESS_SERVER_MESSAGING: UInt = 0x20u

const val PRODUCT_SERVER_FOUNDATION: UInt = 0x21u

const val PRODUCT_HOME_PREMIUM_SERVER: UInt = 0x22u

const val PRODUCT_SERVER_FOR_SMALLBUSINESS_V: UInt = 0x23u

const val PRODUCT_STANDARD_SERVER_V: UInt = 0x24u

const val PRODUCT_DATACENTER_SERVER_V: UInt = 0x25u

const val PRODUCT_ENTERPRISE_SERVER_V: UInt = 0x26u

const val PRODUCT_DATACENTER_SERVER_CORE_V: UInt = 0x27u

const val PRODUCT_STANDARD_SERVER_CORE_V: UInt = 0x28u

const val PRODUCT_ENTERPRISE_SERVER_CORE_V: UInt = 0x29u

const val PRODUCT_HYPERV: UInt = 0x2au

const val PRODUCT_STORAGE_EXPRESS_SERVER_CORE: UInt = 0x2bu

const val PRODUCT_STORAGE_STANDARD_SERVER_CORE: UInt = 0x2cu

const val PRODUCT_STORAGE_WORKGROUP_SERVER_CORE: UInt = 0x2du

const val PRODUCT_STORAGE_ENTERPRISE_SERVER_CORE: UInt = 0x2eu

const val PRODUCT_STARTER_N: UInt = 0x2fu

const val PRODUCT_PROFESSIONAL: UInt = 0x30u

const val PRODUCT_PROFESSIONAL_N: UInt = 0x31u

const val PRODUCT_SB_SOLUTION_SERVER: UInt = 0x32u

const val PRODUCT_SERVER_FOR_SB_SOLUTIONS: UInt = 0x33u

const val PRODUCT_STANDARD_SERVER_SOLUTIONS: UInt = 0x34u

const val PRODUCT_STANDARD_SERVER_SOLUTIONS_CORE: UInt = 0x35u

const val PRODUCT_SB_SOLUTION_SERVER_EM: UInt = 0x36u

const val PRODUCT_SERVER_FOR_SB_SOLUTIONS_EM: UInt = 0x37u

const val PRODUCT_SOLUTION_EMBEDDEDSERVER: UInt = 0x38u

const val PRODUCT_SOLUTION_EMBEDDEDSERVER_CORE: UInt = 0x39u

const val PRODUCT_PROFESSIONAL_EMBEDDED: UInt = 0x3au

const val PRODUCT_ESSENTIALBUSINESS_SERVER_MGMT: UInt = 0x3bu

const val PRODUCT_ESSENTIALBUSINESS_SERVER_ADDL: UInt = 0x3cu

const val PRODUCT_ESSENTIALBUSINESS_SERVER_MGMTSVC: UInt = 0x3du

const val PRODUCT_ESSENTIALBUSINESS_SERVER_ADDLSVC: UInt = 0x3eu

const val PRODUCT_SMALLBUSINESS_SERVER_PREMIUM_CORE: UInt = 0x3fu

const val PRODUCT_CLUSTER_SERVER_V: UInt = 0x40u

const val PRODUCT_EMBEDDED: UInt = 0x41u

const val PRODUCT_STARTER_E: UInt = 0x42u

const val PRODUCT_HOME_BASIC_E: UInt = 0x43u

const val PRODUCT_HOME_PREMIUM_E: UInt = 0x44u

const val PRODUCT_PROFESSIONAL_E: UInt = 0x45u

const val PRODUCT_ENTERPRISE_E: UInt = 0x46u

const val PRODUCT_ULTIMATE_E: UInt = 0x47u

const val PRODUCT_ENTERPRISE_EVALUATION: UInt = 0x48u

const val PRODUCT_MULTIPOINT_STANDARD_SERVER: UInt = 0x4cu

const val PRODUCT_MULTIPOINT_PREMIUM_SERVER: UInt = 0x4du

const val PRODUCT_STANDARD_EVALUATION_SERVER: UInt = 0x4fu

const val PRODUCT_DATACENTER_EVALUATION_SERVER: UInt = 0x50u

const val PRODUCT_ENTERPRISE_N_EVALUATION: UInt = 0x54u

const val PRODUCT_EMBEDDED_AUTOMOTIVE: UInt = 0x55u

const val PRODUCT_EMBEDDED_INDUSTRY_A: UInt = 0x56u

const val PRODUCT_THINPC: UInt = 0x57u

const val PRODUCT_EMBEDDED_A: UInt = 0x58u

const val PRODUCT_EMBEDDED_INDUSTRY: UInt = 0x59u

const val PRODUCT_EMBEDDED_E: UInt = 0x5au

const val PRODUCT_EMBEDDED_INDUSTRY_E: UInt = 0x5bu

const val PRODUCT_EMBEDDED_INDUSTRY_A_E: UInt = 0x5cu

const val PRODUCT_STORAGE_WORKGROUP_EVALUATION_SERVER: UInt = 0x5fu

const val PRODUCT_STORAGE_STANDARD_EVALUATION_SERVER: UInt = 0x60u

const val PRODUCT_CORE_ARM: UInt = 0x61u

const val PRODUCT_CORE_N: UInt = 0x62u

const val PRODUCT_CORE_COUNTRYSPECIFIC: UInt = 0x63u

const val PRODUCT_CORE_SINGLELANGUAGE: UInt = 0x64u

const val PRODUCT_CORE: UInt = 0x65u

const val PRODUCT_PROFESSIONAL_WMC: UInt = 0x67u

const val PRODUCT_EMBEDDED_INDUSTRY_EVAL: UInt = 0x69u

const val PRODUCT_EMBEDDED_INDUSTRY_E_EVAL: UInt = 0x6au

const val PRODUCT_EMBEDDED_EVAL: UInt = 0x6bu

const val PRODUCT_EMBEDDED_E_EVAL: UInt = 0x6cu

const val PRODUCT_NANO_SERVER: UInt = 0x6du

const val PRODUCT_CLOUD_STORAGE_SERVER: UInt = 0x6eu

const val PRODUCT_CORE_CONNECTED: UInt = 0x6fu

const val PRODUCT_PROFESSIONAL_STUDENT: UInt = 0x70u

const val PRODUCT_CORE_CONNECTED_N: UInt = 0x71u

const val PRODUCT_PROFESSIONAL_STUDENT_N: UInt = 0x72u

const val PRODUCT_CORE_CONNECTED_SINGLELANGUAGE: UInt = 0x73u

const val PRODUCT_CORE_CONNECTED_COUNTRYSPECIFIC: UInt = 0x74u

const val PRODUCT_CONNECTED_CAR: UInt = 0x75u

const val PRODUCT_INDUSTRY_HANDHELD: UInt = 0x76u

const val PRODUCT_PPI_PRO: UInt = 0x77u

const val PRODUCT_ARM64_SERVER: UInt = 0x78u

const val PRODUCT_EDUCATION: UInt = 0x79u

const val PRODUCT_EDUCATION_N: UInt = 0x7au

const val PRODUCT_IOTUAP: UInt = 0x7bu

const val PRODUCT_CLOUD_HOST_INFRASTRUCTURE_SERVER: UInt = 0x7cu

const val PRODUCT_ENTERPRISE_S: UInt = 0x7du

const val PRODUCT_ENTERPRISE_S_N: UInt = 0x7eu

const val PRODUCT_PROFESSIONAL_S: UInt = 0x7fu

const val PRODUCT_PROFESSIONAL_S_N: UInt = 0x80u

const val PRODUCT_ENTERPRISE_S_EVALUATION: UInt = 0x81u

const val PRODUCT_ENTERPRISE_S_N_EVALUATION: UInt = 0x82u

const val PRODUCT_HOLOGRAPHIC: UInt = 0x87u

const val PRODUCT_HOLOGRAPHIC_BUSINESS: UInt = 0x88u

const val PRODUCT_PRO_SINGLE_LANGUAGE: UInt = 0x8au

const val PRODUCT_PRO_CHINA: UInt = 0x8bu

const val PRODUCT_ENTERPRISE_SUBSCRIPTION: UInt = 0x8cu

const val PRODUCT_ENTERPRISE_SUBSCRIPTION_N: UInt = 0x8du

const val PRODUCT_DATACENTER_NANO_SERVER: UInt = 0x8fu

const val PRODUCT_STANDARD_NANO_SERVER: UInt = 0x90u

const val PRODUCT_DATACENTER_A_SERVER_CORE: UInt = 0x91u

const val PRODUCT_STANDARD_A_SERVER_CORE: UInt = 0x92u

const val PRODUCT_DATACENTER_WS_SERVER_CORE: UInt = 0x93u

const val PRODUCT_STANDARD_WS_SERVER_CORE: UInt = 0x94u

const val PRODUCT_UTILITY_VM: UInt = 0x95u

const val PRODUCT_DATACENTER_EVALUATION_SERVER_CORE: UInt = 0x9fu

const val PRODUCT_STANDARD_EVALUATION_SERVER_CORE: UInt = 0xa0u

const val PRODUCT_PRO_WORKSTATION: UInt = 0xa1u

const val PRODUCT_PRO_WORKSTATION_N: UInt = 0xa2u

const val PRODUCT_PRO_FOR_EDUCATION: UInt = 0xa4u

const val PRODUCT_PRO_FOR_EDUCATION_N: UInt = 0xa5u

const val PRODUCT_AZURE_SERVER_CORE: UInt = 0xa8u

const val PRODUCT_AZURE_NANO_SERVER: UInt = 0xa9u

const val PRODUCT_ENTERPRISEG: UInt = 0xabu

const val PRODUCT_ENTERPRISEGN: UInt = 0xacu

const val PRODUCT_SERVERRDSH: UInt = 0xafu

const val PRODUCT_CLOUD: UInt = 0xb2u

const val PRODUCT_CLOUDN: UInt = 0xb3u

const val PRODUCT_HUBOS: UInt = 0xb4u

const val PRODUCT_ONECOREUPDATEOS: UInt = 0xb6u

const val PRODUCT_CLOUDE: UInt = 0xb7u

const val PRODUCT_IOTOS: UInt = 0xb9u

const val PRODUCT_CLOUDEN: UInt = 0xbau

const val PRODUCT_IOTEDGEOS: UInt = 0xbbu

const val PRODUCT_IOTENTERPRISE: UInt = 0xbcu

const val PRODUCT_LITE: UInt = 0xbdu

const val PRODUCT_IOTENTERPRISES: UInt = 0xbfu

const val PRODUCT_XBOX_SYSTEMOS: UInt = 0xc0u

const val PRODUCT_XBOX_GAMEOS: UInt = 0xc2u

const val PRODUCT_XBOX_ERAOS: UInt = 0xc3u

const val PRODUCT_XBOX_DURANGOHOSTOS: UInt = 0xc4u

const val PRODUCT_XBOX_SCARLETTHOSTOS: UInt = 0xc5u

const val PRODUCT_XBOX_KEYSTONE: UInt = 0xc6u

const val PRODUCT_AZURE_SERVER_CLOUDHOST: UInt = 0xc7u

const val PRODUCT_AZURE_SERVER_CLOUDMOS: UInt = 0xc8u

const val PRODUCT_CLOUDEDITIONN: UInt = 0xcau

const val PRODUCT_CLOUDEDITION: UInt = 0xcbu

const val PRODUCT_VALIDATION: UInt = 0xccu

const val PRODUCT_IOTENTERPRISESK: UInt = 0xcdu

const val PRODUCT_IOTENTERPRISEK: UInt = 0xceu

const val PRODUCT_IOTENTERPRISESEVAL: UInt = 0xcfu

const val PRODUCT_AZURE_SERVER_AGENTBRIDGE: UInt = 0xd0u

const val PRODUCT_AZURE_SERVER_NANOHOST: UInt = 0xd1u

const val PRODUCT_WNC: UInt = 0xd2u

const val PRODUCT_AZURESTACKHCI_SERVER_CORE: UInt = 0x196u

const val PRODUCT_DATACENTER_SERVER_AZURE_EDITION: UInt = 0x197u

const val PRODUCT_DATACENTER_SERVER_CORE_AZURE_EDITION: UInt = 0x198u

const val PRODUCT_DATACENTER_WS_SERVER_CORE_AZURE_EDITION: UInt = 0x199u

const val PRODUCT_UNLICENSED: UInt = 0xabcdabcdu

typealias PROCESSOR_ARCHITECTURE = UShort

const val PROCESSOR_ARCHITECTURE_INTEL: UShort = 0u

const val PROCESSOR_ARCHITECTURE_MIPS: UShort = 1u

const val PROCESSOR_ARCHITECTURE_ALPHA: UShort = 2u

const val PROCESSOR_ARCHITECTURE_PPC: UShort = 3u

const val PROCESSOR_ARCHITECTURE_SHX: UShort = 4u

const val PROCESSOR_ARCHITECTURE_ARM: UShort = 5u

const val PROCESSOR_ARCHITECTURE_IA64: UShort = 6u

const val PROCESSOR_ARCHITECTURE_ALPHA64: UShort = 7u

const val PROCESSOR_ARCHITECTURE_MSIL: UShort = 8u

const val PROCESSOR_ARCHITECTURE_AMD64: UShort = 9u

const val PROCESSOR_ARCHITECTURE_IA32_ON_WIN64: UShort = 10u

const val PROCESSOR_ARCHITECTURE_NEUTRAL: UShort = 11u

const val PROCESSOR_ARCHITECTURE_ARM64: UShort = 12u

const val PROCESSOR_ARCHITECTURE_ARM32_ON_WIN64: UShort = 13u

const val PROCESSOR_ARCHITECTURE_IA32_ON_ARM64: UShort = 14u

const val PROCESSOR_ARCHITECTURE_UNKNOWN: UShort = 65535u

typealias PROCESSOR_CACHE_TYPE = Int

const val CacheUnified: Int = 0

const val CacheInstruction: Int = 1

const val CacheData: Int = 2

const val CacheTrace: Int = 3

const val CacheUnknown: Int = 4

class PROCESSOR_GROUP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MaximumProcessorCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ActiveProcessorCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var ActiveProcessorMask: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class PROCESSOR_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Flags: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var EfficiencyClass: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var GroupCount: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    val GroupMask: CPointer<GROUP_AFFINITY> get() = arrayMemberAt(24L)
}

typealias RTL_SYSTEM_GLOBAL_DATA_ID = Int

const val GlobalDataIdUnknown: Int = 0

const val GlobalDataIdRngSeedVersion: Int = 1

const val GlobalDataIdInterruptTime: Int = 2

const val GlobalDataIdTimeZoneBias: Int = 3

const val GlobalDataIdImageNumberLow: Int = 4

const val GlobalDataIdImageNumberHigh: Int = 5

const val GlobalDataIdTimeZoneId: Int = 6

const val GlobalDataIdNtMajorVersion: Int = 7

const val GlobalDataIdNtMinorVersion: Int = 8

const val GlobalDataIdSystemExpirationDate: Int = 9

const val GlobalDataIdKdDebuggerEnabled: Int = 10

const val GlobalDataIdCyclesPerYield: Int = 11

const val GlobalDataIdSafeBootMode: Int = 12

const val GlobalDataIdLastSystemRITEventTickCount: Int = 13

const val GlobalDataIdConsoleSharedDataFlags: Int = 14

const val GlobalDataIdNtSystemRootDrive: Int = 15

const val GlobalDataIdQpcBypassEnabled: Int = 16

const val GlobalDataIdQpcData: Int = 17

const val GlobalDataIdQpcBias: Int = 18

class SYSTEM_CPU_SET_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _CpuSet_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(1, 1)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(1, 1)

                    var _bitfield: UByte
                        get() = memberAt<UByteVar>(0L).value
                        set(value) {
                            memberAt<UByteVar>(0L).value = value
                        }
                }

                var AllFlags: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var Reserved: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var SchedulingClass: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
            }

            var Id: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Group: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var LogicalProcessorIndex: UByte
                get() = memberAt<UByteVar>(6L).value
                set(value) {
                    memberAt<UByteVar>(6L).value = value
                }
            var CoreIndex: UByte
                get() = memberAt<UByteVar>(7L).value
                set(value) {
                    memberAt<UByteVar>(7L).value = value
                }
            var LastLevelCacheIndex: UByte
                get() = memberAt<UByteVar>(8L).value
                set(value) {
                    memberAt<UByteVar>(8L).value = value
                }
            var NumaNodeIndex: UByte
                get() = memberAt<UByteVar>(9L).value
                set(value) {
                    memberAt<UByteVar>(9L).value = value
                }
            var EfficiencyClass: UByte
                get() = memberAt<UByteVar>(10L).value
                set(value) {
                    memberAt<UByteVar>(10L).value = value
                }
            val Anonymous1: _Anonymous1_e__Union get() = memberAt(11L)
            val Anonymous2: _Anonymous2_e__Union get() = memberAt(12L)
            var AllocationTag: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
        }

        val CpuSet: _CpuSet_e__Struct get() = memberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class SYSTEM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var wProcessorArchitecture: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var wReserved: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var dwOemId: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var dwPageSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpMinimumApplicationAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpMaximumApplicationAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwActiveProcessorMask: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwNumberOfProcessors: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwProcessorType: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwAllocationGranularity: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wProcessorLevel: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wProcessorRevision: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
}

class SYSTEM_LOGICAL_PROCESSOR_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _ProcessorCore_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var Flags: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _NumaNode_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var NodeNumber: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val ProcessorCore: _ProcessorCore_e__Struct get() = memberAt(0L)
        val NumaNode: _NumaNode_e__Struct get() = memberAt(0L)
        val Cache: CACHE_DESCRIPTOR get() = memberAt(0L)
        val Reserved: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    var ProcessorMask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Relationship: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class SYSTEM_LOGICAL_PROCESSOR_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(72, 8)

        val Processor: PROCESSOR_RELATIONSHIP get() = memberAt(0L)
        val NumaNode: NUMA_NODE_RELATIONSHIP get() = memberAt(0L)
        val Cache: CACHE_RELATIONSHIP get() = memberAt(0L)
        val Group: GROUP_RELATIONSHIP get() = memberAt(0L)
        val SharedComputeUnit: windows.win32.system.systemservices.SHARED_COMPUTE_UNIT_RELATIONSHIP get() = memberAt(0L)
    }

    var Relationship: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class SYSTEM_POOL_ZEROING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var PoolZeroingSupportPresent: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class SYSTEM_PROCESSOR_CYCLE_TIME_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var CycleTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class SYSTEM_SUPPORTED_PROCESSOR_ARCHITECTURES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias USER_CET_ENVIRONMENT = UInt

const val USER_CET_ENVIRONMENT_WIN32_PROCESS: UInt = 0x0u

const val USER_CET_ENVIRONMENT_SGX2_ENCLAVE: UInt = 0x2u

const val USER_CET_ENVIRONMENT_VBS_ENCLAVE: UInt = 0x10u

const val USER_CET_ENVIRONMENT_VBS_BASIC_ENCLAVE: UInt = 0x11u

typealias VER_FLAGS = UInt

const val VER_MINORVERSION: UInt = 0x1u

const val VER_MAJORVERSION: UInt = 0x2u

const val VER_BUILDNUMBER: UInt = 0x4u

const val VER_PLATFORMID: UInt = 0x8u

const val VER_SERVICEPACKMINOR: UInt = 0x10u

const val VER_SERVICEPACKMAJOR: UInt = 0x20u

const val VER_SUITENAME: UInt = 0x40u

const val VER_PRODUCT_TYPE: UInt = 0x80u

