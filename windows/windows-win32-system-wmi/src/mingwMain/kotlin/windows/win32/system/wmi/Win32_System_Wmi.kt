@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.wmi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val MI_FLAG_ANY: UInt = 0x7fu

const val MI_FLAG_VERSION: UInt = 0x1c000000u

const val MI_FLAG_ADOPT: UInt = 0x80000000u

const val MI_CHAR_TYPE: UInt = 0x2u

const val MI_FLAG_CLASS: UInt = 0x1u

const val MI_FLAG_METHOD: UInt = 0x2u

const val MI_FLAG_PROPERTY: UInt = 0x4u

const val MI_FLAG_PARAMETER: UInt = 0x8u

const val MI_FLAG_ASSOCIATION: UInt = 0x10u

const val MI_FLAG_INDICATION: UInt = 0x20u

const val MI_FLAG_REFERENCE: UInt = 0x40u

const val MI_FLAG_ENABLEOVERRIDE: UInt = 0x80u

const val MI_FLAG_DISABLEOVERRIDE: UInt = 0x100u

const val MI_FLAG_RESTRICTED: UInt = 0x200u

const val MI_FLAG_TOSUBCLASS: UInt = 0x400u

const val MI_FLAG_TRANSLATABLE: UInt = 0x800u

const val MI_FLAG_KEY: UInt = 0x1000u

const val MI_FLAG_IN: UInt = 0x2000u

const val MI_FLAG_OUT: UInt = 0x4000u

const val MI_FLAG_REQUIRED: UInt = 0x8000u

const val MI_FLAG_STATIC: UInt = 0x10000u

const val MI_FLAG_ABSTRACT: UInt = 0x20000u

const val MI_FLAG_TERMINAL: UInt = 0x40000u

const val MI_FLAG_EXPENSIVE: UInt = 0x80000u

const val MI_FLAG_STREAM: UInt = 0x100000u

const val MI_FLAG_READONLY: UInt = 0x200000u

const val MI_FLAG_EXTENDED: UInt = 0x1000u

const val MI_FLAG_NOT_MODIFIED: UInt = 0x2000000u

const val MI_FLAG_NULL: UInt = 0x20000000u

const val MI_FLAG_BORROW: UInt = 0x40000000u

const val MI_MODULE_FLAG_STANDARD_QUALIFIERS: UInt = 0x1u

const val MI_MODULE_FLAG_DESCRIPTIONS: UInt = 0x2u

const val MI_MODULE_FLAG_VALUES: UInt = 0x4u

const val MI_MODULE_FLAG_MAPPING_STRINGS: UInt = 0x8u

const val MI_MODULE_FLAG_BOOLEANS: UInt = 0x10u

const val MI_MODULE_FLAG_CPLUSPLUS: UInt = 0x20u

const val MI_MODULE_FLAG_LOCALIZED: UInt = 0x40u

const val MI_MODULE_FLAG_FILTER_SUPPORT: UInt = 0x80u

const val MI_MAX_LOCALE_SIZE: UInt = 0x80u

const val MI_WRITEMESSAGE_CHANNEL_WARNING: UInt = 0x0u

const val MI_WRITEMESSAGE_CHANNEL_VERBOSE: UInt = 0x1u

const val MI_WRITEMESSAGE_CHANNEL_DEBUG: UInt = 0x2u

const val MI_CALL_VERSION: UInt = 0x1u

const val MI_OPERATIONFLAGS_MANUAL_ACK_RESULTS: UInt = 0x1u

const val MI_OPERATIONFLAGS_NO_RTTI: UInt = 0x400u

const val MI_OPERATIONFLAGS_BASIC_RTTI: UInt = 0x2u

const val MI_OPERATIONFLAGS_STANDARD_RTTI: UInt = 0x800u

const val MI_OPERATIONFLAGS_FULL_RTTI: UInt = 0x4u

const val MI_OPERATIONFLAGS_DEFAULT_RTTI: UInt = 0x0u

const val MI_OPERATIONFLAGS_LOCALIZED_QUALIFIERS: UInt = 0x8u

const val MI_OPERATIONFLAGS_EXPENSIVE_PROPERTIES: UInt = 0x40u

const val MI_OPERATIONFLAGS_POLYMORPHISM_SHALLOW: UInt = 0x80u

const val MI_OPERATIONFLAGS_POLYMORPHISM_DEEP_BASE_PROPS_ONLY: UInt = 0x180u

const val MI_OPERATIONFLAGS_REPORT_OPERATION_STARTED: UInt = 0x200u

const val MI_SUBSCRIBE_BOOKMARK_OLDEST: String = "MI_SUBSCRIBE_BOOKMARK_OLDEST"

const val MI_SUBSCRIBE_BOOKMARK_NEWEST: String = "MI_SUBSCRIBE_BOOKMARK_NEWEST"

const val MI_SERIALIZER_FLAGS_CLASS_DEEP: UInt = 0x1u

const val MI_SERIALIZER_FLAGS_INSTANCE_WITH_CLASS: UInt = 0x1u

const val WBEMS_DISPID_DERIVATION: UInt = 0x17u

const val WBEMS_DISPID_OBJECT_READY: UInt = 0x1u

const val WBEMS_DISPID_COMPLETED: UInt = 0x2u

const val WBEMS_DISPID_PROGRESS: UInt = 0x3u

const val WBEMS_DISPID_OBJECT_PUT: UInt = 0x4u

const val WBEMS_DISPID_CONNECTION_READY: UInt = 0x5u

const val WBEM_NO_WAIT: Int = 0

const val WBEM_INFINITE: Int = -1

fun MI_Application_InitializeV1(flags: UInt, applicationID: CPointer<*>?, extendedError: CPointer<*>?, application: CPointer<*>?): Int = proc(procs, 0, "mi.dll", "MI_Application_InitializeV1").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(applicationID), address(extendedError), address(application))

fun MI_Application_InitializeV1(flags: UInt, applicationID: CValuesRef<*>?, extendedError: CValuesRef<*>?, application: CValuesRef<*>?): Int = memScoped { MI_Application_InitializeV1(flags, applicationID?.getPointer(this), extendedError?.getPointer(this), application?.getPointer(this)) }

typealias CIMTYPE_ENUMERATION = Int

const val CIM_ILLEGAL: Int = 4095

const val CIM_EMPTY: Int = 0

const val CIM_SINT8: Int = 16

const val CIM_UINT8: Int = 17

const val CIM_SINT16: Int = 2

const val CIM_UINT16: Int = 18

const val CIM_SINT32: Int = 3

const val CIM_UINT32: Int = 19

const val CIM_SINT64: Int = 20

const val CIM_UINT64: Int = 21

const val CIM_REAL32: Int = 4

const val CIM_REAL64: Int = 5

const val CIM_BOOLEAN: Int = 11

const val CIM_STRING: Int = 8

const val CIM_DATETIME: Int = 101

const val CIM_REFERENCE: Int = 102

const val CIM_CHAR16: Int = 103

const val CIM_OBJECT: Int = 13

const val CIM_FLAG_ARRAY: Int = 8192

private fun abiIEnumWbemClassObject_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWbemClassObject_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIEnumWbemClassObject_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIEnumWbemClassObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWbemClassObject_7(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IEnumWbemClassObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Int = checkHresult(abiIEnumWbemClassObject_3(ptr))
    fun Next(lTimeout: Int, uCount: UInt, apObjects: CPointer<*>?, puReturned: CPointer<*>?): Int = checkHresult(abiIEnumWbemClassObject_4(ptr, lTimeout, uCount, apObjects, puReturned))
    fun Next(lTimeout: Int, uCount: UInt, apObjects: CValuesRef<*>?, puReturned: CValuesRef<*>?): Int = memScoped { Next(lTimeout, uCount, apObjects?.getPointer(this), puReturned?.getPointer(this)) }
    fun NextAsync(uCount: UInt, pSink: CPointer<*>?): Int = checkHresult(abiIEnumWbemClassObject_5(ptr, uCount, pSink))
    fun NextAsync(uCount: UInt, pSink: CValuesRef<*>?): Int = memScoped { NextAsync(uCount, pSink?.getPointer(this)) }
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumWbemClassObject_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Skip(lTimeout: Int, nCount: UInt): Int = checkHresult(abiIEnumWbemClassObject_7(ptr, lTimeout, nCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27947e1u, 0xd731u, 0x11ceu, 0xa357000000000001uL)
    }
}

interface IEnumWbemClassObjectImpl {
    fun Reset(): Int
    fun Next(lTimeout: Int, uCount: UInt, apObjects: COpaquePointer?, puReturned: COpaquePointer?): Int
    fun NextAsync(uCount: UInt, pSink: COpaquePointer?): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Skip(lTimeout: Int, nCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27947e1u, 0xd731u, 0x11ceu, 0xa357000000000001uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27947e1u, 0xd731u, 0x11ceu, 0xa357000000000001uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWbemClassObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IEnumWbemClassObjectImpl).Next(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IEnumWbemClassObjectImpl).NextAsync(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWbemClassObjectImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IEnumWbemClassObjectImpl).Skip(a0, a1) } },
            ))
        }
    }
}

private fun abiIMofCompiler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int, a7: Int, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5, a6, a7, address(a8))

private fun abiIMofCompiler_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: Int, a7: Int, a8: Int, a9: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), a6, a7, a8, address(a9))

private fun abiIMofCompiler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4, a5, address(a6))

open class IMofCompiler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CompileFile(FileName: CPointer<*>?, ServerAndNamespace: CPointer<*>?, User: CPointer<*>?, Authority: CPointer<*>?, Password: CPointer<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CPointer<*>?): Int = checkHresult(abiIMofCompiler_3(ptr, FileName, ServerAndNamespace, User, Authority, Password, lOptionFlags, lClassFlags, lInstanceFlags, pInfo))
    fun CompileFile(FileName: CValuesRef<*>?, ServerAndNamespace: CValuesRef<*>?, User: CValuesRef<*>?, Authority: CValuesRef<*>?, Password: CValuesRef<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CValuesRef<*>?): Int = memScoped { CompileFile(FileName?.getPointer(this), ServerAndNamespace?.getPointer(this), User?.getPointer(this), Authority?.getPointer(this), Password?.getPointer(this), lOptionFlags, lClassFlags, lInstanceFlags, pInfo?.getPointer(this)) }
    fun CompileBuffer(BuffSize: Int, pBuffer: CPointer<*>?, ServerAndNamespace: CPointer<*>?, User: CPointer<*>?, Authority: CPointer<*>?, Password: CPointer<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CPointer<*>?): Int = checkHresult(abiIMofCompiler_4(ptr, BuffSize, pBuffer, ServerAndNamespace, User, Authority, Password, lOptionFlags, lClassFlags, lInstanceFlags, pInfo))
    fun CompileBuffer(BuffSize: Int, pBuffer: CValuesRef<*>?, ServerAndNamespace: CValuesRef<*>?, User: CValuesRef<*>?, Authority: CValuesRef<*>?, Password: CValuesRef<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CValuesRef<*>?): Int = memScoped { CompileBuffer(BuffSize, pBuffer?.getPointer(this), ServerAndNamespace?.getPointer(this), User?.getPointer(this), Authority?.getPointer(this), Password?.getPointer(this), lOptionFlags, lClassFlags, lInstanceFlags, pInfo?.getPointer(this)) }
    fun CreateBMOF(TextFileName: CPointer<*>?, BMOFFileName: CPointer<*>?, ServerAndNamespace: CPointer<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CPointer<*>?): Int = checkHresult(abiIMofCompiler_5(ptr, TextFileName, BMOFFileName, ServerAndNamespace, lOptionFlags, lClassFlags, lInstanceFlags, pInfo))
    fun CreateBMOF(TextFileName: CValuesRef<*>?, BMOFFileName: CValuesRef<*>?, ServerAndNamespace: CValuesRef<*>?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: CValuesRef<*>?): Int = memScoped { CreateBMOF(TextFileName?.getPointer(this), BMOFFileName?.getPointer(this), ServerAndNamespace?.getPointer(this), lOptionFlags, lClassFlags, lInstanceFlags, pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6daf974eu, 0x2e37u, 0x11d2u, 0xaec900c04fb68820uL)
    }
}

interface IMofCompilerImpl {
    fun CompileFile(FileName: COpaquePointer?, ServerAndNamespace: COpaquePointer?, User: COpaquePointer?, Authority: COpaquePointer?, Password: COpaquePointer?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: COpaquePointer?): Int
    fun CompileBuffer(BuffSize: Int, pBuffer: COpaquePointer?, ServerAndNamespace: COpaquePointer?, User: COpaquePointer?, Authority: COpaquePointer?, Password: COpaquePointer?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: COpaquePointer?): Int
    fun CreateBMOF(TextFileName: COpaquePointer?, BMOFFileName: COpaquePointer?, ServerAndNamespace: COpaquePointer?, lOptionFlags: Int, lClassFlags: Int, lInstanceFlags: Int, pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6daf974eu, 0x2e37u, 0x11d2u, 0xaec900c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6daf974eu, 0x2e37u, 0x11d2u, 0xaec900c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IMofCompilerImpl).CompileFile(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: Int, a7: Int, a8: Int, a9: COpaquePointer? -> implemented(self) { (it as IMofCompilerImpl).CompileBuffer(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IMofCompilerImpl).CreateBMOF(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiISWbemDateTime_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_28(self: COpaquePointer?, a0: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_36(self: COpaquePointer?, a0: Short): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemDateTime_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemDateTime_42(self: COpaquePointer?, a0: Short): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemDateTime_43(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISWbemDateTime_44(self: COpaquePointer?, a0: Double, a1: Short): Int = method(self, 44).toCPointer<CFunction<(Long, Double, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiISWbemDateTime_45(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISWbemDateTime_46(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISWbemDateTime(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(strValue: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_7(ptr, strValue))
    fun get_Value(strValue: CValuesRef<*>?): Int = memScoped { get_Value(strValue?.getPointer(this)) }
    fun put_Value(strValue: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_8(ptr, strValue))
    fun put_Value(strValue: CValuesRef<*>?): Int = memScoped { put_Value(strValue?.getPointer(this)) }
    fun get_Year(iYear: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_9(ptr, iYear))
    fun get_Year(iYear: CValuesRef<*>?): Int = memScoped { get_Year(iYear?.getPointer(this)) }
    fun put_Year(iYear: Int): Int = checkHresult(abiISWbemDateTime_10(ptr, iYear))
    fun get_YearSpecified(bYearSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_11(ptr, bYearSpecified))
    fun get_YearSpecified(bYearSpecified: CValuesRef<*>?): Int = memScoped { get_YearSpecified(bYearSpecified?.getPointer(this)) }
    fun put_YearSpecified(bYearSpecified: Short): Int = checkHresult(abiISWbemDateTime_12(ptr, bYearSpecified))
    fun get_Month(iMonth: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_13(ptr, iMonth))
    fun get_Month(iMonth: CValuesRef<*>?): Int = memScoped { get_Month(iMonth?.getPointer(this)) }
    fun put_Month(iMonth: Int): Int = checkHresult(abiISWbemDateTime_14(ptr, iMonth))
    fun get_MonthSpecified(bMonthSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_15(ptr, bMonthSpecified))
    fun get_MonthSpecified(bMonthSpecified: CValuesRef<*>?): Int = memScoped { get_MonthSpecified(bMonthSpecified?.getPointer(this)) }
    fun put_MonthSpecified(bMonthSpecified: Short): Int = checkHresult(abiISWbemDateTime_16(ptr, bMonthSpecified))
    fun get_Day(iDay: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_17(ptr, iDay))
    fun get_Day(iDay: CValuesRef<*>?): Int = memScoped { get_Day(iDay?.getPointer(this)) }
    fun put_Day(iDay: Int): Int = checkHresult(abiISWbemDateTime_18(ptr, iDay))
    fun get_DaySpecified(bDaySpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_19(ptr, bDaySpecified))
    fun get_DaySpecified(bDaySpecified: CValuesRef<*>?): Int = memScoped { get_DaySpecified(bDaySpecified?.getPointer(this)) }
    fun put_DaySpecified(bDaySpecified: Short): Int = checkHresult(abiISWbemDateTime_20(ptr, bDaySpecified))
    fun get_Hours(iHours: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_21(ptr, iHours))
    fun get_Hours(iHours: CValuesRef<*>?): Int = memScoped { get_Hours(iHours?.getPointer(this)) }
    fun put_Hours(iHours: Int): Int = checkHresult(abiISWbemDateTime_22(ptr, iHours))
    fun get_HoursSpecified(bHoursSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_23(ptr, bHoursSpecified))
    fun get_HoursSpecified(bHoursSpecified: CValuesRef<*>?): Int = memScoped { get_HoursSpecified(bHoursSpecified?.getPointer(this)) }
    fun put_HoursSpecified(bHoursSpecified: Short): Int = checkHresult(abiISWbemDateTime_24(ptr, bHoursSpecified))
    fun get_Minutes(iMinutes: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_25(ptr, iMinutes))
    fun get_Minutes(iMinutes: CValuesRef<*>?): Int = memScoped { get_Minutes(iMinutes?.getPointer(this)) }
    fun put_Minutes(iMinutes: Int): Int = checkHresult(abiISWbemDateTime_26(ptr, iMinutes))
    fun get_MinutesSpecified(bMinutesSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_27(ptr, bMinutesSpecified))
    fun get_MinutesSpecified(bMinutesSpecified: CValuesRef<*>?): Int = memScoped { get_MinutesSpecified(bMinutesSpecified?.getPointer(this)) }
    fun put_MinutesSpecified(bMinutesSpecified: Short): Int = checkHresult(abiISWbemDateTime_28(ptr, bMinutesSpecified))
    fun get_Seconds(iSeconds: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_29(ptr, iSeconds))
    fun get_Seconds(iSeconds: CValuesRef<*>?): Int = memScoped { get_Seconds(iSeconds?.getPointer(this)) }
    fun put_Seconds(iSeconds: Int): Int = checkHresult(abiISWbemDateTime_30(ptr, iSeconds))
    fun get_SecondsSpecified(bSecondsSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_31(ptr, bSecondsSpecified))
    fun get_SecondsSpecified(bSecondsSpecified: CValuesRef<*>?): Int = memScoped { get_SecondsSpecified(bSecondsSpecified?.getPointer(this)) }
    fun put_SecondsSpecified(bSecondsSpecified: Short): Int = checkHresult(abiISWbemDateTime_32(ptr, bSecondsSpecified))
    fun get_Microseconds(iMicroseconds: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_33(ptr, iMicroseconds))
    fun get_Microseconds(iMicroseconds: CValuesRef<*>?): Int = memScoped { get_Microseconds(iMicroseconds?.getPointer(this)) }
    fun put_Microseconds(iMicroseconds: Int): Int = checkHresult(abiISWbemDateTime_34(ptr, iMicroseconds))
    fun get_MicrosecondsSpecified(bMicrosecondsSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_35(ptr, bMicrosecondsSpecified))
    fun get_MicrosecondsSpecified(bMicrosecondsSpecified: CValuesRef<*>?): Int = memScoped { get_MicrosecondsSpecified(bMicrosecondsSpecified?.getPointer(this)) }
    fun put_MicrosecondsSpecified(bMicrosecondsSpecified: Short): Int = checkHresult(abiISWbemDateTime_36(ptr, bMicrosecondsSpecified))
    fun get_UTC(iUTC: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_37(ptr, iUTC))
    fun get_UTC(iUTC: CValuesRef<*>?): Int = memScoped { get_UTC(iUTC?.getPointer(this)) }
    fun put_UTC(iUTC: Int): Int = checkHresult(abiISWbemDateTime_38(ptr, iUTC))
    fun get_UTCSpecified(bUTCSpecified: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_39(ptr, bUTCSpecified))
    fun get_UTCSpecified(bUTCSpecified: CValuesRef<*>?): Int = memScoped { get_UTCSpecified(bUTCSpecified?.getPointer(this)) }
    fun put_UTCSpecified(bUTCSpecified: Short): Int = checkHresult(abiISWbemDateTime_40(ptr, bUTCSpecified))
    fun get_IsInterval(bIsInterval: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_41(ptr, bIsInterval))
    fun get_IsInterval(bIsInterval: CValuesRef<*>?): Int = memScoped { get_IsInterval(bIsInterval?.getPointer(this)) }
    fun put_IsInterval(bIsInterval: Short): Int = checkHresult(abiISWbemDateTime_42(ptr, bIsInterval))
    fun GetVarDate(bIsLocal: Short, dVarDate: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_43(ptr, bIsLocal, dVarDate))
    fun GetVarDate(bIsLocal: Short, dVarDate: CValuesRef<*>?): Int = memScoped { GetVarDate(bIsLocal, dVarDate?.getPointer(this)) }
    fun SetVarDate(dVarDate: Double, bIsLocal: Short): Int = checkHresult(abiISWbemDateTime_44(ptr, dVarDate, bIsLocal))
    fun GetFileTime(bIsLocal: Short, strFileTime: CPointer<*>?): Int = checkHresult(abiISWbemDateTime_45(ptr, bIsLocal, strFileTime))
    fun GetFileTime(bIsLocal: Short, strFileTime: CValuesRef<*>?): Int = memScoped { GetFileTime(bIsLocal, strFileTime?.getPointer(this)) }
    fun SetFileTime(strFileTime: CPointer<*>?, bIsLocal: Short): Int = checkHresult(abiISWbemDateTime_46(ptr, strFileTime, bIsLocal))
    fun SetFileTime(strFileTime: CValuesRef<*>?, bIsLocal: Short): Int = memScoped { SetFileTime(strFileTime?.getPointer(this), bIsLocal) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e97458au, 0xcf77u, 0x11d3u, 0xb38f00105a1f473auL)
    }
}

interface ISWbemDateTimeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(strValue: COpaquePointer?): Int
    fun put_Value(strValue: COpaquePointer?): Int
    fun get_Year(iYear: COpaquePointer?): Int
    fun put_Year(iYear: Int): Int
    fun get_YearSpecified(bYearSpecified: COpaquePointer?): Int
    fun put_YearSpecified(bYearSpecified: Short): Int
    fun get_Month(iMonth: COpaquePointer?): Int
    fun put_Month(iMonth: Int): Int
    fun get_MonthSpecified(bMonthSpecified: COpaquePointer?): Int
    fun put_MonthSpecified(bMonthSpecified: Short): Int
    fun get_Day(iDay: COpaquePointer?): Int
    fun put_Day(iDay: Int): Int
    fun get_DaySpecified(bDaySpecified: COpaquePointer?): Int
    fun put_DaySpecified(bDaySpecified: Short): Int
    fun get_Hours(iHours: COpaquePointer?): Int
    fun put_Hours(iHours: Int): Int
    fun get_HoursSpecified(bHoursSpecified: COpaquePointer?): Int
    fun put_HoursSpecified(bHoursSpecified: Short): Int
    fun get_Minutes(iMinutes: COpaquePointer?): Int
    fun put_Minutes(iMinutes: Int): Int
    fun get_MinutesSpecified(bMinutesSpecified: COpaquePointer?): Int
    fun put_MinutesSpecified(bMinutesSpecified: Short): Int
    fun get_Seconds(iSeconds: COpaquePointer?): Int
    fun put_Seconds(iSeconds: Int): Int
    fun get_SecondsSpecified(bSecondsSpecified: COpaquePointer?): Int
    fun put_SecondsSpecified(bSecondsSpecified: Short): Int
    fun get_Microseconds(iMicroseconds: COpaquePointer?): Int
    fun put_Microseconds(iMicroseconds: Int): Int
    fun get_MicrosecondsSpecified(bMicrosecondsSpecified: COpaquePointer?): Int
    fun put_MicrosecondsSpecified(bMicrosecondsSpecified: Short): Int
    fun get_UTC(iUTC: COpaquePointer?): Int
    fun put_UTC(iUTC: Int): Int
    fun get_UTCSpecified(bUTCSpecified: COpaquePointer?): Int
    fun put_UTCSpecified(bUTCSpecified: Short): Int
    fun get_IsInterval(bIsInterval: COpaquePointer?): Int
    fun put_IsInterval(bIsInterval: Short): Int
    fun GetVarDate(bIsLocal: Short, dVarDate: COpaquePointer?): Int
    fun SetVarDate(dVarDate: Double, bIsLocal: Short): Int
    fun GetFileTime(bIsLocal: Short, strFileTime: COpaquePointer?): Int
    fun SetFileTime(strFileTime: COpaquePointer?, bIsLocal: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e97458au, 0xcf77u, 0x11d3u, 0xb38f00105a1f473auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e97458au, 0xcf77u, 0x11d3u, 0xb38f00105a1f473auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).put_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Year(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Year(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_YearSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_YearSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Month(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Month(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_MonthSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_MonthSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Day(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Day(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_DaySpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_DaySpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Hours(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Hours(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_HoursSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_HoursSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Minutes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Minutes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_MinutesSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_MinutesSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Seconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Seconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_SecondsSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_SecondsSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_Microseconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_Microseconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_MicrosecondsSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_MicrosecondsSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_UTC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemDateTimeImpl).put_UTC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_UTCSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_UTCSpecified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).get_IsInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemDateTimeImpl).put_IsInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).GetVarDate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Short -> implemented(self) { (it as ISWbemDateTimeImpl).SetVarDate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as ISWbemDateTimeImpl).GetFileTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISWbemDateTimeImpl).SetFileTime(a0, a1) } },
            ))
        }
    }
}

private fun abiISWbemEventSource_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemEventSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemEventSource(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun NextEvent(iTimeoutMs: Int, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemEventSource_7(ptr, iTimeoutMs, objWbemObject))
    fun NextEvent(iTimeoutMs: Int, objWbemObject: CValuesRef<*>?): Int = memScoped { NextEvent(iTimeoutMs, objWbemObject?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemEventSource_8(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27d54d92u, 0xebeu, 0x11d2u, 0x8b2200600806d9b6uL)
    }
}

interface ISWbemEventSourceImpl : windows.win32.system.com.IDispatchImpl {
    fun NextEvent(iTimeoutMs: Int, objWbemObject: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27d54d92u, 0xebeu, 0x11d2u, 0x8b2200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27d54d92u, 0xebeu, 0x11d2u, 0x8b2200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).NextEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemEventSourceImpl).get_Security_(a0) } },
            ))
        }
    }
}

open class ISWbemLastError(ptr: COpaquePointer) : ISWbemObject(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd962db84u, 0xd4bbu, 0x11d1u, 0x8b0900600806d9b6uL)
    }
}

interface ISWbemLastErrorImpl : ISWbemObjectImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd962db84u, 0xd4bbu, 0x11d1u, 0x8b0900600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd962db84u, 0xd4bbu, 0x11d1u, 0x8b0900600806d9b6uL), guidOf(0x76a6415au, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Put_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).PutAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Delete_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).DeleteAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Instances_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).InstancesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Subclasses_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).SubclassesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: Short, a6: COpaquePointer?, a7: COpaquePointer?, a8: Int, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Associators_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Short, a6: Short, a7: COpaquePointer?, a8: COpaquePointer?, a9: Int, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).AssociatorsAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: Short, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).References_(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).ReferencesAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).ExecMethod_(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).ExecMethodAsync_(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).Clone_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).GetObjectText_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).SpawnDerivedClass_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).SpawnInstance_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).CompareTo_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Qualifiers_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Properties_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Methods_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Derivation_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Path_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLastErrorImpl).get_Security_(a0) } },
            ))
        }
    }
}

private fun abiISWbemLocator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6, address(a7), address(a8))

private fun abiISWbemLocator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemLocator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ConnectServer(strServer: CPointer<*>?, strNamespace: CPointer<*>?, strUser: CPointer<*>?, strPassword: CPointer<*>?, strLocale: CPointer<*>?, strAuthority: CPointer<*>?, iSecurityFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemServices: CPointer<*>?): Int = checkHresult(abiISWbemLocator_7(ptr, strServer, strNamespace, strUser, strPassword, strLocale, strAuthority, iSecurityFlags, objWbemNamedValueSet, objWbemServices))
    fun ConnectServer(strServer: CValuesRef<*>?, strNamespace: CValuesRef<*>?, strUser: CValuesRef<*>?, strPassword: CValuesRef<*>?, strLocale: CValuesRef<*>?, strAuthority: CValuesRef<*>?, iSecurityFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemServices: CValuesRef<*>?): Int = memScoped { ConnectServer(strServer?.getPointer(this), strNamespace?.getPointer(this), strUser?.getPointer(this), strPassword?.getPointer(this), strLocale?.getPointer(this), strAuthority?.getPointer(this), iSecurityFlags, objWbemNamedValueSet?.getPointer(this), objWbemServices?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemLocator_8(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415bu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)
    }
}

interface ISWbemLocatorImpl : windows.win32.system.com.IDispatchImpl {
    fun ConnectServer(strServer: COpaquePointer?, strNamespace: COpaquePointer?, strUser: COpaquePointer?, strPassword: COpaquePointer?, strLocale: COpaquePointer?, strAuthority: COpaquePointer?, iSecurityFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemServices: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415bu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a6415bu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).ConnectServer(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemLocatorImpl).get_Security_(a0) } },
            ))
        }
    }
}

private fun abiISWbemMethod_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemMethod_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemMethod_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemMethod_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemMethod_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemMethod(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(strName: CPointer<*>?): Int = checkHresult(abiISWbemMethod_7(ptr, strName))
    fun get_Name(strName: CValuesRef<*>?): Int = memScoped { get_Name(strName?.getPointer(this)) }
    fun get_Origin(strOrigin: CPointer<*>?): Int = checkHresult(abiISWbemMethod_8(ptr, strOrigin))
    fun get_Origin(strOrigin: CValuesRef<*>?): Int = memScoped { get_Origin(strOrigin?.getPointer(this)) }
    fun get_InParameters(objWbemInParameters: CPointer<*>?): Int = checkHresult(abiISWbemMethod_9(ptr, objWbemInParameters))
    fun get_InParameters(objWbemInParameters: CValuesRef<*>?): Int = memScoped { get_InParameters(objWbemInParameters?.getPointer(this)) }
    fun get_OutParameters(objWbemOutParameters: CPointer<*>?): Int = checkHresult(abiISWbemMethod_10(ptr, objWbemOutParameters))
    fun get_OutParameters(objWbemOutParameters: CValuesRef<*>?): Int = memScoped { get_OutParameters(objWbemOutParameters?.getPointer(this)) }
    fun get_Qualifiers_(objWbemQualifierSet: CPointer<*>?): Int = checkHresult(abiISWbemMethod_11(ptr, objWbemQualifierSet))
    fun get_Qualifiers_(objWbemQualifierSet: CValuesRef<*>?): Int = memScoped { get_Qualifiers_(objWbemQualifierSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x422e8e90u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL)
    }
}

interface ISWbemMethodImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(strName: COpaquePointer?): Int
    fun get_Origin(strOrigin: COpaquePointer?): Int
    fun get_InParameters(objWbemInParameters: COpaquePointer?): Int
    fun get_OutParameters(objWbemOutParameters: COpaquePointer?): Int
    fun get_Qualifiers_(objWbemQualifierSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x422e8e90u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x422e8e90u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).get_Origin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).get_InParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).get_OutParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodImpl).get_Qualifiers_(a0) } },
            ))
        }
    }
}

private fun abiISWbemMethodSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemMethodSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemMethodSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemMethodSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemMethodSet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(strName: CPointer<*>?, iFlags: Int, objWbemMethod: CPointer<*>?): Int = checkHresult(abiISWbemMethodSet_8(ptr, strName, iFlags, objWbemMethod))
    fun Item(strName: CValuesRef<*>?, iFlags: Int, objWbemMethod: CValuesRef<*>?): Int = memScoped { Item(strName?.getPointer(this), iFlags, objWbemMethod?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemMethodSet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc93ba292u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL)
    }
}

interface ISWbemMethodSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(strName: COpaquePointer?, iFlags: Int, objWbemMethod: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc93ba292u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc93ba292u, 0xd955u, 0x11d1u, 0x8b0900600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemMethodSetImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiISWbemNamedValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemNamedValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemNamedValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemNamedValue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemNamedValue_7(ptr, varValue))
    fun get_Value(varValue: CValuesRef<*>?): Int = memScoped { get_Value(varValue?.getPointer(this)) }
    fun put_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemNamedValue_8(ptr, varValue))
    fun put_Value(varValue: CValuesRef<*>?): Int = memScoped { put_Value(varValue?.getPointer(this)) }
    fun get_Name(strName: CPointer<*>?): Int = checkHresult(abiISWbemNamedValue_9(ptr, strName))
    fun get_Name(strName: CValuesRef<*>?): Int = memScoped { get_Name(strName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a64164u, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)
    }
}

interface ISWbemNamedValueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(varValue: COpaquePointer?): Int
    fun put_Value(varValue: COpaquePointer?): Int
    fun get_Name(strName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a64164u, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a64164u, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).put_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueImpl).get_Name(a0) } },
            ))
        }
    }
}

private fun abiISWbemNamedValueSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemNamedValueSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemNamedValueSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemNamedValueSet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISWbemNamedValueSet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISWbemNamedValueSet_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemNamedValueSet_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISWbemNamedValueSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemNamedValueSet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(strName: CPointer<*>?, iFlags: Int, objWbemNamedValue: CPointer<*>?): Int = checkHresult(abiISWbemNamedValueSet_8(ptr, strName, iFlags, objWbemNamedValue))
    fun Item(strName: CValuesRef<*>?, iFlags: Int, objWbemNamedValue: CValuesRef<*>?): Int = memScoped { Item(strName?.getPointer(this), iFlags, objWbemNamedValue?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemNamedValueSet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun Add(strName: CPointer<*>?, varValue: CPointer<*>?, iFlags: Int, objWbemNamedValue: CPointer<*>?): Int = checkHresult(abiISWbemNamedValueSet_10(ptr, strName, varValue, iFlags, objWbemNamedValue))
    fun Add(strName: CValuesRef<*>?, varValue: CValuesRef<*>?, iFlags: Int, objWbemNamedValue: CValuesRef<*>?): Int = memScoped { Add(strName?.getPointer(this), varValue?.getPointer(this), iFlags, objWbemNamedValue?.getPointer(this)) }
    fun Remove(strName: CPointer<*>?, iFlags: Int): Int = checkHresult(abiISWbemNamedValueSet_11(ptr, strName, iFlags))
    fun Remove(strName: CValuesRef<*>?, iFlags: Int): Int = memScoped { Remove(strName?.getPointer(this), iFlags) }
    fun Clone(objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemNamedValueSet_12(ptr, objWbemNamedValueSet))
    fun Clone(objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { Clone(objWbemNamedValueSet?.getPointer(this)) }
    fun DeleteAll(): Int = checkHresult(abiISWbemNamedValueSet_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf2376eau, 0xce8cu, 0x11d1u, 0x8b0500600806d9b6uL)
    }
}

interface ISWbemNamedValueSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(strName: COpaquePointer?, iFlags: Int, objWbemNamedValue: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun Add(strName: COpaquePointer?, varValue: COpaquePointer?, iFlags: Int, objWbemNamedValue: COpaquePointer?): Int
    fun Remove(strName: COpaquePointer?, iFlags: Int): Int
    fun Clone(objWbemNamedValueSet: COpaquePointer?): Int
    fun DeleteAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf2376eau, 0xce8cu, 0x11d1u, 0x8b0500600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf2376eau, 0xce8cu, 0x11d1u, 0x8b0500600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).Add(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISWbemNamedValueSetImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemNamedValueSetImpl).DeleteAll() } },
            ))
        }
    }
}

private fun abiISWbemObject_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISWbemObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemObject_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemObject_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemObject_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISWbemObject_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemObject_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISWbemObject_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemObject_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Short, a5: Short, a6: CPointer<*>?, a7: CPointer<*>?, a8: Int, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6), address(a7), a8, address(a9), address(a10))

private fun abiISWbemObject_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Short, a6: Short, a7: CPointer<*>?, a8: CPointer<*>?, a9: Int, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7), address(a8), a9, address(a10), address(a11))

private fun abiISWbemObject_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short, a3: Short, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), a5, address(a6), address(a7))

private fun abiISWbemObject_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: Short, a5: CPointer<*>?, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), a6, address(a7), address(a8))

private fun abiISWbemObject_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemObject_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5))

