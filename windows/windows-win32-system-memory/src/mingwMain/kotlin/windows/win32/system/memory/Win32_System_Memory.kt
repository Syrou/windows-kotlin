@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.memory

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(102)

const val FILE_CACHE_MAX_HARD_ENABLE: UInt = 0x1u

const val FILE_CACHE_MAX_HARD_DISABLE: UInt = 0x2u

const val FILE_CACHE_MIN_HARD_ENABLE: UInt = 0x4u

const val FILE_CACHE_MIN_HARD_DISABLE: UInt = 0x8u

const val MEHC_PATROL_SCRUBBER_PRESENT: UInt = 0x1u

fun HeapCreate(flOptions: UInt, dwInitialSize: ULong, dwMaximumSize: ULong): COpaquePointer? = proc(procs, 0, "KERNEL32.dll", "HeapCreate").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(flOptions.toInt(), dwInitialSize.toLong(), dwMaximumSize.toLong()).toCPointer<COpaque>()

fun HeapDestroy(hHeap: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "HeapDestroy").toCPointer<CFunction<(Long) -> Int>>()!!(address(hHeap))

fun HeapDestroy(hHeap: CValuesRef<*>?): Int = memScoped { HeapDestroy(hHeap?.getPointer(this)) }

fun HeapAlloc(hHeap: CPointer<*>?, dwFlags: UInt, dwBytes: ULong): COpaquePointer? = proc(procs, 2, "KERNEL32.dll", "HeapAlloc").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hHeap), dwFlags.toInt(), dwBytes.toLong()).toCPointer<COpaque>()

fun HeapAlloc(hHeap: CValuesRef<*>?, dwFlags: UInt, dwBytes: ULong): COpaquePointer? = memScoped { HeapAlloc(hHeap?.getPointer(this), dwFlags, dwBytes) }

fun HeapReAlloc(hHeap: CPointer<*>?, dwFlags: UInt, lpMem: CPointer<*>?, dwBytes: ULong): COpaquePointer? = proc(procs, 3, "KERNEL32.dll", "HeapReAlloc").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hHeap), dwFlags.toInt(), address(lpMem), dwBytes.toLong()).toCPointer<COpaque>()

fun HeapReAlloc(hHeap: CValuesRef<*>?, dwFlags: UInt, lpMem: CValuesRef<*>?, dwBytes: ULong): COpaquePointer? = memScoped { HeapReAlloc(hHeap?.getPointer(this), dwFlags, lpMem?.getPointer(this), dwBytes) }

fun HeapFree(hHeap: CPointer<*>?, dwFlags: UInt, lpMem: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "HeapFree").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hHeap), dwFlags.toInt(), address(lpMem))

fun HeapFree(hHeap: CValuesRef<*>?, dwFlags: UInt, lpMem: CValuesRef<*>?): Int = memScoped { HeapFree(hHeap?.getPointer(this), dwFlags, lpMem?.getPointer(this)) }

fun HeapSize(hHeap: CPointer<*>?, dwFlags: UInt, lpMem: CPointer<*>?): ULong = proc(procs, 5, "KERNEL32.dll", "HeapSize").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hHeap), dwFlags.toInt(), address(lpMem)).toULong()

fun HeapSize(hHeap: CValuesRef<*>?, dwFlags: UInt, lpMem: CValuesRef<*>?): ULong = memScoped { HeapSize(hHeap?.getPointer(this), dwFlags, lpMem?.getPointer(this)) }

fun GetProcessHeap(): COpaquePointer? = proc(procs, 6, "KERNEL32.dll", "GetProcessHeap").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun HeapCompact(hHeap: CPointer<*>?, dwFlags: UInt): ULong = proc(procs, 7, "KERNEL32.dll", "HeapCompact").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hHeap), dwFlags.toInt()).toULong()

fun HeapCompact(hHeap: CValuesRef<*>?, dwFlags: UInt): ULong = memScoped { HeapCompact(hHeap?.getPointer(this), dwFlags) }

fun HeapSetInformation(HeapHandle: CPointer<*>?, HeapInformationClass: Int, HeapInformation: CPointer<*>?, HeapInformationLength: ULong): Int = proc(procs, 8, "KERNEL32.dll", "HeapSetInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(HeapHandle), HeapInformationClass, address(HeapInformation), HeapInformationLength.toLong())

fun HeapSetInformation(HeapHandle: CValuesRef<*>?, HeapInformationClass: Int, HeapInformation: CValuesRef<*>?, HeapInformationLength: ULong): Int = memScoped { HeapSetInformation(HeapHandle?.getPointer(this), HeapInformationClass, HeapInformation?.getPointer(this), HeapInformationLength) }

fun HeapValidate(hHeap: CPointer<*>?, dwFlags: UInt, lpMem: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "HeapValidate").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hHeap), dwFlags.toInt(), address(lpMem))

fun HeapValidate(hHeap: CValuesRef<*>?, dwFlags: UInt, lpMem: CValuesRef<*>?): Int = memScoped { HeapValidate(hHeap?.getPointer(this), dwFlags, lpMem?.getPointer(this)) }

fun HeapSummary(hHeap: CPointer<*>?, dwFlags: UInt, lpSummary: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "HeapSummary").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hHeap), dwFlags.toInt(), address(lpSummary))

fun HeapSummary(hHeap: CValuesRef<*>?, dwFlags: UInt, lpSummary: CValuesRef<*>?): Int = memScoped { HeapSummary(hHeap?.getPointer(this), dwFlags, lpSummary?.getPointer(this)) }

fun GetProcessHeaps(NumberOfHeaps: UInt, ProcessHeaps: CPointer<*>?): UInt = proc(procs, 11, "KERNEL32.dll", "GetProcessHeaps").toCPointer<CFunction<(Int, Long) -> Int>>()!!(NumberOfHeaps.toInt(), address(ProcessHeaps)).toUInt()

fun GetProcessHeaps(NumberOfHeaps: UInt, ProcessHeaps: CValuesRef<*>?): UInt = memScoped { GetProcessHeaps(NumberOfHeaps, ProcessHeaps?.getPointer(this)) }

fun HeapLock(hHeap: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "HeapLock").toCPointer<CFunction<(Long) -> Int>>()!!(address(hHeap))

fun HeapLock(hHeap: CValuesRef<*>?): Int = memScoped { HeapLock(hHeap?.getPointer(this)) }

fun HeapUnlock(hHeap: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "HeapUnlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(hHeap))

fun HeapUnlock(hHeap: CValuesRef<*>?): Int = memScoped { HeapUnlock(hHeap?.getPointer(this)) }

fun HeapWalk(hHeap: CPointer<*>?, lpEntry: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "HeapWalk").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hHeap), address(lpEntry))

fun HeapWalk(hHeap: CValuesRef<*>?, lpEntry: CValuesRef<*>?): Int = memScoped { HeapWalk(hHeap?.getPointer(this), lpEntry?.getPointer(this)) }

fun HeapQueryInformation(HeapHandle: CPointer<*>?, HeapInformationClass: Int, HeapInformation: CPointer<*>?, HeapInformationLength: ULong, ReturnLength: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "HeapQueryInformation").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(HeapHandle), HeapInformationClass, address(HeapInformation), HeapInformationLength.toLong(), address(ReturnLength))

fun HeapQueryInformation(HeapHandle: CValuesRef<*>?, HeapInformationClass: Int, HeapInformation: CValuesRef<*>?, HeapInformationLength: ULong, ReturnLength: CValuesRef<*>?): Int = memScoped { HeapQueryInformation(HeapHandle?.getPointer(this), HeapInformationClass, HeapInformation?.getPointer(this), HeapInformationLength, ReturnLength?.getPointer(this)) }

fun VirtualAlloc(lpAddress: CPointer<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt): COpaquePointer? = proc(procs, 16, "KERNEL32.dll", "VirtualAlloc").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpAddress), dwSize.toLong(), flAllocationType.toInt(), flProtect.toInt()).toCPointer<COpaque>()

fun VirtualAlloc(lpAddress: CValuesRef<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt): COpaquePointer? = memScoped { VirtualAlloc(lpAddress?.getPointer(this), dwSize, flAllocationType, flProtect) }

fun VirtualProtect(lpAddress: CPointer<*>?, dwSize: ULong, flNewProtect: UInt, lpflOldProtect: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "VirtualProtect").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpAddress), dwSize.toLong(), flNewProtect.toInt(), address(lpflOldProtect))

fun VirtualProtect(lpAddress: CValuesRef<*>?, dwSize: ULong, flNewProtect: UInt, lpflOldProtect: CValuesRef<*>?): Int = memScoped { VirtualProtect(lpAddress?.getPointer(this), dwSize, flNewProtect, lpflOldProtect?.getPointer(this)) }

