@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.clrprofiling

import kotlinx.cinterop.*
import windows.runtime.*

class COR_DEBUG_IL_TO_NATIVE_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ilOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nativeStartOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nativeEndOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class COR_IL_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var oldOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var newOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fAccurate: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class COR_PRF_ASSEMBLY_REFERENCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pbPublicKeyOrToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbPublicKeyOrToken: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMetaData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pbHashValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbHashValue: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwAssemblyRefFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias COR_PRF_CLAUSE_TYPE = Int

const val COR_PRF_CLAUSE_NONE: Int = 0

const val COR_PRF_CLAUSE_FILTER: Int = 1

const val COR_PRF_CLAUSE_CATCH: Int = 2

const val COR_PRF_CLAUSE_FINALLY: Int = 3

typealias COR_PRF_CODEGEN_FLAGS = Int

const val COR_PRF_CODEGEN_DISABLE_INLINING: Int = 1

const val COR_PRF_CODEGEN_DISABLE_ALL_OPTIMIZATIONS: Int = 2

class COR_PRF_CODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var startAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias COR_PRF_EVENTPIPE_LEVEL = Int

const val COR_PRF_EVENTPIPE_LOGALWAYS: Int = 0

const val COR_PRF_EVENTPIPE_CRITICAL: Int = 1

const val COR_PRF_EVENTPIPE_ERROR: Int = 2

const val COR_PRF_EVENTPIPE_WARNING: Int = 3

const val COR_PRF_EVENTPIPE_INFORMATIONAL: Int = 4

const val COR_PRF_EVENTPIPE_VERBOSE: Int = 5

class COR_PRF_EVENTPIPE_PARAM_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var elementType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias COR_PRF_EVENTPIPE_PARAM_TYPE = Int

const val COR_PRF_EVENTPIPE_OBJECT: Int = 1

const val COR_PRF_EVENTPIPE_BOOLEAN: Int = 3

const val COR_PRF_EVENTPIPE_CHAR: Int = 4

const val COR_PRF_EVENTPIPE_SBYTE: Int = 5

const val COR_PRF_EVENTPIPE_BYTE: Int = 6

const val COR_PRF_EVENTPIPE_INT16: Int = 7

const val COR_PRF_EVENTPIPE_UINT16: Int = 8

const val COR_PRF_EVENTPIPE_INT32: Int = 9

const val COR_PRF_EVENTPIPE_UINT32: Int = 10

const val COR_PRF_EVENTPIPE_INT64: Int = 11

const val COR_PRF_EVENTPIPE_UINT64: Int = 12

const val COR_PRF_EVENTPIPE_SINGLE: Int = 13

const val COR_PRF_EVENTPIPE_DOUBLE: Int = 14

const val COR_PRF_EVENTPIPE_DECIMAL: Int = 15

const val COR_PRF_EVENTPIPE_DATETIME: Int = 16

const val COR_PRF_EVENTPIPE_GUID: Int = 17

const val COR_PRF_EVENTPIPE_STRING: Int = 18

const val COR_PRF_EVENTPIPE_ARRAY: Int = 19

class COR_PRF_EVENTPIPE_PROVIDER_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var providerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var keywords: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var loggingLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var filterData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class COR_PRF_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ptr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class COR_PRF_EX_CLAUSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var clauseType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var programCounter: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var framePointer: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var shadowStackPointer: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class COR_PRF_FILTER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Ptr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias COR_PRF_FINALIZER_FLAGS = Int

const val COR_PRF_FINALIZER_CRITICAL: Int = 1

class COR_PRF_FUNCTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var functionId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reJitId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class COR_PRF_FUNCTION_ARGUMENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var numRanges: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var totalArgumentSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ranges: CPointer<COR_PRF_FUNCTION_ARGUMENT_RANGE> get() = arrayMemberAt(8L)
}

class COR_PRF_FUNCTION_ARGUMENT_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var startAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias COR_PRF_GC_GENERATION = Int

const val COR_PRF_GC_GEN_0: Int = 0

const val COR_PRF_GC_GEN_1: Int = 1

const val COR_PRF_GC_GEN_2: Int = 2

const val COR_PRF_GC_LARGE_OBJECT_HEAP: Int = 3

const val COR_PRF_GC_PINNED_OBJECT_HEAP: Int = 4

class COR_PRF_GC_GENERATION_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var generation: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var rangeStart: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var rangeLength: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var rangeLengthReserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias COR_PRF_GC_REASON = Int

const val COR_PRF_GC_INDUCED: Int = 1

const val COR_PRF_GC_OTHER: Int = 0

typealias COR_PRF_GC_ROOT_FLAGS = Int

const val COR_PRF_GC_ROOT_PINNING: Int = 1

const val COR_PRF_GC_ROOT_WEAKREF: Int = 2

const val COR_PRF_GC_ROOT_INTERIOR: Int = 4

const val COR_PRF_GC_ROOT_REFCOUNTED: Int = 8

typealias COR_PRF_GC_ROOT_KIND = Int

const val COR_PRF_GC_ROOT_STACK: Int = 1

const val COR_PRF_GC_ROOT_FINALIZER: Int = 2

const val COR_PRF_GC_ROOT_HANDLE: Int = 3

const val COR_PRF_GC_ROOT_OTHER: Int = 0

typealias COR_PRF_HANDLE_TYPE = Int

const val COR_PRF_HANDLE_TYPE_WEAK: Int = 1

const val COR_PRF_HANDLE_TYPE_STRONG: Int = 2

const val COR_PRF_HANDLE_TYPE_PINNED: Int = 3

typealias COR_PRF_HIGH_MONITOR = Int

const val COR_PRF_HIGH_MONITOR_NONE: Int = 0

const val COR_PRF_HIGH_ADD_ASSEMBLY_REFERENCES: Int = 1

const val COR_PRF_HIGH_IN_MEMORY_SYMBOLS_UPDATED: Int = 2

const val COR_PRF_HIGH_MONITOR_DYNAMIC_FUNCTION_UNLOADS: Int = 4

const val COR_PRF_HIGH_DISABLE_TIERED_COMPILATION: Int = 8

const val COR_PRF_HIGH_BASIC_GC: Int = 16

const val COR_PRF_HIGH_MONITOR_GC_MOVED_OBJECTS: Int = 32

const val COR_PRF_HIGH_REQUIRE_PROFILE_IMAGE: Int = 0

const val COR_PRF_HIGH_MONITOR_LARGEOBJECT_ALLOCATED: Int = 64

const val COR_PRF_HIGH_MONITOR_EVENT_PIPE: Int = 128

const val COR_PRF_HIGH_MONITOR_PINNEDOBJECT_ALLOCATED: Int = 256

const val COR_PRF_HIGH_ALLOWABLE_AFTER_ATTACH: Int = 246

const val COR_PRF_HIGH_ALLOWABLE_NOTIFICATION_PROFILER: Int = 254

const val COR_PRF_HIGH_MONITOR_IMMUTABLE: Int = 8

typealias COR_PRF_JIT_CACHE = Int

const val COR_PRF_CACHED_FUNCTION_FOUND: Int = 0

const val COR_PRF_CACHED_FUNCTION_NOT_FOUND: Int = 1

class COR_PRF_METHOD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var moduleId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var methodId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias COR_PRF_MISC = Int

const val PROFILER_PARENT_UNKNOWN: Int = -3

const val PROFILER_GLOBAL_CLASS: Int = -2

const val PROFILER_GLOBAL_MODULE: Int = -1

typealias COR_PRF_MODULE_FLAGS = Int

const val COR_PRF_MODULE_DISK: Int = 1

const val COR_PRF_MODULE_NGEN: Int = 2

const val COR_PRF_MODULE_DYNAMIC: Int = 4

const val COR_PRF_MODULE_COLLECTIBLE: Int = 8

const val COR_PRF_MODULE_RESOURCE: Int = 16

const val COR_PRF_MODULE_FLAT_LAYOUT: Int = 32

const val COR_PRF_MODULE_WINDOWS_RUNTIME: Int = 64

typealias COR_PRF_MONITOR = Int

const val COR_PRF_MONITOR_NONE: Int = 0

const val COR_PRF_MONITOR_FUNCTION_UNLOADS: Int = 1

const val COR_PRF_MONITOR_CLASS_LOADS: Int = 2

const val COR_PRF_MONITOR_MODULE_LOADS: Int = 4

const val COR_PRF_MONITOR_ASSEMBLY_LOADS: Int = 8

const val COR_PRF_MONITOR_APPDOMAIN_LOADS: Int = 16

const val COR_PRF_MONITOR_JIT_COMPILATION: Int = 32

const val COR_PRF_MONITOR_EXCEPTIONS: Int = 64

const val COR_PRF_MONITOR_GC: Int = 128

const val COR_PRF_MONITOR_OBJECT_ALLOCATED: Int = 256

const val COR_PRF_MONITOR_THREADS: Int = 512

const val COR_PRF_MONITOR_REMOTING: Int = 1024

const val COR_PRF_MONITOR_CODE_TRANSITIONS: Int = 2048

const val COR_PRF_MONITOR_ENTERLEAVE: Int = 4096

const val COR_PRF_MONITOR_CCW: Int = 8192

const val COR_PRF_MONITOR_REMOTING_COOKIE: Int = 17408

const val COR_PRF_MONITOR_REMOTING_ASYNC: Int = 33792

const val COR_PRF_MONITOR_SUSPENDS: Int = 65536

const val COR_PRF_MONITOR_CACHE_SEARCHES: Int = 131072

const val COR_PRF_ENABLE_REJIT: Int = 262144

const val COR_PRF_ENABLE_INPROC_DEBUGGING: Int = 524288

const val COR_PRF_ENABLE_JIT_MAPS: Int = 1048576

const val COR_PRF_DISABLE_INLINING: Int = 2097152

const val COR_PRF_DISABLE_OPTIMIZATIONS: Int = 4194304

const val COR_PRF_ENABLE_OBJECT_ALLOCATED: Int = 8388608

const val COR_PRF_MONITOR_CLR_EXCEPTIONS: Int = 16777216

const val COR_PRF_MONITOR_ALL: Int = 17301503

const val COR_PRF_ENABLE_FUNCTION_ARGS: Int = 33554432

const val COR_PRF_ENABLE_FUNCTION_RETVAL: Int = 67108864

const val COR_PRF_ENABLE_FRAME_INFO: Int = 134217728

const val COR_PRF_ENABLE_STACK_SNAPSHOT: Int = 268435456

const val COR_PRF_USE_PROFILE_IMAGES: Int = 536870912

const val COR_PRF_DISABLE_TRANSPARENCY_CHECKS_UNDER_FULL_TRUST: Int = 1073741824

const val COR_PRF_DISABLE_ALL_NGEN_IMAGES: Int = -2147483648

const val COR_PRF_ALL: Int = -1879048193

const val COR_PRF_REQUIRE_PROFILE_IMAGE: Int = 536877056

const val COR_PRF_ALLOWABLE_AFTER_ATTACH: Int = 268763902

const val COR_PRF_ALLOWABLE_NOTIFICATION_PROFILER: Int = -1310512257

const val COR_PRF_MONITOR_IMMUTABLE: Int = -285684736

class COR_PRF_NONGC_HEAP_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var rangeStart: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var rangeLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var rangeLengthReserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias COR_PRF_REJIT_FLAGS = Int

const val COR_PRF_REJIT_BLOCK_INLINING: Int = 1

const val COR_PRF_REJIT_INLINING_CALLBACKS: Int = 2

typealias COR_PRF_RUNTIME_TYPE = Int

const val COR_PRF_DESKTOP_CLR: Int = 1

const val COR_PRF_CORE_CLR: Int = 2

typealias COR_PRF_SNAPSHOT_INFO = Int

const val COR_PRF_SNAPSHOT_DEFAULT: Int = 0

const val COR_PRF_SNAPSHOT_REGISTER_CONTEXT: Int = 1

const val COR_PRF_SNAPSHOT_X86_OPTIMIZED: Int = 2

typealias COR_PRF_STATIC_TYPE = Int

const val COR_PRF_FIELD_NOT_A_STATIC: Int = 0

const val COR_PRF_FIELD_APP_DOMAIN_STATIC: Int = 1

const val COR_PRF_FIELD_THREAD_STATIC: Int = 2

const val COR_PRF_FIELD_CONTEXT_STATIC: Int = 4

const val COR_PRF_FIELD_RVA_STATIC: Int = 8

typealias COR_PRF_SUSPEND_REASON = Int

const val COR_PRF_SUSPEND_OTHER: Int = 0

const val COR_PRF_SUSPEND_FOR_GC: Int = 1

const val COR_PRF_SUSPEND_FOR_APPDOMAIN_SHUTDOWN: Int = 2

const val COR_PRF_SUSPEND_FOR_CODE_PITCHING: Int = 3

const val COR_PRF_SUSPEND_FOR_SHUTDOWN: Int = 4

const val COR_PRF_SUSPEND_FOR_INPROC_DEBUGGER: Int = 6

const val COR_PRF_SUSPEND_FOR_GC_PREP: Int = 7

const val COR_PRF_SUSPEND_FOR_REJIT: Int = 8

const val COR_PRF_SUSPEND_FOR_PROFILER: Int = 9

typealias COR_PRF_TRANSITION_REASON = Int

const val COR_PRF_TRANSITION_CALL: Int = 0

const val COR_PRF_TRANSITION_RETURN: Int = 1

typealias CorDebugIlToNativeMappingTypes = Int

const val NO_MAPPING: Int = -1

const val PROLOG: Int = -2

const val EPILOG: Int = -3

class FunctionIDOrClientID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var functionID: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var clientID: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

private fun abiICorProfilerAssemblyReferenceProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorProfilerAssemblyReferenceProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddAssemblyReference(pAssemblyRefInfo: CPointer<*>?): Int = checkHresult(abiICorProfilerAssemblyReferenceProvider_3(ptr, pAssemblyRefInfo))
    fun AddAssemblyReference(pAssemblyRefInfo: CValuesRef<*>?): Int = memScoped { AddAssemblyReference(pAssemblyRefInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a78c24u, 0x2eefu, 0x4f65u, 0xb45fdd1d8038bf3cuL)
    }
}

