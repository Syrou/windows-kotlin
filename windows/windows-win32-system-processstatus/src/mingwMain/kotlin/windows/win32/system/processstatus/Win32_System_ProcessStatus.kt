@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.processstatus

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(54)

const val PSAPI_VERSION: UInt = 0x2u

fun EnumProcesses(lpidProcess: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 0, "PSAPI.dll", "EnumProcesses").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpidProcess), cb.toInt(), address(lpcbNeeded))

fun EnumProcesses(lpidProcess: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { EnumProcesses(lpidProcess?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun EnumProcessModules(hProcess: CPointer<*>?, lphModule: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 1, "PSAPI.dll", "EnumProcessModules").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(lphModule), cb.toInt(), address(lpcbNeeded))

fun EnumProcessModules(hProcess: CValuesRef<*>?, lphModule: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { EnumProcessModules(hProcess?.getPointer(this), lphModule?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun EnumProcessModulesEx(hProcess: CPointer<*>?, lphModule: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?, dwFilterFlag: UInt): Int = proc(procs, 2, "PSAPI.dll", "EnumProcessModulesEx").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hProcess), address(lphModule), cb.toInt(), address(lpcbNeeded), dwFilterFlag.toInt())

fun EnumProcessModulesEx(hProcess: CValuesRef<*>?, lphModule: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?, dwFilterFlag: UInt): Int = memScoped { EnumProcessModulesEx(hProcess?.getPointer(this), lphModule?.getPointer(this), cb, lpcbNeeded?.getPointer(this), dwFilterFlag) }

fun GetModuleBaseNameA(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 3, "PSAPI.dll", "GetModuleBaseNameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpBaseName), nSize.toInt()).toUInt()

fun GetModuleBaseNameA(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleBaseNameA(hProcess?.getPointer(this), hModule?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun GetModuleBaseNameW(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 4, "PSAPI.dll", "GetModuleBaseNameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpBaseName), nSize.toInt()).toUInt()

fun GetModuleBaseNameW(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleBaseNameW(hProcess?.getPointer(this), hModule?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun GetModuleFileNameExA(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 5, "PSAPI.dll", "GetModuleFileNameExA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun GetModuleFileNameExA(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleFileNameExA(hProcess?.getPointer(this), hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetModuleFileNameExW(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 6, "PSAPI.dll", "GetModuleFileNameExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun GetModuleFileNameExW(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleFileNameExW(hProcess?.getPointer(this), hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetModuleInformation(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpmodinfo: CPointer<*>?, cb: UInt): Int = proc(procs, 7, "PSAPI.dll", "GetModuleInformation").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpmodinfo), cb.toInt())

fun GetModuleInformation(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpmodinfo: CValuesRef<*>?, cb: UInt): Int = memScoped { GetModuleInformation(hProcess?.getPointer(this), hModule?.getPointer(this), lpmodinfo?.getPointer(this), cb) }

fun EmptyWorkingSet(hProcess: CPointer<*>?): Int = proc(procs, 8, "PSAPI.dll", "EmptyWorkingSet").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun EmptyWorkingSet(hProcess: CValuesRef<*>?): Int = memScoped { EmptyWorkingSet(hProcess?.getPointer(this)) }

fun InitializeProcessForWsWatch(hProcess: CPointer<*>?): Int = proc(procs, 9, "PSAPI.dll", "InitializeProcessForWsWatch").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun InitializeProcessForWsWatch(hProcess: CValuesRef<*>?): Int = memScoped { InitializeProcessForWsWatch(hProcess?.getPointer(this)) }

fun GetWsChanges(hProcess: CPointer<*>?, lpWatchInfo: CPointer<*>?, cb: UInt): Int = proc(procs, 10, "PSAPI.dll", "GetWsChanges").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpWatchInfo), cb.toInt())

fun GetWsChanges(hProcess: CValuesRef<*>?, lpWatchInfo: CValuesRef<*>?, cb: UInt): Int = memScoped { GetWsChanges(hProcess?.getPointer(this), lpWatchInfo?.getPointer(this), cb) }

fun GetWsChangesEx(hProcess: CPointer<*>?, lpWatchInfoEx: CPointer<*>?, cb: CPointer<*>?): Int = proc(procs, 11, "PSAPI.dll", "GetWsChangesEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpWatchInfoEx), address(cb))

fun GetWsChangesEx(hProcess: CValuesRef<*>?, lpWatchInfoEx: CValuesRef<*>?, cb: CValuesRef<*>?): Int = memScoped { GetWsChangesEx(hProcess?.getPointer(this), lpWatchInfoEx?.getPointer(this), cb?.getPointer(this)) }

fun GetMappedFileNameW(hProcess: CPointer<*>?, lpv: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 12, "PSAPI.dll", "GetMappedFileNameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpv), address(lpFilename), nSize.toInt()).toUInt()

fun GetMappedFileNameW(hProcess: CValuesRef<*>?, lpv: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetMappedFileNameW(hProcess?.getPointer(this), lpv?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetMappedFileNameA(hProcess: CPointer<*>?, lpv: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 13, "PSAPI.dll", "GetMappedFileNameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpv), address(lpFilename), nSize.toInt()).toUInt()

fun GetMappedFileNameA(hProcess: CValuesRef<*>?, lpv: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetMappedFileNameA(hProcess?.getPointer(this), lpv?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun EnumDeviceDrivers(lpImageBase: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 14, "PSAPI.dll", "EnumDeviceDrivers").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpImageBase), cb.toInt(), address(lpcbNeeded))

fun EnumDeviceDrivers(lpImageBase: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { EnumDeviceDrivers(lpImageBase?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun GetDeviceDriverBaseNameA(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 15, "PSAPI.dll", "GetDeviceDriverBaseNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun GetDeviceDriverBaseNameA(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetDeviceDriverBaseNameA(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetDeviceDriverBaseNameW(ImageBase: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 16, "PSAPI.dll", "GetDeviceDriverBaseNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpBaseName), nSize.toInt()).toUInt()

fun GetDeviceDriverBaseNameW(ImageBase: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetDeviceDriverBaseNameW(ImageBase?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun GetDeviceDriverFileNameA(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 17, "PSAPI.dll", "GetDeviceDriverFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun GetDeviceDriverFileNameA(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetDeviceDriverFileNameA(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetDeviceDriverFileNameW(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 18, "PSAPI.dll", "GetDeviceDriverFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun GetDeviceDriverFileNameW(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetDeviceDriverFileNameW(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun QueryWorkingSet(hProcess: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 19, "PSAPI.dll", "QueryWorkingSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(pv), cb.toInt())

fun QueryWorkingSet(hProcess: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { QueryWorkingSet(hProcess?.getPointer(this), pv?.getPointer(this), cb) }

fun QueryWorkingSetEx(hProcess: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 20, "PSAPI.dll", "QueryWorkingSetEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(pv), cb.toInt())

fun QueryWorkingSetEx(hProcess: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { QueryWorkingSetEx(hProcess?.getPointer(this), pv?.getPointer(this), cb) }

fun GetProcessMemoryInfo(Process: CPointer<*>?, ppsmemCounters: CPointer<*>?, cb: UInt): Int = proc(procs, 21, "PSAPI.dll", "GetProcessMemoryInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Process), address(ppsmemCounters), cb.toInt())

fun GetProcessMemoryInfo(Process: CValuesRef<*>?, ppsmemCounters: CValuesRef<*>?, cb: UInt): Int = memScoped { GetProcessMemoryInfo(Process?.getPointer(this), ppsmemCounters?.getPointer(this), cb) }

fun GetPerformanceInfo(pPerformanceInformation: CPointer<*>?, cb: UInt): Int = proc(procs, 22, "PSAPI.dll", "GetPerformanceInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pPerformanceInformation), cb.toInt())

fun GetPerformanceInfo(pPerformanceInformation: CValuesRef<*>?, cb: UInt): Int = memScoped { GetPerformanceInfo(pPerformanceInformation?.getPointer(this), cb) }

fun EnumPageFilesW(pCallBackRoutine: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 23, "PSAPI.dll", "EnumPageFilesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCallBackRoutine), address(pContext))

fun EnumPageFilesW(pCallBackRoutine: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { EnumPageFilesW(pCallBackRoutine?.getPointer(this), pContext?.getPointer(this)) }

fun EnumPageFilesA(pCallBackRoutine: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 24, "PSAPI.dll", "EnumPageFilesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCallBackRoutine), address(pContext))

fun EnumPageFilesA(pCallBackRoutine: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { EnumPageFilesA(pCallBackRoutine?.getPointer(this), pContext?.getPointer(this)) }

fun GetProcessImageFileNameA(hProcess: CPointer<*>?, lpImageFileName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 25, "PSAPI.dll", "GetProcessImageFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpImageFileName), nSize.toInt()).toUInt()

fun GetProcessImageFileNameA(hProcess: CValuesRef<*>?, lpImageFileName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProcessImageFileNameA(hProcess?.getPointer(this), lpImageFileName?.getPointer(this), nSize) }

fun GetProcessImageFileNameW(hProcess: CPointer<*>?, lpImageFileName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 26, "PSAPI.dll", "GetProcessImageFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpImageFileName), nSize.toInt()).toUInt()

fun GetProcessImageFileNameW(hProcess: CValuesRef<*>?, lpImageFileName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProcessImageFileNameW(hProcess?.getPointer(this), lpImageFileName?.getPointer(this), nSize) }

fun K32EnumProcesses(lpidProcess: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "K32EnumProcesses").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpidProcess), cb.toInt(), address(lpcbNeeded))

fun K32EnumProcesses(lpidProcess: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { K32EnumProcesses(lpidProcess?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun K32EnumProcessModules(hProcess: CPointer<*>?, lphModule: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 28, "KERNEL32.dll", "K32EnumProcessModules").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(lphModule), cb.toInt(), address(lpcbNeeded))

fun K32EnumProcessModules(hProcess: CValuesRef<*>?, lphModule: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { K32EnumProcessModules(hProcess?.getPointer(this), lphModule?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun K32EnumProcessModulesEx(hProcess: CPointer<*>?, lphModule: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?, dwFilterFlag: UInt): Int = proc(procs, 29, "KERNEL32.dll", "K32EnumProcessModulesEx").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hProcess), address(lphModule), cb.toInt(), address(lpcbNeeded), dwFilterFlag.toInt())

fun K32EnumProcessModulesEx(hProcess: CValuesRef<*>?, lphModule: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?, dwFilterFlag: UInt): Int = memScoped { K32EnumProcessModulesEx(hProcess?.getPointer(this), lphModule?.getPointer(this), cb, lpcbNeeded?.getPointer(this), dwFilterFlag) }

fun K32GetModuleBaseNameA(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 30, "KERNEL32.dll", "K32GetModuleBaseNameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpBaseName), nSize.toInt()).toUInt()

fun K32GetModuleBaseNameA(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetModuleBaseNameA(hProcess?.getPointer(this), hModule?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun K32GetModuleBaseNameW(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 31, "KERNEL32.dll", "K32GetModuleBaseNameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpBaseName), nSize.toInt()).toUInt()

fun K32GetModuleBaseNameW(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetModuleBaseNameW(hProcess?.getPointer(this), hModule?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun K32GetModuleFileNameExA(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 32, "KERNEL32.dll", "K32GetModuleFileNameExA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetModuleFileNameExA(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetModuleFileNameExA(hProcess?.getPointer(this), hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32GetModuleFileNameExW(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 33, "KERNEL32.dll", "K32GetModuleFileNameExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetModuleFileNameExW(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetModuleFileNameExW(hProcess?.getPointer(this), hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32GetModuleInformation(hProcess: CPointer<*>?, hModule: CPointer<*>?, lpmodinfo: CPointer<*>?, cb: UInt): Int = proc(procs, 34, "KERNEL32.dll", "K32GetModuleInformation").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(hModule), address(lpmodinfo), cb.toInt())

fun K32GetModuleInformation(hProcess: CValuesRef<*>?, hModule: CValuesRef<*>?, lpmodinfo: CValuesRef<*>?, cb: UInt): Int = memScoped { K32GetModuleInformation(hProcess?.getPointer(this), hModule?.getPointer(this), lpmodinfo?.getPointer(this), cb) }

fun K32EmptyWorkingSet(hProcess: CPointer<*>?): Int = proc(procs, 35, "KERNEL32.dll", "K32EmptyWorkingSet").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun K32EmptyWorkingSet(hProcess: CValuesRef<*>?): Int = memScoped { K32EmptyWorkingSet(hProcess?.getPointer(this)) }

fun K32InitializeProcessForWsWatch(hProcess: CPointer<*>?): Int = proc(procs, 36, "KERNEL32.dll", "K32InitializeProcessForWsWatch").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun K32InitializeProcessForWsWatch(hProcess: CValuesRef<*>?): Int = memScoped { K32InitializeProcessForWsWatch(hProcess?.getPointer(this)) }

fun K32GetWsChanges(hProcess: CPointer<*>?, lpWatchInfo: CPointer<*>?, cb: UInt): Int = proc(procs, 37, "KERNEL32.dll", "K32GetWsChanges").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpWatchInfo), cb.toInt())

fun K32GetWsChanges(hProcess: CValuesRef<*>?, lpWatchInfo: CValuesRef<*>?, cb: UInt): Int = memScoped { K32GetWsChanges(hProcess?.getPointer(this), lpWatchInfo?.getPointer(this), cb) }

fun K32GetWsChangesEx(hProcess: CPointer<*>?, lpWatchInfoEx: CPointer<*>?, cb: CPointer<*>?): Int = proc(procs, 38, "KERNEL32.dll", "K32GetWsChangesEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpWatchInfoEx), address(cb))

fun K32GetWsChangesEx(hProcess: CValuesRef<*>?, lpWatchInfoEx: CValuesRef<*>?, cb: CValuesRef<*>?): Int = memScoped { K32GetWsChangesEx(hProcess?.getPointer(this), lpWatchInfoEx?.getPointer(this), cb?.getPointer(this)) }

fun K32GetMappedFileNameW(hProcess: CPointer<*>?, lpv: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 39, "KERNEL32.dll", "K32GetMappedFileNameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpv), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetMappedFileNameW(hProcess: CValuesRef<*>?, lpv: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetMappedFileNameW(hProcess?.getPointer(this), lpv?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32GetMappedFileNameA(hProcess: CPointer<*>?, lpv: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 40, "KERNEL32.dll", "K32GetMappedFileNameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpv), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetMappedFileNameA(hProcess: CValuesRef<*>?, lpv: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetMappedFileNameA(hProcess?.getPointer(this), lpv?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32EnumDeviceDrivers(lpImageBase: CPointer<*>?, cb: UInt, lpcbNeeded: CPointer<*>?): Int = proc(procs, 41, "KERNEL32.dll", "K32EnumDeviceDrivers").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpImageBase), cb.toInt(), address(lpcbNeeded))

fun K32EnumDeviceDrivers(lpImageBase: CValuesRef<*>?, cb: UInt, lpcbNeeded: CValuesRef<*>?): Int = memScoped { K32EnumDeviceDrivers(lpImageBase?.getPointer(this), cb, lpcbNeeded?.getPointer(this)) }

fun K32GetDeviceDriverBaseNameA(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 42, "KERNEL32.dll", "K32GetDeviceDriverBaseNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetDeviceDriverBaseNameA(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetDeviceDriverBaseNameA(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32GetDeviceDriverBaseNameW(ImageBase: CPointer<*>?, lpBaseName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 43, "KERNEL32.dll", "K32GetDeviceDriverBaseNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpBaseName), nSize.toInt()).toUInt()

fun K32GetDeviceDriverBaseNameW(ImageBase: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetDeviceDriverBaseNameW(ImageBase?.getPointer(this), lpBaseName?.getPointer(this), nSize) }

fun K32GetDeviceDriverFileNameA(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 44, "KERNEL32.dll", "K32GetDeviceDriverFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetDeviceDriverFileNameA(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetDeviceDriverFileNameA(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32GetDeviceDriverFileNameW(ImageBase: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 45, "KERNEL32.dll", "K32GetDeviceDriverFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ImageBase), address(lpFilename), nSize.toInt()).toUInt()

fun K32GetDeviceDriverFileNameW(ImageBase: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetDeviceDriverFileNameW(ImageBase?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun K32QueryWorkingSet(hProcess: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 46, "KERNEL32.dll", "K32QueryWorkingSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(pv), cb.toInt())

fun K32QueryWorkingSet(hProcess: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { K32QueryWorkingSet(hProcess?.getPointer(this), pv?.getPointer(this), cb) }

fun K32QueryWorkingSetEx(hProcess: CPointer<*>?, pv: CPointer<*>?, cb: UInt): Int = proc(procs, 47, "KERNEL32.dll", "K32QueryWorkingSetEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(pv), cb.toInt())

fun K32QueryWorkingSetEx(hProcess: CValuesRef<*>?, pv: CValuesRef<*>?, cb: UInt): Int = memScoped { K32QueryWorkingSetEx(hProcess?.getPointer(this), pv?.getPointer(this), cb) }

fun K32GetProcessMemoryInfo(Process: CPointer<*>?, ppsmemCounters: CPointer<*>?, cb: UInt): Int = proc(procs, 48, "KERNEL32.dll", "K32GetProcessMemoryInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Process), address(ppsmemCounters), cb.toInt())

fun K32GetProcessMemoryInfo(Process: CValuesRef<*>?, ppsmemCounters: CValuesRef<*>?, cb: UInt): Int = memScoped { K32GetProcessMemoryInfo(Process?.getPointer(this), ppsmemCounters?.getPointer(this), cb) }

fun K32GetPerformanceInfo(pPerformanceInformation: CPointer<*>?, cb: UInt): Int = proc(procs, 49, "KERNEL32.dll", "K32GetPerformanceInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pPerformanceInformation), cb.toInt())

fun K32GetPerformanceInfo(pPerformanceInformation: CValuesRef<*>?, cb: UInt): Int = memScoped { K32GetPerformanceInfo(pPerformanceInformation?.getPointer(this), cb) }

fun K32EnumPageFilesW(pCallBackRoutine: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 50, "KERNEL32.dll", "K32EnumPageFilesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCallBackRoutine), address(pContext))

fun K32EnumPageFilesW(pCallBackRoutine: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { K32EnumPageFilesW(pCallBackRoutine?.getPointer(this), pContext?.getPointer(this)) }

fun K32EnumPageFilesA(pCallBackRoutine: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 51, "KERNEL32.dll", "K32EnumPageFilesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCallBackRoutine), address(pContext))

fun K32EnumPageFilesA(pCallBackRoutine: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { K32EnumPageFilesA(pCallBackRoutine?.getPointer(this), pContext?.getPointer(this)) }

fun K32GetProcessImageFileNameA(hProcess: CPointer<*>?, lpImageFileName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 52, "KERNEL32.dll", "K32GetProcessImageFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpImageFileName), nSize.toInt()).toUInt()

fun K32GetProcessImageFileNameA(hProcess: CValuesRef<*>?, lpImageFileName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetProcessImageFileNameA(hProcess?.getPointer(this), lpImageFileName?.getPointer(this), nSize) }

fun K32GetProcessImageFileNameW(hProcess: CPointer<*>?, lpImageFileName: CPointer<*>?, nSize: UInt): UInt = proc(procs, 53, "KERNEL32.dll", "K32GetProcessImageFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpImageFileName), nSize.toInt()).toUInt()

fun K32GetProcessImageFileNameW(hProcess: CValuesRef<*>?, lpImageFileName: CValuesRef<*>?, nSize: UInt): UInt = memScoped { K32GetProcessImageFileNameW(hProcess?.getPointer(this), lpImageFileName?.getPointer(this), nSize) }

class ENUM_PAGE_FILE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TotalSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TotalInUse: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var PeakUsage: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias ENUM_PROCESS_MODULES_EX_FLAGS = UInt

const val LIST_MODULES_ALL: UInt = 0x3u

const val LIST_MODULES_DEFAULT: UInt = 0x0u

const val LIST_MODULES_32BIT: UInt = 0x1u

const val LIST_MODULES_64BIT: UInt = 0x2u

class MODULEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpBaseOfDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EntryPoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PERFORMANCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CommitTotal: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CommitLimit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CommitPeak: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PhysicalTotal: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var PhysicalAvailable: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var SystemCache: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var KernelTotal: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var KernelPaged: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var KernelNonpaged: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var PageSize: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var ProcessCount: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var ThreadCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class PROCESS_MEMORY_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeakWorkingSetSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var WorkingSetSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var QuotaPeakPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var QuotaPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var QuotaPeakNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var QuotaNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var PagefileUsage: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var PeakPagefileUsage: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class PROCESS_MEMORY_COUNTERS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeakWorkingSetSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var WorkingSetSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var QuotaPeakPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var QuotaPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var QuotaPeakNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var QuotaNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var PagefileUsage: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var PeakPagefileUsage: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var PrivateUsage: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
}

class PROCESS_MEMORY_COUNTERS_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeakWorkingSetSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var WorkingSetSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var QuotaPeakPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var QuotaPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var QuotaPeakNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var QuotaNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var PagefileUsage: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var PeakPagefileUsage: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var PrivateUsage: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var PrivateWorkingSetSize: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var SharedCommitUsage: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

class PSAPI_WORKING_SET_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var Flags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class PSAPI_WORKING_SET_EX_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var _bitfield: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        class _Invalid_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var _bitfield: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val Invalid: _Invalid_e__Struct get() = memberAt(0L)
    }

    var Flags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PSAPI_WORKING_SET_EX_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var VirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val VirtualAttributes: PSAPI_WORKING_SET_EX_BLOCK get() = memberAt(8L)
}

class PSAPI_WORKING_SET_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumberOfEntries: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val WorkingSetInfo: CPointer<PSAPI_WORKING_SET_BLOCK> get() = arrayMemberAt(8L)
}

class PSAPI_WS_WATCH_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FaultingPc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FaultingVa: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PSAPI_WS_WATCH_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val BasicInfo: PSAPI_WS_WATCH_INFORMATION get() = memberAt(0L)
    var FaultingThreadId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