fun VirtualFree(lpAddress: CPointer<*>?, dwSize: ULong, dwFreeType: UInt): Int = proc(procs, 18, "KERNEL32.dll", "VirtualFree").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpAddress), dwSize.toLong(), dwFreeType.toInt())

fun VirtualFree(lpAddress: CValuesRef<*>?, dwSize: ULong, dwFreeType: UInt): Int = memScoped { VirtualFree(lpAddress?.getPointer(this), dwSize, dwFreeType) }

fun VirtualQuery(lpAddress: CPointer<*>?, lpBuffer: CPointer<*>?, dwLength: ULong): ULong = proc(procs, 19, "KERNEL32.dll", "VirtualQuery").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpAddress), address(lpBuffer), dwLength.toLong()).toULong()

fun VirtualQuery(lpAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwLength: ULong): ULong = memScoped { VirtualQuery(lpAddress?.getPointer(this), lpBuffer?.getPointer(this), dwLength) }

fun VirtualAllocEx(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt): COpaquePointer? = proc(procs, 20, "KERNEL32.dll", "VirtualAllocEx").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(address(hProcess), address(lpAddress), dwSize.toLong(), flAllocationType.toInt(), flProtect.toInt()).toCPointer<COpaque>()

fun VirtualAllocEx(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt): COpaquePointer? = memScoped { VirtualAllocEx(hProcess?.getPointer(this), lpAddress?.getPointer(this), dwSize, flAllocationType, flProtect) }

fun VirtualProtectEx(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, dwSize: ULong, flNewProtect: UInt, lpflOldProtect: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "VirtualProtectEx").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(lpAddress), dwSize.toLong(), flNewProtect.toInt(), address(lpflOldProtect))

fun VirtualProtectEx(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, dwSize: ULong, flNewProtect: UInt, lpflOldProtect: CValuesRef<*>?): Int = memScoped { VirtualProtectEx(hProcess?.getPointer(this), lpAddress?.getPointer(this), dwSize, flNewProtect, lpflOldProtect?.getPointer(this)) }

fun VirtualQueryEx(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, lpBuffer: CPointer<*>?, dwLength: ULong): ULong = proc(procs, 22, "KERNEL32.dll", "VirtualQueryEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(lpAddress), address(lpBuffer), dwLength.toLong()).toULong()

fun VirtualQueryEx(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwLength: ULong): ULong = memScoped { VirtualQueryEx(hProcess?.getPointer(this), lpAddress?.getPointer(this), lpBuffer?.getPointer(this), dwLength) }

fun CreateFileMappingW(hFile: CPointer<*>?, lpFileMappingAttributes: CPointer<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 23, "KERNEL32.dll", "CreateFileMappingW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Long>>()!!(address(hFile), address(lpFileMappingAttributes), flProtect.toInt(), dwMaximumSizeHigh.toInt(), dwMaximumSizeLow.toInt(), address(lpName)).toCPointer<COpaque>()

fun CreateFileMappingW(hFile: CValuesRef<*>?, lpFileMappingAttributes: CValuesRef<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileMappingW(hFile?.getPointer(this), lpFileMappingAttributes?.getPointer(this), flProtect, dwMaximumSizeHigh, dwMaximumSizeLow, lpName?.getPointer(this)) }

fun OpenFileMappingW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 24, "KERNEL32.dll", "OpenFileMappingW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenFileMappingW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenFileMappingW(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun VirtualFreeEx(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, dwSize: ULong, dwFreeType: UInt): Int = proc(procs, 25, "KERNEL32.dll", "VirtualFreeEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(lpAddress), dwSize.toLong(), dwFreeType.toInt())

fun VirtualFreeEx(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, dwSize: ULong, dwFreeType: UInt): Int = memScoped { VirtualFreeEx(hProcess?.getPointer(this), lpAddress?.getPointer(this), dwSize, dwFreeType) }

fun FlushViewOfFile(lpBaseAddress: CPointer<*>?, dwNumberOfBytesToFlush: ULong): Int = proc(procs, 26, "KERNEL32.dll", "FlushViewOfFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBaseAddress), dwNumberOfBytesToFlush.toLong())

fun FlushViewOfFile(lpBaseAddress: CValuesRef<*>?, dwNumberOfBytesToFlush: ULong): Int = memScoped { FlushViewOfFile(lpBaseAddress?.getPointer(this), dwNumberOfBytesToFlush) }

fun UnmapViewOfFile(lpBaseAddress: CValue<MEMORY_MAPPED_VIEW_ADDRESS>): Int = memScoped { proc(procs, 27, "KERNEL32.dll", "UnmapViewOfFile").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(lpBaseAddress.getPointer(this), sizeOf<MEMORY_MAPPED_VIEW_ADDRESS>())) }

fun GetLargePageMinimum(): ULong = proc(procs, 28, "KERNEL32.dll", "GetLargePageMinimum").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun GetProcessWorkingSetSizeEx(hProcess: CPointer<*>?, lpMinimumWorkingSetSize: CPointer<*>?, lpMaximumWorkingSetSize: CPointer<*>?, Flags: CPointer<*>?): Int = proc(procs, 29, "KERNEL32.dll", "GetProcessWorkingSetSizeEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpMinimumWorkingSetSize), address(lpMaximumWorkingSetSize), address(Flags))

fun GetProcessWorkingSetSizeEx(hProcess: CValuesRef<*>?, lpMinimumWorkingSetSize: CValuesRef<*>?, lpMaximumWorkingSetSize: CValuesRef<*>?, Flags: CValuesRef<*>?): Int = memScoped { GetProcessWorkingSetSizeEx(hProcess?.getPointer(this), lpMinimumWorkingSetSize?.getPointer(this), lpMaximumWorkingSetSize?.getPointer(this), Flags?.getPointer(this)) }

fun SetProcessWorkingSetSizeEx(hProcess: CPointer<*>?, dwMinimumWorkingSetSize: ULong, dwMaximumWorkingSetSize: ULong, Flags: UInt): Int = proc(procs, 30, "KERNEL32.dll", "SetProcessWorkingSetSizeEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), dwMinimumWorkingSetSize.toLong(), dwMaximumWorkingSetSize.toLong(), Flags.toInt())

fun SetProcessWorkingSetSizeEx(hProcess: CValuesRef<*>?, dwMinimumWorkingSetSize: ULong, dwMaximumWorkingSetSize: ULong, Flags: UInt): Int = memScoped { SetProcessWorkingSetSizeEx(hProcess?.getPointer(this), dwMinimumWorkingSetSize, dwMaximumWorkingSetSize, Flags) }

fun VirtualLock(lpAddress: CPointer<*>?, dwSize: ULong): Int = proc(procs, 31, "KERNEL32.dll", "VirtualLock").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpAddress), dwSize.toLong())

fun VirtualLock(lpAddress: CValuesRef<*>?, dwSize: ULong): Int = memScoped { VirtualLock(lpAddress?.getPointer(this), dwSize) }

fun VirtualUnlock(lpAddress: CPointer<*>?, dwSize: ULong): Int = proc(procs, 32, "KERNEL32.dll", "VirtualUnlock").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpAddress), dwSize.toLong())

fun VirtualUnlock(lpAddress: CValuesRef<*>?, dwSize: ULong): Int = memScoped { VirtualUnlock(lpAddress?.getPointer(this), dwSize) }

fun GetWriteWatch(dwFlags: UInt, lpBaseAddress: CPointer<*>?, dwRegionSize: ULong, lpAddresses: CPointer<*>?, lpdwCount: CPointer<*>?, lpdwGranularity: CPointer<*>?): UInt = proc(procs, 33, "KERNEL32.dll", "GetWriteWatch").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpBaseAddress), dwRegionSize.toLong(), address(lpAddresses), address(lpdwCount), address(lpdwGranularity)).toUInt()

fun GetWriteWatch(dwFlags: UInt, lpBaseAddress: CValuesRef<*>?, dwRegionSize: ULong, lpAddresses: CValuesRef<*>?, lpdwCount: CValuesRef<*>?, lpdwGranularity: CValuesRef<*>?): UInt = memScoped { GetWriteWatch(dwFlags, lpBaseAddress?.getPointer(this), dwRegionSize, lpAddresses?.getPointer(this), lpdwCount?.getPointer(this), lpdwGranularity?.getPointer(this)) }