private fun abiISWbemObject_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemObject_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemObject_24(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemObject_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemObject_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObject_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemObject(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Put_(iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectPath: CPointer<*>?): Int = checkHresult(abiISWbemObject_7(ptr, iFlags, objWbemNamedValueSet, objWbemObjectPath))
    fun Put_(iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectPath: CValuesRef<*>?): Int = memScoped { Put_(iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectPath?.getPointer(this)) }
    fun PutAsync_(objWbemSink: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_8(ptr, objWbemSink, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun PutAsync_(objWbemSink: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { PutAsync_(objWbemSink?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Delete_(iFlags: Int, objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_9(ptr, iFlags, objWbemNamedValueSet))
    fun Delete_(iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { Delete_(iFlags, objWbemNamedValueSet?.getPointer(this)) }
    fun DeleteAsync_(objWbemSink: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_10(ptr, objWbemSink, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun DeleteAsync_(objWbemSink: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { DeleteAsync_(objWbemSink?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Instances_(iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_11(ptr, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun Instances_(iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { Instances_(iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun InstancesAsync_(objWbemSink: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_12(ptr, objWbemSink, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun InstancesAsync_(objWbemSink: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { InstancesAsync_(objWbemSink?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Subclasses_(iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_13(ptr, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun Subclasses_(iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { Subclasses_(iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun SubclassesAsync_(objWbemSink: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_14(ptr, objWbemSink, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun SubclassesAsync_(objWbemSink: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { SubclassesAsync_(objWbemSink?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Associators_(strAssocClass: CPointer<*>?, strResultClass: CPointer<*>?, strResultRole: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CPointer<*>?, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_15(ptr, strAssocClass, strResultClass, strResultRole, strRole, bClassesOnly, bSchemaOnly, strRequiredAssocQualifier, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun Associators_(strAssocClass: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strResultRole: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CValuesRef<*>?, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { Associators_(strAssocClass?.getPointer(this), strResultClass?.getPointer(this), strResultRole?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredAssocQualifier?.getPointer(this), strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun AssociatorsAsync_(objWbemSink: CPointer<*>?, strAssocClass: CPointer<*>?, strResultClass: CPointer<*>?, strResultRole: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CPointer<*>?, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_16(ptr, objWbemSink, strAssocClass, strResultClass, strResultRole, strRole, bClassesOnly, bSchemaOnly, strRequiredAssocQualifier, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun AssociatorsAsync_(objWbemSink: CValuesRef<*>?, strAssocClass: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strResultRole: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CValuesRef<*>?, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { AssociatorsAsync_(objWbemSink?.getPointer(this), strAssocClass?.getPointer(this), strResultClass?.getPointer(this), strResultRole?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredAssocQualifier?.getPointer(this), strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun References_(strResultClass: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_17(ptr, strResultClass, strRole, bClassesOnly, bSchemaOnly, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun References_(strResultClass: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { References_(strResultClass?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun ReferencesAsync_(objWbemSink: CPointer<*>?, strResultClass: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_18(ptr, objWbemSink, strResultClass, strRole, bClassesOnly, bSchemaOnly, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ReferencesAsync_(objWbemSink: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ReferencesAsync_(objWbemSink?.getPointer(this), strResultClass?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun ExecMethod_(strMethodName: CPointer<*>?, objWbemInParameters: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemOutParameters: CPointer<*>?): Int = checkHresult(abiISWbemObject_19(ptr, strMethodName, objWbemInParameters, iFlags, objWbemNamedValueSet, objWbemOutParameters))
    fun ExecMethod_(strMethodName: CValuesRef<*>?, objWbemInParameters: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemOutParameters: CValuesRef<*>?): Int = memScoped { ExecMethod_(strMethodName?.getPointer(this), objWbemInParameters?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemOutParameters?.getPointer(this)) }
    fun ExecMethodAsync_(objWbemSink: CPointer<*>?, strMethodName: CPointer<*>?, objWbemInParameters: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemObject_20(ptr, objWbemSink, strMethodName, objWbemInParameters, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ExecMethodAsync_(objWbemSink: CValuesRef<*>?, strMethodName: CValuesRef<*>?, objWbemInParameters: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ExecMethodAsync_(objWbemSink?.getPointer(this), strMethodName?.getPointer(this), objWbemInParameters?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Clone_(objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemObject_21(ptr, objWbemObject))
    fun Clone_(objWbemObject: CValuesRef<*>?): Int = memScoped { Clone_(objWbemObject?.getPointer(this)) }
    fun GetObjectText_(iFlags: Int, strObjectText: CPointer<*>?): Int = checkHresult(abiISWbemObject_22(ptr, iFlags, strObjectText))
    fun GetObjectText_(iFlags: Int, strObjectText: CValuesRef<*>?): Int = memScoped { GetObjectText_(iFlags, strObjectText?.getPointer(this)) }
    fun SpawnDerivedClass_(iFlags: Int, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemObject_23(ptr, iFlags, objWbemObject))
    fun SpawnDerivedClass_(iFlags: Int, objWbemObject: CValuesRef<*>?): Int = memScoped { SpawnDerivedClass_(iFlags, objWbemObject?.getPointer(this)) }
    fun SpawnInstance_(iFlags: Int, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemObject_24(ptr, iFlags, objWbemObject))
    fun SpawnInstance_(iFlags: Int, objWbemObject: CValuesRef<*>?): Int = memScoped { SpawnInstance_(iFlags, objWbemObject?.getPointer(this)) }
    fun CompareTo_(objWbemObject: CPointer<*>?, iFlags: Int, bResult: CPointer<*>?): Int = checkHresult(abiISWbemObject_25(ptr, objWbemObject, iFlags, bResult))
    fun CompareTo_(objWbemObject: CValuesRef<*>?, iFlags: Int, bResult: CValuesRef<*>?): Int = memScoped { CompareTo_(objWbemObject?.getPointer(this), iFlags, bResult?.getPointer(this)) }
    fun get_Qualifiers_(objWbemQualifierSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_26(ptr, objWbemQualifierSet))
    fun get_Qualifiers_(objWbemQualifierSet: CValuesRef<*>?): Int = memScoped { get_Qualifiers_(objWbemQualifierSet?.getPointer(this)) }
    fun get_Properties_(objWbemPropertySet: CPointer<*>?): Int = checkHresult(abiISWbemObject_27(ptr, objWbemPropertySet))
    fun get_Properties_(objWbemPropertySet: CValuesRef<*>?): Int = memScoped { get_Properties_(objWbemPropertySet?.getPointer(this)) }
    fun get_Methods_(objWbemMethodSet: CPointer<*>?): Int = checkHresult(abiISWbemObject_28(ptr, objWbemMethodSet))
    fun get_Methods_(objWbemMethodSet: CValuesRef<*>?): Int = memScoped { get_Methods_(objWbemMethodSet?.getPointer(this)) }
    fun get_Derivation_(strClassNameArray: CPointer<*>?): Int = checkHresult(abiISWbemObject_29(ptr, strClassNameArray))
    fun get_Derivation_(strClassNameArray: CValuesRef<*>?): Int = memScoped { get_Derivation_(strClassNameArray?.getPointer(this)) }
    fun get_Path_(objWbemObjectPath: CPointer<*>?): Int = checkHresult(abiISWbemObject_30(ptr, objWbemObjectPath))
    fun get_Path_(objWbemObjectPath: CValuesRef<*>?): Int = memScoped { get_Path_(objWbemObjectPath?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemObject_31(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415au, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)
    }
}

interface ISWbemObjectImpl : windows.win32.system.com.IDispatchImpl {
    fun Put_(iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectPath: COpaquePointer?): Int
    fun PutAsync_(objWbemSink: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Delete_(iFlags: Int, objWbemNamedValueSet: COpaquePointer?): Int
    fun DeleteAsync_(objWbemSink: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Instances_(iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun InstancesAsync_(objWbemSink: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Subclasses_(iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun SubclassesAsync_(objWbemSink: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Associators_(strAssocClass: COpaquePointer?, strResultClass: COpaquePointer?, strResultRole: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: COpaquePointer?, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun AssociatorsAsync_(objWbemSink: COpaquePointer?, strAssocClass: COpaquePointer?, strResultClass: COpaquePointer?, strResultRole: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: COpaquePointer?, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun References_(strResultClass: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun ReferencesAsync_(objWbemSink: COpaquePointer?, strResultClass: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun ExecMethod_(strMethodName: COpaquePointer?, objWbemInParameters: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemOutParameters: COpaquePointer?): Int
    fun ExecMethodAsync_(objWbemSink: COpaquePointer?, strMethodName: COpaquePointer?, objWbemInParameters: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Clone_(objWbemObject: COpaquePointer?): Int
    fun GetObjectText_(iFlags: Int, strObjectText: COpaquePointer?): Int
    fun SpawnDerivedClass_(iFlags: Int, objWbemObject: COpaquePointer?): Int
    fun SpawnInstance_(iFlags: Int, objWbemObject: COpaquePointer?): Int
    fun CompareTo_(objWbemObject: COpaquePointer?, iFlags: Int, bResult: COpaquePointer?): Int
    fun get_Qualifiers_(objWbemQualifierSet: COpaquePointer?): Int
    fun get_Properties_(objWbemPropertySet: COpaquePointer?): Int
    fun get_Methods_(objWbemMethodSet: COpaquePointer?): Int
    fun get_Derivation_(strClassNameArray: COpaquePointer?): Int
    fun get_Path_(objWbemObjectPath: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415au, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a6415au, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Put_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).PutAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Delete_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).DeleteAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Instances_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).InstancesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Subclasses_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).SubclassesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: Short, a6: COpaquePointer?, a7: COpaquePointer?, a8: Int, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Associators_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Short, a6: Short, a7: COpaquePointer?, a8: COpaquePointer?, a9: Int, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).AssociatorsAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: Short, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).References_(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).ReferencesAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).ExecMethod_(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).ExecMethodAsync_(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).Clone_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).GetObjectText_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).SpawnDerivedClass_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).SpawnInstance_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).CompareTo_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Qualifiers_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Properties_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Methods_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Derivation_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Path_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectImpl).get_Security_(a0) } },
            ))
        }
    }
}

private fun abiISWbemObjectEx_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemObjectEx_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectEx_34(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiISWbemObjectEx_35(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class ISWbemObjectEx(ptr: COpaquePointer) : ISWbemObject(ptr) {
    fun Refresh_(iFlags: Int, objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemObjectEx_32(ptr, iFlags, objWbemNamedValueSet))
    fun Refresh_(iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { Refresh_(iFlags, objWbemNamedValueSet?.getPointer(this)) }
    fun get_SystemProperties_(objWbemPropertySet: CPointer<*>?): Int = checkHresult(abiISWbemObjectEx_33(ptr, objWbemPropertySet))
    fun get_SystemProperties_(objWbemPropertySet: CValuesRef<*>?): Int = memScoped { get_SystemProperties_(objWbemPropertySet?.getPointer(this)) }
    fun GetText_(iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, bsText: CPointer<*>?): Int = checkHresult(abiISWbemObjectEx_34(ptr, iObjectTextFormat, iFlags, objWbemNamedValueSet, bsText))
    fun GetText_(iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, bsText: CValuesRef<*>?): Int = memScoped { GetText_(iObjectTextFormat, iFlags, objWbemNamedValueSet?.getPointer(this), bsText?.getPointer(this)) }
    fun SetFromText_(bsText: CPointer<*>?, iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemObjectEx_35(ptr, bsText, iObjectTextFormat, iFlags, objWbemNamedValueSet))
    fun SetFromText_(bsText: CValuesRef<*>?, iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { SetFromText_(bsText?.getPointer(this), iObjectTextFormat, iFlags, objWbemNamedValueSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269ad56au, 0x8a67u, 0x4129u, 0xbc8c0506dcfe9880uL)
    }
}

interface ISWbemObjectExImpl : ISWbemObjectImpl {
    fun Refresh_(iFlags: Int, objWbemNamedValueSet: COpaquePointer?): Int
    fun get_SystemProperties_(objWbemPropertySet: COpaquePointer?): Int
    fun GetText_(iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, bsText: COpaquePointer?): Int
    fun SetFromText_(bsText: COpaquePointer?, iObjectTextFormat: Int, iFlags: Int, objWbemNamedValueSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269ad56au, 0x8a67u, 0x4129u, 0xbc8c0506dcfe9880uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x269ad56au, 0x8a67u, 0x4129u, 0xbc8c0506dcfe9880uL), guidOf(0x76a6415au, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Put_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).PutAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Delete_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).DeleteAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Instances_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).InstancesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Subclasses_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).SubclassesAsync_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: Short, a6: COpaquePointer?, a7: COpaquePointer?, a8: Int, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Associators_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Short, a6: Short, a7: COpaquePointer?, a8: COpaquePointer?, a9: Int, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).AssociatorsAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: Short, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).References_(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).ReferencesAsync_(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).ExecMethod_(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).ExecMethodAsync_(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Clone_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).GetObjectText_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).SpawnDerivedClass_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).SpawnInstance_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).CompareTo_(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Qualifiers_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Properties_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Methods_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Derivation_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Path_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_Security_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).Refresh_(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).get_SystemProperties_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).GetText_(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISWbemObjectExImpl).SetFromText_(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISWbemObjectPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISWbemObjectPath_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISWbemObjectPath_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectPath_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemObjectPath(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Path(strPath: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_7(ptr, strPath))
    fun get_Path(strPath: CValuesRef<*>?): Int = memScoped { get_Path(strPath?.getPointer(this)) }
    fun put_Path(strPath: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_8(ptr, strPath))
    fun put_Path(strPath: CValuesRef<*>?): Int = memScoped { put_Path(strPath?.getPointer(this)) }
    fun get_RelPath(strRelPath: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_9(ptr, strRelPath))
    fun get_RelPath(strRelPath: CValuesRef<*>?): Int = memScoped { get_RelPath(strRelPath?.getPointer(this)) }
    fun put_RelPath(strRelPath: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_10(ptr, strRelPath))
    fun put_RelPath(strRelPath: CValuesRef<*>?): Int = memScoped { put_RelPath(strRelPath?.getPointer(this)) }
    fun get_Server(strServer: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_11(ptr, strServer))
    fun get_Server(strServer: CValuesRef<*>?): Int = memScoped { get_Server(strServer?.getPointer(this)) }
    fun put_Server(strServer: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_12(ptr, strServer))
    fun put_Server(strServer: CValuesRef<*>?): Int = memScoped { put_Server(strServer?.getPointer(this)) }
    fun get_Namespace(strNamespace: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_13(ptr, strNamespace))
    fun get_Namespace(strNamespace: CValuesRef<*>?): Int = memScoped { get_Namespace(strNamespace?.getPointer(this)) }
    fun put_Namespace(strNamespace: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_14(ptr, strNamespace))
    fun put_Namespace(strNamespace: CValuesRef<*>?): Int = memScoped { put_Namespace(strNamespace?.getPointer(this)) }
    fun get_ParentNamespace(strParentNamespace: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_15(ptr, strParentNamespace))
    fun get_ParentNamespace(strParentNamespace: CValuesRef<*>?): Int = memScoped { get_ParentNamespace(strParentNamespace?.getPointer(this)) }
    fun get_DisplayName(strDisplayName: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_16(ptr, strDisplayName))
    fun get_DisplayName(strDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(strDisplayName?.getPointer(this)) }
    fun put_DisplayName(strDisplayName: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_17(ptr, strDisplayName))
    fun put_DisplayName(strDisplayName: CValuesRef<*>?): Int = memScoped { put_DisplayName(strDisplayName?.getPointer(this)) }
    fun get_Class(strClass: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_18(ptr, strClass))
    fun get_Class(strClass: CValuesRef<*>?): Int = memScoped { get_Class(strClass?.getPointer(this)) }
    fun put_Class(strClass: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_19(ptr, strClass))
    fun put_Class(strClass: CValuesRef<*>?): Int = memScoped { put_Class(strClass?.getPointer(this)) }
    fun get_IsClass(bIsClass: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_20(ptr, bIsClass))
    fun get_IsClass(bIsClass: CValuesRef<*>?): Int = memScoped { get_IsClass(bIsClass?.getPointer(this)) }
    fun SetAsClass(): Int = checkHresult(abiISWbemObjectPath_21(ptr))
    fun get_IsSingleton(bIsSingleton: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_22(ptr, bIsSingleton))
    fun get_IsSingleton(bIsSingleton: CValuesRef<*>?): Int = memScoped { get_IsSingleton(bIsSingleton?.getPointer(this)) }
    fun SetAsSingleton(): Int = checkHresult(abiISWbemObjectPath_23(ptr))
    fun get_Keys(objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_24(ptr, objWbemNamedValueSet))
    fun get_Keys(objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { get_Keys(objWbemNamedValueSet?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_25(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }
    fun get_Locale(strLocale: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_26(ptr, strLocale))
    fun get_Locale(strLocale: CValuesRef<*>?): Int = memScoped { get_Locale(strLocale?.getPointer(this)) }
    fun put_Locale(strLocale: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_27(ptr, strLocale))
    fun put_Locale(strLocale: CValuesRef<*>?): Int = memScoped { put_Locale(strLocale?.getPointer(this)) }
    fun get_Authority(strAuthority: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_28(ptr, strAuthority))
    fun get_Authority(strAuthority: CValuesRef<*>?): Int = memScoped { get_Authority(strAuthority?.getPointer(this)) }
    fun put_Authority(strAuthority: CPointer<*>?): Int = checkHresult(abiISWbemObjectPath_29(ptr, strAuthority))
    fun put_Authority(strAuthority: CValuesRef<*>?): Int = memScoped { put_Authority(strAuthority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5791bc27u, 0xce9cu, 0x11d1u, 0x97bf0000f81e849cuL)
    }
}

interface ISWbemObjectPathImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Path(strPath: COpaquePointer?): Int
    fun put_Path(strPath: COpaquePointer?): Int
    fun get_RelPath(strRelPath: COpaquePointer?): Int
    fun put_RelPath(strRelPath: COpaquePointer?): Int
    fun get_Server(strServer: COpaquePointer?): Int
    fun put_Server(strServer: COpaquePointer?): Int
    fun get_Namespace(strNamespace: COpaquePointer?): Int
    fun put_Namespace(strNamespace: COpaquePointer?): Int
    fun get_ParentNamespace(strParentNamespace: COpaquePointer?): Int
    fun get_DisplayName(strDisplayName: COpaquePointer?): Int
    fun put_DisplayName(strDisplayName: COpaquePointer?): Int
    fun get_Class(strClass: COpaquePointer?): Int
    fun put_Class(strClass: COpaquePointer?): Int
    fun get_IsClass(bIsClass: COpaquePointer?): Int
    fun SetAsClass(): Int
    fun get_IsSingleton(bIsSingleton: COpaquePointer?): Int
    fun SetAsSingleton(): Int
    fun get_Keys(objWbemNamedValueSet: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int
    fun get_Locale(strLocale: COpaquePointer?): Int
    fun put_Locale(strLocale: COpaquePointer?): Int
    fun get_Authority(strAuthority: COpaquePointer?): Int
    fun put_Authority(strAuthority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5791bc27u, 0xce9cu, 0x11d1u, 0x97bf0000f81e849cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5791bc27u, 0xce9cu, 0x11d1u, 0x97bf0000f81e849cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_RelPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_RelPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Server(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Server(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Namespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Namespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_ParentNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_IsClass(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).SetAsClass() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_IsSingleton(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).SetAsSingleton() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Keys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Security_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Locale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Locale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).get_Authority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectPathImpl).put_Authority(a0) } },
            ))
        }
    }
}

private fun abiISWbemObjectSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemObjectSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectSet_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemObjectSet_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISWbemObjectSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemObjectSet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(strObjectPath: CPointer<*>?, iFlags: Int, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemObjectSet_8(ptr, strObjectPath, iFlags, objWbemObject))
    fun Item(strObjectPath: CValuesRef<*>?, iFlags: Int, objWbemObject: CValuesRef<*>?): Int = memScoped { Item(strObjectPath?.getPointer(this), iFlags, objWbemObject?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemObjectSet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemObjectSet_10(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }
    fun ItemIndex(lIndex: Int, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemObjectSet_11(ptr, lIndex, objWbemObject))
    fun ItemIndex(lIndex: Int, objWbemObject: CValuesRef<*>?): Int = memScoped { ItemIndex(lIndex, objWbemObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415fu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)
    }
}

interface ISWbemObjectSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(strObjectPath: COpaquePointer?, iFlags: Int, objWbemObject: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int
    fun ItemIndex(lIndex: Int, objWbemObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415fu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a6415fu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).get_Security_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemObjectSetImpl).ItemIndex(a0, a1) } },
            ))
        }
    }
}

private fun abiISWbemPrivilege_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPrivilege_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemPrivilege_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPrivilege_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPrivilege_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemPrivilege(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IsEnabled(bIsEnabled: CPointer<*>?): Int = checkHresult(abiISWbemPrivilege_7(ptr, bIsEnabled))
    fun get_IsEnabled(bIsEnabled: CValuesRef<*>?): Int = memScoped { get_IsEnabled(bIsEnabled?.getPointer(this)) }
    fun put_IsEnabled(bIsEnabled: Short): Int = checkHresult(abiISWbemPrivilege_8(ptr, bIsEnabled))
    fun get_Name(strDisplayName: CPointer<*>?): Int = checkHresult(abiISWbemPrivilege_9(ptr, strDisplayName))
    fun get_Name(strDisplayName: CValuesRef<*>?): Int = memScoped { get_Name(strDisplayName?.getPointer(this)) }
    fun get_DisplayName(strDisplayName: CPointer<*>?): Int = checkHresult(abiISWbemPrivilege_10(ptr, strDisplayName))
    fun get_DisplayName(strDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(strDisplayName?.getPointer(this)) }
    fun get_Identifier(iPrivilege: CPointer<*>?): Int = checkHresult(abiISWbemPrivilege_11(ptr, iPrivilege))
    fun get_Identifier(iPrivilege: CValuesRef<*>?): Int = memScoped { get_Identifier(iPrivilege?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ee67bdu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)
    }
}

interface ISWbemPrivilegeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IsEnabled(bIsEnabled: COpaquePointer?): Int
    fun put_IsEnabled(bIsEnabled: Short): Int
    fun get_Name(strDisplayName: COpaquePointer?): Int
    fun get_DisplayName(strDisplayName: COpaquePointer?): Int
    fun get_Identifier(iPrivilege: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ee67bdu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26ee67bdu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).get_IsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemPrivilegeImpl).put_IsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeImpl).get_Identifier(a0) } },
            ))
        }
    }
}

private fun abiISWbemPrivilegeSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPrivilegeSet_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemPrivilegeSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPrivilegeSet_10(self: COpaquePointer?, a0: Int, a1: Short, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiISWbemPrivilegeSet_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemPrivilegeSet_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISWbemPrivilegeSet_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ISWbemPrivilegeSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemPrivilegeSet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(iPrivilege: Int, objWbemPrivilege: CPointer<*>?): Int = checkHresult(abiISWbemPrivilegeSet_8(ptr, iPrivilege, objWbemPrivilege))
    fun Item(iPrivilege: Int, objWbemPrivilege: CValuesRef<*>?): Int = memScoped { Item(iPrivilege, objWbemPrivilege?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemPrivilegeSet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun Add(iPrivilege: Int, bIsEnabled: Short, objWbemPrivilege: CPointer<*>?): Int = checkHresult(abiISWbemPrivilegeSet_10(ptr, iPrivilege, bIsEnabled, objWbemPrivilege))
    fun Add(iPrivilege: Int, bIsEnabled: Short, objWbemPrivilege: CValuesRef<*>?): Int = memScoped { Add(iPrivilege, bIsEnabled, objWbemPrivilege?.getPointer(this)) }
    fun Remove(iPrivilege: Int): Int = checkHresult(abiISWbemPrivilegeSet_11(ptr, iPrivilege))
    fun DeleteAll(): Int = checkHresult(abiISWbemPrivilegeSet_12(ptr))
    fun AddAsString(strPrivilege: CPointer<*>?, bIsEnabled: Short, objWbemPrivilege: CPointer<*>?): Int = checkHresult(abiISWbemPrivilegeSet_13(ptr, strPrivilege, bIsEnabled, objWbemPrivilege))
    fun AddAsString(strPrivilege: CValuesRef<*>?, bIsEnabled: Short, objWbemPrivilege: CValuesRef<*>?): Int = memScoped { AddAsString(strPrivilege?.getPointer(this), bIsEnabled, objWbemPrivilege?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ee67bfu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)
    }
}

interface ISWbemPrivilegeSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(iPrivilege: Int, objWbemPrivilege: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun Add(iPrivilege: Int, bIsEnabled: Short, objWbemPrivilege: COpaquePointer?): Int
    fun Remove(iPrivilege: Int): Int
    fun DeleteAll(): Int
    fun AddAsString(strPrivilege: COpaquePointer?, bIsEnabled: Short, objWbemPrivilege: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ee67bfu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26ee67bfu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).Add(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemPrivilegeSetImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).DeleteAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPrivilegeSetImpl).AddAsString(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISWbemProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemProperty_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemProperty_7(ptr, varValue))
    fun get_Value(varValue: CValuesRef<*>?): Int = memScoped { get_Value(varValue?.getPointer(this)) }
    fun put_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemProperty_8(ptr, varValue))
    fun put_Value(varValue: CValuesRef<*>?): Int = memScoped { put_Value(varValue?.getPointer(this)) }
    fun get_Name(strName: CPointer<*>?): Int = checkHresult(abiISWbemProperty_9(ptr, strName))
    fun get_Name(strName: CValuesRef<*>?): Int = memScoped { get_Name(strName?.getPointer(this)) }
    fun get_IsLocal(bIsLocal: CPointer<*>?): Int = checkHresult(abiISWbemProperty_10(ptr, bIsLocal))
    fun get_IsLocal(bIsLocal: CValuesRef<*>?): Int = memScoped { get_IsLocal(bIsLocal?.getPointer(this)) }
    fun get_Origin(strOrigin: CPointer<*>?): Int = checkHresult(abiISWbemProperty_11(ptr, strOrigin))
    fun get_Origin(strOrigin: CValuesRef<*>?): Int = memScoped { get_Origin(strOrigin?.getPointer(this)) }
    fun get_CIMType(iCimType: CPointer<*>?): Int = checkHresult(abiISWbemProperty_12(ptr, iCimType))
    fun get_CIMType(iCimType: CValuesRef<*>?): Int = memScoped { get_CIMType(iCimType?.getPointer(this)) }
    fun get_Qualifiers_(objWbemQualifierSet: CPointer<*>?): Int = checkHresult(abiISWbemProperty_13(ptr, objWbemQualifierSet))
    fun get_Qualifiers_(objWbemQualifierSet: CValuesRef<*>?): Int = memScoped { get_Qualifiers_(objWbemQualifierSet?.getPointer(this)) }
    fun get_IsArray(bIsArray: CPointer<*>?): Int = checkHresult(abiISWbemProperty_14(ptr, bIsArray))
    fun get_IsArray(bIsArray: CValuesRef<*>?): Int = memScoped { get_IsArray(bIsArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a388f98u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL)
    }
}

interface ISWbemPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(varValue: COpaquePointer?): Int
    fun put_Value(varValue: COpaquePointer?): Int
    fun get_Name(strName: COpaquePointer?): Int
    fun get_IsLocal(bIsLocal: COpaquePointer?): Int
    fun get_Origin(strOrigin: COpaquePointer?): Int
    fun get_CIMType(iCimType: COpaquePointer?): Int
    fun get_Qualifiers_(objWbemQualifierSet: COpaquePointer?): Int
    fun get_IsArray(bIsArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a388f98u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a388f98u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).put_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_Origin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_CIMType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_Qualifiers_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertyImpl).get_IsArray(a0) } },
            ))
        }
    }
}

private fun abiISWbemPropertySet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPropertySet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemPropertySet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemPropertySet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Short, a3: Int, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3, address(a4))

private fun abiISWbemPropertySet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISWbemPropertySet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemPropertySet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(strName: CPointer<*>?, iFlags: Int, objWbemProperty: CPointer<*>?): Int = checkHresult(abiISWbemPropertySet_8(ptr, strName, iFlags, objWbemProperty))
    fun Item(strName: CValuesRef<*>?, iFlags: Int, objWbemProperty: CValuesRef<*>?): Int = memScoped { Item(strName?.getPointer(this), iFlags, objWbemProperty?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemPropertySet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun Add(strName: CPointer<*>?, iCIMType: Int, bIsArray: Short, iFlags: Int, objWbemProperty: CPointer<*>?): Int = checkHresult(abiISWbemPropertySet_10(ptr, strName, iCIMType, bIsArray, iFlags, objWbemProperty))
    fun Add(strName: CValuesRef<*>?, iCIMType: Int, bIsArray: Short, iFlags: Int, objWbemProperty: CValuesRef<*>?): Int = memScoped { Add(strName?.getPointer(this), iCIMType, bIsArray, iFlags, objWbemProperty?.getPointer(this)) }
    fun Remove(strName: CPointer<*>?, iFlags: Int): Int = checkHresult(abiISWbemPropertySet_11(ptr, strName, iFlags))
    fun Remove(strName: CValuesRef<*>?, iFlags: Int): Int = memScoped { Remove(strName?.getPointer(this), iFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdea0a7b2u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL)
    }
}

interface ISWbemPropertySetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(strName: COpaquePointer?, iFlags: Int, objWbemProperty: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun Add(strName: COpaquePointer?, iCIMType: Int, bIsArray: Short, iFlags: Int, objWbemProperty: COpaquePointer?): Int
    fun Remove(strName: COpaquePointer?, iFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdea0a7b2u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdea0a7b2u, 0xd4bau, 0x11d1u, 0x8b0900600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Short, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISWbemPropertySetImpl).Add(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISWbemPropertySetImpl).Remove(a0, a1) } },
            ))
        }
    }
}

private fun abiISWbemQualifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemQualifier_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemQualifier_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifier_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemQualifier_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemQualifier(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_7(ptr, varValue))
    fun get_Value(varValue: CValuesRef<*>?): Int = memScoped { get_Value(varValue?.getPointer(this)) }
    fun put_Value(varValue: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_8(ptr, varValue))
    fun put_Value(varValue: CValuesRef<*>?): Int = memScoped { put_Value(varValue?.getPointer(this)) }
    fun get_Name(strName: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_9(ptr, strName))
    fun get_Name(strName: CValuesRef<*>?): Int = memScoped { get_Name(strName?.getPointer(this)) }
    fun get_IsLocal(bIsLocal: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_10(ptr, bIsLocal))
    fun get_IsLocal(bIsLocal: CValuesRef<*>?): Int = memScoped { get_IsLocal(bIsLocal?.getPointer(this)) }
    fun get_PropagatesToSubclass(bPropagatesToSubclass: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_11(ptr, bPropagatesToSubclass))
    fun get_PropagatesToSubclass(bPropagatesToSubclass: CValuesRef<*>?): Int = memScoped { get_PropagatesToSubclass(bPropagatesToSubclass?.getPointer(this)) }
    fun put_PropagatesToSubclass(bPropagatesToSubclass: Short): Int = checkHresult(abiISWbemQualifier_12(ptr, bPropagatesToSubclass))
    fun get_PropagatesToInstance(bPropagatesToInstance: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_13(ptr, bPropagatesToInstance))
    fun get_PropagatesToInstance(bPropagatesToInstance: CValuesRef<*>?): Int = memScoped { get_PropagatesToInstance(bPropagatesToInstance?.getPointer(this)) }
    fun put_PropagatesToInstance(bPropagatesToInstance: Short): Int = checkHresult(abiISWbemQualifier_14(ptr, bPropagatesToInstance))
    fun get_IsOverridable(bIsOverridable: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_15(ptr, bIsOverridable))
    fun get_IsOverridable(bIsOverridable: CValuesRef<*>?): Int = memScoped { get_IsOverridable(bIsOverridable?.getPointer(this)) }
    fun put_IsOverridable(bIsOverridable: Short): Int = checkHresult(abiISWbemQualifier_16(ptr, bIsOverridable))
    fun get_IsAmended(bIsAmended: CPointer<*>?): Int = checkHresult(abiISWbemQualifier_17(ptr, bIsAmended))
    fun get_IsAmended(bIsAmended: CValuesRef<*>?): Int = memScoped { get_IsAmended(bIsAmended?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79b05932u, 0xd3b7u, 0x11d1u, 0x8b0600600806d9b6uL)
    }
}

interface ISWbemQualifierImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(varValue: COpaquePointer?): Int
    fun put_Value(varValue: COpaquePointer?): Int
    fun get_Name(strName: COpaquePointer?): Int
    fun get_IsLocal(bIsLocal: COpaquePointer?): Int
    fun get_PropagatesToSubclass(bPropagatesToSubclass: COpaquePointer?): Int
    fun put_PropagatesToSubclass(bPropagatesToSubclass: Short): Int
    fun get_PropagatesToInstance(bPropagatesToInstance: COpaquePointer?): Int
    fun put_PropagatesToInstance(bPropagatesToInstance: Short): Int
    fun get_IsOverridable(bIsOverridable: COpaquePointer?): Int
    fun put_IsOverridable(bIsOverridable: Short): Int
    fun get_IsAmended(bIsAmended: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79b05932u, 0xd3b7u, 0x11d1u, 0x8b0600600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79b05932u, 0xd3b7u, 0x11d1u, 0x8b0600600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).put_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_PropagatesToSubclass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemQualifierImpl).put_PropagatesToSubclass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_PropagatesToInstance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemQualifierImpl).put_PropagatesToInstance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_IsOverridable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemQualifierImpl).put_IsOverridable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierImpl).get_IsAmended(a0) } },
            ))
        }
    }
}

private fun abiISWbemQualifierSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifierSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemQualifierSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemQualifierSet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short, a3: Short, a4: Short, a5: Int, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), a5, address(a6))

private fun abiISWbemQualifierSet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISWbemQualifierSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemQualifierSet_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(name: CPointer<*>?, iFlags: Int, objWbemQualifier: CPointer<*>?): Int = checkHresult(abiISWbemQualifierSet_8(ptr, name, iFlags, objWbemQualifier))
    fun Item(name: CValuesRef<*>?, iFlags: Int, objWbemQualifier: CValuesRef<*>?): Int = memScoped { Item(name?.getPointer(this), iFlags, objWbemQualifier?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemQualifierSet_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun Add(strName: CPointer<*>?, varVal: CPointer<*>?, bPropagatesToSubclass: Short, bPropagatesToInstance: Short, bIsOverridable: Short, iFlags: Int, objWbemQualifier: CPointer<*>?): Int = checkHresult(abiISWbemQualifierSet_10(ptr, strName, varVal, bPropagatesToSubclass, bPropagatesToInstance, bIsOverridable, iFlags, objWbemQualifier))
    fun Add(strName: CValuesRef<*>?, varVal: CValuesRef<*>?, bPropagatesToSubclass: Short, bPropagatesToInstance: Short, bIsOverridable: Short, iFlags: Int, objWbemQualifier: CValuesRef<*>?): Int = memScoped { Add(strName?.getPointer(this), varVal?.getPointer(this), bPropagatesToSubclass, bPropagatesToInstance, bIsOverridable, iFlags, objWbemQualifier?.getPointer(this)) }
    fun Remove(strName: CPointer<*>?, iFlags: Int): Int = checkHresult(abiISWbemQualifierSet_11(ptr, strName, iFlags))
    fun Remove(strName: CValuesRef<*>?, iFlags: Int): Int = memScoped { Remove(strName?.getPointer(this), iFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b16ed16u, 0xd3dfu, 0x11d1u, 0x8b0800600806d9b6uL)
    }
}

interface ISWbemQualifierSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(name: COpaquePointer?, iFlags: Int, objWbemQualifier: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun Add(strName: COpaquePointer?, varVal: COpaquePointer?, bPropagatesToSubclass: Short, bPropagatesToInstance: Short, bIsOverridable: Short, iFlags: Int, objWbemQualifier: COpaquePointer?): Int
    fun Remove(strName: COpaquePointer?, iFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b16ed16u, 0xd3dfu, 0x11d1u, 0x8b0800600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b16ed16u, 0xd3dfu, 0x11d1u, 0x8b0800600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: Short, a4: Short, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as ISWbemQualifierSetImpl).Add(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISWbemQualifierSetImpl).Remove(a0, a1) } },
            ))
        }
    }
}

private fun abiISWbemRefreshableItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefreshableItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefreshableItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefreshableItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefreshableItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefreshableItem_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISWbemRefreshableItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Index(iIndex: CPointer<*>?): Int = checkHresult(abiISWbemRefreshableItem_7(ptr, iIndex))
    fun get_Index(iIndex: CValuesRef<*>?): Int = memScoped { get_Index(iIndex?.getPointer(this)) }
    fun get_Refresher(objWbemRefresher: CPointer<*>?): Int = checkHresult(abiISWbemRefreshableItem_8(ptr, objWbemRefresher))
    fun get_Refresher(objWbemRefresher: CValuesRef<*>?): Int = memScoped { get_Refresher(objWbemRefresher?.getPointer(this)) }
    fun get_IsSet(bIsSet: CPointer<*>?): Int = checkHresult(abiISWbemRefreshableItem_9(ptr, bIsSet))
    fun get_IsSet(bIsSet: CValuesRef<*>?): Int = memScoped { get_IsSet(bIsSet?.getPointer(this)) }
    fun get_Object(objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemRefreshableItem_10(ptr, objWbemObject))
    fun get_Object(objWbemObject: CValuesRef<*>?): Int = memScoped { get_Object(objWbemObject?.getPointer(this)) }
    fun get_ObjectSet(objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemRefreshableItem_11(ptr, objWbemObjectSet))
    fun get_ObjectSet(objWbemObjectSet: CValuesRef<*>?): Int = memScoped { get_ObjectSet(objWbemObjectSet?.getPointer(this)) }
    fun Remove(iFlags: Int): Int = checkHresult(abiISWbemRefreshableItem_12(ptr, iFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ad4bf92u, 0xdaabu, 0x11d3u, 0xb38f00105a1f473auL)
    }
}