interface ICorProfilerAssemblyReferenceProviderImpl {
    fun AddAssemblyReference(pAssemblyRefInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a78c24u, 0x2eefu, 0x4f65u, 0xb45fdd1d8038bf3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66a78c24u, 0x2eefu, 0x4f65u, 0xb45fdd1d8038bf3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerAssemblyReferenceProviderImpl).AddAssemblyReference(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerCallback_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_6(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_8(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_10(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_11(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_12(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_13(self: COpaquePointer?, a0: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_14(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_15(self: COpaquePointer?, a0: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_16(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_17(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiICorProfilerCallback_18(self: COpaquePointer?, a0: ULong): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_19(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_20(self: COpaquePointer?, a0: ULong): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_21(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_22(self: COpaquePointer?, a0: ULong): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_23(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_24(self: COpaquePointer?, a0: ULong, a1: Int, a2: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1, a2)

private fun abiICorProfilerCallback_25(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerCallback_26(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_27(self: COpaquePointer?, a0: ULong): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_28(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2))

private fun abiICorProfilerCallback_29(self: COpaquePointer?, a0: ULong): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_30(self: COpaquePointer?, a0: ULong): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_31(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiICorProfilerCallback_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICorProfilerCallback_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICorProfilerCallback_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_36(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICorProfilerCallback_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_39(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICorProfilerCallback_40(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_41(self: COpaquePointer?, a0: ULong, a1: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiICorProfilerCallback_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICorProfilerCallback_43(self: COpaquePointer?): Int = method(self, 43).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_44(self: COpaquePointer?): Int = method(self, 44).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_45(self: COpaquePointer?): Int = method(self, 45).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_46(self: COpaquePointer?): Int = method(self, 46).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_47(self: COpaquePointer?, a0: ULong): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_48(self: COpaquePointer?, a0: ULong): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_49(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiICorProfilerCallback_50(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiICorProfilerCallback_51(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICorProfilerCallback_52(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3))

private fun abiICorProfilerCallback_53(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICorProfilerCallback_54(self: COpaquePointer?, a0: ULong): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_55(self: COpaquePointer?, a0: ULong): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_56(self: COpaquePointer?): Int = method(self, 56).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_57(self: COpaquePointer?, a0: ULong): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_58(self: COpaquePointer?): Int = method(self, 58).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_59(self: COpaquePointer?, a0: ULong): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_60(self: COpaquePointer?, a0: ULong): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_61(self: COpaquePointer?, a0: ULong): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_62(self: COpaquePointer?, a0: ULong): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_63(self: COpaquePointer?): Int = method(self, 63).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_64(self: COpaquePointer?, a0: ULong): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerCallback_65(self: COpaquePointer?): Int = method(self, 65).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_66(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiICorProfilerCallback_67(self: COpaquePointer?): Int = method(self, 67).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_68(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), a3.toInt())

private fun abiICorProfilerCallback_69(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiICorProfilerCallback_70(self: COpaquePointer?): Int = method(self, 70).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback_71(self: COpaquePointer?): Int = method(self, 71).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICorProfilerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pICorProfilerInfoUnk: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_3(ptr, pICorProfilerInfoUnk))
    fun Initialize(pICorProfilerInfoUnk: CValuesRef<*>?): Int = memScoped { Initialize(pICorProfilerInfoUnk?.getPointer(this)) }
    fun Shutdown(): Int = checkHresult(abiICorProfilerCallback_4(ptr))
    fun AppDomainCreationStarted(appDomainId: ULong): Int = checkHresult(abiICorProfilerCallback_5(ptr, appDomainId))
    fun AppDomainCreationFinished(appDomainId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_6(ptr, appDomainId, hrStatus))
    fun AppDomainShutdownStarted(appDomainId: ULong): Int = checkHresult(abiICorProfilerCallback_7(ptr, appDomainId))
    fun AppDomainShutdownFinished(appDomainId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_8(ptr, appDomainId, hrStatus))
    fun AssemblyLoadStarted(assemblyId: ULong): Int = checkHresult(abiICorProfilerCallback_9(ptr, assemblyId))
    fun AssemblyLoadFinished(assemblyId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_10(ptr, assemblyId, hrStatus))
    fun AssemblyUnloadStarted(assemblyId: ULong): Int = checkHresult(abiICorProfilerCallback_11(ptr, assemblyId))
    fun AssemblyUnloadFinished(assemblyId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_12(ptr, assemblyId, hrStatus))
    fun ModuleLoadStarted(moduleId: ULong): Int = checkHresult(abiICorProfilerCallback_13(ptr, moduleId))
    fun ModuleLoadFinished(moduleId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_14(ptr, moduleId, hrStatus))
    fun ModuleUnloadStarted(moduleId: ULong): Int = checkHresult(abiICorProfilerCallback_15(ptr, moduleId))
    fun ModuleUnloadFinished(moduleId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_16(ptr, moduleId, hrStatus))
    fun ModuleAttachedToAssembly(moduleId: ULong, AssemblyId: ULong): Int = checkHresult(abiICorProfilerCallback_17(ptr, moduleId, AssemblyId))
    fun ClassLoadStarted(classId: ULong): Int = checkHresult(abiICorProfilerCallback_18(ptr, classId))
    fun ClassLoadFinished(classId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_19(ptr, classId, hrStatus))
    fun ClassUnloadStarted(classId: ULong): Int = checkHresult(abiICorProfilerCallback_20(ptr, classId))
    fun ClassUnloadFinished(classId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback_21(ptr, classId, hrStatus))
    fun FunctionUnloadStarted(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_22(ptr, functionId))
    fun JITCompilationStarted(functionId: ULong, fIsSafeToBlock: Int): Int = checkHresult(abiICorProfilerCallback_23(ptr, functionId, fIsSafeToBlock))
    fun JITCompilationFinished(functionId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int = checkHresult(abiICorProfilerCallback_24(ptr, functionId, hrStatus, fIsSafeToBlock))
    fun JITCachedFunctionSearchStarted(functionId: ULong, pbUseCachedFunction: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_25(ptr, functionId, pbUseCachedFunction))
    fun JITCachedFunctionSearchStarted(functionId: ULong, pbUseCachedFunction: CValuesRef<*>?): Int = memScoped { JITCachedFunctionSearchStarted(functionId, pbUseCachedFunction?.getPointer(this)) }
    fun JITCachedFunctionSearchFinished(functionId: ULong, result: Int): Int = checkHresult(abiICorProfilerCallback_26(ptr, functionId, result))
    fun JITFunctionPitched(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_27(ptr, functionId))
    fun JITInlining(callerId: ULong, calleeId: ULong, pfShouldInline: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_28(ptr, callerId, calleeId, pfShouldInline))
    fun JITInlining(callerId: ULong, calleeId: ULong, pfShouldInline: CValuesRef<*>?): Int = memScoped { JITInlining(callerId, calleeId, pfShouldInline?.getPointer(this)) }
    fun ThreadCreated(threadId: ULong): Int = checkHresult(abiICorProfilerCallback_29(ptr, threadId))
    fun ThreadDestroyed(threadId: ULong): Int = checkHresult(abiICorProfilerCallback_30(ptr, threadId))
    fun ThreadAssignedToOSThread(managedThreadId: ULong, osThreadId: UInt): Int = checkHresult(abiICorProfilerCallback_31(ptr, managedThreadId, osThreadId))
    fun RemotingClientInvocationStarted(): Int = checkHresult(abiICorProfilerCallback_32(ptr))
    fun RemotingClientSendingMessage(pCookie: CPointer<*>?, fIsAsync: Int): Int = checkHresult(abiICorProfilerCallback_33(ptr, pCookie, fIsAsync))
    fun RemotingClientSendingMessage(pCookie: CValuesRef<*>?, fIsAsync: Int): Int = memScoped { RemotingClientSendingMessage(pCookie?.getPointer(this), fIsAsync) }
    fun RemotingClientReceivingReply(pCookie: CPointer<*>?, fIsAsync: Int): Int = checkHresult(abiICorProfilerCallback_34(ptr, pCookie, fIsAsync))
    fun RemotingClientReceivingReply(pCookie: CValuesRef<*>?, fIsAsync: Int): Int = memScoped { RemotingClientReceivingReply(pCookie?.getPointer(this), fIsAsync) }
    fun RemotingClientInvocationFinished(): Int = checkHresult(abiICorProfilerCallback_35(ptr))
    fun RemotingServerReceivingMessage(pCookie: CPointer<*>?, fIsAsync: Int): Int = checkHresult(abiICorProfilerCallback_36(ptr, pCookie, fIsAsync))
    fun RemotingServerReceivingMessage(pCookie: CValuesRef<*>?, fIsAsync: Int): Int = memScoped { RemotingServerReceivingMessage(pCookie?.getPointer(this), fIsAsync) }
    fun RemotingServerInvocationStarted(): Int = checkHresult(abiICorProfilerCallback_37(ptr))
    fun RemotingServerInvocationReturned(): Int = checkHresult(abiICorProfilerCallback_38(ptr))
    fun RemotingServerSendingReply(pCookie: CPointer<*>?, fIsAsync: Int): Int = checkHresult(abiICorProfilerCallback_39(ptr, pCookie, fIsAsync))
    fun RemotingServerSendingReply(pCookie: CValuesRef<*>?, fIsAsync: Int): Int = memScoped { RemotingServerSendingReply(pCookie?.getPointer(this), fIsAsync) }
    fun UnmanagedToManagedTransition(functionId: ULong, reason: Int): Int = checkHresult(abiICorProfilerCallback_40(ptr, functionId, reason))
    fun ManagedToUnmanagedTransition(functionId: ULong, reason: Int): Int = checkHresult(abiICorProfilerCallback_41(ptr, functionId, reason))
    fun RuntimeSuspendStarted(suspendReason: Int): Int = checkHresult(abiICorProfilerCallback_42(ptr, suspendReason))
    fun RuntimeSuspendFinished(): Int = checkHresult(abiICorProfilerCallback_43(ptr))
    fun RuntimeSuspendAborted(): Int = checkHresult(abiICorProfilerCallback_44(ptr))
    fun RuntimeResumeStarted(): Int = checkHresult(abiICorProfilerCallback_45(ptr))
    fun RuntimeResumeFinished(): Int = checkHresult(abiICorProfilerCallback_46(ptr))
    fun RuntimeThreadSuspended(threadId: ULong): Int = checkHresult(abiICorProfilerCallback_47(ptr, threadId))
    fun RuntimeThreadResumed(threadId: ULong): Int = checkHresult(abiICorProfilerCallback_48(ptr, threadId))
    fun MovedReferences(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: CPointer<*>?, newObjectIDRangeStart: CPointer<*>?, cObjectIDRangeLength: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_49(ptr, cMovedObjectIDRanges, oldObjectIDRangeStart, newObjectIDRangeStart, cObjectIDRangeLength))
    fun MovedReferences(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: CValuesRef<*>?, newObjectIDRangeStart: CValuesRef<*>?, cObjectIDRangeLength: CValuesRef<*>?): Int = memScoped { MovedReferences(cMovedObjectIDRanges, oldObjectIDRangeStart?.getPointer(this), newObjectIDRangeStart?.getPointer(this), cObjectIDRangeLength?.getPointer(this)) }
    fun ObjectAllocated(objectId: ULong, classId: ULong): Int = checkHresult(abiICorProfilerCallback_50(ptr, objectId, classId))
    fun ObjectsAllocatedByClass(cClassCount: UInt, classIds: CPointer<*>?, cObjects: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_51(ptr, cClassCount, classIds, cObjects))
    fun ObjectsAllocatedByClass(cClassCount: UInt, classIds: CValuesRef<*>?, cObjects: CValuesRef<*>?): Int = memScoped { ObjectsAllocatedByClass(cClassCount, classIds?.getPointer(this), cObjects?.getPointer(this)) }
    fun ObjectReferences(objectId: ULong, classId: ULong, cObjectRefs: UInt, objectRefIds: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_52(ptr, objectId, classId, cObjectRefs, objectRefIds))
    fun ObjectReferences(objectId: ULong, classId: ULong, cObjectRefs: UInt, objectRefIds: CValuesRef<*>?): Int = memScoped { ObjectReferences(objectId, classId, cObjectRefs, objectRefIds?.getPointer(this)) }
    fun RootReferences(cRootRefs: UInt, rootRefIds: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_53(ptr, cRootRefs, rootRefIds))
    fun RootReferences(cRootRefs: UInt, rootRefIds: CValuesRef<*>?): Int = memScoped { RootReferences(cRootRefs, rootRefIds?.getPointer(this)) }
    fun ExceptionThrown(thrownObjectId: ULong): Int = checkHresult(abiICorProfilerCallback_54(ptr, thrownObjectId))
    fun ExceptionSearchFunctionEnter(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_55(ptr, functionId))
    fun ExceptionSearchFunctionLeave(): Int = checkHresult(abiICorProfilerCallback_56(ptr))
    fun ExceptionSearchFilterEnter(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_57(ptr, functionId))
    fun ExceptionSearchFilterLeave(): Int = checkHresult(abiICorProfilerCallback_58(ptr))
    fun ExceptionSearchCatcherFound(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_59(ptr, functionId))
    fun ExceptionOSHandlerEnter(__unused: ULong): Int = checkHresult(abiICorProfilerCallback_60(ptr, __unused))
    fun ExceptionOSHandlerLeave(__unused: ULong): Int = checkHresult(abiICorProfilerCallback_61(ptr, __unused))
    fun ExceptionUnwindFunctionEnter(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_62(ptr, functionId))
    fun ExceptionUnwindFunctionLeave(): Int = checkHresult(abiICorProfilerCallback_63(ptr))
    fun ExceptionUnwindFinallyEnter(functionId: ULong): Int = checkHresult(abiICorProfilerCallback_64(ptr, functionId))
    fun ExceptionUnwindFinallyLeave(): Int = checkHresult(abiICorProfilerCallback_65(ptr))
    fun ExceptionCatcherEnter(functionId: ULong, objectId: ULong): Int = checkHresult(abiICorProfilerCallback_66(ptr, functionId, objectId))
    fun ExceptionCatcherLeave(): Int = checkHresult(abiICorProfilerCallback_67(ptr))
    fun COMClassicVTableCreated(wrappedClassId: ULong, implementedIID: CPointer<*>?, pVTable: CPointer<*>?, cSlots: UInt): Int = checkHresult(abiICorProfilerCallback_68(ptr, wrappedClassId, implementedIID, pVTable, cSlots))
    fun COMClassicVTableCreated(wrappedClassId: ULong, implementedIID: CValuesRef<*>?, pVTable: CValuesRef<*>?, cSlots: UInt): Int = memScoped { COMClassicVTableCreated(wrappedClassId, implementedIID?.getPointer(this), pVTable?.getPointer(this), cSlots) }
    fun COMClassicVTableDestroyed(wrappedClassId: ULong, implementedIID: CPointer<*>?, pVTable: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback_69(ptr, wrappedClassId, implementedIID, pVTable))
    fun COMClassicVTableDestroyed(wrappedClassId: ULong, implementedIID: CValuesRef<*>?, pVTable: CValuesRef<*>?): Int = memScoped { COMClassicVTableDestroyed(wrappedClassId, implementedIID?.getPointer(this), pVTable?.getPointer(this)) }
    fun ExceptionCLRCatcherFound(): Int = checkHresult(abiICorProfilerCallback_70(ptr))
    fun ExceptionCLRCatcherExecute(): Int = checkHresult(abiICorProfilerCallback_71(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)
    }
}

interface ICorProfilerCallbackImpl {
    fun Initialize(pICorProfilerInfoUnk: COpaquePointer?): Int
    fun Shutdown(): Int
    fun AppDomainCreationStarted(appDomainId: ULong): Int
    fun AppDomainCreationFinished(appDomainId: ULong, hrStatus: Int): Int
    fun AppDomainShutdownStarted(appDomainId: ULong): Int
    fun AppDomainShutdownFinished(appDomainId: ULong, hrStatus: Int): Int
    fun AssemblyLoadStarted(assemblyId: ULong): Int
    fun AssemblyLoadFinished(assemblyId: ULong, hrStatus: Int): Int
    fun AssemblyUnloadStarted(assemblyId: ULong): Int
    fun AssemblyUnloadFinished(assemblyId: ULong, hrStatus: Int): Int
    fun ModuleLoadStarted(moduleId: ULong): Int
    fun ModuleLoadFinished(moduleId: ULong, hrStatus: Int): Int
    fun ModuleUnloadStarted(moduleId: ULong): Int
    fun ModuleUnloadFinished(moduleId: ULong, hrStatus: Int): Int
    fun ModuleAttachedToAssembly(moduleId: ULong, AssemblyId: ULong): Int
    fun ClassLoadStarted(classId: ULong): Int
    fun ClassLoadFinished(classId: ULong, hrStatus: Int): Int
    fun ClassUnloadStarted(classId: ULong): Int
    fun ClassUnloadFinished(classId: ULong, hrStatus: Int): Int
    fun FunctionUnloadStarted(functionId: ULong): Int
    fun JITCompilationStarted(functionId: ULong, fIsSafeToBlock: Int): Int
    fun JITCompilationFinished(functionId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int
    fun JITCachedFunctionSearchStarted(functionId: ULong, pbUseCachedFunction: COpaquePointer?): Int
    fun JITCachedFunctionSearchFinished(functionId: ULong, result: Int): Int
    fun JITFunctionPitched(functionId: ULong): Int
    fun JITInlining(callerId: ULong, calleeId: ULong, pfShouldInline: COpaquePointer?): Int
    fun ThreadCreated(threadId: ULong): Int
    fun ThreadDestroyed(threadId: ULong): Int
    fun ThreadAssignedToOSThread(managedThreadId: ULong, osThreadId: UInt): Int
    fun RemotingClientInvocationStarted(): Int
    fun RemotingClientSendingMessage(pCookie: COpaquePointer?, fIsAsync: Int): Int
    fun RemotingClientReceivingReply(pCookie: COpaquePointer?, fIsAsync: Int): Int
    fun RemotingClientInvocationFinished(): Int
    fun RemotingServerReceivingMessage(pCookie: COpaquePointer?, fIsAsync: Int): Int
    fun RemotingServerInvocationStarted(): Int
    fun RemotingServerInvocationReturned(): Int
    fun RemotingServerSendingReply(pCookie: COpaquePointer?, fIsAsync: Int): Int
    fun UnmanagedToManagedTransition(functionId: ULong, reason: Int): Int
    fun ManagedToUnmanagedTransition(functionId: ULong, reason: Int): Int
    fun RuntimeSuspendStarted(suspendReason: Int): Int
    fun RuntimeSuspendFinished(): Int
    fun RuntimeSuspendAborted(): Int
    fun RuntimeResumeStarted(): Int
    fun RuntimeResumeFinished(): Int
    fun RuntimeThreadSuspended(threadId: ULong): Int
    fun RuntimeThreadResumed(threadId: ULong): Int
    fun MovedReferences(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: COpaquePointer?, newObjectIDRangeStart: COpaquePointer?, cObjectIDRangeLength: COpaquePointer?): Int
    fun ObjectAllocated(objectId: ULong, classId: ULong): Int
    fun ObjectsAllocatedByClass(cClassCount: UInt, classIds: COpaquePointer?, cObjects: COpaquePointer?): Int
    fun ObjectReferences(objectId: ULong, classId: ULong, cObjectRefs: UInt, objectRefIds: COpaquePointer?): Int
    fun RootReferences(cRootRefs: UInt, rootRefIds: COpaquePointer?): Int
    fun ExceptionThrown(thrownObjectId: ULong): Int
    fun ExceptionSearchFunctionEnter(functionId: ULong): Int
    fun ExceptionSearchFunctionLeave(): Int
    fun ExceptionSearchFilterEnter(functionId: ULong): Int
    fun ExceptionSearchFilterLeave(): Int
    fun ExceptionSearchCatcherFound(functionId: ULong): Int
    fun ExceptionOSHandlerEnter(__unused: ULong): Int
    fun ExceptionOSHandlerLeave(__unused: ULong): Int
    fun ExceptionUnwindFunctionEnter(functionId: ULong): Int
    fun ExceptionUnwindFunctionLeave(): Int
    fun ExceptionUnwindFinallyEnter(functionId: ULong): Int
    fun ExceptionUnwindFinallyLeave(): Int
    fun ExceptionCatcherEnter(functionId: ULong, objectId: ULong): Int
    fun ExceptionCatcherLeave(): Int
    fun COMClassicVTableCreated(wrappedClassId: ULong, implementedIID: COpaquePointer?, pVTable: COpaquePointer?, cSlots: UInt): Int
    fun COMClassicVTableDestroyed(wrappedClassId: ULong, implementedIID: COpaquePointer?, pVTable: COpaquePointer?): Int
    fun ExceptionCLRCatcherFound(): Int
    fun ExceptionCLRCatcherExecute(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallbackImpl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallbackImpl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallbackImpl).ExceptionCLRCatcherExecute() } },
            ))
        }
    }
}

private fun abiICorProfilerCallback10_95(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: ULong, a10: UInt, a11: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7), address(a8), a9.toLong(), a10.toInt(), address(a11))

private fun abiICorProfilerCallback10_96(self: COpaquePointer?, a0: ULong): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICorProfilerCallback10(ptr: COpaquePointer) : ICorProfilerCallback9(ptr) {
    fun EventPipeEventDelivered(provider: ULong, eventId: UInt, eventVersion: UInt, cbMetadataBlob: UInt, metadataBlob: CPointer<*>?, cbEventData: UInt, eventData: CPointer<*>?, pActivityId: CPointer<*>?, pRelatedActivityId: CPointer<*>?, eventThread: ULong, numStackFrames: UInt, stackFrames: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback10_95(ptr, provider, eventId, eventVersion, cbMetadataBlob, metadataBlob, cbEventData, eventData, pActivityId, pRelatedActivityId, eventThread, numStackFrames, stackFrames))
    fun EventPipeEventDelivered(provider: ULong, eventId: UInt, eventVersion: UInt, cbMetadataBlob: UInt, metadataBlob: CValuesRef<*>?, cbEventData: UInt, eventData: CValuesRef<*>?, pActivityId: CValuesRef<*>?, pRelatedActivityId: CValuesRef<*>?, eventThread: ULong, numStackFrames: UInt, stackFrames: CValuesRef<*>?): Int = memScoped { EventPipeEventDelivered(provider, eventId, eventVersion, cbMetadataBlob, metadataBlob?.getPointer(this), cbEventData, eventData?.getPointer(this), pActivityId?.getPointer(this), pRelatedActivityId?.getPointer(this), eventThread, numStackFrames, stackFrames?.getPointer(this)) }
    fun EventPipeProviderCreated(provider: ULong): Int = checkHresult(abiICorProfilerCallback10_96(ptr, provider))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcec5b60eu, 0xc69cu, 0x495fu, 0x87f684d28ee16ffbuL)
    }
}

interface ICorProfilerCallback10Impl : ICorProfilerCallback9Impl {
    fun EventPipeEventDelivered(provider: ULong, eventId: UInt, eventVersion: UInt, cbMetadataBlob: UInt, metadataBlob: COpaquePointer?, cbEventData: UInt, eventData: COpaquePointer?, pActivityId: COpaquePointer?, pRelatedActivityId: COpaquePointer?, eventThread: ULong, numStackFrames: UInt, stackFrames: COpaquePointer?): Int
    fun EventPipeProviderCreated(provider: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcec5b60eu, 0xc69cu, 0x495fu, 0x87f684d28ee16ffbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcec5b60eu, 0xc69cu, 0x495fu, 0x87f684d28ee16ffbuL), guidOf(0x27583ec3u, 0xc8f5u, 0x482fu, 0x8052194b8ce4705auL), guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL), guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL), guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback10Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback10Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback10Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).GetAssemblyReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).ModuleInMemorySymbolsUpdated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback10Impl).DynamicMethodJITCompilationStarted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback10Impl).DynamicMethodJITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).DynamicMethodUnloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: ULong, a10: UInt, a11: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback10Impl).EventPipeEventDelivered(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback10Impl).EventPipeProviderCreated(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback11_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorProfilerCallback11(ptr: COpaquePointer) : ICorProfilerCallback10(ptr) {
    fun LoadAsNotificationOnly(pbNotificationOnly: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback11_97(ptr, pbNotificationOnly))
    fun LoadAsNotificationOnly(pbNotificationOnly: CValuesRef<*>?): Int = memScoped { LoadAsNotificationOnly(pbNotificationOnly?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42350846u, 0xaaedu, 0x47f7u, 0xb128fd0c98881cdeuL)
    }
}

interface ICorProfilerCallback11Impl : ICorProfilerCallback10Impl {
    fun LoadAsNotificationOnly(pbNotificationOnly: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42350846u, 0xaaedu, 0x47f7u, 0xb128fd0c98881cdeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42350846u, 0xaaedu, 0x47f7u, 0xb128fd0c98881cdeuL), guidOf(0xcec5b60eu, 0xc69cu, 0x495fu, 0x87f684d28ee16ffbuL), guidOf(0x27583ec3u, 0xc8f5u, 0x482fu, 0x8052194b8ce4705auL), guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL), guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL), guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback11Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback11Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback11Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).GetAssemblyReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).ModuleInMemorySymbolsUpdated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback11Impl).DynamicMethodJITCompilationStarted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback11Impl).DynamicMethodJITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).DynamicMethodUnloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: ULong, a10: UInt, a11: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).EventPipeEventDelivered(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback11Impl).EventPipeProviderCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback11Impl).LoadAsNotificationOnly(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback2_72(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerCallback2_73(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 73).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiICorProfilerCallback2_74(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICorProfilerCallback2_75(self: COpaquePointer?): Int = method(self, 75).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback2_76(self: COpaquePointer?, a0: UInt, a1: ULong): Int = method(self, 76).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong())

private fun abiICorProfilerCallback2_77(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiICorProfilerCallback2_78(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 78).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiICorProfilerCallback2_79(self: COpaquePointer?, a0: ULong): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICorProfilerCallback2(ptr: COpaquePointer) : ICorProfilerCallback(ptr) {
    fun ThreadNameChanged(threadId: ULong, cchName: UInt, name: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback2_72(ptr, threadId, cchName, name))
    fun ThreadNameChanged(threadId: ULong, cchName: UInt, name: CValuesRef<*>?): Int = memScoped { ThreadNameChanged(threadId, cchName, name?.getPointer(this)) }
    fun GarbageCollectionStarted(cGenerations: Int, generationCollected: CPointer<*>?, reason: Int): Int = checkHresult(abiICorProfilerCallback2_73(ptr, cGenerations, generationCollected, reason))
    fun GarbageCollectionStarted(cGenerations: Int, generationCollected: CValuesRef<*>?, reason: Int): Int = memScoped { GarbageCollectionStarted(cGenerations, generationCollected?.getPointer(this), reason) }
    fun SurvivingReferences(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: CPointer<*>?, cObjectIDRangeLength: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback2_74(ptr, cSurvivingObjectIDRanges, objectIDRangeStart, cObjectIDRangeLength))
    fun SurvivingReferences(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: CValuesRef<*>?, cObjectIDRangeLength: CValuesRef<*>?): Int = memScoped { SurvivingReferences(cSurvivingObjectIDRanges, objectIDRangeStart?.getPointer(this), cObjectIDRangeLength?.getPointer(this)) }
    fun GarbageCollectionFinished(): Int = checkHresult(abiICorProfilerCallback2_75(ptr))
    fun FinalizeableObjectQueued(finalizerFlags: UInt, objectID: ULong): Int = checkHresult(abiICorProfilerCallback2_76(ptr, finalizerFlags, objectID))
    fun RootReferences2(cRootRefs: UInt, rootRefIds: CPointer<*>?, rootKinds: CPointer<*>?, rootFlags: CPointer<*>?, rootIds: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback2_77(ptr, cRootRefs, rootRefIds, rootKinds, rootFlags, rootIds))
    fun RootReferences2(cRootRefs: UInt, rootRefIds: CValuesRef<*>?, rootKinds: CValuesRef<*>?, rootFlags: CValuesRef<*>?, rootIds: CValuesRef<*>?): Int = memScoped { RootReferences2(cRootRefs, rootRefIds?.getPointer(this), rootKinds?.getPointer(this), rootFlags?.getPointer(this), rootIds?.getPointer(this)) }
    fun HandleCreated(handleId: ULong, initialObjectId: ULong): Int = checkHresult(abiICorProfilerCallback2_78(ptr, handleId, initialObjectId))
    fun HandleDestroyed(handleId: ULong): Int = checkHresult(abiICorProfilerCallback2_79(ptr, handleId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL)
    }
}

interface ICorProfilerCallback2Impl : ICorProfilerCallbackImpl {
    fun ThreadNameChanged(threadId: ULong, cchName: UInt, name: COpaquePointer?): Int
    fun GarbageCollectionStarted(cGenerations: Int, generationCollected: COpaquePointer?, reason: Int): Int
    fun SurvivingReferences(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: COpaquePointer?, cObjectIDRangeLength: COpaquePointer?): Int
    fun GarbageCollectionFinished(): Int
    fun FinalizeableObjectQueued(finalizerFlags: UInt, objectID: ULong): Int
    fun RootReferences2(cRootRefs: UInt, rootRefIds: COpaquePointer?, rootKinds: COpaquePointer?, rootFlags: COpaquePointer?, rootIds: COpaquePointer?): Int
    fun HandleCreated(handleId: ULong, initialObjectId: ULong): Int
    fun HandleDestroyed(handleId: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback2Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback2Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback2Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback2Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback2Impl).HandleDestroyed(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback3_80(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiICorProfilerCallback3_81(self: COpaquePointer?): Int = method(self, 81).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerCallback3_82(self: COpaquePointer?): Int = method(self, 82).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICorProfilerCallback3(ptr: COpaquePointer) : ICorProfilerCallback2(ptr) {
    fun InitializeForAttach(pCorProfilerInfoUnk: CPointer<*>?, pvClientData: CPointer<*>?, cbClientData: UInt): Int = checkHresult(abiICorProfilerCallback3_80(ptr, pCorProfilerInfoUnk, pvClientData, cbClientData))
    fun InitializeForAttach(pCorProfilerInfoUnk: CValuesRef<*>?, pvClientData: CValuesRef<*>?, cbClientData: UInt): Int = memScoped { InitializeForAttach(pCorProfilerInfoUnk?.getPointer(this), pvClientData?.getPointer(this), cbClientData) }
    fun ProfilerAttachComplete(): Int = checkHresult(abiICorProfilerCallback3_81(ptr))
    fun ProfilerDetachSucceeded(): Int = checkHresult(abiICorProfilerCallback3_82(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL)
    }
}

interface ICorProfilerCallback3Impl : ICorProfilerCallback2Impl {
    fun InitializeForAttach(pCorProfilerInfoUnk: COpaquePointer?, pvClientData: COpaquePointer?, cbClientData: UInt): Int
    fun ProfilerAttachComplete(): Int
    fun ProfilerDetachSucceeded(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback3Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback3Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback3Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback3Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback3Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback3Impl).ProfilerDetachSucceeded() } },
            ))
        }
    }
}

private fun abiICorProfilerCallback4_83(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2)

private fun abiICorProfilerCallback4_84(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerCallback4_85(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int): Int = method(self, 85).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2, a3)

private fun abiICorProfilerCallback4_86(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int): Int = method(self, 86).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), a3)