fun ResetWriteWatch(lpBaseAddress: CPointer<*>?, dwRegionSize: ULong): UInt = proc(procs, 34, "KERNEL32.dll", "ResetWriteWatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBaseAddress), dwRegionSize.toLong()).toUInt()

fun ResetWriteWatch(lpBaseAddress: CValuesRef<*>?, dwRegionSize: ULong): UInt = memScoped { ResetWriteWatch(lpBaseAddress?.getPointer(this), dwRegionSize) }

fun CreateMemoryResourceNotification(NotificationType: Int): COpaquePointer? = proc(procs, 35, "KERNEL32.dll", "CreateMemoryResourceNotification").toCPointer<CFunction<(Int) -> Long>>()!!(NotificationType).toCPointer<COpaque>()

fun QueryMemoryResourceNotification(ResourceNotificationHandle: CPointer<*>?, ResourceState: CPointer<*>?): Int = proc(procs, 36, "KERNEL32.dll", "QueryMemoryResourceNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ResourceNotificationHandle), address(ResourceState))

fun QueryMemoryResourceNotification(ResourceNotificationHandle: CValuesRef<*>?, ResourceState: CValuesRef<*>?): Int = memScoped { QueryMemoryResourceNotification(ResourceNotificationHandle?.getPointer(this), ResourceState?.getPointer(this)) }

fun GetSystemFileCacheSize(lpMinimumFileCacheSize: CPointer<*>?, lpMaximumFileCacheSize: CPointer<*>?, lpFlags: CPointer<*>?): Int = proc(procs, 37, "KERNEL32.dll", "GetSystemFileCacheSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpMinimumFileCacheSize), address(lpMaximumFileCacheSize), address(lpFlags))

fun GetSystemFileCacheSize(lpMinimumFileCacheSize: CValuesRef<*>?, lpMaximumFileCacheSize: CValuesRef<*>?, lpFlags: CValuesRef<*>?): Int = memScoped { GetSystemFileCacheSize(lpMinimumFileCacheSize?.getPointer(this), lpMaximumFileCacheSize?.getPointer(this), lpFlags?.getPointer(this)) }

fun SetSystemFileCacheSize(MinimumFileCacheSize: ULong, MaximumFileCacheSize: ULong, Flags: UInt): Int = proc(procs, 38, "KERNEL32.dll", "SetSystemFileCacheSize").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(MinimumFileCacheSize.toLong(), MaximumFileCacheSize.toLong(), Flags.toInt())

fun CreateFileMappingNumaW(hFile: CPointer<*>?, lpFileMappingAttributes: CPointer<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CPointer<*>?, nndPreferred: UInt): COpaquePointer? = proc(procs, 39, "KERNEL32.dll", "CreateFileMappingNumaW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Int) -> Long>>()!!(address(hFile), address(lpFileMappingAttributes), flProtect.toInt(), dwMaximumSizeHigh.toInt(), dwMaximumSizeLow.toInt(), address(lpName), nndPreferred.toInt()).toCPointer<COpaque>()

fun CreateFileMappingNumaW(hFile: CValuesRef<*>?, lpFileMappingAttributes: CValuesRef<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CValuesRef<*>?, nndPreferred: UInt): COpaquePointer? = memScoped { CreateFileMappingNumaW(hFile?.getPointer(this), lpFileMappingAttributes?.getPointer(this), flProtect, dwMaximumSizeHigh, dwMaximumSizeLow, lpName?.getPointer(this), nndPreferred) }

fun PrefetchVirtualMemory(hProcess: CPointer<*>?, NumberOfEntries: ULong, VirtualAddresses: CPointer<*>?, Flags: UInt): Int = proc(procs, 40, "KERNEL32.dll", "PrefetchVirtualMemory").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), NumberOfEntries.toLong(), address(VirtualAddresses), Flags.toInt())

fun PrefetchVirtualMemory(hProcess: CValuesRef<*>?, NumberOfEntries: ULong, VirtualAddresses: CValuesRef<*>?, Flags: UInt): Int = memScoped { PrefetchVirtualMemory(hProcess?.getPointer(this), NumberOfEntries, VirtualAddresses?.getPointer(this), Flags) }

fun CreateFileMappingFromApp(hFile: CPointer<*>?, SecurityAttributes: CPointer<*>?, PageProtection: UInt, MaximumSize: ULong, Name: CPointer<*>?): COpaquePointer? = proc(procs, 41, "KERNEL32.dll", "CreateFileMappingFromApp").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(hFile), address(SecurityAttributes), PageProtection.toInt(), MaximumSize.toLong(), address(Name)).toCPointer<COpaque>()

fun CreateFileMappingFromApp(hFile: CValuesRef<*>?, SecurityAttributes: CValuesRef<*>?, PageProtection: UInt, MaximumSize: ULong, Name: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileMappingFromApp(hFile?.getPointer(this), SecurityAttributes?.getPointer(this), PageProtection, MaximumSize, Name?.getPointer(this)) }

fun UnmapViewOfFileEx(BaseAddress: CValue<MEMORY_MAPPED_VIEW_ADDRESS>, UnmapFlags: UInt): Int = memScoped { proc(procs, 42, "KERNEL32.dll", "UnmapViewOfFileEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(byValue(BaseAddress.getPointer(this), sizeOf<MEMORY_MAPPED_VIEW_ADDRESS>()), UnmapFlags.toInt()) }

fun AllocateUserPhysicalPages(hProcess: CPointer<*>?, NumberOfPages: CPointer<*>?, PageArray: CPointer<*>?): Int = proc(procs, 43, "KERNEL32.dll", "AllocateUserPhysicalPages").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(NumberOfPages), address(PageArray))

fun AllocateUserPhysicalPages(hProcess: CValuesRef<*>?, NumberOfPages: CValuesRef<*>?, PageArray: CValuesRef<*>?): Int = memScoped { AllocateUserPhysicalPages(hProcess?.getPointer(this), NumberOfPages?.getPointer(this), PageArray?.getPointer(this)) }

fun FreeUserPhysicalPages(hProcess: CPointer<*>?, NumberOfPages: CPointer<*>?, PageArray: CPointer<*>?): Int = proc(procs, 44, "KERNEL32.dll", "FreeUserPhysicalPages").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(NumberOfPages), address(PageArray))

fun FreeUserPhysicalPages(hProcess: CValuesRef<*>?, NumberOfPages: CValuesRef<*>?, PageArray: CValuesRef<*>?): Int = memScoped { FreeUserPhysicalPages(hProcess?.getPointer(this), NumberOfPages?.getPointer(this), PageArray?.getPointer(this)) }

fun MapUserPhysicalPages(VirtualAddress: CPointer<*>?, NumberOfPages: ULong, PageArray: CPointer<*>?): Int = proc(procs, 45, "KERNEL32.dll", "MapUserPhysicalPages").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VirtualAddress), NumberOfPages.toLong(), address(PageArray))

fun MapUserPhysicalPages(VirtualAddress: CValuesRef<*>?, NumberOfPages: ULong, PageArray: CValuesRef<*>?): Int = memScoped { MapUserPhysicalPages(VirtualAddress?.getPointer(this), NumberOfPages, PageArray?.getPointer(this)) }

fun AllocateUserPhysicalPagesNuma(hProcess: CPointer<*>?, NumberOfPages: CPointer<*>?, PageArray: CPointer<*>?, nndPreferred: UInt): Int = proc(procs, 46, "KERNEL32.dll", "AllocateUserPhysicalPagesNuma").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(NumberOfPages), address(PageArray), nndPreferred.toInt())

fun AllocateUserPhysicalPagesNuma(hProcess: CValuesRef<*>?, NumberOfPages: CValuesRef<*>?, PageArray: CValuesRef<*>?, nndPreferred: UInt): Int = memScoped { AllocateUserPhysicalPagesNuma(hProcess?.getPointer(this), NumberOfPages?.getPointer(this), PageArray?.getPointer(this), nndPreferred) }

fun VirtualAllocExNuma(hProcess: CPointer<*>?, lpAddress: CPointer<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt, nndPreferred: UInt): COpaquePointer? = proc(procs, 47, "KERNEL32.dll", "VirtualAllocExNuma").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Long>>()!!(address(hProcess), address(lpAddress), dwSize.toLong(), flAllocationType.toInt(), flProtect.toInt(), nndPreferred.toInt()).toCPointer<COpaque>()

fun VirtualAllocExNuma(hProcess: CValuesRef<*>?, lpAddress: CValuesRef<*>?, dwSize: ULong, flAllocationType: UInt, flProtect: UInt, nndPreferred: UInt): COpaquePointer? = memScoped { VirtualAllocExNuma(hProcess?.getPointer(this), lpAddress?.getPointer(this), dwSize, flAllocationType, flProtect, nndPreferred) }

fun GetMemoryErrorHandlingCapabilities(Capabilities: CPointer<*>?): Int = proc(procs, 48, "KERNEL32.dll", "GetMemoryErrorHandlingCapabilities").toCPointer<CFunction<(Long) -> Int>>()!!(address(Capabilities))