interface ISWbemRefreshableItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Index(iIndex: COpaquePointer?): Int
    fun get_Refresher(objWbemRefresher: COpaquePointer?): Int
    fun get_IsSet(bIsSet: COpaquePointer?): Int
    fun get_Object(objWbemObject: COpaquePointer?): Int
    fun get_ObjectSet(objWbemObjectSet: COpaquePointer?): Int
    fun Remove(iFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ad4bf92u, 0xdaabu, 0x11d3u, 0xb38f00105a1f473auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ad4bf92u, 0xdaabu, 0x11d3u, 0xb38f00105a1f473auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).get_Refresher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).get_IsSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).get_Object(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefreshableItemImpl).get_ObjectSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemRefreshableItemImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiISWbemRefresher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefresher_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISWbemRefresher_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefresher_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemRefresher_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemRefresher_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiISWbemRefresher_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemRefresher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemRefresher_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISWbemRefresher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISWbemRefresher(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(pUnk: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_7(ptr, pUnk))
    fun get__NewEnum(pUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(pUnk?.getPointer(this)) }
    fun Item(iIndex: Int, objWbemRefreshableItem: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_8(ptr, iIndex, objWbemRefreshableItem))
    fun Item(iIndex: Int, objWbemRefreshableItem: CValuesRef<*>?): Int = memScoped { Item(iIndex, objWbemRefreshableItem?.getPointer(this)) }
    fun get_Count(iCount: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_9(ptr, iCount))
    fun get_Count(iCount: CValuesRef<*>?): Int = memScoped { get_Count(iCount?.getPointer(this)) }
    fun Add(objWbemServices: CPointer<*>?, bsInstancePath: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemRefreshableItem: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_10(ptr, objWbemServices, bsInstancePath, iFlags, objWbemNamedValueSet, objWbemRefreshableItem))
    fun Add(objWbemServices: CValuesRef<*>?, bsInstancePath: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemRefreshableItem: CValuesRef<*>?): Int = memScoped { Add(objWbemServices?.getPointer(this), bsInstancePath?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemRefreshableItem?.getPointer(this)) }
    fun AddEnum(objWbemServices: CPointer<*>?, bsClassName: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemRefreshableItem: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_11(ptr, objWbemServices, bsClassName, iFlags, objWbemNamedValueSet, objWbemRefreshableItem))
    fun AddEnum(objWbemServices: CValuesRef<*>?, bsClassName: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemRefreshableItem: CValuesRef<*>?): Int = memScoped { AddEnum(objWbemServices?.getPointer(this), bsClassName?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemRefreshableItem?.getPointer(this)) }
    fun Remove(iIndex: Int, iFlags: Int): Int = checkHresult(abiISWbemRefresher_12(ptr, iIndex, iFlags))
    fun Refresh(iFlags: Int): Int = checkHresult(abiISWbemRefresher_13(ptr, iFlags))
    fun get_AutoReconnect(bCount: CPointer<*>?): Int = checkHresult(abiISWbemRefresher_14(ptr, bCount))
    fun get_AutoReconnect(bCount: CValuesRef<*>?): Int = memScoped { get_AutoReconnect(bCount?.getPointer(this)) }
    fun put_AutoReconnect(bCount: Short): Int = checkHresult(abiISWbemRefresher_15(ptr, bCount))
    fun DeleteAll(): Int = checkHresult(abiISWbemRefresher_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14d8250eu, 0xd9c2u, 0x11d3u, 0xb38f00105a1f473auL)
    }
}

interface ISWbemRefresherImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(pUnk: COpaquePointer?): Int
    fun Item(iIndex: Int, objWbemRefreshableItem: COpaquePointer?): Int
    fun get_Count(iCount: COpaquePointer?): Int
    fun Add(objWbemServices: COpaquePointer?, bsInstancePath: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemRefreshableItem: COpaquePointer?): Int
    fun AddEnum(objWbemServices: COpaquePointer?, bsClassName: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemRefreshableItem: COpaquePointer?): Int
    fun Remove(iIndex: Int, iFlags: Int): Int
    fun Refresh(iFlags: Int): Int
    fun get_AutoReconnect(bCount: COpaquePointer?): Int
    fun put_AutoReconnect(bCount: Short): Int
    fun DeleteAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14d8250eu, 0xd9c2u, 0x11d3u, 0xb38f00105a1f473auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14d8250eu, 0xd9c2u, 0x11d3u, 0xb38f00105a1f473auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).Add(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).AddEnum(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ISWbemRefresherImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemRefresherImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).get_AutoReconnect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISWbemRefresherImpl).put_AutoReconnect(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemRefresherImpl).DeleteAll() } },
            ))
        }
    }
}

private fun abiISWbemSecurity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemSecurity_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemSecurity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISWbemSecurity_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISWbemSecurity_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemSecurity(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ImpersonationLevel(iImpersonationLevel: CPointer<*>?): Int = checkHresult(abiISWbemSecurity_7(ptr, iImpersonationLevel))
    fun get_ImpersonationLevel(iImpersonationLevel: CValuesRef<*>?): Int = memScoped { get_ImpersonationLevel(iImpersonationLevel?.getPointer(this)) }
    fun put_ImpersonationLevel(iImpersonationLevel: Int): Int = checkHresult(abiISWbemSecurity_8(ptr, iImpersonationLevel))
    fun get_AuthenticationLevel(iAuthenticationLevel: CPointer<*>?): Int = checkHresult(abiISWbemSecurity_9(ptr, iAuthenticationLevel))
    fun get_AuthenticationLevel(iAuthenticationLevel: CValuesRef<*>?): Int = memScoped { get_AuthenticationLevel(iAuthenticationLevel?.getPointer(this)) }
    fun put_AuthenticationLevel(iAuthenticationLevel: Int): Int = checkHresult(abiISWbemSecurity_10(ptr, iAuthenticationLevel))
    fun get_Privileges(objWbemPrivilegeSet: CPointer<*>?): Int = checkHresult(abiISWbemSecurity_11(ptr, objWbemPrivilegeSet))
    fun get_Privileges(objWbemPrivilegeSet: CValuesRef<*>?): Int = memScoped { get_Privileges(objWbemPrivilegeSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb54d66e6u, 0x2287u, 0x11d2u, 0x8b3300600806d9b6uL)
    }
}

interface ISWbemSecurityImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ImpersonationLevel(iImpersonationLevel: COpaquePointer?): Int
    fun put_ImpersonationLevel(iImpersonationLevel: Int): Int
    fun get_AuthenticationLevel(iAuthenticationLevel: COpaquePointer?): Int
    fun put_AuthenticationLevel(iAuthenticationLevel: Int): Int
    fun get_Privileges(objWbemPrivilegeSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb54d66e6u, 0x2287u, 0x11d2u, 0x8b3300600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb54d66e6u, 0x2287u, 0x11d2u, 0x8b3300600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).get_ImpersonationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemSecurityImpl).put_ImpersonationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).get_AuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISWbemSecurityImpl).put_AuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSecurityImpl).get_Privileges(a0) } },
            ))
        }
    }
}

private fun abiISWbemServices_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemServices_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISWbemServices_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemServices_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemServices_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5))

private fun abiISWbemServices_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Short, a6: Short, a7: CPointer<*>?, a8: CPointer<*>?, a9: Int, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7), address(a8), a9, address(a10), address(a11))

private fun abiISWbemServices_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: Short, a7: Short, a8: CPointer<*>?, a9: CPointer<*>?, a10: Int, a11: CPointer<*>?, a12: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt(), address(a8), address(a9), a10, address(a11), address(a12))

private fun abiISWbemServices_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: Short, a5: CPointer<*>?, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), a6, address(a7), address(a8))

private fun abiISWbemServices_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Short, a5: Short, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6), a7, address(a8), address(a9))

private fun abiISWbemServices_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiISWbemServices_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5))

private fun abiISWbemServices_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5))

private fun abiISWbemServices_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5), address(a6))

private fun abiISWbemServices_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISWbemServices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Get(strObjectPath: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObject: CPointer<*>?): Int = checkHresult(abiISWbemServices_7(ptr, strObjectPath, iFlags, objWbemNamedValueSet, objWbemObject))
    fun Get(strObjectPath: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObject: CValuesRef<*>?): Int = memScoped { Get(strObjectPath?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObject?.getPointer(this)) }
    fun GetAsync(objWbemSink: CPointer<*>?, strObjectPath: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_8(ptr, objWbemSink, strObjectPath, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun GetAsync(objWbemSink: CValuesRef<*>?, strObjectPath: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { GetAsync(objWbemSink?.getPointer(this), strObjectPath?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun Delete(strObjectPath: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_9(ptr, strObjectPath, iFlags, objWbemNamedValueSet))
    fun Delete(strObjectPath: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?): Int = memScoped { Delete(strObjectPath?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this)) }
    fun DeleteAsync(objWbemSink: CPointer<*>?, strObjectPath: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_10(ptr, objWbemSink, strObjectPath, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun DeleteAsync(objWbemSink: CValuesRef<*>?, strObjectPath: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { DeleteAsync(objWbemSink?.getPointer(this), strObjectPath?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun InstancesOf(strClass: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_11(ptr, strClass, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun InstancesOf(strClass: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { InstancesOf(strClass?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun InstancesOfAsync(objWbemSink: CPointer<*>?, strClass: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_12(ptr, objWbemSink, strClass, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun InstancesOfAsync(objWbemSink: CValuesRef<*>?, strClass: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { InstancesOfAsync(objWbemSink?.getPointer(this), strClass?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun SubclassesOf(strSuperclass: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_13(ptr, strSuperclass, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun SubclassesOf(strSuperclass: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { SubclassesOf(strSuperclass?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun SubclassesOfAsync(objWbemSink: CPointer<*>?, strSuperclass: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_14(ptr, objWbemSink, strSuperclass, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun SubclassesOfAsync(objWbemSink: CValuesRef<*>?, strSuperclass: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { SubclassesOfAsync(objWbemSink?.getPointer(this), strSuperclass?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun ExecQuery(strQuery: CPointer<*>?, strQueryLanguage: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_15(ptr, strQuery, strQueryLanguage, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun ExecQuery(strQuery: CValuesRef<*>?, strQueryLanguage: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { ExecQuery(strQuery?.getPointer(this), strQueryLanguage?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun ExecQueryAsync(objWbemSink: CPointer<*>?, strQuery: CPointer<*>?, strQueryLanguage: CPointer<*>?, lFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_16(ptr, objWbemSink, strQuery, strQueryLanguage, lFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ExecQueryAsync(objWbemSink: CValuesRef<*>?, strQuery: CValuesRef<*>?, strQueryLanguage: CValuesRef<*>?, lFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ExecQueryAsync(objWbemSink?.getPointer(this), strQuery?.getPointer(this), strQueryLanguage?.getPointer(this), lFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun AssociatorsOf(strObjectPath: CPointer<*>?, strAssocClass: CPointer<*>?, strResultClass: CPointer<*>?, strResultRole: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CPointer<*>?, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_17(ptr, strObjectPath, strAssocClass, strResultClass, strResultRole, strRole, bClassesOnly, bSchemaOnly, strRequiredAssocQualifier, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun AssociatorsOf(strObjectPath: CValuesRef<*>?, strAssocClass: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strResultRole: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CValuesRef<*>?, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { AssociatorsOf(strObjectPath?.getPointer(this), strAssocClass?.getPointer(this), strResultClass?.getPointer(this), strResultRole?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredAssocQualifier?.getPointer(this), strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun AssociatorsOfAsync(objWbemSink: CPointer<*>?, strObjectPath: CPointer<*>?, strAssocClass: CPointer<*>?, strResultClass: CPointer<*>?, strResultRole: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CPointer<*>?, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_18(ptr, objWbemSink, strObjectPath, strAssocClass, strResultClass, strResultRole, strRole, bClassesOnly, bSchemaOnly, strRequiredAssocQualifier, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun AssociatorsOfAsync(objWbemSink: CValuesRef<*>?, strObjectPath: CValuesRef<*>?, strAssocClass: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strResultRole: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: CValuesRef<*>?, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { AssociatorsOfAsync(objWbemSink?.getPointer(this), strObjectPath?.getPointer(this), strAssocClass?.getPointer(this), strResultClass?.getPointer(this), strResultRole?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredAssocQualifier?.getPointer(this), strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun ReferencesTo(strObjectPath: CPointer<*>?, strResultClass: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectSet: CPointer<*>?): Int = checkHresult(abiISWbemServices_19(ptr, strObjectPath, strResultClass, strRole, bClassesOnly, bSchemaOnly, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemObjectSet))
    fun ReferencesTo(strObjectPath: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectSet: CValuesRef<*>?): Int = memScoped { ReferencesTo(strObjectPath?.getPointer(this), strResultClass?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectSet?.getPointer(this)) }
    fun ReferencesToAsync(objWbemSink: CPointer<*>?, strObjectPath: CPointer<*>?, strResultClass: CPointer<*>?, strRole: CPointer<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_20(ptr, objWbemSink, strObjectPath, strResultClass, strRole, bClassesOnly, bSchemaOnly, strRequiredQualifier, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ReferencesToAsync(objWbemSink: CValuesRef<*>?, strObjectPath: CValuesRef<*>?, strResultClass: CValuesRef<*>?, strRole: CValuesRef<*>?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ReferencesToAsync(objWbemSink?.getPointer(this), strObjectPath?.getPointer(this), strResultClass?.getPointer(this), strRole?.getPointer(this), bClassesOnly, bSchemaOnly, strRequiredQualifier?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun ExecNotificationQuery(strQuery: CPointer<*>?, strQueryLanguage: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemEventSource: CPointer<*>?): Int = checkHresult(abiISWbemServices_21(ptr, strQuery, strQueryLanguage, iFlags, objWbemNamedValueSet, objWbemEventSource))
    fun ExecNotificationQuery(strQuery: CValuesRef<*>?, strQueryLanguage: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemEventSource: CValuesRef<*>?): Int = memScoped { ExecNotificationQuery(strQuery?.getPointer(this), strQueryLanguage?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemEventSource?.getPointer(this)) }
    fun ExecNotificationQueryAsync(objWbemSink: CPointer<*>?, strQuery: CPointer<*>?, strQueryLanguage: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_22(ptr, objWbemSink, strQuery, strQueryLanguage, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ExecNotificationQueryAsync(objWbemSink: CValuesRef<*>?, strQuery: CValuesRef<*>?, strQueryLanguage: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ExecNotificationQueryAsync(objWbemSink?.getPointer(this), strQuery?.getPointer(this), strQueryLanguage?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun ExecMethod(strObjectPath: CPointer<*>?, strMethodName: CPointer<*>?, objWbemInParameters: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemOutParameters: CPointer<*>?): Int = checkHresult(abiISWbemServices_23(ptr, strObjectPath, strMethodName, objWbemInParameters, iFlags, objWbemNamedValueSet, objWbemOutParameters))
    fun ExecMethod(strObjectPath: CValuesRef<*>?, strMethodName: CValuesRef<*>?, objWbemInParameters: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemOutParameters: CValuesRef<*>?): Int = memScoped { ExecMethod(strObjectPath?.getPointer(this), strMethodName?.getPointer(this), objWbemInParameters?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemOutParameters?.getPointer(this)) }
    fun ExecMethodAsync(objWbemSink: CPointer<*>?, strObjectPath: CPointer<*>?, strMethodName: CPointer<*>?, objWbemInParameters: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServices_24(ptr, objWbemSink, strObjectPath, strMethodName, objWbemInParameters, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun ExecMethodAsync(objWbemSink: CValuesRef<*>?, strObjectPath: CValuesRef<*>?, strMethodName: CValuesRef<*>?, objWbemInParameters: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { ExecMethodAsync(objWbemSink?.getPointer(this), strObjectPath?.getPointer(this), strMethodName?.getPointer(this), objWbemInParameters?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }
    fun get_Security_(objWbemSecurity: CPointer<*>?): Int = checkHresult(abiISWbemServices_25(ptr, objWbemSecurity))
    fun get_Security_(objWbemSecurity: CValuesRef<*>?): Int = memScoped { get_Security_(objWbemSecurity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415cu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)
    }
}

interface ISWbemServicesImpl : windows.win32.system.com.IDispatchImpl {
    fun Get(strObjectPath: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObject: COpaquePointer?): Int
    fun GetAsync(objWbemSink: COpaquePointer?, strObjectPath: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun Delete(strObjectPath: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?): Int
    fun DeleteAsync(objWbemSink: COpaquePointer?, strObjectPath: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun InstancesOf(strClass: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun InstancesOfAsync(objWbemSink: COpaquePointer?, strClass: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun SubclassesOf(strSuperclass: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun SubclassesOfAsync(objWbemSink: COpaquePointer?, strSuperclass: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun ExecQuery(strQuery: COpaquePointer?, strQueryLanguage: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun ExecQueryAsync(objWbemSink: COpaquePointer?, strQuery: COpaquePointer?, strQueryLanguage: COpaquePointer?, lFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun AssociatorsOf(strObjectPath: COpaquePointer?, strAssocClass: COpaquePointer?, strResultClass: COpaquePointer?, strResultRole: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: COpaquePointer?, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun AssociatorsOfAsync(objWbemSink: COpaquePointer?, strObjectPath: COpaquePointer?, strAssocClass: COpaquePointer?, strResultClass: COpaquePointer?, strResultRole: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredAssocQualifier: COpaquePointer?, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun ReferencesTo(strObjectPath: COpaquePointer?, strResultClass: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectSet: COpaquePointer?): Int
    fun ReferencesToAsync(objWbemSink: COpaquePointer?, strObjectPath: COpaquePointer?, strResultClass: COpaquePointer?, strRole: COpaquePointer?, bClassesOnly: Short, bSchemaOnly: Short, strRequiredQualifier: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun ExecNotificationQuery(strQuery: COpaquePointer?, strQueryLanguage: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemEventSource: COpaquePointer?): Int
    fun ExecNotificationQueryAsync(objWbemSink: COpaquePointer?, strQuery: COpaquePointer?, strQueryLanguage: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun ExecMethod(strObjectPath: COpaquePointer?, strMethodName: COpaquePointer?, objWbemInParameters: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemOutParameters: COpaquePointer?): Int
    fun ExecMethodAsync(objWbemSink: COpaquePointer?, strObjectPath: COpaquePointer?, strMethodName: COpaquePointer?, objWbemInParameters: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int
    fun get_Security_(objWbemSecurity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6415cu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a6415cu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).Get(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).GetAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).DeleteAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).InstancesOf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).InstancesOfAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).SubclassesOf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).SubclassesOfAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecQueryAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Short, a6: Short, a7: COpaquePointer?, a8: COpaquePointer?, a9: Int, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).AssociatorsOf(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: Short, a7: Short, a8: COpaquePointer?, a9: COpaquePointer?, a10: Int, a11: COpaquePointer?, a12: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).AssociatorsOfAsync(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ReferencesTo(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: Short, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ReferencesToAsync(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecNotificationQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecNotificationQueryAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecMethod(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).ExecMethodAsync(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemServicesImpl).get_Security_(a0) } },
            ))
        }
    }
}

private fun abiISWbemServicesEx_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISWbemServicesEx_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

open class ISWbemServicesEx(ptr: COpaquePointer) : ISWbemServices(ptr) {
    fun Put(objWbemObject: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemObjectPath: CPointer<*>?): Int = checkHresult(abiISWbemServicesEx_26(ptr, objWbemObject, iFlags, objWbemNamedValueSet, objWbemObjectPath))
    fun Put(objWbemObject: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemObjectPath: CValuesRef<*>?): Int = memScoped { Put(objWbemObject?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemObjectPath?.getPointer(this)) }
    fun PutAsync(objWbemSink: CPointer<*>?, objWbemObject: CPointer<*>?, iFlags: Int, objWbemNamedValueSet: CPointer<*>?, objWbemAsyncContext: CPointer<*>?): Int = checkHresult(abiISWbemServicesEx_27(ptr, objWbemSink, objWbemObject, iFlags, objWbemNamedValueSet, objWbemAsyncContext))
    fun PutAsync(objWbemSink: CValuesRef<*>?, objWbemObject: CValuesRef<*>?, iFlags: Int, objWbemNamedValueSet: CValuesRef<*>?, objWbemAsyncContext: CValuesRef<*>?): Int = memScoped { PutAsync(objWbemSink?.getPointer(this), objWbemObject?.getPointer(this), iFlags, objWbemNamedValueSet?.getPointer(this), objWbemAsyncContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2f68443u, 0x85dcu, 0x427eu, 0x91d8366554cc754cuL)
    }
}

interface ISWbemServicesExImpl : ISWbemServicesImpl {
    fun Put(objWbemObject: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemObjectPath: COpaquePointer?): Int
    fun PutAsync(objWbemSink: COpaquePointer?, objWbemObject: COpaquePointer?, iFlags: Int, objWbemNamedValueSet: COpaquePointer?, objWbemAsyncContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2f68443u, 0x85dcu, 0x427eu, 0x91d8366554cc754cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2f68443u, 0x85dcu, 0x427eu, 0x91d8366554cc754cuL), guidOf(0x76a6415cu, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).Get(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).GetAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).DeleteAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).InstancesOf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).InstancesOfAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).SubclassesOf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).SubclassesOfAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecQueryAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Short, a6: Short, a7: COpaquePointer?, a8: COpaquePointer?, a9: Int, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).AssociatorsOf(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: Short, a7: Short, a8: COpaquePointer?, a9: COpaquePointer?, a10: Int, a11: COpaquePointer?, a12: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).AssociatorsOfAsync(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer?, a6: Int, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ReferencesTo(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: Short, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ReferencesToAsync(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecNotificationQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecNotificationQueryAsync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecMethod(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).ExecMethodAsync(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).get_Security_(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).Put(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISWbemServicesExImpl).PutAsync(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISWbemSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISWbemSink(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Cancel(): Int = checkHresult(abiISWbemSink_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75718c9fu, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL)
    }
}

interface ISWbemSinkImpl : windows.win32.system.com.IDispatchImpl {
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75718c9fu, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75718c9fu, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSinkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemSinkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemSinkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemSinkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISWbemSinkImpl).Cancel() } },
            ))
        }
    }
}

open class ISWbemSinkEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75718ca0u, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL)
    }
}

interface ISWbemSinkEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75718ca0u, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75718ca0u, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISWbemSinkEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISWbemSinkEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISWbemSinkEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISWbemSinkEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIUnsecuredApartment_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUnsecuredApartment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateObjectStub(pObject: CPointer<*>?, ppStub: CPointer<*>?): Int = checkHresult(abiIUnsecuredApartment_3(ptr, pObject, ppStub))
    fun CreateObjectStub(pObject: CValuesRef<*>?, ppStub: CValuesRef<*>?): Int = memScoped { CreateObjectStub(pObject?.getPointer(this), ppStub?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfaba8cu, 0x1523u, 0x11d1u, 0xad7900c04fd8fdffuL)
    }
}

interface IUnsecuredApartmentImpl {
    fun CreateObjectStub(pObject: COpaquePointer?, ppStub: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfaba8cu, 0x1523u, 0x11d1u, 0xad7900c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cfaba8cu, 0x1523u, 0x11d1u, 0xad7900c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUnsecuredApartmentImpl).CreateObjectStub(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMIExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMIExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMIExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMIExtension(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_WMIObjectPath(strWMIObjectPath: CPointer<*>?): Int = checkHresult(abiIWMIExtension_7(ptr, strWMIObjectPath))
    fun get_WMIObjectPath(strWMIObjectPath: CValuesRef<*>?): Int = memScoped { get_WMIObjectPath(strWMIObjectPath?.getPointer(this)) }
    fun GetWMIObject(objWMIObject: CPointer<*>?): Int = checkHresult(abiIWMIExtension_8(ptr, objWMIObject))
    fun GetWMIObject(objWMIObject: CValuesRef<*>?): Int = memScoped { GetWMIObject(objWMIObject?.getPointer(this)) }
    fun GetWMIServices(objWMIServices: CPointer<*>?): Int = checkHresult(abiIWMIExtension_9(ptr, objWMIServices))
    fun GetWMIServices(objWMIServices: CValuesRef<*>?): Int = memScoped { GetWMIServices(objWMIServices?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadc1f06eu, 0x5c7eu, 0x11d2u, 0x8b7400104b2afb41uL)
    }
}

interface IWMIExtensionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_WMIObjectPath(strWMIObjectPath: COpaquePointer?): Int
    fun GetWMIObject(objWMIObject: COpaquePointer?): Int
    fun GetWMIServices(objWMIServices: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadc1f06eu, 0x5c7eu, 0x11d2u, 0x8b7400104b2afb41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadc1f06eu, 0x5c7eu, 0x11d2u, 0x8b7400104b2afb41uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).get_WMIObjectPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).GetWMIObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMIExtensionImpl).GetWMIServices(a0) } },
            ))
        }
    }
}

private fun abiIWbemAddressResolution_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWbemAddressResolution(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Resolve(wszNamespacePath: CPointer<*>?, wszAddressType: CPointer<*>?, pdwAddressLength: CPointer<*>?, pabBinaryAddress: CPointer<*>?): Int = checkHresult(abiIWbemAddressResolution_3(ptr, wszNamespacePath, wszAddressType, pdwAddressLength, pabBinaryAddress))
    fun Resolve(wszNamespacePath: CValuesRef<*>?, wszAddressType: CValuesRef<*>?, pdwAddressLength: CValuesRef<*>?, pabBinaryAddress: CValuesRef<*>?): Int = memScoped { Resolve(wszNamespacePath?.getPointer(this), wszAddressType?.getPointer(this), pdwAddressLength?.getPointer(this), pabBinaryAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7ce2e12u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)
    }
}

interface IWbemAddressResolutionImpl {
    fun Resolve(wszNamespacePath: COpaquePointer?, wszAddressType: COpaquePointer?, pdwAddressLength: COpaquePointer?, pabBinaryAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7ce2e12u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7ce2e12u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemAddressResolutionImpl).Resolve(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemBackupRestore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWbemBackupRestore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWbemBackupRestore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Backup(strBackupToFile: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIWbemBackupRestore_3(ptr, strBackupToFile, lFlags))
    fun Backup(strBackupToFile: CValuesRef<*>?, lFlags: Int): Int = memScoped { Backup(strBackupToFile?.getPointer(this), lFlags) }
    fun Restore(strRestoreFromFile: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIWbemBackupRestore_4(ptr, strRestoreFromFile, lFlags))
    fun Restore(strRestoreFromFile: CValuesRef<*>?, lFlags: Int): Int = memScoped { Restore(strRestoreFromFile?.getPointer(this), lFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc49e32c7u, 0xbc8bu, 0x11d2u, 0x85d400105a1f8304uL)
    }
}

interface IWbemBackupRestoreImpl {
    fun Backup(strBackupToFile: COpaquePointer?, lFlags: Int): Int
    fun Restore(strRestoreFromFile: COpaquePointer?, lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc49e32c7u, 0xbc8bu, 0x11d2u, 0x85d400105a1f8304uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc49e32c7u, 0xbc8bu, 0x11d2u, 0x85d400105a1f8304uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemBackupRestoreImpl).Backup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemBackupRestoreImpl).Restore(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemBackupRestoreEx_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemBackupRestoreEx_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWbemBackupRestoreEx(ptr: COpaquePointer) : IWbemBackupRestore(ptr) {
    fun Pause(): Int = checkHresult(abiIWbemBackupRestoreEx_5(ptr))
    fun Resume(): Int = checkHresult(abiIWbemBackupRestoreEx_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa359dec5u, 0xe813u, 0x4834u, 0x8a2aba7f1d777d76uL)
    }
}

interface IWbemBackupRestoreExImpl : IWbemBackupRestoreImpl {
    fun Pause(): Int
    fun Resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa359dec5u, 0xe813u, 0x4834u, 0x8a2aba7f1d777d76uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa359dec5u, 0xe813u, 0x4834u, 0x8a2aba7f1d777d76uL), guidOf(0xc49e32c7u, 0xbc8bu, 0x11d2u, 0x85d400105a1f8304uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemBackupRestoreExImpl).Backup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemBackupRestoreExImpl).Restore(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemBackupRestoreExImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemBackupRestoreExImpl).Resume() } },
            ))
        }
    }
}

private fun abiIWbemCallResult_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemCallResult_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemCallResult_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemCallResult_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWbemCallResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetResultObject(lTimeout: Int, ppResultObject: CPointer<*>?): Int = checkHresult(abiIWbemCallResult_3(ptr, lTimeout, ppResultObject))
    fun GetResultObject(lTimeout: Int, ppResultObject: CValuesRef<*>?): Int = memScoped { GetResultObject(lTimeout, ppResultObject?.getPointer(this)) }
    fun GetResultString(lTimeout: Int, pstrResultString: CPointer<*>?): Int = checkHresult(abiIWbemCallResult_4(ptr, lTimeout, pstrResultString))
    fun GetResultString(lTimeout: Int, pstrResultString: CValuesRef<*>?): Int = memScoped { GetResultString(lTimeout, pstrResultString?.getPointer(this)) }
    fun GetResultServices(lTimeout: Int, ppServices: CPointer<*>?): Int = checkHresult(abiIWbemCallResult_5(ptr, lTimeout, ppServices))
    fun GetResultServices(lTimeout: Int, ppServices: CValuesRef<*>?): Int = memScoped { GetResultServices(lTimeout, ppServices?.getPointer(this)) }
    fun GetCallStatus(lTimeout: Int, plStatus: CPointer<*>?): Int = checkHresult(abiIWbemCallResult_6(ptr, lTimeout, plStatus))
    fun GetCallStatus(lTimeout: Int, plStatus: CValuesRef<*>?): Int = memScoped { GetCallStatus(lTimeout, plStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44aca675u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)
    }
}

interface IWbemCallResultImpl {
    fun GetResultObject(lTimeout: Int, ppResultObject: COpaquePointer?): Int
    fun GetResultString(lTimeout: Int, pstrResultString: COpaquePointer?): Int
    fun GetResultServices(lTimeout: Int, ppServices: COpaquePointer?): Int
    fun GetCallStatus(lTimeout: Int, plStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44aca675u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44aca675u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemCallResultImpl).GetResultObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemCallResultImpl).GetResultString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemCallResultImpl).GetResultServices(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemCallResultImpl).GetCallStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemClassObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemClassObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWbemClassObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiIWbemClassObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemClassObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemClassObject_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemClassObject_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIWbemClassObject_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemClassObject_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemClassObject_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemClassObject_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemClassObject_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemClassObject_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemClassObject_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemClassObject_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemClassObject_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemClassObject_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemClassObject_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemClassObject_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemClassObject_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemClassObject_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWbemClassObject_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemClassObject_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemClassObject_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWbemClassObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetQualifierSet(ppQualSet: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_3(ptr, ppQualSet))
    fun GetQualifierSet(ppQualSet: CValuesRef<*>?): Int = memScoped { GetQualifierSet(ppQualSet?.getPointer(this)) }
    fun Get(wszName: CPointer<*>?, lFlags: Int, pVal: CPointer<*>?, pType: CPointer<*>?, plFlavor: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_4(ptr, wszName, lFlags, pVal, pType, plFlavor))
    fun Get(wszName: CValuesRef<*>?, lFlags: Int, pVal: CValuesRef<*>?, pType: CValuesRef<*>?, plFlavor: CValuesRef<*>?): Int = memScoped { Get(wszName?.getPointer(this), lFlags, pVal?.getPointer(this), pType?.getPointer(this), plFlavor?.getPointer(this)) }
    fun Put(wszName: CPointer<*>?, lFlags: Int, pVal: CPointer<*>?, Type: Int): Int = checkHresult(abiIWbemClassObject_5(ptr, wszName, lFlags, pVal, Type))
    fun Put(wszName: CValuesRef<*>?, lFlags: Int, pVal: CValuesRef<*>?, Type: Int): Int = memScoped { Put(wszName?.getPointer(this), lFlags, pVal?.getPointer(this), Type) }
    fun Delete(wszName: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_6(ptr, wszName))
    fun Delete(wszName: CValuesRef<*>?): Int = memScoped { Delete(wszName?.getPointer(this)) }
    fun GetNames(wszQualifierName: CPointer<*>?, lFlags: Int, pQualifierVal: CPointer<*>?, pNames: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_7(ptr, wszQualifierName, lFlags, pQualifierVal, pNames))
    fun GetNames(wszQualifierName: CValuesRef<*>?, lFlags: Int, pQualifierVal: CValuesRef<*>?, pNames: CValuesRef<*>?): Int = memScoped { GetNames(wszQualifierName?.getPointer(this), lFlags, pQualifierVal?.getPointer(this), pNames?.getPointer(this)) }
    fun BeginEnumeration(lEnumFlags: Int): Int = checkHresult(abiIWbemClassObject_8(ptr, lEnumFlags))
    fun Next(lFlags: Int, strName: CPointer<*>?, pVal: CPointer<*>?, pType: CPointer<*>?, plFlavor: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_9(ptr, lFlags, strName, pVal, pType, plFlavor))
    fun Next(lFlags: Int, strName: CValuesRef<*>?, pVal: CValuesRef<*>?, pType: CValuesRef<*>?, plFlavor: CValuesRef<*>?): Int = memScoped { Next(lFlags, strName?.getPointer(this), pVal?.getPointer(this), pType?.getPointer(this), plFlavor?.getPointer(this)) }
    fun EndEnumeration(): Int = checkHresult(abiIWbemClassObject_10(ptr))
    fun GetPropertyQualifierSet(wszProperty: CPointer<*>?, ppQualSet: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_11(ptr, wszProperty, ppQualSet))
    fun GetPropertyQualifierSet(wszProperty: CValuesRef<*>?, ppQualSet: CValuesRef<*>?): Int = memScoped { GetPropertyQualifierSet(wszProperty?.getPointer(this), ppQualSet?.getPointer(this)) }
    fun Clone(ppCopy: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_12(ptr, ppCopy))
    fun Clone(ppCopy: CValuesRef<*>?): Int = memScoped { Clone(ppCopy?.getPointer(this)) }
    fun GetObjectText(lFlags: Int, pstrObjectText: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_13(ptr, lFlags, pstrObjectText))
    fun GetObjectText(lFlags: Int, pstrObjectText: CValuesRef<*>?): Int = memScoped { GetObjectText(lFlags, pstrObjectText?.getPointer(this)) }
    fun SpawnDerivedClass(lFlags: Int, ppNewClass: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_14(ptr, lFlags, ppNewClass))
    fun SpawnDerivedClass(lFlags: Int, ppNewClass: CValuesRef<*>?): Int = memScoped { SpawnDerivedClass(lFlags, ppNewClass?.getPointer(this)) }
    fun SpawnInstance(lFlags: Int, ppNewInstance: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_15(ptr, lFlags, ppNewInstance))
    fun SpawnInstance(lFlags: Int, ppNewInstance: CValuesRef<*>?): Int = memScoped { SpawnInstance(lFlags, ppNewInstance?.getPointer(this)) }
    fun CompareTo(lFlags: Int, pCompareTo: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_16(ptr, lFlags, pCompareTo))
    fun CompareTo(lFlags: Int, pCompareTo: CValuesRef<*>?): Int = memScoped { CompareTo(lFlags, pCompareTo?.getPointer(this)) }
    fun GetPropertyOrigin(wszName: CPointer<*>?, pstrClassName: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_17(ptr, wszName, pstrClassName))
    fun GetPropertyOrigin(wszName: CValuesRef<*>?, pstrClassName: CValuesRef<*>?): Int = memScoped { GetPropertyOrigin(wszName?.getPointer(this), pstrClassName?.getPointer(this)) }
    fun InheritsFrom(strAncestor: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_18(ptr, strAncestor))
    fun InheritsFrom(strAncestor: CValuesRef<*>?): Int = memScoped { InheritsFrom(strAncestor?.getPointer(this)) }
    fun GetMethod(wszName: CPointer<*>?, lFlags: Int, ppInSignature: CPointer<*>?, ppOutSignature: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_19(ptr, wszName, lFlags, ppInSignature, ppOutSignature))
    fun GetMethod(wszName: CValuesRef<*>?, lFlags: Int, ppInSignature: CValuesRef<*>?, ppOutSignature: CValuesRef<*>?): Int = memScoped { GetMethod(wszName?.getPointer(this), lFlags, ppInSignature?.getPointer(this), ppOutSignature?.getPointer(this)) }
    fun PutMethod(wszName: CPointer<*>?, lFlags: Int, pInSignature: CPointer<*>?, pOutSignature: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_20(ptr, wszName, lFlags, pInSignature, pOutSignature))
    fun PutMethod(wszName: CValuesRef<*>?, lFlags: Int, pInSignature: CValuesRef<*>?, pOutSignature: CValuesRef<*>?): Int = memScoped { PutMethod(wszName?.getPointer(this), lFlags, pInSignature?.getPointer(this), pOutSignature?.getPointer(this)) }
    fun DeleteMethod(wszName: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_21(ptr, wszName))
    fun DeleteMethod(wszName: CValuesRef<*>?): Int = memScoped { DeleteMethod(wszName?.getPointer(this)) }
    fun BeginMethodEnumeration(lEnumFlags: Int): Int = checkHresult(abiIWbemClassObject_22(ptr, lEnumFlags))
    fun NextMethod(lFlags: Int, pstrName: CPointer<*>?, ppInSignature: CPointer<*>?, ppOutSignature: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_23(ptr, lFlags, pstrName, ppInSignature, ppOutSignature))
    fun NextMethod(lFlags: Int, pstrName: CValuesRef<*>?, ppInSignature: CValuesRef<*>?, ppOutSignature: CValuesRef<*>?): Int = memScoped { NextMethod(lFlags, pstrName?.getPointer(this), ppInSignature?.getPointer(this), ppOutSignature?.getPointer(this)) }
    fun EndMethodEnumeration(): Int = checkHresult(abiIWbemClassObject_24(ptr))
    fun GetMethodQualifierSet(wszMethod: CPointer<*>?, ppQualSet: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_25(ptr, wszMethod, ppQualSet))
    fun GetMethodQualifierSet(wszMethod: CValuesRef<*>?, ppQualSet: CValuesRef<*>?): Int = memScoped { GetMethodQualifierSet(wszMethod?.getPointer(this), ppQualSet?.getPointer(this)) }
    fun GetMethodOrigin(wszMethodName: CPointer<*>?, pstrClassName: CPointer<*>?): Int = checkHresult(abiIWbemClassObject_26(ptr, wszMethodName, pstrClassName))
    fun GetMethodOrigin(wszMethodName: CValuesRef<*>?, pstrClassName: CValuesRef<*>?): Int = memScoped { GetMethodOrigin(wszMethodName?.getPointer(this), pstrClassName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a681u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)
    }
}

interface IWbemClassObjectImpl {
    fun GetQualifierSet(ppQualSet: COpaquePointer?): Int
    fun Get(wszName: COpaquePointer?, lFlags: Int, pVal: COpaquePointer?, pType: COpaquePointer?, plFlavor: COpaquePointer?): Int
    fun Put(wszName: COpaquePointer?, lFlags: Int, pVal: COpaquePointer?, Type: Int): Int
    fun Delete(wszName: COpaquePointer?): Int
    fun GetNames(wszQualifierName: COpaquePointer?, lFlags: Int, pQualifierVal: COpaquePointer?, pNames: COpaquePointer?): Int
    fun BeginEnumeration(lEnumFlags: Int): Int
    fun Next(lFlags: Int, strName: COpaquePointer?, pVal: COpaquePointer?, pType: COpaquePointer?, plFlavor: COpaquePointer?): Int
    fun EndEnumeration(): Int
    fun GetPropertyQualifierSet(wszProperty: COpaquePointer?, ppQualSet: COpaquePointer?): Int
    fun Clone(ppCopy: COpaquePointer?): Int
    fun GetObjectText(lFlags: Int, pstrObjectText: COpaquePointer?): Int
    fun SpawnDerivedClass(lFlags: Int, ppNewClass: COpaquePointer?): Int
    fun SpawnInstance(lFlags: Int, ppNewInstance: COpaquePointer?): Int
    fun CompareTo(lFlags: Int, pCompareTo: COpaquePointer?): Int
    fun GetPropertyOrigin(wszName: COpaquePointer?, pstrClassName: COpaquePointer?): Int
    fun InheritsFrom(strAncestor: COpaquePointer?): Int
    fun GetMethod(wszName: COpaquePointer?, lFlags: Int, ppInSignature: COpaquePointer?, ppOutSignature: COpaquePointer?): Int
    fun PutMethod(wszName: COpaquePointer?, lFlags: Int, pInSignature: COpaquePointer?, pOutSignature: COpaquePointer?): Int
    fun DeleteMethod(wszName: COpaquePointer?): Int
    fun BeginMethodEnumeration(lEnumFlags: Int): Int
    fun NextMethod(lFlags: Int, pstrName: COpaquePointer?, ppInSignature: COpaquePointer?, ppOutSignature: COpaquePointer?): Int
    fun EndMethodEnumeration(): Int
    fun GetMethodQualifierSet(wszMethod: COpaquePointer?, ppQualSet: COpaquePointer?): Int
    fun GetMethodOrigin(wszMethodName: COpaquePointer?, pstrClassName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a681u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc12a681u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetQualifierSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).Get(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IWbemClassObjectImpl).Put(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetNames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemClassObjectImpl).BeginEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).Next(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).EndEnumeration() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetPropertyQualifierSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetObjectText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).SpawnDerivedClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).SpawnInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).CompareTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetPropertyOrigin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).InheritsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).PutMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).DeleteMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemClassObjectImpl).BeginMethodEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).NextMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).EndMethodEnumeration() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetMethodQualifierSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemClassObjectImpl).GetMethodOrigin(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemClientConnectionTransport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), a7, address(a8), address(a9), address(a10), address(a11))

private fun abiIWbemClientConnectionTransport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), a7, address(a8), address(a9), address(a10))

private fun abiIWbemClientConnectionTransport_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWbemClientConnectionTransport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(strAddressType: CPointer<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CPointer<*>?, strObject: CPointer<*>?, strUser: CPointer<*>?, strPassword: CPointer<*>?, strLocale: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, riid: CPointer<*>?, pInterface: CPointer<*>?, pCallRes: CPointer<*>?): Int = checkHresult(abiIWbemClientConnectionTransport_3(ptr, strAddressType, dwBinaryAddressLength, abBinaryAddress, strObject, strUser, strPassword, strLocale, lFlags, pCtx, riid, pInterface, pCallRes))
    fun Open(strAddressType: CValuesRef<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CValuesRef<*>?, strObject: CValuesRef<*>?, strUser: CValuesRef<*>?, strPassword: CValuesRef<*>?, strLocale: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, riid: CValuesRef<*>?, pInterface: CValuesRef<*>?, pCallRes: CValuesRef<*>?): Int = memScoped { Open(strAddressType?.getPointer(this), dwBinaryAddressLength, abBinaryAddress?.getPointer(this), strObject?.getPointer(this), strUser?.getPointer(this), strPassword?.getPointer(this), strLocale?.getPointer(this), lFlags, pCtx?.getPointer(this), riid?.getPointer(this), pInterface?.getPointer(this), pCallRes?.getPointer(this)) }
    fun OpenAsync(strAddressType: CPointer<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CPointer<*>?, strObject: CPointer<*>?, strUser: CPointer<*>?, strPassword: CPointer<*>?, strLocale: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, riid: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemClientConnectionTransport_4(ptr, strAddressType, dwBinaryAddressLength, abBinaryAddress, strObject, strUser, strPassword, strLocale, lFlags, pCtx, riid, pResponseHandler))
    fun OpenAsync(strAddressType: CValuesRef<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CValuesRef<*>?, strObject: CValuesRef<*>?, strUser: CValuesRef<*>?, strPassword: CValuesRef<*>?, strLocale: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, riid: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { OpenAsync(strAddressType?.getPointer(this), dwBinaryAddressLength, abBinaryAddress?.getPointer(this), strObject?.getPointer(this), strUser?.getPointer(this), strPassword?.getPointer(this), strLocale?.getPointer(this), lFlags, pCtx?.getPointer(this), riid?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun Cancel(lFlags: Int, pHandler: CPointer<*>?): Int = checkHresult(abiIWbemClientConnectionTransport_5(ptr, lFlags, pHandler))
    fun Cancel(lFlags: Int, pHandler: CValuesRef<*>?): Int = memScoped { Cancel(lFlags, pHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa889c72au, 0xfcc1u, 0x4a9eu, 0xaf61ed071333fb5buL)
    }
}

interface IWbemClientConnectionTransportImpl {
    fun Open(strAddressType: COpaquePointer?, dwBinaryAddressLength: UInt, abBinaryAddress: COpaquePointer?, strObject: COpaquePointer?, strUser: COpaquePointer?, strPassword: COpaquePointer?, strLocale: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, riid: COpaquePointer?, pInterface: COpaquePointer?, pCallRes: COpaquePointer?): Int
    fun OpenAsync(strAddressType: COpaquePointer?, dwBinaryAddressLength: UInt, abBinaryAddress: COpaquePointer?, strObject: COpaquePointer?, strUser: COpaquePointer?, strPassword: COpaquePointer?, strLocale: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, riid: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun Cancel(lFlags: Int, pHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa889c72au, 0xfcc1u, 0x4a9eu, 0xaf61ed071333fb5buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa889c72au, 0xfcc1u, 0x4a9eu, 0xaf61ed071333fb5buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IWbemClientConnectionTransportImpl).Open(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IWbemClientConnectionTransportImpl).OpenAsync(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemClientConnectionTransportImpl).Cancel(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemClientTransport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), a7, address(a8), address(a9), address(a10))

open class IWbemClientTransport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectServer(strAddressType: CPointer<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CPointer<*>?, strNetworkResource: CPointer<*>?, strUser: CPointer<*>?, strPassword: CPointer<*>?, strLocale: CPointer<*>?, lSecurityFlags: Int, strAuthority: CPointer<*>?, pCtx: CPointer<*>?, ppNamespace: CPointer<*>?): Int = checkHresult(abiIWbemClientTransport_3(ptr, strAddressType, dwBinaryAddressLength, abBinaryAddress, strNetworkResource, strUser, strPassword, strLocale, lSecurityFlags, strAuthority, pCtx, ppNamespace))
    fun ConnectServer(strAddressType: CValuesRef<*>?, dwBinaryAddressLength: UInt, abBinaryAddress: CValuesRef<*>?, strNetworkResource: CValuesRef<*>?, strUser: CValuesRef<*>?, strPassword: CValuesRef<*>?, strLocale: CValuesRef<*>?, lSecurityFlags: Int, strAuthority: CValuesRef<*>?, pCtx: CValuesRef<*>?, ppNamespace: CValuesRef<*>?): Int = memScoped { ConnectServer(strAddressType?.getPointer(this), dwBinaryAddressLength, abBinaryAddress?.getPointer(this), strNetworkResource?.getPointer(this), strUser?.getPointer(this), strPassword?.getPointer(this), strLocale?.getPointer(this), lSecurityFlags, strAuthority?.getPointer(this), pCtx?.getPointer(this), ppNamespace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7ce2e11u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)
    }
}

interface IWbemClientTransportImpl {
    fun ConnectServer(strAddressType: COpaquePointer?, dwBinaryAddressLength: UInt, abBinaryAddress: COpaquePointer?, strNetworkResource: COpaquePointer?, strUser: COpaquePointer?, strPassword: COpaquePointer?, strLocale: COpaquePointer?, lSecurityFlags: Int, strAuthority: COpaquePointer?, pCtx: COpaquePointer?, ppNamespace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7ce2e11u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7ce2e11u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IWbemClientTransportImpl).ConnectServer(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIWbemConfigureRefresher_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiIWbemConfigureRefresher_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiIWbemConfigureRefresher_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWbemConfigureRefresher_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIWbemConfigureRefresher_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

open class IWbemConfigureRefresher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddObjectByPath(pNamespace: CPointer<*>?, wszPath: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?, ppRefreshable: CPointer<*>?, plId: CPointer<*>?): Int = checkHresult(abiIWbemConfigureRefresher_3(ptr, pNamespace, wszPath, lFlags, pContext, ppRefreshable, plId))
    fun AddObjectByPath(pNamespace: CValuesRef<*>?, wszPath: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?, ppRefreshable: CValuesRef<*>?, plId: CValuesRef<*>?): Int = memScoped { AddObjectByPath(pNamespace?.getPointer(this), wszPath?.getPointer(this), lFlags, pContext?.getPointer(this), ppRefreshable?.getPointer(this), plId?.getPointer(this)) }
    fun AddObjectByTemplate(pNamespace: CPointer<*>?, pTemplate: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?, ppRefreshable: CPointer<*>?, plId: CPointer<*>?): Int = checkHresult(abiIWbemConfigureRefresher_4(ptr, pNamespace, pTemplate, lFlags, pContext, ppRefreshable, plId))
    fun AddObjectByTemplate(pNamespace: CValuesRef<*>?, pTemplate: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?, ppRefreshable: CValuesRef<*>?, plId: CValuesRef<*>?): Int = memScoped { AddObjectByTemplate(pNamespace?.getPointer(this), pTemplate?.getPointer(this), lFlags, pContext?.getPointer(this), ppRefreshable?.getPointer(this), plId?.getPointer(this)) }
    fun AddRefresher(pRefresher: CPointer<*>?, lFlags: Int, plId: CPointer<*>?): Int = checkHresult(abiIWbemConfigureRefresher_5(ptr, pRefresher, lFlags, plId))
    fun AddRefresher(pRefresher: CValuesRef<*>?, lFlags: Int, plId: CValuesRef<*>?): Int = memScoped { AddRefresher(pRefresher?.getPointer(this), lFlags, plId?.getPointer(this)) }
    fun Remove(lId: Int, lFlags: Int): Int = checkHresult(abiIWbemConfigureRefresher_6(ptr, lId, lFlags))
    fun AddEnum(pNamespace: CPointer<*>?, wszClassName: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?, ppEnum: CPointer<*>?, plId: CPointer<*>?): Int = checkHresult(abiIWbemConfigureRefresher_7(ptr, pNamespace, wszClassName, lFlags, pContext, ppEnum, plId))
    fun AddEnum(pNamespace: CValuesRef<*>?, wszClassName: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?, ppEnum: CValuesRef<*>?, plId: CValuesRef<*>?): Int = memScoped { AddEnum(pNamespace?.getPointer(this), wszClassName?.getPointer(this), lFlags, pContext?.getPointer(this), ppEnum?.getPointer(this), plId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c92u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)
    }
}

interface IWbemConfigureRefresherImpl {
    fun AddObjectByPath(pNamespace: COpaquePointer?, wszPath: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?, ppRefreshable: COpaquePointer?, plId: COpaquePointer?): Int
    fun AddObjectByTemplate(pNamespace: COpaquePointer?, pTemplate: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?, ppRefreshable: COpaquePointer?, plId: COpaquePointer?): Int
    fun AddRefresher(pRefresher: COpaquePointer?, lFlags: Int, plId: COpaquePointer?): Int
    fun Remove(lId: Int, lFlags: Int): Int
    fun AddEnum(pNamespace: COpaquePointer?, wszClassName: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?, ppEnum: COpaquePointer?, plId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c92u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49353c92u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemConfigureRefresherImpl).AddObjectByPath(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemConfigureRefresherImpl).AddObjectByTemplate(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemConfigureRefresherImpl).AddRefresher(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWbemConfigureRefresherImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemConfigureRefresherImpl).AddEnum(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWbemConnectorLogin_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

open class IWbemConnectorLogin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectorLogin(wszNetworkResource: CPointer<*>?, wszPreferredLocale: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, riid: CPointer<*>?, pInterface: CPointer<*>?): Int = checkHresult(abiIWbemConnectorLogin_3(ptr, wszNetworkResource, wszPreferredLocale, lFlags, pCtx, riid, pInterface))
    fun ConnectorLogin(wszNetworkResource: CValuesRef<*>?, wszPreferredLocale: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, riid: CValuesRef<*>?, pInterface: CValuesRef<*>?): Int = memScoped { ConnectorLogin(wszNetworkResource?.getPointer(this), wszPreferredLocale?.getPointer(this), lFlags, pCtx?.getPointer(this), riid?.getPointer(this), pInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ec9cb1u, 0xb135u, 0x4f10u, 0x8b1bc7188bb0d186uL)
    }
}

interface IWbemConnectorLoginImpl {
    fun ConnectorLogin(wszNetworkResource: COpaquePointer?, wszPreferredLocale: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, riid: COpaquePointer?, pInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ec9cb1u, 0xb135u, 0x4f10u, 0x8b1bc7188bb0d186uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8ec9cb1u, 0xb135u, 0x4f10u, 0x8b1bc7188bb0d186uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemConnectorLoginImpl).ConnectorLogin(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWbemConstructClassObject_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemConstructClassObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWbemConstructClassObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWbemConstructClassObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWbemConstructClassObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInheritanceChain(lNumAntecedents: Int, awszAntecedents: CPointer<*>?): Int = checkHresult(abiIWbemConstructClassObject_3(ptr, lNumAntecedents, awszAntecedents))
    fun SetInheritanceChain(lNumAntecedents: Int, awszAntecedents: CValuesRef<*>?): Int = memScoped { SetInheritanceChain(lNumAntecedents, awszAntecedents?.getPointer(this)) }
    fun SetPropertyOrigin(wszPropertyName: CPointer<*>?, lOriginIndex: Int): Int = checkHresult(abiIWbemConstructClassObject_4(ptr, wszPropertyName, lOriginIndex))
    fun SetPropertyOrigin(wszPropertyName: CValuesRef<*>?, lOriginIndex: Int): Int = memScoped { SetPropertyOrigin(wszPropertyName?.getPointer(this), lOriginIndex) }
    fun SetMethodOrigin(wszMethodName: CPointer<*>?, lOriginIndex: Int): Int = checkHresult(abiIWbemConstructClassObject_5(ptr, wszMethodName, lOriginIndex))
    fun SetMethodOrigin(wszMethodName: CValuesRef<*>?, lOriginIndex: Int): Int = memScoped { SetMethodOrigin(wszMethodName?.getPointer(this), lOriginIndex) }
    fun SetServerNamespace(wszServer: CPointer<*>?, wszNamespace: CPointer<*>?): Int = checkHresult(abiIWbemConstructClassObject_6(ptr, wszServer, wszNamespace))
    fun SetServerNamespace(wszServer: CValuesRef<*>?, wszNamespace: CValuesRef<*>?): Int = memScoped { SetServerNamespace(wszServer?.getPointer(this), wszNamespace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ef76194u, 0x70d5u, 0x11d1u, 0xad9000c04fd8fdffuL)
    }
}

interface IWbemConstructClassObjectImpl {
    fun SetInheritanceChain(lNumAntecedents: Int, awszAntecedents: COpaquePointer?): Int
    fun SetPropertyOrigin(wszPropertyName: COpaquePointer?, lOriginIndex: Int): Int
    fun SetMethodOrigin(wszMethodName: COpaquePointer?, lOriginIndex: Int): Int
    fun SetServerNamespace(wszServer: COpaquePointer?, wszNamespace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ef76194u, 0x70d5u, 0x11d1u, 0xad9000c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ef76194u, 0x70d5u, 0x11d1u, 0xad9000c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemConstructClassObjectImpl).SetInheritanceChain(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemConstructClassObjectImpl).SetPropertyOrigin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemConstructClassObjectImpl).SetMethodOrigin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemConstructClassObjectImpl).SetServerNamespace(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemContext_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemContext_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemContext_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWbemContext_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemContext_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWbemContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWbemContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWbemContext_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWbemContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppNewCopy: CPointer<*>?): Int = checkHresult(abiIWbemContext_3(ptr, ppNewCopy))
    fun Clone(ppNewCopy: CValuesRef<*>?): Int = memScoped { Clone(ppNewCopy?.getPointer(this)) }
    fun GetNames(lFlags: Int, pNames: CPointer<*>?): Int = checkHresult(abiIWbemContext_4(ptr, lFlags, pNames))
    fun GetNames(lFlags: Int, pNames: CValuesRef<*>?): Int = memScoped { GetNames(lFlags, pNames?.getPointer(this)) }
    fun BeginEnumeration(lFlags: Int): Int = checkHresult(abiIWbemContext_5(ptr, lFlags))
    fun Next(lFlags: Int, pstrName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIWbemContext_6(ptr, lFlags, pstrName, pValue))
    fun Next(lFlags: Int, pstrName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { Next(lFlags, pstrName?.getPointer(this), pValue?.getPointer(this)) }
    fun EndEnumeration(): Int = checkHresult(abiIWbemContext_7(ptr))
    fun SetValue(wszName: CPointer<*>?, lFlags: Int, pValue: CPointer<*>?): Int = checkHresult(abiIWbemContext_8(ptr, wszName, lFlags, pValue))
    fun SetValue(wszName: CValuesRef<*>?, lFlags: Int, pValue: CValuesRef<*>?): Int = memScoped { SetValue(wszName?.getPointer(this), lFlags, pValue?.getPointer(this)) }
    fun GetValue(wszName: CPointer<*>?, lFlags: Int, pValue: CPointer<*>?): Int = checkHresult(abiIWbemContext_9(ptr, wszName, lFlags, pValue))
    fun GetValue(wszName: CValuesRef<*>?, lFlags: Int, pValue: CValuesRef<*>?): Int = memScoped { GetValue(wszName?.getPointer(this), lFlags, pValue?.getPointer(this)) }
    fun DeleteValue(wszName: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIWbemContext_10(ptr, wszName, lFlags))
    fun DeleteValue(wszName: CValuesRef<*>?, lFlags: Int): Int = memScoped { DeleteValue(wszName?.getPointer(this), lFlags) }
    fun DeleteAll(): Int = checkHresult(abiIWbemContext_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44aca674u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)
    }
}

interface IWbemContextImpl {
    fun Clone(ppNewCopy: COpaquePointer?): Int
    fun GetNames(lFlags: Int, pNames: COpaquePointer?): Int
    fun BeginEnumeration(lFlags: Int): Int
    fun Next(lFlags: Int, pstrName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun EndEnumeration(): Int
    fun SetValue(wszName: COpaquePointer?, lFlags: Int, pValue: COpaquePointer?): Int
    fun GetValue(wszName: COpaquePointer?, lFlags: Int, pValue: COpaquePointer?): Int
    fun DeleteValue(wszName: COpaquePointer?, lFlags: Int): Int
    fun DeleteAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44aca674u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44aca674u, 0xe8fcu, 0x11d0u, 0xa07c00c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).GetNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemContextImpl).BeginEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).EndEnumeration() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).SetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).GetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemContextImpl).DeleteValue(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemContextImpl).DeleteAll() } },
            ))
        }
    }
}

private fun abiIWbemDecoupledBasicEventProvider_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWbemDecoupledBasicEventProvider_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IWbemDecoupledBasicEventProvider(ptr: COpaquePointer) : IWbemDecoupledRegistrar(ptr) {
    fun GetSink(a_Flags: Int, a_Context: CPointer<*>?, a_Sink: CPointer<*>?): Int = checkHresult(abiIWbemDecoupledBasicEventProvider_5(ptr, a_Flags, a_Context, a_Sink))
    fun GetSink(a_Flags: Int, a_Context: CValuesRef<*>?, a_Sink: CValuesRef<*>?): Int = memScoped { GetSink(a_Flags, a_Context?.getPointer(this), a_Sink?.getPointer(this)) }
    fun GetService(a_Flags: Int, a_Context: CPointer<*>?, a_Service: CPointer<*>?): Int = checkHresult(abiIWbemDecoupledBasicEventProvider_6(ptr, a_Flags, a_Context, a_Service))
    fun GetService(a_Flags: Int, a_Context: CValuesRef<*>?, a_Service: CValuesRef<*>?): Int = memScoped { GetService(a_Flags, a_Context?.getPointer(this), a_Service?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86336d20u, 0xca11u, 0x4786u, 0x9ef1bc8a946b42fcuL)
    }
}

interface IWbemDecoupledBasicEventProviderImpl : IWbemDecoupledRegistrarImpl {
    fun GetSink(a_Flags: Int, a_Context: COpaquePointer?, a_Sink: COpaquePointer?): Int
    fun GetService(a_Flags: Int, a_Context: COpaquePointer?, a_Service: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86336d20u, 0xca11u, 0x4786u, 0x9ef1bc8a946b42fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86336d20u, 0xca11u, 0x4786u, 0x9ef1bc8a946b42fcuL), guidOf(0x1005cbcfu, 0xe64fu, 0x4646u, 0xbcd33a089d8a84b4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledBasicEventProviderImpl).Register(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledBasicEventProviderImpl).UnRegister() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledBasicEventProviderImpl).GetSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledBasicEventProviderImpl).GetService(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWbemDecoupledRegistrar_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWbemDecoupledRegistrar_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWbemDecoupledRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Register(a_Flags: Int, a_Context: CPointer<*>?, a_User: CPointer<*>?, a_Locale: CPointer<*>?, a_Scope: CPointer<*>?, a_Registration: CPointer<*>?, pIUnknown: CPointer<*>?): Int = checkHresult(abiIWbemDecoupledRegistrar_3(ptr, a_Flags, a_Context, a_User, a_Locale, a_Scope, a_Registration, pIUnknown))
    fun Register(a_Flags: Int, a_Context: CValuesRef<*>?, a_User: CValuesRef<*>?, a_Locale: CValuesRef<*>?, a_Scope: CValuesRef<*>?, a_Registration: CValuesRef<*>?, pIUnknown: CValuesRef<*>?): Int = memScoped { Register(a_Flags, a_Context?.getPointer(this), a_User?.getPointer(this), a_Locale?.getPointer(this), a_Scope?.getPointer(this), a_Registration?.getPointer(this), pIUnknown?.getPointer(this)) }
    fun UnRegister(): Int = checkHresult(abiIWbemDecoupledRegistrar_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1005cbcfu, 0xe64fu, 0x4646u, 0xbcd33a089d8a84b4uL)
    }
}

interface IWbemDecoupledRegistrarImpl {
    fun Register(a_Flags: Int, a_Context: COpaquePointer?, a_User: COpaquePointer?, a_Locale: COpaquePointer?, a_Scope: COpaquePointer?, a_Registration: COpaquePointer?, pIUnknown: COpaquePointer?): Int
    fun UnRegister(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1005cbcfu, 0xe64fu, 0x4646u, 0xbcd33a089d8a84b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1005cbcfu, 0xe64fu, 0x4646u, 0xbcd33a089d8a84b4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledRegistrarImpl).Register(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemDecoupledRegistrarImpl).UnRegister() } },
            ))
        }
    }
}

private fun abiIWbemEventConsumerProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWbemEventConsumerProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindConsumer(pLogicalConsumer: CPointer<*>?, ppConsumer: CPointer<*>?): Int = checkHresult(abiIWbemEventConsumerProvider_3(ptr, pLogicalConsumer, ppConsumer))
    fun FindConsumer(pLogicalConsumer: CValuesRef<*>?, ppConsumer: CValuesRef<*>?): Int = memScoped { FindConsumer(pLogicalConsumer?.getPointer(this), ppConsumer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe246107au, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)
    }
}

interface IWbemEventConsumerProviderImpl {
    fun FindConsumer(pLogicalConsumer: COpaquePointer?, ppConsumer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe246107au, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe246107au, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemEventConsumerProviderImpl).FindConsumer(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemEventProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWbemEventProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProvideEvents(pSink: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIWbemEventProvider_3(ptr, pSink, lFlags))
    fun ProvideEvents(pSink: CValuesRef<*>?, lFlags: Int): Int = memScoped { ProvideEvents(pSink?.getPointer(this), lFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe245105bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)
    }
}

interface IWbemEventProviderImpl {
    fun ProvideEvents(pSink: COpaquePointer?, lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe245105bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe245105bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWbemEventProviderImpl).ProvideEvents(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemEventProviderQuerySink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWbemEventProviderQuerySink_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWbemEventProviderQuerySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NewQuery(dwId: UInt, wszQueryLanguage: CPointer<*>?, wszQuery: CPointer<*>?): Int = checkHresult(abiIWbemEventProviderQuerySink_3(ptr, dwId, wszQueryLanguage, wszQuery))
    fun NewQuery(dwId: UInt, wszQueryLanguage: CValuesRef<*>?, wszQuery: CValuesRef<*>?): Int = memScoped { NewQuery(dwId, wszQueryLanguage?.getPointer(this), wszQuery?.getPointer(this)) }
    fun CancelQuery(dwId: UInt): Int = checkHresult(abiIWbemEventProviderQuerySink_4(ptr, dwId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x580acaf8u, 0xfa1cu, 0x11d0u, 0xad7200c04fd8fdffuL)
    }
}

interface IWbemEventProviderQuerySinkImpl {
    fun NewQuery(dwId: UInt, wszQueryLanguage: COpaquePointer?, wszQuery: COpaquePointer?): Int
    fun CancelQuery(dwId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x580acaf8u, 0xfa1cu, 0x11d0u, 0xad7200c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x580acaf8u, 0xfa1cu, 0x11d0u, 0xad7200c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemEventProviderQuerySinkImpl).NewQuery(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWbemEventProviderQuerySinkImpl).CancelQuery(a0) } },
            ))
        }
    }
}