private fun abiICorProfilerCallback4_87(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiICorProfilerCallback4_88(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerCallback4(ptr: COpaquePointer) : ICorProfilerCallback3(ptr) {
    fun ReJITCompilationStarted(functionId: ULong, rejitId: ULong, fIsSafeToBlock: Int): Int = checkHresult(abiICorProfilerCallback4_83(ptr, functionId, rejitId, fIsSafeToBlock))
    fun GetReJITParameters(moduleId: ULong, methodId: UInt, pFunctionControl: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback4_84(ptr, moduleId, methodId, pFunctionControl))
    fun GetReJITParameters(moduleId: ULong, methodId: UInt, pFunctionControl: CValuesRef<*>?): Int = memScoped { GetReJITParameters(moduleId, methodId, pFunctionControl?.getPointer(this)) }
    fun ReJITCompilationFinished(functionId: ULong, rejitId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int = checkHresult(abiICorProfilerCallback4_85(ptr, functionId, rejitId, hrStatus, fIsSafeToBlock))
    fun ReJITError(moduleId: ULong, methodId: UInt, functionId: ULong, hrStatus: Int): Int = checkHresult(abiICorProfilerCallback4_86(ptr, moduleId, methodId, functionId, hrStatus))
    fun MovedReferences2(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: CPointer<*>?, newObjectIDRangeStart: CPointer<*>?, cObjectIDRangeLength: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback4_87(ptr, cMovedObjectIDRanges, oldObjectIDRangeStart, newObjectIDRangeStart, cObjectIDRangeLength))
    fun MovedReferences2(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: CValuesRef<*>?, newObjectIDRangeStart: CValuesRef<*>?, cObjectIDRangeLength: CValuesRef<*>?): Int = memScoped { MovedReferences2(cMovedObjectIDRanges, oldObjectIDRangeStart?.getPointer(this), newObjectIDRangeStart?.getPointer(this), cObjectIDRangeLength?.getPointer(this)) }
    fun SurvivingReferences2(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: CPointer<*>?, cObjectIDRangeLength: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback4_88(ptr, cSurvivingObjectIDRanges, objectIDRangeStart, cObjectIDRangeLength))
    fun SurvivingReferences2(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: CValuesRef<*>?, cObjectIDRangeLength: CValuesRef<*>?): Int = memScoped { SurvivingReferences2(cSurvivingObjectIDRanges, objectIDRangeStart?.getPointer(this), cObjectIDRangeLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL)
    }
}

interface ICorProfilerCallback4Impl : ICorProfilerCallback3Impl {
    fun ReJITCompilationStarted(functionId: ULong, rejitId: ULong, fIsSafeToBlock: Int): Int
    fun GetReJITParameters(moduleId: ULong, methodId: UInt, pFunctionControl: COpaquePointer?): Int
    fun ReJITCompilationFinished(functionId: ULong, rejitId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int
    fun ReJITError(moduleId: ULong, methodId: UInt, functionId: ULong, hrStatus: Int): Int
    fun MovedReferences2(cMovedObjectIDRanges: UInt, oldObjectIDRangeStart: COpaquePointer?, newObjectIDRangeStart: COpaquePointer?, cObjectIDRangeLength: COpaquePointer?): Int
    fun SurvivingReferences2(cSurvivingObjectIDRanges: UInt, objectIDRangeStart: COpaquePointer?, cObjectIDRangeLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback4Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback4Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback4Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback4Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback4Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback4Impl).SurvivingReferences2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback5_89(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ICorProfilerCallback5(ptr: COpaquePointer) : ICorProfilerCallback4(ptr) {
    fun ConditionalWeakTableElementReferences(cRootRefs: UInt, keyRefIds: CPointer<*>?, valueRefIds: CPointer<*>?, rootIds: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback5_89(ptr, cRootRefs, keyRefIds, valueRefIds, rootIds))
    fun ConditionalWeakTableElementReferences(cRootRefs: UInt, keyRefIds: CValuesRef<*>?, valueRefIds: CValuesRef<*>?, rootIds: CValuesRef<*>?): Int = memScoped { ConditionalWeakTableElementReferences(cRootRefs, keyRefIds?.getPointer(this), valueRefIds?.getPointer(this), rootIds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL)
    }
}

interface ICorProfilerCallback5Impl : ICorProfilerCallback4Impl {
    fun ConditionalWeakTableElementReferences(cRootRefs: UInt, keyRefIds: COpaquePointer?, valueRefIds: COpaquePointer?, rootIds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback5Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback5Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback5Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback5Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback5Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback5Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback6_90(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICorProfilerCallback6(ptr: COpaquePointer) : ICorProfilerCallback5(ptr) {
    fun GetAssemblyReferences(wszAssemblyPath: CPointer<*>?, pAsmRefProvider: CPointer<*>?): Int = checkHresult(abiICorProfilerCallback6_90(ptr, wszAssemblyPath, pAsmRefProvider))
    fun GetAssemblyReferences(wszAssemblyPath: CValuesRef<*>?, pAsmRefProvider: CValuesRef<*>?): Int = memScoped { GetAssemblyReferences(wszAssemblyPath?.getPointer(this), pAsmRefProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL)
    }
}

interface ICorProfilerCallback6Impl : ICorProfilerCallback5Impl {
    fun GetAssemblyReferences(wszAssemblyPath: COpaquePointer?, pAsmRefProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback6Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback6Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback6Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback6Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback6Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback6Impl).GetAssemblyReferences(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback7_91(self: COpaquePointer?, a0: ULong): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICorProfilerCallback7(ptr: COpaquePointer) : ICorProfilerCallback6(ptr) {
    fun ModuleInMemorySymbolsUpdated(moduleId: ULong): Int = checkHresult(abiICorProfilerCallback7_91(ptr, moduleId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL)
    }
}

interface ICorProfilerCallback7Impl : ICorProfilerCallback6Impl {
    fun ModuleInMemorySymbolsUpdated(moduleId: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL), guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback7Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback7Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback7Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback7Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback7Impl).GetAssemblyReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback7Impl).ModuleInMemorySymbolsUpdated(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback8_92(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), a3.toInt())

private fun abiICorProfilerCallback8_93(self: COpaquePointer?, a0: ULong, a1: Int, a2: Int): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1, a2)

open class ICorProfilerCallback8(ptr: COpaquePointer) : ICorProfilerCallback7(ptr) {
    fun DynamicMethodJITCompilationStarted(functionId: ULong, fIsSafeToBlock: Int, pILHeader: CPointer<*>?, cbILHeader: UInt): Int = checkHresult(abiICorProfilerCallback8_92(ptr, functionId, fIsSafeToBlock, pILHeader, cbILHeader))
    fun DynamicMethodJITCompilationStarted(functionId: ULong, fIsSafeToBlock: Int, pILHeader: CValuesRef<*>?, cbILHeader: UInt): Int = memScoped { DynamicMethodJITCompilationStarted(functionId, fIsSafeToBlock, pILHeader?.getPointer(this), cbILHeader) }
    fun DynamicMethodJITCompilationFinished(functionId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int = checkHresult(abiICorProfilerCallback8_93(ptr, functionId, hrStatus, fIsSafeToBlock))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL)
    }
}

interface ICorProfilerCallback8Impl : ICorProfilerCallback7Impl {
    fun DynamicMethodJITCompilationStarted(functionId: ULong, fIsSafeToBlock: Int, pILHeader: COpaquePointer?, cbILHeader: UInt): Int
    fun DynamicMethodJITCompilationFinished(functionId: ULong, hrStatus: Int, fIsSafeToBlock: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL), guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL), guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback8Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback8Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback8Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback8Impl).GetAssemblyReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback8Impl).ModuleInMemorySymbolsUpdated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback8Impl).DynamicMethodJITCompilationStarted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback8Impl).DynamicMethodJITCompilationFinished(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerCallback9_94(self: COpaquePointer?, a0: ULong): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ICorProfilerCallback9(ptr: COpaquePointer) : ICorProfilerCallback8(ptr) {
    fun DynamicMethodUnloaded(functionId: ULong): Int = checkHresult(abiICorProfilerCallback9_94(ptr, functionId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27583ec3u, 0xc8f5u, 0x482fu, 0x8052194b8ce4705auL)
    }
}

interface ICorProfilerCallback9Impl : ICorProfilerCallback8Impl {
    fun DynamicMethodUnloaded(functionId: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27583ec3u, 0xc8f5u, 0x482fu, 0x8052194b8ce4705auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27583ec3u, 0xc8f5u, 0x482fu, 0x8052194b8ce4705auL), guidOf(0x5bed9b15u, 0xc079u, 0x4d47u, 0xbfe2215a140c07e0uL), guidOf(0xf76a2dbau, 0x1d52u, 0x4539u, 0x866c2aa518f9efc3uL), guidOf(0xfc13df4bu, 0x4448u, 0x4f4fu, 0x950cba8d19d00c36uL), guidOf(0x8dfba405u, 0x8c9fu, 0x45f8u, 0xbffa83b14cef78b5uL), guidOf(0x7b63b2e3u, 0x107du, 0x4d48u, 0xb2f6f61e229470d2uL), guidOf(0x4fd2ed52u, 0x7731u, 0x4b8du, 0x946903d2cc3086c5uL), guidOf(0x8a8cc829u, 0xccf2u, 0x49feu, 0xbbae0f022228071auL), guidOf(0x176fbed1u, 0xa55cu, 0x4796u, 0x98caa9da0ef883e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).AppDomainCreationStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).AppDomainCreationFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).AppDomainShutdownStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).AppDomainShutdownFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).AssemblyLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).AssemblyLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).AssemblyUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).AssemblyUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleAttachedToAssembly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ClassLoadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ClassLoadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ClassUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ClassUnloadFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).FunctionUnloadStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).JITCompilationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).JITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).JITCachedFunctionSearchStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).JITCachedFunctionSearchFinished(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).JITFunctionPitched(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).JITInlining(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ThreadCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ThreadDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as ICorProfilerCallback9Impl).ThreadAssignedToOSThread(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingClientInvocationStarted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingClientSendingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingClientReceivingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingClientInvocationFinished() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingServerReceivingMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingServerInvocationStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingServerInvocationReturned() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).RemotingServerSendingReply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).UnmanagedToManagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ManagedToUnmanagedTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeSuspendStarted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeSuspendFinished() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeSuspendAborted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeResumeStarted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeResumeFinished() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeThreadSuspended(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).RuntimeThreadResumed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).MovedReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ObjectAllocated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ObjectsAllocatedByClass(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ObjectReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RootReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionThrown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionSearchFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionSearchFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionSearchFilterEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionSearchFilterLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionSearchCatcherFound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionOSHandlerEnter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionOSHandlerLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionUnwindFunctionEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionUnwindFunctionLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionUnwindFinallyEnter(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionUnwindFinallyLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionCatcherEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionCatcherLeave() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback9Impl).COMClassicVTableCreated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).COMClassicVTableDestroyed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionCLRCatcherFound() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ExceptionCLRCatcherExecute() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ThreadNameChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).GarbageCollectionStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).SurvivingReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).GarbageCollectionFinished() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).FinalizeableObjectQueued(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).RootReferences2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).HandleCreated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).HandleDestroyed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICorProfilerCallback9Impl).InitializeForAttach(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ProfilerAttachComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ProfilerDetachSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ReJITCompilationStarted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).GetReJITParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Int, a3: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ReJITCompilationFinished(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).ReJITError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).MovedReferences2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).SurvivingReferences2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).ConditionalWeakTableElementReferences(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerCallback9Impl).GetAssemblyReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).ModuleInMemorySymbolsUpdated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICorProfilerCallback9Impl).DynamicMethodJITCompilationStarted(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ICorProfilerCallback9Impl).DynamicMethodJITCompilationFinished(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerCallback9Impl).DynamicMethodUnloaded(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerFunctionControl_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerFunctionControl_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICorProfilerFunctionControl_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ICorProfilerFunctionControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCodegenFlags(flags: UInt): Int = checkHresult(abiICorProfilerFunctionControl_3(ptr, flags))
    fun SetILFunctionBody(cbNewILMethodHeader: UInt, pbNewILMethodHeader: CPointer<*>?): Int = checkHresult(abiICorProfilerFunctionControl_4(ptr, cbNewILMethodHeader, pbNewILMethodHeader))
    fun SetILFunctionBody(cbNewILMethodHeader: UInt, pbNewILMethodHeader: CValuesRef<*>?): Int = memScoped { SetILFunctionBody(cbNewILMethodHeader, pbNewILMethodHeader?.getPointer(this)) }
    fun SetILInstrumentedCodeMap(cILMapEntries: UInt, rgILMapEntries: CPointer<*>?): Int = checkHresult(abiICorProfilerFunctionControl_5(ptr, cILMapEntries, rgILMapEntries))
    fun SetILInstrumentedCodeMap(cILMapEntries: UInt, rgILMapEntries: CValuesRef<*>?): Int = memScoped { SetILInstrumentedCodeMap(cILMapEntries, rgILMapEntries?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0963021u, 0xe1eau, 0x4732u, 0x8581e01b0bd3c0c6uL)
    }
}