fun GetMemoryErrorHandlingCapabilities(Capabilities: CValuesRef<*>?): Int = memScoped { GetMemoryErrorHandlingCapabilities(Capabilities?.getPointer(this)) }

fun RegisterBadMemoryNotification(Callback: CPointer<*>?): COpaquePointer? = proc(procs, 49, "KERNEL32.dll", "RegisterBadMemoryNotification").toCPointer<CFunction<(Long) -> Long>>()!!(address(Callback)).toCPointer<COpaque>()

fun RegisterBadMemoryNotification(Callback: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterBadMemoryNotification(Callback?.getPointer(this)) }

fun UnregisterBadMemoryNotification(RegistrationHandle: CPointer<*>?): Int = proc(procs, 50, "KERNEL32.dll", "UnregisterBadMemoryNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(RegistrationHandle))

fun UnregisterBadMemoryNotification(RegistrationHandle: CValuesRef<*>?): Int = memScoped { UnregisterBadMemoryNotification(RegistrationHandle?.getPointer(this)) }

fun OfferVirtualMemory(VirtualAddress: CPointer<*>?, Size: ULong, Priority: Int): UInt = proc(procs, 51, "KERNEL32.dll", "OfferVirtualMemory").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(VirtualAddress), Size.toLong(), Priority).toUInt()

fun OfferVirtualMemory(VirtualAddress: CValuesRef<*>?, Size: ULong, Priority: Int): UInt = memScoped { OfferVirtualMemory(VirtualAddress?.getPointer(this), Size, Priority) }

fun ReclaimVirtualMemory(VirtualAddress: CPointer<*>?, Size: ULong): UInt = proc(procs, 52, "KERNEL32.dll", "ReclaimVirtualMemory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VirtualAddress), Size.toLong()).toUInt()

fun ReclaimVirtualMemory(VirtualAddress: CValuesRef<*>?, Size: ULong): UInt = memScoped { ReclaimVirtualMemory(VirtualAddress?.getPointer(this), Size) }

fun DiscardVirtualMemory(VirtualAddress: CPointer<*>?, Size: ULong): UInt = proc(procs, 53, "KERNEL32.dll", "DiscardVirtualMemory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VirtualAddress), Size.toLong()).toUInt()

fun DiscardVirtualMemory(VirtualAddress: CValuesRef<*>?, Size: ULong): UInt = memScoped { DiscardVirtualMemory(VirtualAddress?.getPointer(this), Size) }

fun SetProcessValidCallTargets(hProcess: CPointer<*>?, VirtualAddress: CPointer<*>?, RegionSize: ULong, NumberOfOffsets: UInt, OffsetInformation: CPointer<*>?): Int = proc(procs, 54, "api-ms-win-core-memory-l1-1-3.dll", "SetProcessValidCallTargets").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hProcess), address(VirtualAddress), RegionSize.toLong(), NumberOfOffsets.toInt(), address(OffsetInformation))

fun SetProcessValidCallTargets(hProcess: CValuesRef<*>?, VirtualAddress: CValuesRef<*>?, RegionSize: ULong, NumberOfOffsets: UInt, OffsetInformation: CValuesRef<*>?): Int = memScoped { SetProcessValidCallTargets(hProcess?.getPointer(this), VirtualAddress?.getPointer(this), RegionSize, NumberOfOffsets, OffsetInformation?.getPointer(this)) }

fun SetProcessValidCallTargetsForMappedView(Process: CPointer<*>?, VirtualAddress: CPointer<*>?, RegionSize: ULong, NumberOfOffsets: UInt, OffsetInformation: CPointer<*>?, Section: CPointer<*>?, ExpectedFileOffset: ULong): Int = proc(procs, 55, "api-ms-win-core-memory-l1-1-7.dll", "SetProcessValidCallTargetsForMappedView").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(Process), address(VirtualAddress), RegionSize.toLong(), NumberOfOffsets.toInt(), address(OffsetInformation), address(Section), ExpectedFileOffset.toLong())

fun SetProcessValidCallTargetsForMappedView(Process: CValuesRef<*>?, VirtualAddress: CValuesRef<*>?, RegionSize: ULong, NumberOfOffsets: UInt, OffsetInformation: CValuesRef<*>?, Section: CValuesRef<*>?, ExpectedFileOffset: ULong): Int = memScoped { SetProcessValidCallTargetsForMappedView(Process?.getPointer(this), VirtualAddress?.getPointer(this), RegionSize, NumberOfOffsets, OffsetInformation?.getPointer(this), Section?.getPointer(this), ExpectedFileOffset) }

fun VirtualAllocFromApp(BaseAddress: CPointer<*>?, Size: ULong, AllocationType: UInt, Protection: UInt): COpaquePointer? = proc(procs, 56, "api-ms-win-core-memory-l1-1-3.dll", "VirtualAllocFromApp").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(BaseAddress), Size.toLong(), AllocationType.toInt(), Protection.toInt()).toCPointer<COpaque>()

fun VirtualAllocFromApp(BaseAddress: CValuesRef<*>?, Size: ULong, AllocationType: UInt, Protection: UInt): COpaquePointer? = memScoped { VirtualAllocFromApp(BaseAddress?.getPointer(this), Size, AllocationType, Protection) }

fun VirtualProtectFromApp(Address: CPointer<*>?, Size: ULong, NewProtection: UInt, OldProtection: CPointer<*>?): Int = proc(procs, 57, "api-ms-win-core-memory-l1-1-3.dll", "VirtualProtectFromApp").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Address), Size.toLong(), NewProtection.toInt(), address(OldProtection))

fun VirtualProtectFromApp(Address: CValuesRef<*>?, Size: ULong, NewProtection: UInt, OldProtection: CValuesRef<*>?): Int = memScoped { VirtualProtectFromApp(Address?.getPointer(this), Size, NewProtection, OldProtection?.getPointer(this)) }

fun OpenFileMappingFromApp(DesiredAccess: UInt, InheritHandle: Int, Name: CPointer<*>?): COpaquePointer? = proc(procs, 58, "api-ms-win-core-memory-l1-1-3.dll", "OpenFileMappingFromApp").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(DesiredAccess.toInt(), InheritHandle, address(Name)).toCPointer<COpaque>()

fun OpenFileMappingFromApp(DesiredAccess: UInt, InheritHandle: Int, Name: CValuesRef<*>?): COpaquePointer? = memScoped { OpenFileMappingFromApp(DesiredAccess, InheritHandle, Name?.getPointer(this)) }

fun QueryVirtualMemoryInformation(Process: CPointer<*>?, VirtualAddress: CPointer<*>?, MemoryInformationClass: Int, MemoryInformation: CPointer<*>?, MemoryInformationSize: ULong, ReturnSize: CPointer<*>?): Int = proc(procs, 59, "api-ms-win-core-memory-l1-1-4.dll", "QueryVirtualMemoryInformation").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(Process), address(VirtualAddress), MemoryInformationClass, address(MemoryInformation), MemoryInformationSize.toLong(), address(ReturnSize))

fun QueryVirtualMemoryInformation(Process: CValuesRef<*>?, VirtualAddress: CValuesRef<*>?, MemoryInformationClass: Int, MemoryInformation: CValuesRef<*>?, MemoryInformationSize: ULong, ReturnSize: CValuesRef<*>?): Int = memScoped { QueryVirtualMemoryInformation(Process?.getPointer(this), VirtualAddress?.getPointer(this), MemoryInformationClass, MemoryInformation?.getPointer(this), MemoryInformationSize, ReturnSize?.getPointer(this)) }

fun UnmapViewOfFile2(Process: CPointer<*>?, BaseAddress: CValue<MEMORY_MAPPED_VIEW_ADDRESS>, UnmapFlags: UInt): Int = memScoped { proc(procs, 60, "api-ms-win-core-memory-l1-1-5.dll", "UnmapViewOfFile2").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Process), byValue(BaseAddress.getPointer(this), sizeOf<MEMORY_MAPPED_VIEW_ADDRESS>()), UnmapFlags.toInt()) }

fun UnmapViewOfFile2(Process: CValuesRef<*>?, BaseAddress: CValue<MEMORY_MAPPED_VIEW_ADDRESS>, UnmapFlags: UInt): Int = memScoped { UnmapViewOfFile2(Process?.getPointer(this), BaseAddress, UnmapFlags) }