private fun abiIWbemEventProviderSecurity_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

open class IWbemEventProviderSecurity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AccessCheck(wszQueryLanguage: CPointer<*>?, wszQuery: CPointer<*>?, lSidLength: Int, pSid: CPointer<*>?): Int = checkHresult(abiIWbemEventProviderSecurity_3(ptr, wszQueryLanguage, wszQuery, lSidLength, pSid))
    fun AccessCheck(wszQueryLanguage: CValuesRef<*>?, wszQuery: CValuesRef<*>?, lSidLength: Int, pSid: CValuesRef<*>?): Int = memScoped { AccessCheck(wszQueryLanguage?.getPointer(this), wszQuery?.getPointer(this), lSidLength, pSid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x631f7d96u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)
    }
}

interface IWbemEventProviderSecurityImpl {
    fun AccessCheck(wszQueryLanguage: COpaquePointer?, wszQuery: COpaquePointer?, lSidLength: Int, pSid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x631f7d96u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x631f7d96u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWbemEventProviderSecurityImpl).AccessCheck(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemEventSink_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemEventSink_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemEventSink_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWbemEventSink_8(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

open class IWbemEventSink(ptr: COpaquePointer) : IWbemObjectSink(ptr) {
    fun SetSinkSecurity(lSDLength: Int, pSD: CPointer<*>?): Int = checkHresult(abiIWbemEventSink_5(ptr, lSDLength, pSD))
    fun SetSinkSecurity(lSDLength: Int, pSD: CValuesRef<*>?): Int = memScoped { SetSinkSecurity(lSDLength, pSD?.getPointer(this)) }
    fun IsActive(): Int = checkHresult(abiIWbemEventSink_6(ptr))
    fun GetRestrictedSink(lNumQueries: Int, awszQueries: CPointer<*>?, pCallback: CPointer<*>?, ppSink: CPointer<*>?): Int = checkHresult(abiIWbemEventSink_7(ptr, lNumQueries, awszQueries, pCallback, ppSink))
    fun GetRestrictedSink(lNumQueries: Int, awszQueries: CValuesRef<*>?, pCallback: CValuesRef<*>?, ppSink: CValuesRef<*>?): Int = memScoped { GetRestrictedSink(lNumQueries, awszQueries?.getPointer(this), pCallback?.getPointer(this), ppSink?.getPointer(this)) }
    fun SetBatchingParameters(lFlags: Int, dwMaxBufferSize: UInt, dwMaxSendLatency: UInt): Int = checkHresult(abiIWbemEventSink_8(ptr, lFlags, dwMaxBufferSize, dwMaxSendLatency))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ae0080au, 0x7e3au, 0x4366u, 0xbf890feedc931659uL)
    }
}

interface IWbemEventSinkImpl : IWbemObjectSinkImpl {
    fun SetSinkSecurity(lSDLength: Int, pSD: COpaquePointer?): Int
    fun IsActive(): Int
    fun GetRestrictedSink(lNumQueries: Int, awszQueries: COpaquePointer?, pCallback: COpaquePointer?, ppSink: COpaquePointer?): Int
    fun SetBatchingParameters(lFlags: Int, dwMaxBufferSize: UInt, dwMaxSendLatency: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ae0080au, 0x7e3au, 0x4366u, 0xbf890feedc931659uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ae0080au, 0x7e3au, 0x4366u, 0xbf890feedc931659uL), guidOf(0x7c857801u, 0x7381u, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemEventSinkImpl).Indicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemEventSinkImpl).SetStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemEventSinkImpl).SetSinkSecurity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemEventSinkImpl).IsActive() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemEventSinkImpl).GetRestrictedSink(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt -> implemented(self) { (it as IWbemEventSinkImpl).SetBatchingParameters(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWbemHiPerfEnum_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIWbemHiPerfEnum_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWbemHiPerfEnum_5(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIWbemHiPerfEnum_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWbemHiPerfEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddObjects(lFlags: Int, uNumObjects: UInt, apIds: CPointer<*>?, apObj: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfEnum_3(ptr, lFlags, uNumObjects, apIds, apObj))
    fun AddObjects(lFlags: Int, uNumObjects: UInt, apIds: CValuesRef<*>?, apObj: CValuesRef<*>?): Int = memScoped { AddObjects(lFlags, uNumObjects, apIds?.getPointer(this), apObj?.getPointer(this)) }
    fun RemoveObjects(lFlags: Int, uNumObjects: UInt, apIds: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfEnum_4(ptr, lFlags, uNumObjects, apIds))
    fun RemoveObjects(lFlags: Int, uNumObjects: UInt, apIds: CValuesRef<*>?): Int = memScoped { RemoveObjects(lFlags, uNumObjects, apIds?.getPointer(this)) }
    fun GetObjects(lFlags: Int, uNumObjects: UInt, apObj: CPointer<*>?, puReturned: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfEnum_5(ptr, lFlags, uNumObjects, apObj, puReturned))
    fun GetObjects(lFlags: Int, uNumObjects: UInt, apObj: CValuesRef<*>?, puReturned: CValuesRef<*>?): Int = memScoped { GetObjects(lFlags, uNumObjects, apObj?.getPointer(this), puReturned?.getPointer(this)) }
    fun RemoveAll(lFlags: Int): Int = checkHresult(abiIWbemHiPerfEnum_6(ptr, lFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2705c288u, 0x79aeu, 0x11d2u, 0xb34800105a1f8177uL)
    }
}

interface IWbemHiPerfEnumImpl {
    fun AddObjects(lFlags: Int, uNumObjects: UInt, apIds: COpaquePointer?, apObj: COpaquePointer?): Int
    fun RemoveObjects(lFlags: Int, uNumObjects: UInt, apIds: COpaquePointer?): Int
    fun GetObjects(lFlags: Int, uNumObjects: UInt, apObj: COpaquePointer?, puReturned: COpaquePointer?): Int
    fun RemoveAll(lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2705c288u, 0x79aeu, 0x11d2u, 0xb34800105a1f8177uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2705c288u, 0x79aeu, 0x11d2u, 0xb34800105a1f8177uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfEnumImpl).AddObjects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfEnumImpl).RemoveObjects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfEnumImpl).GetObjects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemHiPerfEnumImpl).RemoveAll(a0) } },
            ))
        }
    }
}

private fun abiIWbemHiPerfProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemHiPerfProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWbemHiPerfProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5), address(a6))

private fun abiIWbemHiPerfProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIWbemHiPerfProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), address(a5), address(a6))

private fun abiIWbemHiPerfProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4))

open class IWbemHiPerfProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryInstances(pNamespace: CPointer<*>?, wszClass: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pSink: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfProvider_3(ptr, pNamespace, wszClass, lFlags, pCtx, pSink))
    fun QueryInstances(pNamespace: CValuesRef<*>?, wszClass: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pSink: CValuesRef<*>?): Int = memScoped { QueryInstances(pNamespace?.getPointer(this), wszClass?.getPointer(this), lFlags, pCtx?.getPointer(this), pSink?.getPointer(this)) }
    fun CreateRefresher(pNamespace: CPointer<*>?, lFlags: Int, ppRefresher: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfProvider_4(ptr, pNamespace, lFlags, ppRefresher))
    fun CreateRefresher(pNamespace: CValuesRef<*>?, lFlags: Int, ppRefresher: CValuesRef<*>?): Int = memScoped { CreateRefresher(pNamespace?.getPointer(this), lFlags, ppRefresher?.getPointer(this)) }
    fun CreateRefreshableObject(pNamespace: CPointer<*>?, pTemplate: CPointer<*>?, pRefresher: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?, ppRefreshable: CPointer<*>?, plId: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfProvider_5(ptr, pNamespace, pTemplate, pRefresher, lFlags, pContext, ppRefreshable, plId))
    fun CreateRefreshableObject(pNamespace: CValuesRef<*>?, pTemplate: CValuesRef<*>?, pRefresher: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?, ppRefreshable: CValuesRef<*>?, plId: CValuesRef<*>?): Int = memScoped { CreateRefreshableObject(pNamespace?.getPointer(this), pTemplate?.getPointer(this), pRefresher?.getPointer(this), lFlags, pContext?.getPointer(this), ppRefreshable?.getPointer(this), plId?.getPointer(this)) }
    fun StopRefreshing(pRefresher: CPointer<*>?, lId: Int, lFlags: Int): Int = checkHresult(abiIWbemHiPerfProvider_6(ptr, pRefresher, lId, lFlags))
    fun StopRefreshing(pRefresher: CValuesRef<*>?, lId: Int, lFlags: Int): Int = memScoped { StopRefreshing(pRefresher?.getPointer(this), lId, lFlags) }
    fun CreateRefreshableEnum(pNamespace: CPointer<*>?, wszClass: CPointer<*>?, pRefresher: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?, pHiPerfEnum: CPointer<*>?, plId: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfProvider_7(ptr, pNamespace, wszClass, pRefresher, lFlags, pContext, pHiPerfEnum, plId))
    fun CreateRefreshableEnum(pNamespace: CValuesRef<*>?, wszClass: CValuesRef<*>?, pRefresher: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?, pHiPerfEnum: CValuesRef<*>?, plId: CValuesRef<*>?): Int = memScoped { CreateRefreshableEnum(pNamespace?.getPointer(this), wszClass?.getPointer(this), pRefresher?.getPointer(this), lFlags, pContext?.getPointer(this), pHiPerfEnum?.getPointer(this), plId?.getPointer(this)) }
    fun GetObjects(pNamespace: CPointer<*>?, lNumObjects: Int, apObj: CPointer<*>?, lFlags: Int, pContext: CPointer<*>?): Int = checkHresult(abiIWbemHiPerfProvider_8(ptr, pNamespace, lNumObjects, apObj, lFlags, pContext))
    fun GetObjects(pNamespace: CValuesRef<*>?, lNumObjects: Int, apObj: CValuesRef<*>?, lFlags: Int, pContext: CValuesRef<*>?): Int = memScoped { GetObjects(pNamespace?.getPointer(this), lNumObjects, apObj?.getPointer(this), lFlags, pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c93u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)
    }
}