interface ICorProfilerFunctionControlImpl {
    fun SetCodegenFlags(flags: UInt): Int
    fun SetILFunctionBody(cbNewILMethodHeader: UInt, pbNewILMethodHeader: COpaquePointer?): Int
    fun SetILInstrumentedCodeMap(cILMapEntries: UInt, rgILMapEntries: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0963021u, 0xe1eau, 0x4732u, 0x8581e01b0bd3c0c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0963021u, 0xe1eau, 0x4732u, 0x8581e01b0bd3c0c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerFunctionControlImpl).SetCodegenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionControlImpl).SetILFunctionBody(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionControlImpl).SetILInstrumentedCodeMap(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerFunctionEnum_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerFunctionEnum_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerFunctionEnum_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerFunctionEnum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerFunctionEnum_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerFunctionEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Skip(celt: UInt): Int = checkHresult(abiICorProfilerFunctionEnum_3(ptr, celt))
    fun Reset(): Int = checkHresult(abiICorProfilerFunctionEnum_4(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerFunctionEnum_5(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiICorProfilerFunctionEnum_6(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun Next(celt: UInt, ids: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiICorProfilerFunctionEnum_7(ptr, celt, ids, pceltFetched))
    fun Next(celt: UInt, ids: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ids?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff71301au, 0xb994u, 0x429du, 0xa10bb345a65280efuL)
    }
}

interface ICorProfilerFunctionEnumImpl {
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int
    fun Next(celt: UInt, ids: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff71301au, 0xb994u, 0x429du, 0xa10bb345a65280efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff71301au, 0xb994u, 0x429du, 0xa10bb345a65280efuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerFunctionEnumImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionEnumImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionEnumImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionEnumImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerFunctionEnumImpl).Next(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_4(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerInfo_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiICorProfilerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorProfilerInfo_8(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerInfo_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_10(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_11(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3))

private fun abiICorProfilerInfo_12(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo_14(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiICorProfilerInfo_15(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3))

private fun abiICorProfilerInfo_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerInfo_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo_19(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3))

private fun abiICorProfilerInfo_20(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiICorProfilerInfo_21(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo_22(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo_23(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_24(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerInfo_25(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiICorProfilerInfo_26(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiICorProfilerInfo_27(self: COpaquePointer?, a0: ULong): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerInfo_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerInfo_29(self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, a2.toInt(), address(a3))

private fun abiICorProfilerInfo_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo_32(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICorProfilerInfo_34(self: COpaquePointer?, a0: UInt): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerInfo_35(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

open class ICorProfilerInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClassFromObject(objectId: ULong, pClassId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_3(ptr, objectId, pClassId))
    fun GetClassFromObject(objectId: ULong, pClassId: CValuesRef<*>?): Int = memScoped { GetClassFromObject(objectId, pClassId?.getPointer(this)) }
    fun GetClassFromToken(moduleId: ULong, typeDef: UInt, pClassId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_4(ptr, moduleId, typeDef, pClassId))
    fun GetClassFromToken(moduleId: ULong, typeDef: UInt, pClassId: CValuesRef<*>?): Int = memScoped { GetClassFromToken(moduleId, typeDef, pClassId?.getPointer(this)) }
    fun GetCodeInfo(functionId: ULong, pStart: CPointer<*>?, pcSize: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_5(ptr, functionId, pStart, pcSize))
    fun GetCodeInfo(functionId: ULong, pStart: CValuesRef<*>?, pcSize: CValuesRef<*>?): Int = memScoped { GetCodeInfo(functionId, pStart?.getPointer(this), pcSize?.getPointer(this)) }
    fun GetEventMask(pdwEvents: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_6(ptr, pdwEvents))
    fun GetEventMask(pdwEvents: CValuesRef<*>?): Int = memScoped { GetEventMask(pdwEvents?.getPointer(this)) }
    fun GetFunctionFromIP(ip: CPointer<*>?, pFunctionId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_7(ptr, ip, pFunctionId))
    fun GetFunctionFromIP(ip: CValuesRef<*>?, pFunctionId: CValuesRef<*>?): Int = memScoped { GetFunctionFromIP(ip?.getPointer(this), pFunctionId?.getPointer(this)) }
    fun GetFunctionFromToken(moduleId: ULong, token: UInt, pFunctionId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_8(ptr, moduleId, token, pFunctionId))
    fun GetFunctionFromToken(moduleId: ULong, token: UInt, pFunctionId: CValuesRef<*>?): Int = memScoped { GetFunctionFromToken(moduleId, token, pFunctionId?.getPointer(this)) }
    fun GetHandleFromThread(threadId: ULong, phThread: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_9(ptr, threadId, phThread))
    fun GetHandleFromThread(threadId: ULong, phThread: CValuesRef<*>?): Int = memScoped { GetHandleFromThread(threadId, phThread?.getPointer(this)) }
    fun GetObjectSize(objectId: ULong, pcSize: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_10(ptr, objectId, pcSize))
    fun GetObjectSize(objectId: ULong, pcSize: CValuesRef<*>?): Int = memScoped { GetObjectSize(objectId, pcSize?.getPointer(this)) }
    fun IsArrayClass(classId: ULong, pBaseElemType: CPointer<*>?, pBaseClassId: CPointer<*>?, pcRank: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_11(ptr, classId, pBaseElemType, pBaseClassId, pcRank))
    fun IsArrayClass(classId: ULong, pBaseElemType: CValuesRef<*>?, pBaseClassId: CValuesRef<*>?, pcRank: CValuesRef<*>?): Int = memScoped { IsArrayClass(classId, pBaseElemType?.getPointer(this), pBaseClassId?.getPointer(this), pcRank?.getPointer(this)) }
    fun GetThreadInfo(threadId: ULong, pdwWin32ThreadId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_12(ptr, threadId, pdwWin32ThreadId))
    fun GetThreadInfo(threadId: ULong, pdwWin32ThreadId: CValuesRef<*>?): Int = memScoped { GetThreadInfo(threadId, pdwWin32ThreadId?.getPointer(this)) }
    fun GetCurrentThreadID(pThreadId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_13(ptr, pThreadId))
    fun GetCurrentThreadID(pThreadId: CValuesRef<*>?): Int = memScoped { GetCurrentThreadID(pThreadId?.getPointer(this)) }
    fun GetClassIDInfo(classId: ULong, pModuleId: CPointer<*>?, pTypeDefToken: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_14(ptr, classId, pModuleId, pTypeDefToken))
    fun GetClassIDInfo(classId: ULong, pModuleId: CValuesRef<*>?, pTypeDefToken: CValuesRef<*>?): Int = memScoped { GetClassIDInfo(classId, pModuleId?.getPointer(this), pTypeDefToken?.getPointer(this)) }
    fun GetFunctionInfo(functionId: ULong, pClassId: CPointer<*>?, pModuleId: CPointer<*>?, pToken: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_15(ptr, functionId, pClassId, pModuleId, pToken))
    fun GetFunctionInfo(functionId: ULong, pClassId: CValuesRef<*>?, pModuleId: CValuesRef<*>?, pToken: CValuesRef<*>?): Int = memScoped { GetFunctionInfo(functionId, pClassId?.getPointer(this), pModuleId?.getPointer(this), pToken?.getPointer(this)) }
    fun SetEventMask(dwEvents: UInt): Int = checkHresult(abiICorProfilerInfo_16(ptr, dwEvents))
    fun SetEnterLeaveFunctionHooks(pFuncEnter: CPointer<*>?, pFuncLeave: CPointer<*>?, pFuncTailcall: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_17(ptr, pFuncEnter, pFuncLeave, pFuncTailcall))
    fun SetEnterLeaveFunctionHooks(pFuncEnter: CValuesRef<*>?, pFuncLeave: CValuesRef<*>?, pFuncTailcall: CValuesRef<*>?): Int = memScoped { SetEnterLeaveFunctionHooks(pFuncEnter?.getPointer(this), pFuncLeave?.getPointer(this), pFuncTailcall?.getPointer(this)) }
    fun SetFunctionIDMapper(pFunc: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_18(ptr, pFunc))
    fun SetFunctionIDMapper(pFunc: CValuesRef<*>?): Int = memScoped { SetFunctionIDMapper(pFunc?.getPointer(this)) }
    fun GetTokenAndMetaDataFromFunction(functionId: ULong, riid: CPointer<*>?, ppImport: CPointer<*>?, pToken: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_19(ptr, functionId, riid, ppImport, pToken))
    fun GetTokenAndMetaDataFromFunction(functionId: ULong, riid: CValuesRef<*>?, ppImport: CValuesRef<*>?, pToken: CValuesRef<*>?): Int = memScoped { GetTokenAndMetaDataFromFunction(functionId, riid?.getPointer(this), ppImport?.getPointer(this), pToken?.getPointer(this)) }
    fun GetModuleInfo(moduleId: ULong, ppBaseLoadAddress: CPointer<*>?, cchName: UInt, pcchName: CPointer<*>?, szName: CPointer<*>?, pAssemblyId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_20(ptr, moduleId, ppBaseLoadAddress, cchName, pcchName, szName, pAssemblyId))
    fun GetModuleInfo(moduleId: ULong, ppBaseLoadAddress: CValuesRef<*>?, cchName: UInt, pcchName: CValuesRef<*>?, szName: CValuesRef<*>?, pAssemblyId: CValuesRef<*>?): Int = memScoped { GetModuleInfo(moduleId, ppBaseLoadAddress?.getPointer(this), cchName, pcchName?.getPointer(this), szName?.getPointer(this), pAssemblyId?.getPointer(this)) }
    fun GetModuleMetaData(moduleId: ULong, dwOpenFlags: UInt, riid: CPointer<*>?, ppOut: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_21(ptr, moduleId, dwOpenFlags, riid, ppOut))
    fun GetModuleMetaData(moduleId: ULong, dwOpenFlags: UInt, riid: CValuesRef<*>?, ppOut: CValuesRef<*>?): Int = memScoped { GetModuleMetaData(moduleId, dwOpenFlags, riid?.getPointer(this), ppOut?.getPointer(this)) }
    fun GetILFunctionBody(moduleId: ULong, methodId: UInt, ppMethodHeader: CPointer<*>?, pcbMethodSize: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_22(ptr, moduleId, methodId, ppMethodHeader, pcbMethodSize))
    fun GetILFunctionBody(moduleId: ULong, methodId: UInt, ppMethodHeader: CValuesRef<*>?, pcbMethodSize: CValuesRef<*>?): Int = memScoped { GetILFunctionBody(moduleId, methodId, ppMethodHeader?.getPointer(this), pcbMethodSize?.getPointer(this)) }
    fun GetILFunctionBodyAllocator(moduleId: ULong, ppMalloc: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_23(ptr, moduleId, ppMalloc))
    fun GetILFunctionBodyAllocator(moduleId: ULong, ppMalloc: CValuesRef<*>?): Int = memScoped { GetILFunctionBodyAllocator(moduleId, ppMalloc?.getPointer(this)) }
    fun SetILFunctionBody(moduleId: ULong, methodid: UInt, pbNewILMethodHeader: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_24(ptr, moduleId, methodid, pbNewILMethodHeader))
    fun SetILFunctionBody(moduleId: ULong, methodid: UInt, pbNewILMethodHeader: CValuesRef<*>?): Int = memScoped { SetILFunctionBody(moduleId, methodid, pbNewILMethodHeader?.getPointer(this)) }
    fun GetAppDomainInfo(appDomainId: ULong, cchName: UInt, pcchName: CPointer<*>?, szName: CPointer<*>?, pProcessId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_25(ptr, appDomainId, cchName, pcchName, szName, pProcessId))
    fun GetAppDomainInfo(appDomainId: ULong, cchName: UInt, pcchName: CValuesRef<*>?, szName: CValuesRef<*>?, pProcessId: CValuesRef<*>?): Int = memScoped { GetAppDomainInfo(appDomainId, cchName, pcchName?.getPointer(this), szName?.getPointer(this), pProcessId?.getPointer(this)) }
    fun GetAssemblyInfo(assemblyId: ULong, cchName: UInt, pcchName: CPointer<*>?, szName: CPointer<*>?, pAppDomainId: CPointer<*>?, pModuleId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_26(ptr, assemblyId, cchName, pcchName, szName, pAppDomainId, pModuleId))
    fun GetAssemblyInfo(assemblyId: ULong, cchName: UInt, pcchName: CValuesRef<*>?, szName: CValuesRef<*>?, pAppDomainId: CValuesRef<*>?, pModuleId: CValuesRef<*>?): Int = memScoped { GetAssemblyInfo(assemblyId, cchName, pcchName?.getPointer(this), szName?.getPointer(this), pAppDomainId?.getPointer(this), pModuleId?.getPointer(this)) }
    fun SetFunctionReJIT(functionId: ULong): Int = checkHresult(abiICorProfilerInfo_27(ptr, functionId))
    fun ForceGC(): Int = checkHresult(abiICorProfilerInfo_28(ptr))
    fun SetILInstrumentedCodeMap(functionId: ULong, fStartJit: Int, cILMapEntries: UInt, rgILMapEntries: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_29(ptr, functionId, fStartJit, cILMapEntries, rgILMapEntries))
    fun SetILInstrumentedCodeMap(functionId: ULong, fStartJit: Int, cILMapEntries: UInt, rgILMapEntries: CValuesRef<*>?): Int = memScoped { SetILInstrumentedCodeMap(functionId, fStartJit, cILMapEntries, rgILMapEntries?.getPointer(this)) }
    fun GetInprocInspectionInterface(ppicd: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_30(ptr, ppicd))
    fun GetInprocInspectionInterface(ppicd: CValuesRef<*>?): Int = memScoped { GetInprocInspectionInterface(ppicd?.getPointer(this)) }
    fun GetInprocInspectionIThisThread(ppicd: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_31(ptr, ppicd))
    fun GetInprocInspectionIThisThread(ppicd: CValuesRef<*>?): Int = memScoped { GetInprocInspectionIThisThread(ppicd?.getPointer(this)) }
    fun GetThreadContext(threadId: ULong, pContextId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_32(ptr, threadId, pContextId))
    fun GetThreadContext(threadId: ULong, pContextId: CValuesRef<*>?): Int = memScoped { GetThreadContext(threadId, pContextId?.getPointer(this)) }
    fun BeginInprocDebugging(fThisThreadOnly: Int, pdwProfilerContext: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_33(ptr, fThisThreadOnly, pdwProfilerContext))
    fun BeginInprocDebugging(fThisThreadOnly: Int, pdwProfilerContext: CValuesRef<*>?): Int = memScoped { BeginInprocDebugging(fThisThreadOnly, pdwProfilerContext?.getPointer(this)) }
    fun EndInprocDebugging(dwProfilerContext: UInt): Int = checkHresult(abiICorProfilerInfo_34(ptr, dwProfilerContext))
    fun GetILToNativeMapping(functionId: ULong, cMap: UInt, pcMap: CPointer<*>?, map: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo_35(ptr, functionId, cMap, pcMap, map))
    fun GetILToNativeMapping(functionId: ULong, cMap: UInt, pcMap: CValuesRef<*>?, map: CValuesRef<*>?): Int = memScoped { GetILToNativeMapping(functionId, cMap, pcMap?.getPointer(this), map?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)
    }
}

interface ICorProfilerInfoImpl {
    fun GetClassFromObject(objectId: ULong, pClassId: COpaquePointer?): Int
    fun GetClassFromToken(moduleId: ULong, typeDef: UInt, pClassId: COpaquePointer?): Int
    fun GetCodeInfo(functionId: ULong, pStart: COpaquePointer?, pcSize: COpaquePointer?): Int
    fun GetEventMask(pdwEvents: COpaquePointer?): Int
    fun GetFunctionFromIP(ip: COpaquePointer?, pFunctionId: COpaquePointer?): Int
    fun GetFunctionFromToken(moduleId: ULong, token: UInt, pFunctionId: COpaquePointer?): Int
    fun GetHandleFromThread(threadId: ULong, phThread: COpaquePointer?): Int
    fun GetObjectSize(objectId: ULong, pcSize: COpaquePointer?): Int
    fun IsArrayClass(classId: ULong, pBaseElemType: COpaquePointer?, pBaseClassId: COpaquePointer?, pcRank: COpaquePointer?): Int
    fun GetThreadInfo(threadId: ULong, pdwWin32ThreadId: COpaquePointer?): Int
    fun GetCurrentThreadID(pThreadId: COpaquePointer?): Int
    fun GetClassIDInfo(classId: ULong, pModuleId: COpaquePointer?, pTypeDefToken: COpaquePointer?): Int
    fun GetFunctionInfo(functionId: ULong, pClassId: COpaquePointer?, pModuleId: COpaquePointer?, pToken: COpaquePointer?): Int
    fun SetEventMask(dwEvents: UInt): Int
    fun SetEnterLeaveFunctionHooks(pFuncEnter: COpaquePointer?, pFuncLeave: COpaquePointer?, pFuncTailcall: COpaquePointer?): Int
    fun SetFunctionIDMapper(pFunc: COpaquePointer?): Int
    fun GetTokenAndMetaDataFromFunction(functionId: ULong, riid: COpaquePointer?, ppImport: COpaquePointer?, pToken: COpaquePointer?): Int
    fun GetModuleInfo(moduleId: ULong, ppBaseLoadAddress: COpaquePointer?, cchName: UInt, pcchName: COpaquePointer?, szName: COpaquePointer?, pAssemblyId: COpaquePointer?): Int
    fun GetModuleMetaData(moduleId: ULong, dwOpenFlags: UInt, riid: COpaquePointer?, ppOut: COpaquePointer?): Int
    fun GetILFunctionBody(moduleId: ULong, methodId: UInt, ppMethodHeader: COpaquePointer?, pcbMethodSize: COpaquePointer?): Int
    fun GetILFunctionBodyAllocator(moduleId: ULong, ppMalloc: COpaquePointer?): Int
    fun SetILFunctionBody(moduleId: ULong, methodid: UInt, pbNewILMethodHeader: COpaquePointer?): Int
    fun GetAppDomainInfo(appDomainId: ULong, cchName: UInt, pcchName: COpaquePointer?, szName: COpaquePointer?, pProcessId: COpaquePointer?): Int
    fun GetAssemblyInfo(assemblyId: ULong, cchName: UInt, pcchName: COpaquePointer?, szName: COpaquePointer?, pAppDomainId: COpaquePointer?, pModuleId: COpaquePointer?): Int
    fun SetFunctionReJIT(functionId: ULong): Int
    fun ForceGC(): Int
    fun SetILInstrumentedCodeMap(functionId: ULong, fStartJit: Int, cILMapEntries: UInt, rgILMapEntries: COpaquePointer?): Int
    fun GetInprocInspectionInterface(ppicd: COpaquePointer?): Int
    fun GetInprocInspectionIThisThread(ppicd: COpaquePointer?): Int
    fun GetThreadContext(threadId: ULong, pContextId: COpaquePointer?): Int
    fun BeginInprocDebugging(fThisThreadOnly: Int, pdwProfilerContext: COpaquePointer?): Int
    fun EndInprocDebugging(dwProfilerContext: UInt): Int
    fun GetILToNativeMapping(functionId: ULong, cMap: UInt, pcMap: COpaquePointer?, map: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfoImpl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfoImpl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfoImpl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfoImpl).GetILToNativeMapping(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo10_93(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiICorProfilerInfo10_94(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo10_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo10_96(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo10_97(self: COpaquePointer?): Int = method(self, 97).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerInfo10_98(self: COpaquePointer?): Int = method(self, 98).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICorProfilerInfo10(ptr: COpaquePointer) : ICorProfilerInfo9(ptr) {
    fun EnumerateObjectReferences(objectId: ULong, callback: CPointer<*>?, clientData: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo10_93(ptr, objectId, callback, clientData))
    fun EnumerateObjectReferences(objectId: ULong, callback: CValuesRef<*>?, clientData: CValuesRef<*>?): Int = memScoped { EnumerateObjectReferences(objectId, callback?.getPointer(this), clientData?.getPointer(this)) }
    fun IsFrozenObject(objectId: ULong, pbFrozen: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo10_94(ptr, objectId, pbFrozen))
    fun IsFrozenObject(objectId: ULong, pbFrozen: CValuesRef<*>?): Int = memScoped { IsFrozenObject(objectId, pbFrozen?.getPointer(this)) }
    fun GetLOHObjectSizeThreshold(pThreshold: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo10_95(ptr, pThreshold))
    fun GetLOHObjectSizeThreshold(pThreshold: CValuesRef<*>?): Int = memScoped { GetLOHObjectSizeThreshold(pThreshold?.getPointer(this)) }
    fun RequestReJITWithInliners(dwRejitFlags: UInt, cFunctions: UInt, moduleIds: CPointer<*>?, methodIds: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo10_96(ptr, dwRejitFlags, cFunctions, moduleIds, methodIds))
    fun RequestReJITWithInliners(dwRejitFlags: UInt, cFunctions: UInt, moduleIds: CValuesRef<*>?, methodIds: CValuesRef<*>?): Int = memScoped { RequestReJITWithInliners(dwRejitFlags, cFunctions, moduleIds?.getPointer(this), methodIds?.getPointer(this)) }
    fun SuspendRuntime(): Int = checkHresult(abiICorProfilerInfo10_97(ptr))
    fun ResumeRuntime(): Int = checkHresult(abiICorProfilerInfo10_98(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL)
    }
}

interface ICorProfilerInfo10Impl : ICorProfilerInfo9Impl {
    fun EnumerateObjectReferences(objectId: ULong, callback: COpaquePointer?, clientData: COpaquePointer?): Int
    fun IsFrozenObject(objectId: ULong, pbFrozen: COpaquePointer?): Int
    fun GetLOHObjectSizeThreshold(pThreshold: COpaquePointer?): Int
    fun RequestReJITWithInliners(dwRejitFlags: UInt, cFunctions: UInt, moduleIds: COpaquePointer?, methodIds: COpaquePointer?): Int
    fun SuspendRuntime(): Int
    fun ResumeRuntime(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL), guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo10Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo10Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo10Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo10Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo10Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo10Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetCodeInfo4(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).EnumerateObjectReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).IsFrozenObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).GetLOHObjectSizeThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).RequestReJITWithInliners(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).SuspendRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo10Impl).ResumeRuntime() } },
            ))
        }
    }
}

private fun abiICorProfilerInfo11_99(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo11_100(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICorProfilerInfo11(ptr: COpaquePointer) : ICorProfilerInfo10(ptr) {
    fun GetEnvironmentVariableA(szName: CPointer<*>?, cchValue: UInt, pcchValue: CPointer<*>?, szValue: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo11_99(ptr, szName, cchValue, pcchValue, szValue))
    fun GetEnvironmentVariableA(szName: CValuesRef<*>?, cchValue: UInt, pcchValue: CValuesRef<*>?, szValue: CValuesRef<*>?): Int = memScoped { GetEnvironmentVariableA(szName?.getPointer(this), cchValue, pcchValue?.getPointer(this), szValue?.getPointer(this)) }
    fun SetEnvironmentVariable(szName: CPointer<*>?, szValue: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo11_100(ptr, szName, szValue))
    fun SetEnvironmentVariable(szName: CValuesRef<*>?, szValue: CValuesRef<*>?): Int = memScoped { SetEnvironmentVariable(szName?.getPointer(this), szValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL)
    }
}

interface ICorProfilerInfo11Impl : ICorProfilerInfo10Impl {
    fun GetEnvironmentVariableA(szName: COpaquePointer?, cchValue: UInt, pcchValue: COpaquePointer?, szValue: COpaquePointer?): Int
    fun SetEnvironmentVariable(szName: COpaquePointer?, szValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL), guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL), guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo11Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo11Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo11Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo11Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo11Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetCodeInfo4(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).EnumerateObjectReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).IsFrozenObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetLOHObjectSizeThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).RequestReJITWithInliners(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SuspendRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).ResumeRuntime() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).GetEnvironmentVariableA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo11Impl).SetEnvironmentVariable(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo12_101(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiICorProfilerInfo12_102(self: COpaquePointer?, a0: ULong, a1: CValue<COR_PRF_EVENTPIPE_PROVIDER_CONFIG>): Int = memScoped { method(self, 102).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), byValue(a1.getPointer(this), sizeOf<COR_PRF_EVENTPIPE_PROVIDER_CONFIG>())) }

private fun abiICorProfilerInfo12_103(self: COpaquePointer?, a0: ULong): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerInfo12_104(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorProfilerInfo12_105(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo12_106(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: ULong, a4: UInt, a5: UInt, a6: UByte, a7: Int, a8: UInt, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), a3.toLong(), a4.toInt(), a5.toInt(), a6.toInt(), a7, a8.toInt(), address(a9), address(a10))

private fun abiICorProfilerInfo12_107(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3), address(a4))

open class ICorProfilerInfo12(ptr: COpaquePointer) : ICorProfilerInfo11(ptr) {
    fun EventPipeStartSession(cProviderConfigs: UInt, pProviderConfigs: CPointer<*>?, requestRundown: Int, pSession: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo12_101(ptr, cProviderConfigs, pProviderConfigs, requestRundown, pSession))
    fun EventPipeStartSession(cProviderConfigs: UInt, pProviderConfigs: CValuesRef<*>?, requestRundown: Int, pSession: CValuesRef<*>?): Int = memScoped { EventPipeStartSession(cProviderConfigs, pProviderConfigs?.getPointer(this), requestRundown, pSession?.getPointer(this)) }
    fun EventPipeAddProviderToSession(session: ULong, providerConfig: CValue<COR_PRF_EVENTPIPE_PROVIDER_CONFIG>): Int = checkHresult(abiICorProfilerInfo12_102(ptr, session, providerConfig))
    fun EventPipeStopSession(session: ULong): Int = checkHresult(abiICorProfilerInfo12_103(ptr, session))
    fun EventPipeCreateProvider(providerName: CPointer<*>?, pProvider: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo12_104(ptr, providerName, pProvider))
    fun EventPipeCreateProvider(providerName: CValuesRef<*>?, pProvider: CValuesRef<*>?): Int = memScoped { EventPipeCreateProvider(providerName?.getPointer(this), pProvider?.getPointer(this)) }
    fun EventPipeGetProviderInfo(provider: ULong, cchName: UInt, pcchName: CPointer<*>?, providerName: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo12_105(ptr, provider, cchName, pcchName, providerName))
    fun EventPipeGetProviderInfo(provider: ULong, cchName: UInt, pcchName: CValuesRef<*>?, providerName: CValuesRef<*>?): Int = memScoped { EventPipeGetProviderInfo(provider, cchName, pcchName?.getPointer(this), providerName?.getPointer(this)) }
    fun EventPipeDefineEvent(provider: ULong, eventName: CPointer<*>?, eventID: UInt, keywords: ULong, eventVersion: UInt, level: UInt, opcode: UByte, needStack: Int, cParamDescs: UInt, pParamDescs: CPointer<*>?, pEvent: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo12_106(ptr, provider, eventName, eventID, keywords, eventVersion, level, opcode, needStack, cParamDescs, pParamDescs, pEvent))
    fun EventPipeDefineEvent(provider: ULong, eventName: CValuesRef<*>?, eventID: UInt, keywords: ULong, eventVersion: UInt, level: UInt, opcode: UByte, needStack: Int, cParamDescs: UInt, pParamDescs: CValuesRef<*>?, pEvent: CValuesRef<*>?): Int = memScoped { EventPipeDefineEvent(provider, eventName?.getPointer(this), eventID, keywords, eventVersion, level, opcode, needStack, cParamDescs, pParamDescs?.getPointer(this), pEvent?.getPointer(this)) }
    fun EventPipeWriteEvent(event: ULong, cData: UInt, data: CPointer<*>?, pActivityId: CPointer<*>?, pRelatedActivityId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo12_107(ptr, event, cData, data, pActivityId, pRelatedActivityId))
    fun EventPipeWriteEvent(event: ULong, cData: UInt, data: CValuesRef<*>?, pActivityId: CValuesRef<*>?, pRelatedActivityId: CValuesRef<*>?): Int = memScoped { EventPipeWriteEvent(event, cData, data?.getPointer(this), pActivityId?.getPointer(this), pRelatedActivityId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27b24ccdu, 0x1cb1u, 0x47c5u, 0x96ee98190dc30959uL)
    }
}

interface ICorProfilerInfo12Impl : ICorProfilerInfo11Impl {
    fun EventPipeStartSession(cProviderConfigs: UInt, pProviderConfigs: COpaquePointer?, requestRundown: Int, pSession: COpaquePointer?): Int
    fun EventPipeStopSession(session: ULong): Int
    fun EventPipeCreateProvider(providerName: COpaquePointer?, pProvider: COpaquePointer?): Int
    fun EventPipeGetProviderInfo(provider: ULong, cchName: UInt, pcchName: COpaquePointer?, providerName: COpaquePointer?): Int
    fun EventPipeDefineEvent(provider: ULong, eventName: COpaquePointer?, eventID: UInt, keywords: ULong, eventVersion: UInt, level: UInt, opcode: UByte, needStack: Int, cParamDescs: UInt, pParamDescs: COpaquePointer?, pEvent: COpaquePointer?): Int
    fun EventPipeWriteEvent(event: ULong, cData: UInt, data: COpaquePointer?, pActivityId: COpaquePointer?, pRelatedActivityId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27b24ccdu, 0x1cb1u, 0x47c5u, 0x96ee98190dc30959uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27b24ccdu, 0x1cb1u, 0x47c5u, 0x96ee98190dc30959uL), guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL), guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL), guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo12Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo12Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo12Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo12Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo12Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetCodeInfo4(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EnumerateObjectReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).IsFrozenObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetLOHObjectSizeThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).RequestReJITWithInliners(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SuspendRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).ResumeRuntime() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).GetEnvironmentVariableA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).SetEnvironmentVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeStartSession(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeStopSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeCreateProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeGetProviderInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: ULong, a4: UInt, a5: UInt, a6: UByte, a7: Int, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeDefineEvent(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo12Impl).EventPipeWriteEvent(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo13_108(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiICorProfilerInfo13_109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo13_110(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 110).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICorProfilerInfo13(ptr: COpaquePointer) : ICorProfilerInfo12(ptr) {
    fun CreateHandle(`object`: ULong, type: Int, pHandle: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo13_108(ptr, `object`, type, pHandle))
    fun CreateHandle(`object`: ULong, type: Int, pHandle: CValuesRef<*>?): Int = memScoped { CreateHandle(`object`, type, pHandle?.getPointer(this)) }
    fun DestroyHandle(handle: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo13_109(ptr, handle))
    fun DestroyHandle(handle: CValuesRef<*>?): Int = memScoped { DestroyHandle(handle?.getPointer(this)) }
    fun GetObjectIDFromHandle(handle: CPointer<*>?, pObject: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo13_110(ptr, handle, pObject))
    fun GetObjectIDFromHandle(handle: CValuesRef<*>?, pObject: CValuesRef<*>?): Int = memScoped { GetObjectIDFromHandle(handle?.getPointer(this), pObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e6c7ee2u, 0x701u, 0x4ec2u, 0x9d292e8733b66934uL)
    }
}

interface ICorProfilerInfo13Impl : ICorProfilerInfo12Impl {
    fun CreateHandle(`object`: ULong, type: Int, pHandle: COpaquePointer?): Int
    fun DestroyHandle(handle: COpaquePointer?): Int
    fun GetObjectIDFromHandle(handle: COpaquePointer?, pObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e6c7ee2u, 0x701u, 0x4ec2u, 0x9d292e8733b66934uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e6c7ee2u, 0x701u, 0x4ec2u, 0x9d292e8733b66934uL), guidOf(0x27b24ccdu, 0x1cb1u, 0x47c5u, 0x96ee98190dc30959uL), guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL), guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL), guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo13Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo13Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo13Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo13Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo13Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetCodeInfo4(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EnumerateObjectReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).IsFrozenObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetLOHObjectSizeThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).RequestReJITWithInliners(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SuspendRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).ResumeRuntime() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetEnvironmentVariableA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).SetEnvironmentVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeStartSession(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeStopSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeCreateProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeGetProviderInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: ULong, a4: UInt, a5: UInt, a6: UByte, a7: Int, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeDefineEvent(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).EventPipeWriteEvent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).CreateHandle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).DestroyHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo13Impl).GetObjectIDFromHandle(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo14_111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 111).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo14_112(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 112).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICorProfilerInfo14_113(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 113).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ICorProfilerInfo14(ptr: COpaquePointer) : ICorProfilerInfo13(ptr) {
    fun EnumerateNonGCObjects(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo14_111(ptr, ppEnum))
    fun EnumerateNonGCObjects(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateNonGCObjects(ppEnum?.getPointer(this)) }
    fun GetNonGCHeapBounds(cObjectRanges: UInt, pcObjectRanges: CPointer<*>?, ranges: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo14_112(ptr, cObjectRanges, pcObjectRanges, ranges))
    fun GetNonGCHeapBounds(cObjectRanges: UInt, pcObjectRanges: CValuesRef<*>?, ranges: CValuesRef<*>?): Int = memScoped { GetNonGCHeapBounds(cObjectRanges, pcObjectRanges?.getPointer(this), ranges?.getPointer(this)) }
    fun EventPipeCreateProvider2(providerName: CPointer<*>?, pCallback: CPointer<*>?, pProvider: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo14_113(ptr, providerName, pCallback, pProvider))
    fun EventPipeCreateProvider2(providerName: CValuesRef<*>?, pCallback: CValuesRef<*>?, pProvider: CValuesRef<*>?): Int = memScoped { EventPipeCreateProvider2(providerName?.getPointer(this), pCallback?.getPointer(this), pProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf460e352u, 0xd76du, 0x4fe9u, 0x835ff6af9d6e862duL)
    }
}

interface ICorProfilerInfo14Impl : ICorProfilerInfo13Impl {
    fun EnumerateNonGCObjects(ppEnum: COpaquePointer?): Int
    fun GetNonGCHeapBounds(cObjectRanges: UInt, pcObjectRanges: COpaquePointer?, ranges: COpaquePointer?): Int
    fun EventPipeCreateProvider2(providerName: COpaquePointer?, pCallback: COpaquePointer?, pProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf460e352u, 0xd76du, 0x4fe9u, 0x835ff6af9d6e862duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf460e352u, 0xd76du, 0x4fe9u, 0x835ff6af9d6e862duL), guidOf(0x6e6c7ee2u, 0x701u, 0x4ec2u, 0x9d292e8733b66934uL), guidOf(0x27b24ccdu, 0x1cb1u, 0x47c5u, 0x96ee98190dc30959uL), guidOf(0x6398876u, 0x8987u, 0x4154u, 0xb62140a00d6e4d04uL), guidOf(0x2f1b5152u, 0xc869u, 0x40c9u, 0xaa5f3abe026bd720uL), guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo14Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo14Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo14Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo14Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo14Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetCodeInfo4(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumerateObjectReferences(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).IsFrozenObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetLOHObjectSizeThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).RequestReJITWithInliners(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SuspendRuntime() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).ResumeRuntime() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetEnvironmentVariableA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).SetEnvironmentVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeStartSession(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeStopSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeCreateProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeGetProviderInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: ULong, a4: UInt, a5: UInt, a6: UByte, a7: Int, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeDefineEvent(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeWriteEvent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).CreateHandle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).DestroyHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetObjectIDFromHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EnumerateNonGCObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).GetNonGCHeapBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo14Impl).EventPipeCreateProvider2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo2_36(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt())