fun VirtualUnlockEx(Process: CPointer<*>?, Address: CPointer<*>?, Size: ULong): Int = proc(procs, 61, "api-ms-win-core-memory-l1-1-5.dll", "VirtualUnlockEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Process), address(Address), Size.toLong())

fun VirtualUnlockEx(Process: CValuesRef<*>?, Address: CValuesRef<*>?, Size: ULong): Int = memScoped { VirtualUnlockEx(Process?.getPointer(this), Address?.getPointer(this), Size) }

fun VirtualAlloc2(Process: CPointer<*>?, BaseAddress: CPointer<*>?, Size: ULong, AllocationType: UInt, PageProtection: UInt, ExtendedParameters: CPointer<*>?, ParameterCount: UInt): COpaquePointer? = proc(procs, 62, "api-ms-win-core-memory-l1-1-6.dll", "VirtualAlloc2").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Long>>()!!(address(Process), address(BaseAddress), Size.toLong(), AllocationType.toInt(), PageProtection.toInt(), address(ExtendedParameters), ParameterCount.toInt()).toCPointer<COpaque>()

fun VirtualAlloc2(Process: CValuesRef<*>?, BaseAddress: CValuesRef<*>?, Size: ULong, AllocationType: UInt, PageProtection: UInt, ExtendedParameters: CValuesRef<*>?, ParameterCount: UInt): COpaquePointer? = memScoped { VirtualAlloc2(Process?.getPointer(this), BaseAddress?.getPointer(this), Size, AllocationType, PageProtection, ExtendedParameters?.getPointer(this), ParameterCount) }

fun VirtualAlloc2FromApp(Process: CPointer<*>?, BaseAddress: CPointer<*>?, Size: ULong, AllocationType: UInt, PageProtection: UInt, ExtendedParameters: CPointer<*>?, ParameterCount: UInt): COpaquePointer? = proc(procs, 63, "api-ms-win-core-memory-l1-1-6.dll", "VirtualAlloc2FromApp").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Long>>()!!(address(Process), address(BaseAddress), Size.toLong(), AllocationType.toInt(), PageProtection.toInt(), address(ExtendedParameters), ParameterCount.toInt()).toCPointer<COpaque>()

fun VirtualAlloc2FromApp(Process: CValuesRef<*>?, BaseAddress: CValuesRef<*>?, Size: ULong, AllocationType: UInt, PageProtection: UInt, ExtendedParameters: CValuesRef<*>?, ParameterCount: UInt): COpaquePointer? = memScoped { VirtualAlloc2FromApp(Process?.getPointer(this), BaseAddress?.getPointer(this), Size, AllocationType, PageProtection, ExtendedParameters?.getPointer(this), ParameterCount) }

fun CreateFileMapping2(File: CPointer<*>?, SecurityAttributes: CPointer<*>?, DesiredAccess: UInt, PageProtection: UInt, AllocationAttributes: UInt, MaximumSize: ULong, Name: CPointer<*>?, ExtendedParameters: CPointer<*>?, ParameterCount: UInt): COpaquePointer? = proc(procs, 64, "api-ms-win-core-memory-l1-1-7.dll", "CreateFileMapping2").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Int) -> Long>>()!!(address(File), address(SecurityAttributes), DesiredAccess.toInt(), PageProtection.toInt(), AllocationAttributes.toInt(), MaximumSize.toLong(), address(Name), address(ExtendedParameters), ParameterCount.toInt()).toCPointer<COpaque>()

fun CreateFileMapping2(File: CValuesRef<*>?, SecurityAttributes: CValuesRef<*>?, DesiredAccess: UInt, PageProtection: UInt, AllocationAttributes: UInt, MaximumSize: ULong, Name: CValuesRef<*>?, ExtendedParameters: CValuesRef<*>?, ParameterCount: UInt): COpaquePointer? = memScoped { CreateFileMapping2(File?.getPointer(this), SecurityAttributes?.getPointer(this), DesiredAccess, PageProtection, AllocationAttributes, MaximumSize, Name?.getPointer(this), ExtendedParameters?.getPointer(this), ParameterCount) }

fun AllocateUserPhysicalPages2(ObjectHandle: CPointer<*>?, NumberOfPages: CPointer<*>?, PageArray: CPointer<*>?, ExtendedParameters: CPointer<*>?, ExtendedParameterCount: UInt): Int = proc(procs, 65, "api-ms-win-core-memory-l1-1-8.dll", "AllocateUserPhysicalPages2").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(ObjectHandle), address(NumberOfPages), address(PageArray), address(ExtendedParameters), ExtendedParameterCount.toInt())

fun AllocateUserPhysicalPages2(ObjectHandle: CValuesRef<*>?, NumberOfPages: CValuesRef<*>?, PageArray: CValuesRef<*>?, ExtendedParameters: CValuesRef<*>?, ExtendedParameterCount: UInt): Int = memScoped { AllocateUserPhysicalPages2(ObjectHandle?.getPointer(this), NumberOfPages?.getPointer(this), PageArray?.getPointer(this), ExtendedParameters?.getPointer(this), ExtendedParameterCount) }

fun OpenDedicatedMemoryPartition(Partition: CPointer<*>?, DedicatedMemoryTypeId: ULong, DesiredAccess: UInt, InheritHandle: Int): COpaquePointer? = proc(procs, 66, "api-ms-win-core-memory-l1-1-8.dll", "OpenDedicatedMemoryPartition").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(Partition), DedicatedMemoryTypeId.toLong(), DesiredAccess.toInt(), InheritHandle).toCPointer<COpaque>()

fun OpenDedicatedMemoryPartition(Partition: CValuesRef<*>?, DedicatedMemoryTypeId: ULong, DesiredAccess: UInt, InheritHandle: Int): COpaquePointer? = memScoped { OpenDedicatedMemoryPartition(Partition?.getPointer(this), DedicatedMemoryTypeId, DesiredAccess, InheritHandle) }

fun QueryPartitionInformation(Partition: CPointer<*>?, PartitionInformationClass: Int, PartitionInformation: CPointer<*>?, PartitionInformationLength: UInt): Int = proc(procs, 67, "api-ms-win-core-memory-l1-1-8.dll", "QueryPartitionInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(Partition), PartitionInformationClass, address(PartitionInformation), PartitionInformationLength.toInt())

fun QueryPartitionInformation(Partition: CValuesRef<*>?, PartitionInformationClass: Int, PartitionInformation: CValuesRef<*>?, PartitionInformationLength: UInt): Int = memScoped { QueryPartitionInformation(Partition?.getPointer(this), PartitionInformationClass, PartitionInformation?.getPointer(this), PartitionInformationLength) }

fun GetNumaNodeMemoryClosestInitiatorNode(TargetNodeNumber: UShort, InitiatorNodeNumber: CPointer<*>?): Int = proc(procs, 68, "api-ms-win-core-memory-l1-1-9.dll", "GetNumaNodeMemoryClosestInitiatorNode").toCPointer<CFunction<(Int, Long) -> Int>>()!!(TargetNodeNumber.toInt(), address(InitiatorNodeNumber))

fun GetNumaNodeMemoryClosestInitiatorNode(TargetNodeNumber: UShort, InitiatorNodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaNodeMemoryClosestInitiatorNode(TargetNodeNumber, InitiatorNodeNumber?.getPointer(this)) }

fun GetNumaNodeMemoryReadLatency(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Latency: CPointer<*>?): Int = proc(procs, 69, "api-ms-win-core-memory-l1-1-9.dll", "GetNumaNodeMemoryReadLatency").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(TargetNodeNumber.toInt(), InitiatorNodeNumber.toInt(), address(Latency))

fun GetNumaNodeMemoryReadLatency(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Latency: CValuesRef<*>?): Int = memScoped { GetNumaNodeMemoryReadLatency(TargetNodeNumber, InitiatorNodeNumber, Latency?.getPointer(this)) }

fun GetNumaNodeMemoryWriteLatency(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Latency: CPointer<*>?): Int = proc(procs, 70, "api-ms-win-core-memory-l1-1-9.dll", "GetNumaNodeMemoryWriteLatency").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(TargetNodeNumber.toInt(), InitiatorNodeNumber.toInt(), address(Latency))

fun GetNumaNodeMemoryWriteLatency(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Latency: CValuesRef<*>?): Int = memScoped { GetNumaNodeMemoryWriteLatency(TargetNodeNumber, InitiatorNodeNumber, Latency?.getPointer(this)) }

fun GetNumaNodeMemoryReadBandwidth(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Bandwidth: CPointer<*>?): Int = proc(procs, 71, "api-ms-win-core-memory-l1-1-9.dll", "GetNumaNodeMemoryReadBandwidth").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(TargetNodeNumber.toInt(), InitiatorNodeNumber.toInt(), address(Bandwidth))

fun GetNumaNodeMemoryReadBandwidth(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Bandwidth: CValuesRef<*>?): Int = memScoped { GetNumaNodeMemoryReadBandwidth(TargetNodeNumber, InitiatorNodeNumber, Bandwidth?.getPointer(this)) }

fun GetNumaNodeMemoryWriteBandwidth(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Bandwidth: CPointer<*>?): Int = proc(procs, 72, "api-ms-win-core-memory-l1-1-9.dll", "GetNumaNodeMemoryWriteBandwidth").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(TargetNodeNumber.toInt(), InitiatorNodeNumber.toInt(), address(Bandwidth))

fun GetNumaNodeMemoryWriteBandwidth(TargetNodeNumber: UShort, InitiatorNodeNumber: UShort, Bandwidth: CValuesRef<*>?): Int = memScoped { GetNumaNodeMemoryWriteBandwidth(TargetNodeNumber, InitiatorNodeNumber, Bandwidth?.getPointer(this)) }

fun RtlCompareMemory(Source1: CPointer<*>?, Source2: CPointer<*>?, Length: ULong): ULong = proc(procs, 73, "KERNEL32.dll", "RtlCompareMemory").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(Source1), address(Source2), Length.toLong()).toULong()