interface IWbemHiPerfProviderImpl {
    fun QueryInstances(pNamespace: COpaquePointer?, wszClass: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pSink: COpaquePointer?): Int
    fun CreateRefresher(pNamespace: COpaquePointer?, lFlags: Int, ppRefresher: COpaquePointer?): Int
    fun CreateRefreshableObject(pNamespace: COpaquePointer?, pTemplate: COpaquePointer?, pRefresher: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?, ppRefreshable: COpaquePointer?, plId: COpaquePointer?): Int
    fun StopRefreshing(pRefresher: COpaquePointer?, lId: Int, lFlags: Int): Int
    fun CreateRefreshableEnum(pNamespace: COpaquePointer?, wszClass: COpaquePointer?, pRefresher: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?, pHiPerfEnum: COpaquePointer?, plId: COpaquePointer?): Int
    fun GetObjects(pNamespace: COpaquePointer?, lNumObjects: Int, apObj: COpaquePointer?, lFlags: Int, pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c93u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49353c93u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfProviderImpl).QueryInstances(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfProviderImpl).CreateRefresher(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfProviderImpl).CreateRefreshableObject(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IWbemHiPerfProviderImpl).StopRefreshing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfProviderImpl).CreateRefreshableEnum(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWbemHiPerfProviderImpl).GetObjects(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWbemLevel1Login_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWbemLevel1Login_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWbemLevel1Login_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemLevel1Login_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

open class IWbemLevel1Login(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EstablishPosition(wszLocaleList: CPointer<*>?, dwNumLocales: UInt, reserved: CPointer<*>?): Int = checkHresult(abiIWbemLevel1Login_3(ptr, wszLocaleList, dwNumLocales, reserved))
    fun EstablishPosition(wszLocaleList: CValuesRef<*>?, dwNumLocales: UInt, reserved: CValuesRef<*>?): Int = memScoped { EstablishPosition(wszLocaleList?.getPointer(this), dwNumLocales, reserved?.getPointer(this)) }
    fun RequestChallenge(wszNetworkResource: CPointer<*>?, wszUser: CPointer<*>?, Nonce: CPointer<*>?): Int = checkHresult(abiIWbemLevel1Login_4(ptr, wszNetworkResource, wszUser, Nonce))
    fun RequestChallenge(wszNetworkResource: CValuesRef<*>?, wszUser: CValuesRef<*>?, Nonce: CValuesRef<*>?): Int = memScoped { RequestChallenge(wszNetworkResource?.getPointer(this), wszUser?.getPointer(this), Nonce?.getPointer(this)) }
    fun WBEMLogin(wszPreferredLocale: CPointer<*>?, AccessToken: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppNamespace: CPointer<*>?): Int = checkHresult(abiIWbemLevel1Login_5(ptr, wszPreferredLocale, AccessToken, lFlags, pCtx, ppNamespace))
    fun WBEMLogin(wszPreferredLocale: CValuesRef<*>?, AccessToken: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppNamespace: CValuesRef<*>?): Int = memScoped { WBEMLogin(wszPreferredLocale?.getPointer(this), AccessToken?.getPointer(this), lFlags, pCtx?.getPointer(this), ppNamespace?.getPointer(this)) }
    fun NTLMLogin(wszNetworkResource: CPointer<*>?, wszPreferredLocale: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppNamespace: CPointer<*>?): Int = checkHresult(abiIWbemLevel1Login_6(ptr, wszNetworkResource, wszPreferredLocale, lFlags, pCtx, ppNamespace))
    fun NTLMLogin(wszNetworkResource: CValuesRef<*>?, wszPreferredLocale: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppNamespace: CValuesRef<*>?): Int = memScoped { NTLMLogin(wszNetworkResource?.getPointer(this), wszPreferredLocale?.getPointer(this), lFlags, pCtx?.getPointer(this), ppNamespace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf309ad18u, 0xd86au, 0x11d0u, 0xa07500c04fb68820uL)
    }
}

interface IWbemLevel1LoginImpl {
    fun EstablishPosition(wszLocaleList: COpaquePointer?, dwNumLocales: UInt, reserved: COpaquePointer?): Int
    fun RequestChallenge(wszNetworkResource: COpaquePointer?, wszUser: COpaquePointer?, Nonce: COpaquePointer?): Int
    fun WBEMLogin(wszPreferredLocale: COpaquePointer?, AccessToken: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppNamespace: COpaquePointer?): Int
    fun NTLMLogin(wszNetworkResource: COpaquePointer?, wszPreferredLocale: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppNamespace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf309ad18u, 0xd86au, 0x11d0u, 0xa07500c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf309ad18u, 0xd86au, 0x11d0u, 0xa07500c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWbemLevel1LoginImpl).EstablishPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemLevel1LoginImpl).RequestChallenge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemLevel1LoginImpl).WBEMLogin(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemLevel1LoginImpl).NTLMLogin(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWbemLocator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5), address(a6), address(a7))

open class IWbemLocator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectServer(strNetworkResource: CPointer<*>?, strUser: CPointer<*>?, strPassword: CPointer<*>?, strLocale: CPointer<*>?, lSecurityFlags: Int, strAuthority: CPointer<*>?, pCtx: CPointer<*>?, ppNamespace: CPointer<*>?): Int = checkHresult(abiIWbemLocator_3(ptr, strNetworkResource, strUser, strPassword, strLocale, lSecurityFlags, strAuthority, pCtx, ppNamespace))
    fun ConnectServer(strNetworkResource: CValuesRef<*>?, strUser: CValuesRef<*>?, strPassword: CValuesRef<*>?, strLocale: CValuesRef<*>?, lSecurityFlags: Int, strAuthority: CValuesRef<*>?, pCtx: CValuesRef<*>?, ppNamespace: CValuesRef<*>?): Int = memScoped { ConnectServer(strNetworkResource?.getPointer(this), strUser?.getPointer(this), strPassword?.getPointer(this), strLocale?.getPointer(this), lSecurityFlags, strAuthority?.getPointer(this), pCtx?.getPointer(this), ppNamespace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a687u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)
    }
}

interface IWbemLocatorImpl {
    fun ConnectServer(strNetworkResource: COpaquePointer?, strUser: COpaquePointer?, strPassword: COpaquePointer?, strLocale: COpaquePointer?, lSecurityFlags: Int, strAuthority: COpaquePointer?, pCtx: COpaquePointer?, ppNamespace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a687u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc12a687u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWbemLocatorImpl).ConnectServer(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWbemObjectAccess_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWbemObjectAccess_28(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIWbemObjectAccess_29(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIWbemObjectAccess_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemObjectAccess_31(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIWbemObjectAccess_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemObjectAccess_33(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiIWbemObjectAccess_34(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWbemObjectAccess_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemObjectAccess_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWbemObjectAccess(ptr: COpaquePointer) : IWbemClassObject(ptr) {
    fun GetPropertyHandle(wszPropertyName: CPointer<*>?, pType: CPointer<*>?, plHandle: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_27(ptr, wszPropertyName, pType, plHandle))
    fun GetPropertyHandle(wszPropertyName: CValuesRef<*>?, pType: CValuesRef<*>?, plHandle: CValuesRef<*>?): Int = memScoped { GetPropertyHandle(wszPropertyName?.getPointer(this), pType?.getPointer(this), plHandle?.getPointer(this)) }
    fun WritePropertyValue(lHandle: Int, lNumBytes: Int, aData: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_28(ptr, lHandle, lNumBytes, aData))
    fun WritePropertyValue(lHandle: Int, lNumBytes: Int, aData: CValuesRef<*>?): Int = memScoped { WritePropertyValue(lHandle, lNumBytes, aData?.getPointer(this)) }
    fun ReadPropertyValue(lHandle: Int, lBufferSize: Int, plNumBytes: CPointer<*>?, aData: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_29(ptr, lHandle, lBufferSize, plNumBytes, aData))
    fun ReadPropertyValue(lHandle: Int, lBufferSize: Int, plNumBytes: CValuesRef<*>?, aData: CValuesRef<*>?): Int = memScoped { ReadPropertyValue(lHandle, lBufferSize, plNumBytes?.getPointer(this), aData?.getPointer(this)) }
    fun ReadDWORD(lHandle: Int, pdw: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_30(ptr, lHandle, pdw))
    fun ReadDWORD(lHandle: Int, pdw: CValuesRef<*>?): Int = memScoped { ReadDWORD(lHandle, pdw?.getPointer(this)) }
    fun WriteDWORD(lHandle: Int, dw: UInt): Int = checkHresult(abiIWbemObjectAccess_31(ptr, lHandle, dw))
    fun ReadQWORD(lHandle: Int, pqw: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_32(ptr, lHandle, pqw))
    fun ReadQWORD(lHandle: Int, pqw: CValuesRef<*>?): Int = memScoped { ReadQWORD(lHandle, pqw?.getPointer(this)) }
    fun WriteQWORD(lHandle: Int, pw: ULong): Int = checkHresult(abiIWbemObjectAccess_33(ptr, lHandle, pw))
    fun GetPropertyInfoByHandle(lHandle: Int, pstrName: CPointer<*>?, pType: CPointer<*>?): Int = checkHresult(abiIWbemObjectAccess_34(ptr, lHandle, pstrName, pType))
    fun GetPropertyInfoByHandle(lHandle: Int, pstrName: CValuesRef<*>?, pType: CValuesRef<*>?): Int = memScoped { GetPropertyInfoByHandle(lHandle, pstrName?.getPointer(this), pType?.getPointer(this)) }
    fun Lock(lFlags: Int): Int = checkHresult(abiIWbemObjectAccess_35(ptr, lFlags))
    fun Unlock(lFlags: Int): Int = checkHresult(abiIWbemObjectAccess_36(ptr, lFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c9au, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)
    }
}

interface IWbemObjectAccessImpl : IWbemClassObjectImpl {
    fun GetPropertyHandle(wszPropertyName: COpaquePointer?, pType: COpaquePointer?, plHandle: COpaquePointer?): Int
    fun WritePropertyValue(lHandle: Int, lNumBytes: Int, aData: COpaquePointer?): Int
    fun ReadPropertyValue(lHandle: Int, lBufferSize: Int, plNumBytes: COpaquePointer?, aData: COpaquePointer?): Int
    fun ReadDWORD(lHandle: Int, pdw: COpaquePointer?): Int
    fun WriteDWORD(lHandle: Int, dw: UInt): Int
    fun ReadQWORD(lHandle: Int, pqw: COpaquePointer?): Int
    fun WriteQWORD(lHandle: Int, pw: ULong): Int
    fun GetPropertyInfoByHandle(lHandle: Int, pstrName: COpaquePointer?, pType: COpaquePointer?): Int
    fun Lock(lFlags: Int): Int
    fun Unlock(lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c9au, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49353c9au, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL), guidOf(0xdc12a681u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetQualifierSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).Get(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IWbemObjectAccessImpl).Put(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetNames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemObjectAccessImpl).BeginEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).Next(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).EndEnumeration() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetPropertyQualifierSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetObjectText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).SpawnDerivedClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).SpawnInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).CompareTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetPropertyOrigin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).InheritsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).PutMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).DeleteMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemObjectAccessImpl).BeginMethodEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).NextMethod(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).EndMethodEnumeration() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetMethodQualifierSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetMethodOrigin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetPropertyHandle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).WritePropertyValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).ReadPropertyValue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).ReadDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWbemObjectAccessImpl).WriteDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).ReadQWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IWbemObjectAccessImpl).WriteQWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemObjectAccessImpl).GetPropertyInfoByHandle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemObjectAccessImpl).Lock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemObjectAccessImpl).Unlock(a0) } },
            ))
        }
    }
}

private fun abiIWbemObjectSink_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemObjectSink_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class IWbemObjectSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Indicate(lObjectCount: Int, apObjArray: CPointer<*>?): Int = checkHresult(abiIWbemObjectSink_3(ptr, lObjectCount, apObjArray))
    fun Indicate(lObjectCount: Int, apObjArray: CValuesRef<*>?): Int = memScoped { Indicate(lObjectCount, apObjArray?.getPointer(this)) }
    fun SetStatus(lFlags: Int, hResult: Int, strParam: CPointer<*>?, pObjParam: CPointer<*>?): Int = checkHresult(abiIWbemObjectSink_4(ptr, lFlags, hResult, strParam, pObjParam))
    fun SetStatus(lFlags: Int, hResult: Int, strParam: CValuesRef<*>?, pObjParam: CValuesRef<*>?): Int = memScoped { SetStatus(lFlags, hResult, strParam?.getPointer(this), pObjParam?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c857801u, 0x7381u, 0x11cfu, 0x884d00aa004b2e24uL)
    }
}

interface IWbemObjectSinkImpl {
    fun Indicate(lObjectCount: Int, apObjArray: COpaquePointer?): Int
    fun SetStatus(lFlags: Int, hResult: Int, strParam: COpaquePointer?, pObjParam: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c857801u, 0x7381u, 0x11cfu, 0x884d00aa004b2e24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c857801u, 0x7381u, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkImpl).Indicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkImpl).SetStatus(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemObjectSinkEx_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemObjectSinkEx_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemObjectSinkEx_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWbemObjectSinkEx_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt())

private fun abiIWbemObjectSinkEx_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

open class IWbemObjectSinkEx(ptr: COpaquePointer) : IWbemObjectSink(ptr) {
    fun WriteMessage(uChannel: UInt, strMessage: CPointer<*>?): Int = checkHresult(abiIWbemObjectSinkEx_5(ptr, uChannel, strMessage))
    fun WriteMessage(uChannel: UInt, strMessage: CValuesRef<*>?): Int = memScoped { WriteMessage(uChannel, strMessage?.getPointer(this)) }
    fun WriteError(pObjError: CPointer<*>?, puReturned: CPointer<*>?): Int = checkHresult(abiIWbemObjectSinkEx_6(ptr, pObjError, puReturned))
    fun WriteError(pObjError: CValuesRef<*>?, puReturned: CValuesRef<*>?): Int = memScoped { WriteError(pObjError?.getPointer(this), puReturned?.getPointer(this)) }
    fun PromptUser(strMessage: CPointer<*>?, uPromptType: UByte, puReturned: CPointer<*>?): Int = checkHresult(abiIWbemObjectSinkEx_7(ptr, strMessage, uPromptType, puReturned))
    fun PromptUser(strMessage: CValuesRef<*>?, uPromptType: UByte, puReturned: CValuesRef<*>?): Int = memScoped { PromptUser(strMessage?.getPointer(this), uPromptType, puReturned?.getPointer(this)) }
    fun WriteProgress(strActivity: CPointer<*>?, strCurrentOperation: CPointer<*>?, strStatusDescription: CPointer<*>?, uPercentComplete: UInt, uSecondsRemaining: UInt): Int = checkHresult(abiIWbemObjectSinkEx_8(ptr, strActivity, strCurrentOperation, strStatusDescription, uPercentComplete, uSecondsRemaining))
    fun WriteProgress(strActivity: CValuesRef<*>?, strCurrentOperation: CValuesRef<*>?, strStatusDescription: CValuesRef<*>?, uPercentComplete: UInt, uSecondsRemaining: UInt): Int = memScoped { WriteProgress(strActivity?.getPointer(this), strCurrentOperation?.getPointer(this), strStatusDescription?.getPointer(this), uPercentComplete, uSecondsRemaining) }
    fun WriteStreamParameter(strName: CPointer<*>?, vtValue: CPointer<*>?, ulType: UInt, ulFlags: UInt): Int = checkHresult(abiIWbemObjectSinkEx_9(ptr, strName, vtValue, ulType, ulFlags))
    fun WriteStreamParameter(strName: CValuesRef<*>?, vtValue: CValuesRef<*>?, ulType: UInt, ulFlags: UInt): Int = memScoped { WriteStreamParameter(strName?.getPointer(this), vtValue?.getPointer(this), ulType, ulFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7d35cfau, 0x348bu, 0x485eu, 0xb524252725d697cauL)
    }
}

interface IWbemObjectSinkExImpl : IWbemObjectSinkImpl {
    fun WriteMessage(uChannel: UInt, strMessage: COpaquePointer?): Int
    fun WriteError(pObjError: COpaquePointer?, puReturned: COpaquePointer?): Int
    fun PromptUser(strMessage: COpaquePointer?, uPromptType: UByte, puReturned: COpaquePointer?): Int
    fun WriteProgress(strActivity: COpaquePointer?, strCurrentOperation: COpaquePointer?, strStatusDescription: COpaquePointer?, uPercentComplete: UInt, uSecondsRemaining: UInt): Int
    fun WriteStreamParameter(strName: COpaquePointer?, vtValue: COpaquePointer?, ulType: UInt, ulFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7d35cfau, 0x348bu, 0x485eu, 0xb524252725d697cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7d35cfau, 0x348bu, 0x485eu, 0xb524252725d697cauL), guidOf(0x7c857801u, 0x7381u, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkExImpl).Indicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkExImpl).SetStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkExImpl).WriteMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkExImpl).WriteError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer? -> implemented(self) { (it as IWbemObjectSinkExImpl).PromptUser(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt -> implemented(self) { (it as IWbemObjectSinkExImpl).WriteProgress(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IWbemObjectSinkExImpl).WriteStreamParameter(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemObjectTextSrc_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIWbemObjectTextSrc_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3), address(a4))

open class IWbemObjectTextSrc(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetText(lFlags: Int, pObj: CPointer<*>?, uObjTextFormat: UInt, pCtx: CPointer<*>?, strText: CPointer<*>?): Int = checkHresult(abiIWbemObjectTextSrc_3(ptr, lFlags, pObj, uObjTextFormat, pCtx, strText))
    fun GetText(lFlags: Int, pObj: CValuesRef<*>?, uObjTextFormat: UInt, pCtx: CValuesRef<*>?, strText: CValuesRef<*>?): Int = memScoped { GetText(lFlags, pObj?.getPointer(this), uObjTextFormat, pCtx?.getPointer(this), strText?.getPointer(this)) }
    fun CreateFromText(lFlags: Int, strText: CPointer<*>?, uObjTextFormat: UInt, pCtx: CPointer<*>?, pNewObj: CPointer<*>?): Int = checkHresult(abiIWbemObjectTextSrc_4(ptr, lFlags, strText, uObjTextFormat, pCtx, pNewObj))
    fun CreateFromText(lFlags: Int, strText: CValuesRef<*>?, uObjTextFormat: UInt, pCtx: CValuesRef<*>?, pNewObj: CValuesRef<*>?): Int = memScoped { CreateFromText(lFlags, strText?.getPointer(this), uObjTextFormat, pCtx?.getPointer(this), pNewObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfbf883au, 0xcad7u, 0x11d3u, 0xa11b00105a1f515auL)
    }
}

interface IWbemObjectTextSrcImpl {
    fun GetText(lFlags: Int, pObj: COpaquePointer?, uObjTextFormat: UInt, pCtx: COpaquePointer?, strText: COpaquePointer?): Int
    fun CreateFromText(lFlags: Int, strText: COpaquePointer?, uObjTextFormat: UInt, pCtx: COpaquePointer?, pNewObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfbf883au, 0xcad7u, 0x11d3u, 0xa11b00105a1f515auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfbf883au, 0xcad7u, 0x11d3u, 0xa11b00105a1f515auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemObjectTextSrcImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemObjectTextSrcImpl).CreateFromText(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWbemPath_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPath_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWbemPath_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemPath_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPath_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWbemPath_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWbemPath_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemPath_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPath_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPath_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWbemPath_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWbemPath_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWbemPath_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemPath_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemPath_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemPath_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemPath_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWbemPath_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWbemPath_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPath_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWbemPath(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetText(uMode: UInt, pszPath: CPointer<*>?): Int = checkHresult(abiIWbemPath_3(ptr, uMode, pszPath))
    fun SetText(uMode: UInt, pszPath: CValuesRef<*>?): Int = memScoped { SetText(uMode, pszPath?.getPointer(this)) }
    fun GetText(lFlags: Int, puBuffLength: CPointer<*>?, pszText: CPointer<*>?): Int = checkHresult(abiIWbemPath_4(ptr, lFlags, puBuffLength, pszText))
    fun GetText(lFlags: Int, puBuffLength: CValuesRef<*>?, pszText: CValuesRef<*>?): Int = memScoped { GetText(lFlags, puBuffLength?.getPointer(this), pszText?.getPointer(this)) }
    fun GetInfo(uRequestedInfo: UInt, puResponse: CPointer<*>?): Int = checkHresult(abiIWbemPath_5(ptr, uRequestedInfo, puResponse))
    fun GetInfo(uRequestedInfo: UInt, puResponse: CValuesRef<*>?): Int = memScoped { GetInfo(uRequestedInfo, puResponse?.getPointer(this)) }
    fun SetServer(Name: CPointer<*>?): Int = checkHresult(abiIWbemPath_6(ptr, Name))
    fun SetServer(Name: CValuesRef<*>?): Int = memScoped { SetServer(Name?.getPointer(this)) }
    fun GetServer(puNameBufLength: CPointer<*>?, pName: CPointer<*>?): Int = checkHresult(abiIWbemPath_7(ptr, puNameBufLength, pName))
    fun GetServer(puNameBufLength: CValuesRef<*>?, pName: CValuesRef<*>?): Int = memScoped { GetServer(puNameBufLength?.getPointer(this), pName?.getPointer(this)) }
    fun GetNamespaceCount(puCount: CPointer<*>?): Int = checkHresult(abiIWbemPath_8(ptr, puCount))
    fun GetNamespaceCount(puCount: CValuesRef<*>?): Int = memScoped { GetNamespaceCount(puCount?.getPointer(this)) }
    fun SetNamespaceAt(uIndex: UInt, pszName: CPointer<*>?): Int = checkHresult(abiIWbemPath_9(ptr, uIndex, pszName))
    fun SetNamespaceAt(uIndex: UInt, pszName: CValuesRef<*>?): Int = memScoped { SetNamespaceAt(uIndex, pszName?.getPointer(this)) }
    fun GetNamespaceAt(uIndex: UInt, puNameBufLength: CPointer<*>?, pName: CPointer<*>?): Int = checkHresult(abiIWbemPath_10(ptr, uIndex, puNameBufLength, pName))
    fun GetNamespaceAt(uIndex: UInt, puNameBufLength: CValuesRef<*>?, pName: CValuesRef<*>?): Int = memScoped { GetNamespaceAt(uIndex, puNameBufLength?.getPointer(this), pName?.getPointer(this)) }
    fun RemoveNamespaceAt(uIndex: UInt): Int = checkHresult(abiIWbemPath_11(ptr, uIndex))
    fun RemoveAllNamespaces(): Int = checkHresult(abiIWbemPath_12(ptr))
    fun GetScopeCount(puCount: CPointer<*>?): Int = checkHresult(abiIWbemPath_13(ptr, puCount))
    fun GetScopeCount(puCount: CValuesRef<*>?): Int = memScoped { GetScopeCount(puCount?.getPointer(this)) }
    fun SetScope(uIndex: UInt, pszClass: CPointer<*>?): Int = checkHresult(abiIWbemPath_14(ptr, uIndex, pszClass))
    fun SetScope(uIndex: UInt, pszClass: CValuesRef<*>?): Int = memScoped { SetScope(uIndex, pszClass?.getPointer(this)) }
    fun SetScopeFromText(uIndex: UInt, pszText: CPointer<*>?): Int = checkHresult(abiIWbemPath_15(ptr, uIndex, pszText))
    fun SetScopeFromText(uIndex: UInt, pszText: CValuesRef<*>?): Int = memScoped { SetScopeFromText(uIndex, pszText?.getPointer(this)) }
    fun GetScope(uIndex: UInt, puClassNameBufSize: CPointer<*>?, pszClass: CPointer<*>?, pKeyList: CPointer<*>?): Int = checkHresult(abiIWbemPath_16(ptr, uIndex, puClassNameBufSize, pszClass, pKeyList))
    fun GetScope(uIndex: UInt, puClassNameBufSize: CValuesRef<*>?, pszClass: CValuesRef<*>?, pKeyList: CValuesRef<*>?): Int = memScoped { GetScope(uIndex, puClassNameBufSize?.getPointer(this), pszClass?.getPointer(this), pKeyList?.getPointer(this)) }
    fun GetScopeAsText(uIndex: UInt, puTextBufSize: CPointer<*>?, pszText: CPointer<*>?): Int = checkHresult(abiIWbemPath_17(ptr, uIndex, puTextBufSize, pszText))
    fun GetScopeAsText(uIndex: UInt, puTextBufSize: CValuesRef<*>?, pszText: CValuesRef<*>?): Int = memScoped { GetScopeAsText(uIndex, puTextBufSize?.getPointer(this), pszText?.getPointer(this)) }
    fun RemoveScope(uIndex: UInt): Int = checkHresult(abiIWbemPath_18(ptr, uIndex))
    fun RemoveAllScopes(): Int = checkHresult(abiIWbemPath_19(ptr))
    fun SetClassName(Name: CPointer<*>?): Int = checkHresult(abiIWbemPath_20(ptr, Name))
    fun SetClassName(Name: CValuesRef<*>?): Int = memScoped { SetClassName(Name?.getPointer(this)) }
    fun GetClassName(puBuffLength: CPointer<*>?, pszName: CPointer<*>?): Int = checkHresult(abiIWbemPath_21(ptr, puBuffLength, pszName))
    fun GetClassName(puBuffLength: CValuesRef<*>?, pszName: CValuesRef<*>?): Int = memScoped { GetClassName(puBuffLength?.getPointer(this), pszName?.getPointer(this)) }
    fun GetKeyList(pOut: CPointer<*>?): Int = checkHresult(abiIWbemPath_22(ptr, pOut))
    fun GetKeyList(pOut: CValuesRef<*>?): Int = memScoped { GetKeyList(pOut?.getPointer(this)) }
    fun CreateClassPart(lFlags: Int, Name: CPointer<*>?): Int = checkHresult(abiIWbemPath_23(ptr, lFlags, Name))
    fun CreateClassPart(lFlags: Int, Name: CValuesRef<*>?): Int = memScoped { CreateClassPart(lFlags, Name?.getPointer(this)) }
    fun DeleteClassPart(lFlags: Int): Int = checkHresult(abiIWbemPath_24(ptr, lFlags))
    fun IsRelative(wszMachine: CPointer<*>?, wszNamespace: CPointer<*>?): Int = abiIWbemPath_25(ptr, wszMachine, wszNamespace)
    fun IsRelative(wszMachine: CValuesRef<*>?, wszNamespace: CValuesRef<*>?): Int = memScoped { IsRelative(wszMachine?.getPointer(this), wszNamespace?.getPointer(this)) }
    fun IsRelativeOrChild(wszMachine: CPointer<*>?, wszNamespace: CPointer<*>?, lFlags: Int): Int = abiIWbemPath_26(ptr, wszMachine, wszNamespace, lFlags)
    fun IsRelativeOrChild(wszMachine: CValuesRef<*>?, wszNamespace: CValuesRef<*>?, lFlags: Int): Int = memScoped { IsRelativeOrChild(wszMachine?.getPointer(this), wszNamespace?.getPointer(this), lFlags) }
    fun IsLocal(wszMachine: CPointer<*>?): Int = abiIWbemPath_27(ptr, wszMachine)
    fun IsLocal(wszMachine: CValuesRef<*>?): Int = memScoped { IsLocal(wszMachine?.getPointer(this)) }
    fun IsSameClassName(wszClass: CPointer<*>?): Int = abiIWbemPath_28(ptr, wszClass)
    fun IsSameClassName(wszClass: CValuesRef<*>?): Int = memScoped { IsSameClassName(wszClass?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bc15af2u, 0x736cu, 0x477eu, 0x9e51238af8667dccuL)
    }
}

interface IWbemPathImpl {
    fun SetText(uMode: UInt, pszPath: COpaquePointer?): Int
    fun GetText(lFlags: Int, puBuffLength: COpaquePointer?, pszText: COpaquePointer?): Int
    fun GetInfo(uRequestedInfo: UInt, puResponse: COpaquePointer?): Int
    fun SetServer(Name: COpaquePointer?): Int
    fun GetServer(puNameBufLength: COpaquePointer?, pName: COpaquePointer?): Int
    fun GetNamespaceCount(puCount: COpaquePointer?): Int
    fun SetNamespaceAt(uIndex: UInt, pszName: COpaquePointer?): Int
    fun GetNamespaceAt(uIndex: UInt, puNameBufLength: COpaquePointer?, pName: COpaquePointer?): Int
    fun RemoveNamespaceAt(uIndex: UInt): Int
    fun RemoveAllNamespaces(): Int
    fun GetScopeCount(puCount: COpaquePointer?): Int
    fun SetScope(uIndex: UInt, pszClass: COpaquePointer?): Int
    fun SetScopeFromText(uIndex: UInt, pszText: COpaquePointer?): Int
    fun GetScope(uIndex: UInt, puClassNameBufSize: COpaquePointer?, pszClass: COpaquePointer?, pKeyList: COpaquePointer?): Int
    fun GetScopeAsText(uIndex: UInt, puTextBufSize: COpaquePointer?, pszText: COpaquePointer?): Int
    fun RemoveScope(uIndex: UInt): Int
    fun RemoveAllScopes(): Int
    fun SetClassName(Name: COpaquePointer?): Int
    fun GetClassName(puBuffLength: COpaquePointer?, pszName: COpaquePointer?): Int
    fun GetKeyList(pOut: COpaquePointer?): Int
    fun CreateClassPart(lFlags: Int, Name: COpaquePointer?): Int
    fun DeleteClassPart(lFlags: Int): Int
    fun IsRelative(wszMachine: COpaquePointer?, wszNamespace: COpaquePointer?): Int
    fun IsRelativeOrChild(wszMachine: COpaquePointer?, wszNamespace: COpaquePointer?, lFlags: Int): Int
    fun IsLocal(wszMachine: COpaquePointer?): Int
    fun IsSameClassName(wszClass: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bc15af2u, 0x736cu, 0x477eu, 0x9e51238af8667dccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bc15af2u, 0x736cu, 0x477eu, 0x9e51238af8667dccuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetServer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetNamespaceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetNamespaceAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetNamespaceAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWbemPathImpl).RemoveNamespaceAt(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).RemoveAllNamespaces() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetScopeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetScope(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetScopeFromText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetScope(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetScopeAsText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWbemPathImpl).RemoveScope(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).RemoveAllScopes() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).SetClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetClassName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).GetKeyList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).CreateClassPart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemPathImpl).DeleteClassPart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).IsRelative(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWbemPathImpl).IsRelativeOrChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathImpl).IsSameClassName(a0) } },
            ))
        }
    }
}

private fun abiIWbemPathKeyList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemPathKeyList_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIWbemPathKeyList_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIWbemPathKeyList_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWbemPathKeyList_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIWbemPathKeyList_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWbemPathKeyList_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWbemPathKeyList_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWbemPathKeyList_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWbemPathKeyList_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IWbemPathKeyList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(puKeyCount: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_3(ptr, puKeyCount))
    fun GetCount(puKeyCount: CValuesRef<*>?): Int = memScoped { GetCount(puKeyCount?.getPointer(this)) }
    fun SetKey(wszName: CPointer<*>?, uFlags: UInt, uCimType: UInt, pKeyVal: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_4(ptr, wszName, uFlags, uCimType, pKeyVal))
    fun SetKey(wszName: CValuesRef<*>?, uFlags: UInt, uCimType: UInt, pKeyVal: CValuesRef<*>?): Int = memScoped { SetKey(wszName?.getPointer(this), uFlags, uCimType, pKeyVal?.getPointer(this)) }
    fun SetKey2(wszName: CPointer<*>?, uFlags: UInt, uCimType: UInt, pKeyVal: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_5(ptr, wszName, uFlags, uCimType, pKeyVal))
    fun SetKey2(wszName: CValuesRef<*>?, uFlags: UInt, uCimType: UInt, pKeyVal: CValuesRef<*>?): Int = memScoped { SetKey2(wszName?.getPointer(this), uFlags, uCimType, pKeyVal?.getPointer(this)) }
    fun GetKey(uKeyIx: UInt, uFlags: UInt, puNameBufSize: CPointer<*>?, pszKeyName: CPointer<*>?, puKeyValBufSize: CPointer<*>?, pKeyVal: CPointer<*>?, puApparentCimType: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_6(ptr, uKeyIx, uFlags, puNameBufSize, pszKeyName, puKeyValBufSize, pKeyVal, puApparentCimType))
    fun GetKey(uKeyIx: UInt, uFlags: UInt, puNameBufSize: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, puKeyValBufSize: CValuesRef<*>?, pKeyVal: CValuesRef<*>?, puApparentCimType: CValuesRef<*>?): Int = memScoped { GetKey(uKeyIx, uFlags, puNameBufSize?.getPointer(this), pszKeyName?.getPointer(this), puKeyValBufSize?.getPointer(this), pKeyVal?.getPointer(this), puApparentCimType?.getPointer(this)) }
    fun GetKey2(uKeyIx: UInt, uFlags: UInt, puNameBufSize: CPointer<*>?, pszKeyName: CPointer<*>?, pKeyValue: CPointer<*>?, puApparentCimType: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_7(ptr, uKeyIx, uFlags, puNameBufSize, pszKeyName, pKeyValue, puApparentCimType))
    fun GetKey2(uKeyIx: UInt, uFlags: UInt, puNameBufSize: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, pKeyValue: CValuesRef<*>?, puApparentCimType: CValuesRef<*>?): Int = memScoped { GetKey2(uKeyIx, uFlags, puNameBufSize?.getPointer(this), pszKeyName?.getPointer(this), pKeyValue?.getPointer(this), puApparentCimType?.getPointer(this)) }
    fun RemoveKey(wszName: CPointer<*>?, uFlags: UInt): Int = checkHresult(abiIWbemPathKeyList_8(ptr, wszName, uFlags))
    fun RemoveKey(wszName: CValuesRef<*>?, uFlags: UInt): Int = memScoped { RemoveKey(wszName?.getPointer(this), uFlags) }
    fun RemoveAllKeys(uFlags: UInt): Int = checkHresult(abiIWbemPathKeyList_9(ptr, uFlags))
    fun MakeSingleton(bSet: UByte): Int = checkHresult(abiIWbemPathKeyList_10(ptr, bSet))
    fun GetInfo(uRequestedInfo: UInt, puResponse: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_11(ptr, uRequestedInfo, puResponse))
    fun GetInfo(uRequestedInfo: UInt, puResponse: CValuesRef<*>?): Int = memScoped { GetInfo(uRequestedInfo, puResponse?.getPointer(this)) }
    fun GetText(lFlags: Int, puBuffLength: CPointer<*>?, pszText: CPointer<*>?): Int = checkHresult(abiIWbemPathKeyList_12(ptr, lFlags, puBuffLength, pszText))
    fun GetText(lFlags: Int, puBuffLength: CValuesRef<*>?, pszText: CValuesRef<*>?): Int = memScoped { GetText(lFlags, puBuffLength?.getPointer(this), pszText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ae62877u, 0x7544u, 0x4bb0u, 0xaa26a13824659ed6uL)
    }
}

