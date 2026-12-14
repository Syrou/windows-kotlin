@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.toolhelp

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(16)

const val MAX_MODULE_NAME32: UInt = 0xffu

const val HF32_DEFAULT: UInt = 0x1u

const val HF32_SHARED: UInt = 0x2u

fun CreateToolhelp32Snapshot(dwFlags: UInt, th32ProcessID: UInt): COpaquePointer? = proc(procs, 0, "KERNEL32.dll", "CreateToolhelp32Snapshot").toCPointer<CFunction<(Int, Int) -> Long>>()!!(dwFlags.toInt(), th32ProcessID.toInt()).toCPointer<COpaque>()

fun Heap32ListFirst(hSnapshot: CPointer<*>?, lphl: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "Heap32ListFirst").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lphl))

fun Heap32ListFirst(hSnapshot: CValuesRef<*>?, lphl: CValuesRef<*>?): Int = memScoped { Heap32ListFirst(hSnapshot?.getPointer(this), lphl?.getPointer(this)) }

fun Heap32ListNext(hSnapshot: CPointer<*>?, lphl: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "Heap32ListNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lphl))

fun Heap32ListNext(hSnapshot: CValuesRef<*>?, lphl: CValuesRef<*>?): Int = memScoped { Heap32ListNext(hSnapshot?.getPointer(this), lphl?.getPointer(this)) }

fun Heap32First(lphe: CPointer<*>?, th32ProcessID: UInt, th32HeapID: ULong): Int = proc(procs, 3, "KERNEL32.dll", "Heap32First").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lphe), th32ProcessID.toInt(), th32HeapID.toLong())

fun Heap32First(lphe: CValuesRef<*>?, th32ProcessID: UInt, th32HeapID: ULong): Int = memScoped { Heap32First(lphe?.getPointer(this), th32ProcessID, th32HeapID) }

fun Heap32Next(lphe: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "Heap32Next").toCPointer<CFunction<(Long) -> Int>>()!!(address(lphe))

fun Heap32Next(lphe: CValuesRef<*>?): Int = memScoped { Heap32Next(lphe?.getPointer(this)) }

fun Toolhelp32ReadProcessMemory(th32ProcessID: UInt, lpBaseAddress: CPointer<*>?, lpBuffer: CPointer<*>?, cbRead: ULong, lpNumberOfBytesRead: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "Toolhelp32ReadProcessMemory").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(th32ProcessID.toInt(), address(lpBaseAddress), address(lpBuffer), cbRead.toLong(), address(lpNumberOfBytesRead))

fun Toolhelp32ReadProcessMemory(th32ProcessID: UInt, lpBaseAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, cbRead: ULong, lpNumberOfBytesRead: CValuesRef<*>?): Int = memScoped { Toolhelp32ReadProcessMemory(th32ProcessID, lpBaseAddress?.getPointer(this), lpBuffer?.getPointer(this), cbRead, lpNumberOfBytesRead?.getPointer(this)) }

fun Process32FirstW(hSnapshot: CPointer<*>?, lppe: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "Process32FirstW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lppe))

fun Process32FirstW(hSnapshot: CValuesRef<*>?, lppe: CValuesRef<*>?): Int = memScoped { Process32FirstW(hSnapshot?.getPointer(this), lppe?.getPointer(this)) }

fun Process32NextW(hSnapshot: CPointer<*>?, lppe: CPointer<*>?): Int = proc(procs, 7, "KERNEL32.dll", "Process32NextW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lppe))

fun Process32NextW(hSnapshot: CValuesRef<*>?, lppe: CValuesRef<*>?): Int = memScoped { Process32NextW(hSnapshot?.getPointer(this), lppe?.getPointer(this)) }

fun Process32First(hSnapshot: CPointer<*>?, lppe: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "Process32First").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lppe))

fun Process32First(hSnapshot: CValuesRef<*>?, lppe: CValuesRef<*>?): Int = memScoped { Process32First(hSnapshot?.getPointer(this), lppe?.getPointer(this)) }

fun Process32Next(hSnapshot: CPointer<*>?, lppe: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "Process32Next").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lppe))

fun Process32Next(hSnapshot: CValuesRef<*>?, lppe: CValuesRef<*>?): Int = memScoped { Process32Next(hSnapshot?.getPointer(this), lppe?.getPointer(this)) }