fun RtlCompareMemory(Source1: CValuesRef<*>?, Source2: CValuesRef<*>?, Length: ULong): ULong = memScoped { RtlCompareMemory(Source1?.getPointer(this), Source2?.getPointer(this), Length) }

fun RtlCrc32(Buffer: CPointer<*>?, Size: ULong, InitialCrc: UInt): UInt = proc(procs, 74, "ntdll.dll", "RtlCrc32").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Buffer), Size.toLong(), InitialCrc.toInt()).toUInt()

fun RtlCrc32(Buffer: CValuesRef<*>?, Size: ULong, InitialCrc: UInt): UInt = memScoped { RtlCrc32(Buffer?.getPointer(this), Size, InitialCrc) }

fun RtlCrc64(Buffer: CPointer<*>?, Size: ULong, InitialCrc: ULong): ULong = proc(procs, 75, "ntdll.dll", "RtlCrc64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(Buffer), Size.toLong(), InitialCrc.toLong()).toULong()

fun RtlCrc64(Buffer: CValuesRef<*>?, Size: ULong, InitialCrc: ULong): ULong = memScoped { RtlCrc64(Buffer?.getPointer(this), Size, InitialCrc) }

fun RtlIsZeroMemory(Buffer: CPointer<*>?, Length: ULong): UByte = proc(procs, 76, "ntdll.dll", "RtlIsZeroMemory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Buffer), Length.toLong()).toUByte()

fun RtlIsZeroMemory(Buffer: CValuesRef<*>?, Length: ULong): UByte = memScoped { RtlIsZeroMemory(Buffer?.getPointer(this), Length) }

fun GlobalAlloc(uFlags: UInt, dwBytes: ULong): COpaquePointer? = proc(procs, 77, "KERNEL32.dll", "GlobalAlloc").toCPointer<CFunction<(Int, Long) -> Long>>()!!(uFlags.toInt(), dwBytes.toLong()).toCPointer<COpaque>()

fun GlobalReAlloc(hMem: CPointer<*>?, dwBytes: ULong, uFlags: UInt): COpaquePointer? = proc(procs, 78, "KERNEL32.dll", "GlobalReAlloc").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hMem), dwBytes.toLong(), uFlags.toInt()).toCPointer<COpaque>()

fun GlobalReAlloc(hMem: CValuesRef<*>?, dwBytes: ULong, uFlags: UInt): COpaquePointer? = memScoped { GlobalReAlloc(hMem?.getPointer(this), dwBytes, uFlags) }

fun GlobalSize(hMem: CPointer<*>?): ULong = proc(procs, 79, "KERNEL32.dll", "GlobalSize").toCPointer<CFunction<(Long) -> Long>>()!!(address(hMem)).toULong()

fun GlobalSize(hMem: CValuesRef<*>?): ULong = memScoped { GlobalSize(hMem?.getPointer(this)) }

fun GlobalUnlock(hMem: CPointer<*>?): Int = proc(procs, 80, "KERNEL32.dll", "GlobalUnlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMem))

fun GlobalUnlock(hMem: CValuesRef<*>?): Int = memScoped { GlobalUnlock(hMem?.getPointer(this)) }

fun GlobalLock(hMem: CPointer<*>?): COpaquePointer? = proc(procs, 81, "KERNEL32.dll", "GlobalLock").toCPointer<CFunction<(Long) -> Long>>()!!(address(hMem)).toCPointer<COpaque>()

fun GlobalLock(hMem: CValuesRef<*>?): COpaquePointer? = memScoped { GlobalLock(hMem?.getPointer(this)) }

fun GlobalFlags(hMem: CPointer<*>?): UInt = proc(procs, 82, "KERNEL32.dll", "GlobalFlags").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMem)).toUInt()

fun GlobalFlags(hMem: CValuesRef<*>?): UInt = memScoped { GlobalFlags(hMem?.getPointer(this)) }

fun GlobalHandle(pMem: CPointer<*>?): COpaquePointer? = proc(procs, 83, "KERNEL32.dll", "GlobalHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(pMem)).toCPointer<COpaque>()

fun GlobalHandle(pMem: CValuesRef<*>?): COpaquePointer? = memScoped { GlobalHandle(pMem?.getPointer(this)) }

fun LocalAlloc(uFlags: UInt, uBytes: ULong): COpaquePointer? = proc(procs, 84, "KERNEL32.dll", "LocalAlloc").toCPointer<CFunction<(Int, Long) -> Long>>()!!(uFlags.toInt(), uBytes.toLong()).toCPointer<COpaque>()

fun LocalReAlloc(hMem: CPointer<*>?, uBytes: ULong, uFlags: UInt): COpaquePointer? = proc(procs, 85, "KERNEL32.dll", "LocalReAlloc").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hMem), uBytes.toLong(), uFlags.toInt()).toCPointer<COpaque>()

fun LocalReAlloc(hMem: CValuesRef<*>?, uBytes: ULong, uFlags: UInt): COpaquePointer? = memScoped { LocalReAlloc(hMem?.getPointer(this), uBytes, uFlags) }

fun LocalLock(hMem: CPointer<*>?): COpaquePointer? = proc(procs, 86, "KERNEL32.dll", "LocalLock").toCPointer<CFunction<(Long) -> Long>>()!!(address(hMem)).toCPointer<COpaque>()

fun LocalLock(hMem: CValuesRef<*>?): COpaquePointer? = memScoped { LocalLock(hMem?.getPointer(this)) }

fun LocalHandle(pMem: CPointer<*>?): COpaquePointer? = proc(procs, 87, "KERNEL32.dll", "LocalHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(pMem)).toCPointer<COpaque>()

fun LocalHandle(pMem: CValuesRef<*>?): COpaquePointer? = memScoped { LocalHandle(pMem?.getPointer(this)) }

fun LocalUnlock(hMem: CPointer<*>?): Int = proc(procs, 88, "KERNEL32.dll", "LocalUnlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMem))

fun LocalUnlock(hMem: CValuesRef<*>?): Int = memScoped { LocalUnlock(hMem?.getPointer(this)) }

fun LocalSize(hMem: CPointer<*>?): ULong = proc(procs, 89, "KERNEL32.dll", "LocalSize").toCPointer<CFunction<(Long) -> Long>>()!!(address(hMem)).toULong()

fun LocalSize(hMem: CValuesRef<*>?): ULong = memScoped { LocalSize(hMem?.getPointer(this)) }

fun LocalFlags(hMem: CPointer<*>?): UInt = proc(procs, 90, "KERNEL32.dll", "LocalFlags").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMem)).toUInt()

fun LocalFlags(hMem: CValuesRef<*>?): UInt = memScoped { LocalFlags(hMem?.getPointer(this)) }

fun CreateFileMappingA(hFile: CPointer<*>?, lpFileMappingAttributes: CPointer<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 91, "KERNEL32.dll", "CreateFileMappingA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Long>>()!!(address(hFile), address(lpFileMappingAttributes), flProtect.toInt(), dwMaximumSizeHigh.toInt(), dwMaximumSizeLow.toInt(), address(lpName)).toCPointer<COpaque>()

fun CreateFileMappingA(hFile: CValuesRef<*>?, lpFileMappingAttributes: CValuesRef<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileMappingA(hFile?.getPointer(this), lpFileMappingAttributes?.getPointer(this), flProtect, dwMaximumSizeHigh, dwMaximumSizeLow, lpName?.getPointer(this)) }

fun CreateFileMappingNumaA(hFile: CPointer<*>?, lpFileMappingAttributes: CPointer<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CPointer<*>?, nndPreferred: UInt): COpaquePointer? = proc(procs, 92, "KERNEL32.dll", "CreateFileMappingNumaA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Int) -> Long>>()!!(address(hFile), address(lpFileMappingAttributes), flProtect.toInt(), dwMaximumSizeHigh.toInt(), dwMaximumSizeLow.toInt(), address(lpName), nndPreferred.toInt()).toCPointer<COpaque>()

fun CreateFileMappingNumaA(hFile: CValuesRef<*>?, lpFileMappingAttributes: CValuesRef<*>?, flProtect: UInt, dwMaximumSizeHigh: UInt, dwMaximumSizeLow: UInt, lpName: CValuesRef<*>?, nndPreferred: UInt): COpaquePointer? = memScoped { CreateFileMappingNumaA(hFile?.getPointer(this), lpFileMappingAttributes?.getPointer(this), flProtect, dwMaximumSizeHigh, dwMaximumSizeLow, lpName?.getPointer(this), nndPreferred) }

fun OpenFileMappingA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 93, "KERNEL32.dll", "OpenFileMappingA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenFileMappingA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenFileMappingA(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun IsBadReadPtr(lp: CPointer<*>?, ucb: ULong): Int = proc(procs, 94, "KERNEL32.dll", "IsBadReadPtr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lp), ucb.toLong())