interface IWbemPathKeyListImpl {
    fun GetCount(puKeyCount: COpaquePointer?): Int
    fun SetKey(wszName: COpaquePointer?, uFlags: UInt, uCimType: UInt, pKeyVal: COpaquePointer?): Int
    fun SetKey2(wszName: COpaquePointer?, uFlags: UInt, uCimType: UInt, pKeyVal: COpaquePointer?): Int
    fun GetKey(uKeyIx: UInt, uFlags: UInt, puNameBufSize: COpaquePointer?, pszKeyName: COpaquePointer?, puKeyValBufSize: COpaquePointer?, pKeyVal: COpaquePointer?, puApparentCimType: COpaquePointer?): Int
    fun GetKey2(uKeyIx: UInt, uFlags: UInt, puNameBufSize: COpaquePointer?, pszKeyName: COpaquePointer?, pKeyValue: COpaquePointer?, puApparentCimType: COpaquePointer?): Int
    fun RemoveKey(wszName: COpaquePointer?, uFlags: UInt): Int
    fun RemoveAllKeys(uFlags: UInt): Int
    fun MakeSingleton(bSet: UByte): Int
    fun GetInfo(uRequestedInfo: UInt, puResponse: COpaquePointer?): Int
    fun GetText(lFlags: Int, puBuffLength: COpaquePointer?, pszText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ae62877u, 0x7544u, 0x4bb0u, 0xaa26a13824659ed6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ae62877u, 0x7544u, 0x4bb0u, 0xaa26a13824659ed6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).SetKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).SetKey2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).GetKey(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).GetKey2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWbemPathKeyListImpl).RemoveKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWbemPathKeyListImpl).RemoveAllKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IWbemPathKeyListImpl).MakeSingleton(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).GetInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemPathKeyListImpl).GetText(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWbemPropertyProvider_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWbemPropertyProvider_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

open class IWbemPropertyProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperty(lFlags: Int, strLocale: CPointer<*>?, strClassMapping: CPointer<*>?, strInstMapping: CPointer<*>?, strPropMapping: CPointer<*>?, pvValue: CPointer<*>?): Int = checkHresult(abiIWbemPropertyProvider_3(ptr, lFlags, strLocale, strClassMapping, strInstMapping, strPropMapping, pvValue))
    fun GetProperty(lFlags: Int, strLocale: CValuesRef<*>?, strClassMapping: CValuesRef<*>?, strInstMapping: CValuesRef<*>?, strPropMapping: CValuesRef<*>?, pvValue: CValuesRef<*>?): Int = memScoped { GetProperty(lFlags, strLocale?.getPointer(this), strClassMapping?.getPointer(this), strInstMapping?.getPointer(this), strPropMapping?.getPointer(this), pvValue?.getPointer(this)) }
    fun PutProperty(lFlags: Int, strLocale: CPointer<*>?, strClassMapping: CPointer<*>?, strInstMapping: CPointer<*>?, strPropMapping: CPointer<*>?, pvValue: CPointer<*>?): Int = checkHresult(abiIWbemPropertyProvider_4(ptr, lFlags, strLocale, strClassMapping, strInstMapping, strPropMapping, pvValue))
    fun PutProperty(lFlags: Int, strLocale: CValuesRef<*>?, strClassMapping: CValuesRef<*>?, strInstMapping: CValuesRef<*>?, strPropMapping: CValuesRef<*>?, pvValue: CValuesRef<*>?): Int = memScoped { PutProperty(lFlags, strLocale?.getPointer(this), strClassMapping?.getPointer(this), strInstMapping?.getPointer(this), strPropMapping?.getPointer(this), pvValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce61e841u, 0x65bcu, 0x11d0u, 0xb6bd00aa003240c7uL)
    }
}

interface IWbemPropertyProviderImpl {
    fun GetProperty(lFlags: Int, strLocale: COpaquePointer?, strClassMapping: COpaquePointer?, strInstMapping: COpaquePointer?, strPropMapping: COpaquePointer?, pvValue: COpaquePointer?): Int
    fun PutProperty(lFlags: Int, strLocale: COpaquePointer?, strClassMapping: COpaquePointer?, strInstMapping: COpaquePointer?, strPropMapping: COpaquePointer?, pvValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce61e841u, 0x65bcu, 0x11d0u, 0xb6bd00aa003240c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce61e841u, 0x65bcu, 0x11d0u, 0xb6bd00aa003240c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemPropertyProviderImpl).GetProperty(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemPropertyProviderImpl).PutProperty(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWbemProviderIdentity_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWbemProviderIdentity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetRegistrationObject(lFlags: Int, pProvReg: CPointer<*>?): Int = checkHresult(abiIWbemProviderIdentity_3(ptr, lFlags, pProvReg))
    fun SetRegistrationObject(lFlags: Int, pProvReg: CValuesRef<*>?): Int = memScoped { SetRegistrationObject(lFlags, pProvReg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x631f7d97u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)
    }
}

interface IWbemProviderIdentityImpl {
    fun SetRegistrationObject(lFlags: Int, pProvReg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x631f7d97u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x631f7d97u, 0xd993u, 0x11d2u, 0xb33900105a1f4aafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemProviderIdentityImpl).SetRegistrationObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemProviderInit_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), address(a6))

open class IWbemProviderInit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(wszUser: CPointer<*>?, lFlags: Int, wszNamespace: CPointer<*>?, wszLocale: CPointer<*>?, pNamespace: CPointer<*>?, pCtx: CPointer<*>?, pInitSink: CPointer<*>?): Int = checkHresult(abiIWbemProviderInit_3(ptr, wszUser, lFlags, wszNamespace, wszLocale, pNamespace, pCtx, pInitSink))
    fun Initialize(wszUser: CValuesRef<*>?, lFlags: Int, wszNamespace: CValuesRef<*>?, wszLocale: CValuesRef<*>?, pNamespace: CValuesRef<*>?, pCtx: CValuesRef<*>?, pInitSink: CValuesRef<*>?): Int = memScoped { Initialize(wszUser?.getPointer(this), lFlags, wszNamespace?.getPointer(this), wszLocale?.getPointer(this), pNamespace?.getPointer(this), pCtx?.getPointer(this), pInitSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be41572u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)
    }
}

interface IWbemProviderInitImpl {
    fun Initialize(wszUser: COpaquePointer?, lFlags: Int, wszNamespace: COpaquePointer?, wszLocale: COpaquePointer?, pNamespace: COpaquePointer?, pCtx: COpaquePointer?, pInitSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be41572u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1be41572u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemProviderInitImpl).Initialize(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWbemProviderInitSink_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IWbemProviderInitSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetStatus(lStatus: Int, lFlags: Int): Int = checkHresult(abiIWbemProviderInitSink_3(ptr, lStatus, lFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be41571u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)
    }
}

interface IWbemProviderInitSinkImpl {
    fun SetStatus(lStatus: Int, lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be41571u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1be41571u, 0x91ddu, 0x11d1u, 0xaeb200c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWbemProviderInitSinkImpl).SetStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIWbemQualifierSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemQualifierSet_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWbemQualifierSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemQualifierSet_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemQualifierSet_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWbemQualifierSet_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWbemQualifierSet_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWbemQualifierSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Get(wszName: CPointer<*>?, lFlags: Int, pVal: CPointer<*>?, plFlavor: CPointer<*>?): Int = checkHresult(abiIWbemQualifierSet_3(ptr, wszName, lFlags, pVal, plFlavor))
    fun Get(wszName: CValuesRef<*>?, lFlags: Int, pVal: CValuesRef<*>?, plFlavor: CValuesRef<*>?): Int = memScoped { Get(wszName?.getPointer(this), lFlags, pVal?.getPointer(this), plFlavor?.getPointer(this)) }
    fun Put(wszName: CPointer<*>?, pVal: CPointer<*>?, lFlavor: Int): Int = checkHresult(abiIWbemQualifierSet_4(ptr, wszName, pVal, lFlavor))
    fun Put(wszName: CValuesRef<*>?, pVal: CValuesRef<*>?, lFlavor: Int): Int = memScoped { Put(wszName?.getPointer(this), pVal?.getPointer(this), lFlavor) }
    fun Delete(wszName: CPointer<*>?): Int = checkHresult(abiIWbemQualifierSet_5(ptr, wszName))
    fun Delete(wszName: CValuesRef<*>?): Int = memScoped { Delete(wszName?.getPointer(this)) }
    fun GetNames(lFlags: Int, pNames: CPointer<*>?): Int = checkHresult(abiIWbemQualifierSet_6(ptr, lFlags, pNames))
    fun GetNames(lFlags: Int, pNames: CValuesRef<*>?): Int = memScoped { GetNames(lFlags, pNames?.getPointer(this)) }
    fun BeginEnumeration(lFlags: Int): Int = checkHresult(abiIWbemQualifierSet_7(ptr, lFlags))
    fun Next(lFlags: Int, pstrName: CPointer<*>?, pVal: CPointer<*>?, plFlavor: CPointer<*>?): Int = checkHresult(abiIWbemQualifierSet_8(ptr, lFlags, pstrName, pVal, plFlavor))
    fun Next(lFlags: Int, pstrName: CValuesRef<*>?, pVal: CValuesRef<*>?, plFlavor: CValuesRef<*>?): Int = memScoped { Next(lFlags, pstrName?.getPointer(this), pVal?.getPointer(this), plFlavor?.getPointer(this)) }
    fun EndEnumeration(): Int = checkHresult(abiIWbemQualifierSet_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a680u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)
    }
}

interface IWbemQualifierSetImpl {
    fun Get(wszName: COpaquePointer?, lFlags: Int, pVal: COpaquePointer?, plFlavor: COpaquePointer?): Int
    fun Put(wszName: COpaquePointer?, pVal: COpaquePointer?, lFlavor: Int): Int
    fun Delete(wszName: COpaquePointer?): Int
    fun GetNames(lFlags: Int, pNames: COpaquePointer?): Int
    fun BeginEnumeration(lFlags: Int): Int
    fun Next(lFlags: Int, pstrName: COpaquePointer?, pVal: COpaquePointer?, plFlavor: COpaquePointer?): Int
    fun EndEnumeration(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc12a680u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc12a680u, 0x737fu, 0x11cfu, 0x884d00aa004b2e24uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemQualifierSetImpl).Get(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWbemQualifierSetImpl).Put(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemQualifierSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemQualifierSetImpl).GetNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemQualifierSetImpl).BeginEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemQualifierSetImpl).Next(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemQualifierSetImpl).EndEnumeration() } },
            ))
        }
    }
}

private fun abiIWbemQuery_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWbemQuery_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWbemQuery_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWbemQuery_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIWbemQuery_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWbemQuery_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemQuery_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class IWbemQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Empty(): Int = checkHresult(abiIWbemQuery_3(ptr))
    fun SetLanguageFeatures(uFlags: UInt, uArraySize: UInt, puFeatures: CPointer<*>?): Int = checkHresult(abiIWbemQuery_4(ptr, uFlags, uArraySize, puFeatures))
    fun SetLanguageFeatures(uFlags: UInt, uArraySize: UInt, puFeatures: CValuesRef<*>?): Int = memScoped { SetLanguageFeatures(uFlags, uArraySize, puFeatures?.getPointer(this)) }
    fun TestLanguageFeatures(uFlags: UInt, uArraySize: CPointer<*>?, puFeatures: CPointer<*>?): Int = checkHresult(abiIWbemQuery_5(ptr, uFlags, uArraySize, puFeatures))
    fun TestLanguageFeatures(uFlags: UInt, uArraySize: CValuesRef<*>?, puFeatures: CValuesRef<*>?): Int = memScoped { TestLanguageFeatures(uFlags, uArraySize?.getPointer(this), puFeatures?.getPointer(this)) }
    fun Parse(pszLang: CPointer<*>?, pszQuery: CPointer<*>?, uFlags: UInt): Int = checkHresult(abiIWbemQuery_6(ptr, pszLang, pszQuery, uFlags))
    fun Parse(pszLang: CValuesRef<*>?, pszQuery: CValuesRef<*>?, uFlags: UInt): Int = memScoped { Parse(pszLang?.getPointer(this), pszQuery?.getPointer(this), uFlags) }
    fun GetAnalysis(uAnalysisType: UInt, uFlags: UInt, pAnalysis: CPointer<*>?): Int = checkHresult(abiIWbemQuery_7(ptr, uAnalysisType, uFlags, pAnalysis))
    fun GetAnalysis(uAnalysisType: UInt, uFlags: UInt, pAnalysis: CValuesRef<*>?): Int = memScoped { GetAnalysis(uAnalysisType, uFlags, pAnalysis?.getPointer(this)) }
    fun FreeMemory(pMem: CPointer<*>?): Int = checkHresult(abiIWbemQuery_8(ptr, pMem))
    fun FreeMemory(pMem: CValuesRef<*>?): Int = memScoped { FreeMemory(pMem?.getPointer(this)) }
    fun GetQueryInfo(uAnalysisType: UInt, uInfoId: UInt, uBufSize: UInt, pDestBuf: CPointer<*>?): Int = checkHresult(abiIWbemQuery_9(ptr, uAnalysisType, uInfoId, uBufSize, pDestBuf))
    fun GetQueryInfo(uAnalysisType: UInt, uInfoId: UInt, uBufSize: UInt, pDestBuf: CValuesRef<*>?): Int = memScoped { GetQueryInfo(uAnalysisType, uInfoId, uBufSize, pDestBuf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81166f58u, 0xdd98u, 0x11d3u, 0xa12000105a1f515auL)
    }
}

interface IWbemQueryImpl {
    fun Empty(): Int
    fun SetLanguageFeatures(uFlags: UInt, uArraySize: UInt, puFeatures: COpaquePointer?): Int
    fun TestLanguageFeatures(uFlags: UInt, uArraySize: COpaquePointer?, puFeatures: COpaquePointer?): Int
    fun Parse(pszLang: COpaquePointer?, pszQuery: COpaquePointer?, uFlags: UInt): Int
    fun GetAnalysis(uAnalysisType: UInt, uFlags: UInt, pAnalysis: COpaquePointer?): Int
    fun FreeMemory(pMem: COpaquePointer?): Int
    fun GetQueryInfo(uAnalysisType: UInt, uInfoId: UInt, uBufSize: UInt, pDestBuf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81166f58u, 0xdd98u, 0x11d3u, 0xa12000105a1f515auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81166f58u, 0xdd98u, 0x11d3u, 0xa12000105a1f515auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).Empty() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).SetLanguageFeatures(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).TestLanguageFeatures(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWbemQueryImpl).Parse(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).GetAnalysis(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).FreeMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWbemQueryImpl).GetQueryInfo(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemRefresher_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWbemRefresher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Refresh(lFlags: Int): Int = checkHresult(abiIWbemRefresher_3(ptr, lFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c99u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)
    }
}

interface IWbemRefresherImpl {
    fun Refresh(lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49353c99u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49353c99u, 0x516bu, 0x11d1u, 0xaea600c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWbemRefresherImpl).Refresh(a0) } },
            ))
        }
    }
}

private fun abiIWbemServices_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWbemServices_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWbemServices_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWbemServices_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWbemServices_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWbemServices_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemServices_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemServices_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemServices_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIWbemServices_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5), address(a6))

private fun abiIWbemServices_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