fun Thread32First(hSnapshot: CPointer<*>?, lpte: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "Thread32First").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpte))

fun Thread32First(hSnapshot: CValuesRef<*>?, lpte: CValuesRef<*>?): Int = memScoped { Thread32First(hSnapshot?.getPointer(this), lpte?.getPointer(this)) }

fun Thread32Next(hSnapshot: CPointer<*>?, lpte: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "Thread32Next").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpte))

fun Thread32Next(hSnapshot: CValuesRef<*>?, lpte: CValuesRef<*>?): Int = memScoped { Thread32Next(hSnapshot?.getPointer(this), lpte?.getPointer(this)) }

fun Module32FirstW(hSnapshot: CPointer<*>?, lpme: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "Module32FirstW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpme))

fun Module32FirstW(hSnapshot: CValuesRef<*>?, lpme: CValuesRef<*>?): Int = memScoped { Module32FirstW(hSnapshot?.getPointer(this), lpme?.getPointer(this)) }

fun Module32NextW(hSnapshot: CPointer<*>?, lpme: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "Module32NextW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpme))

fun Module32NextW(hSnapshot: CValuesRef<*>?, lpme: CValuesRef<*>?): Int = memScoped { Module32NextW(hSnapshot?.getPointer(this), lpme?.getPointer(this)) }

fun Module32First(hSnapshot: CPointer<*>?, lpme: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "Module32First").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpme))

fun Module32First(hSnapshot: CValuesRef<*>?, lpme: CValuesRef<*>?): Int = memScoped { Module32First(hSnapshot?.getPointer(this), lpme?.getPointer(this)) }

fun Module32Next(hSnapshot: CPointer<*>?, lpme: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "Module32Next").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSnapshot), address(lpme))

fun Module32Next(hSnapshot: CValuesRef<*>?, lpme: CValuesRef<*>?): Int = memScoped { Module32Next(hSnapshot?.getPointer(this), lpme?.getPointer(this)) }

typealias CREATE_TOOLHELP_SNAPSHOT_FLAGS = UInt

const val TH32CS_INHERIT: UInt = 0x80000000u

const val TH32CS_SNAPALL: UInt = 0xfu

const val TH32CS_SNAPHEAPLIST: UInt = 0x1u

const val TH32CS_SNAPMODULE: UInt = 0x8u

const val TH32CS_SNAPMODULE32: UInt = 0x10u

const val TH32CS_SNAPPROCESS: UInt = 0x2u

const val TH32CS_SNAPTHREAD: UInt = 0x4u

class HEAPENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwBlockSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwLockCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwResvd: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var th32HeapID: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

typealias HEAPENTRY32_FLAGS = UInt

const val LF32_FIXED: UInt = 0x1u

const val LF32_FREE: UInt = 0x2u

const val LF32_MOVEABLE: UInt = 0x4u

class HEAPLIST32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var th32HeapID: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MODULEENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var th32ModuleID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var GlblcntUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProccntUsage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var modBaseAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var modBaseSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val szModule: CPointer<ByteVar> get() = arrayMemberAt(48L)
    val szExePath: CPointer<ByteVar> get() = arrayMemberAt(304L)
}

class MODULEENTRY32W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var th32ModuleID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var GlblcntUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProccntUsage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var modBaseAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var modBaseSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val szModule: CPointer<UShortVar> get() = arrayMemberAt(48L)
    val szExePath: CPointer<UShortVar> get() = arrayMemberAt(560L)
}

class PROCESSENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(304, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cntUsage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var th32DefaultHeapID: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var th32ModuleID: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cntThreads: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var th32ParentProcessID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pcPriClassBase: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szExeFile: CPointer<ByteVar> get() = arrayMemberAt(44L)
}

class PROCESSENTRY32W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cntUsage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th32ProcessID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var th32DefaultHeapID: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var th32ModuleID: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cntThreads: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var th32ParentProcessID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pcPriClassBase: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szExeFile: CPointer<UShortVar> get() = arrayMemberAt(44L)
}

class THREADENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cntUsage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th32ThreadID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var th32OwnerProcessID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var tpBasePri: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tpDeltaPri: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