fun IsBadReadPtr(lp: CValuesRef<*>?, ucb: ULong): Int = memScoped { IsBadReadPtr(lp?.getPointer(this), ucb) }

fun IsBadWritePtr(lp: CPointer<*>?, ucb: ULong): Int = proc(procs, 95, "KERNEL32.dll", "IsBadWritePtr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lp), ucb.toLong())

fun IsBadWritePtr(lp: CValuesRef<*>?, ucb: ULong): Int = memScoped { IsBadWritePtr(lp?.getPointer(this), ucb) }

fun IsBadCodePtr(lpfn: CPointer<*>?): Int = proc(procs, 96, "KERNEL32.dll", "IsBadCodePtr").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpfn))

fun IsBadCodePtr(lpfn: CValuesRef<*>?): Int = memScoped { IsBadCodePtr(lpfn?.getPointer(this)) }

fun IsBadStringPtrA(lpsz: CPointer<*>?, ucchMax: ULong): Int = proc(procs, 97, "KERNEL32.dll", "IsBadStringPtrA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpsz), ucchMax.toLong())

fun IsBadStringPtrA(lpsz: CValuesRef<*>?, ucchMax: ULong): Int = memScoped { IsBadStringPtrA(lpsz?.getPointer(this), ucchMax) }

fun IsBadStringPtrW(lpsz: CPointer<*>?, ucchMax: ULong): Int = proc(procs, 98, "KERNEL32.dll", "IsBadStringPtrW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpsz), ucchMax.toLong())

fun IsBadStringPtrW(lpsz: CValuesRef<*>?, ucchMax: ULong): Int = memScoped { IsBadStringPtrW(lpsz?.getPointer(this), ucchMax) }

fun MapUserPhysicalPagesScatter(VirtualAddresses: CPointer<*>?, NumberOfPages: ULong, PageArray: CPointer<*>?): Int = proc(procs, 99, "KERNEL32.dll", "MapUserPhysicalPagesScatter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VirtualAddresses), NumberOfPages.toLong(), address(PageArray))

fun MapUserPhysicalPagesScatter(VirtualAddresses: CValuesRef<*>?, NumberOfPages: ULong, PageArray: CValuesRef<*>?): Int = memScoped { MapUserPhysicalPagesScatter(VirtualAddresses?.getPointer(this), NumberOfPages, PageArray?.getPointer(this)) }

fun AddSecureMemoryCacheCallback(pfnCallBack: CPointer<*>?): Int = proc(procs, 100, "KERNEL32.dll", "AddSecureMemoryCacheCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfnCallBack))

fun AddSecureMemoryCacheCallback(pfnCallBack: CValuesRef<*>?): Int = memScoped { AddSecureMemoryCacheCallback(pfnCallBack?.getPointer(this)) }

fun RemoveSecureMemoryCacheCallback(pfnCallBack: CPointer<*>?): Int = proc(procs, 101, "KERNEL32.dll", "RemoveSecureMemoryCacheCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfnCallBack))

fun RemoveSecureMemoryCacheCallback(pfnCallBack: CValuesRef<*>?): Int = memScoped { RemoveSecureMemoryCacheCallback(pfnCallBack?.getPointer(this)) }

typealias AtlThunkData_t = Long

class CFG_CALL_TARGET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias FILE_MAP = UInt

const val FILE_MAP_WRITE: UInt = 0x2u

const val FILE_MAP_READ: UInt = 0x4u

const val FILE_MAP_ALL_ACCESS: UInt = 0xf001fu

const val FILE_MAP_EXECUTE: UInt = 0x20u

const val FILE_MAP_COPY: UInt = 0x1u

const val FILE_MAP_RESERVE: UInt = 0x80000000u

const val FILE_MAP_TARGETS_INVALID: UInt = 0x40000000u

const val FILE_MAP_LARGE_PAGES: UInt = 0x20000000u

typealias GLOBAL_ALLOC_FLAGS = UInt

const val GHND: UInt = 0x42u

const val GMEM_FIXED: UInt = 0x0u

const val GMEM_MOVEABLE: UInt = 0x2u

const val GMEM_ZEROINIT: UInt = 0x40u

const val GPTR: UInt = 0x40u

typealias HEAP_FLAGS = UInt

const val HEAP_NONE: UInt = 0x0u

const val HEAP_NO_SERIALIZE: UInt = 0x1u

const val HEAP_GROWABLE: UInt = 0x2u

const val HEAP_GENERATE_EXCEPTIONS: UInt = 0x4u

const val HEAP_ZERO_MEMORY: UInt = 0x8u

const val HEAP_REALLOC_IN_PLACE_ONLY: UInt = 0x10u

const val HEAP_TAIL_CHECKING_ENABLED: UInt = 0x20u

const val HEAP_FREE_CHECKING_ENABLED: UInt = 0x40u

const val HEAP_DISABLE_COALESCE_ON_FREE: UInt = 0x80u

const val HEAP_CREATE_ALIGN_16: UInt = 0x10000u

const val HEAP_CREATE_ENABLE_TRACING: UInt = 0x20000u

const val HEAP_CREATE_ENABLE_EXECUTE: UInt = 0x40000u

const val HEAP_MAXIMUM_TAG: UInt = 0xfffu

const val HEAP_PSEUDO_TAG_FLAG: UInt = 0x8000u

const val HEAP_TAG_SHIFT: UInt = 0x12u

const val HEAP_CREATE_SEGMENT_HEAP: UInt = 0x100u

const val HEAP_CREATE_HARDENED: UInt = 0x200u

typealias HEAP_INFORMATION_CLASS = Int

const val HeapCompatibilityInformation: Int = 0

const val HeapEnableTerminationOnCorruption: Int = 1

const val HeapOptimizeResources: Int = 3

const val HeapTag: Int = 7

const val HeapMemoryUsageInformation: Int = 8

class HEAP_SUMMARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbAllocated: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cbCommitted: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var cbReserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cbMaxReserve: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias LOCAL_ALLOC_FLAGS = UInt

const val LHND: UInt = 0x42u

const val LMEM_FIXED: UInt = 0x0u

const val LMEM_MOVEABLE: UInt = 0x2u

const val LMEM_ZEROINIT: UInt = 0x40u

const val LPTR: UInt = 0x40u

const val NONZEROLHND: UInt = 0x2u

const val NONZEROLPTR: UInt = 0x0u

class MEMORY_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var BaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AllocationBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AllocationProtect: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PartitionId: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var RegionSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Protect: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class MEMORY_BASIC_INFORMATION32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var BaseAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AllocationBase: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AllocationProtect: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RegionSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Protect: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MEMORY_BASIC_INFORMATION64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var BaseAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var AllocationBase: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var AllocationProtect: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var __alignment1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var RegionSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Protect: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var __alignment2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class MEMORY_MAPPED_VIEW_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MEMORY_PARTITION_DEDICATED_MEMORY_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MEMORY_PARTITION_DEDICATED_MEMORY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfInformation: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AttributesOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AttributeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TypeId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias MEMORY_RESOURCE_NOTIFICATION_TYPE = Int

const val LowMemoryResourceNotification: Int = 0

const val HighMemoryResourceNotification: Int = 1

class MEM_ADDRESS_REQUIREMENTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var LowestStartingAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var HighestEndingAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alignment: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias MEM_DEDICATED_ATTRIBUTE_TYPE = Int

const val MemDedicatedAttributeReadBandwidth: Int = 0

const val MemDedicatedAttributeReadLatency: Int = 1

const val MemDedicatedAttributeWriteBandwidth: Int = 2

const val MemDedicatedAttributeWriteLatency: Int = 3

const val MemDedicatedAttributeMax: Int = 4

class MEM_EXTENDED_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ULong64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Pointer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Size: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Handle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ULong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(8L)
}

typealias MEM_EXTENDED_PARAMETER_TYPE = Int

const val MemExtendedParameterInvalidType: Int = 0

const val MemExtendedParameterAddressRequirements: Int = 1

const val MemExtendedParameterNumaNode: Int = 2

const val MemExtendedParameterPartitionHandle: Int = 3

const val MemExtendedParameterUserPhysicalHandle: Int = 4

const val MemExtendedParameterAttributeFlags: Int = 5

const val MemExtendedParameterImageMachine: Int = 6

const val MemExtendedParameterMax: Int = 7

typealias MEM_SECTION_EXTENDED_PARAMETER_TYPE = Int

const val MemSectionExtendedParameterInvalidType: Int = 0

const val MemSectionExtendedParameterUserPhysicalFlags: Int = 1

const val MemSectionExtendedParameterNumaNode: Int = 2

const val MemSectionExtendedParameterSigningLevel: Int = 3

const val MemSectionExtendedParameterAttributeFlags: Int = 4

const val MemSectionExtendedParameterMax: Int = 5

class NUMA_NODE_MEMORY_PERFORMANCE_BANDWIDTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Condition: NUMA_NODE_MEMORY_PERFORMANCE_MEASUREMENT_CONDITION get() = memberAt(0L)
    var Bandwidth: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class NUMA_NODE_MEMORY_PERFORMANCE_LATENCY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Condition: NUMA_NODE_MEMORY_PERFORMANCE_MEASUREMENT_CONDITION get() = memberAt(0L)
    var Latency: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class NUMA_NODE_MEMORY_PERFORMANCE_MEASUREMENT_CONDITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Flags: _Flags_e__Struct get() = memberAt(0L)
    var MinTransferSizeInBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias OFFER_PRIORITY = Int

const val VmOfferPriorityVeryLow: Int = 1

const val VmOfferPriorityLow: Int = 2

const val VmOfferPriorityBelowNormal: Int = 3

const val VmOfferPriorityNormal: Int = 4

typealias PAGE_PROTECTION_FLAGS = UInt

const val PAGE_NOACCESS: UInt = 0x1u

const val PAGE_READONLY: UInt = 0x2u

const val PAGE_READWRITE: UInt = 0x4u

const val PAGE_WRITECOPY: UInt = 0x8u

const val PAGE_EXECUTE: UInt = 0x10u

const val PAGE_EXECUTE_READ: UInt = 0x20u

const val PAGE_EXECUTE_READWRITE: UInt = 0x40u

const val PAGE_EXECUTE_WRITECOPY: UInt = 0x80u

const val PAGE_GUARD: UInt = 0x100u

const val PAGE_NOCACHE: UInt = 0x200u

const val PAGE_WRITECOMBINE: UInt = 0x400u

const val PAGE_GRAPHICS_NOACCESS: UInt = 0x800u

const val PAGE_GRAPHICS_READONLY: UInt = 0x1000u

const val PAGE_GRAPHICS_READWRITE: UInt = 0x2000u

const val PAGE_GRAPHICS_EXECUTE: UInt = 0x4000u

const val PAGE_GRAPHICS_EXECUTE_READ: UInt = 0x8000u

const val PAGE_GRAPHICS_EXECUTE_READWRITE: UInt = 0x10000u

const val PAGE_GRAPHICS_COHERENT: UInt = 0x20000u

const val PAGE_GRAPHICS_NOCACHE: UInt = 0x40000u

const val PAGE_ENCLAVE_THREAD_CONTROL: UInt = 0x80000000u

const val PAGE_REVERT_TO_FILE_MAP: UInt = 0x80000000u

const val PAGE_TARGETS_NO_UPDATE: UInt = 0x40000000u

const val PAGE_TARGETS_INVALID: UInt = 0x40000000u

const val PAGE_ENCLAVE_UNVALIDATED: UInt = 0x20000000u

const val PAGE_ENCLAVE_MASK: UInt = 0x10000000u

const val PAGE_ENCLAVE_DECOMMIT: UInt = 0x10000000u

const val PAGE_ENCLAVE_SS_FIRST: UInt = 0x10000001u

const val PAGE_ENCLAVE_SS_REST: UInt = 0x10000002u

const val SEC_PARTITION_OWNER_HANDLE: UInt = 0x40000u

const val SEC_64K_PAGES: UInt = 0x80000u

const val SEC_FILE: UInt = 0x800000u

const val SEC_IMAGE: UInt = 0x1000000u

const val SEC_PROTECTED_IMAGE: UInt = 0x2000000u

const val SEC_RESERVE: UInt = 0x4000000u

const val SEC_COMMIT: UInt = 0x8000000u

const val SEC_NOCACHE: UInt = 0x10000000u

const val SEC_WRITECOMBINE: UInt = 0x40000000u

const val SEC_LARGE_PAGES: UInt = 0x80000000u

const val SEC_IMAGE_NO_EXECUTE: UInt = 0x11000000u

typealias PAGE_TYPE = UInt

const val MEM_PRIVATE: UInt = 0x20000u

const val MEM_MAPPED: UInt = 0x40000u

const val MEM_IMAGE: UInt = 0x1000000u

class PROCESS_HEAP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Block_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var hMem: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(8L)
        }

        class _Region_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var dwCommittedSize: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwUnCommittedSize: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var lpFirstBlock: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var lpLastBlock: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        val Block: _Block_e__Struct get() = memberAt(0L)
        val Region: _Region_e__Struct get() = memberAt(0L)
    }

    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbOverhead: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var iRegionIndex: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias SECTION_FLAGS = UInt

const val SECTION_ALL_ACCESS: UInt = 0xf001fu

const val SECTION_QUERY: UInt = 0x1u

const val SECTION_MAP_WRITE: UInt = 0x2u

const val SECTION_MAP_READ: UInt = 0x4u

const val SECTION_MAP_EXECUTE: UInt = 0x8u

const val SECTION_EXTEND_SIZE: UInt = 0x10u

const val SECTION_MAP_EXECUTE_EXPLICIT: UInt = 0x20u

typealias SETPROCESSWORKINGSETSIZEEX_FLAGS = UInt

const val QUOTA_LIMITS_HARDWS_MIN_ENABLE: UInt = 0x1u

const val QUOTA_LIMITS_HARDWS_MIN_DISABLE: UInt = 0x2u

const val QUOTA_LIMITS_HARDWS_MAX_ENABLE: UInt = 0x4u

const val QUOTA_LIMITS_HARDWS_MAX_DISABLE: UInt = 0x8u

typealias UNMAP_VIEW_OF_FILE_FLAGS = UInt

const val MEM_UNMAP_NONE: UInt = 0x0u

const val MEM_UNMAP_WITH_TRANSIENT_BOOST: UInt = 0x1u

const val MEM_PRESERVE_PLACEHOLDER: UInt = 0x2u

typealias VIRTUAL_ALLOCATION_TYPE = UInt

const val MEM_COMMIT: UInt = 0x1000u

const val MEM_RESERVE: UInt = 0x2000u

const val MEM_RESET: UInt = 0x80000u

const val MEM_RESET_UNDO: UInt = 0x1000000u

const val MEM_REPLACE_PLACEHOLDER: UInt = 0x4000u

const val MEM_LARGE_PAGES: UInt = 0x20000000u

const val MEM_RESERVE_PLACEHOLDER: UInt = 0x40000u

const val MEM_FREE: UInt = 0x10000u

typealias VIRTUAL_FREE_TYPE = UInt

const val MEM_DECOMMIT: UInt = 0x4000u

const val MEM_RELEASE: UInt = 0x8000u

typealias WIN32_MEMORY_INFORMATION_CLASS = Int

const val MemoryRegionInfo: Int = 0

class WIN32_MEMORY_PARTITION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumaNode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Channel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfNumaNodes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ResidentAvailablePages: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CommittedPages: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var CommitLimit: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var PeakCommitment: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var TotalNumberOfPages: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var AvailablePages: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ZeroPages: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var FreePages: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var StandbyPages: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(88L)
    var MaximumCommitLimit: ULong
        get() = memberAt<ULongVar>(216L).value
        set(value) {
            memberAt<ULongVar>(216L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(224L).value
        set(value) {
            memberAt<ULongVar>(224L).value = value
        }
    var PartitionId: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
}

typealias WIN32_MEMORY_PARTITION_INFORMATION_CLASS = Int

const val MemoryPartitionInfo: Int = 0

const val MemoryPartitionDedicatedMemoryInfo: Int = 1

class WIN32_MEMORY_RANGE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var VirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NumberOfBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WIN32_MEMORY_REGION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var AllocationBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AllocationProtect: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var RegionSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CommitSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