open class IWbemServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenNamespace(strNamespace: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppWorkingNamespace: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_3(ptr, strNamespace, lFlags, pCtx, ppWorkingNamespace, ppResult))
    fun OpenNamespace(strNamespace: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppWorkingNamespace: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { OpenNamespace(strNamespace?.getPointer(this), lFlags, pCtx?.getPointer(this), ppWorkingNamespace?.getPointer(this), ppResult?.getPointer(this)) }
    fun CancelAsyncCall(pSink: CPointer<*>?): Int = checkHresult(abiIWbemServices_4(ptr, pSink))
    fun CancelAsyncCall(pSink: CValuesRef<*>?): Int = memScoped { CancelAsyncCall(pSink?.getPointer(this)) }
    fun QueryObjectSink(lFlags: Int, ppResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_5(ptr, lFlags, ppResponseHandler))
    fun QueryObjectSink(lFlags: Int, ppResponseHandler: CValuesRef<*>?): Int = memScoped { QueryObjectSink(lFlags, ppResponseHandler?.getPointer(this)) }
    fun GetObject(strObjectPath: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppObject: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_6(ptr, strObjectPath, lFlags, pCtx, ppObject, ppCallResult))
    fun GetObject(strObjectPath: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppObject: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { GetObject(strObjectPath?.getPointer(this), lFlags, pCtx?.getPointer(this), ppObject?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun GetObjectAsync(strObjectPath: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_7(ptr, strObjectPath, lFlags, pCtx, pResponseHandler))
    fun GetObjectAsync(strObjectPath: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { GetObjectAsync(strObjectPath?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun PutClass(pObject: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_8(ptr, pObject, lFlags, pCtx, ppCallResult))
    fun PutClass(pObject: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { PutClass(pObject?.getPointer(this), lFlags, pCtx?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun PutClassAsync(pObject: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_9(ptr, pObject, lFlags, pCtx, pResponseHandler))
    fun PutClassAsync(pObject: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { PutClassAsync(pObject?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun DeleteClass(strClass: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_10(ptr, strClass, lFlags, pCtx, ppCallResult))
    fun DeleteClass(strClass: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { DeleteClass(strClass?.getPointer(this), lFlags, pCtx?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun DeleteClassAsync(strClass: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_11(ptr, strClass, lFlags, pCtx, pResponseHandler))
    fun DeleteClassAsync(strClass: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { DeleteClassAsync(strClass?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun CreateClassEnum(strSuperclass: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIWbemServices_12(ptr, strSuperclass, lFlags, pCtx, ppEnum))
    fun CreateClassEnum(strSuperclass: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { CreateClassEnum(strSuperclass?.getPointer(this), lFlags, pCtx?.getPointer(this), ppEnum?.getPointer(this)) }
    fun CreateClassEnumAsync(strSuperclass: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_13(ptr, strSuperclass, lFlags, pCtx, pResponseHandler))
    fun CreateClassEnumAsync(strSuperclass: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { CreateClassEnumAsync(strSuperclass?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun PutInstance(pInst: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_14(ptr, pInst, lFlags, pCtx, ppCallResult))
    fun PutInstance(pInst: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { PutInstance(pInst?.getPointer(this), lFlags, pCtx?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun PutInstanceAsync(pInst: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_15(ptr, pInst, lFlags, pCtx, pResponseHandler))
    fun PutInstanceAsync(pInst: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { PutInstanceAsync(pInst?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun DeleteInstance(strObjectPath: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_16(ptr, strObjectPath, lFlags, pCtx, ppCallResult))
    fun DeleteInstance(strObjectPath: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { DeleteInstance(strObjectPath?.getPointer(this), lFlags, pCtx?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun DeleteInstanceAsync(strObjectPath: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_17(ptr, strObjectPath, lFlags, pCtx, pResponseHandler))
    fun DeleteInstanceAsync(strObjectPath: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { DeleteInstanceAsync(strObjectPath?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun CreateInstanceEnum(strFilter: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIWbemServices_18(ptr, strFilter, lFlags, pCtx, ppEnum))
    fun CreateInstanceEnum(strFilter: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { CreateInstanceEnum(strFilter?.getPointer(this), lFlags, pCtx?.getPointer(this), ppEnum?.getPointer(this)) }
    fun CreateInstanceEnumAsync(strFilter: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_19(ptr, strFilter, lFlags, pCtx, pResponseHandler))
    fun CreateInstanceEnumAsync(strFilter: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { CreateInstanceEnumAsync(strFilter?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun ExecQuery(strQueryLanguage: CPointer<*>?, strQuery: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIWbemServices_20(ptr, strQueryLanguage, strQuery, lFlags, pCtx, ppEnum))
    fun ExecQuery(strQueryLanguage: CValuesRef<*>?, strQuery: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { ExecQuery(strQueryLanguage?.getPointer(this), strQuery?.getPointer(this), lFlags, pCtx?.getPointer(this), ppEnum?.getPointer(this)) }
    fun ExecQueryAsync(strQueryLanguage: CPointer<*>?, strQuery: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_21(ptr, strQueryLanguage, strQuery, lFlags, pCtx, pResponseHandler))
    fun ExecQueryAsync(strQueryLanguage: CValuesRef<*>?, strQuery: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { ExecQueryAsync(strQueryLanguage?.getPointer(this), strQuery?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun ExecNotificationQuery(strQueryLanguage: CPointer<*>?, strQuery: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIWbemServices_22(ptr, strQueryLanguage, strQuery, lFlags, pCtx, ppEnum))
    fun ExecNotificationQuery(strQueryLanguage: CValuesRef<*>?, strQuery: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { ExecNotificationQuery(strQueryLanguage?.getPointer(this), strQuery?.getPointer(this), lFlags, pCtx?.getPointer(this), ppEnum?.getPointer(this)) }
    fun ExecNotificationQueryAsync(strQueryLanguage: CPointer<*>?, strQuery: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_23(ptr, strQueryLanguage, strQuery, lFlags, pCtx, pResponseHandler))
    fun ExecNotificationQueryAsync(strQueryLanguage: CValuesRef<*>?, strQuery: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { ExecNotificationQueryAsync(strQueryLanguage?.getPointer(this), strQuery?.getPointer(this), lFlags, pCtx?.getPointer(this), pResponseHandler?.getPointer(this)) }
    fun ExecMethod(strObjectPath: CPointer<*>?, strMethodName: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pInParams: CPointer<*>?, ppOutParams: CPointer<*>?, ppCallResult: CPointer<*>?): Int = checkHresult(abiIWbemServices_24(ptr, strObjectPath, strMethodName, lFlags, pCtx, pInParams, ppOutParams, ppCallResult))
    fun ExecMethod(strObjectPath: CValuesRef<*>?, strMethodName: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pInParams: CValuesRef<*>?, ppOutParams: CValuesRef<*>?, ppCallResult: CValuesRef<*>?): Int = memScoped { ExecMethod(strObjectPath?.getPointer(this), strMethodName?.getPointer(this), lFlags, pCtx?.getPointer(this), pInParams?.getPointer(this), ppOutParams?.getPointer(this), ppCallResult?.getPointer(this)) }
    fun ExecMethodAsync(strObjectPath: CPointer<*>?, strMethodName: CPointer<*>?, lFlags: Int, pCtx: CPointer<*>?, pInParams: CPointer<*>?, pResponseHandler: CPointer<*>?): Int = checkHresult(abiIWbemServices_25(ptr, strObjectPath, strMethodName, lFlags, pCtx, pInParams, pResponseHandler))
    fun ExecMethodAsync(strObjectPath: CValuesRef<*>?, strMethodName: CValuesRef<*>?, lFlags: Int, pCtx: CValuesRef<*>?, pInParams: CValuesRef<*>?, pResponseHandler: CValuesRef<*>?): Int = memScoped { ExecMethodAsync(strObjectPath?.getPointer(this), strMethodName?.getPointer(this), lFlags, pCtx?.getPointer(this), pInParams?.getPointer(this), pResponseHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9556dc99u, 0x828cu, 0x11cfu, 0xa37e00aa003240c7uL)
    }
}

interface IWbemServicesImpl {
    fun OpenNamespace(strNamespace: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppWorkingNamespace: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun CancelAsyncCall(pSink: COpaquePointer?): Int
    fun QueryObjectSink(lFlags: Int, ppResponseHandler: COpaquePointer?): Int
    fun GetObject(strObjectPath: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppObject: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun GetObjectAsync(strObjectPath: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun PutClass(pObject: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun PutClassAsync(pObject: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun DeleteClass(strClass: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun DeleteClassAsync(strClass: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun CreateClassEnum(strSuperclass: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun CreateClassEnumAsync(strSuperclass: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun PutInstance(pInst: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun PutInstanceAsync(pInst: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun DeleteInstance(strObjectPath: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun DeleteInstanceAsync(strObjectPath: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun CreateInstanceEnum(strFilter: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun CreateInstanceEnumAsync(strFilter: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun ExecQuery(strQueryLanguage: COpaquePointer?, strQuery: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun ExecQueryAsync(strQueryLanguage: COpaquePointer?, strQuery: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun ExecNotificationQuery(strQueryLanguage: COpaquePointer?, strQuery: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun ExecNotificationQueryAsync(strQueryLanguage: COpaquePointer?, strQuery: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pResponseHandler: COpaquePointer?): Int
    fun ExecMethod(strObjectPath: COpaquePointer?, strMethodName: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pInParams: COpaquePointer?, ppOutParams: COpaquePointer?, ppCallResult: COpaquePointer?): Int
    fun ExecMethodAsync(strObjectPath: COpaquePointer?, strMethodName: COpaquePointer?, lFlags: Int, pCtx: COpaquePointer?, pInParams: COpaquePointer?, pResponseHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9556dc99u, 0x828cu, 0x11cfu, 0xa37e00aa003240c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9556dc99u, 0x828cu, 0x11cfu, 0xa37e00aa003240c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).OpenNamespace(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).CancelAsyncCall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).QueryObjectSink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).GetObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).GetObjectAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).PutClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).PutClassAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).DeleteClass(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).DeleteClassAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).CreateClassEnum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).CreateClassEnumAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).PutInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).PutInstanceAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).DeleteInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).DeleteInstanceAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).CreateInstanceEnum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).CreateInstanceEnumAsync(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecQueryAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecNotificationQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecNotificationQueryAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecMethod(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWbemServicesImpl).ExecMethodAsync(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWbemShutdown_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IWbemShutdown(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Shutdown(uReason: Int, uMaxMilliseconds: UInt, pCtx: CPointer<*>?): Int = checkHresult(abiIWbemShutdown_3(ptr, uReason, uMaxMilliseconds, pCtx))
    fun Shutdown(uReason: Int, uMaxMilliseconds: UInt, pCtx: CValuesRef<*>?): Int = memScoped { Shutdown(uReason, uMaxMilliseconds, pCtx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7b31df9u, 0xd515u, 0x11d3u, 0xa11c00105a1f515auL)
    }
}

interface IWbemShutdownImpl {
    fun Shutdown(uReason: Int, uMaxMilliseconds: UInt, pCtx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7b31df9u, 0xd515u, 0x11d3u, 0xa11c00105a1f515auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7b31df9u, 0xd515u, 0x11d3u, 0xa11c00105a1f515auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWbemShutdownImpl).Shutdown(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWbemStatusCodeText_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2, address(a3))

private fun abiIWbemStatusCodeText_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2, address(a3))

open class IWbemStatusCodeText(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetErrorCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: CPointer<*>?): Int = checkHresult(abiIWbemStatusCodeText_3(ptr, hRes, LocaleId, lFlags, MessageText))
    fun GetErrorCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: CValuesRef<*>?): Int = memScoped { GetErrorCodeText(hRes, LocaleId, lFlags, MessageText?.getPointer(this)) }
    fun GetFacilityCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: CPointer<*>?): Int = checkHresult(abiIWbemStatusCodeText_4(ptr, hRes, LocaleId, lFlags, MessageText))
    fun GetFacilityCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: CValuesRef<*>?): Int = memScoped { GetFacilityCodeText(hRes, LocaleId, lFlags, MessageText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb87e1bcu, 0x3233u, 0x11d2u, 0xaec900c04fb68820uL)
    }
}

interface IWbemStatusCodeTextImpl {
    fun GetErrorCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: COpaquePointer?): Int
    fun GetFacilityCodeText(hRes: Int, LocaleId: UInt, lFlags: Int, MessageText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb87e1bcu, 0x3233u, 0x11d2u, 0xaec900c04fb68820uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb87e1bcu, 0x3233u, 0x11d2u, 0xaec900c04fb68820uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWbemStatusCodeTextImpl).GetErrorCodeText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWbemStatusCodeTextImpl).GetFacilityCodeText(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWbemTransport_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWbemTransport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(): Int = checkHresult(abiIWbemTransport_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x553fe584u, 0x2156u, 0x11d0u, 0xb6ae00aa003240c7uL)
    }
}

interface IWbemTransportImpl {
    fun Initialize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x553fe584u, 0x2156u, 0x11d0u, 0xb6ae00aa003240c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x553fe584u, 0x2156u, 0x11d0u, 0xb6ae00aa003240c7uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWbemTransportImpl).Initialize() } },
            ))
        }
    }
}

private fun abiIWbemUnboundObjectSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IWbemUnboundObjectSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IndicateToConsumer(pLogicalConsumer: CPointer<*>?, lNumObjects: Int, apObjects: CPointer<*>?): Int = checkHresult(abiIWbemUnboundObjectSink_3(ptr, pLogicalConsumer, lNumObjects, apObjects))
    fun IndicateToConsumer(pLogicalConsumer: CValuesRef<*>?, lNumObjects: Int, apObjects: CValuesRef<*>?): Int = memScoped { IndicateToConsumer(pLogicalConsumer?.getPointer(this), lNumObjects, apObjects?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe246107bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)
    }
}

interface IWbemUnboundObjectSinkImpl {
    fun IndicateToConsumer(pLogicalConsumer: COpaquePointer?, lNumObjects: Int, apObjects: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe246107bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe246107bu, 0xb06eu, 0x11d0u, 0xad6100c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWbemUnboundObjectSinkImpl).IndicateToConsumer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWbemUnsecuredApartment_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IWbemUnsecuredApartment(ptr: COpaquePointer) : IUnsecuredApartment(ptr) {
    fun CreateSinkStub(pSink: CPointer<*>?, dwFlags: UInt, wszReserved: CPointer<*>?, ppStub: CPointer<*>?): Int = checkHresult(abiIWbemUnsecuredApartment_4(ptr, pSink, dwFlags, wszReserved, ppStub))
    fun CreateSinkStub(pSink: CValuesRef<*>?, dwFlags: UInt, wszReserved: CValuesRef<*>?, ppStub: CValuesRef<*>?): Int = memScoped { CreateSinkStub(pSink?.getPointer(this), dwFlags, wszReserved?.getPointer(this), ppStub?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31739d04u, 0x3471u, 0x4cf4u, 0x9a7c57a44ae71956uL)
    }
}

interface IWbemUnsecuredApartmentImpl : IUnsecuredApartmentImpl {
    fun CreateSinkStub(pSink: COpaquePointer?, dwFlags: UInt, wszReserved: COpaquePointer?, ppStub: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31739d04u, 0x3471u, 0x4cf4u, 0x9a7c57a44ae71956uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31739d04u, 0x3471u, 0x4cf4u, 0x9a7c57a44ae71956uL), guidOf(0x1cfaba8cu, 0x1523u, 0x11d1u, 0xad7900c04fd8fdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWbemUnsecuredApartmentImpl).CreateObjectStub(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWbemUnsecuredApartmentImpl).CreateSinkStub(a0, a1, a2, a3) } },
            ))
        }
    }
}

class MI_Application(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_ApplicationFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var NewSession: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var NewHostedProvider: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var NewInstance: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var NewDestinationOptions: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var NewOperationOptions: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var NewSubscriptionDeliveryOptions: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var NewSerializer: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var NewDeserializer: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var NewInstanceFromClass: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var NewClass: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
}

class MI_Array(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ArrayField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Array get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_BooleanA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_BooleanAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_BooleanA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_BooleanField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

typealias MI_CallbackMode = Int

const val MI_CALLBACKMODE_REPORT: Int = 0

const val MI_CALLBACKMODE_INQUIRE: Int = 1

const val MI_CALLBACKMODE_IGNORE: Int = 2

typealias MI_CancellationReason = Int

const val MI_REASON_NONE: Int = 0

const val MI_REASON_TIMEOUT: Int = 1

const val MI_REASON_SHUTDOWN: Int = 2

const val MI_REASON_SERVICESTOP: Int = 3

class MI_Char16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Char16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Char16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Char16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_Class(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var classDecl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var namespaceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var serverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val reserved: CPointer<LongVar> get() = arrayMemberAt(32L)
}

class MI_ClassDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var numProperties: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var superClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var superClassDecl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var methods: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var numMethods: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var schema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var providerFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var owningClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class MI_ClassFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var GetClassNameA: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetNameSpace: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var GetServerName: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetElementCount: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetElement: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var GetElementAt: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var GetClassQualifierSet: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var GetMethodCount: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var GetMethodAt: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var GetMethod: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var GetParentClassName: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var GetParentClass: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var Delete: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var Clone: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
}

class MI_ClientFT_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var applicationFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sessionFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var operationFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hostedProviderFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var serializerFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var deserializerFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var subscribeDeliveryOptionsFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var destinationOptionsFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var operationOptionsFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var utilitiesFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class MI_ConstBooleanA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstBooleanAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstBooleanA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstBooleanField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class MI_ConstChar16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstChar16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstChar16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstChar16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_ConstDatetimeA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstDatetimeAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstDatetimeA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstDatetimeField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val value: MI_Datetime get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(37L).value
        set(value) {
            memberAt<UByteVar>(37L).value = value
        }
}

class MI_ConstInstanceA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstInstanceAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstInstanceA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstInstanceField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstReal32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstReal32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstReal32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstReal32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_ConstReal64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstReal64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstReal64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstReal64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstReferenceA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstReferenceAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstReferenceA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstReferenceField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstSint16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstSint16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstSint16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstSint16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_ConstSint32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstSint32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstSint32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstSint32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_ConstSint64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstSint64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstSint64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstSint64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstSint8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstSint8AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstSint8A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstSint8Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class MI_ConstStringA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstStringAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstStringA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstStringField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstUint16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstUint16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstUint16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstUint16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_ConstUint32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstUint32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstUint32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstUint32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_ConstUint64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstUint64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstUint64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstUint64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ConstUint8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ConstUint8AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ConstUint8A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ConstUint8Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class MI_Context(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val reserved: CPointer<LongVar> get() = arrayMemberAt(8L)
}

class MI_ContextFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var PostResult: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var PostInstance: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var PostIndication: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ConstructInstance: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ConstructParameters: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var NewInstance: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var NewDynamicInstance: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var NewParameters: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var Canceled: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var GetLocale: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var RegisterCancel: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var RequestUnload: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var RefuseUnload: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var GetLocalSession: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var SetStringOption: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var GetStringOption: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var GetNumberOption: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var GetCustomOption: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
    var GetCustomOptionCount: Long
        get() = memberAt<LongVar>(144L).value
        set(value) {
            memberAt<LongVar>(144L).value = value
        }
    var GetCustomOptionAt: Long
        get() = memberAt<LongVar>(152L).value
        set(value) {
            memberAt<LongVar>(152L).value = value
        }
    var WriteMessage: Long
        get() = memberAt<LongVar>(160L).value
        set(value) {
            memberAt<LongVar>(160L).value = value
        }
    var WriteProgress: Long
        get() = memberAt<LongVar>(168L).value
        set(value) {
            memberAt<LongVar>(168L).value = value
        }
    var WriteStreamParameter: Long
        get() = memberAt<LongVar>(176L).value
        set(value) {
            memberAt<LongVar>(176L).value = value
        }
    var WriteCimError: Long
        get() = memberAt<LongVar>(184L).value
        set(value) {
            memberAt<LongVar>(184L).value = value
        }
    var PromptUser: Long
        get() = memberAt<LongVar>(192L).value
        set(value) {
            memberAt<LongVar>(192L).value = value
        }
    var ShouldProcess: Long
        get() = memberAt<LongVar>(200L).value
        set(value) {
            memberAt<LongVar>(200L).value = value
        }
    var ShouldContinue: Long
        get() = memberAt<LongVar>(208L).value
        set(value) {
            memberAt<LongVar>(208L).value = value
        }
    var PostError: Long
        get() = memberAt<LongVar>(216L).value
        set(value) {
            memberAt<LongVar>(216L).value = value
        }
    var PostCimError: Long
        get() = memberAt<LongVar>(224L).value
        set(value) {
            memberAt<LongVar>(224L).value = value
        }
    var WriteError: Long
        get() = memberAt<LongVar>(232L).value
        set(value) {
            memberAt<LongVar>(232L).value = value
        }
}

class MI_Datetime(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        val timestamp: MI_Timestamp get() = memberAt(0L)
        val interval: MI_Interval get() = memberAt(0L)
    }

    var isTimestamp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(4L)
}

class MI_DatetimeA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_DatetimeAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_DatetimeA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_DatetimeField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val value: MI_Datetime get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(37L).value
        set(value) {
            memberAt<UByteVar>(37L).value = value
        }
}

class MI_Deserializer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_DeserializerFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var DeserializeClass: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Class_GetClassName: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var Class_GetParentClassName: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var DeserializeInstance: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var Instance_GetClassName: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class MI_DestinationOptions(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_DestinationOptionsFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Delete: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SetString: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SetNumber: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var AddCredentials: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetString: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var GetNumber: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var GetOptionCount: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var GetOptionAt: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var GetOption: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var GetCredentialsCount: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var GetCredentialsAt: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var GetCredentialsPasswordAt: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var Clone: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var SetInterval: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var GetInterval: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
}

typealias MI_DestinationOptions_ImpersonationType = Int

const val MI_DestinationOptions_ImpersonationType_Default: Int = 0

const val MI_DestinationOptions_ImpersonationType_None: Int = 1

const val MI_DestinationOptions_ImpersonationType_Identify: Int = 2

const val MI_DestinationOptions_ImpersonationType_Impersonate: Int = 3

const val MI_DestinationOptions_ImpersonationType_Delegate: Int = 4

typealias MI_ErrorCategory = Int

const val MI_ERRORCATEGORY_NOT_SPECIFIED: Int = 0

const val MI_ERRORCATEGORY_OPEN_ERROR: Int = 1

const val MI_ERRORCATEGORY_CLOS_EERROR: Int = 2

const val MI_ERRORCATEGORY_DEVICE_ERROR: Int = 3

const val MI_ERRORCATEGORY_DEADLOCK_DETECTED: Int = 4

const val MI_ERRORCATEGORY_INVALID_ARGUMENT: Int = 5

const val MI_ERRORCATEGORY_INVALID_DATA: Int = 6

const val MI_ERRORCATEGORY_INVALID_OPERATION: Int = 7

const val MI_ERRORCATEGORY_INVALID_RESULT: Int = 8

const val MI_ERRORCATEGORY_INVALID_TYPE: Int = 9

const val MI_ERRORCATEGORY_METADATA_ERROR: Int = 10

const val MI_ERRORCATEGORY_NOT_IMPLEMENTED: Int = 11

const val MI_ERRORCATEGORY_NOT_INSTALLED: Int = 12

const val MI_ERRORCATEGORY_OBJECT_NOT_FOUND: Int = 13

const val MI_ERRORCATEGORY_OPERATION_STOPPED: Int = 14

const val MI_ERRORCATEGORY_OPERATION_TIMEOUT: Int = 15

const val MI_ERRORCATEGORY_SYNTAX_ERROR: Int = 16

const val MI_ERRORCATEGORY_PARSER_ERROR: Int = 17

const val MI_ERRORCATEGORY_ACCESS_DENIED: Int = 18

const val MI_ERRORCATEGORY_RESOURCE_BUSY: Int = 19

const val MI_ERRORCATEGORY_RESOURCE_EXISTS: Int = 20

const val MI_ERRORCATEGORY_RESOURCE_UNAVAILABLE: Int = 21

const val MI_ERRORCATEGORY_READ_ERROR: Int = 22

const val MI_ERRORCATEGORY_WRITE_ERROR: Int = 23

const val MI_ERRORCATEGORY_FROM_STDERR: Int = 24

const val MI_ERRORCATEGORY_SECURITY_ERROR: Int = 25

const val MI_ERRORCATEGORY_PROTOCOL_ERROR: Int = 26

const val MI_ERRORCATEGORY_CONNECTION_ERROR: Int = 27

const val MI_ERRORCATEGORY_AUTHENTICATION_ERROR: Int = 28

const val MI_ERRORCATEGORY_LIMITS_EXCEEDED: Int = 29

const val MI_ERRORCATEGORY_QUOTA_EXCEEDED: Int = 30

const val MI_ERRORCATEGORY_NOT_ENABLED: Int = 31

class MI_FeatureDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MI_Filter(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val reserved: CPointer<LongVar> get() = arrayMemberAt(8L)
}

class MI_FilterFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Evaluate: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetExpression: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_HostedProvider(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_HostedProviderFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetApplication: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_Instance(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var classDecl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var serverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nameSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val reserved: CPointer<LongVar> get() = arrayMemberAt(32L)
}

class MI_InstanceA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_InstanceAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_InstanceA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_InstanceExFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val parent: MI_InstanceFT get() = memberAt(0L)
    var Normalize: Long
        get() = memberAt<LongVar>(144L).value
        set(value) {
            memberAt<LongVar>(144L).value = value
        }
}

class MI_InstanceFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var Clone: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Destruct: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Delete: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var IsA: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetClassNameA: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var SetNameSpace: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var GetNameSpace: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var GetElementCount: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var AddElement: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var SetElement: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var SetElementAt: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var GetElement: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var GetElementAt: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var ClearElement: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var ClearElementAt: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var GetServerName: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var SetServerName: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var GetClass: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
}

class MI_InstanceField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_Interval(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var days: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hours: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var minutes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var seconds: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var microseconds: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var __padding1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var __padding2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var __padding3: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias MI_LocaleType = Int

const val MI_LOCALE_TYPE_REQUESTED_UI: Int = 0

const val MI_LOCALE_TYPE_REQUESTED_DATA: Int = 1

const val MI_LOCALE_TYPE_CLOSEST_UI: Int = 2

const val MI_LOCALE_TYPE_CLOSEST_DATA: Int = 3

class MI_MethodDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var parameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var numParameters: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var returnType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var origin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var propagator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var schema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var function: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class MI_Module(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var generatorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var charSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var schemaDecl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Load: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Unload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dynamicProviderFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias MI_Module_Self = Long

class MI_ObjectDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var numProperties: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class MI_Operation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias MI_OperationCallback_ResponseType = Int

const val MI_OperationCallback_ResponseType_No: Int = 0

const val MI_OperationCallback_ResponseType_Yes: Int = 1

const val MI_OperationCallback_ResponseType_NoToAll: Int = 2

const val MI_OperationCallback_ResponseType_YesToAll: Int = 3

class MI_OperationCallbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var callbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var promptUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var writeError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var writeMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var writeProgress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var instanceResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var indicationResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var classResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var streamedParameterResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class MI_OperationFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Cancel: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var GetSession: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetInstance: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetIndication: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var GetClass: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class MI_OperationOptions(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_OperationOptionsFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var Delete: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SetString: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SetNumber: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var SetCustomOption: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var GetString: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var GetNumber: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var GetOptionCount: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var GetOptionAt: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var GetOption: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var GetEnabledChannels: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var Clone: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var SetInterval: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var GetInterval: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
}

class MI_ParameterDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var className: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var subscript: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var offset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class MI_ParameterSet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_ParameterSetFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var GetMethodReturnType: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetParameterCount: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var GetParameterAt: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetParameter: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias MI_PromptType = Int

const val MI_PROMPTTYPE_NORMAL: Int = 0

const val MI_PROMPTTYPE_CRITICAL: Int = 1

class MI_PropertyDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var qualifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numQualifiers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var className: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var subscript: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var offset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var origin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var propagator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class MI_PropertySet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val reserved: CPointer<LongVar> get() = arrayMemberAt(8L)
}

class MI_PropertySetFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var GetElementCount: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var ContainsElement: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AddElement: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var GetElementAt: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var Clear: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var Destruct: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var Delete: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var Clone: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

typealias MI_ProviderArchitecture = Int

const val MI_PROVIDER_ARCHITECTURE_32BIT: Int = 0

const val MI_PROVIDER_ARCHITECTURE_64BIT: Int = 1

class MI_ProviderFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Load: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Unload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var EnumerateInstances: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CreateInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ModifyInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DeleteInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var AssociatorInstances: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ReferenceInstances: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var EnableIndications: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DisableIndications: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Subscribe: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Unsubscribe: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Invoke: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class MI_Qualifier(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var flavor: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_QualifierDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var scope: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var flavor: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var subscript: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MI_QualifierSet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_QualifierSetFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GetQualifierCount: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetQualifierAt: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var GetQualifier: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class MI_Real32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Real32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Real32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Real32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_Real64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Real64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Real64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Real64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_ReferenceA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_ReferenceAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_ReferenceA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_ReferenceField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

typealias MI_Result = Int

const val MI_RESULT_OK: Int = 0

const val MI_RESULT_FAILED: Int = 1

const val MI_RESULT_ACCESS_DENIED: Int = 2

const val MI_RESULT_INVALID_NAMESPACE: Int = 3

const val MI_RESULT_INVALID_PARAMETER: Int = 4

const val MI_RESULT_INVALID_CLASS: Int = 5

const val MI_RESULT_NOT_FOUND: Int = 6

const val MI_RESULT_NOT_SUPPORTED: Int = 7

const val MI_RESULT_CLASS_HAS_CHILDREN: Int = 8

const val MI_RESULT_CLASS_HAS_INSTANCES: Int = 9

const val MI_RESULT_INVALID_SUPERCLASS: Int = 10

const val MI_RESULT_ALREADY_EXISTS: Int = 11

const val MI_RESULT_NO_SUCH_PROPERTY: Int = 12

const val MI_RESULT_TYPE_MISMATCH: Int = 13

const val MI_RESULT_QUERY_LANGUAGE_NOT_SUPPORTED: Int = 14

const val MI_RESULT_INVALID_QUERY: Int = 15

const val MI_RESULT_METHOD_NOT_AVAILABLE: Int = 16

const val MI_RESULT_METHOD_NOT_FOUND: Int = 17

const val MI_RESULT_NAMESPACE_NOT_EMPTY: Int = 20

const val MI_RESULT_INVALID_ENUMERATION_CONTEXT: Int = 21

const val MI_RESULT_INVALID_OPERATION_TIMEOUT: Int = 22

const val MI_RESULT_PULL_HAS_BEEN_ABANDONED: Int = 23

const val MI_RESULT_PULL_CANNOT_BE_ABANDONED: Int = 24

const val MI_RESULT_FILTERED_ENUMERATION_NOT_SUPPORTED: Int = 25

const val MI_RESULT_CONTINUATION_ON_ERROR_NOT_SUPPORTED: Int = 26

const val MI_RESULT_SERVER_LIMITS_EXCEEDED: Int = 27

const val MI_RESULT_SERVER_IS_SHUTTING_DOWN: Int = 28

class MI_SchemaDecl(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var qualifierDecls: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var numQualifierDecls: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var classDecls: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var numClassDecls: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MI_Serializer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_SerializerFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SerializeClass: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SerializeInstance: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class MI_Server(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var serverFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var contextFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var instanceFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var propertySetFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var filterFT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MI_ServerFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GetVersion: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetSystemName: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_Session(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_SessionCallbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var callbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var writeMessage: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var writeError: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class MI_SessionFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Close: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var GetApplication: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var GetInstance: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ModifyInstance: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var CreateInstance: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var DeleteInstance: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var Invoke: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var EnumerateInstances: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var QueryInstances: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var AssociatorInstances: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var ReferenceInstances: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var Subscribe: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var GetClass: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var EnumerateClasses: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var TestConnection: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
}

class MI_Sint16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Sint16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Sint16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Sint16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_Sint32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Sint32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Sint32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Sint32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_Sint64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Sint64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Sint64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Sint64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_Sint8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Sint8AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Sint8A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Sint8Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class MI_StringA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_StringAField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_StringA get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_StringField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_SubscriptionDeliveryOptions(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var reserved1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var reserved2: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_SubscriptionDeliveryOptionsFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var SetString: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SetNumber: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SetDateTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var SetInterval: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var AddCredentials: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var Delete: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var GetString: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var GetNumber: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var GetDateTime: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var GetInterval: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var GetOptionCount: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var GetOptionAt: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var GetOption: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var GetCredentialsCount: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var GetCredentialsAt: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var GetCredentialsPasswordAt: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var Clone: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
}

typealias MI_SubscriptionDeliveryType = Int

const val MI_SubscriptionDeliveryType_Pull: Int = 1

const val MI_SubscriptionDeliveryType_Push: Int = 2

class MI_Timestamp(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var year: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var month: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var day: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hour: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var minute: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var second: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var microseconds: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var utc: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias MI_Type = Int

const val MI_BOOLEAN: Int = 0

const val MI_UINT8: Int = 1

const val MI_SINT8: Int = 2

const val MI_UINT16: Int = 3

const val MI_SINT16: Int = 4

const val MI_UINT32: Int = 5

const val MI_SINT32: Int = 6

const val MI_UINT64: Int = 7

const val MI_SINT64: Int = 8

const val MI_REAL32: Int = 9

const val MI_REAL64: Int = 10

const val MI_CHAR16: Int = 11

const val MI_DATETIME: Int = 12

const val MI_STRING: Int = 13

const val MI_REFERENCE: Int = 14

const val MI_INSTANCE: Int = 15

const val MI_BOOLEANA: Int = 16

const val MI_UINT8A: Int = 17

const val MI_SINT8A: Int = 18

const val MI_UINT16A: Int = 19

const val MI_SINT16A: Int = 20

const val MI_UINT32A: Int = 21

const val MI_SINT32A: Int = 22

const val MI_UINT64A: Int = 23

const val MI_SINT64A: Int = 24

const val MI_REAL32A: Int = 25

const val MI_REAL64A: Int = 26

const val MI_CHAR16A: Int = 27

const val MI_DATETIMEA: Int = 28

const val MI_STRINGA: Int = 29

const val MI_REFERENCEA: Int = 30

const val MI_INSTANCEA: Int = 31

const val MI_ARRAY: Int = 16

class MI_Uint16A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Uint16AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Uint16A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Uint16Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var value: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class MI_Uint32A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Uint32AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Uint32A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Uint32Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class MI_Uint64A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Uint64AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Uint64A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Uint64Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class MI_Uint8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MI_Uint8AField(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val value: MI_Uint8A get() = memberAt(0L)
    var exists: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class MI_Uint8Field(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var value: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var exists: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class MI_UserCredentials(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _credentials_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val usernamePassword: MI_UsernamePasswordCreds get() = memberAt(0L)
        var certificateThumbprint: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var authenticationType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val credentials: _credentials_e__Union get() = memberAt(8L)
}

class MI_UsernamePasswordCreds(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MI_UtilitiesFT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MapErrorToMiErrorCategory: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CimErrorFromErrorCode: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MI_Value(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var boolean: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var uint8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var sint8: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var uint16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var sint16: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var uint32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sint32: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uint64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var sint64: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var real32: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var real64: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var char16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val datetime: MI_Datetime get() = memberAt(0L)
    var string: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var instance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var reference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val booleana: MI_BooleanA get() = memberAt(0L)
    val uint8a: MI_Uint8A get() = memberAt(0L)
    val sint8a: MI_Sint8A get() = memberAt(0L)
    val uint16a: MI_Uint16A get() = memberAt(0L)
    val sint16a: MI_Sint16A get() = memberAt(0L)
    val uint32a: MI_Uint32A get() = memberAt(0L)
    val sint32a: MI_Sint32A get() = memberAt(0L)
    val uint64a: MI_Uint64A get() = memberAt(0L)
    val sint64a: MI_Sint64A get() = memberAt(0L)
    val real32a: MI_Real32A get() = memberAt(0L)
    val real64a: MI_Real64A get() = memberAt(0L)
    val char16a: MI_Char16A get() = memberAt(0L)
    val datetimea: MI_DatetimeA get() = memberAt(0L)
    val stringa: MI_StringA get() = memberAt(0L)
    val referencea: MI_ReferenceA get() = memberAt(0L)
    val instancea: MI_InstanceA get() = memberAt(0L)
    val array: MI_Array get() = memberAt(0L)
}

val MofCompiler: CValue<GUID> get() = guidOf(0x6daf9757u, 0x2e37u, 0x11d2u, 0xaec900c04fb68820uL)

class SWbemAnalysisMatrix(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uMatrixType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_pszProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_uPropertyType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_uEntries: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var m_pValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_pbTruthTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SWbemAnalysisMatrixList(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uMatrixType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uNumMatrices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_pMatrices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SWbemAssocQueryInf(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uAnalysisType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uFeatureMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_pPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_pszPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_pszQueryText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var m_pszResultClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var m_pszAssocClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var m_pszRole: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var m_pszResultRole: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var m_pszRequiredQualifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var m_pszRequiredAssocQualifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

val SWbemDateTime: CValue<GUID> get() = guidOf(0x47dfbe54u, 0xcf76u, 0x11d3u, 0xb38f00105a1f473auL)

val SWbemEventSource: CValue<GUID> get() = guidOf(0x4b83d58u, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemLastError: CValue<GUID> get() = guidOf(0xc2feeeacu, 0xcfcdu, 0x11d1u, 0x8b0500600806d9b6uL)

val SWbemLocator: CValue<GUID> get() = guidOf(0x76a64158u, 0xcb41u, 0x11d1u, 0x8b0200600806d9b6uL)

val SWbemMethod: CValue<GUID> get() = guidOf(0x4b83d5bu, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemMethodSet: CValue<GUID> get() = guidOf(0x4b83d5au, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemNamedValue: CValue<GUID> get() = guidOf(0x4b83d60u, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemNamedValueSet: CValue<GUID> get() = guidOf(0x9aed384eu, 0xce8bu, 0x11d1u, 0x8b0500600806d9b6uL)

val SWbemObject: CValue<GUID> get() = guidOf(0x4b83d62u, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemObjectEx: CValue<GUID> get() = guidOf(0xd6bdafb2u, 0x9435u, 0x491fu, 0xbb876aa0f0bc31a2uL)

val SWbemObjectPath: CValue<GUID> get() = guidOf(0x5791bc26u, 0xce9cu, 0x11d1u, 0x97bf0000f81e849cuL)

val SWbemObjectSet: CValue<GUID> get() = guidOf(0x4b83d61u, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemPrivilege: CValue<GUID> get() = guidOf(0x26ee67bcu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)

val SWbemPrivilegeSet: CValue<GUID> get() = guidOf(0x26ee67beu, 0x5804u, 0x11d2u, 0x8b4a00600806d9b6uL)

val SWbemProperty: CValue<GUID> get() = guidOf(0x4b83d5du, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemPropertySet: CValue<GUID> get() = guidOf(0x4b83d5cu, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemQualifier: CValue<GUID> get() = guidOf(0x4b83d5fu, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemQualifierSet: CValue<GUID> get() = guidOf(0x4b83d5eu, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

class SWbemQueryQualifiedName(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uTokenType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uNameListSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_ppszNameList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_bArraysUsed: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var m_pbArrayElUsed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var m_puArrayIndex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

val SWbemRefreshableItem: CValue<GUID> get() = guidOf(0x8c6854bcu, 0xde4bu, 0x11d3u, 0xb39000105a1f473auL)

val SWbemRefresher: CValue<GUID> get() = guidOf(0xd269bf5cu, 0xd9c1u, 0x11d3u, 0xb38f00105a1f473auL)

class SWbemRpnConst(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var m_pszStrVal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_bBoolVal: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_lLongVal: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_uLongVal: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_dblVal: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var m_lVal64: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var m_uVal64: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class SWbemRpnEncodedQuery(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uTokenType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uParsedFeatureMask: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var m_uDetectedArraySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_puDetectedFeatures: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_uSelectListSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var m_ppSelectList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var m_uFromTargetType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var m_pszOptionalFromPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var m_uFromListSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var m_ppszFromList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var m_uWhereClauseSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var m_ppRpnWhereClause: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var m_dblWithinPolling: Double
        get() = memberAt<DoubleVar>(96L).value
        set(value) {
            memberAt<DoubleVar>(96L).value = value
        }
    var m_dblWithinWindow: Double
        get() = memberAt<DoubleVar>(104L).value
        set(value) {
            memberAt<DoubleVar>(104L).value = value
        }
    var m_uOrderByListSize: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var m_ppszOrderByList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var m_uOrderDirectionEl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class SWbemRpnQueryToken(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uTokenType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uSubexpressionShape: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_uOperator: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var m_pRightIdent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_pLeftIdent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_uConstApparentType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val m_Const: SWbemRpnConst get() = memberAt(40L)
    var m_uConst2ApparentType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val m_Const2: SWbemRpnConst get() = memberAt(56L)
    var m_pszRightFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var m_pszLeftFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class SWbemRpnTokenList(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var m_uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_uTokenType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_uNumTokens: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

val SWbemSecurity: CValue<GUID> get() = guidOf(0xb54d66e9u, 0x2287u, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemServices: CValue<GUID> get() = guidOf(0x4b83d63u, 0x21aeu, 0x11d2u, 0x8b3300600806d9b6uL)

val SWbemServicesEx: CValue<GUID> get() = guidOf(0x62e522dcu, 0x8cf3u, 0x40a8u, 0x8b2e37d595651e40uL)

val SWbemSink: CValue<GUID> get() = guidOf(0x75718c9au, 0xf029u, 0x11d1u, 0xa1ac00c04fb6c223uL)

val UnsecuredApartment: CValue<GUID> get() = guidOf(0x49bd2028u, 0x1523u, 0x11d1u, 0xad7900c04fd8fdffuL)

typealias WBEMSTATUS = Int

const val WBEM_NO_ERROR: Int = 0

const val WBEM_S_NO_ERROR: Int = 0

const val WBEM_S_SAME: Int = 0

const val WBEM_S_FALSE: Int = 1

const val WBEM_S_ALREADY_EXISTS: Int = 262145

const val WBEM_S_RESET_TO_DEFAULT: Int = 262146

const val WBEM_S_DIFFERENT: Int = 262147

const val WBEM_S_TIMEDOUT: Int = 262148

const val WBEM_S_NO_MORE_DATA: Int = 262149

const val WBEM_S_OPERATION_CANCELLED: Int = 262150

const val WBEM_S_PENDING: Int = 262151

const val WBEM_S_DUPLICATE_OBJECTS: Int = 262152

const val WBEM_S_ACCESS_DENIED: Int = 262153

const val WBEM_S_PARTIAL_RESULTS: Int = 262160

const val WBEM_S_SOURCE_NOT_AVAILABLE: Int = 262167

const val WBEM_E_FAILED: Int = -2147217407

const val WBEM_E_NOT_FOUND: Int = -2147217406

const val WBEM_E_ACCESS_DENIED: Int = -2147217405

const val WBEM_E_PROVIDER_FAILURE: Int = -2147217404

const val WBEM_E_TYPE_MISMATCH: Int = -2147217403

const val WBEM_E_OUT_OF_MEMORY: Int = -2147217402

const val WBEM_E_INVALID_CONTEXT: Int = -2147217401

const val WBEM_E_INVALID_PARAMETER: Int = -2147217400

const val WBEM_E_NOT_AVAILABLE: Int = -2147217399

const val WBEM_E_CRITICAL_ERROR: Int = -2147217398

const val WBEM_E_INVALID_STREAM: Int = -2147217397

const val WBEM_E_NOT_SUPPORTED: Int = -2147217396

const val WBEM_E_INVALID_SUPERCLASS: Int = -2147217395

const val WBEM_E_INVALID_NAMESPACE: Int = -2147217394

const val WBEM_E_INVALID_OBJECT: Int = -2147217393

const val WBEM_E_INVALID_CLASS: Int = -2147217392

const val WBEM_E_PROVIDER_NOT_FOUND: Int = -2147217391

const val WBEM_E_INVALID_PROVIDER_REGISTRATION: Int = -2147217390

const val WBEM_E_PROVIDER_LOAD_FAILURE: Int = -2147217389

const val WBEM_E_INITIALIZATION_FAILURE: Int = -2147217388

const val WBEM_E_TRANSPORT_FAILURE: Int = -2147217387

const val WBEM_E_INVALID_OPERATION: Int = -2147217386

const val WBEM_E_INVALID_QUERY: Int = -2147217385

const val WBEM_E_INVALID_QUERY_TYPE: Int = -2147217384

const val WBEM_E_ALREADY_EXISTS: Int = -2147217383

const val WBEM_E_OVERRIDE_NOT_ALLOWED: Int = -2147217382

const val WBEM_E_PROPAGATED_QUALIFIER: Int = -2147217381

const val WBEM_E_PROPAGATED_PROPERTY: Int = -2147217380

const val WBEM_E_UNEXPECTED: Int = -2147217379

const val WBEM_E_ILLEGAL_OPERATION: Int = -2147217378

const val WBEM_E_CANNOT_BE_KEY: Int = -2147217377

const val WBEM_E_INCOMPLETE_CLASS: Int = -2147217376

const val WBEM_E_INVALID_SYNTAX: Int = -2147217375

const val WBEM_E_NONDECORATED_OBJECT: Int = -2147217374

const val WBEM_E_READ_ONLY: Int = -2147217373

const val WBEM_E_PROVIDER_NOT_CAPABLE: Int = -2147217372

const val WBEM_E_CLASS_HAS_CHILDREN: Int = -2147217371

const val WBEM_E_CLASS_HAS_INSTANCES: Int = -2147217370

const val WBEM_E_QUERY_NOT_IMPLEMENTED: Int = -2147217369

const val WBEM_E_ILLEGAL_NULL: Int = -2147217368

const val WBEM_E_INVALID_QUALIFIER_TYPE: Int = -2147217367

const val WBEM_E_INVALID_PROPERTY_TYPE: Int = -2147217366

const val WBEM_E_VALUE_OUT_OF_RANGE: Int = -2147217365

const val WBEM_E_CANNOT_BE_SINGLETON: Int = -2147217364

const val WBEM_E_INVALID_CIM_TYPE: Int = -2147217363

const val WBEM_E_INVALID_METHOD: Int = -2147217362

const val WBEM_E_INVALID_METHOD_PARAMETERS: Int = -2147217361

const val WBEM_E_SYSTEM_PROPERTY: Int = -2147217360

const val WBEM_E_INVALID_PROPERTY: Int = -2147217359

const val WBEM_E_CALL_CANCELLED: Int = -2147217358

const val WBEM_E_SHUTTING_DOWN: Int = -2147217357

const val WBEM_E_PROPAGATED_METHOD: Int = -2147217356

const val WBEM_E_UNSUPPORTED_PARAMETER: Int = -2147217355

const val WBEM_E_MISSING_PARAMETER_ID: Int = -2147217354

const val WBEM_E_INVALID_PARAMETER_ID: Int = -2147217353

const val WBEM_E_NONCONSECUTIVE_PARAMETER_IDS: Int = -2147217352

const val WBEM_E_PARAMETER_ID_ON_RETVAL: Int = -2147217351

const val WBEM_E_INVALID_OBJECT_PATH: Int = -2147217350

const val WBEM_E_OUT_OF_DISK_SPACE: Int = -2147217349

const val WBEM_E_BUFFER_TOO_SMALL: Int = -2147217348

const val WBEM_E_UNSUPPORTED_PUT_EXTENSION: Int = -2147217347

const val WBEM_E_UNKNOWN_OBJECT_TYPE: Int = -2147217346

const val WBEM_E_UNKNOWN_PACKET_TYPE: Int = -2147217345

const val WBEM_E_MARSHAL_VERSION_MISMATCH: Int = -2147217344

const val WBEM_E_MARSHAL_INVALID_SIGNATURE: Int = -2147217343

const val WBEM_E_INVALID_QUALIFIER: Int = -2147217342

const val WBEM_E_INVALID_DUPLICATE_PARAMETER: Int = -2147217341

const val WBEM_E_TOO_MUCH_DATA: Int = -2147217340

const val WBEM_E_SERVER_TOO_BUSY: Int = -2147217339

const val WBEM_E_INVALID_FLAVOR: Int = -2147217338

const val WBEM_E_CIRCULAR_REFERENCE: Int = -2147217337

const val WBEM_E_UNSUPPORTED_CLASS_UPDATE: Int = -2147217336

const val WBEM_E_CANNOT_CHANGE_KEY_INHERITANCE: Int = -2147217335

const val WBEM_E_CANNOT_CHANGE_INDEX_INHERITANCE: Int = -2147217328

const val WBEM_E_TOO_MANY_PROPERTIES: Int = -2147217327

const val WBEM_E_UPDATE_TYPE_MISMATCH: Int = -2147217326

const val WBEM_E_UPDATE_OVERRIDE_NOT_ALLOWED: Int = -2147217325

const val WBEM_E_UPDATE_PROPAGATED_METHOD: Int = -2147217324

const val WBEM_E_METHOD_NOT_IMPLEMENTED: Int = -2147217323

const val WBEM_E_METHOD_DISABLED: Int = -2147217322

const val WBEM_E_REFRESHER_BUSY: Int = -2147217321

const val WBEM_E_UNPARSABLE_QUERY: Int = -2147217320

const val WBEM_E_NOT_EVENT_CLASS: Int = -2147217319

const val WBEM_E_MISSING_GROUP_WITHIN: Int = -2147217318

const val WBEM_E_MISSING_AGGREGATION_LIST: Int = -2147217317

const val WBEM_E_PROPERTY_NOT_AN_OBJECT: Int = -2147217316

const val WBEM_E_AGGREGATING_BY_OBJECT: Int = -2147217315

const val WBEM_E_UNINTERPRETABLE_PROVIDER_QUERY: Int = -2147217313

const val WBEM_E_BACKUP_RESTORE_WINMGMT_RUNNING: Int = -2147217312

const val WBEM_E_QUEUE_OVERFLOW: Int = -2147217311

const val WBEM_E_PRIVILEGE_NOT_HELD: Int = -2147217310

const val WBEM_E_INVALID_OPERATOR: Int = -2147217309

const val WBEM_E_LOCAL_CREDENTIALS: Int = -2147217308

const val WBEM_E_CANNOT_BE_ABSTRACT: Int = -2147217307

const val WBEM_E_AMENDED_OBJECT: Int = -2147217306

const val WBEM_E_CLIENT_TOO_SLOW: Int = -2147217305

const val WBEM_E_NULL_SECURITY_DESCRIPTOR: Int = -2147217304

const val WBEM_E_TIMED_OUT: Int = -2147217303

const val WBEM_E_INVALID_ASSOCIATION: Int = -2147217302

const val WBEM_E_AMBIGUOUS_OPERATION: Int = -2147217301

const val WBEM_E_QUOTA_VIOLATION: Int = -2147217300

const val WBEM_E_RESERVED_001: Int = -2147217299

const val WBEM_E_RESERVED_002: Int = -2147217298

const val WBEM_E_UNSUPPORTED_LOCALE: Int = -2147217297

const val WBEM_E_HANDLE_OUT_OF_DATE: Int = -2147217296

const val WBEM_E_CONNECTION_FAILED: Int = -2147217295

const val WBEM_E_INVALID_HANDLE_REQUEST: Int = -2147217294

const val WBEM_E_PROPERTY_NAME_TOO_WIDE: Int = -2147217293

const val WBEM_E_CLASS_NAME_TOO_WIDE: Int = -2147217292

const val WBEM_E_METHOD_NAME_TOO_WIDE: Int = -2147217291

const val WBEM_E_QUALIFIER_NAME_TOO_WIDE: Int = -2147217290

const val WBEM_E_RERUN_COMMAND: Int = -2147217289

const val WBEM_E_DATABASE_VER_MISMATCH: Int = -2147217288

const val WBEM_E_VETO_DELETE: Int = -2147217287

const val WBEM_E_VETO_PUT: Int = -2147217286

const val WBEM_E_INVALID_LOCALE: Int = -2147217280

const val WBEM_E_PROVIDER_SUSPENDED: Int = -2147217279

const val WBEM_E_SYNCHRONIZATION_REQUIRED: Int = -2147217278

const val WBEM_E_NO_SCHEMA: Int = -2147217277

const val WBEM_E_PROVIDER_ALREADY_REGISTERED: Int = -2147217276

const val WBEM_E_PROVIDER_NOT_REGISTERED: Int = -2147217275

const val WBEM_E_FATAL_TRANSPORT_ERROR: Int = -2147217274

const val WBEM_E_ENCRYPTED_CONNECTION_REQUIRED: Int = -2147217273

const val WBEM_E_PROVIDER_TIMED_OUT: Int = -2147217272

const val WBEM_E_NO_KEY: Int = -2147217271

const val WBEM_E_PROVIDER_DISABLED: Int = -2147217270

const val WBEMESS_E_REGISTRATION_TOO_BROAD: Int = -2147213311

const val WBEMESS_E_REGISTRATION_TOO_PRECISE: Int = -2147213310

const val WBEMESS_E_AUTHZ_NOT_PRIVILEGED: Int = -2147213309

const val WBEMMOF_E_EXPECTED_QUALIFIER_NAME: Int = -2147205119

const val WBEMMOF_E_EXPECTED_SEMI: Int = -2147205118

const val WBEMMOF_E_EXPECTED_OPEN_BRACE: Int = -2147205117

const val WBEMMOF_E_EXPECTED_CLOSE_BRACE: Int = -2147205116

const val WBEMMOF_E_EXPECTED_CLOSE_BRACKET: Int = -2147205115

const val WBEMMOF_E_EXPECTED_CLOSE_PAREN: Int = -2147205114

const val WBEMMOF_E_ILLEGAL_CONSTANT_VALUE: Int = -2147205113

const val WBEMMOF_E_EXPECTED_TYPE_IDENTIFIER: Int = -2147205112

const val WBEMMOF_E_EXPECTED_OPEN_PAREN: Int = -2147205111

const val WBEMMOF_E_UNRECOGNIZED_TOKEN: Int = -2147205110

const val WBEMMOF_E_UNRECOGNIZED_TYPE: Int = -2147205109

const val WBEMMOF_E_EXPECTED_PROPERTY_NAME: Int = -2147205108

const val WBEMMOF_E_TYPEDEF_NOT_SUPPORTED: Int = -2147205107

const val WBEMMOF_E_UNEXPECTED_ALIAS: Int = -2147205106

const val WBEMMOF_E_UNEXPECTED_ARRAY_INIT: Int = -2147205105

const val WBEMMOF_E_INVALID_AMENDMENT_SYNTAX: Int = -2147205104

const val WBEMMOF_E_INVALID_DUPLICATE_AMENDMENT: Int = -2147205103

const val WBEMMOF_E_INVALID_PRAGMA: Int = -2147205102

const val WBEMMOF_E_INVALID_NAMESPACE_SYNTAX: Int = -2147205101

const val WBEMMOF_E_EXPECTED_CLASS_NAME: Int = -2147205100

const val WBEMMOF_E_TYPE_MISMATCH: Int = -2147205099

const val WBEMMOF_E_EXPECTED_ALIAS_NAME: Int = -2147205098

const val WBEMMOF_E_INVALID_CLASS_DECLARATION: Int = -2147205097

const val WBEMMOF_E_INVALID_INSTANCE_DECLARATION: Int = -2147205096

const val WBEMMOF_E_EXPECTED_DOLLAR: Int = -2147205095

const val WBEMMOF_E_CIMTYPE_QUALIFIER: Int = -2147205094

const val WBEMMOF_E_DUPLICATE_PROPERTY: Int = -2147205093

const val WBEMMOF_E_INVALID_NAMESPACE_SPECIFICATION: Int = -2147205092

const val WBEMMOF_E_OUT_OF_RANGE: Int = -2147205091

const val WBEMMOF_E_INVALID_FILE: Int = -2147205090

const val WBEMMOF_E_ALIASES_IN_EMBEDDED: Int = -2147205089

const val WBEMMOF_E_NULL_ARRAY_ELEM: Int = -2147205088

const val WBEMMOF_E_DUPLICATE_QUALIFIER: Int = -2147205087

const val WBEMMOF_E_EXPECTED_FLAVOR_TYPE: Int = -2147205086

const val WBEMMOF_E_INCOMPATIBLE_FLAVOR_TYPES: Int = -2147205085

const val WBEMMOF_E_MULTIPLE_ALIASES: Int = -2147205084

const val WBEMMOF_E_INCOMPATIBLE_FLAVOR_TYPES2: Int = -2147205083

const val WBEMMOF_E_NO_ARRAYS_RETURNED: Int = -2147205082

const val WBEMMOF_E_MUST_BE_IN_OR_OUT: Int = -2147205081

const val WBEMMOF_E_INVALID_FLAGS_SYNTAX: Int = -2147205080

const val WBEMMOF_E_EXPECTED_BRACE_OR_BAD_TYPE: Int = -2147205079

const val WBEMMOF_E_UNSUPPORTED_CIMV22_QUAL_VALUE: Int = -2147205078

const val WBEMMOF_E_UNSUPPORTED_CIMV22_DATA_TYPE: Int = -2147205077

const val WBEMMOF_E_INVALID_DELETEINSTANCE_SYNTAX: Int = -2147205076

const val WBEMMOF_E_INVALID_QUALIFIER_SYNTAX: Int = -2147205075

const val WBEMMOF_E_QUALIFIER_USED_OUTSIDE_SCOPE: Int = -2147205074

const val WBEMMOF_E_ERROR_CREATING_TEMP_FILE: Int = -2147205073

const val WBEMMOF_E_ERROR_INVALID_INCLUDE_FILE: Int = -2147205072

const val WBEMMOF_E_INVALID_DELETECLASS_SYNTAX: Int = -2147205071

typealias WBEMSTATUS_FORMAT = Int

const val WBEMSTATUS_FORMAT_NEWLINE: Int = 0

const val WBEMSTATUS_FORMAT_NO_NEWLINE: Int = 1

typealias WBEM_BACKUP_RESTORE_FLAGS = Int

const val WBEM_FLAG_BACKUP_RESTORE_DEFAULT: Int = 0

const val WBEM_FLAG_BACKUP_RESTORE_FORCE_SHUTDOWN: Int = 1

typealias WBEM_BATCH_TYPE = Int

const val WBEM_FLAG_BATCH_IF_NEEDED: Int = 0

const val WBEM_FLAG_MUST_BATCH: Int = 1

const val WBEM_FLAG_MUST_NOT_BATCH: Int = 2

typealias WBEM_CHANGE_FLAG_TYPE = Int

const val WBEM_FLAG_CREATE_OR_UPDATE: Int = 0

const val WBEM_FLAG_UPDATE_ONLY: Int = 1

const val WBEM_FLAG_CREATE_ONLY: Int = 2

const val WBEM_FLAG_UPDATE_COMPATIBLE: Int = 0

const val WBEM_FLAG_UPDATE_SAFE_MODE: Int = 32

const val WBEM_FLAG_UPDATE_FORCE_MODE: Int = 64

const val WBEM_MASK_UPDATE_MODE: Int = 96

const val WBEM_FLAG_ADVISORY: Int = 65536

typealias WBEM_COMPARISON_FLAG = Int

const val WBEM_COMPARISON_INCLUDE_ALL: Int = 0

const val WBEM_FLAG_IGNORE_QUALIFIERS: Int = 1

const val WBEM_FLAG_IGNORE_OBJECT_SOURCE: Int = 2

const val WBEM_FLAG_IGNORE_DEFAULT_VALUES: Int = 4

const val WBEM_FLAG_IGNORE_CLASS: Int = 8

const val WBEM_FLAG_IGNORE_CASE: Int = 16

const val WBEM_FLAG_IGNORE_FLAVOR: Int = 32

typealias WBEM_COMPILER_OPTIONS = Int

const val WBEM_FLAG_CHECK_ONLY: Int = 1

const val WBEM_FLAG_AUTORECOVER: Int = 2

const val WBEM_FLAG_WMI_CHECK: Int = 4

const val WBEM_FLAG_CONSOLE_PRINT: Int = 8

const val WBEM_FLAG_DONT_ADD_TO_LIST: Int = 16

const val WBEM_FLAG_SPLIT_FILES: Int = 32

const val WBEM_FLAG_STORE_FILE: Int = 256

class WBEM_COMPILE_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var lPhaseError: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hRes: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ObjectNum: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var FirstLine: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var LastLine: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwOutFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias WBEM_CONDITION_FLAG_TYPE = Int

const val WBEM_FLAG_ALWAYS: Int = 0

const val WBEM_FLAG_ONLY_IF_TRUE: Int = 1

const val WBEM_FLAG_ONLY_IF_FALSE: Int = 2

const val WBEM_FLAG_ONLY_IF_IDENTICAL: Int = 3

const val WBEM_MASK_PRIMARY_CONDITION: Int = 3

const val WBEM_FLAG_KEYS_ONLY: Int = 4

const val WBEM_FLAG_REFS_ONLY: Int = 8

const val WBEM_FLAG_LOCAL_ONLY: Int = 16

const val WBEM_FLAG_PROPAGATED_ONLY: Int = 32

const val WBEM_FLAG_SYSTEM_ONLY: Int = 48

const val WBEM_FLAG_NONSYSTEM_ONLY: Int = 64

const val WBEM_MASK_CONDITION_ORIGIN: Int = 112

const val WBEM_FLAG_CLASS_OVERRIDES_ONLY: Int = 256

const val WBEM_FLAG_CLASS_LOCAL_AND_OVERRIDES: Int = 512

const val WBEM_MASK_CLASS_CONDITION: Int = 768

typealias WBEM_CONNECT_OPTIONS = Int

const val WBEM_FLAG_CONNECT_REPOSITORY_ONLY: Int = 64

const val WBEM_FLAG_CONNECT_USE_MAX_WAIT: Int = 128

const val WBEM_FLAG_CONNECT_PROVIDERS: Int = 256

typealias WBEM_EXTRA_RETURN_CODES = Int

const val WBEM_S_INITIALIZED: Int = 0

const val WBEM_S_LIMITED_SERVICE: Int = 274433

const val WBEM_S_INDIRECTLY_UPDATED: Int = 274434

const val WBEM_S_SUBJECT_TO_SDS: Int = 274435

const val WBEM_E_RETRY_LATER: Int = -2147209215

const val WBEM_E_RESOURCE_CONTENTION: Int = -2147209214

typealias WBEM_FLAVOR_TYPE = Int

const val WBEM_FLAVOR_DONT_PROPAGATE: Int = 0

const val WBEM_FLAVOR_FLAG_PROPAGATE_TO_INSTANCE: Int = 1

const val WBEM_FLAVOR_FLAG_PROPAGATE_TO_DERIVED_CLASS: Int = 2

const val WBEM_FLAVOR_MASK_PROPAGATION: Int = 15

const val WBEM_FLAVOR_OVERRIDABLE: Int = 0

const val WBEM_FLAVOR_NOT_OVERRIDABLE: Int = 16

const val WBEM_FLAVOR_MASK_PERMISSIONS: Int = 16

const val WBEM_FLAVOR_ORIGIN_LOCAL: Int = 0

const val WBEM_FLAVOR_ORIGIN_PROPAGATED: Int = 32

const val WBEM_FLAVOR_ORIGIN_SYSTEM: Int = 64

const val WBEM_FLAVOR_MASK_ORIGIN: Int = 96

const val WBEM_FLAVOR_NOT_AMENDED: Int = 0

const val WBEM_FLAVOR_AMENDED: Int = 128

const val WBEM_FLAVOR_MASK_AMENDED: Int = 128

typealias WBEM_GENERIC_FLAG_TYPE = Int

const val WBEM_FLAG_RETURN_IMMEDIATELY: Int = 16

const val WBEM_FLAG_RETURN_WBEM_COMPLETE: Int = 0

const val WBEM_FLAG_BIDIRECTIONAL: Int = 0

const val WBEM_FLAG_FORWARD_ONLY: Int = 32

const val WBEM_FLAG_NO_ERROR_OBJECT: Int = 64

const val WBEM_FLAG_RETURN_ERROR_OBJECT: Int = 0

const val WBEM_FLAG_SEND_STATUS: Int = 128

const val WBEM_FLAG_DONT_SEND_STATUS: Int = 0

const val WBEM_FLAG_ENSURE_LOCATABLE: Int = 256

const val WBEM_FLAG_DIRECT_READ: Int = 512

const val WBEM_FLAG_SEND_ONLY_SELECTED: Int = 0

const val WBEM_RETURN_WHEN_COMPLETE: Int = 0

const val WBEM_RETURN_IMMEDIATELY: Int = 16

const val WBEM_MASK_RESERVED_FLAGS: Int = 126976

const val WBEM_FLAG_USE_AMENDED_QUALIFIERS: Int = 131072

const val WBEM_FLAG_STRONG_VALIDATION: Int = 1048576

typealias WBEM_GENUS_TYPE = Int

const val WBEM_GENUS_CLASS: Int = 1

const val WBEM_GENUS_INSTANCE: Int = 2

typealias WBEM_GET_KEY_FLAGS = Int

const val WBEMPATH_TEXT: Int = 1

const val WBEMPATH_QUOTEDTEXT: Int = 2

typealias WBEM_GET_TEXT_FLAGS = Int

const val WBEMPATH_COMPRESSED: Int = 1

const val WBEMPATH_GET_RELATIVE_ONLY: Int = 2

const val WBEMPATH_GET_SERVER_TOO: Int = 4

const val WBEMPATH_GET_SERVER_AND_NAMESPACE_ONLY: Int = 8

const val WBEMPATH_GET_NAMESPACE_ONLY: Int = 16

const val WBEMPATH_GET_ORIGINAL: Int = 32

typealias WBEM_INFORMATION_FLAG_TYPE = Int

const val WBEM_FLAG_SHORT_NAME: Int = 1

const val WBEM_FLAG_LONG_NAME: Int = 2

typealias WBEM_LIMITATION_FLAG_TYPE = Int

const val WBEM_FLAG_EXCLUDE_OBJECT_QUALIFIERS: Int = 16

const val WBEM_FLAG_EXCLUDE_PROPERTY_QUALIFIERS: Int = 32

typealias WBEM_LIMITS = Int

const val WBEM_MAX_IDENTIFIER: Int = 4096

const val WBEM_MAX_QUERY: Int = 16384

const val WBEM_MAX_PATH: Int = 8192

const val WBEM_MAX_OBJECT_NESTING: Int = 64

const val WBEM_MAX_USER_PROPERTIES: Int = 1024

typealias WBEM_LOCKING_FLAG_TYPE = Int

const val WBEM_FLAG_ALLOW_READ: Int = 1

typealias WBEM_LOGIN_TYPE = Int

const val WBEM_FLAG_INPROC_LOGIN: Int = 0

const val WBEM_FLAG_LOCAL_LOGIN: Int = 1

const val WBEM_FLAG_REMOTE_LOGIN: Int = 2

const val WBEM_AUTHENTICATION_METHOD_MASK: Int = 15

const val WBEM_FLAG_USE_MULTIPLE_CHALLENGES: Int = 16

typealias WBEM_PATH_CREATE_FLAG = Int

const val WBEMPATH_CREATE_ACCEPT_RELATIVE: Int = 1

const val WBEMPATH_CREATE_ACCEPT_ABSOLUTE: Int = 2

const val WBEMPATH_CREATE_ACCEPT_ALL: Int = 4

const val WBEMPATH_TREAT_SINGLE_IDENT_AS_NS: Int = 8

typealias WBEM_PATH_STATUS_FLAG = Int

const val WBEMPATH_INFO_ANON_LOCAL_MACHINE: Int = 1

const val WBEMPATH_INFO_HAS_MACHINE_NAME: Int = 2

const val WBEMPATH_INFO_IS_CLASS_REF: Int = 4

const val WBEMPATH_INFO_IS_INST_REF: Int = 8

const val WBEMPATH_INFO_HAS_SUBSCOPES: Int = 16

const val WBEMPATH_INFO_IS_COMPOUND: Int = 32

const val WBEMPATH_INFO_HAS_V2_REF_PATHS: Int = 64

const val WBEMPATH_INFO_HAS_IMPLIED_KEY: Int = 128

const val WBEMPATH_INFO_CONTAINS_SINGLETON: Int = 256

const val WBEMPATH_INFO_V1_COMPLIANT: Int = 512

const val WBEMPATH_INFO_V2_COMPLIANT: Int = 1024

const val WBEMPATH_INFO_CIM_COMPLIANT: Int = 2048

const val WBEMPATH_INFO_IS_SINGLETON: Int = 4096

const val WBEMPATH_INFO_IS_PARENT: Int = 8192

const val WBEMPATH_INFO_SERVER_NAMESPACE_ONLY: Int = 16384

const val WBEMPATH_INFO_NATIVE_PATH: Int = 32768

const val WBEMPATH_INFO_WMI_PATH: Int = 65536

const val WBEMPATH_INFO_PATH_HAD_SERVER: Int = 131072

typealias WBEM_PROVIDER_FLAGS = Int

const val WBEM_FLAG_OWNER_UPDATE: Int = 65536

typealias WBEM_PROVIDER_REQUIREMENTS_TYPE = Int

const val WBEM_REQUIREMENTS_START_POSTFILTER: Int = 0

const val WBEM_REQUIREMENTS_STOP_POSTFILTER: Int = 1

const val WBEM_REQUIREMENTS_RECHECK_SUBSCRIPTIONS: Int = 2

typealias WBEM_QUERY_FLAG_TYPE = Int

const val WBEM_FLAG_DEEP: Int = 0

const val WBEM_FLAG_SHALLOW: Int = 1

const val WBEM_FLAG_PROTOTYPE: Int = 2

typealias WBEM_REFRESHER_FLAGS = Int

const val WBEM_FLAG_REFRESH_AUTO_RECONNECT: Int = 0

const val WBEM_FLAG_REFRESH_NO_AUTO_RECONNECT: Int = 1

typealias WBEM_SECURITY_FLAGS = Int

const val WBEM_ENABLE: Int = 1

const val WBEM_METHOD_EXECUTE: Int = 2

const val WBEM_FULL_WRITE_REP: Int = 4

const val WBEM_PARTIAL_WRITE_REP: Int = 8

const val WBEM_WRITE_PROVIDER: Int = 16

const val WBEM_REMOTE_ACCESS: Int = 32

const val WBEM_RIGHT_SUBSCRIBE: Int = 64

const val WBEM_RIGHT_PUBLISH: Int = 128

typealias WBEM_SHUTDOWN_FLAGS = Int

const val WBEM_SHUTDOWN_UNLOAD_COMPONENT: Int = 1

const val WBEM_SHUTDOWN_WMI: Int = 2

const val WBEM_SHUTDOWN_OS: Int = 3

typealias WBEM_STATUS_TYPE = Int

const val WBEM_STATUS_COMPLETE: Int = 0

const val WBEM_STATUS_REQUIREMENTS: Int = 1

const val WBEM_STATUS_PROGRESS: Int = 2

const val WBEM_STATUS_LOGGING_INFORMATION: Int = 256

const val WBEM_STATUS_LOGGING_INFORMATION_PROVIDER: Int = 512

const val WBEM_STATUS_LOGGING_INFORMATION_HOST: Int = 1024

const val WBEM_STATUS_LOGGING_INFORMATION_REPOSITORY: Int = 2048

const val WBEM_STATUS_LOGGING_INFORMATION_ESS: Int = 4096

typealias WBEM_TEXT_FLAG_TYPE = Int

const val WBEM_FLAG_NO_FLAVORS: Int = 1

typealias WBEM_UNSECAPP_FLAG_TYPE = Int

const val WBEM_FLAG_UNSECAPP_DEFAULT_CHECK_ACCESS: Int = 0

const val WBEM_FLAG_UNSECAPP_CHECK_ACCESS: Int = 1

const val WBEM_FLAG_UNSECAPP_DONT_CHECK_ACCESS: Int = 2

val WMIExtension: CValue<GUID> get() = guidOf(0xf0975afeu, 0x5c7fu, 0x11d2u, 0x8b7400104b2afb41uL)

typealias WMIQ_ANALYSIS_TYPE = Int

const val WMIQ_ANALYSIS_RPN_SEQUENCE: Int = 1

const val WMIQ_ANALYSIS_ASSOC_QUERY: Int = 2

const val WMIQ_ANALYSIS_PROP_ANALYSIS_MATRIX: Int = 3

const val WMIQ_ANALYSIS_QUERY_TEXT: Int = 4

const val WMIQ_ANALYSIS_RESERVED: Int = 134217728

typealias WMIQ_ASSOCQ_FLAGS = Int

const val WMIQ_ASSOCQ_ASSOCIATORS: Int = 1

const val WMIQ_ASSOCQ_REFERENCES: Int = 2

const val WMIQ_ASSOCQ_RESULTCLASS: Int = 4

const val WMIQ_ASSOCQ_ASSOCCLASS: Int = 8

const val WMIQ_ASSOCQ_ROLE: Int = 16

const val WMIQ_ASSOCQ_RESULTROLE: Int = 32

const val WMIQ_ASSOCQ_REQUIREDQUALIFIER: Int = 64

const val WMIQ_ASSOCQ_REQUIREDASSOCQUALIFIER: Int = 128

const val WMIQ_ASSOCQ_CLASSDEFSONLY: Int = 256

const val WMIQ_ASSOCQ_KEYSONLY: Int = 512

const val WMIQ_ASSOCQ_SCHEMAONLY: Int = 1024

const val WMIQ_ASSOCQ_CLASSREFSONLY: Int = 2048

typealias WMIQ_LANGUAGE_FEATURES = Int

const val WMIQ_LF1_BASIC_SELECT: Int = 1

const val WMIQ_LF2_CLASS_NAME_IN_QUERY: Int = 2

const val WMIQ_LF3_STRING_CASE_FUNCTIONS: Int = 3

const val WMIQ_LF4_PROP_TO_PROP_TESTS: Int = 4

const val WMIQ_LF5_COUNT_STAR: Int = 5

const val WMIQ_LF6_ORDER_BY: Int = 6

const val WMIQ_LF7_DISTINCT: Int = 7

const val WMIQ_LF8_ISA: Int = 8

const val WMIQ_LF9_THIS: Int = 9

const val WMIQ_LF10_COMPEX_SUBEXPRESSIONS: Int = 10

const val WMIQ_LF11_ALIASING: Int = 11

const val WMIQ_LF12_GROUP_BY_HAVING: Int = 12

const val WMIQ_LF13_WMI_WITHIN: Int = 13

const val WMIQ_LF14_SQL_WRITE_OPERATIONS: Int = 14

const val WMIQ_LF15_GO: Int = 15

const val WMIQ_LF16_SINGLE_LEVEL_TRANSACTIONS: Int = 16

const val WMIQ_LF17_QUALIFIED_NAMES: Int = 17

const val WMIQ_LF18_ASSOCIATONS: Int = 18

const val WMIQ_LF19_SYSTEM_PROPERTIES: Int = 19

const val WMIQ_LF20_EXTENDED_SYSTEM_PROPERTIES: Int = 20

const val WMIQ_LF21_SQL89_JOINS: Int = 21

const val WMIQ_LF22_SQL92_JOINS: Int = 22

const val WMIQ_LF23_SUBSELECTS: Int = 23

const val WMIQ_LF24_UMI_EXTENSIONS: Int = 24

const val WMIQ_LF25_DATEPART: Int = 25

const val WMIQ_LF26_LIKE: Int = 26

const val WMIQ_LF27_CIM_TEMPORAL_CONSTRUCTS: Int = 27

const val WMIQ_LF28_STANDARD_AGGREGATES: Int = 28

const val WMIQ_LF29_MULTI_LEVEL_ORDER_BY: Int = 29

const val WMIQ_LF30_WMI_PRAGMAS: Int = 30

const val WMIQ_LF31_QUALIFIER_TESTS: Int = 31

const val WMIQ_LF32_SP_EXECUTE: Int = 32

const val WMIQ_LF33_ARRAY_ACCESS: Int = 33

const val WMIQ_LF34_UNION: Int = 34

const val WMIQ_LF35_COMPLEX_SELECT_TARGET: Int = 35

const val WMIQ_LF36_REFERENCE_TESTS: Int = 36

const val WMIQ_LF37_SELECT_INTO: Int = 37

const val WMIQ_LF38_BASIC_DATETIME_TESTS: Int = 38

const val WMIQ_LF39_COUNT_COLUMN: Int = 39

const val WMIQ_LF40_BETWEEN: Int = 40

const val WMIQ_LF_LAST: Int = 40

typealias WMIQ_RPNF_FEATURE = Int

const val WMIQ_RPNF_WHERE_CLAUSE_PRESENT: Int = 1

const val WMIQ_RPNF_QUERY_IS_CONJUNCTIVE: Int = 2

const val WMIQ_RPNF_QUERY_IS_DISJUNCTIVE: Int = 4

const val WMIQ_RPNF_PROJECTION: Int = 8

const val WMIQ_RPNF_FEATURE_SELECT_STAR: Int = 16

const val WMIQ_RPNF_EQUALITY_TESTS_ONLY: Int = 32

const val WMIQ_RPNF_COUNT_STAR: Int = 64

const val WMIQ_RPNF_QUALIFIED_NAMES_USED: Int = 128

const val WMIQ_RPNF_SYSPROP_CLASS_USED: Int = 256

const val WMIQ_RPNF_PROP_TO_PROP_TESTS: Int = 512

const val WMIQ_RPNF_ORDER_BY: Int = 1024

const val WMIQ_RPNF_ISA_USED: Int = 2048

const val WMIQ_RPNF_GROUP_BY_HAVING: Int = 4096

const val WMIQ_RPNF_ARRAY_ACCESS_USED: Int = 8192

typealias WMIQ_RPN_TOKEN_FLAGS = Int

const val WMIQ_RPN_TOKEN_EXPRESSION: Int = 1

const val WMIQ_RPN_TOKEN_AND: Int = 2

const val WMIQ_RPN_TOKEN_OR: Int = 3

const val WMIQ_RPN_TOKEN_NOT: Int = 4

const val WMIQ_RPN_OP_UNDEFINED: Int = 0

const val WMIQ_RPN_OP_EQ: Int = 1

const val WMIQ_RPN_OP_NE: Int = 2

const val WMIQ_RPN_OP_GE: Int = 3

const val WMIQ_RPN_OP_LE: Int = 4

const val WMIQ_RPN_OP_LT: Int = 5

const val WMIQ_RPN_OP_GT: Int = 6

const val WMIQ_RPN_OP_LIKE: Int = 7

const val WMIQ_RPN_OP_ISA: Int = 8

const val WMIQ_RPN_OP_ISNOTA: Int = 9

const val WMIQ_RPN_OP_ISNULL: Int = 10

const val WMIQ_RPN_OP_ISNOTNULL: Int = 11

const val WMIQ_RPN_LEFT_PROPERTY_NAME: Int = 1

const val WMIQ_RPN_RIGHT_PROPERTY_NAME: Int = 2

const val WMIQ_RPN_CONST2: Int = 4

const val WMIQ_RPN_CONST: Int = 8

const val WMIQ_RPN_RELOP: Int = 16

const val WMIQ_RPN_LEFT_FUNCTION: Int = 32

const val WMIQ_RPN_RIGHT_FUNCTION: Int = 64

const val WMIQ_RPN_GET_TOKEN_TYPE: Int = 1

const val WMIQ_RPN_GET_EXPR_SHAPE: Int = 2

const val WMIQ_RPN_GET_LEFT_FUNCTION: Int = 3

const val WMIQ_RPN_GET_RIGHT_FUNCTION: Int = 4

const val WMIQ_RPN_GET_RELOP: Int = 5

const val WMIQ_RPN_NEXT_TOKEN: Int = 1

const val WMIQ_RPN_FROM_UNARY: Int = 1

const val WMIQ_RPN_FROM_PATH: Int = 2

const val WMIQ_RPN_FROM_CLASS_LIST: Int = 4

const val WMIQ_RPN_FROM_MULTIPLE: Int = 8

typealias WMI_OBJ_TEXT = Int

const val WMI_OBJ_TEXT_CIM_DTD_2_0: Int = 1

const val WMI_OBJ_TEXT_WMI_DTD_2_0: Int = 2

const val WMI_OBJ_TEXT_WMI_EXT1: Int = 3

const val WMI_OBJ_TEXT_WMI_EXT2: Int = 4

const val WMI_OBJ_TEXT_WMI_EXT3: Int = 5

const val WMI_OBJ_TEXT_WMI_EXT4: Int = 6

const val WMI_OBJ_TEXT_WMI_EXT5: Int = 7

const val WMI_OBJ_TEXT_WMI_EXT6: Int = 8

const val WMI_OBJ_TEXT_WMI_EXT7: Int = 9

const val WMI_OBJ_TEXT_WMI_EXT8: Int = 10

const val WMI_OBJ_TEXT_WMI_EXT9: Int = 11

const val WMI_OBJ_TEXT_WMI_EXT10: Int = 12

const val WMI_OBJ_TEXT_LAST: Int = 13

val WbemAdministrativeLocator: CValue<GUID> get() = guidOf(0xcb8555ccu, 0x9128u, 0x11d1u, 0xad9b00c04fd8fdffuL)

val WbemAuthenticatedLocator: CValue<GUID> get() = guidOf(0xcd184336u, 0x9128u, 0x11d1u, 0xad9b00c04fd8fdffuL)

typealias WbemAuthenticationLevelEnum = Int

const val wbemAuthenticationLevelDefault: Int = 0

const val wbemAuthenticationLevelNone: Int = 1

const val wbemAuthenticationLevelConnect: Int = 2

const val wbemAuthenticationLevelCall: Int = 3

const val wbemAuthenticationLevelPkt: Int = 4

const val wbemAuthenticationLevelPktIntegrity: Int = 5

const val wbemAuthenticationLevelPktPrivacy: Int = 6

val WbemBackupRestore: CValue<GUID> get() = guidOf(0xc49e32c6u, 0xbc8bu, 0x11d2u, 0x85d400105a1f8304uL)

typealias WbemChangeFlagEnum = Int

const val wbemChangeFlagCreateOrUpdate: Int = 0

const val wbemChangeFlagUpdateOnly: Int = 1

const val wbemChangeFlagCreateOnly: Int = 2

const val wbemChangeFlagUpdateCompatible: Int = 0

const val wbemChangeFlagUpdateSafeMode: Int = 32

const val wbemChangeFlagUpdateForceMode: Int = 64

const val wbemChangeFlagStrongValidation: Int = 128

const val wbemChangeFlagAdvisory: Int = 65536

typealias WbemCimtypeEnum = Int

const val wbemCimtypeSint8: Int = 16

const val wbemCimtypeUint8: Int = 17

const val wbemCimtypeSint16: Int = 2

const val wbemCimtypeUint16: Int = 18

const val wbemCimtypeSint32: Int = 3

const val wbemCimtypeUint32: Int = 19

const val wbemCimtypeSint64: Int = 20

const val wbemCimtypeUint64: Int = 21

const val wbemCimtypeReal32: Int = 4

const val wbemCimtypeReal64: Int = 5

const val wbemCimtypeBoolean: Int = 11

const val wbemCimtypeString: Int = 8

const val wbemCimtypeDatetime: Int = 101

const val wbemCimtypeReference: Int = 102

const val wbemCimtypeChar16: Int = 103

const val wbemCimtypeObject: Int = 13

val WbemClassObject: CValue<GUID> get() = guidOf(0x9a653086u, 0x174fu, 0x11d2u, 0xb5f900104b703efduL)

typealias WbemComparisonFlagEnum = Int

const val wbemComparisonFlagIncludeAll: Int = 0

const val wbemComparisonFlagIgnoreQualifiers: Int = 1

const val wbemComparisonFlagIgnoreObjectSource: Int = 2

const val wbemComparisonFlagIgnoreDefaultValues: Int = 4

const val wbemComparisonFlagIgnoreClass: Int = 8

const val wbemComparisonFlagIgnoreCase: Int = 16

const val wbemComparisonFlagIgnoreFlavor: Int = 32

typealias WbemConnectOptionsEnum = Int

const val wbemConnectFlagUseMaxWait: Int = 128

val WbemContext: CValue<GUID> get() = guidOf(0x674b6698u, 0xee92u, 0x11d0u, 0xad7100c04fd8fdffuL)

val WbemDCOMTransport: CValue<GUID> get() = guidOf(0xf7ce2e13u, 0x8c90u, 0x11d1u, 0x9e7b00c04fc324a8uL)

val WbemDecoupledBasicEventProvider: CValue<GUID> get() = guidOf(0xf5f75737u, 0x2843u, 0x4f22u, 0x933dc76a97cda62fuL)

val WbemDecoupledRegistrar: CValue<GUID> get() = guidOf(0x4cfc7932u, 0xf9du, 0x4befu, 0x9c328ea2a6b56fcbuL)

val WbemDefPath: CValue<GUID> get() = guidOf(0xcf4cc405u, 0xe2c5u, 0x4dddu, 0xb3ce5e7582d8c9fauL)

typealias WbemErrorEnum = Int

const val wbemNoErr: Int = 0

const val wbemErrFailed: Int = -2147217407

const val wbemErrNotFound: Int = -2147217406

const val wbemErrAccessDenied: Int = -2147217405

const val wbemErrProviderFailure: Int = -2147217404

const val wbemErrTypeMismatch: Int = -2147217403

const val wbemErrOutOfMemory: Int = -2147217402

const val wbemErrInvalidContext: Int = -2147217401

const val wbemErrInvalidParameter: Int = -2147217400

const val wbemErrNotAvailable: Int = -2147217399

const val wbemErrCriticalError: Int = -2147217398

const val wbemErrInvalidStream: Int = -2147217397

const val wbemErrNotSupported: Int = -2147217396

const val wbemErrInvalidSuperclass: Int = -2147217395

const val wbemErrInvalidNamespace: Int = -2147217394

const val wbemErrInvalidObject: Int = -2147217393

const val wbemErrInvalidClass: Int = -2147217392

const val wbemErrProviderNotFound: Int = -2147217391

const val wbemErrInvalidProviderRegistration: Int = -2147217390

const val wbemErrProviderLoadFailure: Int = -2147217389

const val wbemErrInitializationFailure: Int = -2147217388

const val wbemErrTransportFailure: Int = -2147217387

const val wbemErrInvalidOperation: Int = -2147217386

const val wbemErrInvalidQuery: Int = -2147217385

const val wbemErrInvalidQueryType: Int = -2147217384

const val wbemErrAlreadyExists: Int = -2147217383

const val wbemErrOverrideNotAllowed: Int = -2147217382

const val wbemErrPropagatedQualifier: Int = -2147217381

const val wbemErrPropagatedProperty: Int = -2147217380

const val wbemErrUnexpected: Int = -2147217379

const val wbemErrIllegalOperation: Int = -2147217378

const val wbemErrCannotBeKey: Int = -2147217377

const val wbemErrIncompleteClass: Int = -2147217376

const val wbemErrInvalidSyntax: Int = -2147217375

const val wbemErrNondecoratedObject: Int = -2147217374

const val wbemErrReadOnly: Int = -2147217373

const val wbemErrProviderNotCapable: Int = -2147217372

const val wbemErrClassHasChildren: Int = -2147217371

const val wbemErrClassHasInstances: Int = -2147217370

const val wbemErrQueryNotImplemented: Int = -2147217369

const val wbemErrIllegalNull: Int = -2147217368

const val wbemErrInvalidQualifierType: Int = -2147217367

const val wbemErrInvalidPropertyType: Int = -2147217366

const val wbemErrValueOutOfRange: Int = -2147217365

const val wbemErrCannotBeSingleton: Int = -2147217364

const val wbemErrInvalidCimType: Int = -2147217363

const val wbemErrInvalidMethod: Int = -2147217362

const val wbemErrInvalidMethodParameters: Int = -2147217361

const val wbemErrSystemProperty: Int = -2147217360

const val wbemErrInvalidProperty: Int = -2147217359

const val wbemErrCallCancelled: Int = -2147217358

const val wbemErrShuttingDown: Int = -2147217357

const val wbemErrPropagatedMethod: Int = -2147217356

const val wbemErrUnsupportedParameter: Int = -2147217355

const val wbemErrMissingParameter: Int = -2147217354

const val wbemErrInvalidParameterId: Int = -2147217353

const val wbemErrNonConsecutiveParameterIds: Int = -2147217352

const val wbemErrParameterIdOnRetval: Int = -2147217351

const val wbemErrInvalidObjectPath: Int = -2147217350

const val wbemErrOutOfDiskSpace: Int = -2147217349

const val wbemErrBufferTooSmall: Int = -2147217348

const val wbemErrUnsupportedPutExtension: Int = -2147217347

const val wbemErrUnknownObjectType: Int = -2147217346

const val wbemErrUnknownPacketType: Int = -2147217345

const val wbemErrMarshalVersionMismatch: Int = -2147217344

const val wbemErrMarshalInvalidSignature: Int = -2147217343

const val wbemErrInvalidQualifier: Int = -2147217342

const val wbemErrInvalidDuplicateParameter: Int = -2147217341

const val wbemErrTooMuchData: Int = -2147217340

const val wbemErrServerTooBusy: Int = -2147217339

const val wbemErrInvalidFlavor: Int = -2147217338

const val wbemErrCircularReference: Int = -2147217337

const val wbemErrUnsupportedClassUpdate: Int = -2147217336

const val wbemErrCannotChangeKeyInheritance: Int = -2147217335

const val wbemErrCannotChangeIndexInheritance: Int = -2147217328

const val wbemErrTooManyProperties: Int = -2147217327

const val wbemErrUpdateTypeMismatch: Int = -2147217326

const val wbemErrUpdateOverrideNotAllowed: Int = -2147217325

const val wbemErrUpdatePropagatedMethod: Int = -2147217324

const val wbemErrMethodNotImplemented: Int = -2147217323

const val wbemErrMethodDisabled: Int = -2147217322

const val wbemErrRefresherBusy: Int = -2147217321

const val wbemErrUnparsableQuery: Int = -2147217320

const val wbemErrNotEventClass: Int = -2147217319

const val wbemErrMissingGroupWithin: Int = -2147217318

const val wbemErrMissingAggregationList: Int = -2147217317

const val wbemErrPropertyNotAnObject: Int = -2147217316

const val wbemErrAggregatingByObject: Int = -2147217315

const val wbemErrUninterpretableProviderQuery: Int = -2147217313

const val wbemErrBackupRestoreWinmgmtRunning: Int = -2147217312

const val wbemErrQueueOverflow: Int = -2147217311

const val wbemErrPrivilegeNotHeld: Int = -2147217310

const val wbemErrInvalidOperator: Int = -2147217309

const val wbemErrLocalCredentials: Int = -2147217308

const val wbemErrCannotBeAbstract: Int = -2147217307

const val wbemErrAmendedObject: Int = -2147217306

const val wbemErrClientTooSlow: Int = -2147217305

const val wbemErrNullSecurityDescriptor: Int = -2147217304

const val wbemErrTimeout: Int = -2147217303

const val wbemErrInvalidAssociation: Int = -2147217302

const val wbemErrAmbiguousOperation: Int = -2147217301

const val wbemErrQuotaViolation: Int = -2147217300

const val wbemErrTransactionConflict: Int = -2147217299

const val wbemErrForcedRollback: Int = -2147217298

const val wbemErrUnsupportedLocale: Int = -2147217297

const val wbemErrHandleOutOfDate: Int = -2147217296

const val wbemErrConnectionFailed: Int = -2147217295

const val wbemErrInvalidHandleRequest: Int = -2147217294

const val wbemErrPropertyNameTooWide: Int = -2147217293

const val wbemErrClassNameTooWide: Int = -2147217292

const val wbemErrMethodNameTooWide: Int = -2147217291

const val wbemErrQualifierNameTooWide: Int = -2147217290

const val wbemErrRerunCommand: Int = -2147217289

const val wbemErrDatabaseVerMismatch: Int = -2147217288

const val wbemErrVetoPut: Int = -2147217287

const val wbemErrVetoDelete: Int = -2147217286

const val wbemErrInvalidLocale: Int = -2147217280

const val wbemErrProviderSuspended: Int = -2147217279

const val wbemErrSynchronizationRequired: Int = -2147217278

const val wbemErrNoSchema: Int = -2147217277

const val wbemErrProviderAlreadyRegistered: Int = -2147217276

const val wbemErrProviderNotRegistered: Int = -2147217275

const val wbemErrFatalTransportError: Int = -2147217274

const val wbemErrEncryptedConnectionRequired: Int = -2147217273

const val wbemErrRegistrationTooBroad: Int = -2147213311

const val wbemErrRegistrationTooPrecise: Int = -2147213310

const val wbemErrTimedout: Int = -2147209215

const val wbemErrResetToDefault: Int = -2147209214

typealias WbemFlagEnum = Int

const val wbemFlagReturnImmediately: Int = 16

const val wbemFlagReturnWhenComplete: Int = 0

const val wbemFlagBidirectional: Int = 0

const val wbemFlagForwardOnly: Int = 32

const val wbemFlagNoErrorObject: Int = 64

const val wbemFlagReturnErrorObject: Int = 0

const val wbemFlagSendStatus: Int = 128

const val wbemFlagDontSendStatus: Int = 0

const val wbemFlagEnsureLocatable: Int = 256

const val wbemFlagDirectRead: Int = 512

const val wbemFlagSendOnlySelected: Int = 0

const val wbemFlagUseAmendedQualifiers: Int = 131072

const val wbemFlagGetDefault: Int = 0

const val wbemFlagSpawnInstance: Int = 1

const val wbemFlagUseCurrentTime: Int = 1

typealias WbemImpersonationLevelEnum = Int

const val wbemImpersonationLevelAnonymous: Int = 1

const val wbemImpersonationLevelIdentify: Int = 2

const val wbemImpersonationLevelImpersonate: Int = 3

const val wbemImpersonationLevelDelegate: Int = 4

val WbemLevel1Login: CValue<GUID> get() = guidOf(0x8bc3f05eu, 0xd86bu, 0x11d0u, 0xa07500c04fb68820uL)

val WbemLocalAddrRes: CValue<GUID> get() = guidOf(0xa1044801u, 0x8f7eu, 0x11d1u, 0x9e7c00c04fc324a8uL)

val WbemLocator: CValue<GUID> get() = guidOf(0x4590f811u, 0x1d3au, 0x11d0u, 0x891f00aa004b2e24uL)

typealias WbemObjectTextFormatEnum = Int

const val wbemObjectTextFormatCIMDTD20: Int = 1

const val wbemObjectTextFormatWMIDTD20: Int = 2

val WbemObjectTextSrc: CValue<GUID> get() = guidOf(0x8d1c559du, 0x84f0u, 0x4bb3u, 0xa7d556a7435a9ba6uL)

typealias WbemPrivilegeEnum = Int

const val wbemPrivilegeCreateToken: Int = 1

const val wbemPrivilegePrimaryToken: Int = 2

const val wbemPrivilegeLockMemory: Int = 3

const val wbemPrivilegeIncreaseQuota: Int = 4

const val wbemPrivilegeMachineAccount: Int = 5

const val wbemPrivilegeTcb: Int = 6

const val wbemPrivilegeSecurity: Int = 7

const val wbemPrivilegeTakeOwnership: Int = 8

const val wbemPrivilegeLoadDriver: Int = 9

const val wbemPrivilegeSystemProfile: Int = 10

const val wbemPrivilegeSystemtime: Int = 11

const val wbemPrivilegeProfileSingleProcess: Int = 12

const val wbemPrivilegeIncreaseBasePriority: Int = 13

const val wbemPrivilegeCreatePagefile: Int = 14

const val wbemPrivilegeCreatePermanent: Int = 15

const val wbemPrivilegeBackup: Int = 16

const val wbemPrivilegeRestore: Int = 17

const val wbemPrivilegeShutdown: Int = 18

const val wbemPrivilegeDebug: Int = 19

const val wbemPrivilegeAudit: Int = 20

const val wbemPrivilegeSystemEnvironment: Int = 21

const val wbemPrivilegeChangeNotify: Int = 22

const val wbemPrivilegeRemoteShutdown: Int = 23

const val wbemPrivilegeUndock: Int = 24

const val wbemPrivilegeSyncAgent: Int = 25

const val wbemPrivilegeEnableDelegation: Int = 26

const val wbemPrivilegeManageVolume: Int = 27

val WbemQuery: CValue<GUID> get() = guidOf(0xeac8a024u, 0x21e2u, 0x4523u, 0xad73a71a0aa2f56auL)

typealias WbemQueryFlagEnum = Int

const val wbemQueryFlagDeep: Int = 0

const val wbemQueryFlagShallow: Int = 1

const val wbemQueryFlagPrototype: Int = 2

val WbemRefresher: CValue<GUID> get() = guidOf(0xc71566f2u, 0x561eu, 0x11d1u, 0xad8700c04fd8fdffuL)

val WbemStatusCodeText: CValue<GUID> get() = guidOf(0xeb87e1bdu, 0x3233u, 0x11d2u, 0xaec900c04fb68820uL)

typealias WbemTextFlagEnum = Int

const val wbemTextFlagNoFlavors: Int = 1

typealias WbemTimeout = Int

const val wbemTimeoutInfinite: Int = -1

val WbemUnauthenticatedLocator: CValue<GUID> get() = guidOf(0x443e7b79u, 0xde31u, 0x11d2u, 0xb34000104bcc4b4auL)

val WbemUninitializedClassObject: CValue<GUID> get() = guidOf(0x7a0227f6u, 0x7108u, 0x11d1u, 0xad9000c04fd8fdffuL)