private fun abiICorProfilerInfo2_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo2_38(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiICorProfilerInfo2_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo2_40(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiICorProfilerInfo2_41(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiICorProfilerInfo2_42(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo2_43(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiICorProfilerInfo2_44(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), a3.toInt(), address(a4), address(a5))

private fun abiICorProfilerInfo2_45(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo2_46(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiICorProfilerInfo2_47(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo2_48(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo2_49(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerInfo2_50(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), address(a3))

private fun abiICorProfilerInfo2_51(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), address(a3))

private fun abiICorProfilerInfo2_52(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), address(a3))

private fun abiICorProfilerInfo2_53(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiICorProfilerInfo2_54(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICorProfilerInfo2_55(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo2_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICorProfilerInfo2(ptr: COpaquePointer) : ICorProfilerInfo(ptr) {
    fun DoStackSnapshot(thread: ULong, callback: CPointer<*>?, infoFlags: UInt, clientData: CPointer<*>?, context: CPointer<*>?, contextSize: UInt): Int = checkHresult(abiICorProfilerInfo2_36(ptr, thread, callback, infoFlags, clientData, context, contextSize))
    fun DoStackSnapshot(thread: ULong, callback: CValuesRef<*>?, infoFlags: UInt, clientData: CValuesRef<*>?, context: CValuesRef<*>?, contextSize: UInt): Int = memScoped { DoStackSnapshot(thread, callback?.getPointer(this), infoFlags, clientData?.getPointer(this), context?.getPointer(this), contextSize) }
    fun SetEnterLeaveFunctionHooks2(pFuncEnter: CPointer<*>?, pFuncLeave: CPointer<*>?, pFuncTailcall: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_37(ptr, pFuncEnter, pFuncLeave, pFuncTailcall))
    fun SetEnterLeaveFunctionHooks2(pFuncEnter: CValuesRef<*>?, pFuncLeave: CValuesRef<*>?, pFuncTailcall: CValuesRef<*>?): Int = memScoped { SetEnterLeaveFunctionHooks2(pFuncEnter?.getPointer(this), pFuncLeave?.getPointer(this), pFuncTailcall?.getPointer(this)) }
    fun GetFunctionInfo2(funcId: ULong, frameInfo: ULong, pClassId: CPointer<*>?, pModuleId: CPointer<*>?, pToken: CPointer<*>?, cTypeArgs: UInt, pcTypeArgs: CPointer<*>?, typeArgs: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_38(ptr, funcId, frameInfo, pClassId, pModuleId, pToken, cTypeArgs, pcTypeArgs, typeArgs))
    fun GetFunctionInfo2(funcId: ULong, frameInfo: ULong, pClassId: CValuesRef<*>?, pModuleId: CValuesRef<*>?, pToken: CValuesRef<*>?, cTypeArgs: UInt, pcTypeArgs: CValuesRef<*>?, typeArgs: CValuesRef<*>?): Int = memScoped { GetFunctionInfo2(funcId, frameInfo, pClassId?.getPointer(this), pModuleId?.getPointer(this), pToken?.getPointer(this), cTypeArgs, pcTypeArgs?.getPointer(this), typeArgs?.getPointer(this)) }
    fun GetStringLayout(pBufferLengthOffset: CPointer<*>?, pStringLengthOffset: CPointer<*>?, pBufferOffset: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_39(ptr, pBufferLengthOffset, pStringLengthOffset, pBufferOffset))
    fun GetStringLayout(pBufferLengthOffset: CValuesRef<*>?, pStringLengthOffset: CValuesRef<*>?, pBufferOffset: CValuesRef<*>?): Int = memScoped { GetStringLayout(pBufferLengthOffset?.getPointer(this), pStringLengthOffset?.getPointer(this), pBufferOffset?.getPointer(this)) }
    fun GetClassLayout(classID: ULong, rFieldOffset: CPointer<*>?, cFieldOffset: UInt, pcFieldOffset: CPointer<*>?, pulClassSize: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_40(ptr, classID, rFieldOffset, cFieldOffset, pcFieldOffset, pulClassSize))
    fun GetClassLayout(classID: ULong, rFieldOffset: CValuesRef<*>?, cFieldOffset: UInt, pcFieldOffset: CValuesRef<*>?, pulClassSize: CValuesRef<*>?): Int = memScoped { GetClassLayout(classID, rFieldOffset?.getPointer(this), cFieldOffset, pcFieldOffset?.getPointer(this), pulClassSize?.getPointer(this)) }
    fun GetClassIDInfo2(classId: ULong, pModuleId: CPointer<*>?, pTypeDefToken: CPointer<*>?, pParentClassId: CPointer<*>?, cNumTypeArgs: UInt, pcNumTypeArgs: CPointer<*>?, typeArgs: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_41(ptr, classId, pModuleId, pTypeDefToken, pParentClassId, cNumTypeArgs, pcNumTypeArgs, typeArgs))
    fun GetClassIDInfo2(classId: ULong, pModuleId: CValuesRef<*>?, pTypeDefToken: CValuesRef<*>?, pParentClassId: CValuesRef<*>?, cNumTypeArgs: UInt, pcNumTypeArgs: CValuesRef<*>?, typeArgs: CValuesRef<*>?): Int = memScoped { GetClassIDInfo2(classId, pModuleId?.getPointer(this), pTypeDefToken?.getPointer(this), pParentClassId?.getPointer(this), cNumTypeArgs, pcNumTypeArgs?.getPointer(this), typeArgs?.getPointer(this)) }
    fun GetCodeInfo2(functionID: ULong, cCodeInfos: UInt, pcCodeInfos: CPointer<*>?, codeInfos: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_42(ptr, functionID, cCodeInfos, pcCodeInfos, codeInfos))
    fun GetCodeInfo2(functionID: ULong, cCodeInfos: UInt, pcCodeInfos: CValuesRef<*>?, codeInfos: CValuesRef<*>?): Int = memScoped { GetCodeInfo2(functionID, cCodeInfos, pcCodeInfos?.getPointer(this), codeInfos?.getPointer(this)) }
    fun GetClassFromTokenAndTypeArgs(moduleID: ULong, typeDef: UInt, cTypeArgs: UInt, typeArgs: CPointer<*>?, pClassID: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_43(ptr, moduleID, typeDef, cTypeArgs, typeArgs, pClassID))
    fun GetClassFromTokenAndTypeArgs(moduleID: ULong, typeDef: UInt, cTypeArgs: UInt, typeArgs: CValuesRef<*>?, pClassID: CValuesRef<*>?): Int = memScoped { GetClassFromTokenAndTypeArgs(moduleID, typeDef, cTypeArgs, typeArgs?.getPointer(this), pClassID?.getPointer(this)) }
    fun GetFunctionFromTokenAndTypeArgs(moduleID: ULong, funcDef: UInt, classId: ULong, cTypeArgs: UInt, typeArgs: CPointer<*>?, pFunctionID: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_44(ptr, moduleID, funcDef, classId, cTypeArgs, typeArgs, pFunctionID))
    fun GetFunctionFromTokenAndTypeArgs(moduleID: ULong, funcDef: UInt, classId: ULong, cTypeArgs: UInt, typeArgs: CValuesRef<*>?, pFunctionID: CValuesRef<*>?): Int = memScoped { GetFunctionFromTokenAndTypeArgs(moduleID, funcDef, classId, cTypeArgs, typeArgs?.getPointer(this), pFunctionID?.getPointer(this)) }
    fun EnumModuleFrozenObjects(moduleID: ULong, ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_45(ptr, moduleID, ppEnum))
    fun EnumModuleFrozenObjects(moduleID: ULong, ppEnum: CValuesRef<*>?): Int = memScoped { EnumModuleFrozenObjects(moduleID, ppEnum?.getPointer(this)) }
    fun GetArrayObjectInfo(objectId: ULong, cDimensions: UInt, pDimensionSizes: CPointer<*>?, pDimensionLowerBounds: CPointer<*>?, ppData: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_46(ptr, objectId, cDimensions, pDimensionSizes, pDimensionLowerBounds, ppData))
    fun GetArrayObjectInfo(objectId: ULong, cDimensions: UInt, pDimensionSizes: CValuesRef<*>?, pDimensionLowerBounds: CValuesRef<*>?, ppData: CValuesRef<*>?): Int = memScoped { GetArrayObjectInfo(objectId, cDimensions, pDimensionSizes?.getPointer(this), pDimensionLowerBounds?.getPointer(this), ppData?.getPointer(this)) }
    fun GetBoxClassLayout(classId: ULong, pBufferOffset: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_47(ptr, classId, pBufferOffset))
    fun GetBoxClassLayout(classId: ULong, pBufferOffset: CValuesRef<*>?): Int = memScoped { GetBoxClassLayout(classId, pBufferOffset?.getPointer(this)) }
    fun GetThreadAppDomain(threadId: ULong, pAppDomainId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_48(ptr, threadId, pAppDomainId))
    fun GetThreadAppDomain(threadId: ULong, pAppDomainId: CValuesRef<*>?): Int = memScoped { GetThreadAppDomain(threadId, pAppDomainId?.getPointer(this)) }
    fun GetRVAStaticAddress(classId: ULong, fieldToken: UInt, ppAddress: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_49(ptr, classId, fieldToken, ppAddress))
    fun GetRVAStaticAddress(classId: ULong, fieldToken: UInt, ppAddress: CValuesRef<*>?): Int = memScoped { GetRVAStaticAddress(classId, fieldToken, ppAddress?.getPointer(this)) }
    fun GetAppDomainStaticAddress(classId: ULong, fieldToken: UInt, appDomainId: ULong, ppAddress: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_50(ptr, classId, fieldToken, appDomainId, ppAddress))
    fun GetAppDomainStaticAddress(classId: ULong, fieldToken: UInt, appDomainId: ULong, ppAddress: CValuesRef<*>?): Int = memScoped { GetAppDomainStaticAddress(classId, fieldToken, appDomainId, ppAddress?.getPointer(this)) }
    fun GetThreadStaticAddress(classId: ULong, fieldToken: UInt, threadId: ULong, ppAddress: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_51(ptr, classId, fieldToken, threadId, ppAddress))
    fun GetThreadStaticAddress(classId: ULong, fieldToken: UInt, threadId: ULong, ppAddress: CValuesRef<*>?): Int = memScoped { GetThreadStaticAddress(classId, fieldToken, threadId, ppAddress?.getPointer(this)) }
    fun GetContextStaticAddress(classId: ULong, fieldToken: UInt, contextId: ULong, ppAddress: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_52(ptr, classId, fieldToken, contextId, ppAddress))
    fun GetContextStaticAddress(classId: ULong, fieldToken: UInt, contextId: ULong, ppAddress: CValuesRef<*>?): Int = memScoped { GetContextStaticAddress(classId, fieldToken, contextId, ppAddress?.getPointer(this)) }
    fun GetStaticFieldInfo(classId: ULong, fieldToken: UInt, pFieldInfo: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_53(ptr, classId, fieldToken, pFieldInfo))
    fun GetStaticFieldInfo(classId: ULong, fieldToken: UInt, pFieldInfo: CValuesRef<*>?): Int = memScoped { GetStaticFieldInfo(classId, fieldToken, pFieldInfo?.getPointer(this)) }
    fun GetGenerationBounds(cObjectRanges: UInt, pcObjectRanges: CPointer<*>?, ranges: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_54(ptr, cObjectRanges, pcObjectRanges, ranges))
    fun GetGenerationBounds(cObjectRanges: UInt, pcObjectRanges: CValuesRef<*>?, ranges: CValuesRef<*>?): Int = memScoped { GetGenerationBounds(cObjectRanges, pcObjectRanges?.getPointer(this), ranges?.getPointer(this)) }
    fun GetObjectGeneration(objectId: ULong, range: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_55(ptr, objectId, range))
    fun GetObjectGeneration(objectId: ULong, range: CValuesRef<*>?): Int = memScoped { GetObjectGeneration(objectId, range?.getPointer(this)) }
    fun GetNotifiedExceptionClauseInfo(pinfo: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo2_56(ptr, pinfo))
    fun GetNotifiedExceptionClauseInfo(pinfo: CValuesRef<*>?): Int = memScoped { GetNotifiedExceptionClauseInfo(pinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL)
    }
}

interface ICorProfilerInfo2Impl : ICorProfilerInfoImpl {
    fun DoStackSnapshot(thread: ULong, callback: COpaquePointer?, infoFlags: UInt, clientData: COpaquePointer?, context: COpaquePointer?, contextSize: UInt): Int
    fun SetEnterLeaveFunctionHooks2(pFuncEnter: COpaquePointer?, pFuncLeave: COpaquePointer?, pFuncTailcall: COpaquePointer?): Int
    fun GetFunctionInfo2(funcId: ULong, frameInfo: ULong, pClassId: COpaquePointer?, pModuleId: COpaquePointer?, pToken: COpaquePointer?, cTypeArgs: UInt, pcTypeArgs: COpaquePointer?, typeArgs: COpaquePointer?): Int
    fun GetStringLayout(pBufferLengthOffset: COpaquePointer?, pStringLengthOffset: COpaquePointer?, pBufferOffset: COpaquePointer?): Int
    fun GetClassLayout(classID: ULong, rFieldOffset: COpaquePointer?, cFieldOffset: UInt, pcFieldOffset: COpaquePointer?, pulClassSize: COpaquePointer?): Int
    fun GetClassIDInfo2(classId: ULong, pModuleId: COpaquePointer?, pTypeDefToken: COpaquePointer?, pParentClassId: COpaquePointer?, cNumTypeArgs: UInt, pcNumTypeArgs: COpaquePointer?, typeArgs: COpaquePointer?): Int
    fun GetCodeInfo2(functionID: ULong, cCodeInfos: UInt, pcCodeInfos: COpaquePointer?, codeInfos: COpaquePointer?): Int
    fun GetClassFromTokenAndTypeArgs(moduleID: ULong, typeDef: UInt, cTypeArgs: UInt, typeArgs: COpaquePointer?, pClassID: COpaquePointer?): Int
    fun GetFunctionFromTokenAndTypeArgs(moduleID: ULong, funcDef: UInt, classId: ULong, cTypeArgs: UInt, typeArgs: COpaquePointer?, pFunctionID: COpaquePointer?): Int
    fun EnumModuleFrozenObjects(moduleID: ULong, ppEnum: COpaquePointer?): Int
    fun GetArrayObjectInfo(objectId: ULong, cDimensions: UInt, pDimensionSizes: COpaquePointer?, pDimensionLowerBounds: COpaquePointer?, ppData: COpaquePointer?): Int
    fun GetBoxClassLayout(classId: ULong, pBufferOffset: COpaquePointer?): Int
    fun GetThreadAppDomain(threadId: ULong, pAppDomainId: COpaquePointer?): Int
    fun GetRVAStaticAddress(classId: ULong, fieldToken: UInt, ppAddress: COpaquePointer?): Int
    fun GetAppDomainStaticAddress(classId: ULong, fieldToken: UInt, appDomainId: ULong, ppAddress: COpaquePointer?): Int
    fun GetThreadStaticAddress(classId: ULong, fieldToken: UInt, threadId: ULong, ppAddress: COpaquePointer?): Int
    fun GetContextStaticAddress(classId: ULong, fieldToken: UInt, contextId: ULong, ppAddress: COpaquePointer?): Int
    fun GetStaticFieldInfo(classId: ULong, fieldToken: UInt, pFieldInfo: COpaquePointer?): Int
    fun GetGenerationBounds(cObjectRanges: UInt, pcObjectRanges: COpaquePointer?, ranges: COpaquePointer?): Int
    fun GetObjectGeneration(objectId: ULong, range: COpaquePointer?): Int
    fun GetNotifiedExceptionClauseInfo(pinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo2Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo2Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo2Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo2Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo2Impl).GetNotifiedExceptionClauseInfo(a0) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo3_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo3_58(self: COpaquePointer?, a0: UInt): Int = method(self, 58).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerInfo3_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorProfilerInfo3_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorProfilerInfo3_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo3_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo3_63(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2), address(a3), address(a4))

private fun abiICorProfilerInfo3_64(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2), address(a3))

private fun abiICorProfilerInfo3_65(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2))

private fun abiICorProfilerInfo3_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo3_67(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7), address(a8))

private fun abiICorProfilerInfo3_68(self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toLong(), a3.toLong(), address(a4))

private fun abiICorProfilerInfo3_69(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo3_70(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

open class ICorProfilerInfo3(ptr: COpaquePointer) : ICorProfilerInfo2(ptr) {
    fun EnumJITedFunctions(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_57(ptr, ppEnum))
    fun EnumJITedFunctions(ppEnum: CValuesRef<*>?): Int = memScoped { EnumJITedFunctions(ppEnum?.getPointer(this)) }
    fun RequestProfilerDetach(dwExpectedCompletionMilliseconds: UInt): Int = checkHresult(abiICorProfilerInfo3_58(ptr, dwExpectedCompletionMilliseconds))
    fun SetFunctionIDMapper2(pFunc: CPointer<*>?, clientData: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_59(ptr, pFunc, clientData))
    fun SetFunctionIDMapper2(pFunc: CValuesRef<*>?, clientData: CValuesRef<*>?): Int = memScoped { SetFunctionIDMapper2(pFunc?.getPointer(this), clientData?.getPointer(this)) }
    fun GetStringLayout2(pStringLengthOffset: CPointer<*>?, pBufferOffset: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_60(ptr, pStringLengthOffset, pBufferOffset))
    fun GetStringLayout2(pStringLengthOffset: CValuesRef<*>?, pBufferOffset: CValuesRef<*>?): Int = memScoped { GetStringLayout2(pStringLengthOffset?.getPointer(this), pBufferOffset?.getPointer(this)) }
    fun SetEnterLeaveFunctionHooks3(pFuncEnter3: CPointer<*>?, pFuncLeave3: CPointer<*>?, pFuncTailcall3: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_61(ptr, pFuncEnter3, pFuncLeave3, pFuncTailcall3))
    fun SetEnterLeaveFunctionHooks3(pFuncEnter3: CValuesRef<*>?, pFuncLeave3: CValuesRef<*>?, pFuncTailcall3: CValuesRef<*>?): Int = memScoped { SetEnterLeaveFunctionHooks3(pFuncEnter3?.getPointer(this), pFuncLeave3?.getPointer(this), pFuncTailcall3?.getPointer(this)) }
    fun SetEnterLeaveFunctionHooks3WithInfo(pFuncEnter3WithInfo: CPointer<*>?, pFuncLeave3WithInfo: CPointer<*>?, pFuncTailcall3WithInfo: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_62(ptr, pFuncEnter3WithInfo, pFuncLeave3WithInfo, pFuncTailcall3WithInfo))
    fun SetEnterLeaveFunctionHooks3WithInfo(pFuncEnter3WithInfo: CValuesRef<*>?, pFuncLeave3WithInfo: CValuesRef<*>?, pFuncTailcall3WithInfo: CValuesRef<*>?): Int = memScoped { SetEnterLeaveFunctionHooks3WithInfo(pFuncEnter3WithInfo?.getPointer(this), pFuncLeave3WithInfo?.getPointer(this), pFuncTailcall3WithInfo?.getPointer(this)) }
    fun GetFunctionEnter3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CPointer<*>?, pcbArgumentInfo: CPointer<*>?, pArgumentInfo: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_63(ptr, functionId, eltInfo, pFrameInfo, pcbArgumentInfo, pArgumentInfo))
    fun GetFunctionEnter3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CValuesRef<*>?, pcbArgumentInfo: CValuesRef<*>?, pArgumentInfo: CValuesRef<*>?): Int = memScoped { GetFunctionEnter3Info(functionId, eltInfo, pFrameInfo?.getPointer(this), pcbArgumentInfo?.getPointer(this), pArgumentInfo?.getPointer(this)) }
    fun GetFunctionLeave3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CPointer<*>?, pRetvalRange: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_64(ptr, functionId, eltInfo, pFrameInfo, pRetvalRange))
    fun GetFunctionLeave3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CValuesRef<*>?, pRetvalRange: CValuesRef<*>?): Int = memScoped { GetFunctionLeave3Info(functionId, eltInfo, pFrameInfo?.getPointer(this), pRetvalRange?.getPointer(this)) }
    fun GetFunctionTailcall3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_65(ptr, functionId, eltInfo, pFrameInfo))
    fun GetFunctionTailcall3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: CValuesRef<*>?): Int = memScoped { GetFunctionTailcall3Info(functionId, eltInfo, pFrameInfo?.getPointer(this)) }
    fun EnumModules(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_66(ptr, ppEnum))
    fun EnumModules(ppEnum: CValuesRef<*>?): Int = memScoped { EnumModules(ppEnum?.getPointer(this)) }
    fun GetRuntimeInformation(pClrInstanceId: CPointer<*>?, pRuntimeType: CPointer<*>?, pMajorVersion: CPointer<*>?, pMinorVersion: CPointer<*>?, pBuildNumber: CPointer<*>?, pQFEVersion: CPointer<*>?, cchVersionString: UInt, pcchVersionString: CPointer<*>?, szVersionString: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_67(ptr, pClrInstanceId, pRuntimeType, pMajorVersion, pMinorVersion, pBuildNumber, pQFEVersion, cchVersionString, pcchVersionString, szVersionString))
    fun GetRuntimeInformation(pClrInstanceId: CValuesRef<*>?, pRuntimeType: CValuesRef<*>?, pMajorVersion: CValuesRef<*>?, pMinorVersion: CValuesRef<*>?, pBuildNumber: CValuesRef<*>?, pQFEVersion: CValuesRef<*>?, cchVersionString: UInt, pcchVersionString: CValuesRef<*>?, szVersionString: CValuesRef<*>?): Int = memScoped { GetRuntimeInformation(pClrInstanceId?.getPointer(this), pRuntimeType?.getPointer(this), pMajorVersion?.getPointer(this), pMinorVersion?.getPointer(this), pBuildNumber?.getPointer(this), pQFEVersion?.getPointer(this), cchVersionString, pcchVersionString?.getPointer(this), szVersionString?.getPointer(this)) }
    fun GetThreadStaticAddress2(classId: ULong, fieldToken: UInt, appDomainId: ULong, threadId: ULong, ppAddress: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_68(ptr, classId, fieldToken, appDomainId, threadId, ppAddress))
    fun GetThreadStaticAddress2(classId: ULong, fieldToken: UInt, appDomainId: ULong, threadId: ULong, ppAddress: CValuesRef<*>?): Int = memScoped { GetThreadStaticAddress2(classId, fieldToken, appDomainId, threadId, ppAddress?.getPointer(this)) }
    fun GetAppDomainsContainingModule(moduleId: ULong, cAppDomainIds: UInt, pcAppDomainIds: CPointer<*>?, appDomainIds: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_69(ptr, moduleId, cAppDomainIds, pcAppDomainIds, appDomainIds))
    fun GetAppDomainsContainingModule(moduleId: ULong, cAppDomainIds: UInt, pcAppDomainIds: CValuesRef<*>?, appDomainIds: CValuesRef<*>?): Int = memScoped { GetAppDomainsContainingModule(moduleId, cAppDomainIds, pcAppDomainIds?.getPointer(this), appDomainIds?.getPointer(this)) }
    fun GetModuleInfo2(moduleId: ULong, ppBaseLoadAddress: CPointer<*>?, cchName: UInt, pcchName: CPointer<*>?, szName: CPointer<*>?, pAssemblyId: CPointer<*>?, pdwModuleFlags: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo3_70(ptr, moduleId, ppBaseLoadAddress, cchName, pcchName, szName, pAssemblyId, pdwModuleFlags))
    fun GetModuleInfo2(moduleId: ULong, ppBaseLoadAddress: CValuesRef<*>?, cchName: UInt, pcchName: CValuesRef<*>?, szName: CValuesRef<*>?, pAssemblyId: CValuesRef<*>?, pdwModuleFlags: CValuesRef<*>?): Int = memScoped { GetModuleInfo2(moduleId, ppBaseLoadAddress?.getPointer(this), cchName, pcchName?.getPointer(this), szName?.getPointer(this), pAssemblyId?.getPointer(this), pdwModuleFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL)
    }
}

interface ICorProfilerInfo3Impl : ICorProfilerInfo2Impl {
    fun EnumJITedFunctions(ppEnum: COpaquePointer?): Int
    fun RequestProfilerDetach(dwExpectedCompletionMilliseconds: UInt): Int
    fun SetFunctionIDMapper2(pFunc: COpaquePointer?, clientData: COpaquePointer?): Int
    fun GetStringLayout2(pStringLengthOffset: COpaquePointer?, pBufferOffset: COpaquePointer?): Int
    fun SetEnterLeaveFunctionHooks3(pFuncEnter3: COpaquePointer?, pFuncLeave3: COpaquePointer?, pFuncTailcall3: COpaquePointer?): Int
    fun SetEnterLeaveFunctionHooks3WithInfo(pFuncEnter3WithInfo: COpaquePointer?, pFuncLeave3WithInfo: COpaquePointer?, pFuncTailcall3WithInfo: COpaquePointer?): Int
    fun GetFunctionEnter3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: COpaquePointer?, pcbArgumentInfo: COpaquePointer?, pArgumentInfo: COpaquePointer?): Int
    fun GetFunctionLeave3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: COpaquePointer?, pRetvalRange: COpaquePointer?): Int
    fun GetFunctionTailcall3Info(functionId: ULong, eltInfo: ULong, pFrameInfo: COpaquePointer?): Int
    fun EnumModules(ppEnum: COpaquePointer?): Int
    fun GetRuntimeInformation(pClrInstanceId: COpaquePointer?, pRuntimeType: COpaquePointer?, pMajorVersion: COpaquePointer?, pMinorVersion: COpaquePointer?, pBuildNumber: COpaquePointer?, pQFEVersion: COpaquePointer?, cchVersionString: UInt, pcchVersionString: COpaquePointer?, szVersionString: COpaquePointer?): Int
    fun GetThreadStaticAddress2(classId: ULong, fieldToken: UInt, appDomainId: ULong, threadId: ULong, ppAddress: COpaquePointer?): Int
    fun GetAppDomainsContainingModule(moduleId: ULong, cAppDomainIds: UInt, pcAppDomainIds: COpaquePointer?, appDomainIds: COpaquePointer?): Int
    fun GetModuleInfo2(moduleId: ULong, ppBaseLoadAddress: COpaquePointer?, cchName: UInt, pcchName: COpaquePointer?, szName: COpaquePointer?, pAssemblyId: COpaquePointer?, pdwModuleFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo3Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo3Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo3Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo3Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo3Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo3Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo4_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo4_72(self: COpaquePointer?): Int = method(self, 72).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerInfo4_73(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICorProfilerInfo4_74(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiICorProfilerInfo4_75(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3), address(a4))

private fun abiICorProfilerInfo4_76(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo4_77(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo4_78(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3), address(a4))

private fun abiICorProfilerInfo4_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerInfo4_80(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class ICorProfilerInfo4(ptr: COpaquePointer) : ICorProfilerInfo3(ptr) {
    fun EnumThreads(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_71(ptr, ppEnum))
    fun EnumThreads(ppEnum: CValuesRef<*>?): Int = memScoped { EnumThreads(ppEnum?.getPointer(this)) }
    fun InitializeCurrentThread(): Int = checkHresult(abiICorProfilerInfo4_72(ptr))
    fun RequestReJIT(cFunctions: UInt, moduleIds: CPointer<*>?, methodIds: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_73(ptr, cFunctions, moduleIds, methodIds))
    fun RequestReJIT(cFunctions: UInt, moduleIds: CValuesRef<*>?, methodIds: CValuesRef<*>?): Int = memScoped { RequestReJIT(cFunctions, moduleIds?.getPointer(this), methodIds?.getPointer(this)) }
    fun RequestRevert(cFunctions: UInt, moduleIds: CPointer<*>?, methodIds: CPointer<*>?, status: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_74(ptr, cFunctions, moduleIds, methodIds, status))
    fun RequestRevert(cFunctions: UInt, moduleIds: CValuesRef<*>?, methodIds: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { RequestRevert(cFunctions, moduleIds?.getPointer(this), methodIds?.getPointer(this), status?.getPointer(this)) }
    fun GetCodeInfo3(functionID: ULong, reJitId: ULong, cCodeInfos: UInt, pcCodeInfos: CPointer<*>?, codeInfos: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_75(ptr, functionID, reJitId, cCodeInfos, pcCodeInfos, codeInfos))
    fun GetCodeInfo3(functionID: ULong, reJitId: ULong, cCodeInfos: UInt, pcCodeInfos: CValuesRef<*>?, codeInfos: CValuesRef<*>?): Int = memScoped { GetCodeInfo3(functionID, reJitId, cCodeInfos, pcCodeInfos?.getPointer(this), codeInfos?.getPointer(this)) }
    fun GetFunctionFromIP2(ip: CPointer<*>?, pFunctionId: CPointer<*>?, pReJitId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_76(ptr, ip, pFunctionId, pReJitId))
    fun GetFunctionFromIP2(ip: CValuesRef<*>?, pFunctionId: CValuesRef<*>?, pReJitId: CValuesRef<*>?): Int = memScoped { GetFunctionFromIP2(ip?.getPointer(this), pFunctionId?.getPointer(this), pReJitId?.getPointer(this)) }
    fun GetReJITIDs(functionId: ULong, cReJitIds: UInt, pcReJitIds: CPointer<*>?, reJitIds: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_77(ptr, functionId, cReJitIds, pcReJitIds, reJitIds))
    fun GetReJITIDs(functionId: ULong, cReJitIds: UInt, pcReJitIds: CValuesRef<*>?, reJitIds: CValuesRef<*>?): Int = memScoped { GetReJITIDs(functionId, cReJitIds, pcReJitIds?.getPointer(this), reJitIds?.getPointer(this)) }
    fun GetILToNativeMapping2(functionId: ULong, reJitId: ULong, cMap: UInt, pcMap: CPointer<*>?, map: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_78(ptr, functionId, reJitId, cMap, pcMap, map))
    fun GetILToNativeMapping2(functionId: ULong, reJitId: ULong, cMap: UInt, pcMap: CValuesRef<*>?, map: CValuesRef<*>?): Int = memScoped { GetILToNativeMapping2(functionId, reJitId, cMap, pcMap?.getPointer(this), map?.getPointer(this)) }
    fun EnumJITedFunctions2(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_79(ptr, ppEnum))
    fun EnumJITedFunctions2(ppEnum: CValuesRef<*>?): Int = memScoped { EnumJITedFunctions2(ppEnum?.getPointer(this)) }
    fun GetObjectSize2(objectId: ULong, pcSize: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo4_80(ptr, objectId, pcSize))
    fun GetObjectSize2(objectId: ULong, pcSize: CValuesRef<*>?): Int = memScoped { GetObjectSize2(objectId, pcSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL)
    }
}

interface ICorProfilerInfo4Impl : ICorProfilerInfo3Impl {
    fun EnumThreads(ppEnum: COpaquePointer?): Int
    fun InitializeCurrentThread(): Int
    fun RequestReJIT(cFunctions: UInt, moduleIds: COpaquePointer?, methodIds: COpaquePointer?): Int
    fun RequestRevert(cFunctions: UInt, moduleIds: COpaquePointer?, methodIds: COpaquePointer?, status: COpaquePointer?): Int
    fun GetCodeInfo3(functionID: ULong, reJitId: ULong, cCodeInfos: UInt, pcCodeInfos: COpaquePointer?, codeInfos: COpaquePointer?): Int
    fun GetFunctionFromIP2(ip: COpaquePointer?, pFunctionId: COpaquePointer?, pReJitId: COpaquePointer?): Int
    fun GetReJITIDs(functionId: ULong, cReJitIds: UInt, pcReJitIds: COpaquePointer?, reJitIds: COpaquePointer?): Int
    fun GetILToNativeMapping2(functionId: ULong, reJitId: ULong, cMap: UInt, pcMap: COpaquePointer?, map: COpaquePointer?): Int
    fun EnumJITedFunctions2(ppEnum: COpaquePointer?): Int
    fun GetObjectSize2(objectId: ULong, pcSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo4Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo4Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo4Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo4Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo4Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo4Impl).GetObjectSize2(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo5_81(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICorProfilerInfo5_82(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 82).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class ICorProfilerInfo5(ptr: COpaquePointer) : ICorProfilerInfo4(ptr) {
    fun GetEventMask2(pdwEventsLow: CPointer<*>?, pdwEventsHigh: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo5_81(ptr, pdwEventsLow, pdwEventsHigh))
    fun GetEventMask2(pdwEventsLow: CValuesRef<*>?, pdwEventsHigh: CValuesRef<*>?): Int = memScoped { GetEventMask2(pdwEventsLow?.getPointer(this), pdwEventsHigh?.getPointer(this)) }
    fun SetEventMask2(dwEventsLow: UInt, dwEventsHigh: UInt): Int = checkHresult(abiICorProfilerInfo5_82(ptr, dwEventsLow, dwEventsHigh))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL)
    }
}

interface ICorProfilerInfo5Impl : ICorProfilerInfo4Impl {
    fun GetEventMask2(pdwEventsLow: COpaquePointer?, pdwEventsHigh: COpaquePointer?): Int
    fun SetEventMask2(dwEventsLow: UInt, dwEventsHigh: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo5Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo5Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo5Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo5Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo5Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo5Impl).SetEventMask2(a0, a1) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo6_83(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3), address(a4))

open class ICorProfilerInfo6(ptr: COpaquePointer) : ICorProfilerInfo5(ptr) {
    fun EnumNgenModuleMethodsInliningThisMethod(inlinersModuleId: ULong, inlineeModuleId: ULong, inlineeMethodId: UInt, incompleteData: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo6_83(ptr, inlinersModuleId, inlineeModuleId, inlineeMethodId, incompleteData, ppEnum))
    fun EnumNgenModuleMethodsInliningThisMethod(inlinersModuleId: ULong, inlineeModuleId: ULong, inlineeMethodId: UInt, incompleteData: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumNgenModuleMethodsInliningThisMethod(inlinersModuleId, inlineeModuleId, inlineeMethodId, incompleteData?.getPointer(this), ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL)
    }
}

interface ICorProfilerInfo6Impl : ICorProfilerInfo5Impl {
    fun EnumNgenModuleMethodsInliningThisMethod(inlinersModuleId: ULong, inlineeModuleId: ULong, inlineeMethodId: UInt, incompleteData: COpaquePointer?, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo6Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo6Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo6Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo6Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo6Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo6Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo7_84(self: COpaquePointer?, a0: ULong): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiICorProfilerInfo7_85(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo7_86(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class ICorProfilerInfo7(ptr: COpaquePointer) : ICorProfilerInfo6(ptr) {
    fun ApplyMetaData(moduleId: ULong): Int = checkHresult(abiICorProfilerInfo7_84(ptr, moduleId))
    fun GetInMemorySymbolsLength(moduleId: ULong, pCountSymbolBytes: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo7_85(ptr, moduleId, pCountSymbolBytes))
    fun GetInMemorySymbolsLength(moduleId: ULong, pCountSymbolBytes: CValuesRef<*>?): Int = memScoped { GetInMemorySymbolsLength(moduleId, pCountSymbolBytes?.getPointer(this)) }
    fun ReadInMemorySymbols(moduleId: ULong, symbolsReadOffset: UInt, pSymbolBytes: CPointer<*>?, countSymbolBytes: UInt, pCountSymbolBytesRead: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo7_86(ptr, moduleId, symbolsReadOffset, pSymbolBytes, countSymbolBytes, pCountSymbolBytesRead))
    fun ReadInMemorySymbols(moduleId: ULong, symbolsReadOffset: UInt, pSymbolBytes: CValuesRef<*>?, countSymbolBytes: UInt, pCountSymbolBytesRead: CValuesRef<*>?): Int = memScoped { ReadInMemorySymbols(moduleId, symbolsReadOffset, pSymbolBytes?.getPointer(this), countSymbolBytes, pCountSymbolBytesRead?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL)
    }
}

interface ICorProfilerInfo7Impl : ICorProfilerInfo6Impl {
    fun ApplyMetaData(moduleId: ULong): Int
    fun GetInMemorySymbolsLength(moduleId: ULong, pCountSymbolBytes: COpaquePointer?): Int
    fun ReadInMemorySymbols(moduleId: ULong, symbolsReadOffset: UInt, pSymbolBytes: COpaquePointer?, countSymbolBytes: UInt, pCountSymbolBytesRead: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo7Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo7Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo7Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo7Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo7Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo7Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo7Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo8_87(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiICorProfilerInfo8_88(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICorProfilerInfo8_89(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

open class ICorProfilerInfo8(ptr: COpaquePointer) : ICorProfilerInfo7(ptr) {
    fun IsFunctionDynamic(functionId: ULong, isDynamic: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo8_87(ptr, functionId, isDynamic))
    fun IsFunctionDynamic(functionId: ULong, isDynamic: CValuesRef<*>?): Int = memScoped { IsFunctionDynamic(functionId, isDynamic?.getPointer(this)) }
    fun GetFunctionFromIP3(ip: CPointer<*>?, functionId: CPointer<*>?, pReJitId: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo8_88(ptr, ip, functionId, pReJitId))
    fun GetFunctionFromIP3(ip: CValuesRef<*>?, functionId: CValuesRef<*>?, pReJitId: CValuesRef<*>?): Int = memScoped { GetFunctionFromIP3(ip?.getPointer(this), functionId?.getPointer(this), pReJitId?.getPointer(this)) }
    fun GetDynamicFunctionInfo(functionId: ULong, moduleId: CPointer<*>?, ppvSig: CPointer<*>?, pbSig: CPointer<*>?, cchName: UInt, pcchName: CPointer<*>?, wszName: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo8_89(ptr, functionId, moduleId, ppvSig, pbSig, cchName, pcchName, wszName))
    fun GetDynamicFunctionInfo(functionId: ULong, moduleId: CValuesRef<*>?, ppvSig: CValuesRef<*>?, pbSig: CValuesRef<*>?, cchName: UInt, pcchName: CValuesRef<*>?, wszName: CValuesRef<*>?): Int = memScoped { GetDynamicFunctionInfo(functionId, moduleId?.getPointer(this), ppvSig?.getPointer(this), pbSig?.getPointer(this), cchName, pcchName?.getPointer(this), wszName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL)
    }
}

interface ICorProfilerInfo8Impl : ICorProfilerInfo7Impl {
    fun IsFunctionDynamic(functionId: ULong, isDynamic: COpaquePointer?): Int
    fun GetFunctionFromIP3(ip: COpaquePointer?, functionId: COpaquePointer?, pReJitId: COpaquePointer?): Int
    fun GetDynamicFunctionInfo(functionId: ULong, moduleId: COpaquePointer?, ppvSig: COpaquePointer?, pbSig: COpaquePointer?, cchName: UInt, pcchName: COpaquePointer?, wszName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo8Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo8Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo8Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo8Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo8Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo8Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo8Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiICorProfilerInfo9_90(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3), address(a4))

private fun abiICorProfilerInfo9_91(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiICorProfilerInfo9_92(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

open class ICorProfilerInfo9(ptr: COpaquePointer) : ICorProfilerInfo8(ptr) {
    fun GetNativeCodeStartAddresses(functionID: ULong, reJitId: ULong, cCodeStartAddresses: UInt, pcCodeStartAddresses: CPointer<*>?, codeStartAddresses: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo9_90(ptr, functionID, reJitId, cCodeStartAddresses, pcCodeStartAddresses, codeStartAddresses))
    fun GetNativeCodeStartAddresses(functionID: ULong, reJitId: ULong, cCodeStartAddresses: UInt, pcCodeStartAddresses: CValuesRef<*>?, codeStartAddresses: CValuesRef<*>?): Int = memScoped { GetNativeCodeStartAddresses(functionID, reJitId, cCodeStartAddresses, pcCodeStartAddresses?.getPointer(this), codeStartAddresses?.getPointer(this)) }
    fun GetILToNativeMapping3(pNativeCodeStartAddress: ULong, cMap: UInt, pcMap: CPointer<*>?, map: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo9_91(ptr, pNativeCodeStartAddress, cMap, pcMap, map))
    fun GetILToNativeMapping3(pNativeCodeStartAddress: ULong, cMap: UInt, pcMap: CValuesRef<*>?, map: CValuesRef<*>?): Int = memScoped { GetILToNativeMapping3(pNativeCodeStartAddress, cMap, pcMap?.getPointer(this), map?.getPointer(this)) }
    fun GetCodeInfo4(pNativeCodeStartAddress: ULong, cCodeInfos: UInt, pcCodeInfos: CPointer<*>?, codeInfos: CPointer<*>?): Int = checkHresult(abiICorProfilerInfo9_92(ptr, pNativeCodeStartAddress, cCodeInfos, pcCodeInfos, codeInfos))
    fun GetCodeInfo4(pNativeCodeStartAddress: ULong, cCodeInfos: UInt, pcCodeInfos: CValuesRef<*>?, codeInfos: CValuesRef<*>?): Int = memScoped { GetCodeInfo4(pNativeCodeStartAddress, cCodeInfos, pcCodeInfos?.getPointer(this), codeInfos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL)
    }
}

interface ICorProfilerInfo9Impl : ICorProfilerInfo8Impl {
    fun GetNativeCodeStartAddresses(functionID: ULong, reJitId: ULong, cCodeStartAddresses: UInt, pcCodeStartAddresses: COpaquePointer?, codeStartAddresses: COpaquePointer?): Int
    fun GetILToNativeMapping3(pNativeCodeStartAddress: ULong, cMap: UInt, pcMap: COpaquePointer?, map: COpaquePointer?): Int
    fun GetCodeInfo4(pNativeCodeStartAddress: ULong, cCodeInfos: UInt, pcCodeInfos: COpaquePointer?, codeInfos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8170dbu, 0xf8ccu, 0x4796u, 0x9a51dc8aa0b47012uL), guidOf(0xc5ac80a6u, 0x782eu, 0x4716u, 0x804439598c60cfbfuL), guidOf(0x9aeecc0du, 0x63e0u, 0x4187u, 0x8c00e312f503f663uL), guidOf(0xf30a070du, 0xbffbu, 0x46a7u, 0xb1d88781ef7b698auL), guidOf(0x7602928u, 0xce38u, 0x4b83u, 0x81e774adaf781214uL), guidOf(0xd8fdcaau, 0x6257u, 0x47bfu, 0xb1bf94dac88466eeuL), guidOf(0xb555ed4fu, 0x452au, 0x4e54u, 0x8b39b5360bad32a0uL), guidOf(0xcc0935cdu, 0xa518u, 0x487du, 0xb0bba93214e65478uL), guidOf(0x28b5557du, 0x3f3fu, 0x48b4u, 0x90b25f9eea2f6c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetCodeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionFromIP(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetHandleFromThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetObjectSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).IsArrayClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetThreadInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetCurrentThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassIDInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEnterLeaveFunctionHooks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetFunctionIDMapper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetTokenAndMetaDataFromFunction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetModuleInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetModuleMetaData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetILFunctionBody(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetILFunctionBodyAllocator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetILFunctionBody(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetAppDomainInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetAssemblyInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo9Impl).SetFunctionReJIT(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).ForceGC() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetILInstrumentedCodeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetInprocInspectionInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetInprocInspectionIThisThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetThreadContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).BeginInprocDebugging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo9Impl).EndInprocDebugging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetILToNativeMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICorProfilerInfo9Impl).DoStackSnapshot(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEnterLeaveFunctionHooks2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionInfo2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetStringLayout(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassIDInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetCodeInfo2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetClassFromTokenAndTypeArgs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionFromTokenAndTypeArgs(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumModuleFrozenObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetArrayObjectInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetBoxClassLayout(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetThreadAppDomain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetRVAStaticAddress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetAppDomainStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetThreadStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetContextStaticAddress(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetStaticFieldInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetGenerationBounds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetObjectGeneration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetNotifiedExceptionClauseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumJITedFunctions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerInfo9Impl).RequestProfilerDetach(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetFunctionIDMapper2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetStringLayout2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEnterLeaveFunctionHooks3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEnterLeaveFunctionHooks3WithInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionEnter3Info(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionLeave3Info(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionTailcall3Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetRuntimeInformation(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: ULong, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetThreadStaticAddress2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetAppDomainsContainingModule(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetModuleInfo2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).InitializeCurrentThread() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).RequestReJIT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).RequestRevert(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetCodeInfo3(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionFromIP2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetReJITIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetILToNativeMapping2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumJITedFunctions2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetObjectSize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICorProfilerInfo9Impl).SetEventMask2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).EnumNgenModuleMethodsInliningThisMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ICorProfilerInfo9Impl).ApplyMetaData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetInMemorySymbolsLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).ReadInMemorySymbols(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).IsFunctionDynamic(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetFunctionFromIP3(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetDynamicFunctionInfo(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetNativeCodeStartAddresses(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetILToNativeMapping3(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICorProfilerInfo9Impl).GetCodeInfo4(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICorProfilerMethodEnum_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerMethodEnum_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerMethodEnum_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerMethodEnum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerMethodEnum_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerMethodEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Skip(celt: UInt): Int = checkHresult(abiICorProfilerMethodEnum_3(ptr, celt))
    fun Reset(): Int = checkHresult(abiICorProfilerMethodEnum_4(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerMethodEnum_5(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiICorProfilerMethodEnum_6(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun Next(celt: UInt, elements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiICorProfilerMethodEnum_7(ptr, celt, elements, pceltFetched))
    fun Next(celt: UInt, elements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, elements?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfccee788u, 0x88u, 0x454bu, 0xa811c99f298d1942uL)
    }
}

interface ICorProfilerMethodEnumImpl {
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int
    fun Next(celt: UInt, elements: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfccee788u, 0x88u, 0x454bu, 0xa811c99f298d1942uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfccee788u, 0x88u, 0x454bu, 0xa811c99f298d1942uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerMethodEnumImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerMethodEnumImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerMethodEnumImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerMethodEnumImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerMethodEnumImpl).Next(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerModuleEnum_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerModuleEnum_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerModuleEnum_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerModuleEnum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerModuleEnum_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerModuleEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Skip(celt: UInt): Int = checkHresult(abiICorProfilerModuleEnum_3(ptr, celt))
    fun Reset(): Int = checkHresult(abiICorProfilerModuleEnum_4(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerModuleEnum_5(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiICorProfilerModuleEnum_6(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun Next(celt: UInt, ids: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiICorProfilerModuleEnum_7(ptr, celt, ids, pceltFetched))
    fun Next(celt: UInt, ids: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ids?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0266d75u, 0x2081u, 0x4493u, 0xaf7f028ba34db891uL)
    }
}

interface ICorProfilerModuleEnumImpl {
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int
    fun Next(celt: UInt, ids: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0266d75u, 0x2081u, 0x4493u, 0xaf7f028ba34db891uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0266d75u, 0x2081u, 0x4493u, 0xaf7f028ba34db891uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerModuleEnumImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerModuleEnumImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerModuleEnumImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerModuleEnumImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerModuleEnumImpl).Next(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerObjectEnum_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerObjectEnum_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerObjectEnum_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerObjectEnum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerObjectEnum_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerObjectEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Skip(celt: UInt): Int = checkHresult(abiICorProfilerObjectEnum_3(ptr, celt))
    fun Reset(): Int = checkHresult(abiICorProfilerObjectEnum_4(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerObjectEnum_5(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiICorProfilerObjectEnum_6(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun Next(celt: UInt, objects: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiICorProfilerObjectEnum_7(ptr, celt, objects, pceltFetched))
    fun Next(celt: UInt, objects: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, objects?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c6269bdu, 0x2d13u, 0x4321u, 0xae126686365fd6afuL)
    }
}

interface ICorProfilerObjectEnumImpl {
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int
    fun Next(celt: UInt, objects: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c6269bdu, 0x2d13u, 0x4321u, 0xae126686365fd6afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c6269bdu, 0x2d13u, 0x4321u, 0xae126686365fd6afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerObjectEnumImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerObjectEnumImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerObjectEnumImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerObjectEnumImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerObjectEnumImpl).Next(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICorProfilerThreadEnum_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICorProfilerThreadEnum_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICorProfilerThreadEnum_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerThreadEnum_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICorProfilerThreadEnum_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ICorProfilerThreadEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Skip(celt: UInt): Int = checkHresult(abiICorProfilerThreadEnum_3(ptr, celt))
    fun Reset(): Int = checkHresult(abiICorProfilerThreadEnum_4(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiICorProfilerThreadEnum_5(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiICorProfilerThreadEnum_6(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun Next(celt: UInt, ids: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiICorProfilerThreadEnum_7(ptr, celt, ids, pceltFetched))
    fun Next(celt: UInt, ids: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ids?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x571194f7u, 0x25edu, 0x419fu, 0xaa8b7016b3159701uL)
    }
}

interface ICorProfilerThreadEnumImpl {
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int
    fun Next(celt: UInt, ids: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x571194f7u, 0x25edu, 0x419fu, 0xaa8b7016b3159701uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x571194f7u, 0x25edu, 0x419fu, 0xaa8b7016b3159701uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICorProfilerThreadEnumImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICorProfilerThreadEnumImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerThreadEnumImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICorProfilerThreadEnumImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICorProfilerThreadEnumImpl).Next(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMethodMalloc_3(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

open class IMethodMalloc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Alloc(cb: UInt): COpaquePointer? = abiIMethodMalloc_3(ptr, cb)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0efb28bu, 0x6ee2u, 0x4d7bu, 0xb983a75ef7beedb8uL)
    }
}

interface IMethodMallocImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0efb28bu, 0x6ee2u, 0x4d7bu, 0xb983a75ef7beedb8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0efb28bu, 0x6ee2u, 0x4d7bu, 0xb983a75ef7beedb8uL)), listOf(
                null,
            ))
        }
    }
}

