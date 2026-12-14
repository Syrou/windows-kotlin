@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.debug.activescript

import kotlinx.cinterop.*
import windows.runtime.*

typealias APPLICATION_NODE_EVENT_FILTER = Int

const val FILTER_EXCLUDE_NOTHING: Int = 0

const val FILTER_EXCLUDE_ANONYMOUS_CODE: Int = 1

const val FILTER_EXCLUDE_EVAL_CODE: Int = 2

val CATID_ActiveScriptAuthor: CValue<GUID> get() = guidOf(0xaee2a92u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)

const val APPBREAKFLAG_DEBUGGER_BLOCK: UInt = 0x1u

const val APPBREAKFLAG_DEBUGGER_HALT: UInt = 0x2u

const val APPBREAKFLAG_STEP: UInt = 0x10000u

const val APPBREAKFLAG_NESTED: UInt = 0x20000u

const val APPBREAKFLAG_STEPTYPE_SOURCE: UInt = 0x0u

const val APPBREAKFLAG_STEPTYPE_BYTECODE: UInt = 0x100000u

const val APPBREAKFLAG_STEPTYPE_MACHINE: UInt = 0x200000u

const val APPBREAKFLAG_STEPTYPE_MASK: UInt = 0xf00000u

const val APPBREAKFLAG_IN_BREAKPOINT: UInt = 0x80000000u

const val SOURCETEXT_ATTR_KEYWORD: UInt = 0x1u

const val SOURCETEXT_ATTR_COMMENT: UInt = 0x2u

const val SOURCETEXT_ATTR_NONSOURCE: UInt = 0x4u

const val SOURCETEXT_ATTR_OPERATOR: UInt = 0x8u

const val SOURCETEXT_ATTR_NUMBER: UInt = 0x10u

const val SOURCETEXT_ATTR_STRING: UInt = 0x20u

const val SOURCETEXT_ATTR_FUNCTION_START: UInt = 0x40u

const val TEXT_DOC_ATTR_READONLY: UInt = 0x1u

const val TEXT_DOC_ATTR_TYPE_PRIMARY: UInt = 0x2u

const val TEXT_DOC_ATTR_TYPE_WORKER: UInt = 0x4u

const val TEXT_DOC_ATTR_TYPE_SCRIPT: UInt = 0x8u

const val DEBUG_TEXT_ISEXPRESSION: UInt = 0x1u

const val DEBUG_TEXT_RETURNVALUE: UInt = 0x2u

const val DEBUG_TEXT_NOSIDEEFFECTS: UInt = 0x4u

const val DEBUG_TEXT_ALLOWBREAKPOINTS: UInt = 0x8u

const val DEBUG_TEXT_ALLOWERRORREPORT: UInt = 0x10u

const val DEBUG_TEXT_EVALUATETOCODECONTEXT: UInt = 0x20u

const val DEBUG_TEXT_ISNONUSERCODE: UInt = 0x40u

const val THREAD_STATE_RUNNING: UInt = 0x1u

const val THREAD_STATE_SUSPENDED: UInt = 0x2u

const val THREAD_BLOCKED: UInt = 0x4u

const val THREAD_OUT_OF_CONTEXT: UInt = 0x8u

val CATID_ActiveScript: CValue<GUID> get() = guidOf(0xf0b7a1a1u, 0x9847u, 0x11cfu, 0x8f2000805f2cd064uL)

val CATID_ActiveScriptParse: CValue<GUID> get() = guidOf(0xf0b7a1a2u, 0x9847u, 0x11cfu, 0x8f2000805f2cd064uL)

val CATID_ActiveScriptEncode: CValue<GUID> get() = guidOf(0xf0b7a1a3u, 0x9847u, 0x11cfu, 0x8f2000805f2cd064uL)

val OID_VBSSIP: CValue<GUID> get() = guidOf(0x1629f04eu, 0x2799u, 0x4db5u, 0x8fe5ace10f17ebabuL)

val OID_JSSIP: CValue<GUID> get() = guidOf(0x6c9e010u, 0x38ceu, 0x11d4u, 0xa2a300104bd35090uL)

val OID_WSFSIP: CValue<GUID> get() = guidOf(0x1a610570u, 0x38ceu, 0x11d4u, 0xa2a300104bd35090uL)

const val SCRIPTITEM_ISVISIBLE: UInt = 0x2u

const val SCRIPTITEM_ISSOURCE: UInt = 0x4u

const val SCRIPTITEM_GLOBALMEMBERS: UInt = 0x8u

const val SCRIPTITEM_ISPERSISTENT: UInt = 0x40u

const val SCRIPTITEM_CODEONLY: UInt = 0x200u

const val SCRIPTITEM_NOCODE: UInt = 0x400u

const val SCRIPTTYPELIB_ISCONTROL: UInt = 0x10u

const val SCRIPTTYPELIB_ISPERSISTENT: UInt = 0x40u

const val SCRIPTTEXT_DELAYEXECUTION: UInt = 0x1u

const val SCRIPTTEXT_ISVISIBLE: UInt = 0x2u

const val SCRIPTTEXT_ISEXPRESSION: UInt = 0x20u

const val SCRIPTTEXT_ISPERSISTENT: UInt = 0x40u

const val SCRIPTTEXT_HOSTMANAGESSOURCE: UInt = 0x80u

const val SCRIPTTEXT_ISXDOMAIN: UInt = 0x100u

const val SCRIPTTEXT_ISNONUSERCODE: UInt = 0x200u

const val SCRIPTPROC_ISEXPRESSION: UInt = 0x20u

const val SCRIPTPROC_HOSTMANAGESSOURCE: UInt = 0x80u

const val SCRIPTPROC_IMPLICIT_THIS: UInt = 0x100u

const val SCRIPTPROC_IMPLICIT_PARENTS: UInt = 0x200u

const val SCRIPTPROC_ISXDOMAIN: UInt = 0x400u

const val SCRIPTINFO_IUNKNOWN: UInt = 0x1u

const val SCRIPTINFO_ITYPEINFO: UInt = 0x2u

const val SCRIPTINTERRUPT_DEBUG: UInt = 0x1u

const val SCRIPTINTERRUPT_RAISEEXCEPTION: UInt = 0x2u

const val SCRIPTSTAT_STATEMENT_COUNT: UInt = 0x1u

const val SCRIPTSTAT_INSTRUCTION_COUNT: UInt = 0x2u

const val SCRIPTSTAT_INTSTRUCTION_TIME: UInt = 0x3u

const val SCRIPTSTAT_TOTAL_TIME: UInt = 0x4u

const val SCRIPT_ENCODE_SECTION: UInt = 0x1u

const val SCRIPT_ENCODE_DEFAULT_LANGUAGE: UInt = 0x1u

const val SCRIPT_ENCODE_NO_ASP_LANGUAGE: UInt = 0x2u

const val SCRIPTPROP_NAME: UInt = 0x0u

const val SCRIPTPROP_MAJORVERSION: UInt = 0x1u

const val SCRIPTPROP_MINORVERSION: UInt = 0x2u

const val SCRIPTPROP_BUILDNUMBER: UInt = 0x3u

const val SCRIPTPROP_DELAYEDEVENTSINKING: UInt = 0x1000u

const val SCRIPTPROP_CATCHEXCEPTION: UInt = 0x1001u

const val SCRIPTPROP_CONVERSIONLCID: UInt = 0x1002u

const val SCRIPTPROP_HOSTSTACKREQUIRED: UInt = 0x1003u

const val SCRIPTPROP_SCRIPTSAREFULLYTRUSTED: UInt = 0x1004u

const val SCRIPTPROP_DEBUGGER: UInt = 0x1100u

const val SCRIPTPROP_JITDEBUG: UInt = 0x1101u

const val SCRIPTPROP_GCCONTROLSOFTCLOSE: UInt = 0x2000u

const val SCRIPTPROP_INTEGERMODE: UInt = 0x3000u

const val SCRIPTPROP_STRINGCOMPAREINSTANCE: UInt = 0x3001u

const val SCRIPTPROP_INVOKEVERSIONING: UInt = 0x4000u

const val SCRIPTPROP_HACK_FIBERSUPPORT: UInt = 0x70000000u

const val SCRIPTPROP_HACK_TRIDENTEVENTSINK: UInt = 0x70000001u

const val SCRIPTPROP_ABBREVIATE_GLOBALNAME_RESOLUTION: UInt = 0x70000002u

const val SCRIPTPROP_HOSTKEEPALIVE: UInt = 0x70000004u

const val SCRIPT_E_RECORDED: Int = -2040119292

const val SCRIPT_E_REPORTED: Int = -2147352319

const val SCRIPT_E_PROPAGATE: Int = -2147352318

const val FACILITY_JsDEBUG: UInt = 0xdc7u

const val E_JsDEBUG_MISMATCHED_RUNTIME: Int = -1916338175

const val E_JsDEBUG_UNKNOWN_THREAD: Int = -1916338174

const val E_JsDEBUG_OUTSIDE_OF_VM: Int = -1916338172

const val E_JsDEBUG_INVALID_MEMORY_ADDRESS: Int = -1916338171

const val E_JsDEBUG_SOURCE_LOCATION_NOT_FOUND: Int = -1916338170

const val E_JsDEBUG_RUNTIME_NOT_IN_DEBUG_MODE: Int = -1916338169

const val ACTIVPROF_E_PROFILER_PRESENT: Int = -2147220992

const val ACTIVPROF_E_PROFILER_ABSENT: Int = -2147220991

const val ACTIVPROF_E_UNABLE_TO_APPLY_ACTION: Int = -2147220990

const val PROFILER_HEAP_OBJECT_NAME_ID_UNAVAILABLE: UInt = 0xffffffffu

const val fasaPreferInternalHandler: UInt = 0x1u

const val fasaSupportInternalHandler: UInt = 0x2u

const val fasaCaseSensitive: UInt = 0x4u

const val SCRIPT_CMPL_NOLIST: UInt = 0x0u

const val SCRIPT_CMPL_MEMBERLIST: UInt = 0x1u

const val SCRIPT_CMPL_ENUMLIST: UInt = 0x2u

const val SCRIPT_CMPL_PARAMTIP: UInt = 0x4u

const val SCRIPT_CMPL_GLOBALLIST: UInt = 0x8u

const val SCRIPT_CMPL_ENUM_TRIGGER: UInt = 0x1u

const val SCRIPT_CMPL_MEMBER_TRIGGER: UInt = 0x2u

const val SCRIPT_CMPL_PARAM_TRIGGER: UInt = 0x3u

const val SCRIPT_CMPL_COMMIT: UInt = 0x4u

const val GETATTRTYPE_NORMAL: UInt = 0x0u

const val GETATTRTYPE_DEPSCAN: UInt = 0x1u

const val GETATTRFLAG_THIS: UInt = 0x100u

const val GETATTRFLAG_HUMANTEXT: UInt = 0x8000u

const val SOURCETEXT_ATTR_HUMANTEXT: UInt = 0x8000u

const val SOURCETEXT_ATTR_IDENTIFIER: UInt = 0x100u

const val SOURCETEXT_ATTR_MEMBERLOOKUP: UInt = 0x200u

const val SOURCETEXT_ATTR_THIS: UInt = 0x400u

private fun abiAsyncIDebugApplicationNodeEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIDebugApplicationNodeEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIDebugApplicationNodeEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIDebugApplicationNodeEvents_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIDebugApplicationNodeEvents_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIDebugApplicationNodeEvents_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIDebugApplicationNodeEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIDebugApplicationNodeEvents_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIDebugApplicationNodeEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_onAddChild(prddpChild: CPointer<*>?): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_3(ptr, prddpChild))
    fun Begin_onAddChild(prddpChild: CValuesRef<*>?): Int = memScoped { Begin_onAddChild(prddpChild?.getPointer(this)) }
    fun Finish_onAddChild(): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_4(ptr))
    fun Begin_onRemoveChild(prddpChild: CPointer<*>?): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_5(ptr, prddpChild))
    fun Begin_onRemoveChild(prddpChild: CValuesRef<*>?): Int = memScoped { Begin_onRemoveChild(prddpChild?.getPointer(this)) }
    fun Finish_onRemoveChild(): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_6(ptr))
    fun Begin_onDetach(): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_7(ptr))
    fun Finish_onDetach(): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_8(ptr))
    fun Begin_onAttach(prddpParent: CPointer<*>?): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_9(ptr, prddpParent))
    fun Begin_onAttach(prddpParent: CValuesRef<*>?): Int = memScoped { Begin_onAttach(prddpParent?.getPointer(this)) }
    fun Finish_onAttach(): Int = checkHresult(abiAsyncIDebugApplicationNodeEvents_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2e3aa3bu, 0xaa8du, 0x4ebfu, 0x84cd648b737b8c13uL)
    }
}

interface AsyncIDebugApplicationNodeEventsImpl {
    fun Begin_onAddChild(prddpChild: COpaquePointer?): Int
    fun Finish_onAddChild(): Int
    fun Begin_onRemoveChild(prddpChild: COpaquePointer?): Int
    fun Finish_onRemoveChild(): Int
    fun Begin_onDetach(): Int
    fun Finish_onDetach(): Int
    fun Begin_onAttach(prddpParent: COpaquePointer?): Int
    fun Finish_onAttach(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2e3aa3bu, 0xaa8du, 0x4ebfu, 0x84cd648b737b8c13uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2e3aa3bu, 0xaa8du, 0x4ebfu, 0x84cd648b737b8c13uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Begin_onAddChild(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Finish_onAddChild() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Begin_onRemoveChild(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Finish_onRemoveChild() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Begin_onDetach() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Finish_onDetach() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Begin_onAttach(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIDebugApplicationNodeEventsImpl).Finish_onAttach() } },
            ))
        }
    }
}

typealias BREAKPOINT_STATE = Int

const val BREAKPOINT_DELETED: Int = 0

const val BREAKPOINT_DISABLED: Int = 1

const val BREAKPOINT_ENABLED: Int = 2

typealias BREAKREASON = Int

const val BREAKREASON_STEP: Int = 0

const val BREAKREASON_BREAKPOINT: Int = 1

const val BREAKREASON_DEBUGGER_BLOCK: Int = 2

const val BREAKREASON_HOST_INITIATED: Int = 3

const val BREAKREASON_LANGUAGE_INITIATED: Int = 4

const val BREAKREASON_DEBUGGER_HALT: Int = 5

const val BREAKREASON_ERROR: Int = 6

const val BREAKREASON_JIT: Int = 7

const val BREAKREASON_MUTATION_BREAKPOINT: Int = 8

typealias BREAKRESUMEACTION = Int

const val BREAKRESUMEACTION_ABORT: Int = 0

const val BREAKRESUMEACTION_CONTINUE: Int = 1

const val BREAKRESUMEACTION_STEP_INTO: Int = 2

const val BREAKRESUMEACTION_STEP_OVER: Int = 3

const val BREAKRESUMEACTION_STEP_OUT: Int = 4

const val BREAKRESUMEACTION_IGNORE: Int = 5

const val BREAKRESUMEACTION_STEP_DOCUMENT: Int = 6

val CDebugDocumentHelper: CValue<GUID> get() = guidOf(0x83b8bca6u, 0x687cu, 0x11d0u, 0xa40500aa0060275cuL)

typealias DEBUG_EVENT_INFO_TYPE = Int

const val DEIT_GENERAL: Int = 0

const val DEIT_ASMJS_IN_DEBUGGING: Int = 1

const val DEIT_ASMJS_SUCCEEDED: Int = 2

const val DEIT_ASMJS_FAILED: Int = 3

typealias DEBUG_STACKFRAME_TYPE = Int

const val DST_SCRIPT_FRAME: Int = 0

const val DST_INTERNAL_FRAME: Int = 1

const val DST_INVOCATION_FRAME: Int = 2

typealias DOCUMENTNAMETYPE = Int

const val DOCUMENTNAMETYPE_APPNODE: Int = 0

const val DOCUMENTNAMETYPE_TITLE: Int = 1

const val DOCUMENTNAMETYPE_FILE_TAIL: Int = 2

const val DOCUMENTNAMETYPE_URL: Int = 3

const val DOCUMENTNAMETYPE_UNIQUE_TITLE: Int = 4

const val DOCUMENTNAMETYPE_SOURCE_MAP_URL: Int = 5

val DebugHelper: CValue<GUID> get() = guidOf(0xbfcc060u, 0x8c1du, 0x11d0u, 0xaccd00aa0060275cuL)

class DebugStackFrameDescriptor(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pdsf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMin: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwLim: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fFinal: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var punkFinal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DebugStackFrameDescriptor64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pdsf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMin: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwLim: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var fFinal: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var punkFinal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

val DefaultDebugSessionProvider: CValue<GUID> get() = guidOf(0x834128a2u, 0x51f4u, 0x11d0u, 0x8f2000805f2cd064uL)

typealias ERRORRESUMEACTION = Int

const val ERRORRESUMEACTION_ReexecuteErrorStatement: Int = 0

const val ERRORRESUMEACTION_AbortCallAndReturnErrorToCaller: Int = 1

const val ERRORRESUMEACTION_SkipErrorStatement: Int = 2

private fun abiIActiveScript_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScript_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveScript_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActiveScript_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScript_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveScript_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActiveScript_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIActiveScript_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveScript_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScript_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveScript_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveScript_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIActiveScript_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScript(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetScriptSite(pass: CPointer<*>?): Int = checkHresult(abiIActiveScript_3(ptr, pass))
    fun SetScriptSite(pass: CValuesRef<*>?): Int = memScoped { SetScriptSite(pass?.getPointer(this)) }
    fun GetScriptSite(riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIActiveScript_4(ptr, riid, ppvObject))
    fun GetScriptSite(riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { GetScriptSite(riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun SetScriptState(ss: Int): Int = checkHresult(abiIActiveScript_5(ptr, ss))
    fun GetScriptState(pssState: CPointer<*>?): Int = checkHresult(abiIActiveScript_6(ptr, pssState))
    fun GetScriptState(pssState: CValuesRef<*>?): Int = memScoped { GetScriptState(pssState?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIActiveScript_7(ptr))
    fun AddNamedItem(pstrName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveScript_8(ptr, pstrName, dwFlags))
    fun AddNamedItem(pstrName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddNamedItem(pstrName?.getPointer(this), dwFlags) }
    fun AddTypeLib(rguidTypeLib: CPointer<*>?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int = checkHresult(abiIActiveScript_9(ptr, rguidTypeLib, dwMajor, dwMinor, dwFlags))
    fun AddTypeLib(rguidTypeLib: CValuesRef<*>?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int = memScoped { AddTypeLib(rguidTypeLib?.getPointer(this), dwMajor, dwMinor, dwFlags) }
    fun GetScriptDispatch(pstrItemName: CPointer<*>?, ppdisp: CPointer<*>?): Int = checkHresult(abiIActiveScript_10(ptr, pstrItemName, ppdisp))
    fun GetScriptDispatch(pstrItemName: CValuesRef<*>?, ppdisp: CValuesRef<*>?): Int = memScoped { GetScriptDispatch(pstrItemName?.getPointer(this), ppdisp?.getPointer(this)) }
    fun GetCurrentScriptThreadID(pstidThread: CPointer<*>?): Int = checkHresult(abiIActiveScript_11(ptr, pstidThread))
    fun GetCurrentScriptThreadID(pstidThread: CValuesRef<*>?): Int = memScoped { GetCurrentScriptThreadID(pstidThread?.getPointer(this)) }
    fun GetScriptThreadID(dwWin32ThreadId: UInt, pstidThread: CPointer<*>?): Int = checkHresult(abiIActiveScript_12(ptr, dwWin32ThreadId, pstidThread))
    fun GetScriptThreadID(dwWin32ThreadId: UInt, pstidThread: CValuesRef<*>?): Int = memScoped { GetScriptThreadID(dwWin32ThreadId, pstidThread?.getPointer(this)) }
    fun GetScriptThreadState(stidThread: UInt, pstsState: CPointer<*>?): Int = checkHresult(abiIActiveScript_13(ptr, stidThread, pstsState))
    fun GetScriptThreadState(stidThread: UInt, pstsState: CValuesRef<*>?): Int = memScoped { GetScriptThreadState(stidThread, pstsState?.getPointer(this)) }
    fun InterruptScriptThread(stidThread: UInt, pexcepinfo: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveScript_14(ptr, stidThread, pexcepinfo, dwFlags))
    fun InterruptScriptThread(stidThread: UInt, pexcepinfo: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { InterruptScriptThread(stidThread, pexcepinfo?.getPointer(this), dwFlags) }
    fun Clone(ppscript: CPointer<*>?): Int = checkHresult(abiIActiveScript_15(ptr, ppscript))
    fun Clone(ppscript: CValuesRef<*>?): Int = memScoped { Clone(ppscript?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae1u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptImpl {
    fun SetScriptSite(pass: COpaquePointer?): Int
    fun GetScriptSite(riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun SetScriptState(ss: Int): Int
    fun GetScriptState(pssState: COpaquePointer?): Int
    fun Close(): Int
    fun AddNamedItem(pstrName: COpaquePointer?, dwFlags: UInt): Int
    fun AddTypeLib(rguidTypeLib: COpaquePointer?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int
    fun GetScriptDispatch(pstrItemName: COpaquePointer?, ppdisp: COpaquePointer?): Int
    fun GetCurrentScriptThreadID(pstidThread: COpaquePointer?): Int
    fun GetScriptThreadID(dwWin32ThreadId: UInt, pstidThread: COpaquePointer?): Int
    fun GetScriptThreadState(stidThread: UInt, pstsState: COpaquePointer?): Int
    fun InterruptScriptThread(stidThread: UInt, pexcepinfo: COpaquePointer?, dwFlags: UInt): Int
    fun Clone(ppscript: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae1u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb1a2ae1u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).SetScriptSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetScriptSite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptImpl).SetScriptState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetScriptState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IActiveScriptImpl).AddNamedItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveScriptImpl).AddTypeLib(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetScriptDispatch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetCurrentScriptThreadID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetScriptThreadID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).GetScriptThreadState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IActiveScriptImpl).InterruptScriptThread(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptAuthor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveScriptAuthor_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt())

private fun abiIActiveScriptAuthor_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt())

private fun abiIActiveScriptAuthor_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptAuthor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptAuthor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptAuthor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptAuthor_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIActiveScriptAuthor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptAuthor_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIActiveScriptAuthor_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIActiveScriptAuthor_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveScriptAuthor_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIActiveScriptAuthor_16(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IActiveScriptAuthor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddNamedItem(pszName: CPointer<*>?, dwFlags: UInt, pdisp: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_3(ptr, pszName, dwFlags, pdisp))
    fun AddNamedItem(pszName: CValuesRef<*>?, dwFlags: UInt, pdisp: CValuesRef<*>?): Int = memScoped { AddNamedItem(pszName?.getPointer(this), dwFlags, pdisp?.getPointer(this)) }
    fun AddScriptlet(pszDefaultName: CPointer<*>?, pszCode: CPointer<*>?, pszItemName: CPointer<*>?, pszSubItemName: CPointer<*>?, pszEventName: CPointer<*>?, pszDelimiter: CPointer<*>?, dwCookie: UInt, dwFlags: UInt): Int = checkHresult(abiIActiveScriptAuthor_4(ptr, pszDefaultName, pszCode, pszItemName, pszSubItemName, pszEventName, pszDelimiter, dwCookie, dwFlags))
    fun AddScriptlet(pszDefaultName: CValuesRef<*>?, pszCode: CValuesRef<*>?, pszItemName: CValuesRef<*>?, pszSubItemName: CValuesRef<*>?, pszEventName: CValuesRef<*>?, pszDelimiter: CValuesRef<*>?, dwCookie: UInt, dwFlags: UInt): Int = memScoped { AddScriptlet(pszDefaultName?.getPointer(this), pszCode?.getPointer(this), pszItemName?.getPointer(this), pszSubItemName?.getPointer(this), pszEventName?.getPointer(this), pszDelimiter?.getPointer(this), dwCookie, dwFlags) }
    fun ParseScriptText(pszCode: CPointer<*>?, pszItemName: CPointer<*>?, pszDelimiter: CPointer<*>?, dwCookie: UInt, dwFlags: UInt): Int = checkHresult(abiIActiveScriptAuthor_5(ptr, pszCode, pszItemName, pszDelimiter, dwCookie, dwFlags))
    fun ParseScriptText(pszCode: CValuesRef<*>?, pszItemName: CValuesRef<*>?, pszDelimiter: CValuesRef<*>?, dwCookie: UInt, dwFlags: UInt): Int = memScoped { ParseScriptText(pszCode?.getPointer(this), pszItemName?.getPointer(this), pszDelimiter?.getPointer(this), dwCookie, dwFlags) }
    fun GetScriptTextAttributes(pszCode: CPointer<*>?, cch: UInt, pszDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_6(ptr, pszCode, cch, pszDelimiter, dwFlags, pattr))
    fun GetScriptTextAttributes(pszCode: CValuesRef<*>?, cch: UInt, pszDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptTextAttributes(pszCode?.getPointer(this), cch, pszDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun GetScriptletTextAttributes(pszCode: CPointer<*>?, cch: UInt, pszDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_7(ptr, pszCode, cch, pszDelimiter, dwFlags, pattr))
    fun GetScriptletTextAttributes(pszCode: CValuesRef<*>?, cch: UInt, pszDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptletTextAttributes(pszCode?.getPointer(this), cch, pszDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun GetRoot(ppsp: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_8(ptr, ppsp))
    fun GetRoot(ppsp: CValuesRef<*>?): Int = memScoped { GetRoot(ppsp?.getPointer(this)) }
    fun GetLanguageFlags(pgrfasa: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_9(ptr, pgrfasa))
    fun GetLanguageFlags(pgrfasa: CValuesRef<*>?): Int = memScoped { GetLanguageFlags(pgrfasa?.getPointer(this)) }
    fun GetEventHandler(pdisp: CPointer<*>?, pszItem: CPointer<*>?, pszSubItem: CPointer<*>?, pszEvent: CPointer<*>?, ppse: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_10(ptr, pdisp, pszItem, pszSubItem, pszEvent, ppse))
    fun GetEventHandler(pdisp: CValuesRef<*>?, pszItem: CValuesRef<*>?, pszSubItem: CValuesRef<*>?, pszEvent: CValuesRef<*>?, ppse: CValuesRef<*>?): Int = memScoped { GetEventHandler(pdisp?.getPointer(this), pszItem?.getPointer(this), pszSubItem?.getPointer(this), pszEvent?.getPointer(this), ppse?.getPointer(this)) }
    fun RemoveNamedItem(pszName: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_11(ptr, pszName))
    fun RemoveNamedItem(pszName: CValuesRef<*>?): Int = memScoped { RemoveNamedItem(pszName?.getPointer(this)) }
    fun AddTypeLib(rguidTypeLib: CPointer<*>?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int = checkHresult(abiIActiveScriptAuthor_12(ptr, rguidTypeLib, dwMajor, dwMinor, dwFlags))
    fun AddTypeLib(rguidTypeLib: CValuesRef<*>?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int = memScoped { AddTypeLib(rguidTypeLib?.getPointer(this), dwMajor, dwMinor, dwFlags) }
    fun RemoveTypeLib(rguidTypeLib: CPointer<*>?, dwMajor: UInt, dwMinor: UInt): Int = checkHresult(abiIActiveScriptAuthor_13(ptr, rguidTypeLib, dwMajor, dwMinor))
    fun RemoveTypeLib(rguidTypeLib: CValuesRef<*>?, dwMajor: UInt, dwMinor: UInt): Int = memScoped { RemoveTypeLib(rguidTypeLib?.getPointer(this), dwMajor, dwMinor) }
    fun GetChars(fRequestedList: UInt, pbstrChars: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_14(ptr, fRequestedList, pbstrChars))
    fun GetChars(fRequestedList: UInt, pbstrChars: CValuesRef<*>?): Int = memScoped { GetChars(fRequestedList, pbstrChars?.getPointer(this)) }
    fun GetInfoFromContext(pszCode: CPointer<*>?, cchCode: UInt, ichCurrentPosition: UInt, dwListTypesRequested: UInt, pdwListTypesProvided: CPointer<*>?, pichListAnchorPosition: CPointer<*>?, pichFuncAnchorPosition: CPointer<*>?, pmemid: CPointer<*>?, piCurrentParameter: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_15(ptr, pszCode, cchCode, ichCurrentPosition, dwListTypesRequested, pdwListTypesProvided, pichListAnchorPosition, pichFuncAnchorPosition, pmemid, piCurrentParameter, ppunk))
    fun GetInfoFromContext(pszCode: CValuesRef<*>?, cchCode: UInt, ichCurrentPosition: UInt, dwListTypesRequested: UInt, pdwListTypesProvided: CValuesRef<*>?, pichListAnchorPosition: CValuesRef<*>?, pichFuncAnchorPosition: CValuesRef<*>?, pmemid: CValuesRef<*>?, piCurrentParameter: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetInfoFromContext(pszCode?.getPointer(this), cchCode, ichCurrentPosition, dwListTypesRequested, pdwListTypesProvided?.getPointer(this), pichListAnchorPosition?.getPointer(this), pichFuncAnchorPosition?.getPointer(this), pmemid?.getPointer(this), piCurrentParameter?.getPointer(this), ppunk?.getPointer(this)) }
    fun IsCommitChar(ch: UShort, pfcommit: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthor_16(ptr, ch, pfcommit))
    fun IsCommitChar(ch: UShort, pfcommit: CValuesRef<*>?): Int = memScoped { IsCommitChar(ch, pfcommit?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c109da0u, 0x7006u, 0x11d1u, 0xb36c00a0c911e8b2uL)
    }
}

interface IActiveScriptAuthorImpl {
    fun AddNamedItem(pszName: COpaquePointer?, dwFlags: UInt, pdisp: COpaquePointer?): Int
    fun AddScriptlet(pszDefaultName: COpaquePointer?, pszCode: COpaquePointer?, pszItemName: COpaquePointer?, pszSubItemName: COpaquePointer?, pszEventName: COpaquePointer?, pszDelimiter: COpaquePointer?, dwCookie: UInt, dwFlags: UInt): Int
    fun ParseScriptText(pszCode: COpaquePointer?, pszItemName: COpaquePointer?, pszDelimiter: COpaquePointer?, dwCookie: UInt, dwFlags: UInt): Int
    fun GetScriptTextAttributes(pszCode: COpaquePointer?, cch: UInt, pszDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun GetScriptletTextAttributes(pszCode: COpaquePointer?, cch: UInt, pszDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun GetRoot(ppsp: COpaquePointer?): Int
    fun GetLanguageFlags(pgrfasa: COpaquePointer?): Int
    fun GetEventHandler(pdisp: COpaquePointer?, pszItem: COpaquePointer?, pszSubItem: COpaquePointer?, pszEvent: COpaquePointer?, ppse: COpaquePointer?): Int
    fun RemoveNamedItem(pszName: COpaquePointer?): Int
    fun AddTypeLib(rguidTypeLib: COpaquePointer?, dwMajor: UInt, dwMinor: UInt, dwFlags: UInt): Int
    fun RemoveTypeLib(rguidTypeLib: COpaquePointer?, dwMajor: UInt, dwMinor: UInt): Int
    fun GetChars(fRequestedList: UInt, pbstrChars: COpaquePointer?): Int
    fun GetInfoFromContext(pszCode: COpaquePointer?, cchCode: UInt, ichCurrentPosition: UInt, dwListTypesRequested: UInt, pdwListTypesProvided: COpaquePointer?, pichListAnchorPosition: COpaquePointer?, pichFuncAnchorPosition: COpaquePointer?, pmemid: COpaquePointer?, piCurrentParameter: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun IsCommitChar(ch: UShort, pfcommit: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c109da0u, 0x7006u, 0x11d1u, 0xb36c00a0c911e8b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c109da0u, 0x7006u, 0x11d1u, 0xb36c00a0c911e8b2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).AddNamedItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt -> implemented(self) { (it as IActiveScriptAuthorImpl).AddScriptlet(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt -> implemented(self) { (it as IActiveScriptAuthorImpl).ParseScriptText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetScriptTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetScriptletTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetLanguageFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).RemoveNamedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveScriptAuthorImpl).AddTypeLib(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptAuthorImpl).RemoveTypeLib(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetChars(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).GetInfoFromContext(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorImpl).IsCommitChar(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptAuthorProcedure_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7))

open class IActiveScriptAuthorProcedure(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseProcedureText(pszCode: CPointer<*>?, pszFormalParams: CPointer<*>?, pszProcedureName: CPointer<*>?, pszItemName: CPointer<*>?, pszDelimiter: CPointer<*>?, dwCookie: UInt, dwFlags: UInt, pdispFor: CPointer<*>?): Int = checkHresult(abiIActiveScriptAuthorProcedure_3(ptr, pszCode, pszFormalParams, pszProcedureName, pszItemName, pszDelimiter, dwCookie, dwFlags, pdispFor))
    fun ParseProcedureText(pszCode: CValuesRef<*>?, pszFormalParams: CValuesRef<*>?, pszProcedureName: CValuesRef<*>?, pszItemName: CValuesRef<*>?, pszDelimiter: CValuesRef<*>?, dwCookie: UInt, dwFlags: UInt, pdispFor: CValuesRef<*>?): Int = memScoped { ParseProcedureText(pszCode?.getPointer(this), pszFormalParams?.getPointer(this), pszProcedureName?.getPointer(this), pszItemName?.getPointer(this), pszDelimiter?.getPointer(this), dwCookie, dwFlags, pdispFor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e2d4b70u, 0xbd9au, 0x11d0u, 0x933600a0c90dcaa9uL)
    }
}

interface IActiveScriptAuthorProcedureImpl {
    fun ParseProcedureText(pszCode: COpaquePointer?, pszFormalParams: COpaquePointer?, pszProcedureName: COpaquePointer?, pszItemName: COpaquePointer?, pszDelimiter: COpaquePointer?, dwCookie: UInt, dwFlags: UInt, pdispFor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e2d4b70u, 0xbd9au, 0x11d0u, 0x933600a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e2d4b70u, 0xbd9au, 0x11d0u, 0x933600a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IActiveScriptAuthorProcedureImpl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIActiveScriptDebug32_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptDebug32_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptDebug32_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class IActiveScriptDebug32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetScriptTextAttributes(pstrCode: CPointer<*>?, uNumCodeChars: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug32_3(ptr, pstrCode, uNumCodeChars, pstrDelimiter, dwFlags, pattr))
    fun GetScriptTextAttributes(pstrCode: CValuesRef<*>?, uNumCodeChars: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptTextAttributes(pstrCode?.getPointer(this), uNumCodeChars, pstrDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun GetScriptletTextAttributes(pstrCode: CPointer<*>?, uNumCodeChars: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug32_4(ptr, pstrCode, uNumCodeChars, pstrDelimiter, dwFlags, pattr))
    fun GetScriptletTextAttributes(pstrCode: CValuesRef<*>?, uNumCodeChars: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptletTextAttributes(pstrCode?.getPointer(this), uNumCodeChars, pstrDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun EnumCodeContextsOfPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppescc: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug32_5(ptr, dwSourceContext, uCharacterOffset, uNumChars, ppescc))
    fun EnumCodeContextsOfPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppescc: CValuesRef<*>?): Int = memScoped { EnumCodeContextsOfPosition(dwSourceContext, uCharacterOffset, uNumChars, ppescc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c10u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IActiveScriptDebug32Impl {
    fun GetScriptTextAttributes(pstrCode: COpaquePointer?, uNumCodeChars: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun GetScriptletTextAttributes(pstrCode: COpaquePointer?, uNumCodeChars: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun EnumCodeContextsOfPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppescc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c10u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c10u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug32Impl).GetScriptTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug32Impl).GetScriptletTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug32Impl).EnumCodeContextsOfPosition(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIActiveScriptDebug64_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptDebug64_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptDebug64_5(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), address(a3))

open class IActiveScriptDebug64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetScriptTextAttributes(pstrCode: CPointer<*>?, uNumCodeChars: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug64_3(ptr, pstrCode, uNumCodeChars, pstrDelimiter, dwFlags, pattr))
    fun GetScriptTextAttributes(pstrCode: CValuesRef<*>?, uNumCodeChars: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptTextAttributes(pstrCode?.getPointer(this), uNumCodeChars, pstrDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun GetScriptletTextAttributes(pstrCode: CPointer<*>?, uNumCodeChars: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug64_4(ptr, pstrCode, uNumCodeChars, pstrDelimiter, dwFlags, pattr))
    fun GetScriptletTextAttributes(pstrCode: CValuesRef<*>?, uNumCodeChars: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptletTextAttributes(pstrCode?.getPointer(this), uNumCodeChars, pstrDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun EnumCodeContextsOfPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppescc: CPointer<*>?): Int = checkHresult(abiIActiveScriptDebug64_5(ptr, dwSourceContext, uCharacterOffset, uNumChars, ppescc))
    fun EnumCodeContextsOfPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppescc: CValuesRef<*>?): Int = memScoped { EnumCodeContextsOfPosition(dwSourceContext, uCharacterOffset, uNumChars, ppescc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc437e23u, 0xf5b8u, 0x47f4u, 0xbb797d1ce5483b86uL)
    }
}

interface IActiveScriptDebug64Impl {
    fun GetScriptTextAttributes(pstrCode: COpaquePointer?, uNumCodeChars: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun GetScriptletTextAttributes(pstrCode: COpaquePointer?, uNumCodeChars: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun EnumCodeContextsOfPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppescc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc437e23u, 0xf5b8u, 0x47f4u, 0xbb797d1ce5483b86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc437e23u, 0xf5b8u, 0x47f4u, 0xbb797d1ce5483b86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug64Impl).GetScriptTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug64Impl).GetScriptletTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptDebug64Impl).EnumCodeContextsOfPosition(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIActiveScriptEncode_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptEncode_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIActiveScriptEncode_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptEncode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EncodeSection(pchIn: CPointer<*>?, cchIn: UInt, pchOut: CPointer<*>?, cchOut: UInt, pcchRet: CPointer<*>?): Int = checkHresult(abiIActiveScriptEncode_3(ptr, pchIn, cchIn, pchOut, cchOut, pcchRet))
    fun EncodeSection(pchIn: CValuesRef<*>?, cchIn: UInt, pchOut: CValuesRef<*>?, cchOut: UInt, pcchRet: CValuesRef<*>?): Int = memScoped { EncodeSection(pchIn?.getPointer(this), cchIn, pchOut?.getPointer(this), cchOut, pcchRet?.getPointer(this)) }
    fun DecodeScript(pchIn: CPointer<*>?, cchIn: UInt, pchOut: CPointer<*>?, cchOut: UInt, pcchRet: CPointer<*>?): Int = checkHresult(abiIActiveScriptEncode_4(ptr, pchIn, cchIn, pchOut, cchOut, pcchRet))
    fun DecodeScript(pchIn: CValuesRef<*>?, cchIn: UInt, pchOut: CValuesRef<*>?, cchOut: UInt, pcchRet: CValuesRef<*>?): Int = memScoped { DecodeScript(pchIn?.getPointer(this), cchIn, pchOut?.getPointer(this), cchOut, pcchRet?.getPointer(this)) }
    fun GetEncodeProgId(pbstrOut: CPointer<*>?): Int = checkHresult(abiIActiveScriptEncode_5(ptr, pbstrOut))
    fun GetEncodeProgId(pbstrOut: CValuesRef<*>?): Int = memScoped { GetEncodeProgId(pbstrOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae3u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptEncodeImpl {
    fun EncodeSection(pchIn: COpaquePointer?, cchIn: UInt, pchOut: COpaquePointer?, cchOut: UInt, pcchRet: COpaquePointer?): Int
    fun DecodeScript(pchIn: COpaquePointer?, cchIn: UInt, pchOut: COpaquePointer?, cchOut: UInt, pcchRet: COpaquePointer?): Int
    fun GetEncodeProgId(pbstrOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae3u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb1a2ae3u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptEncodeImpl).EncodeSection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptEncodeImpl).DecodeScript(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptEncodeImpl).GetEncodeProgId(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptError_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptError_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveScriptError_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetExceptionInfo(pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptError_3(ptr, pexcepinfo))
    fun GetExceptionInfo(pexcepinfo: CValuesRef<*>?): Int = memScoped { GetExceptionInfo(pexcepinfo?.getPointer(this)) }
    fun GetSourcePosition(pdwSourceContext: CPointer<*>?, pulLineNumber: CPointer<*>?, plCharacterPosition: CPointer<*>?): Int = checkHresult(abiIActiveScriptError_4(ptr, pdwSourceContext, pulLineNumber, plCharacterPosition))
    fun GetSourcePosition(pdwSourceContext: CValuesRef<*>?, pulLineNumber: CValuesRef<*>?, plCharacterPosition: CValuesRef<*>?): Int = memScoped { GetSourcePosition(pdwSourceContext?.getPointer(this), pulLineNumber?.getPointer(this), plCharacterPosition?.getPointer(this)) }
    fun GetSourceLineText(pbstrSourceLine: CPointer<*>?): Int = checkHresult(abiIActiveScriptError_5(ptr, pbstrSourceLine))
    fun GetSourceLineText(pbstrSourceLine: CValuesRef<*>?): Int = memScoped { GetSourceLineText(pbstrSourceLine?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptErrorImpl {
    fun GetExceptionInfo(pexcepinfo: COpaquePointer?): Int
    fun GetSourcePosition(pdwSourceContext: COpaquePointer?, pulLineNumber: COpaquePointer?, plCharacterPosition: COpaquePointer?): Int
    fun GetSourceLineText(pbstrSourceLine: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorImpl).GetExceptionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorImpl).GetSourcePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorImpl).GetSourceLineText(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptError64_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IActiveScriptError64(ptr: COpaquePointer) : IActiveScriptError(ptr) {
    fun GetSourcePosition64(pdwSourceContext: CPointer<*>?, pulLineNumber: CPointer<*>?, plCharacterPosition: CPointer<*>?): Int = checkHresult(abiIActiveScriptError64_6(ptr, pdwSourceContext, pulLineNumber, plCharacterPosition))
    fun GetSourcePosition64(pdwSourceContext: CValuesRef<*>?, pulLineNumber: CValuesRef<*>?, plCharacterPosition: CValuesRef<*>?): Int = memScoped { GetSourcePosition64(pdwSourceContext?.getPointer(this), pulLineNumber?.getPointer(this), plCharacterPosition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21fb2a1u, 0x5b8fu, 0x4963u, 0x8c2121450f84ed7fuL)
    }
}

interface IActiveScriptError64Impl : IActiveScriptErrorImpl {
    fun GetSourcePosition64(pdwSourceContext: COpaquePointer?, pulLineNumber: COpaquePointer?, plCharacterPosition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21fb2a1u, 0x5b8fu, 0x4963u, 0x8c2121450f84ed7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb21fb2a1u, 0x5b8fu, 0x4963u, 0x8c2121450f84ed7fuL), guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptError64Impl).GetExceptionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptError64Impl).GetSourcePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptError64Impl).GetSourceLineText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptError64Impl).GetSourcePosition64(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveScriptErrorDebug_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptErrorDebug_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptErrorDebug(ptr: COpaquePointer) : IActiveScriptError(ptr) {
    fun GetDocumentContext(ppssc: CPointer<*>?): Int = checkHresult(abiIActiveScriptErrorDebug_6(ptr, ppssc))
    fun GetDocumentContext(ppssc: CValuesRef<*>?): Int = memScoped { GetDocumentContext(ppssc?.getPointer(this)) }
    fun GetStackFrame(ppdsf: CPointer<*>?): Int = checkHresult(abiIActiveScriptErrorDebug_7(ptr, ppdsf))
    fun GetStackFrame(ppdsf: CValuesRef<*>?): Int = memScoped { GetStackFrame(ppdsf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c12u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IActiveScriptErrorDebugImpl : IActiveScriptErrorImpl {
    fun GetDocumentContext(ppssc: COpaquePointer?): Int
    fun GetStackFrame(ppdsf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c12u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c12u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebugImpl).GetExceptionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebugImpl).GetSourcePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebugImpl).GetSourceLineText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebugImpl).GetDocumentContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebugImpl).GetStackFrame(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptErrorDebug110_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptErrorDebug110(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetExceptionThrownKind(pExceptionKind: CPointer<*>?): Int = checkHresult(abiIActiveScriptErrorDebug110_3(ptr, pExceptionKind))
    fun GetExceptionThrownKind(pExceptionKind: CValuesRef<*>?): Int = memScoped { GetExceptionThrownKind(pExceptionKind?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x516e42b6u, 0x89a8u, 0x4530u, 0x937b5f0708431442uL)
    }
}

interface IActiveScriptErrorDebug110Impl {
    fun GetExceptionThrownKind(pExceptionKind: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x516e42b6u, 0x89a8u, 0x4530u, 0x937b5f0708431442uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x516e42b6u, 0x89a8u, 0x4530u, 0x937b5f0708431442uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptErrorDebug110Impl).GetExceptionThrownKind(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptGarbageCollector_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IActiveScriptGarbageCollector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CollectGarbage(scriptgctype: Int): Int = checkHresult(abiIActiveScriptGarbageCollector_3(ptr, scriptgctype))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aa2c4a0u, 0x2b53u, 0x11d4u, 0xa2a000104bd35090uL)
    }
}

interface IActiveScriptGarbageCollectorImpl {
    fun CollectGarbage(scriptgctype: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aa2c4a0u, 0x2b53u, 0x11d4u, 0xa2a000104bd35090uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6aa2c4a0u, 0x2b53u, 0x11d4u, 0xa2a000104bd35090uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptGarbageCollectorImpl).CollectGarbage(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptHostEncode_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IActiveScriptHostEncode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EncodeScriptHostFile(bstrInFile: CPointer<*>?, pbstrOutFile: CPointer<*>?, cFlags: UInt, bstrDefaultLang: CPointer<*>?): Int = checkHresult(abiIActiveScriptHostEncode_3(ptr, bstrInFile, pbstrOutFile, cFlags, bstrDefaultLang))
    fun EncodeScriptHostFile(bstrInFile: CValuesRef<*>?, pbstrOutFile: CValuesRef<*>?, cFlags: UInt, bstrDefaultLang: CValuesRef<*>?): Int = memScoped { EncodeScriptHostFile(bstrInFile?.getPointer(this), pbstrOutFile?.getPointer(this), cFlags, bstrDefaultLang?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbee9b76eu, 0xcfe3u, 0x11d1u, 0xb74700c04fc2b085uL)
    }
}

interface IActiveScriptHostEncodeImpl {
    fun EncodeScriptHostFile(bstrInFile: COpaquePointer?, pbstrOutFile: COpaquePointer?, cFlags: UInt, bstrDefaultLang: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbee9b76eu, 0xcfe3u, 0x11d1u, 0xb74700c04fc2b085uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbee9b76eu, 0xcfe3u, 0x11d1u, 0xb74700c04fc2b085uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptHostEncodeImpl).EncodeScriptHostFile(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIActiveScriptParse32_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveScriptParse32_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: UInt, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt(), a8.toInt(), address(a9), address(a10))

private fun abiIActiveScriptParse32_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), a6.toInt(), address(a7), address(a8))

open class IActiveScriptParse32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitNew(): Int = checkHresult(abiIActiveScriptParse32_3(ptr))
    fun AddScriptlet(pstrDefaultName: CPointer<*>?, pstrCode: CPointer<*>?, pstrItemName: CPointer<*>?, pstrSubItemName: CPointer<*>?, pstrEventName: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: CPointer<*>?, pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptParse32_4(ptr, pstrDefaultName, pstrCode, pstrItemName, pstrSubItemName, pstrEventName, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, pbstrName, pexcepinfo))
    fun AddScriptlet(pstrDefaultName: CValuesRef<*>?, pstrCode: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, pstrSubItemName: CValuesRef<*>?, pstrEventName: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?): Int = memScoped { AddScriptlet(pstrDefaultName?.getPointer(this), pstrCode?.getPointer(this), pstrItemName?.getPointer(this), pstrSubItemName?.getPointer(this), pstrEventName?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, pbstrName?.getPointer(this), pexcepinfo?.getPointer(this)) }
    fun ParseScriptText(pstrCode: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptParse32_5(ptr, pstrCode, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, pvarResult, pexcepinfo))
    fun ParseScriptText(pstrCode: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?): Int = memScoped { ParseScriptText(pstrCode?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, pvarResult?.getPointer(this), pexcepinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae2u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptParse32Impl {
    fun InitNew(): Int
    fun AddScriptlet(pstrDefaultName: COpaquePointer?, pstrCode: COpaquePointer?, pstrItemName: COpaquePointer?, pstrSubItemName: COpaquePointer?, pstrEventName: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: COpaquePointer?, pexcepinfo: COpaquePointer?): Int
    fun ParseScriptText(pstrCode: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: COpaquePointer?, pexcepinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb1a2ae2u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb1a2ae2u, 0xa4f9u, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse32Impl).InitNew() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse32Impl).AddScriptlet(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse32Impl).ParseScriptText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIActiveScriptParse64_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveScriptParse64_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: ULong, a7: UInt, a8: UInt, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toLong(), a7.toInt(), a8.toInt(), address(a9), address(a10))

private fun abiIActiveScriptParse64_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong, a5: UInt, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toLong(), a5.toInt(), a6.toInt(), address(a7), address(a8))

open class IActiveScriptParse64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitNew(): Int = checkHresult(abiIActiveScriptParse64_3(ptr))
    fun AddScriptlet(pstrDefaultName: CPointer<*>?, pstrCode: CPointer<*>?, pstrItemName: CPointer<*>?, pstrSubItemName: CPointer<*>?, pstrEventName: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: CPointer<*>?, pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptParse64_4(ptr, pstrDefaultName, pstrCode, pstrItemName, pstrSubItemName, pstrEventName, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, pbstrName, pexcepinfo))
    fun AddScriptlet(pstrDefaultName: CValuesRef<*>?, pstrCode: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, pstrSubItemName: CValuesRef<*>?, pstrEventName: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?): Int = memScoped { AddScriptlet(pstrDefaultName?.getPointer(this), pstrCode?.getPointer(this), pstrItemName?.getPointer(this), pstrSubItemName?.getPointer(this), pstrEventName?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, pbstrName?.getPointer(this), pexcepinfo?.getPointer(this)) }
    fun ParseScriptText(pstrCode: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptParse64_5(ptr, pstrCode, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, pvarResult, pexcepinfo))
    fun ParseScriptText(pstrCode: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?): Int = memScoped { ParseScriptText(pstrCode?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, pvarResult?.getPointer(this), pexcepinfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7ef7658u, 0xe1eeu, 0x480eu, 0x97ead52cb4d76d17uL)
    }
}

interface IActiveScriptParse64Impl {
    fun InitNew(): Int
    fun AddScriptlet(pstrDefaultName: COpaquePointer?, pstrCode: COpaquePointer?, pstrItemName: COpaquePointer?, pstrSubItemName: COpaquePointer?, pstrEventName: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pbstrName: COpaquePointer?, pexcepinfo: COpaquePointer?): Int
    fun ParseScriptText(pstrCode: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, pvarResult: COpaquePointer?, pexcepinfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7ef7658u, 0xe1eeu, 0x480eu, 0x97ead52cb4d76d17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7ef7658u, 0xe1eeu, 0x480eu, 0x97ead52cb4d76d17uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse64Impl).InitNew() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: ULong, a7: UInt, a8: UInt, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse64Impl).AddScriptlet(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong, a5: UInt, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IActiveScriptParse64Impl).ParseScriptText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

open class IActiveScriptParseProcedure2_32(ptr: COpaquePointer) : IActiveScriptParseProcedure32(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71ee5b20u, 0xfb04u, 0x11d1u, 0xb3a800a0c911e8b2uL)
    }
}

interface IActiveScriptParseProcedure2_32Impl : IActiveScriptParseProcedure32Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71ee5b20u, 0xfb04u, 0x11d1u, 0xb3a800a0c911e8b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71ee5b20u, 0xfb04u, 0x11d1u, 0xb3a800a0c911e8b2uL), guidOf(0xaa5b6a80u, 0xb834u, 0x11d0u, 0x932f00a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedure2_32Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

open class IActiveScriptParseProcedure2_64(ptr: COpaquePointer) : IActiveScriptParseProcedure64(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe7c4271u, 0x210cu, 0x448du, 0x9f5476dab7047b28uL)
    }
}

interface IActiveScriptParseProcedure2_64Impl : IActiveScriptParseProcedure64Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe7c4271u, 0x210cu, 0x448du, 0x9f5476dab7047b28uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfe7c4271u, 0x210cu, 0x448du, 0x9f5476dab7047b28uL), guidOf(0xc64713b6u, 0xe029u, 0x4cc5u, 0x9200438b72890b6auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: ULong, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedure2_64Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIActiveScriptParseProcedure32_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: UInt, a9: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt(), a8.toInt(), address(a9))

open class IActiveScriptParseProcedure32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseProcedureText(pstrCode: CPointer<*>?, pstrFormalParams: CPointer<*>?, pstrProcedureName: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CPointer<*>?): Int = checkHresult(abiIActiveScriptParseProcedure32_3(ptr, pstrCode, pstrFormalParams, pstrProcedureName, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp))
    fun ParseProcedureText(pstrCode: CValuesRef<*>?, pstrFormalParams: CValuesRef<*>?, pstrProcedureName: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CValuesRef<*>?): Int = memScoped { ParseProcedureText(pstrCode?.getPointer(this), pstrFormalParams?.getPointer(this), pstrProcedureName?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa5b6a80u, 0xb834u, 0x11d0u, 0x932f00a0c90dcaa9uL)
    }
}

interface IActiveScriptParseProcedure32Impl {
    fun ParseProcedureText(pstrCode: COpaquePointer?, pstrFormalParams: COpaquePointer?, pstrProcedureName: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa5b6a80u, 0xb834u, 0x11d0u, 0x932f00a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa5b6a80u, 0xb834u, 0x11d0u, 0x932f00a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedure32Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIActiveScriptParseProcedure64_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: ULong, a7: UInt, a8: UInt, a9: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toLong(), a7.toInt(), a8.toInt(), address(a9))

open class IActiveScriptParseProcedure64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseProcedureText(pstrCode: CPointer<*>?, pstrFormalParams: CPointer<*>?, pstrProcedureName: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CPointer<*>?): Int = checkHresult(abiIActiveScriptParseProcedure64_3(ptr, pstrCode, pstrFormalParams, pstrProcedureName, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp))
    fun ParseProcedureText(pstrCode: CValuesRef<*>?, pstrFormalParams: CValuesRef<*>?, pstrProcedureName: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CValuesRef<*>?): Int = memScoped { ParseProcedureText(pstrCode?.getPointer(this), pstrFormalParams?.getPointer(this), pstrProcedureName?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc64713b6u, 0xe029u, 0x4cc5u, 0x9200438b72890b6auL)
    }
}

interface IActiveScriptParseProcedure64Impl {
    fun ParseProcedureText(pstrCode: COpaquePointer?, pstrFormalParams: COpaquePointer?, pstrProcedureName: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc64713b6u, 0xe029u, 0x4cc5u, 0x9200438b72890b6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc64713b6u, 0xe029u, 0x4cc5u, 0x9200438b72890b6auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: ULong, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedure64Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIActiveScriptParseProcedureOld32_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UInt, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8))

open class IActiveScriptParseProcedureOld32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseProcedureText(pstrCode: CPointer<*>?, pstrFormalParams: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CPointer<*>?): Int = checkHresult(abiIActiveScriptParseProcedureOld32_3(ptr, pstrCode, pstrFormalParams, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp))
    fun ParseProcedureText(pstrCode: CValuesRef<*>?, pstrFormalParams: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CValuesRef<*>?): Int = memScoped { ParseProcedureText(pstrCode?.getPointer(this), pstrFormalParams?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cff0050u, 0x6fddu, 0x11d0u, 0x932800a0c90dcaa9uL)
    }
}

interface IActiveScriptParseProcedureOld32Impl {
    fun ParseProcedureText(pstrCode: COpaquePointer?, pstrFormalParams: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: UInt, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cff0050u, 0x6fddu, 0x11d0u, 0x932800a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cff0050u, 0x6fddu, 0x11d0u, 0x932800a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedureOld32Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIActiveScriptParseProcedureOld64_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong, a6: UInt, a7: UInt, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toLong(), a6.toInt(), a7.toInt(), address(a8))

open class IActiveScriptParseProcedureOld64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseProcedureText(pstrCode: CPointer<*>?, pstrFormalParams: CPointer<*>?, pstrItemName: CPointer<*>?, punkContext: CPointer<*>?, pstrDelimiter: CPointer<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CPointer<*>?): Int = checkHresult(abiIActiveScriptParseProcedureOld64_3(ptr, pstrCode, pstrFormalParams, pstrItemName, punkContext, pstrDelimiter, dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp))
    fun ParseProcedureText(pstrCode: CValuesRef<*>?, pstrFormalParams: CValuesRef<*>?, pstrItemName: CValuesRef<*>?, punkContext: CValuesRef<*>?, pstrDelimiter: CValuesRef<*>?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: CValuesRef<*>?): Int = memScoped { ParseProcedureText(pstrCode?.getPointer(this), pstrFormalParams?.getPointer(this), pstrItemName?.getPointer(this), punkContext?.getPointer(this), pstrDelimiter?.getPointer(this), dwSourceContextCookie, ulStartingLineNumber, dwFlags, ppdisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21f57128u, 0x8c9u, 0x4638u, 0xba1222d15d88dc5cuL)
    }
}

interface IActiveScriptParseProcedureOld64Impl {
    fun ParseProcedureText(pstrCode: COpaquePointer?, pstrFormalParams: COpaquePointer?, pstrItemName: COpaquePointer?, punkContext: COpaquePointer?, pstrDelimiter: COpaquePointer?, dwSourceContextCookie: ULong, ulStartingLineNumber: UInt, dwFlags: UInt, ppdisp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21f57128u, 0x8c9u, 0x4638u, 0xba1222d15d88dc5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21f57128u, 0x8c9u, 0x4638u, 0xba1222d15d88dc5cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong, a6: UInt, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IActiveScriptParseProcedureOld64Impl).ParseProcedureText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerCallback_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveScriptProfilerCallback_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActiveScriptProfilerCallback_5(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIActiveScriptProfilerCallback_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIActiveScriptProfilerCallback_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIActiveScriptProfilerCallback_8(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IActiveScriptProfilerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(dwContext: UInt): Int = checkHresult(abiIActiveScriptProfilerCallback_3(ptr, dwContext))
    fun Shutdown(hrReason: Int): Int = checkHresult(abiIActiveScriptProfilerCallback_4(ptr, hrReason))
    fun ScriptCompiled(scriptId: Int, type: Int, pIDebugDocumentContext: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerCallback_5(ptr, scriptId, type, pIDebugDocumentContext))
    fun ScriptCompiled(scriptId: Int, type: Int, pIDebugDocumentContext: CValuesRef<*>?): Int = memScoped { ScriptCompiled(scriptId, type, pIDebugDocumentContext?.getPointer(this)) }
    fun FunctionCompiled(functionId: Int, scriptId: Int, pwszFunctionName: CPointer<*>?, pwszFunctionNameHint: CPointer<*>?, pIDebugDocumentContext: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerCallback_6(ptr, functionId, scriptId, pwszFunctionName, pwszFunctionNameHint, pIDebugDocumentContext))
    fun FunctionCompiled(functionId: Int, scriptId: Int, pwszFunctionName: CValuesRef<*>?, pwszFunctionNameHint: CValuesRef<*>?, pIDebugDocumentContext: CValuesRef<*>?): Int = memScoped { FunctionCompiled(functionId, scriptId, pwszFunctionName?.getPointer(this), pwszFunctionNameHint?.getPointer(this), pIDebugDocumentContext?.getPointer(this)) }
    fun OnFunctionEnter(scriptId: Int, functionId: Int): Int = checkHresult(abiIActiveScriptProfilerCallback_7(ptr, scriptId, functionId))
    fun OnFunctionExit(scriptId: Int, functionId: Int): Int = checkHresult(abiIActiveScriptProfilerCallback_8(ptr, scriptId, functionId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740eca23u, 0x7d9du, 0x42e5u, 0xba9df8b24b1c7a9buL)
    }
}

interface IActiveScriptProfilerCallbackImpl {
    fun Initialize(dwContext: UInt): Int
    fun Shutdown(hrReason: Int): Int
    fun ScriptCompiled(scriptId: Int, type: Int, pIDebugDocumentContext: COpaquePointer?): Int
    fun FunctionCompiled(functionId: Int, scriptId: Int, pwszFunctionName: COpaquePointer?, pwszFunctionNameHint: COpaquePointer?, pIDebugDocumentContext: COpaquePointer?): Int
    fun OnFunctionEnter(scriptId: Int, functionId: Int): Int
    fun OnFunctionExit(scriptId: Int, functionId: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740eca23u, 0x7d9du, 0x42e5u, 0xba9df8b24b1c7a9buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x740eca23u, 0x7d9du, 0x42e5u, 0xba9df8b24b1c7a9buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).Shutdown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).ScriptCompiled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).FunctionCompiled(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).OnFunctionEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallbackImpl).OnFunctionExit(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerCallback2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveScriptProfilerCallback2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IActiveScriptProfilerCallback2(ptr: COpaquePointer) : IActiveScriptProfilerCallback(ptr) {
    fun OnFunctionEnterByName(pwszFunctionName: CPointer<*>?, type: Int): Int = checkHresult(abiIActiveScriptProfilerCallback2_9(ptr, pwszFunctionName, type))
    fun OnFunctionEnterByName(pwszFunctionName: CValuesRef<*>?, type: Int): Int = memScoped { OnFunctionEnterByName(pwszFunctionName?.getPointer(this), type) }
    fun OnFunctionExitByName(pwszFunctionName: CPointer<*>?, type: Int): Int = checkHresult(abiIActiveScriptProfilerCallback2_10(ptr, pwszFunctionName, type))
    fun OnFunctionExitByName(pwszFunctionName: CValuesRef<*>?, type: Int): Int = memScoped { OnFunctionExitByName(pwszFunctionName?.getPointer(this), type) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31b7f8adu, 0xa637u, 0x409cu, 0xb22f040995b6103duL)
    }
}

interface IActiveScriptProfilerCallback2Impl : IActiveScriptProfilerCallbackImpl {
    fun OnFunctionEnterByName(pwszFunctionName: COpaquePointer?, type: Int): Int
    fun OnFunctionExitByName(pwszFunctionName: COpaquePointer?, type: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31b7f8adu, 0xa637u, 0x409cu, 0xb22f040995b6103duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31b7f8adu, 0xa637u, 0x409cu, 0xb22f040995b6103duL), guidOf(0x740eca23u, 0x7d9du, 0x42e5u, 0xba9df8b24b1c7a9buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).Shutdown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).ScriptCompiled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).FunctionCompiled(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).OnFunctionEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).OnFunctionExit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).OnFunctionEnterByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback2Impl).OnFunctionExitByName(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerCallback3_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IActiveScriptProfilerCallback3(ptr: COpaquePointer) : IActiveScriptProfilerCallback2(ptr) {
    fun SetWebWorkerId(webWorkerId: UInt): Int = checkHresult(abiIActiveScriptProfilerCallback3_11(ptr, webWorkerId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ac5ad25u, 0x2037u, 0x4687u, 0x91dfb59979d93d73uL)
    }
}

interface IActiveScriptProfilerCallback3Impl : IActiveScriptProfilerCallback2Impl {
    fun SetWebWorkerId(webWorkerId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ac5ad25u, 0x2037u, 0x4687u, 0x91dfb59979d93d73uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ac5ad25u, 0x2037u, 0x4687u, 0x91dfb59979d93d73uL), guidOf(0x31b7f8adu, 0xa637u, 0x409cu, 0xb22f040995b6103duL), guidOf(0x740eca23u, 0x7d9du, 0x42e5u, 0xba9df8b24b1c7a9buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).Shutdown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).ScriptCompiled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).FunctionCompiled(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).OnFunctionEnter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).OnFunctionExit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).OnFunctionEnterByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).OnFunctionExitByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerCallback3Impl).SetWebWorkerId(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIActiveScriptProfilerControl_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveScriptProfilerControl_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IActiveScriptProfilerControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartProfiling(clsidProfilerObject: CPointer<*>?, dwEventMask: UInt, dwContext: UInt): Int = checkHresult(abiIActiveScriptProfilerControl_3(ptr, clsidProfilerObject, dwEventMask, dwContext))
    fun StartProfiling(clsidProfilerObject: CValuesRef<*>?, dwEventMask: UInt, dwContext: UInt): Int = memScoped { StartProfiling(clsidProfilerObject?.getPointer(this), dwEventMask, dwContext) }
    fun SetProfilerEventMask(dwEventMask: UInt): Int = checkHresult(abiIActiveScriptProfilerControl_4(ptr, dwEventMask))
    fun StopProfiling(hrShutdownReason: Int): Int = checkHresult(abiIActiveScriptProfilerControl_5(ptr, hrShutdownReason))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)
    }
}

interface IActiveScriptProfilerControlImpl {
    fun StartProfiling(clsidProfilerObject: COpaquePointer?, dwEventMask: UInt, dwContext: UInt): Int
    fun SetProfilerEventMask(dwEventMask: UInt): Int
    fun StopProfiling(hrShutdownReason: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptProfilerControlImpl).StartProfiling(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerControlImpl).SetProfilerEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerControlImpl).StopProfiling(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerControl2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveScriptProfilerControl2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveScriptProfilerControl2(ptr: COpaquePointer) : IActiveScriptProfilerControl(ptr) {
    fun CompleteProfilerStart(): Int = checkHresult(abiIActiveScriptProfilerControl2_6(ptr))
    fun PrepareProfilerStop(): Int = checkHresult(abiIActiveScriptProfilerControl2_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL)
    }
}

interface IActiveScriptProfilerControl2Impl : IActiveScriptProfilerControlImpl {
    fun CompleteProfilerStart(): Int
    fun PrepareProfilerStop(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL), guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptProfilerControl2Impl).StartProfiling(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerControl2Impl).SetProfilerEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerControl2Impl).StopProfiling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl2Impl).CompleteProfilerStart() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl2Impl).PrepareProfilerStop() } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerControl3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptProfilerControl3(ptr: COpaquePointer) : IActiveScriptProfilerControl2(ptr) {
    fun EnumHeap(ppEnum: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerControl3_8(ptr, ppEnum))
    fun EnumHeap(ppEnum: CValuesRef<*>?): Int = memScoped { EnumHeap(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb403015u, 0xf381u, 0x4023u, 0xa5d06fed076de716uL)
    }
}

interface IActiveScriptProfilerControl3Impl : IActiveScriptProfilerControl2Impl {
    fun EnumHeap(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb403015u, 0xf381u, 0x4023u, 0xa5d06fed076de716uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb403015u, 0xf381u, 0x4023u, 0xa5d06fed076de716uL), guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL), guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).StartProfiling(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).SetProfilerEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).StopProfiling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).CompleteProfilerStart() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).PrepareProfilerStop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl3Impl).EnumHeap(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerControl4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptProfilerControl4(ptr: COpaquePointer) : IActiveScriptProfilerControl3(ptr) {
    fun SummarizeHeap(heapSummary: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerControl4_9(ptr, heapSummary))
    fun SummarizeHeap(heapSummary: CValuesRef<*>?): Int = memScoped { SummarizeHeap(heapSummary?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x160f94fdu, 0x9dbcu, 0x40d4u, 0x9eac2b71db3132f4uL)
    }
}

interface IActiveScriptProfilerControl4Impl : IActiveScriptProfilerControl3Impl {
    fun SummarizeHeap(heapSummary: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x160f94fdu, 0x9dbcu, 0x40d4u, 0x9eac2b71db3132f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x160f94fdu, 0x9dbcu, 0x40d4u, 0x9eac2b71db3132f4uL), guidOf(0xb403015u, 0xf381u, 0x4023u, 0xa5d06fed076de716uL), guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL), guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).StartProfiling(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).SetProfilerEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).StopProfiling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).CompleteProfilerStart() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).PrepareProfilerStop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).EnumHeap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl4Impl).SummarizeHeap(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerControl5_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IActiveScriptProfilerControl5(ptr: COpaquePointer) : IActiveScriptProfilerControl4(ptr) {
    fun EnumHeap2(enumFlags: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerControl5_10(ptr, enumFlags, ppEnum))
    fun EnumHeap2(enumFlags: Int, ppEnum: CValuesRef<*>?): Int = memScoped { EnumHeap2(enumFlags, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c01a2d1u, 0x8f0fu, 0x46a5u, 0x97200d7ed2c62f0auL)
    }
}

interface IActiveScriptProfilerControl5Impl : IActiveScriptProfilerControl4Impl {
    fun EnumHeap2(enumFlags: Int, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c01a2d1u, 0x8f0fu, 0x46a5u, 0x97200d7ed2c62f0auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c01a2d1u, 0x8f0fu, 0x46a5u, 0x97200d7ed2c62f0auL), guidOf(0x160f94fdu, 0x9dbcu, 0x40d4u, 0x9eac2b71db3132f4uL), guidOf(0xb403015u, 0xf381u, 0x4023u, 0xa5d06fed076de716uL), guidOf(0x47810165u, 0x498fu, 0x40beu, 0x94f1653557e9e7dauL), guidOf(0x784b5ff0u, 0x69b0u, 0x47d1u, 0xa7dc2518f4230e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).StartProfiling(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).SetProfilerEventMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).StopProfiling(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).CompleteProfilerStart() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).PrepareProfilerStop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).EnumHeap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).SummarizeHeap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerControl5Impl).EnumHeap2(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptProfilerHeapEnum_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIActiveScriptProfilerHeapEnum_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveScriptProfilerHeapEnum_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveScriptProfilerHeapEnum_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IActiveScriptProfilerHeapEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, heapObjects: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerHeapEnum_3(ptr, celt, heapObjects, pceltFetched))
    fun Next(celt: UInt, heapObjects: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, heapObjects?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun GetOptionalInfo(heapObject: CPointer<*>?, celt: UInt, optionalInfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerHeapEnum_4(ptr, heapObject, celt, optionalInfo))
    fun GetOptionalInfo(heapObject: CValuesRef<*>?, celt: UInt, optionalInfo: CValuesRef<*>?): Int = memScoped { GetOptionalInfo(heapObject?.getPointer(this), celt, optionalInfo?.getPointer(this)) }
    fun FreeObjectAndOptionalInfo(celt: UInt, heapObjects: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerHeapEnum_5(ptr, celt, heapObjects))
    fun FreeObjectAndOptionalInfo(celt: UInt, heapObjects: CValuesRef<*>?): Int = memScoped { FreeObjectAndOptionalInfo(celt, heapObjects?.getPointer(this)) }
    fun GetNameIdMap(pNameList: CPointer<*>?, pcelt: CPointer<*>?): Int = checkHresult(abiIActiveScriptProfilerHeapEnum_6(ptr, pNameList, pcelt))
    fun GetNameIdMap(pNameList: CValuesRef<*>?, pcelt: CValuesRef<*>?): Int = memScoped { GetNameIdMap(pNameList?.getPointer(this), pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32e4694eu, 0xd37u, 0x419bu, 0xb93dfa20ded6e8eauL)
    }
}

interface IActiveScriptProfilerHeapEnumImpl {
    fun Next(celt: UInt, heapObjects: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun GetOptionalInfo(heapObject: COpaquePointer?, celt: UInt, optionalInfo: COpaquePointer?): Int
    fun FreeObjectAndOptionalInfo(celt: UInt, heapObjects: COpaquePointer?): Int
    fun GetNameIdMap(pNameList: COpaquePointer?, pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32e4694eu, 0xd37u, 0x419bu, 0xb93dfa20ded6e8eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x32e4694eu, 0xd37u, 0x419bu, 0xb93dfa20ded6e8eauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerHeapEnumImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerHeapEnumImpl).GetOptionalInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerHeapEnumImpl).FreeObjectAndOptionalInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptProfilerHeapEnumImpl).GetNameIdMap(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptProperty_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIActiveScriptProperty_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IActiveScriptProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperty(dwProperty: UInt, pvarIndex: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIActiveScriptProperty_3(ptr, dwProperty, pvarIndex, pvarValue))
    fun GetProperty(dwProperty: UInt, pvarIndex: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetProperty(dwProperty, pvarIndex?.getPointer(this), pvarValue?.getPointer(this)) }
    fun SetProperty(dwProperty: UInt, pvarIndex: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIActiveScriptProperty_4(ptr, dwProperty, pvarIndex, pvarValue))
    fun SetProperty(dwProperty: UInt, pvarIndex: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { SetProperty(dwProperty, pvarIndex?.getPointer(this), pvarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4954e0d0u, 0xfbc7u, 0x11d1u, 0x8410006008c3fbfcuL)
    }
}

interface IActiveScriptPropertyImpl {
    fun GetProperty(dwProperty: UInt, pvarIndex: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun SetProperty(dwProperty: UInt, pvarIndex: COpaquePointer?, pvarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4954e0d0u, 0xfbc7u, 0x11d1u, 0x8410006008c3fbfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4954e0d0u, 0xfbc7u, 0x11d1u, 0x8410006008c3fbfcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptPropertyImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptPropertyImpl).SetProperty(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveScriptSIPInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptSIPInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSIPOID(poid_sip: CPointer<*>?): Int = checkHresult(abiIActiveScriptSIPInfo_3(ptr, poid_sip))
    fun GetSIPOID(poid_sip: CValuesRef<*>?): Int = memScoped { GetSIPOID(poid_sip?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x764651d0u, 0x38deu, 0x11d4u, 0xa2a300104bd35090uL)
    }
}

interface IActiveScriptSIPInfoImpl {
    fun GetSIPOID(poid_sip: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x764651d0u, 0x38deu, 0x11d4u, 0xa2a300104bd35090uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x764651d0u, 0x38deu, 0x11d4u, 0xa2a300104bd35090uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSIPInfoImpl).GetSIPOID(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSite_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveScriptSite_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSite_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveScriptSite_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActiveScriptSite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSite_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveScriptSite_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveScriptSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLCID(plcid: CPointer<*>?): Int = checkHresult(abiIActiveScriptSite_3(ptr, plcid))
    fun GetLCID(plcid: CValuesRef<*>?): Int = memScoped { GetLCID(plcid?.getPointer(this)) }
    fun GetItemInfo(pstrName: CPointer<*>?, dwReturnMask: UInt, ppiunkItem: CPointer<*>?, ppti: CPointer<*>?): Int = checkHresult(abiIActiveScriptSite_4(ptr, pstrName, dwReturnMask, ppiunkItem, ppti))
    fun GetItemInfo(pstrName: CValuesRef<*>?, dwReturnMask: UInt, ppiunkItem: CValuesRef<*>?, ppti: CValuesRef<*>?): Int = memScoped { GetItemInfo(pstrName?.getPointer(this), dwReturnMask, ppiunkItem?.getPointer(this), ppti?.getPointer(this)) }
    fun GetDocVersionString(pbstrVersion: CPointer<*>?): Int = checkHresult(abiIActiveScriptSite_5(ptr, pbstrVersion))
    fun GetDocVersionString(pbstrVersion: CValuesRef<*>?): Int = memScoped { GetDocVersionString(pbstrVersion?.getPointer(this)) }
    fun OnScriptTerminate(pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?): Int = checkHresult(abiIActiveScriptSite_6(ptr, pvarResult, pexcepinfo))
    fun OnScriptTerminate(pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?): Int = memScoped { OnScriptTerminate(pvarResult?.getPointer(this), pexcepinfo?.getPointer(this)) }
    fun OnStateChange(ssScriptState: Int): Int = checkHresult(abiIActiveScriptSite_7(ptr, ssScriptState))
    fun OnScriptError(pscripterror: CPointer<*>?): Int = checkHresult(abiIActiveScriptSite_8(ptr, pscripterror))
    fun OnScriptError(pscripterror: CValuesRef<*>?): Int = memScoped { OnScriptError(pscripterror?.getPointer(this)) }
    fun OnEnterScript(): Int = checkHresult(abiIActiveScriptSite_9(ptr))
    fun OnLeaveScript(): Int = checkHresult(abiIActiveScriptSite_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb01a1e3u, 0xa42bu, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptSiteImpl {
    fun GetLCID(plcid: COpaquePointer?): Int
    fun GetItemInfo(pstrName: COpaquePointer?, dwReturnMask: UInt, ppiunkItem: COpaquePointer?, ppti: COpaquePointer?): Int
    fun GetDocVersionString(pbstrVersion: COpaquePointer?): Int
    fun OnScriptTerminate(pvarResult: COpaquePointer?, pexcepinfo: COpaquePointer?): Int
    fun OnStateChange(ssScriptState: Int): Int
    fun OnScriptError(pscripterror: COpaquePointer?): Int
    fun OnEnterScript(): Int
    fun OnLeaveScript(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb01a1e3u, 0xa42bu, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb01a1e3u, 0xa42bu, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).GetLCID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).GetItemInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).GetDocVersionString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).OnScriptTerminate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptSiteImpl).OnStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).OnScriptError(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).OnEnterScript() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteImpl).OnLeaveScript() } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteDebug32_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIActiveScriptSiteDebug32_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSiteDebug32_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSiteDebug32_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IActiveScriptSiteDebug32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentContextFromPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppsc: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug32_3(ptr, dwSourceContext, uCharacterOffset, uNumChars, ppsc))
    fun GetDocumentContextFromPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppsc: CValuesRef<*>?): Int = memScoped { GetDocumentContextFromPosition(dwSourceContext, uCharacterOffset, uNumChars, ppsc?.getPointer(this)) }
    fun GetApplication(ppda: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug32_4(ptr, ppda))
    fun GetApplication(ppda: CValuesRef<*>?): Int = memScoped { GetApplication(ppda?.getPointer(this)) }
    fun GetRootApplicationNode(ppdanRoot: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug32_5(ptr, ppdanRoot))
    fun GetRootApplicationNode(ppdanRoot: CValuesRef<*>?): Int = memScoped { GetRootApplicationNode(ppdanRoot?.getPointer(this)) }
    fun OnScriptErrorDebug(pErrorDebug: CPointer<*>?, pfEnterDebugger: CPointer<*>?, pfCallOnScriptErrorWhenContinuing: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug32_6(ptr, pErrorDebug, pfEnterDebugger, pfCallOnScriptErrorWhenContinuing))
    fun OnScriptErrorDebug(pErrorDebug: CValuesRef<*>?, pfEnterDebugger: CValuesRef<*>?, pfCallOnScriptErrorWhenContinuing: CValuesRef<*>?): Int = memScoped { OnScriptErrorDebug(pErrorDebug?.getPointer(this), pfEnterDebugger?.getPointer(this), pfCallOnScriptErrorWhenContinuing?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c11u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IActiveScriptSiteDebug32Impl {
    fun GetDocumentContextFromPosition(dwSourceContext: UInt, uCharacterOffset: UInt, uNumChars: UInt, ppsc: COpaquePointer?): Int
    fun GetApplication(ppda: COpaquePointer?): Int
    fun GetRootApplicationNode(ppdanRoot: COpaquePointer?): Int
    fun OnScriptErrorDebug(pErrorDebug: COpaquePointer?, pfEnterDebugger: COpaquePointer?, pfCallOnScriptErrorWhenContinuing: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c11u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c11u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug32Impl).GetDocumentContextFromPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug32Impl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug32Impl).GetRootApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug32Impl).OnScriptErrorDebug(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteDebug64_3(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIActiveScriptSiteDebug64_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSiteDebug64_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSiteDebug64_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IActiveScriptSiteDebug64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentContextFromPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppsc: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug64_3(ptr, dwSourceContext, uCharacterOffset, uNumChars, ppsc))
    fun GetDocumentContextFromPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppsc: CValuesRef<*>?): Int = memScoped { GetDocumentContextFromPosition(dwSourceContext, uCharacterOffset, uNumChars, ppsc?.getPointer(this)) }
    fun GetApplication(ppda: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug64_4(ptr, ppda))
    fun GetApplication(ppda: CValuesRef<*>?): Int = memScoped { GetApplication(ppda?.getPointer(this)) }
    fun GetRootApplicationNode(ppdanRoot: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug64_5(ptr, ppdanRoot))
    fun GetRootApplicationNode(ppdanRoot: CValuesRef<*>?): Int = memScoped { GetRootApplicationNode(ppdanRoot?.getPointer(this)) }
    fun OnScriptErrorDebug(pErrorDebug: CPointer<*>?, pfEnterDebugger: CPointer<*>?, pfCallOnScriptErrorWhenContinuing: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebug64_6(ptr, pErrorDebug, pfEnterDebugger, pfCallOnScriptErrorWhenContinuing))
    fun OnScriptErrorDebug(pErrorDebug: CValuesRef<*>?, pfEnterDebugger: CValuesRef<*>?, pfCallOnScriptErrorWhenContinuing: CValuesRef<*>?): Int = memScoped { OnScriptErrorDebug(pErrorDebug?.getPointer(this), pfEnterDebugger?.getPointer(this), pfCallOnScriptErrorWhenContinuing?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b96b0au, 0x7463u, 0x402cu, 0x92ac89984226942fuL)
    }
}

interface IActiveScriptSiteDebug64Impl {
    fun GetDocumentContextFromPosition(dwSourceContext: ULong, uCharacterOffset: UInt, uNumChars: UInt, ppsc: COpaquePointer?): Int
    fun GetApplication(ppda: COpaquePointer?): Int
    fun GetRootApplicationNode(ppdanRoot: COpaquePointer?): Int
    fun OnScriptErrorDebug(pErrorDebug: COpaquePointer?, pfEnterDebugger: COpaquePointer?, pfCallOnScriptErrorWhenContinuing: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b96b0au, 0x7463u, 0x402cu, 0x92ac89984226942fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6b96b0au, 0x7463u, 0x402cu, 0x92ac89984226942fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug64Impl).GetDocumentContextFromPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug64Impl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug64Impl).GetRootApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebug64Impl).OnScriptErrorDebug(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteDebugEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IActiveScriptSiteDebugEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCanNotJITScriptErrorDebug(pErrorDebug: CPointer<*>?, pfCallOnScriptErrorWhenContinuing: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteDebugEx_3(ptr, pErrorDebug, pfCallOnScriptErrorWhenContinuing))
    fun OnCanNotJITScriptErrorDebug(pErrorDebug: CValuesRef<*>?, pfCallOnScriptErrorWhenContinuing: CValuesRef<*>?): Int = memScoped { OnCanNotJITScriptErrorDebug(pErrorDebug?.getPointer(this), pfCallOnScriptErrorWhenContinuing?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb722ccbu, 0x6ad2u, 0x41c6u, 0xb780af9c03ee69f5uL)
    }
}

interface IActiveScriptSiteDebugExImpl {
    fun OnCanNotJITScriptErrorDebug(pErrorDebug: COpaquePointer?, pfCallOnScriptErrorWhenContinuing: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb722ccbu, 0x6ad2u, 0x41c6u, 0xb780af9c03ee69f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb722ccbu, 0x6ad2u, 0x41c6u, 0xb780af9c03ee69f5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteDebugExImpl).OnCanNotJITScriptErrorDebug(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteInterruptPoll_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveScriptSiteInterruptPoll(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryContinue(): Int = checkHresult(abiIActiveScriptSiteInterruptPoll_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x539698a0u, 0xcdcau, 0x11cfu, 0xa5eb00aa0047a063uL)
    }
}

interface IActiveScriptSiteInterruptPollImpl {
    fun QueryContinue(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x539698a0u, 0xcdcau, 0x11cfu, 0xa5eb00aa0047a063uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x539698a0u, 0xcdcau, 0x11cfu, 0xa5eb00aa0047a063uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteInterruptPollImpl).QueryContinue() } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteTraceInfo_3(self: COpaquePointer?, a0: Int, a1: CValue<GUID>, a2: UInt, a3: Int, a4: Int, a5: ULong): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<GUID>()), a2.toInt(), a3, a4, a5.toLong()) }

open class IActiveScriptSiteTraceInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendScriptTraceInfo(stiEventType: Int, guidContextID: CValue<GUID>, dwScriptContextCookie: UInt, lScriptStatementStart: Int, lScriptStatementEnd: Int, dwReserved: ULong): Int = checkHresult(abiIActiveScriptSiteTraceInfo_3(ptr, stiEventType, guidContextID, dwScriptContextCookie, lScriptStatementStart, lScriptStatementEnd, dwReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b7272aeu, 0x1955u, 0x4bfeu, 0x98b0780621888569uL)
    }
}

interface IActiveScriptSiteTraceInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b7272aeu, 0x1955u, 0x4bfeu, 0x98b0780621888569uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b7272aeu, 0x1955u, 0x4bfeu, 0x98b0780621888569uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIActiveScriptSiteUIControl_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IActiveScriptSiteUIControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUIBehavior(UicItem: Int, pUicHandling: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteUIControl_3(ptr, UicItem, pUicHandling))
    fun GetUIBehavior(UicItem: Int, pUicHandling: CValuesRef<*>?): Int = memScoped { GetUIBehavior(UicItem, pUicHandling?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaedae97eu, 0xd7eeu, 0x4796u, 0xb9607f092ae844abuL)
    }
}

interface IActiveScriptSiteUIControlImpl {
    fun GetUIBehavior(UicItem: Int, pUicHandling: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaedae97eu, 0xd7eeu, 0x4796u, 0xb9607f092ae844abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaedae97eu, 0xd7eeu, 0x4796u, 0xb9607f092ae844abuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteUIControlImpl).GetUIBehavior(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveScriptSiteWindow_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptSiteWindow_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IActiveScriptSiteWindow(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIActiveScriptSiteWindow_3(ptr, phwnd))
    fun GetWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetWindow(phwnd?.getPointer(this)) }
    fun EnableModeless(fEnable: Int): Int = checkHresult(abiIActiveScriptSiteWindow_4(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd10f6761u, 0x83e9u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IActiveScriptSiteWindowImpl {
    fun GetWindow(phwnd: COpaquePointer?): Int
    fun EnableModeless(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd10f6761u, 0x83e9u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd10f6761u, 0x83e9u, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptSiteWindowImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveScriptSiteWindowImpl).EnableModeless(a0) } },
            ))
        }
    }
}

private fun abiIActiveScriptStats_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIActiveScriptStats_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveScriptStats_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveScriptStats(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStat(stid: UInt, pluHi: CPointer<*>?, pluLo: CPointer<*>?): Int = checkHresult(abiIActiveScriptStats_3(ptr, stid, pluHi, pluLo))
    fun GetStat(stid: UInt, pluHi: CValuesRef<*>?, pluLo: CValuesRef<*>?): Int = memScoped { GetStat(stid, pluHi?.getPointer(this), pluLo?.getPointer(this)) }
    fun GetStatEx(guid: CPointer<*>?, pluHi: CPointer<*>?, pluLo: CPointer<*>?): Int = checkHresult(abiIActiveScriptStats_4(ptr, guid, pluHi, pluLo))
    fun GetStatEx(guid: CValuesRef<*>?, pluHi: CValuesRef<*>?, pluLo: CValuesRef<*>?): Int = memScoped { GetStatEx(guid?.getPointer(this), pluHi?.getPointer(this), pluLo?.getPointer(this)) }
    fun ResetStats(): Int = checkHresult(abiIActiveScriptStats_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8da6310u, 0xe19bu, 0x11d0u, 0x933c00a0c90dcaa9uL)
    }
}

interface IActiveScriptStatsImpl {
    fun GetStat(stid: UInt, pluHi: COpaquePointer?, pluLo: COpaquePointer?): Int
    fun GetStatEx(guid: COpaquePointer?, pluHi: COpaquePointer?, pluLo: COpaquePointer?): Int
    fun ResetStats(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8da6310u, 0xe19bu, 0x11d0u, 0x933c00a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8da6310u, 0xe19bu, 0x11d0u, 0x933c00a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptStatsImpl).GetStat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptStatsImpl).GetStatEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptStatsImpl).ResetStats() } },
            ))
        }
    }
}

private fun abiIActiveScriptStringCompare_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IActiveScriptStringCompare(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StrComp(bszStr1: CPointer<*>?, bszStr2: CPointer<*>?, iRet: CPointer<*>?): Int = checkHresult(abiIActiveScriptStringCompare_3(ptr, bszStr1, bszStr2, iRet))
    fun StrComp(bszStr1: CValuesRef<*>?, bszStr2: CValuesRef<*>?, iRet: CValuesRef<*>?): Int = memScoped { StrComp(bszStr1?.getPointer(this), bszStr2?.getPointer(this), iRet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58562769u, 0xed52u, 0x42f7u, 0x84034963514e1f11uL)
    }
}

interface IActiveScriptStringCompareImpl {
    fun StrComp(bszStr1: COpaquePointer?, bszStr2: COpaquePointer?, iRet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58562769u, 0xed52u, 0x42f7u, 0x84034963514e1f11uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58562769u, 0xed52u, 0x42f7u, 0x84034963514e1f11uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptStringCompareImpl).StrComp(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveScriptTraceInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIActiveScriptTraceInfo_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveScriptTraceInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartScriptTracing(pSiteTraceInfo: CPointer<*>?, guidContextID: CValue<GUID>): Int = checkHresult(abiIActiveScriptTraceInfo_3(ptr, pSiteTraceInfo, guidContextID))
    fun StartScriptTracing(pSiteTraceInfo: CValuesRef<*>?, guidContextID: CValue<GUID>): Int = memScoped { StartScriptTracing(pSiteTraceInfo?.getPointer(this), guidContextID) }
    fun StopScriptTracing(): Int = checkHresult(abiIActiveScriptTraceInfo_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc35456e7u, 0xbebfu, 0x4a1bu, 0x86a924d56be8b369uL)
    }
}

interface IActiveScriptTraceInfoImpl {
    fun StopScriptTracing(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc35456e7u, 0xbebfu, 0x4a1bu, 0x86a924d56be8b369uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc35456e7u, 0xbebfu, 0x4a1bu, 0x86a924d56be8b369uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveScriptTraceInfoImpl).StopScriptTracing() } },
            ))
        }
    }
}

private fun abiIActiveScriptWinRTErrorDebug_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptWinRTErrorDebug_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveScriptWinRTErrorDebug_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveScriptWinRTErrorDebug(ptr: COpaquePointer) : IActiveScriptError(ptr) {
    fun GetRestrictedErrorString(errorString: CPointer<*>?): Int = checkHresult(abiIActiveScriptWinRTErrorDebug_6(ptr, errorString))
    fun GetRestrictedErrorString(errorString: CValuesRef<*>?): Int = memScoped { GetRestrictedErrorString(errorString?.getPointer(this)) }
    fun GetRestrictedErrorReference(referenceString: CPointer<*>?): Int = checkHresult(abiIActiveScriptWinRTErrorDebug_7(ptr, referenceString))
    fun GetRestrictedErrorReference(referenceString: CValuesRef<*>?): Int = memScoped { GetRestrictedErrorReference(referenceString?.getPointer(this)) }
    fun GetCapabilitySid(capabilitySid: CPointer<*>?): Int = checkHresult(abiIActiveScriptWinRTErrorDebug_8(ptr, capabilitySid))
    fun GetCapabilitySid(capabilitySid: CValuesRef<*>?): Int = memScoped { GetCapabilitySid(capabilitySid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73a3f82au, 0xfe9u, 0x4b33u, 0xba3bfe095f697e0auL)
    }
}

interface IActiveScriptWinRTErrorDebugImpl : IActiveScriptErrorImpl {
    fun GetRestrictedErrorString(errorString: COpaquePointer?): Int
    fun GetRestrictedErrorReference(referenceString: COpaquePointer?): Int
    fun GetCapabilitySid(capabilitySid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73a3f82au, 0xfe9u, 0x4b33u, 0xba3bfe095f697e0auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73a3f82au, 0xfe9u, 0x4b33u, 0xba3bfe095f697e0auL), guidOf(0xeae1ba61u, 0xa4edu, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetExceptionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetSourcePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetSourceLineText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetRestrictedErrorString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetRestrictedErrorReference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveScriptWinRTErrorDebugImpl).GetCapabilitySid(a0) } },
            ))
        }
    }
}

private fun abiIApplicationDebugger_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationDebugger_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIApplicationDebugger_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationDebugger_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIApplicationDebugger_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIApplicationDebugger_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IApplicationDebugger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryAlive(): Int = checkHresult(abiIApplicationDebugger_3(ptr))
    fun CreateInstanceAtDebugger(rclsid: CPointer<*>?, pUnkOuter: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIApplicationDebugger_4(ptr, rclsid, pUnkOuter, dwClsContext, riid, ppvObject))
    fun CreateInstanceAtDebugger(rclsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateInstanceAtDebugger(rclsid?.getPointer(this), pUnkOuter?.getPointer(this), dwClsContext, riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun onDebugOutput(pstr: CPointer<*>?): Int = checkHresult(abiIApplicationDebugger_5(ptr, pstr))
    fun onDebugOutput(pstr: CValuesRef<*>?): Int = memScoped { onDebugOutput(pstr?.getPointer(this)) }
    fun onHandleBreakPoint(prpt: CPointer<*>?, br: Int, pError: CPointer<*>?): Int = checkHresult(abiIApplicationDebugger_6(ptr, prpt, br, pError))
    fun onHandleBreakPoint(prpt: CValuesRef<*>?, br: Int, pError: CValuesRef<*>?): Int = memScoped { onHandleBreakPoint(prpt?.getPointer(this), br, pError?.getPointer(this)) }
    fun onClose(): Int = checkHresult(abiIApplicationDebugger_7(ptr))
    fun onDebuggerEvent(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIApplicationDebugger_8(ptr, riid, punk))
    fun onDebuggerEvent(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { onDebuggerEvent(riid?.getPointer(this), punk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IApplicationDebuggerImpl {
    fun QueryAlive(): Int
    fun CreateInstanceAtDebugger(rclsid: COpaquePointer?, pUnkOuter: COpaquePointer?, dwClsContext: UInt, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun onDebugOutput(pstr: COpaquePointer?): Int
    fun onHandleBreakPoint(prpt: COpaquePointer?, br: Int, pError: COpaquePointer?): Int
    fun onClose(): Int
    fun onDebuggerEvent(riid: COpaquePointer?, punk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).QueryAlive() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).CreateInstanceAtDebugger(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).onDebugOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).onHandleBreakPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).onClose() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerImpl).onDebuggerEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIApplicationDebuggerUI_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationDebuggerUI_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IApplicationDebuggerUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BringDocumentToTop(pddt: CPointer<*>?): Int = checkHresult(abiIApplicationDebuggerUI_3(ptr, pddt))
    fun BringDocumentToTop(pddt: CValuesRef<*>?): Int = memScoped { BringDocumentToTop(pddt?.getPointer(this)) }
    fun BringDocumentContextToTop(pddc: CPointer<*>?): Int = checkHresult(abiIApplicationDebuggerUI_4(ptr, pddc))
    fun BringDocumentContextToTop(pddc: CValuesRef<*>?): Int = memScoped { BringDocumentContextToTop(pddc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IApplicationDebuggerUIImpl {
    fun BringDocumentToTop(pddt: COpaquePointer?): Int
    fun BringDocumentContextToTop(pddc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerUIImpl).BringDocumentToTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApplicationDebuggerUIImpl).BringDocumentContextToTop(a0) } },
            ))
        }
    }
}

private fun abiIBindEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBindEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BindHandler(pstrEvent: CPointer<*>?, pdisp: CPointer<*>?): Int = checkHresult(abiIBindEventHandler_3(ptr, pstrEvent, pdisp))
    fun BindHandler(pstrEvent: CValuesRef<*>?, pdisp: CValuesRef<*>?): Int = memScoped { BindHandler(pstrEvent?.getPointer(this), pdisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cdbcb0u, 0xc1b1u, 0x11d0u, 0x933600a0c90dcaa9uL)
    }
}

interface IBindEventHandlerImpl {
    fun BindHandler(pstrEvent: COpaquePointer?, pdisp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cdbcb0u, 0xc1b1u, 0x11d0u, 0x933600a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63cdbcb0u, 0xc1b1u, 0x11d0u, 0x933600a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBindEventHandlerImpl).BindHandler(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugApplication11032_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

private fun abiIDebugApplication11032_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

private fun abiIDebugApplication11032_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDebugApplication11032(ptr: COpaquePointer) : IRemoteDebugApplication110(ptr) {
    fun SynchronousCallInMainThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplication11032_6(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallInMainThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { SynchronousCallInMainThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun AsynchronousCallInMainThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplication11032_7(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun AsynchronousCallInMainThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { AsynchronousCallInMainThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun CallableWaitForHandles(handleCount: UInt, pHandles: CPointer<*>?, pIndex: CPointer<*>?): Int = checkHresult(abiIDebugApplication11032_8(ptr, handleCount, pHandles, pIndex))
    fun CallableWaitForHandles(handleCount: UInt, pHandles: CValuesRef<*>?, pIndex: CValuesRef<*>?): Int = memScoped { CallableWaitForHandles(handleCount, pHandles?.getPointer(this), pIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdb3b5deu, 0x89f2u, 0x4e11u, 0x84a597445f941c7duL)
    }
}

interface IDebugApplication11032Impl : IRemoteDebugApplication110Impl {
    fun SynchronousCallInMainThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int
    fun AsynchronousCallInMainThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int
    fun CallableWaitForHandles(handleCount: UInt, pHandles: COpaquePointer?, pIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdb3b5deu, 0x89f2u, 0x4e11u, 0x84a597445f941c7duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbdb3b5deu, 0x89f2u, 0x4e11u, 0x84a597445f941c7duL), guidOf(0xd5fe005bu, 0x2836u, 0x485eu, 0xb1f989d91aa24fd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDebugApplication11032Impl).SetDebuggerOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication11032Impl).GetCurrentDebuggerOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication11032Impl).GetMainThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplication11032Impl).SynchronousCallInMainThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplication11032Impl).AsynchronousCallInMainThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugApplication11032Impl).CallableWaitForHandles(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugApplication11064_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

private fun abiIDebugApplication11064_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

private fun abiIDebugApplication11064_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDebugApplication11064(ptr: COpaquePointer) : IRemoteDebugApplication110(ptr) {
    fun SynchronousCallInMainThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplication11064_6(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallInMainThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { SynchronousCallInMainThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun AsynchronousCallInMainThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplication11064_7(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun AsynchronousCallInMainThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { AsynchronousCallInMainThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun CallableWaitForHandles(handleCount: UInt, pHandles: CPointer<*>?, pIndex: CPointer<*>?): Int = checkHresult(abiIDebugApplication11064_8(ptr, handleCount, pHandles, pIndex))
    fun CallableWaitForHandles(handleCount: UInt, pHandles: CValuesRef<*>?, pIndex: CValuesRef<*>?): Int = memScoped { CallableWaitForHandles(handleCount, pHandles?.getPointer(this), pIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2039d958u, 0x4eebu, 0x496au, 0x87bb2e5201eadeefuL)
    }
}

interface IDebugApplication11064Impl : IRemoteDebugApplication110Impl {
    fun SynchronousCallInMainThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int
    fun AsynchronousCallInMainThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int
    fun CallableWaitForHandles(handleCount: UInt, pHandles: COpaquePointer?, pIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2039d958u, 0x4eebu, 0x496au, 0x87bb2e5201eadeefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2039d958u, 0x4eebu, 0x496au, 0x87bb2e5201eadeefuL), guidOf(0xd5fe005bu, 0x2836u, 0x485eu, 0xb1f989d91aa24fd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDebugApplication11064Impl).SetDebuggerOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication11064Impl).GetCurrentDebuggerOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication11064Impl).GetMainThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplication11064Impl).SynchronousCallInMainThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplication11064Impl).AsynchronousCallInMainThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugApplication11064Impl).CallableWaitForHandles(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugApplication32_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication32_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication32_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugApplication32_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication32_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication32_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication32_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication32_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugApplication32_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIDebugApplication32_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication32_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication32_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDebugApplication32_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication32_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication32_33(self: COpaquePointer?, a0: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDebugApplication32(ptr: COpaquePointer) : IRemoteDebugApplication(ptr) {
    fun SetName(pstrName: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_14(ptr, pstrName))
    fun SetName(pstrName: CValuesRef<*>?): Int = memScoped { SetName(pstrName?.getPointer(this)) }
    fun StepOutComplete(): Int = checkHresult(abiIDebugApplication32_15(ptr))
    fun DebugOutput(pstr: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_16(ptr, pstr))
    fun DebugOutput(pstr: CValuesRef<*>?): Int = memScoped { DebugOutput(pstr?.getPointer(this)) }
    fun StartDebugSession(): Int = checkHresult(abiIDebugApplication32_17(ptr))
    fun HandleBreakPoint(br: Int, pbra: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_18(ptr, br, pbra))
    fun HandleBreakPoint(br: Int, pbra: CValuesRef<*>?): Int = memScoped { HandleBreakPoint(br, pbra?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIDebugApplication32_19(ptr))
    fun GetBreakFlags(pabf: CPointer<*>?, pprdatSteppingThread: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_20(ptr, pabf, pprdatSteppingThread))
    fun GetBreakFlags(pabf: CValuesRef<*>?, pprdatSteppingThread: CValuesRef<*>?): Int = memScoped { GetBreakFlags(pabf?.getPointer(this), pprdatSteppingThread?.getPointer(this)) }
    fun GetCurrentThread(pat: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_21(ptr, pat))
    fun GetCurrentThread(pat: CValuesRef<*>?): Int = memScoped { GetCurrentThread(pat?.getPointer(this)) }
    fun CreateAsyncDebugOperation(psdo: CPointer<*>?, ppado: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_22(ptr, psdo, ppado))
    fun CreateAsyncDebugOperation(psdo: CValuesRef<*>?, ppado: CValuesRef<*>?): Int = memScoped { CreateAsyncDebugOperation(psdo?.getPointer(this), ppado?.getPointer(this)) }
    fun AddStackFrameSniffer(pdsfs: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_23(ptr, pdsfs, pdwCookie))
    fun AddStackFrameSniffer(pdsfs: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AddStackFrameSniffer(pdsfs?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RemoveStackFrameSniffer(dwCookie: UInt): Int = checkHresult(abiIDebugApplication32_24(ptr, dwCookie))
    fun QueryCurrentThreadIsDebuggerThread(): Int = checkHresult(abiIDebugApplication32_25(ptr))
    fun SynchronousCallInDebuggerThread(pptc: CPointer<*>?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int = checkHresult(abiIDebugApplication32_26(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallInDebuggerThread(pptc: CValuesRef<*>?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int = memScoped { SynchronousCallInDebuggerThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun CreateApplicationNode(ppdanNew: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_27(ptr, ppdanNew))
    fun CreateApplicationNode(ppdanNew: CValuesRef<*>?): Int = memScoped { CreateApplicationNode(ppdanNew?.getPointer(this)) }
    fun FireDebuggerEvent(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_28(ptr, riid, punk))
    fun FireDebuggerEvent(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { FireDebuggerEvent(riid?.getPointer(this), punk?.getPointer(this)) }
    fun HandleRuntimeError(pErrorDebug: CPointer<*>?, pScriptSite: CPointer<*>?, pbra: CPointer<*>?, perra: CPointer<*>?, pfCallOnScriptError: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_29(ptr, pErrorDebug, pScriptSite, pbra, perra, pfCallOnScriptError))
    fun HandleRuntimeError(pErrorDebug: CValuesRef<*>?, pScriptSite: CValuesRef<*>?, pbra: CValuesRef<*>?, perra: CValuesRef<*>?, pfCallOnScriptError: CValuesRef<*>?): Int = memScoped { HandleRuntimeError(pErrorDebug?.getPointer(this), pScriptSite?.getPointer(this), pbra?.getPointer(this), perra?.getPointer(this), pfCallOnScriptError?.getPointer(this)) }
    fun FCanJitDebug(): Int = abiIDebugApplication32_30(ptr)
    fun FIsAutoJitDebugEnabled(): Int = abiIDebugApplication32_31(ptr)
    fun AddGlobalExpressionContextProvider(pdsfs: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDebugApplication32_32(ptr, pdsfs, pdwCookie))
    fun AddGlobalExpressionContextProvider(pdsfs: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AddGlobalExpressionContextProvider(pdsfs?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RemoveGlobalExpressionContextProvider(dwCookie: UInt): Int = checkHresult(abiIDebugApplication32_33(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c32u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugApplication32Impl : IRemoteDebugApplicationImpl {
    fun SetName(pstrName: COpaquePointer?): Int
    fun StepOutComplete(): Int
    fun DebugOutput(pstr: COpaquePointer?): Int
    fun StartDebugSession(): Int
    fun HandleBreakPoint(br: Int, pbra: COpaquePointer?): Int
    fun Close(): Int
    fun GetBreakFlags(pabf: COpaquePointer?, pprdatSteppingThread: COpaquePointer?): Int
    fun GetCurrentThread(pat: COpaquePointer?): Int
    fun CreateAsyncDebugOperation(psdo: COpaquePointer?, ppado: COpaquePointer?): Int
    fun AddStackFrameSniffer(pdsfs: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RemoveStackFrameSniffer(dwCookie: UInt): Int
    fun QueryCurrentThreadIsDebuggerThread(): Int
    fun SynchronousCallInDebuggerThread(pptc: COpaquePointer?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int
    fun CreateApplicationNode(ppdanNew: COpaquePointer?): Int
    fun FireDebuggerEvent(riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun HandleRuntimeError(pErrorDebug: COpaquePointer?, pScriptSite: COpaquePointer?, pbra: COpaquePointer?, perra: COpaquePointer?, pfCallOnScriptError: COpaquePointer?): Int
    fun FCanJitDebug(): Int
    fun FIsAutoJitDebugEnabled(): Int
    fun AddGlobalExpressionContextProvider(pdsfs: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RemoveGlobalExpressionContextProvider(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c32u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c32u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c30u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IDebugApplication32Impl).ResumeFromBreakPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).CauseBreak() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).ConnectDebugger(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).DisconnectDebugger() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).GetDebugger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).CreateInstanceAtApplication(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).QueryAlive() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).GetRootNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).EnumGlobalExpressionContexts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).StepOutComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).DebugOutput(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).StartDebugSession() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).HandleBreakPoint(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).GetBreakFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).GetCurrentThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).CreateAsyncDebugOperation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).AddStackFrameSniffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugApplication32Impl).RemoveStackFrameSniffer(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).QueryCurrentThreadIsDebuggerThread() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IDebugApplication32Impl).SynchronousCallInDebuggerThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).CreateApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).FireDebuggerEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).HandleRuntimeError(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).FCanJitDebug() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).FIsAutoJitDebugEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication32Impl).AddGlobalExpressionContextProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugApplication32Impl).RemoveGlobalExpressionContextProvider(a0) } },
            ))
        }
    }
}

private fun abiIDebugApplication64_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication64_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication64_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugApplication64_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication64_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication64_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication64_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication64_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugApplication64_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_26(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

private fun abiIDebugApplication64_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplication64_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication64_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDebugApplication64_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplication64_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugApplication64_33(self: COpaquePointer?, a0: ULong): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IDebugApplication64(ptr: COpaquePointer) : IRemoteDebugApplication(ptr) {
    fun SetName(pstrName: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_14(ptr, pstrName))
    fun SetName(pstrName: CValuesRef<*>?): Int = memScoped { SetName(pstrName?.getPointer(this)) }
    fun StepOutComplete(): Int = checkHresult(abiIDebugApplication64_15(ptr))
    fun DebugOutput(pstr: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_16(ptr, pstr))
    fun DebugOutput(pstr: CValuesRef<*>?): Int = memScoped { DebugOutput(pstr?.getPointer(this)) }
    fun StartDebugSession(): Int = checkHresult(abiIDebugApplication64_17(ptr))
    fun HandleBreakPoint(br: Int, pbra: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_18(ptr, br, pbra))
    fun HandleBreakPoint(br: Int, pbra: CValuesRef<*>?): Int = memScoped { HandleBreakPoint(br, pbra?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIDebugApplication64_19(ptr))
    fun GetBreakFlags(pabf: CPointer<*>?, pprdatSteppingThread: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_20(ptr, pabf, pprdatSteppingThread))
    fun GetBreakFlags(pabf: CValuesRef<*>?, pprdatSteppingThread: CValuesRef<*>?): Int = memScoped { GetBreakFlags(pabf?.getPointer(this), pprdatSteppingThread?.getPointer(this)) }
    fun GetCurrentThread(pat: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_21(ptr, pat))
    fun GetCurrentThread(pat: CValuesRef<*>?): Int = memScoped { GetCurrentThread(pat?.getPointer(this)) }
    fun CreateAsyncDebugOperation(psdo: CPointer<*>?, ppado: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_22(ptr, psdo, ppado))
    fun CreateAsyncDebugOperation(psdo: CValuesRef<*>?, ppado: CValuesRef<*>?): Int = memScoped { CreateAsyncDebugOperation(psdo?.getPointer(this), ppado?.getPointer(this)) }
    fun AddStackFrameSniffer(pdsfs: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_23(ptr, pdsfs, pdwCookie))
    fun AddStackFrameSniffer(pdsfs: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AddStackFrameSniffer(pdsfs?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RemoveStackFrameSniffer(dwCookie: UInt): Int = checkHresult(abiIDebugApplication64_24(ptr, dwCookie))
    fun QueryCurrentThreadIsDebuggerThread(): Int = checkHresult(abiIDebugApplication64_25(ptr))
    fun SynchronousCallInDebuggerThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplication64_26(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallInDebuggerThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { SynchronousCallInDebuggerThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun CreateApplicationNode(ppdanNew: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_27(ptr, ppdanNew))
    fun CreateApplicationNode(ppdanNew: CValuesRef<*>?): Int = memScoped { CreateApplicationNode(ppdanNew?.getPointer(this)) }
    fun FireDebuggerEvent(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_28(ptr, riid, punk))
    fun FireDebuggerEvent(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { FireDebuggerEvent(riid?.getPointer(this), punk?.getPointer(this)) }
    fun HandleRuntimeError(pErrorDebug: CPointer<*>?, pScriptSite: CPointer<*>?, pbra: CPointer<*>?, perra: CPointer<*>?, pfCallOnScriptError: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_29(ptr, pErrorDebug, pScriptSite, pbra, perra, pfCallOnScriptError))
    fun HandleRuntimeError(pErrorDebug: CValuesRef<*>?, pScriptSite: CValuesRef<*>?, pbra: CValuesRef<*>?, perra: CValuesRef<*>?, pfCallOnScriptError: CValuesRef<*>?): Int = memScoped { HandleRuntimeError(pErrorDebug?.getPointer(this), pScriptSite?.getPointer(this), pbra?.getPointer(this), perra?.getPointer(this), pfCallOnScriptError?.getPointer(this)) }
    fun FCanJitDebug(): Int = abiIDebugApplication64_30(ptr)
    fun FIsAutoJitDebugEnabled(): Int = abiIDebugApplication64_31(ptr)
    fun AddGlobalExpressionContextProvider(pdsfs: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDebugApplication64_32(ptr, pdsfs, pdwCookie))
    fun AddGlobalExpressionContextProvider(pdsfs: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AddGlobalExpressionContextProvider(pdsfs?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RemoveGlobalExpressionContextProvider(dwCookie: ULong): Int = checkHresult(abiIDebugApplication64_33(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dedc754u, 0x4c7u, 0x4f10u, 0x9e6016a390fe6e62uL)
    }
}

interface IDebugApplication64Impl : IRemoteDebugApplicationImpl {
    fun SetName(pstrName: COpaquePointer?): Int
    fun StepOutComplete(): Int
    fun DebugOutput(pstr: COpaquePointer?): Int
    fun StartDebugSession(): Int
    fun HandleBreakPoint(br: Int, pbra: COpaquePointer?): Int
    fun Close(): Int
    fun GetBreakFlags(pabf: COpaquePointer?, pprdatSteppingThread: COpaquePointer?): Int
    fun GetCurrentThread(pat: COpaquePointer?): Int
    fun CreateAsyncDebugOperation(psdo: COpaquePointer?, ppado: COpaquePointer?): Int
    fun AddStackFrameSniffer(pdsfs: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RemoveStackFrameSniffer(dwCookie: UInt): Int
    fun QueryCurrentThreadIsDebuggerThread(): Int
    fun SynchronousCallInDebuggerThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int
    fun CreateApplicationNode(ppdanNew: COpaquePointer?): Int
    fun FireDebuggerEvent(riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun HandleRuntimeError(pErrorDebug: COpaquePointer?, pScriptSite: COpaquePointer?, pbra: COpaquePointer?, perra: COpaquePointer?, pfCallOnScriptError: COpaquePointer?): Int
    fun FCanJitDebug(): Int
    fun FIsAutoJitDebugEnabled(): Int
    fun AddGlobalExpressionContextProvider(pdsfs: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RemoveGlobalExpressionContextProvider(dwCookie: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dedc754u, 0x4c7u, 0x4f10u, 0x9e6016a390fe6e62uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4dedc754u, 0x4c7u, 0x4f10u, 0x9e6016a390fe6e62uL), guidOf(0x51973c30u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IDebugApplication64Impl).ResumeFromBreakPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).CauseBreak() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).ConnectDebugger(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).DisconnectDebugger() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).GetDebugger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).CreateInstanceAtApplication(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).QueryAlive() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).GetRootNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).EnumGlobalExpressionContexts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).StepOutComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).DebugOutput(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).StartDebugSession() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).HandleBreakPoint(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).GetBreakFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).GetCurrentThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).CreateAsyncDebugOperation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).AddStackFrameSniffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugApplication64Impl).RemoveStackFrameSniffer(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).QueryCurrentThreadIsDebuggerThread() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplication64Impl).SynchronousCallInDebuggerThread(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).CreateApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).FireDebuggerEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).HandleRuntimeError(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).FCanJitDebug() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).FIsAutoJitDebugEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplication64Impl).AddGlobalExpressionContextProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDebugApplication64Impl).RemoveGlobalExpressionContextProvider(a0) } },
            ))
        }
    }
}

private fun abiIDebugApplicationNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNode_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNode_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugApplicationNode(ptr: COpaquePointer) : IDebugDocumentProvider(ptr) {
    fun EnumChildren(pperddp: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode_6(ptr, pperddp))
    fun EnumChildren(pperddp: CValuesRef<*>?): Int = memScoped { EnumChildren(pperddp?.getPointer(this)) }
    fun GetParent(pprddp: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode_7(ptr, pprddp))
    fun GetParent(pprddp: CValuesRef<*>?): Int = memScoped { GetParent(pprddp?.getPointer(this)) }
    fun SetDocumentProvider(pddp: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode_8(ptr, pddp))
    fun SetDocumentProvider(pddp: CValuesRef<*>?): Int = memScoped { SetDocumentProvider(pddp?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIDebugApplicationNode_9(ptr))
    fun Attach(pdanParent: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode_10(ptr, pdanParent))
    fun Attach(pdanParent: CValuesRef<*>?): Int = memScoped { Attach(pdanParent?.getPointer(this)) }
    fun Detach(): Int = checkHresult(abiIDebugApplicationNode_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c34u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugApplicationNodeImpl : IDebugDocumentProviderImpl {
    fun EnumChildren(pperddp: COpaquePointer?): Int
    fun GetParent(pprddp: COpaquePointer?): Int
    fun SetDocumentProvider(pddp: COpaquePointer?): Int
    fun Close(): Int
    fun Attach(pdanParent: COpaquePointer?): Int
    fun Detach(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c34u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c34u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c20u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).GetDocumentClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).EnumChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).GetParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).SetDocumentProvider(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).Attach(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeImpl).Detach() } },
            ))
        }
    }
}

private fun abiIDebugApplicationNode100_3(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIDebugApplicationNode100_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugApplicationNode100_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugApplicationNode100(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFilterForEventSink(dwCookie: UInt, filter: Int): Int = checkHresult(abiIDebugApplicationNode100_3(ptr, dwCookie, filter))
    fun GetExcludedDocuments(filter: Int, pDocuments: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode100_4(ptr, filter, pDocuments))
    fun GetExcludedDocuments(filter: Int, pDocuments: CValuesRef<*>?): Int = memScoped { GetExcludedDocuments(filter, pDocuments?.getPointer(this)) }
    fun QueryIsChildNode(pSearchKey: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNode100_5(ptr, pSearchKey))
    fun QueryIsChildNode(pSearchKey: CValuesRef<*>?): Int = memScoped { QueryIsChildNode(pSearchKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90a7734eu, 0x841bu, 0x4f77u, 0x9384a2891e76e7e2uL)
    }
}

interface IDebugApplicationNode100Impl {
    fun SetFilterForEventSink(dwCookie: UInt, filter: Int): Int
    fun GetExcludedDocuments(filter: Int, pDocuments: COpaquePointer?): Int
    fun QueryIsChildNode(pSearchKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90a7734eu, 0x841bu, 0x4f77u, 0x9384a2891e76e7e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90a7734eu, 0x841bu, 0x4f77u, 0x9384a2891e76e7e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IDebugApplicationNode100Impl).SetFilterForEventSink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNode100Impl).GetExcludedDocuments(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNode100Impl).QueryIsChildNode(a0) } },
            ))
        }
    }
}

private fun abiIDebugApplicationNodeEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNodeEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationNodeEvents_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationNodeEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugApplicationNodeEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onAddChild(prddpChild: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNodeEvents_3(ptr, prddpChild))
    fun onAddChild(prddpChild: CValuesRef<*>?): Int = memScoped { onAddChild(prddpChild?.getPointer(this)) }
    fun onRemoveChild(prddpChild: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNodeEvents_4(ptr, prddpChild))
    fun onRemoveChild(prddpChild: CValuesRef<*>?): Int = memScoped { onRemoveChild(prddpChild?.getPointer(this)) }
    fun onDetach(): Int = checkHresult(abiIDebugApplicationNodeEvents_5(ptr))
    fun onAttach(prddpParent: CPointer<*>?): Int = checkHresult(abiIDebugApplicationNodeEvents_6(ptr, prddpParent))
    fun onAttach(prddpParent: CValuesRef<*>?): Int = memScoped { onAttach(prddpParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c35u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugApplicationNodeEventsImpl {
    fun onAddChild(prddpChild: COpaquePointer?): Int
    fun onRemoveChild(prddpChild: COpaquePointer?): Int
    fun onDetach(): Int
    fun onAttach(prddpParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c35u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c35u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeEventsImpl).onAddChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeEventsImpl).onRemoveChild(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeEventsImpl).onDetach() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationNodeEventsImpl).onAttach(a0) } },
            ))
        }
    }
}

private fun abiIDebugApplicationThread_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIDebugApplicationThread_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationThread_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationThread_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugApplicationThread(ptr: COpaquePointer) : IRemoteDebugApplicationThread(ptr) {
    fun SynchronousCallIntoThread32(pstcb: CPointer<*>?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int = checkHresult(abiIDebugApplicationThread_12(ptr, pstcb, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallIntoThread32(pstcb: CValuesRef<*>?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int = memScoped { SynchronousCallIntoThread32(pstcb?.getPointer(this), dwParam1, dwParam2, dwParam3) }
    fun QueryIsCurrentThread(): Int = checkHresult(abiIDebugApplicationThread_13(ptr))
    fun QueryIsDebuggerThread(): Int = checkHresult(abiIDebugApplicationThread_14(ptr))
    fun SetDescription(pstrDescription: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread_15(ptr, pstrDescription))
    fun SetDescription(pstrDescription: CValuesRef<*>?): Int = memScoped { SetDescription(pstrDescription?.getPointer(this)) }
    fun SetStateString(pstrState: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread_16(ptr, pstrState))
    fun SetStateString(pstrState: CValuesRef<*>?): Int = memScoped { SetStateString(pstrState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c38u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugApplicationThreadImpl : IRemoteDebugApplicationThreadImpl {
    fun SynchronousCallIntoThread32(pstcb: COpaquePointer?, dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int
    fun QueryIsCurrentThread(): Int
    fun QueryIsDebuggerThread(): Int
    fun SetDescription(pstrDescription: COpaquePointer?): Int
    fun SetStateString(pstrState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c38u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c38u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c37u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).GetSystemThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).EnumStackFrames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).SetNextStatement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).Suspend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).Resume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).GetSuspendCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IDebugApplicationThreadImpl).SynchronousCallIntoThread32(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).QueryIsCurrentThread() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).QueryIsDebuggerThread() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadImpl).SetStateString(a0) } },
            ))
        }
    }
}

private fun abiIDebugApplicationThread11032_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11032_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11032_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11032_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

open class IDebugApplicationThread11032(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActiveThreadRequestCount(puiThreadRequests: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11032_3(ptr, puiThreadRequests))
    fun GetActiveThreadRequestCount(puiThreadRequests: CValuesRef<*>?): Int = memScoped { GetActiveThreadRequestCount(puiThreadRequests?.getPointer(this)) }
    fun IsSuspendedForBreakPoint(pfIsSuspended: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11032_4(ptr, pfIsSuspended))
    fun IsSuspendedForBreakPoint(pfIsSuspended: CValuesRef<*>?): Int = memScoped { IsSuspendedForBreakPoint(pfIsSuspended?.getPointer(this)) }
    fun IsThreadCallable(pfIsCallable: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11032_5(ptr, pfIsCallable))
    fun IsThreadCallable(pfIsCallable: CValuesRef<*>?): Int = memScoped { IsThreadCallable(pfIsCallable?.getPointer(this)) }
    fun AsynchronousCallIntoThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplicationThread11032_6(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun AsynchronousCallIntoThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { AsynchronousCallIntoThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2194ac5cu, 0x6561u, 0x404au, 0xa2e9f57d72de3702uL)
    }
}

interface IDebugApplicationThread11032Impl {
    fun GetActiveThreadRequestCount(puiThreadRequests: COpaquePointer?): Int
    fun IsSuspendedForBreakPoint(pfIsSuspended: COpaquePointer?): Int
    fun IsThreadCallable(pfIsCallable: COpaquePointer?): Int
    fun AsynchronousCallIntoThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2194ac5cu, 0x6561u, 0x404au, 0xa2e9f57d72de3702uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2194ac5cu, 0x6561u, 0x404au, 0xa2e9f57d72de3702uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11032Impl).GetActiveThreadRequestCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11032Impl).IsSuspendedForBreakPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11032Impl).IsThreadCallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplicationThread11032Impl).AsynchronousCallIntoThread(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDebugApplicationThread11064_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11064_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11064_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugApplicationThread11064_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

open class IDebugApplicationThread11064(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActiveThreadRequestCount(puiThreadRequests: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11064_3(ptr, puiThreadRequests))
    fun GetActiveThreadRequestCount(puiThreadRequests: CValuesRef<*>?): Int = memScoped { GetActiveThreadRequestCount(puiThreadRequests?.getPointer(this)) }
    fun IsSuspendedForBreakPoint(pfIsSuspended: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11064_4(ptr, pfIsSuspended))
    fun IsSuspendedForBreakPoint(pfIsSuspended: CValuesRef<*>?): Int = memScoped { IsSuspendedForBreakPoint(pfIsSuspended?.getPointer(this)) }
    fun IsThreadCallable(pfIsCallable: CPointer<*>?): Int = checkHresult(abiIDebugApplicationThread11064_5(ptr, pfIsCallable))
    fun IsThreadCallable(pfIsCallable: CValuesRef<*>?): Int = memScoped { IsThreadCallable(pfIsCallable?.getPointer(this)) }
    fun AsynchronousCallIntoThread(pptc: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplicationThread11064_6(ptr, pptc, dwParam1, dwParam2, dwParam3))
    fun AsynchronousCallIntoThread(pptc: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { AsynchronousCallIntoThread(pptc?.getPointer(this), dwParam1, dwParam2, dwParam3) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x420aa4ccu, 0xefd8u, 0x4dacu, 0x983b47127826917duL)
    }
}

interface IDebugApplicationThread11064Impl {
    fun GetActiveThreadRequestCount(puiThreadRequests: COpaquePointer?): Int
    fun IsSuspendedForBreakPoint(pfIsSuspended: COpaquePointer?): Int
    fun IsThreadCallable(pfIsCallable: COpaquePointer?): Int
    fun AsynchronousCallIntoThread(pptc: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x420aa4ccu, 0xefd8u, 0x4dacu, 0x983b47127826917duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x420aa4ccu, 0xefd8u, 0x4dacu, 0x983b47127826917duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11064Impl).GetActiveThreadRequestCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11064Impl).IsSuspendedForBreakPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread11064Impl).IsThreadCallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplicationThread11064Impl).AsynchronousCallIntoThread(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDebugApplicationThread64_17(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong())

open class IDebugApplicationThread64(ptr: COpaquePointer) : IDebugApplicationThread(ptr) {
    fun SynchronousCallIntoThread64(pstcb: CPointer<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugApplicationThread64_17(ptr, pstcb, dwParam1, dwParam2, dwParam3))
    fun SynchronousCallIntoThread64(pstcb: CValuesRef<*>?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = memScoped { SynchronousCallIntoThread64(pstcb?.getPointer(this), dwParam1, dwParam2, dwParam3) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dac5886u, 0xdbadu, 0x456du, 0x9dee5dec39ab3ddauL)
    }
}

interface IDebugApplicationThread64Impl : IDebugApplicationThreadImpl {
    fun SynchronousCallIntoThread64(pstcb: COpaquePointer?, dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dac5886u, 0xdbadu, 0x456du, 0x9dee5dec39ab3ddauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9dac5886u, 0xdbadu, 0x456du, 0x9dee5dec39ab3ddauL), guidOf(0x51973c38u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c37u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).GetSystemThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).EnumStackFrames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).SetNextStatement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).Suspend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).Resume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).GetSuspendCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IDebugApplicationThread64Impl).SynchronousCallIntoThread32(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).QueryIsCurrentThread() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).QueryIsDebuggerThread() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThread64Impl).SetStateString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong -> implemented(self) { (it as IDebugApplicationThread64Impl).SynchronousCallIntoThread64(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDebugApplicationThreadEvents110_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationThreadEvents110_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationThreadEvents110_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugApplicationThreadEvents110_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugApplicationThreadEvents110(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSuspendForBreakPoint(): Int = checkHresult(abiIDebugApplicationThreadEvents110_3(ptr))
    fun OnResumeFromBreakPoint(): Int = checkHresult(abiIDebugApplicationThreadEvents110_4(ptr))
    fun OnThreadRequestComplete(): Int = checkHresult(abiIDebugApplicationThreadEvents110_5(ptr))
    fun OnBeginThreadRequest(): Int = checkHresult(abiIDebugApplicationThreadEvents110_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84e5e468u, 0xd5dau, 0x48a8u, 0x83f440366429007buL)
    }
}

interface IDebugApplicationThreadEvents110Impl {
    fun OnSuspendForBreakPoint(): Int
    fun OnResumeFromBreakPoint(): Int
    fun OnThreadRequestComplete(): Int
    fun OnBeginThreadRequest(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84e5e468u, 0xd5dau, 0x48a8u, 0x83f440366429007buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84e5e468u, 0xd5dau, 0x48a8u, 0x83f440366429007buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadEvents110Impl).OnSuspendForBreakPoint() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadEvents110Impl).OnResumeFromBreakPoint() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadEvents110Impl).OnThreadRequestComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugApplicationThreadEvents110Impl).OnBeginThreadRequest() } },
            ))
        }
    }
}

private fun abiIDebugAsyncOperation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugAsyncOperation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugAsyncOperation_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugAsyncOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugAsyncOperation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDebugAsyncOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSyncDebugOperation(ppsdo: CPointer<*>?): Int = checkHresult(abiIDebugAsyncOperation_3(ptr, ppsdo))
    fun GetSyncDebugOperation(ppsdo: CValuesRef<*>?): Int = memScoped { GetSyncDebugOperation(ppsdo?.getPointer(this)) }
    fun Start(padocb: CPointer<*>?): Int = checkHresult(abiIDebugAsyncOperation_4(ptr, padocb))
    fun Start(padocb: CValuesRef<*>?): Int = memScoped { Start(padocb?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIDebugAsyncOperation_5(ptr))
    fun QueryIsComplete(): Int = checkHresult(abiIDebugAsyncOperation_6(ptr))
    fun GetResult(phrResult: CPointer<*>?, ppunkResult: CPointer<*>?): Int = checkHresult(abiIDebugAsyncOperation_7(ptr, phrResult, ppunkResult))
    fun GetResult(phrResult: CValuesRef<*>?, ppunkResult: CValuesRef<*>?): Int = memScoped { GetResult(phrResult?.getPointer(this), ppunkResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugAsyncOperationImpl {
    fun GetSyncDebugOperation(ppsdo: COpaquePointer?): Int
    fun Start(padocb: COpaquePointer?): Int
    fun Abort(): Int
    fun QueryIsComplete(): Int
    fun GetResult(phrResult: COpaquePointer?, ppunkResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationImpl).GetSyncDebugOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationImpl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationImpl).QueryIsComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationImpl).GetResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugAsyncOperationCallBack_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugAsyncOperationCallBack(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onComplete(): Int = checkHresult(abiIDebugAsyncOperationCallBack_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugAsyncOperationCallBackImpl {
    fun onComplete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugAsyncOperationCallBackImpl).onComplete() } },
            ))
        }
    }
}

private fun abiIDebugCodeContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugCodeContext_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDebugCodeContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentContext(ppsc: CPointer<*>?): Int = checkHresult(abiIDebugCodeContext_3(ptr, ppsc))
    fun GetDocumentContext(ppsc: CValuesRef<*>?): Int = memScoped { GetDocumentContext(ppsc?.getPointer(this)) }
    fun SetBreakPoint(bps: Int): Int = checkHresult(abiIDebugCodeContext_4(ptr, bps))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c13u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugCodeContextImpl {
    fun GetDocumentContext(ppsc: COpaquePointer?): Int
    fun SetBreakPoint(bps: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c13u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c13u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugCodeContextImpl).GetDocumentContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDebugCodeContextImpl).SetBreakPoint(a0) } },
            ))
        }
    }
}

private fun abiIDebugCookie_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDebugCookie(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDebugCookie(dwDebugAppCookie: UInt): Int = checkHresult(abiIDebugCookie_3(ptr, dwDebugAppCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c39u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugCookieImpl {
    fun SetDebugCookie(dwDebugAppCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c39u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c39u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugCookieImpl).SetDebugCookie(a0) } },
            ))
        }
    }
}

open class IDebugDocument(ptr: COpaquePointer) : IDebugDocumentInfo(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c21u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentImpl : IDebugDocumentInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c21u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c21u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentImpl).GetDocumentClassId(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentContext_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugDocumentContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocument(ppsd: CPointer<*>?): Int = checkHresult(abiIDebugDocumentContext_3(ptr, ppsd))
    fun GetDocument(ppsd: CValuesRef<*>?): Int = memScoped { GetDocument(ppsd?.getPointer(this)) }
    fun EnumCodeContexts(ppescc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentContext_4(ptr, ppescc))
    fun EnumCodeContexts(ppescc: CValuesRef<*>?): Int = memScoped { EnumCodeContexts(ppescc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c28u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentContextImpl {
    fun GetDocument(ppsd: COpaquePointer?): Int
    fun EnumCodeContexts(ppescc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c28u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c28u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentContextImpl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentContextImpl).EnumCodeContexts(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentHelper32_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIDebugDocumentHelper32_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugDocumentHelper32_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentHelper32_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, address(a4))

private fun abiIDebugDocumentHelper32_11(self: COpaquePointer?, a0: UShort): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugDocumentHelper32_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugDocumentHelper32_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugDocumentHelper32_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper32_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDebugDocumentHelper32_18(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugDocumentHelper32_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugDocumentHelper32_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugDocumentHelper32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pda: CPointer<*>?, pszShortName: CPointer<*>?, pszLongName: CPointer<*>?, docAttr: UInt): Int = checkHresult(abiIDebugDocumentHelper32_3(ptr, pda, pszShortName, pszLongName, docAttr))
    fun Init(pda: CValuesRef<*>?, pszShortName: CValuesRef<*>?, pszLongName: CValuesRef<*>?, docAttr: UInt): Int = memScoped { Init(pda?.getPointer(this), pszShortName?.getPointer(this), pszLongName?.getPointer(this), docAttr) }
    fun Attach(pddhParent: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_4(ptr, pddhParent))
    fun Attach(pddhParent: CValuesRef<*>?): Int = memScoped { Attach(pddhParent?.getPointer(this)) }
    fun Detach(): Int = checkHresult(abiIDebugDocumentHelper32_5(ptr))
    fun AddUnicodeText(pszText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_6(ptr, pszText))
    fun AddUnicodeText(pszText: CValuesRef<*>?): Int = memScoped { AddUnicodeText(pszText?.getPointer(this)) }
    fun AddDBCSText(pszText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_7(ptr, pszText))
    fun AddDBCSText(pszText: CValuesRef<*>?): Int = memScoped { AddDBCSText(pszText?.getPointer(this)) }
    fun SetDebugDocumentHost(pddh: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_8(ptr, pddh))
    fun SetDebugDocumentHost(pddh: CValuesRef<*>?): Int = memScoped { SetDebugDocumentHost(pddh?.getPointer(this)) }
    fun AddDeferredText(cChars: UInt, dwTextStartCookie: UInt): Int = checkHresult(abiIDebugDocumentHelper32_9(ptr, cChars, dwTextStartCookie))
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: CPointer<*>?, fScriptlet: Int, pdwSourceContext: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_10(ptr, ulCharOffset, cChars, pas, fScriptlet, pdwSourceContext))
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: CValuesRef<*>?, fScriptlet: Int, pdwSourceContext: CValuesRef<*>?): Int = memScoped { DefineScriptBlock(ulCharOffset, cChars, pas?.getPointer(this), fScriptlet, pdwSourceContext?.getPointer(this)) }
    fun SetDefaultTextAttr(staTextAttr: UShort): Int = checkHresult(abiIDebugDocumentHelper32_11(ptr, staTextAttr))
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_12(ptr, ulCharOffset, cChars, pstaTextAttr))
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: CValuesRef<*>?): Int = memScoped { SetTextAttributes(ulCharOffset, cChars, pstaTextAttr?.getPointer(this)) }
    fun SetLongName(pszLongName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_13(ptr, pszLongName))
    fun SetLongName(pszLongName: CValuesRef<*>?): Int = memScoped { SetLongName(pszLongName?.getPointer(this)) }
    fun SetShortName(pszShortName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_14(ptr, pszShortName))
    fun SetShortName(pszShortName: CValuesRef<*>?): Int = memScoped { SetShortName(pszShortName?.getPointer(this)) }
    fun SetDocumentAttr(pszAttributes: UInt): Int = checkHresult(abiIDebugDocumentHelper32_15(ptr, pszAttributes))
    fun GetDebugApplicationNode(ppdan: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_16(ptr, ppdan))
    fun GetDebugApplicationNode(ppdan: CValuesRef<*>?): Int = memScoped { GetDebugApplicationNode(ppdan?.getPointer(this)) }
    fun GetScriptBlockInfo(dwSourceContext: UInt, ppasd: CPointer<*>?, piCharPos: CPointer<*>?, pcChars: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_17(ptr, dwSourceContext, ppasd, piCharPos, pcChars))
    fun GetScriptBlockInfo(dwSourceContext: UInt, ppasd: CValuesRef<*>?, piCharPos: CValuesRef<*>?, pcChars: CValuesRef<*>?): Int = memScoped { GetScriptBlockInfo(dwSourceContext, ppasd?.getPointer(this), piCharPos?.getPointer(this), pcChars?.getPointer(this)) }
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_18(ptr, iCharPos, cChars, ppddc))
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: CValuesRef<*>?): Int = memScoped { CreateDebugDocumentContext(iCharPos, cChars, ppddc?.getPointer(this)) }
    fun BringDocumentToTop(): Int = checkHresult(abiIDebugDocumentHelper32_19(ptr))
    fun BringDocumentContextToTop(pddc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper32_20(ptr, pddc))
    fun BringDocumentContextToTop(pddc: CValuesRef<*>?): Int = memScoped { BringDocumentContextToTop(pddc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c26u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentHelper32Impl {
    fun Init(pda: COpaquePointer?, pszShortName: COpaquePointer?, pszLongName: COpaquePointer?, docAttr: UInt): Int
    fun Attach(pddhParent: COpaquePointer?): Int
    fun Detach(): Int
    fun AddUnicodeText(pszText: COpaquePointer?): Int
    fun AddDBCSText(pszText: COpaquePointer?): Int
    fun SetDebugDocumentHost(pddh: COpaquePointer?): Int
    fun AddDeferredText(cChars: UInt, dwTextStartCookie: UInt): Int
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: COpaquePointer?, fScriptlet: Int, pdwSourceContext: COpaquePointer?): Int
    fun SetDefaultTextAttr(staTextAttr: UShort): Int
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: COpaquePointer?): Int
    fun SetLongName(pszLongName: COpaquePointer?): Int
    fun SetShortName(pszShortName: COpaquePointer?): Int
    fun SetDocumentAttr(pszAttributes: UInt): Int
    fun GetDebugApplicationNode(ppdan: COpaquePointer?): Int
    fun GetScriptBlockInfo(dwSourceContext: UInt, ppasd: COpaquePointer?, piCharPos: COpaquePointer?, pcChars: COpaquePointer?): Int
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: COpaquePointer?): Int
    fun BringDocumentToTop(): Int
    fun BringDocumentContextToTop(pddc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c26u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c26u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDebugDocumentHelper32Impl).Init(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).Attach(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).Detach() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).AddUnicodeText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).AddDBCSText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetDebugDocumentHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentHelper32Impl).AddDeferredText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).DefineScriptBlock(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetDefaultTextAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetTextAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetLongName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetShortName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugDocumentHelper32Impl).SetDocumentAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).GetDebugApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).GetScriptBlockInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).CreateDebugDocumentContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).BringDocumentToTop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper32Impl).BringDocumentContextToTop(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentHelper64_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIDebugDocumentHelper64_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugDocumentHelper64_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentHelper64_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, address(a4))

private fun abiIDebugDocumentHelper64_11(self: COpaquePointer?, a0: UShort): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugDocumentHelper64_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugDocumentHelper64_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDebugDocumentHelper64_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHelper64_17(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3))

private fun abiIDebugDocumentHelper64_18(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugDocumentHelper64_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugDocumentHelper64_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugDocumentHelper64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pda: CPointer<*>?, pszShortName: CPointer<*>?, pszLongName: CPointer<*>?, docAttr: UInt): Int = checkHresult(abiIDebugDocumentHelper64_3(ptr, pda, pszShortName, pszLongName, docAttr))
    fun Init(pda: CValuesRef<*>?, pszShortName: CValuesRef<*>?, pszLongName: CValuesRef<*>?, docAttr: UInt): Int = memScoped { Init(pda?.getPointer(this), pszShortName?.getPointer(this), pszLongName?.getPointer(this), docAttr) }
    fun Attach(pddhParent: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_4(ptr, pddhParent))
    fun Attach(pddhParent: CValuesRef<*>?): Int = memScoped { Attach(pddhParent?.getPointer(this)) }
    fun Detach(): Int = checkHresult(abiIDebugDocumentHelper64_5(ptr))
    fun AddUnicodeText(pszText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_6(ptr, pszText))
    fun AddUnicodeText(pszText: CValuesRef<*>?): Int = memScoped { AddUnicodeText(pszText?.getPointer(this)) }
    fun AddDBCSText(pszText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_7(ptr, pszText))
    fun AddDBCSText(pszText: CValuesRef<*>?): Int = memScoped { AddDBCSText(pszText?.getPointer(this)) }
    fun SetDebugDocumentHost(pddh: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_8(ptr, pddh))
    fun SetDebugDocumentHost(pddh: CValuesRef<*>?): Int = memScoped { SetDebugDocumentHost(pddh?.getPointer(this)) }
    fun AddDeferredText(cChars: UInt, dwTextStartCookie: UInt): Int = checkHresult(abiIDebugDocumentHelper64_9(ptr, cChars, dwTextStartCookie))
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: CPointer<*>?, fScriptlet: Int, pdwSourceContext: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_10(ptr, ulCharOffset, cChars, pas, fScriptlet, pdwSourceContext))
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: CValuesRef<*>?, fScriptlet: Int, pdwSourceContext: CValuesRef<*>?): Int = memScoped { DefineScriptBlock(ulCharOffset, cChars, pas?.getPointer(this), fScriptlet, pdwSourceContext?.getPointer(this)) }
    fun SetDefaultTextAttr(staTextAttr: UShort): Int = checkHresult(abiIDebugDocumentHelper64_11(ptr, staTextAttr))
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_12(ptr, ulCharOffset, cChars, pstaTextAttr))
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: CValuesRef<*>?): Int = memScoped { SetTextAttributes(ulCharOffset, cChars, pstaTextAttr?.getPointer(this)) }
    fun SetLongName(pszLongName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_13(ptr, pszLongName))
    fun SetLongName(pszLongName: CValuesRef<*>?): Int = memScoped { SetLongName(pszLongName?.getPointer(this)) }
    fun SetShortName(pszShortName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_14(ptr, pszShortName))
    fun SetShortName(pszShortName: CValuesRef<*>?): Int = memScoped { SetShortName(pszShortName?.getPointer(this)) }
    fun SetDocumentAttr(pszAttributes: UInt): Int = checkHresult(abiIDebugDocumentHelper64_15(ptr, pszAttributes))
    fun GetDebugApplicationNode(ppdan: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_16(ptr, ppdan))
    fun GetDebugApplicationNode(ppdan: CValuesRef<*>?): Int = memScoped { GetDebugApplicationNode(ppdan?.getPointer(this)) }
    fun GetScriptBlockInfo(dwSourceContext: ULong, ppasd: CPointer<*>?, piCharPos: CPointer<*>?, pcChars: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_17(ptr, dwSourceContext, ppasd, piCharPos, pcChars))
    fun GetScriptBlockInfo(dwSourceContext: ULong, ppasd: CValuesRef<*>?, piCharPos: CValuesRef<*>?, pcChars: CValuesRef<*>?): Int = memScoped { GetScriptBlockInfo(dwSourceContext, ppasd?.getPointer(this), piCharPos?.getPointer(this), pcChars?.getPointer(this)) }
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_18(ptr, iCharPos, cChars, ppddc))
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: CValuesRef<*>?): Int = memScoped { CreateDebugDocumentContext(iCharPos, cChars, ppddc?.getPointer(this)) }
    fun BringDocumentToTop(): Int = checkHresult(abiIDebugDocumentHelper64_19(ptr))
    fun BringDocumentContextToTop(pddc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHelper64_20(ptr, pddc))
    fun BringDocumentContextToTop(pddc: CValuesRef<*>?): Int = memScoped { BringDocumentContextToTop(pddc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4c7363cu, 0x20fdu, 0x47f9u, 0xbd824855e0150871uL)
    }
}

interface IDebugDocumentHelper64Impl {
    fun Init(pda: COpaquePointer?, pszShortName: COpaquePointer?, pszLongName: COpaquePointer?, docAttr: UInt): Int
    fun Attach(pddhParent: COpaquePointer?): Int
    fun Detach(): Int
    fun AddUnicodeText(pszText: COpaquePointer?): Int
    fun AddDBCSText(pszText: COpaquePointer?): Int
    fun SetDebugDocumentHost(pddh: COpaquePointer?): Int
    fun AddDeferredText(cChars: UInt, dwTextStartCookie: UInt): Int
    fun DefineScriptBlock(ulCharOffset: UInt, cChars: UInt, pas: COpaquePointer?, fScriptlet: Int, pdwSourceContext: COpaquePointer?): Int
    fun SetDefaultTextAttr(staTextAttr: UShort): Int
    fun SetTextAttributes(ulCharOffset: UInt, cChars: UInt, pstaTextAttr: COpaquePointer?): Int
    fun SetLongName(pszLongName: COpaquePointer?): Int
    fun SetShortName(pszShortName: COpaquePointer?): Int
    fun SetDocumentAttr(pszAttributes: UInt): Int
    fun GetDebugApplicationNode(ppdan: COpaquePointer?): Int
    fun GetScriptBlockInfo(dwSourceContext: ULong, ppasd: COpaquePointer?, piCharPos: COpaquePointer?, pcChars: COpaquePointer?): Int
    fun CreateDebugDocumentContext(iCharPos: UInt, cChars: UInt, ppddc: COpaquePointer?): Int
    fun BringDocumentToTop(): Int
    fun BringDocumentContextToTop(pddc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4c7363cu, 0x20fdu, 0x47f9u, 0xbd824855e0150871uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4c7363cu, 0x20fdu, 0x47f9u, 0xbd824855e0150871uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDebugDocumentHelper64Impl).Init(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).Attach(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).Detach() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).AddUnicodeText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).AddDBCSText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetDebugDocumentHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentHelper64Impl).AddDeferredText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).DefineScriptBlock(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetDefaultTextAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetTextAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetLongName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetShortName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugDocumentHelper64Impl).SetDocumentAttr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).GetDebugApplicationNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).GetScriptBlockInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).CreateDebugDocumentContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).BringDocumentToTop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHelper64Impl).BringDocumentContextToTop(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentHost_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIDebugDocumentHost_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIDebugDocumentHost_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugDocumentHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentHost_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugDocumentHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeferredText(dwTextStartCookie: UInt, pcharText: CPointer<*>?, pstaTextAttr: CPointer<*>?, pcNumChars: CPointer<*>?, cMaxChars: UInt): Int = checkHresult(abiIDebugDocumentHost_3(ptr, dwTextStartCookie, pcharText, pstaTextAttr, pcNumChars, cMaxChars))
    fun GetDeferredText(dwTextStartCookie: UInt, pcharText: CValuesRef<*>?, pstaTextAttr: CValuesRef<*>?, pcNumChars: CValuesRef<*>?, cMaxChars: UInt): Int = memScoped { GetDeferredText(dwTextStartCookie, pcharText?.getPointer(this), pstaTextAttr?.getPointer(this), pcNumChars?.getPointer(this), cMaxChars) }
    fun GetScriptTextAttributes(pstrCode: CPointer<*>?, uNumCodeChars: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, pattr: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHost_4(ptr, pstrCode, uNumCodeChars, pstrDelimiter, dwFlags, pattr))
    fun GetScriptTextAttributes(pstrCode: CValuesRef<*>?, uNumCodeChars: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, pattr: CValuesRef<*>?): Int = memScoped { GetScriptTextAttributes(pstrCode?.getPointer(this), uNumCodeChars, pstrDelimiter?.getPointer(this), dwFlags, pattr?.getPointer(this)) }
    fun OnCreateDocumentContext(ppunkOuter: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHost_5(ptr, ppunkOuter))
    fun OnCreateDocumentContext(ppunkOuter: CValuesRef<*>?): Int = memScoped { OnCreateDocumentContext(ppunkOuter?.getPointer(this)) }
    fun GetPathName(pbstrLongName: CPointer<*>?, pfIsOriginalFile: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHost_6(ptr, pbstrLongName, pfIsOriginalFile))
    fun GetPathName(pbstrLongName: CValuesRef<*>?, pfIsOriginalFile: CValuesRef<*>?): Int = memScoped { GetPathName(pbstrLongName?.getPointer(this), pfIsOriginalFile?.getPointer(this)) }
    fun GetFileName(pbstrShortName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentHost_7(ptr, pbstrShortName))
    fun GetFileName(pbstrShortName: CValuesRef<*>?): Int = memScoped { GetFileName(pbstrShortName?.getPointer(this)) }
    fun NotifyChanged(): Int = checkHresult(abiIDebugDocumentHost_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c27u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentHostImpl {
    fun GetDeferredText(dwTextStartCookie: UInt, pcharText: COpaquePointer?, pstaTextAttr: COpaquePointer?, pcNumChars: COpaquePointer?, cMaxChars: UInt): Int
    fun GetScriptTextAttributes(pstrCode: COpaquePointer?, uNumCodeChars: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, pattr: COpaquePointer?): Int
    fun OnCreateDocumentContext(ppunkOuter: COpaquePointer?): Int
    fun GetPathName(pbstrLongName: COpaquePointer?, pfIsOriginalFile: COpaquePointer?): Int
    fun GetFileName(pbstrShortName: COpaquePointer?): Int
    fun NotifyChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c27u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c27u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IDebugDocumentHostImpl).GetDeferredText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHostImpl).GetScriptTextAttributes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHostImpl).OnCreateDocumentContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHostImpl).GetPathName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHostImpl).GetFileName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentHostImpl).NotifyChanged() } },
            ))
        }
    }
}

private fun abiIDebugDocumentInfo_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugDocumentInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugDocumentInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(dnt: Int, pbstrName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentInfo_3(ptr, dnt, pbstrName))
    fun GetName(dnt: Int, pbstrName: CValuesRef<*>?): Int = memScoped { GetName(dnt, pbstrName?.getPointer(this)) }
    fun GetDocumentClassId(pclsidDocument: CPointer<*>?): Int = checkHresult(abiIDebugDocumentInfo_4(ptr, pclsidDocument))
    fun GetDocumentClassId(pclsidDocument: CValuesRef<*>?): Int = memScoped { GetDocumentClassId(pclsidDocument?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentInfoImpl {
    fun GetName(dnt: Int, pbstrName: COpaquePointer?): Int
    fun GetDocumentClassId(pclsidDocument: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentInfoImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentInfoImpl).GetDocumentClassId(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugDocumentProvider(ptr: COpaquePointer) : IDebugDocumentInfo(ptr) {
    fun GetDocument(ppssd: CPointer<*>?): Int = checkHresult(abiIDebugDocumentProvider_5(ptr, ppssd))
    fun GetDocument(ppssd: CValuesRef<*>?): Int = memScoped { GetDocument(ppssd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c20u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentProviderImpl : IDebugDocumentInfoImpl {
    fun GetDocument(ppssd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c20u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c20u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentProviderImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentProviderImpl).GetDocumentClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentProviderImpl).GetDocument(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentText_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentText_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugDocumentText_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDebugDocumentText_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDebugDocumentText_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIDebugDocumentText_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDebugDocumentText_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IDebugDocumentText(ptr: COpaquePointer) : IDebugDocument(ptr) {
    fun GetDocumentAttributes(ptextdocattr: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_5(ptr, ptextdocattr))
    fun GetDocumentAttributes(ptextdocattr: CValuesRef<*>?): Int = memScoped { GetDocumentAttributes(ptextdocattr?.getPointer(this)) }
    fun GetSize(pcNumLines: CPointer<*>?, pcNumChars: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_6(ptr, pcNumLines, pcNumChars))
    fun GetSize(pcNumLines: CValuesRef<*>?, pcNumChars: CValuesRef<*>?): Int = memScoped { GetSize(pcNumLines?.getPointer(this), pcNumChars?.getPointer(this)) }
    fun GetPositionOfLine(cLineNumber: UInt, pcCharacterPosition: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_7(ptr, cLineNumber, pcCharacterPosition))
    fun GetPositionOfLine(cLineNumber: UInt, pcCharacterPosition: CValuesRef<*>?): Int = memScoped { GetPositionOfLine(cLineNumber, pcCharacterPosition?.getPointer(this)) }
    fun GetLineOfPosition(cCharacterPosition: UInt, pcLineNumber: CPointer<*>?, pcCharacterOffsetInLine: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_8(ptr, cCharacterPosition, pcLineNumber, pcCharacterOffsetInLine))
    fun GetLineOfPosition(cCharacterPosition: UInt, pcLineNumber: CValuesRef<*>?, pcCharacterOffsetInLine: CValuesRef<*>?): Int = memScoped { GetLineOfPosition(cCharacterPosition, pcLineNumber?.getPointer(this), pcCharacterOffsetInLine?.getPointer(this)) }
    fun GetText(cCharacterPosition: UInt, pcharText: CPointer<*>?, pstaTextAttr: CPointer<*>?, pcNumChars: CPointer<*>?, cMaxChars: UInt): Int = checkHresult(abiIDebugDocumentText_9(ptr, cCharacterPosition, pcharText, pstaTextAttr, pcNumChars, cMaxChars))
    fun GetText(cCharacterPosition: UInt, pcharText: CValuesRef<*>?, pstaTextAttr: CValuesRef<*>?, pcNumChars: CValuesRef<*>?, cMaxChars: UInt): Int = memScoped { GetText(cCharacterPosition, pcharText?.getPointer(this), pstaTextAttr?.getPointer(this), pcNumChars?.getPointer(this), cMaxChars) }
    fun GetPositionOfContext(psc: CPointer<*>?, pcCharacterPosition: CPointer<*>?, cNumChars: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_10(ptr, psc, pcCharacterPosition, cNumChars))
    fun GetPositionOfContext(psc: CValuesRef<*>?, pcCharacterPosition: CValuesRef<*>?, cNumChars: CValuesRef<*>?): Int = memScoped { GetPositionOfContext(psc?.getPointer(this), pcCharacterPosition?.getPointer(this), cNumChars?.getPointer(this)) }
    fun GetContextOfPosition(cCharacterPosition: UInt, cNumChars: UInt, ppsc: CPointer<*>?): Int = checkHresult(abiIDebugDocumentText_11(ptr, cCharacterPosition, cNumChars, ppsc))
    fun GetContextOfPosition(cCharacterPosition: UInt, cNumChars: UInt, ppsc: CValuesRef<*>?): Int = memScoped { GetContextOfPosition(cCharacterPosition, cNumChars, ppsc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c22u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentTextImpl : IDebugDocumentImpl {
    fun GetDocumentAttributes(ptextdocattr: COpaquePointer?): Int
    fun GetSize(pcNumLines: COpaquePointer?, pcNumChars: COpaquePointer?): Int
    fun GetPositionOfLine(cLineNumber: UInt, pcCharacterPosition: COpaquePointer?): Int
    fun GetLineOfPosition(cCharacterPosition: UInt, pcLineNumber: COpaquePointer?, pcCharacterOffsetInLine: COpaquePointer?): Int
    fun GetText(cCharacterPosition: UInt, pcharText: COpaquePointer?, pstaTextAttr: COpaquePointer?, pcNumChars: COpaquePointer?, cMaxChars: UInt): Int
    fun GetPositionOfContext(psc: COpaquePointer?, pcCharacterPosition: COpaquePointer?, cNumChars: COpaquePointer?): Int
    fun GetContextOfPosition(cCharacterPosition: UInt, cNumChars: UInt, ppsc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c22u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c22u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c21u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetDocumentClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetDocumentAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetPositionOfLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetLineOfPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IDebugDocumentTextImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetPositionOfContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextImpl).GetContextOfPosition(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugDocumentTextAuthor_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugDocumentTextAuthor_13(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentTextAuthor_14(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IDebugDocumentTextAuthor(ptr: COpaquePointer) : IDebugDocumentText(ptr) {
    fun InsertText(cCharacterPosition: UInt, cNumToInsert: UInt, pcharText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentTextAuthor_12(ptr, cCharacterPosition, cNumToInsert, pcharText))
    fun InsertText(cCharacterPosition: UInt, cNumToInsert: UInt, pcharText: CValuesRef<*>?): Int = memScoped { InsertText(cCharacterPosition, cNumToInsert, pcharText?.getPointer(this)) }
    fun RemoveText(cCharacterPosition: UInt, cNumToRemove: UInt): Int = checkHresult(abiIDebugDocumentTextAuthor_13(ptr, cCharacterPosition, cNumToRemove))
    fun ReplaceText(cCharacterPosition: UInt, cNumToReplace: UInt, pcharText: CPointer<*>?): Int = checkHresult(abiIDebugDocumentTextAuthor_14(ptr, cCharacterPosition, cNumToReplace, pcharText))
    fun ReplaceText(cCharacterPosition: UInt, cNumToReplace: UInt, pcharText: CValuesRef<*>?): Int = memScoped { ReplaceText(cCharacterPosition, cNumToReplace, pcharText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c24u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentTextAuthorImpl : IDebugDocumentTextImpl {
    fun InsertText(cCharacterPosition: UInt, cNumToInsert: UInt, pcharText: COpaquePointer?): Int
    fun RemoveText(cCharacterPosition: UInt, cNumToRemove: UInt): Int
    fun ReplaceText(cCharacterPosition: UInt, cNumToReplace: UInt, pcharText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c24u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c24u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c22u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c21u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c1fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetDocumentClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetDocumentAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetPositionOfLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetLineOfPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetPositionOfContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).GetContextOfPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).InsertText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).RemoveText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextAuthorImpl).ReplaceText(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugDocumentTextEvents_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugDocumentTextEvents_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentTextEvents_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentTextEvents_6(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentTextEvents_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDebugDocumentTextEvents_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDebugDocumentTextEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onDestroy(): Int = checkHresult(abiIDebugDocumentTextEvents_3(ptr))
    fun onInsertText(cCharacterPosition: UInt, cNumToInsert: UInt): Int = checkHresult(abiIDebugDocumentTextEvents_4(ptr, cCharacterPosition, cNumToInsert))
    fun onRemoveText(cCharacterPosition: UInt, cNumToRemove: UInt): Int = checkHresult(abiIDebugDocumentTextEvents_5(ptr, cCharacterPosition, cNumToRemove))
    fun onReplaceText(cCharacterPosition: UInt, cNumToReplace: UInt): Int = checkHresult(abiIDebugDocumentTextEvents_6(ptr, cCharacterPosition, cNumToReplace))
    fun onUpdateTextAttributes(cCharacterPosition: UInt, cNumToUpdate: UInt): Int = checkHresult(abiIDebugDocumentTextEvents_7(ptr, cCharacterPosition, cNumToUpdate))
    fun onUpdateDocumentAttributes(textdocattr: UInt): Int = checkHresult(abiIDebugDocumentTextEvents_8(ptr, textdocattr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c23u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentTextEventsImpl {
    fun onDestroy(): Int
    fun onInsertText(cCharacterPosition: UInt, cNumToInsert: UInt): Int
    fun onRemoveText(cCharacterPosition: UInt, cNumToRemove: UInt): Int
    fun onReplaceText(cCharacterPosition: UInt, cNumToReplace: UInt): Int
    fun onUpdateTextAttributes(cCharacterPosition: UInt, cNumToUpdate: UInt): Int
    fun onUpdateDocumentAttributes(textdocattr: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c23u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c23u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onDestroy() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onInsertText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onRemoveText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onReplaceText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onUpdateTextAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDebugDocumentTextEventsImpl).onUpdateDocumentAttributes(a0) } },
            ))
        }
    }
}

private fun abiIDebugDocumentTextExternalAuthor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugDocumentTextExternalAuthor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugDocumentTextExternalAuthor_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugDocumentTextExternalAuthor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPathName(pbstrLongName: CPointer<*>?, pfIsOriginalFile: CPointer<*>?): Int = checkHresult(abiIDebugDocumentTextExternalAuthor_3(ptr, pbstrLongName, pfIsOriginalFile))
    fun GetPathName(pbstrLongName: CValuesRef<*>?, pfIsOriginalFile: CValuesRef<*>?): Int = memScoped { GetPathName(pbstrLongName?.getPointer(this), pfIsOriginalFile?.getPointer(this)) }
    fun GetFileName(pbstrShortName: CPointer<*>?): Int = checkHresult(abiIDebugDocumentTextExternalAuthor_4(ptr, pbstrShortName))
    fun GetFileName(pbstrShortName: CValuesRef<*>?): Int = memScoped { GetFileName(pbstrShortName?.getPointer(this)) }
    fun NotifyChanged(): Int = checkHresult(abiIDebugDocumentTextExternalAuthor_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c25u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugDocumentTextExternalAuthorImpl {
    fun GetPathName(pbstrLongName: COpaquePointer?, pfIsOriginalFile: COpaquePointer?): Int
    fun GetFileName(pbstrShortName: COpaquePointer?): Int
    fun NotifyChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c25u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c25u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextExternalAuthorImpl).GetPathName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextExternalAuthorImpl).GetFileName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugDocumentTextExternalAuthorImpl).NotifyChanged() } },
            ))
        }
    }
}

private fun abiIDebugExpression_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugExpression_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugExpression_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDebugExpression_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugExpression_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDebugExpression(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(pdecb: CPointer<*>?): Int = checkHresult(abiIDebugExpression_3(ptr, pdecb))
    fun Start(pdecb: CValuesRef<*>?): Int = memScoped { Start(pdecb?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIDebugExpression_4(ptr))
    fun QueryIsComplete(): Int = checkHresult(abiIDebugExpression_5(ptr))
    fun GetResultAsString(phrResult: CPointer<*>?, pbstrResult: CPointer<*>?): Int = checkHresult(abiIDebugExpression_6(ptr, phrResult, pbstrResult))
    fun GetResultAsString(phrResult: CValuesRef<*>?, pbstrResult: CValuesRef<*>?): Int = memScoped { GetResultAsString(phrResult?.getPointer(this), pbstrResult?.getPointer(this)) }
    fun GetResultAsDebugProperty(phrResult: CPointer<*>?, ppdp: CPointer<*>?): Int = checkHresult(abiIDebugExpression_7(ptr, phrResult, ppdp))
    fun GetResultAsDebugProperty(phrResult: CValuesRef<*>?, ppdp: CValuesRef<*>?): Int = memScoped { GetResultAsDebugProperty(phrResult?.getPointer(this), ppdp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c14u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugExpressionImpl {
    fun Start(pdecb: COpaquePointer?): Int
    fun Abort(): Int
    fun QueryIsComplete(): Int
    fun GetResultAsString(phrResult: COpaquePointer?, pbstrResult: COpaquePointer?): Int
    fun GetResultAsDebugProperty(phrResult: COpaquePointer?, ppdp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c14u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c14u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugExpressionImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugExpressionImpl).Abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugExpressionImpl).QueryIsComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugExpressionImpl).GetResultAsString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugExpressionImpl).GetResultAsDebugProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugExpressionCallBack_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugExpressionCallBack(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onComplete(): Int = checkHresult(abiIDebugExpressionCallBack_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c16u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugExpressionCallBackImpl {
    fun onComplete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c16u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c16u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugExpressionCallBackImpl).onComplete() } },
            ))
        }
    }
}

private fun abiIDebugExpressionContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIDebugExpressionContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDebugExpressionContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseLanguageText(pstrCode: CPointer<*>?, nRadix: UInt, pstrDelimiter: CPointer<*>?, dwFlags: UInt, ppe: CPointer<*>?): Int = checkHresult(abiIDebugExpressionContext_3(ptr, pstrCode, nRadix, pstrDelimiter, dwFlags, ppe))
    fun ParseLanguageText(pstrCode: CValuesRef<*>?, nRadix: UInt, pstrDelimiter: CValuesRef<*>?, dwFlags: UInt, ppe: CValuesRef<*>?): Int = memScoped { ParseLanguageText(pstrCode?.getPointer(this), nRadix, pstrDelimiter?.getPointer(this), dwFlags, ppe?.getPointer(this)) }
    fun GetLanguageInfo(pbstrLanguageName: CPointer<*>?, pLanguageID: CPointer<*>?): Int = checkHresult(abiIDebugExpressionContext_4(ptr, pbstrLanguageName, pLanguageID))
    fun GetLanguageInfo(pbstrLanguageName: CValuesRef<*>?, pLanguageID: CValuesRef<*>?): Int = memScoped { GetLanguageInfo(pbstrLanguageName?.getPointer(this), pLanguageID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c15u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugExpressionContextImpl {
    fun ParseLanguageText(pstrCode: COpaquePointer?, nRadix: UInt, pstrDelimiter: COpaquePointer?, dwFlags: UInt, ppe: COpaquePointer?): Int
    fun GetLanguageInfo(pbstrLanguageName: COpaquePointer?, pLanguageID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c15u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c15u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDebugExpressionContextImpl).ParseLanguageText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugExpressionContextImpl).GetLanguageInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugFormatter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDebugFormatter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDebugFormatter_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDebugFormatter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStringForVariant(pvar: CPointer<*>?, nRadix: UInt, pbstrValue: CPointer<*>?): Int = checkHresult(abiIDebugFormatter_3(ptr, pvar, nRadix, pbstrValue))
    fun GetStringForVariant(pvar: CValuesRef<*>?, nRadix: UInt, pbstrValue: CValuesRef<*>?): Int = memScoped { GetStringForVariant(pvar?.getPointer(this), nRadix, pbstrValue?.getPointer(this)) }
    fun GetVariantForString(pwstrValue: CPointer<*>?, pvar: CPointer<*>?): Int = checkHresult(abiIDebugFormatter_4(ptr, pwstrValue, pvar))
    fun GetVariantForString(pwstrValue: CValuesRef<*>?, pvar: CValuesRef<*>?): Int = memScoped { GetVariantForString(pwstrValue?.getPointer(this), pvar?.getPointer(this)) }
    fun GetStringForVarType(vt: UShort, ptdescArrayType: CPointer<*>?, pbstr: CPointer<*>?): Int = checkHresult(abiIDebugFormatter_5(ptr, vt, ptdescArrayType, pbstr))
    fun GetStringForVarType(vt: UShort, ptdescArrayType: CValuesRef<*>?, pbstr: CValuesRef<*>?): Int = memScoped { GetStringForVarType(vt, ptdescArrayType?.getPointer(this), pbstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c05u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugFormatterImpl {
    fun GetStringForVariant(pvar: COpaquePointer?, nRadix: UInt, pbstrValue: COpaquePointer?): Int
    fun GetVariantForString(pwstrValue: COpaquePointer?, pvar: COpaquePointer?): Int
    fun GetStringForVarType(vt: UShort, ptdescArrayType: COpaquePointer?, pbstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c05u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c05u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugFormatterImpl).GetStringForVariant(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugFormatterImpl).GetVariantForString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugFormatterImpl).GetStringForVarType(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDebugHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDebugHelper_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDebugHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePropertyBrowser(pvar: CPointer<*>?, bstrName: CPointer<*>?, pdat: CPointer<*>?, ppdob: CPointer<*>?): Int = checkHresult(abiIDebugHelper_3(ptr, pvar, bstrName, pdat, ppdob))
    fun CreatePropertyBrowser(pvar: CValuesRef<*>?, bstrName: CValuesRef<*>?, pdat: CValuesRef<*>?, ppdob: CValuesRef<*>?): Int = memScoped { CreatePropertyBrowser(pvar?.getPointer(this), bstrName?.getPointer(this), pdat?.getPointer(this), ppdob?.getPointer(this)) }
    fun CreatePropertyBrowserEx(pvar: CPointer<*>?, bstrName: CPointer<*>?, pdat: CPointer<*>?, pdf: CPointer<*>?, ppdob: CPointer<*>?): Int = checkHresult(abiIDebugHelper_4(ptr, pvar, bstrName, pdat, pdf, ppdob))
    fun CreatePropertyBrowserEx(pvar: CValuesRef<*>?, bstrName: CValuesRef<*>?, pdat: CValuesRef<*>?, pdf: CValuesRef<*>?, ppdob: CValuesRef<*>?): Int = memScoped { CreatePropertyBrowserEx(pvar?.getPointer(this), bstrName?.getPointer(this), pdat?.getPointer(this), pdf?.getPointer(this), ppdob?.getPointer(this)) }
    fun CreateSimpleConnectionPoint(pdisp: CPointer<*>?, ppscp: CPointer<*>?): Int = checkHresult(abiIDebugHelper_5(ptr, pdisp, ppscp))
    fun CreateSimpleConnectionPoint(pdisp: CValuesRef<*>?, ppscp: CValuesRef<*>?): Int = memScoped { CreateSimpleConnectionPoint(pdisp?.getPointer(this), ppscp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugHelperImpl {
    fun CreatePropertyBrowser(pvar: COpaquePointer?, bstrName: COpaquePointer?, pdat: COpaquePointer?, ppdob: COpaquePointer?): Int
    fun CreatePropertyBrowserEx(pvar: COpaquePointer?, bstrName: COpaquePointer?, pdat: COpaquePointer?, pdf: COpaquePointer?, ppdob: COpaquePointer?): Int
    fun CreateSimpleConnectionPoint(pdisp: COpaquePointer?, ppscp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c3fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDebugHelperImpl).CreatePropertyBrowser(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDebugHelperImpl).CreatePropertyBrowserEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDebugHelperImpl).CreateSimpleConnectionPoint(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugSessionProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugSessionProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartDebugSession(pda: CPointer<*>?): Int = checkHresult(abiIDebugSessionProvider_3(ptr, pda))
    fun StartDebugSession(pda: CValuesRef<*>?): Int = memScoped { StartDebugSession(pda?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c29u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugSessionProviderImpl {
    fun StartDebugSession(pda: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c29u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c29u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugSessionProviderImpl).StartDebugSession(a0) } },
            ))
        }
    }
}

private fun abiIDebugStackFrame_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugStackFrame_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugStackFrame_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDebugStackFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugStackFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugStackFrame(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCodeContext(ppcc: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame_3(ptr, ppcc))
    fun GetCodeContext(ppcc: CValuesRef<*>?): Int = memScoped { GetCodeContext(ppcc?.getPointer(this)) }
    fun GetDescriptionString(fLong: Int, pbstrDescription: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame_4(ptr, fLong, pbstrDescription))
    fun GetDescriptionString(fLong: Int, pbstrDescription: CValuesRef<*>?): Int = memScoped { GetDescriptionString(fLong, pbstrDescription?.getPointer(this)) }
    fun GetLanguageString(fLong: Int, pbstrLanguage: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame_5(ptr, fLong, pbstrLanguage))
    fun GetLanguageString(fLong: Int, pbstrLanguage: CValuesRef<*>?): Int = memScoped { GetLanguageString(fLong, pbstrLanguage?.getPointer(this)) }
    fun GetThread(ppat: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame_6(ptr, ppat))
    fun GetThread(ppat: CValuesRef<*>?): Int = memScoped { GetThread(ppat?.getPointer(this)) }
    fun GetDebugProperty(ppDebugProp: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame_7(ptr, ppDebugProp))
    fun GetDebugProperty(ppDebugProp: CValuesRef<*>?): Int = memScoped { GetDebugProperty(ppDebugProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c17u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugStackFrameImpl {
    fun GetCodeContext(ppcc: COpaquePointer?): Int
    fun GetDescriptionString(fLong: Int, pbstrDescription: COpaquePointer?): Int
    fun GetLanguageString(fLong: Int, pbstrLanguage: COpaquePointer?): Int
    fun GetThread(ppat: COpaquePointer?): Int
    fun GetDebugProperty(ppDebugProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c17u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c17u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameImpl).GetCodeContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameImpl).GetDescriptionString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameImpl).GetLanguageString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameImpl).GetThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameImpl).GetDebugProperty(a0) } },
            ))
        }
    }
}

private fun abiIDebugStackFrame110_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugStackFrame110_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugStackFrame110(ptr: COpaquePointer) : IDebugStackFrame(ptr) {
    fun GetStackFrameType(pStackFrameKind: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame110_8(ptr, pStackFrameKind))
    fun GetStackFrameType(pStackFrameKind: CValuesRef<*>?): Int = memScoped { GetStackFrameType(pStackFrameKind?.getPointer(this)) }
    fun GetScriptInvocationContext(ppInvocationContext: CPointer<*>?): Int = checkHresult(abiIDebugStackFrame110_9(ptr, ppInvocationContext))
    fun GetScriptInvocationContext(ppInvocationContext: CValuesRef<*>?): Int = memScoped { GetScriptInvocationContext(ppInvocationContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b509611u, 0xb6eau, 0x4b24u, 0xadcbd0ccfd1a7e33uL)
    }
}

interface IDebugStackFrame110Impl : IDebugStackFrameImpl {
    fun GetStackFrameType(pStackFrameKind: COpaquePointer?): Int
    fun GetScriptInvocationContext(ppInvocationContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b509611u, 0xb6eau, 0x4b24u, 0xadcbd0ccfd1a7e33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b509611u, 0xb6eau, 0x4b24u, 0xadcbd0ccfd1a7e33uL), guidOf(0x51973c17u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetCodeContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetDescriptionString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetLanguageString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetDebugProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetStackFrameType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrame110Impl).GetScriptInvocationContext(a0) } },
            ))
        }
    }
}

private fun abiIDebugStackFrameSniffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugStackFrameSniffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumStackFrames(ppedsf: CPointer<*>?): Int = checkHresult(abiIDebugStackFrameSniffer_3(ptr, ppedsf))
    fun EnumStackFrames(ppedsf: CValuesRef<*>?): Int = memScoped { EnumStackFrames(ppedsf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c18u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugStackFrameSnifferImpl {
    fun EnumStackFrames(ppedsf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c18u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c18u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameSnifferImpl).EnumStackFrames(a0) } },
            ))
        }
    }
}

private fun abiIDebugStackFrameSnifferEx32_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDebugStackFrameSnifferEx32(ptr: COpaquePointer) : IDebugStackFrameSniffer(ptr) {
    fun EnumStackFramesEx32(dwSpMin: UInt, ppedsf: CPointer<*>?): Int = checkHresult(abiIDebugStackFrameSnifferEx32_4(ptr, dwSpMin, ppedsf))
    fun EnumStackFramesEx32(dwSpMin: UInt, ppedsf: CValuesRef<*>?): Int = memScoped { EnumStackFramesEx32(dwSpMin, ppedsf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c19u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugStackFrameSnifferEx32Impl : IDebugStackFrameSnifferImpl {
    fun EnumStackFramesEx32(dwSpMin: UInt, ppedsf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c19u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c19u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c18u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameSnifferEx32Impl).EnumStackFrames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameSnifferEx32Impl).EnumStackFramesEx32(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugStackFrameSnifferEx64_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class IDebugStackFrameSnifferEx64(ptr: COpaquePointer) : IDebugStackFrameSniffer(ptr) {
    fun EnumStackFramesEx64(dwSpMin: ULong, ppedsf: CPointer<*>?): Int = checkHresult(abiIDebugStackFrameSnifferEx64_4(ptr, dwSpMin, ppedsf))
    fun EnumStackFramesEx64(dwSpMin: ULong, ppedsf: CValuesRef<*>?): Int = memScoped { EnumStackFramesEx64(dwSpMin, ppedsf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cd12af4u, 0x49c1u, 0x4d52u, 0x8d8ac146f47581aauL)
    }
}

interface IDebugStackFrameSnifferEx64Impl : IDebugStackFrameSnifferImpl {
    fun EnumStackFramesEx64(dwSpMin: ULong, ppedsf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cd12af4u, 0x49c1u, 0x4d52u, 0x8d8ac146f47581aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cd12af4u, 0x49c1u, 0x4d52u, 0x8d8ac146f47581aauL), guidOf(0x51973c18u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameSnifferEx64Impl).EnumStackFrames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IDebugStackFrameSnifferEx64Impl).EnumStackFramesEx64(a0, a1) } },
            ))
        }
    }
}

private fun abiIDebugSyncOperation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSyncOperation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDebugSyncOperation_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDebugSyncOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTargetThread(ppatTarget: CPointer<*>?): Int = checkHresult(abiIDebugSyncOperation_3(ptr, ppatTarget))
    fun GetTargetThread(ppatTarget: CValuesRef<*>?): Int = memScoped { GetTargetThread(ppatTarget?.getPointer(this)) }
    fun Execute(ppunkResult: CPointer<*>?): Int = checkHresult(abiIDebugSyncOperation_4(ptr, ppunkResult))
    fun Execute(ppunkResult: CValuesRef<*>?): Int = memScoped { Execute(ppunkResult?.getPointer(this)) }
    fun InProgressAbort(): Int = checkHresult(abiIDebugSyncOperation_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugSyncOperationImpl {
    fun GetTargetThread(ppatTarget: COpaquePointer?): Int
    fun Execute(ppunkResult: COpaquePointer?): Int
    fun InProgressAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugSyncOperationImpl).GetTargetThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugSyncOperationImpl).Execute(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDebugSyncOperationImpl).InProgressAbort() } },
            ))
        }
    }
}

private fun abiIDebugThreadCall32_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

open class IDebugThreadCall32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThreadCallHandler(dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int = checkHresult(abiIDebugThreadCall32_3(ptr, dwParam1, dwParam2, dwParam3))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c36u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugThreadCall32Impl {
    fun ThreadCallHandler(dwParam1: UInt, dwParam2: UInt, dwParam3: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c36u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c36u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDebugThreadCall32Impl).ThreadCallHandler(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugThreadCall64_3(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

open class IDebugThreadCall64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThreadCallHandler(dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int = checkHresult(abiIDebugThreadCall64_3(ptr, dwParam1, dwParam2, dwParam3))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb3fa335u, 0xe979u, 0x42fdu, 0x9fcfa7546a0f3905uL)
    }
}

interface IDebugThreadCall64Impl {
    fun ThreadCallHandler(dwParam1: ULong, dwParam2: ULong, dwParam3: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb3fa335u, 0xe979u, 0x42fdu, 0x9fcfa7546a0f3905uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb3fa335u, 0xe979u, 0x42fdu, 0x9fcfa7546a0f3905uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IDebugThreadCall64Impl).ThreadCallHandler(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIEnumDebugApplicationNodes_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugApplicationNodes_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugApplicationNodes_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugApplicationNodes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugApplicationNodes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, pprddp: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugApplicationNodes_3(ptr, celt, pprddp, pceltFetched))
    fun Next(celt: UInt, pprddp: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, pprddp?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugApplicationNodes_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugApplicationNodes_5(ptr))
    fun Clone(pperddp: CPointer<*>?): Int = checkHresult(abiIEnumDebugApplicationNodes_6(ptr, pperddp))
    fun Clone(pperddp: CValuesRef<*>?): Int = memScoped { Clone(pperddp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugApplicationNodesImpl {
    fun Next(celt: UInt, pprddp: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(pperddp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c3au, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugApplicationNodesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugApplicationNodesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugApplicationNodesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugApplicationNodesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugCodeContexts_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugCodeContexts_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugCodeContexts_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugCodeContexts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugCodeContexts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, pscc: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugCodeContexts_3(ptr, celt, pscc, pceltFetched))
    fun Next(celt: UInt, pscc: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, pscc?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugCodeContexts_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugCodeContexts_5(ptr))
    fun Clone(ppescc: CPointer<*>?): Int = checkHresult(abiIEnumDebugCodeContexts_6(ptr, ppescc))
    fun Clone(ppescc: CValuesRef<*>?): Int = memScoped { Clone(ppescc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugCodeContextsImpl {
    fun Next(celt: UInt, pscc: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppescc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugCodeContextsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugCodeContextsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugCodeContextsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugCodeContextsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugExpressionContexts_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugExpressionContexts_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugExpressionContexts_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugExpressionContexts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugExpressionContexts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppdec: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugExpressionContexts_3(ptr, celt, ppdec, pceltFetched))
    fun Next(celt: UInt, ppdec: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppdec?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugExpressionContexts_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugExpressionContexts_5(ptr))
    fun Clone(ppedec: CPointer<*>?): Int = checkHresult(abiIEnumDebugExpressionContexts_6(ptr, ppedec))
    fun Clone(ppedec: CValuesRef<*>?): Int = memScoped { Clone(ppedec?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c40u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugExpressionContextsImpl {
    fun Next(celt: UInt, ppdec: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppedec: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c40u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c40u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugExpressionContextsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugExpressionContextsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugExpressionContextsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugExpressionContextsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugStackFrames_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugStackFrames_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugStackFrames_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugStackFrames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugStackFrames(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, prgdsfd: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugStackFrames_3(ptr, celt, prgdsfd, pceltFetched))
    fun Next(celt: UInt, prgdsfd: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, prgdsfd?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugStackFrames_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugStackFrames_5(ptr))
    fun Clone(ppedsf: CPointer<*>?): Int = checkHresult(abiIEnumDebugStackFrames_6(ptr, ppedsf))
    fun Clone(ppedsf: CValuesRef<*>?): Int = memScoped { Clone(ppedsf?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugStackFramesImpl {
    fun Next(celt: UInt, prgdsfd: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppedsf: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c1eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c1eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFramesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugStackFramesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFramesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFramesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugStackFrames64_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IEnumDebugStackFrames64(ptr: COpaquePointer) : IEnumDebugStackFrames(ptr) {
    fun Next64(celt: UInt, prgdsfd: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugStackFrames64_7(ptr, celt, prgdsfd, pceltFetched))
    fun Next64(celt: UInt, prgdsfd: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next64(celt, prgdsfd?.getPointer(this), pceltFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc38853u, 0xc1b0u, 0x4176u, 0xa984b298361027afuL)
    }
}

interface IEnumDebugStackFrames64Impl : IEnumDebugStackFramesImpl {
    fun Next64(celt: UInt, prgdsfd: COpaquePointer?, pceltFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc38853u, 0xc1b0u, 0x4176u, 0xa984b298361027afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc38853u, 0xc1b0u, 0x4176u, 0xa984b298361027afuL), guidOf(0x51973c1eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFrames64Impl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugStackFrames64Impl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFrames64Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFrames64Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugStackFrames64Impl).Next64(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIEnumJsStackFrames_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumJsStackFrames_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IEnumJsStackFrames(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFrameCount: UInt, pFrames: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumJsStackFrames_3(ptr, cFrameCount, pFrames, pcFetched))
    fun Next(cFrameCount: UInt, pFrames: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFrameCount, pFrames?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumJsStackFrames_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7da34bu, 0xfb51u, 0x4791u, 0xabe7cb5bdf419755uL)
    }
}

interface IEnumJsStackFramesImpl {
    fun Next(cFrameCount: UInt, pFrames: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7da34bu, 0xfb51u, 0x4791u, 0xabe7cb5bdf419755uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e7da34bu, 0xfb51u, 0x4791u, 0xabe7cb5bdf419755uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumJsStackFramesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumJsStackFramesImpl).Reset() } },
            ))
        }
    }
}

private fun abiIEnumRemoteDebugApplicationThreads_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRemoteDebugApplicationThreads_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumRemoteDebugApplicationThreads_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRemoteDebugApplicationThreads_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumRemoteDebugApplicationThreads(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, pprdat: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumRemoteDebugApplicationThreads_3(ptr, celt, pprdat, pceltFetched))
    fun Next(celt: UInt, pprdat: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, pprdat?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumRemoteDebugApplicationThreads_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumRemoteDebugApplicationThreads_5(ptr))
    fun Clone(pperdat: CPointer<*>?): Int = checkHresult(abiIEnumRemoteDebugApplicationThreads_6(ptr, pperdat))
    fun Clone(pperdat: CValuesRef<*>?): Int = memScoped { Clone(pperdat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumRemoteDebugApplicationThreadsImpl {
    fun Next(celt: UInt, pprdat: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(pperdat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c3cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationThreadsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRemoteDebugApplicationThreadsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationThreadsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationThreadsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumRemoteDebugApplications_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRemoteDebugApplications_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumRemoteDebugApplications_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRemoteDebugApplications_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumRemoteDebugApplications(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppda: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumRemoteDebugApplications_3(ptr, celt, ppda, pceltFetched))
    fun Next(celt: UInt, ppda: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppda?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumRemoteDebugApplications_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumRemoteDebugApplications_5(ptr))
    fun Clone(ppessd: CPointer<*>?): Int = checkHresult(abiIEnumRemoteDebugApplications_6(ptr, ppessd))
    fun Clone(ppessd: CValuesRef<*>?): Int = memScoped { Clone(ppessd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumRemoteDebugApplicationsImpl {
    fun Next(celt: UInt, ppda: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppessd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c3bu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRemoteDebugApplicationsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRemoteDebugApplicationsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIJsDebug_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3))

open class IJsDebug(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenVirtualProcess(processId: UInt, runtimeJsBaseAddress: ULong, pDataTarget: CPointer<*>?, ppProcess: CPointer<*>?): Int = checkHresult(abiIJsDebug_3(ptr, processId, runtimeJsBaseAddress, pDataTarget, ppProcess))
    fun OpenVirtualProcess(processId: UInt, runtimeJsBaseAddress: ULong, pDataTarget: CValuesRef<*>?, ppProcess: CValuesRef<*>?): Int = memScoped { OpenVirtualProcess(processId, runtimeJsBaseAddress, pDataTarget?.getPointer(this), ppProcess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe0e89dau, 0x2ac5u, 0x4c04u, 0xac5e59956aae3613uL)
    }
}

interface IJsDebugImpl {
    fun OpenVirtualProcess(processId: UInt, runtimeJsBaseAddress: ULong, pDataTarget: COpaquePointer?, ppProcess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe0e89dau, 0x2ac5u, 0x4c04u, 0xac5e59956aae3613uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe0e89dau, 0x2ac5u, 0x4c04u, 0xac5e59956aae3613uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IJsDebugImpl).OpenVirtualProcess(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIJsDebugBreakPoint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsDebugBreakPoint_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIJsDebugBreakPoint_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIJsDebugBreakPoint_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIJsDebugBreakPoint_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IJsDebugBreakPoint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsEnabled(pIsEnabled: CPointer<*>?): Int = checkHresult(abiIJsDebugBreakPoint_3(ptr, pIsEnabled))
    fun IsEnabled(pIsEnabled: CValuesRef<*>?): Int = memScoped { IsEnabled(pIsEnabled?.getPointer(this)) }
    fun Enable(): Int = checkHresult(abiIJsDebugBreakPoint_4(ptr))
    fun Disable(): Int = checkHresult(abiIJsDebugBreakPoint_5(ptr))
    fun Delete(): Int = checkHresult(abiIJsDebugBreakPoint_6(ptr))
    fun GetDocumentPosition(pDocumentId: CPointer<*>?, pCharacterOffset: CPointer<*>?, pStatementCharCount: CPointer<*>?): Int = checkHresult(abiIJsDebugBreakPoint_7(ptr, pDocumentId, pCharacterOffset, pStatementCharCount))
    fun GetDocumentPosition(pDocumentId: CValuesRef<*>?, pCharacterOffset: CValuesRef<*>?, pStatementCharCount: CValuesRef<*>?): Int = memScoped { GetDocumentPosition(pDocumentId?.getPointer(this), pCharacterOffset?.getPointer(this), pStatementCharCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf6773e3u, 0xed8du, 0x488bu, 0x8a3e5812577d1542uL)
    }
}

interface IJsDebugBreakPointImpl {
    fun IsEnabled(pIsEnabled: COpaquePointer?): Int
    fun Enable(): Int
    fun Disable(): Int
    fun Delete(): Int
    fun GetDocumentPosition(pDocumentId: COpaquePointer?, pCharacterOffset: COpaquePointer?, pStatementCharCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf6773e3u, 0xed8du, 0x488bu, 0x8a3e5812577d1542uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf6773e3u, 0xed8du, 0x488bu, 0x8a3e5812577d1542uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugBreakPointImpl).IsEnabled(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IJsDebugBreakPointImpl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IJsDebugBreakPointImpl).Disable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IJsDebugBreakPointImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IJsDebugBreakPointImpl).GetDocumentPosition(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIJsDebugDataTarget_3(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), a3.toInt(), address(a4))

private fun abiIJsDebugDataTarget_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt())

private fun abiIJsDebugDataTarget_5(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIJsDebugDataTarget_6(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt())

private fun abiIJsDebugDataTarget_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIJsDebugDataTarget_8(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIJsDebugDataTarget_9(self: COpaquePointer?, a0: ULong, a1: UShort, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIJsDebugDataTarget_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsDebugDataTarget_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class IJsDebugDataTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadMemory(address0: ULong, flags: Int, pBuffer: CPointer<*>?, size: UInt, pBytesRead: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_3(ptr, address0, flags, pBuffer, size, pBytesRead))
    fun ReadMemory(address0: ULong, flags: Int, pBuffer: CValuesRef<*>?, size: UInt, pBytesRead: CValuesRef<*>?): Int = memScoped { ReadMemory(address0, flags, pBuffer?.getPointer(this), size, pBytesRead?.getPointer(this)) }
    fun WriteMemory(address0: ULong, pMemory: CPointer<*>?, size: UInt): Int = checkHresult(abiIJsDebugDataTarget_4(ptr, address0, pMemory, size))
    fun WriteMemory(address0: ULong, pMemory: CValuesRef<*>?, size: UInt): Int = memScoped { WriteMemory(address0, pMemory?.getPointer(this), size) }
    fun AllocateVirtualMemory(address0: ULong, size: UInt, allocationType: UInt, pageProtection: UInt, pAllocatedAddress: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_5(ptr, address0, size, allocationType, pageProtection, pAllocatedAddress))
    fun AllocateVirtualMemory(address0: ULong, size: UInt, allocationType: UInt, pageProtection: UInt, pAllocatedAddress: CValuesRef<*>?): Int = memScoped { AllocateVirtualMemory(address0, size, allocationType, pageProtection, pAllocatedAddress?.getPointer(this)) }
    fun FreeVirtualMemory(address0: ULong, size: UInt, freeType: UInt): Int = checkHresult(abiIJsDebugDataTarget_6(ptr, address0, size, freeType))
    fun GetTlsValue(threadId: UInt, tlsIndex: UInt, pValue: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_7(ptr, threadId, tlsIndex, pValue))
    fun GetTlsValue(threadId: UInt, tlsIndex: UInt, pValue: CValuesRef<*>?): Int = memScoped { GetTlsValue(threadId, tlsIndex, pValue?.getPointer(this)) }
    fun ReadBSTR(address0: ULong, pString: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_8(ptr, address0, pString))
    fun ReadBSTR(address0: ULong, pString: CValuesRef<*>?): Int = memScoped { ReadBSTR(address0, pString?.getPointer(this)) }
    fun ReadNullTerminatedString(address0: ULong, characterSize: UShort, maxCharacters: UInt, pString: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_9(ptr, address0, characterSize, maxCharacters, pString))
    fun ReadNullTerminatedString(address0: ULong, characterSize: UShort, maxCharacters: UInt, pString: CValuesRef<*>?): Int = memScoped { ReadNullTerminatedString(address0, characterSize, maxCharacters, pString?.getPointer(this)) }
    fun CreateStackFrameEnumerator(threadId: UInt, ppEnumerator: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_10(ptr, threadId, ppEnumerator))
    fun CreateStackFrameEnumerator(threadId: UInt, ppEnumerator: CValuesRef<*>?): Int = memScoped { CreateStackFrameEnumerator(threadId, ppEnumerator?.getPointer(this)) }
    fun GetThreadContext(threadId: UInt, contextFlags: UInt, contextSize: UInt, pContext: CPointer<*>?): Int = checkHresult(abiIJsDebugDataTarget_11(ptr, threadId, contextFlags, contextSize, pContext))
    fun GetThreadContext(threadId: UInt, contextFlags: UInt, contextSize: UInt, pContext: CValuesRef<*>?): Int = memScoped { GetThreadContext(threadId, contextFlags, contextSize, pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53b28977u, 0x53a1u, 0x48e5u, 0x90005d0dfa893931uL)
    }
}

interface IJsDebugDataTargetImpl {
    fun ReadMemory(address0: ULong, flags: Int, pBuffer: COpaquePointer?, size: UInt, pBytesRead: COpaquePointer?): Int
    fun WriteMemory(address0: ULong, pMemory: COpaquePointer?, size: UInt): Int
    fun AllocateVirtualMemory(address0: ULong, size: UInt, allocationType: UInt, pageProtection: UInt, pAllocatedAddress: COpaquePointer?): Int
    fun FreeVirtualMemory(address0: ULong, size: UInt, freeType: UInt): Int
    fun GetTlsValue(threadId: UInt, tlsIndex: UInt, pValue: COpaquePointer?): Int
    fun ReadBSTR(address0: ULong, pString: COpaquePointer?): Int
    fun ReadNullTerminatedString(address0: ULong, characterSize: UShort, maxCharacters: UInt, pString: COpaquePointer?): Int
    fun CreateStackFrameEnumerator(threadId: UInt, ppEnumerator: COpaquePointer?): Int
    fun GetThreadContext(threadId: UInt, contextFlags: UInt, contextSize: UInt, pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53b28977u, 0x53a1u, 0x48e5u, 0x90005d0dfa893931uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53b28977u, 0x53a1u, 0x48e5u, 0x90005d0dfa893931uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).ReadMemory(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IJsDebugDataTargetImpl).WriteMemory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).AllocateVirtualMemory(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt -> implemented(self) { (it as IJsDebugDataTargetImpl).FreeVirtualMemory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).GetTlsValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).ReadBSTR(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UShort, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).ReadNullTerminatedString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).CreateStackFrameEnumerator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IJsDebugDataTargetImpl).GetThreadContext(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIJsDebugFrame_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJsDebugFrame_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsDebugFrame_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsDebugFrame_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJsDebugFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsDebugFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJsDebugFrame_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IJsDebugFrame(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStackRange(pStart: CPointer<*>?, pEnd: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_3(ptr, pStart, pEnd))
    fun GetStackRange(pStart: CValuesRef<*>?, pEnd: CValuesRef<*>?): Int = memScoped { GetStackRange(pStart?.getPointer(this), pEnd?.getPointer(this)) }
    fun GetName(pName: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_4(ptr, pName))
    fun GetName(pName: CValuesRef<*>?): Int = memScoped { GetName(pName?.getPointer(this)) }
    fun GetDocumentPositionWithId(pDocumentId: CPointer<*>?, pCharacterOffset: CPointer<*>?, pStatementCharCount: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_5(ptr, pDocumentId, pCharacterOffset, pStatementCharCount))
    fun GetDocumentPositionWithId(pDocumentId: CValuesRef<*>?, pCharacterOffset: CValuesRef<*>?, pStatementCharCount: CValuesRef<*>?): Int = memScoped { GetDocumentPositionWithId(pDocumentId?.getPointer(this), pCharacterOffset?.getPointer(this), pStatementCharCount?.getPointer(this)) }
    fun GetDocumentPositionWithName(pDocumentName: CPointer<*>?, pLine: CPointer<*>?, pColumn: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_6(ptr, pDocumentName, pLine, pColumn))
    fun GetDocumentPositionWithName(pDocumentName: CValuesRef<*>?, pLine: CValuesRef<*>?, pColumn: CValuesRef<*>?): Int = memScoped { GetDocumentPositionWithName(pDocumentName?.getPointer(this), pLine?.getPointer(this), pColumn?.getPointer(this)) }
    fun GetDebugProperty(ppDebugProperty: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_7(ptr, ppDebugProperty))
    fun GetDebugProperty(ppDebugProperty: CValuesRef<*>?): Int = memScoped { GetDebugProperty(ppDebugProperty?.getPointer(this)) }
    fun GetReturnAddress(pReturnAddress: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_8(ptr, pReturnAddress))
    fun GetReturnAddress(pReturnAddress: CValuesRef<*>?): Int = memScoped { GetReturnAddress(pReturnAddress?.getPointer(this)) }
    fun Evaluate(pExpressionText: CPointer<*>?, ppDebugProperty: CPointer<*>?, pError: CPointer<*>?): Int = checkHresult(abiIJsDebugFrame_9(ptr, pExpressionText, ppDebugProperty, pError))
    fun Evaluate(pExpressionText: CValuesRef<*>?, ppDebugProperty: CValuesRef<*>?, pError: CValuesRef<*>?): Int = memScoped { Evaluate(pExpressionText?.getPointer(this), ppDebugProperty?.getPointer(this), pError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9196637u, 0xab9du, 0x44b2u, 0xbad213b95b3f390euL)
    }
}

interface IJsDebugFrameImpl {
    fun GetStackRange(pStart: COpaquePointer?, pEnd: COpaquePointer?): Int
    fun GetName(pName: COpaquePointer?): Int
    fun GetDocumentPositionWithId(pDocumentId: COpaquePointer?, pCharacterOffset: COpaquePointer?, pStatementCharCount: COpaquePointer?): Int
    fun GetDocumentPositionWithName(pDocumentName: COpaquePointer?, pLine: COpaquePointer?, pColumn: COpaquePointer?): Int
    fun GetDebugProperty(ppDebugProperty: COpaquePointer?): Int
    fun GetReturnAddress(pReturnAddress: COpaquePointer?): Int
    fun Evaluate(pExpressionText: COpaquePointer?, ppDebugProperty: COpaquePointer?, pError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9196637u, 0xab9du, 0x44b2u, 0xbad213b95b3f390euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9196637u, 0xab9du, 0x44b2u, 0xbad213b95b3f390euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetStackRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetDocumentPositionWithId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetDocumentPositionWithName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetDebugProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).GetReturnAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IJsDebugFrameImpl).Evaluate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIJsDebugProcess_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsDebugProcess_4(self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt(), a3, address(a4))

private fun abiIJsDebugProcess_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIJsDebugProcess_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IJsDebugProcess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateStackWalker(threadId: UInt, ppStackWalker: CPointer<*>?): Int = checkHresult(abiIJsDebugProcess_3(ptr, threadId, ppStackWalker))
    fun CreateStackWalker(threadId: UInt, ppStackWalker: CValuesRef<*>?): Int = memScoped { CreateStackWalker(threadId, ppStackWalker?.getPointer(this)) }
    fun CreateBreakPoint(documentId: ULong, characterOffset: UInt, characterCount: UInt, isEnabled: Int, ppDebugBreakPoint: CPointer<*>?): Int = checkHresult(abiIJsDebugProcess_4(ptr, documentId, characterOffset, characterCount, isEnabled, ppDebugBreakPoint))
    fun CreateBreakPoint(documentId: ULong, characterOffset: UInt, characterCount: UInt, isEnabled: Int, ppDebugBreakPoint: CValuesRef<*>?): Int = memScoped { CreateBreakPoint(documentId, characterOffset, characterCount, isEnabled, ppDebugBreakPoint?.getPointer(this)) }
    fun PerformAsyncBreak(threadId: UInt): Int = checkHresult(abiIJsDebugProcess_5(ptr, threadId))
    fun GetExternalStepAddress(pCodeAddress: CPointer<*>?): Int = checkHresult(abiIJsDebugProcess_6(ptr, pCodeAddress))
    fun GetExternalStepAddress(pCodeAddress: CValuesRef<*>?): Int = memScoped { GetExternalStepAddress(pCodeAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d587168u, 0x6a2du, 0x4041u, 0xbd3b0de674502862uL)
    }
}

interface IJsDebugProcessImpl {
    fun CreateStackWalker(threadId: UInt, ppStackWalker: COpaquePointer?): Int
    fun CreateBreakPoint(documentId: ULong, characterOffset: UInt, characterCount: UInt, isEnabled: Int, ppDebugBreakPoint: COpaquePointer?): Int
    fun PerformAsyncBreak(threadId: UInt): Int
    fun GetExternalStepAddress(pCodeAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d587168u, 0x6a2du, 0x4041u, 0xbd3b0de674502862uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d587168u, 0x6a2du, 0x4041u, 0xbd3b0de674502862uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugProcessImpl).CreateStackWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IJsDebugProcessImpl).CreateBreakPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IJsDebugProcessImpl).PerformAsyncBreak(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugProcessImpl).GetExternalStepAddress(a0) } },
            ))
        }
    }
}

private fun abiIJsDebugProperty_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIJsDebugProperty_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IJsDebugProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyInfo(nRadix: UInt, pPropertyInfo: CPointer<*>?): Int = checkHresult(abiIJsDebugProperty_3(ptr, nRadix, pPropertyInfo))
    fun GetPropertyInfo(nRadix: UInt, pPropertyInfo: CValuesRef<*>?): Int = memScoped { GetPropertyInfo(nRadix, pPropertyInfo?.getPointer(this)) }
    fun GetMembers(members: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIJsDebugProperty_4(ptr, members, ppEnum))
    fun GetMembers(members: Int, ppEnum: CValuesRef<*>?): Int = memScoped { GetMembers(members, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8ffcf2bu, 0x3aa4u, 0x4320u, 0x85c352a312ba9633uL)
    }
}

interface IJsDebugPropertyImpl {
    fun GetPropertyInfo(nRadix: UInt, pPropertyInfo: COpaquePointer?): Int
    fun GetMembers(members: Int, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8ffcf2bu, 0x3aa4u, 0x4320u, 0x85c352a312ba9633uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8ffcf2bu, 0x3aa4u, 0x4320u, 0x85c352a312ba9633uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugPropertyImpl).GetPropertyInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IJsDebugPropertyImpl).GetMembers(a0, a1) } },
            ))
        }
    }
}

private fun abiIJsDebugStackWalker_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IJsDebugStackWalker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNext(ppFrame: CPointer<*>?): Int = checkHresult(abiIJsDebugStackWalker_3(ptr, ppFrame))
    fun GetNext(ppFrame: CValuesRef<*>?): Int = memScoped { GetNext(ppFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb24b094u, 0x73c4u, 0x456cu, 0xa4ece90ea00bdfe3uL)
    }
}

interface IJsDebugStackWalkerImpl {
    fun GetNext(ppFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb24b094u, 0x73c4u, 0x456cu, 0xa4ece90ea00bdfe3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb24b094u, 0x73c4u, 0x456cu, 0xa4ece90ea00bdfe3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsDebugStackWalkerImpl).GetNext(a0) } },
            ))
        }
    }
}

private fun abiIJsEnumDebugProperty_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIJsEnumDebugProperty_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IJsEnumDebugProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(count: UInt, ppDebugProperty: CPointer<*>?, pActualCount: CPointer<*>?): Int = checkHresult(abiIJsEnumDebugProperty_3(ptr, count, ppDebugProperty, pActualCount))
    fun Next(count: UInt, ppDebugProperty: CValuesRef<*>?, pActualCount: CValuesRef<*>?): Int = memScoped { Next(count, ppDebugProperty?.getPointer(this), pActualCount?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiIJsEnumDebugProperty_4(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4092432fu, 0x2f0fu, 0x4fe1u, 0xb6385b74a52cdcbeuL)
    }
}

interface IJsEnumDebugPropertyImpl {
    fun Next(count: UInt, ppDebugProperty: COpaquePointer?, pActualCount: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4092432fu, 0x2f0fu, 0x4fe1u, 0xb6385b74a52cdcbeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4092432fu, 0x2f0fu, 0x4fe1u, 0xb6385b74a52cdcbeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IJsEnumDebugPropertyImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJsEnumDebugPropertyImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIMachineDebugManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMachineDebugManager_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMachineDebugManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMachineDebugManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddApplication(pda: CPointer<*>?, pdwAppCookie: CPointer<*>?): Int = checkHresult(abiIMachineDebugManager_3(ptr, pda, pdwAppCookie))
    fun AddApplication(pda: CValuesRef<*>?, pdwAppCookie: CValuesRef<*>?): Int = memScoped { AddApplication(pda?.getPointer(this), pdwAppCookie?.getPointer(this)) }
    fun RemoveApplication(dwAppCookie: UInt): Int = checkHresult(abiIMachineDebugManager_4(ptr, dwAppCookie))
    fun EnumApplications(ppeda: CPointer<*>?): Int = checkHresult(abiIMachineDebugManager_5(ptr, ppeda))
    fun EnumApplications(ppeda: CValuesRef<*>?): Int = memScoped { EnumApplications(ppeda?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IMachineDebugManagerImpl {
    fun AddApplication(pda: COpaquePointer?, pdwAppCookie: COpaquePointer?): Int
    fun RemoveApplication(dwAppCookie: UInt): Int
    fun EnumApplications(ppeda: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2cu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMachineDebugManagerImpl).AddApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMachineDebugManagerImpl).RemoveApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMachineDebugManagerImpl).EnumApplications(a0) } },
            ))
        }
    }
}

private fun abiIMachineDebugManagerCookie_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMachineDebugManagerCookie_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMachineDebugManagerCookie_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMachineDebugManagerCookie(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddApplication(pda: CPointer<*>?, dwDebugAppCookie: UInt, pdwAppCookie: CPointer<*>?): Int = checkHresult(abiIMachineDebugManagerCookie_3(ptr, pda, dwDebugAppCookie, pdwAppCookie))
    fun AddApplication(pda: CValuesRef<*>?, dwDebugAppCookie: UInt, pdwAppCookie: CValuesRef<*>?): Int = memScoped { AddApplication(pda?.getPointer(this), dwDebugAppCookie, pdwAppCookie?.getPointer(this)) }
    fun RemoveApplication(dwDebugAppCookie: UInt, dwAppCookie: UInt): Int = checkHresult(abiIMachineDebugManagerCookie_4(ptr, dwDebugAppCookie, dwAppCookie))
    fun EnumApplications(ppeda: CPointer<*>?): Int = checkHresult(abiIMachineDebugManagerCookie_5(ptr, ppeda))
    fun EnumApplications(ppeda: CValuesRef<*>?): Int = memScoped { EnumApplications(ppeda?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IMachineDebugManagerCookieImpl {
    fun AddApplication(pda: COpaquePointer?, dwDebugAppCookie: UInt, pdwAppCookie: COpaquePointer?): Int
    fun RemoveApplication(dwDebugAppCookie: UInt, dwAppCookie: UInt): Int
    fun EnumApplications(ppeda: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2du, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMachineDebugManagerCookieImpl).AddApplication(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMachineDebugManagerCookieImpl).RemoveApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMachineDebugManagerCookieImpl).EnumApplications(a0) } },
            ))
        }
    }
}

private fun abiIMachineDebugManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMachineDebugManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IMachineDebugManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onAddApplication(pda: CPointer<*>?, dwAppCookie: UInt): Int = checkHresult(abiIMachineDebugManagerEvents_3(ptr, pda, dwAppCookie))
    fun onAddApplication(pda: CValuesRef<*>?, dwAppCookie: UInt): Int = memScoped { onAddApplication(pda?.getPointer(this), dwAppCookie) }
    fun onRemoveApplication(pda: CPointer<*>?, dwAppCookie: UInt): Int = checkHresult(abiIMachineDebugManagerEvents_4(ptr, pda, dwAppCookie))
    fun onRemoveApplication(pda: CValuesRef<*>?, dwAppCookie: UInt): Int = memScoped { onRemoveApplication(pda?.getPointer(this), dwAppCookie) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IMachineDebugManagerEventsImpl {
    fun onAddApplication(pda: COpaquePointer?, dwAppCookie: UInt): Int
    fun onRemoveApplication(pda: COpaquePointer?, dwAppCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMachineDebugManagerEventsImpl).onAddApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMachineDebugManagerEventsImpl).onRemoveApplication(a0, a1) } },
            ))
        }
    }
}

private fun abiIProcessDebugManager32_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDebugManager32_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDebugManager32_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProcessDebugManager32_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIProcessDebugManager32_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IProcessDebugManager32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateApplication(ppda: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager32_3(ptr, ppda))
    fun CreateApplication(ppda: CValuesRef<*>?): Int = memScoped { CreateApplication(ppda?.getPointer(this)) }
    fun GetDefaultApplication(ppda: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager32_4(ptr, ppda))
    fun GetDefaultApplication(ppda: CValuesRef<*>?): Int = memScoped { GetDefaultApplication(ppda?.getPointer(this)) }
    fun AddApplication(pda: CPointer<*>?, pdwAppCookie: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager32_5(ptr, pda, pdwAppCookie))
    fun AddApplication(pda: CValuesRef<*>?, pdwAppCookie: CValuesRef<*>?): Int = memScoped { AddApplication(pda?.getPointer(this), pdwAppCookie?.getPointer(this)) }
    fun RemoveApplication(dwAppCookie: UInt): Int = checkHresult(abiIProcessDebugManager32_6(ptr, dwAppCookie))
    fun CreateDebugDocumentHelper(punkOuter: CPointer<*>?, pddh: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager32_7(ptr, punkOuter, pddh))
    fun CreateDebugDocumentHelper(punkOuter: CValuesRef<*>?, pddh: CValuesRef<*>?): Int = memScoped { CreateDebugDocumentHelper(punkOuter?.getPointer(this), pddh?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IProcessDebugManager32Impl {
    fun CreateApplication(ppda: COpaquePointer?): Int
    fun GetDefaultApplication(ppda: COpaquePointer?): Int
    fun AddApplication(pda: COpaquePointer?, pdwAppCookie: COpaquePointer?): Int
    fun RemoveApplication(dwAppCookie: UInt): Int
    fun CreateDebugDocumentHelper(punkOuter: COpaquePointer?, pddh: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c2fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c2fu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager32Impl).CreateApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager32Impl).GetDefaultApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager32Impl).AddApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IProcessDebugManager32Impl).RemoveApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager32Impl).CreateDebugDocumentHelper(a0, a1) } },
            ))
        }
    }
}

private fun abiIProcessDebugManager64_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDebugManager64_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessDebugManager64_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProcessDebugManager64_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIProcessDebugManager64_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IProcessDebugManager64(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateApplication(ppda: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager64_3(ptr, ppda))
    fun CreateApplication(ppda: CValuesRef<*>?): Int = memScoped { CreateApplication(ppda?.getPointer(this)) }
    fun GetDefaultApplication(ppda: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager64_4(ptr, ppda))
    fun GetDefaultApplication(ppda: CValuesRef<*>?): Int = memScoped { GetDefaultApplication(ppda?.getPointer(this)) }
    fun AddApplication(pda: CPointer<*>?, pdwAppCookie: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager64_5(ptr, pda, pdwAppCookie))
    fun AddApplication(pda: CValuesRef<*>?, pdwAppCookie: CValuesRef<*>?): Int = memScoped { AddApplication(pda?.getPointer(this), pdwAppCookie?.getPointer(this)) }
    fun RemoveApplication(dwAppCookie: UInt): Int = checkHresult(abiIProcessDebugManager64_6(ptr, dwAppCookie))
    fun CreateDebugDocumentHelper(punkOuter: CPointer<*>?, pddh: CPointer<*>?): Int = checkHresult(abiIProcessDebugManager64_7(ptr, punkOuter, pddh))
    fun CreateDebugDocumentHelper(punkOuter: CValuesRef<*>?, pddh: CValuesRef<*>?): Int = memScoped { CreateDebugDocumentHelper(punkOuter?.getPointer(this), pddh?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56b9fc1cu, 0x63a9u, 0x4cc1u, 0xac21087d69a17fabuL)
    }
}

interface IProcessDebugManager64Impl {
    fun CreateApplication(ppda: COpaquePointer?): Int
    fun GetDefaultApplication(ppda: COpaquePointer?): Int
    fun AddApplication(pda: COpaquePointer?, pdwAppCookie: COpaquePointer?): Int
    fun RemoveApplication(dwAppCookie: UInt): Int
    fun CreateDebugDocumentHelper(punkOuter: COpaquePointer?, pddh: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56b9fc1cu, 0x63a9u, 0x4cc1u, 0xac21087d69a17fabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56b9fc1cu, 0x63a9u, 0x4cc1u, 0xac21087d69a17fabuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager64Impl).CreateApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager64Impl).GetDefaultApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager64Impl).AddApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IProcessDebugManager64Impl).RemoveApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProcessDebugManager64Impl).CreateDebugDocumentHelper(a0, a1) } },
            ))
        }
    }
}

private fun abiIProvideExpressionContexts_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProvideExpressionContexts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumExpressionContexts(ppedec: CPointer<*>?): Int = checkHresult(abiIProvideExpressionContexts_3(ptr, ppedec))
    fun EnumExpressionContexts(ppedec: CValuesRef<*>?): Int = memScoped { EnumExpressionContexts(ppedec?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c41u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IProvideExpressionContextsImpl {
    fun EnumExpressionContexts(ppedec: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c41u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c41u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideExpressionContextsImpl).EnumExpressionContexts(a0) } },
            ))
        }
    }
}

private fun abiIRemoteDebugApplication_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIRemoteDebugApplication_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDebugApplication_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDebugApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIRemoteDebugApplication_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDebugApplication_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRemoteDebugApplication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResumeFromBreakPoint(prptFocus: CPointer<*>?, bra: Int, era: Int): Int = checkHresult(abiIRemoteDebugApplication_3(ptr, prptFocus, bra, era))
    fun ResumeFromBreakPoint(prptFocus: CValuesRef<*>?, bra: Int, era: Int): Int = memScoped { ResumeFromBreakPoint(prptFocus?.getPointer(this), bra, era) }
    fun CauseBreak(): Int = checkHresult(abiIRemoteDebugApplication_4(ptr))
    fun ConnectDebugger(pad: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_5(ptr, pad))
    fun ConnectDebugger(pad: CValuesRef<*>?): Int = memScoped { ConnectDebugger(pad?.getPointer(this)) }
    fun DisconnectDebugger(): Int = checkHresult(abiIRemoteDebugApplication_6(ptr))
    fun GetDebugger(pad: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_7(ptr, pad))
    fun GetDebugger(pad: CValuesRef<*>?): Int = memScoped { GetDebugger(pad?.getPointer(this)) }
    fun CreateInstanceAtApplication(rclsid: CPointer<*>?, pUnkOuter: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_8(ptr, rclsid, pUnkOuter, dwClsContext, riid, ppvObject))
    fun CreateInstanceAtApplication(rclsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateInstanceAtApplication(rclsid?.getPointer(this), pUnkOuter?.getPointer(this), dwClsContext, riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun QueryAlive(): Int = checkHresult(abiIRemoteDebugApplication_9(ptr))
    fun EnumThreads(pperdat: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_10(ptr, pperdat))
    fun EnumThreads(pperdat: CValuesRef<*>?): Int = memScoped { EnumThreads(pperdat?.getPointer(this)) }
    fun GetName(pbstrName: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_11(ptr, pbstrName))
    fun GetName(pbstrName: CValuesRef<*>?): Int = memScoped { GetName(pbstrName?.getPointer(this)) }
    fun GetRootNode(ppdanRoot: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_12(ptr, ppdanRoot))
    fun GetRootNode(ppdanRoot: CValuesRef<*>?): Int = memScoped { GetRootNode(ppdanRoot?.getPointer(this)) }
    fun EnumGlobalExpressionContexts(ppedec: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication_13(ptr, ppedec))
    fun EnumGlobalExpressionContexts(ppedec: CValuesRef<*>?): Int = memScoped { EnumGlobalExpressionContexts(ppedec?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c30u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IRemoteDebugApplicationImpl {
    fun ResumeFromBreakPoint(prptFocus: COpaquePointer?, bra: Int, era: Int): Int
    fun CauseBreak(): Int
    fun ConnectDebugger(pad: COpaquePointer?): Int
    fun DisconnectDebugger(): Int
    fun GetDebugger(pad: COpaquePointer?): Int
    fun CreateInstanceAtApplication(rclsid: COpaquePointer?, pUnkOuter: COpaquePointer?, dwClsContext: UInt, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun QueryAlive(): Int
    fun EnumThreads(pperdat: COpaquePointer?): Int
    fun GetName(pbstrName: COpaquePointer?): Int
    fun GetRootNode(ppdanRoot: COpaquePointer?): Int
    fun EnumGlobalExpressionContexts(ppedec: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c30u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c30u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IRemoteDebugApplicationImpl).ResumeFromBreakPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).CauseBreak() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).ConnectDebugger(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).DisconnectDebugger() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).GetDebugger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).CreateInstanceAtApplication(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).QueryAlive() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).EnumThreads(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).GetRootNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationImpl).EnumGlobalExpressionContexts(a0) } },
            ))
        }
    }
}

private fun abiIRemoteDebugApplication110_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRemoteDebugApplication110_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplication110_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRemoteDebugApplication110(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDebuggerOptions(mask: Int, value0: Int): Int = checkHresult(abiIRemoteDebugApplication110_3(ptr, mask, value0))
    fun GetCurrentDebuggerOptions(pCurrentOptions: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication110_4(ptr, pCurrentOptions))
    fun GetCurrentDebuggerOptions(pCurrentOptions: CValuesRef<*>?): Int = memScoped { GetCurrentDebuggerOptions(pCurrentOptions?.getPointer(this)) }
    fun GetMainThread(ppThread: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplication110_5(ptr, ppThread))
    fun GetMainThread(ppThread: CValuesRef<*>?): Int = memScoped { GetMainThread(ppThread?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5fe005bu, 0x2836u, 0x485eu, 0xb1f989d91aa24fd4uL)
    }
}

interface IRemoteDebugApplication110Impl {
    fun SetDebuggerOptions(mask: Int, value0: Int): Int
    fun GetCurrentDebuggerOptions(pCurrentOptions: COpaquePointer?): Int
    fun GetMainThread(ppThread: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5fe005bu, 0x2836u, 0x485eu, 0xb1f989d91aa24fd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5fe005bu, 0x2836u, 0x485eu, 0xb1f989d91aa24fd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRemoteDebugApplication110Impl).SetDebuggerOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplication110Impl).GetCurrentDebuggerOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplication110Impl).GetMainThread(a0) } },
            ))
        }
    }
}

private fun abiIRemoteDebugApplicationEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDebugApplicationEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDebugApplicationEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationEvents_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IRemoteDebugApplicationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectDebugger(pad: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_3(ptr, pad))
    fun OnConnectDebugger(pad: CValuesRef<*>?): Int = memScoped { OnConnectDebugger(pad?.getPointer(this)) }
    fun OnDisconnectDebugger(): Int = checkHresult(abiIRemoteDebugApplicationEvents_4(ptr))
    fun OnSetName(pstrName: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_5(ptr, pstrName))
    fun OnSetName(pstrName: CValuesRef<*>?): Int = memScoped { OnSetName(pstrName?.getPointer(this)) }
    fun OnDebugOutput(pstr: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_6(ptr, pstr))
    fun OnDebugOutput(pstr: CValuesRef<*>?): Int = memScoped { OnDebugOutput(pstr?.getPointer(this)) }
    fun OnClose(): Int = checkHresult(abiIRemoteDebugApplicationEvents_7(ptr))
    fun OnEnterBreakPoint(prdat: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_8(ptr, prdat))
    fun OnEnterBreakPoint(prdat: CValuesRef<*>?): Int = memScoped { OnEnterBreakPoint(prdat?.getPointer(this)) }
    fun OnLeaveBreakPoint(prdat: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_9(ptr, prdat))
    fun OnLeaveBreakPoint(prdat: CValuesRef<*>?): Int = memScoped { OnLeaveBreakPoint(prdat?.getPointer(this)) }
    fun OnCreateThread(prdat: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_10(ptr, prdat))
    fun OnCreateThread(prdat: CValuesRef<*>?): Int = memScoped { OnCreateThread(prdat?.getPointer(this)) }
    fun OnDestroyThread(prdat: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_11(ptr, prdat))
    fun OnDestroyThread(prdat: CValuesRef<*>?): Int = memScoped { OnDestroyThread(prdat?.getPointer(this)) }
    fun OnBreakFlagChange(abf: UInt, prdatSteppingThread: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationEvents_12(ptr, abf, prdatSteppingThread))
    fun OnBreakFlagChange(abf: UInt, prdatSteppingThread: CValuesRef<*>?): Int = memScoped { OnBreakFlagChange(abf, prdatSteppingThread?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c33u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IRemoteDebugApplicationEventsImpl {
    fun OnConnectDebugger(pad: COpaquePointer?): Int
    fun OnDisconnectDebugger(): Int
    fun OnSetName(pstrName: COpaquePointer?): Int
    fun OnDebugOutput(pstr: COpaquePointer?): Int
    fun OnClose(): Int
    fun OnEnterBreakPoint(prdat: COpaquePointer?): Int
    fun OnLeaveBreakPoint(prdat: COpaquePointer?): Int
    fun OnCreateThread(prdat: COpaquePointer?): Int
    fun OnDestroyThread(prdat: COpaquePointer?): Int
    fun OnBreakFlagChange(abf: UInt, prdatSteppingThread: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c33u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c33u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnConnectDebugger(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnDisconnectDebugger() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnDebugOutput(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnClose() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnEnterBreakPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnLeaveBreakPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnCreateThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnDestroyThread(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationEventsImpl).OnBreakFlagChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIRemoteDebugApplicationThread_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteDebugApplicationThread_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteDebugApplicationThread_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDebugApplicationThread_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRemoteDebugApplicationThread(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSystemThreadId(dwThreadId: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_3(ptr, dwThreadId))
    fun GetSystemThreadId(dwThreadId: CValuesRef<*>?): Int = memScoped { GetSystemThreadId(dwThreadId?.getPointer(this)) }
    fun GetApplication(pprda: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_4(ptr, pprda))
    fun GetApplication(pprda: CValuesRef<*>?): Int = memScoped { GetApplication(pprda?.getPointer(this)) }
    fun EnumStackFrames(ppedsf: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_5(ptr, ppedsf))
    fun EnumStackFrames(ppedsf: CValuesRef<*>?): Int = memScoped { EnumStackFrames(ppedsf?.getPointer(this)) }
    fun GetDescription(pbstrDescription: CPointer<*>?, pbstrState: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_6(ptr, pbstrDescription, pbstrState))
    fun GetDescription(pbstrDescription: CValuesRef<*>?, pbstrState: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDescription?.getPointer(this), pbstrState?.getPointer(this)) }
    fun SetNextStatement(pStackFrame: CPointer<*>?, pCodeContext: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_7(ptr, pStackFrame, pCodeContext))
    fun SetNextStatement(pStackFrame: CValuesRef<*>?, pCodeContext: CValuesRef<*>?): Int = memScoped { SetNextStatement(pStackFrame?.getPointer(this), pCodeContext?.getPointer(this)) }
    fun GetState(pState: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_8(ptr, pState))
    fun GetState(pState: CValuesRef<*>?): Int = memScoped { GetState(pState?.getPointer(this)) }
    fun Suspend(pdwCount: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_9(ptr, pdwCount))
    fun Suspend(pdwCount: CValuesRef<*>?): Int = memScoped { Suspend(pdwCount?.getPointer(this)) }
    fun Resume(pdwCount: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_10(ptr, pdwCount))
    fun Resume(pdwCount: CValuesRef<*>?): Int = memScoped { Resume(pdwCount?.getPointer(this)) }
    fun GetSuspendCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIRemoteDebugApplicationThread_11(ptr, pdwCount))
    fun GetSuspendCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetSuspendCount(pdwCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c37u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IRemoteDebugApplicationThreadImpl {
    fun GetSystemThreadId(dwThreadId: COpaquePointer?): Int
    fun GetApplication(pprda: COpaquePointer?): Int
    fun EnumStackFrames(ppedsf: COpaquePointer?): Int
    fun GetDescription(pbstrDescription: COpaquePointer?, pbstrState: COpaquePointer?): Int
    fun SetNextStatement(pStackFrame: COpaquePointer?, pCodeContext: COpaquePointer?): Int
    fun GetState(pState: COpaquePointer?): Int
    fun Suspend(pdwCount: COpaquePointer?): Int
    fun Resume(pdwCount: COpaquePointer?): Int
    fun GetSuspendCount(pdwCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c37u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c37u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).GetSystemThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).EnumStackFrames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).SetNextStatement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).Suspend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).Resume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDebugApplicationThreadImpl).GetSuspendCount(a0) } },
            ))
        }
    }
}

private fun abiIRemoteDebugCriticalErrorEvent110_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IRemoteDebugCriticalErrorEvent110(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetErrorInfo(pbstrSource: CPointer<*>?, pMessageId: CPointer<*>?, pbstrMessage: CPointer<*>?, ppLocation: CPointer<*>?): Int = checkHresult(abiIRemoteDebugCriticalErrorEvent110_3(ptr, pbstrSource, pMessageId, pbstrMessage, ppLocation))
    fun GetErrorInfo(pbstrSource: CValuesRef<*>?, pMessageId: CValuesRef<*>?, pbstrMessage: CValuesRef<*>?, ppLocation: CValuesRef<*>?): Int = memScoped { GetErrorInfo(pbstrSource?.getPointer(this), pMessageId?.getPointer(this), pbstrMessage?.getPointer(this), ppLocation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f69c611u, 0x6b14u, 0x47e8u, 0x92604bb7c52f504buL)
    }
}

interface IRemoteDebugCriticalErrorEvent110Impl {
    fun GetErrorInfo(pbstrSource: COpaquePointer?, pMessageId: COpaquePointer?, pbstrMessage: COpaquePointer?, ppLocation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f69c611u, 0x6b14u, 0x47e8u, 0x92604bb7c52f504buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f69c611u, 0x6b14u, 0x47e8u, 0x92604bb7c52f504buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRemoteDebugCriticalErrorEvent110Impl).GetErrorInfo(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRemoteDebugInfoEvent110_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IRemoteDebugInfoEvent110(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEventInfo(pMessageType: CPointer<*>?, pbstrMessage: CPointer<*>?, pbstrUrl: CPointer<*>?, ppLocation: CPointer<*>?): Int = checkHresult(abiIRemoteDebugInfoEvent110_3(ptr, pMessageType, pbstrMessage, pbstrUrl, ppLocation))
    fun GetEventInfo(pMessageType: CValuesRef<*>?, pbstrMessage: CValuesRef<*>?, pbstrUrl: CValuesRef<*>?, ppLocation: CValuesRef<*>?): Int = memScoped { GetEventInfo(pMessageType?.getPointer(this), pbstrMessage?.getPointer(this), pbstrUrl?.getPointer(this), ppLocation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ff56bb6u, 0xeb89u, 0x4c0fu, 0x8823cc2a4c0b7f26uL)
    }
}

interface IRemoteDebugInfoEvent110Impl {
    fun GetEventInfo(pMessageType: COpaquePointer?, pbstrMessage: COpaquePointer?, pbstrUrl: COpaquePointer?, ppLocation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ff56bb6u, 0xeb89u, 0x4c0fu, 0x8823cc2a4c0b7f26uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ff56bb6u, 0xeb89u, 0x4c0fu, 0x8823cc2a4c0b7f26uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRemoteDebugInfoEvent110Impl).GetEventInfo(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIScriptEntry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptEntry_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIScriptEntry_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIScriptEntry_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IScriptEntry(ptr: COpaquePointer) : IScriptNode(ptr) {
    fun GetText(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptEntry_13(ptr, pbstr))
    fun GetText(pbstr: CValuesRef<*>?): Int = memScoped { GetText(pbstr?.getPointer(this)) }
    fun SetText(psz: CPointer<*>?): Int = checkHresult(abiIScriptEntry_14(ptr, psz))
    fun SetText(psz: CValuesRef<*>?): Int = memScoped { SetText(psz?.getPointer(this)) }
    fun GetBody(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptEntry_15(ptr, pbstr))
    fun GetBody(pbstr: CValuesRef<*>?): Int = memScoped { GetBody(pbstr?.getPointer(this)) }
    fun SetBody(psz: CPointer<*>?): Int = checkHresult(abiIScriptEntry_16(ptr, psz))
    fun SetBody(psz: CValuesRef<*>?): Int = memScoped { SetBody(psz?.getPointer(this)) }
    fun GetName(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptEntry_17(ptr, pbstr))
    fun GetName(pbstr: CValuesRef<*>?): Int = memScoped { GetName(pbstr?.getPointer(this)) }
    fun SetName(psz: CPointer<*>?): Int = checkHresult(abiIScriptEntry_18(ptr, psz))
    fun SetName(psz: CValuesRef<*>?): Int = memScoped { SetName(psz?.getPointer(this)) }
    fun GetItemName(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptEntry_19(ptr, pbstr))
    fun GetItemName(pbstr: CValuesRef<*>?): Int = memScoped { GetItemName(pbstr?.getPointer(this)) }
    fun SetItemName(psz: CPointer<*>?): Int = checkHresult(abiIScriptEntry_20(ptr, psz))
    fun SetItemName(psz: CValuesRef<*>?): Int = memScoped { SetItemName(psz?.getPointer(this)) }
    fun GetSignature(ppti: CPointer<*>?, piMethod: CPointer<*>?): Int = checkHresult(abiIScriptEntry_21(ptr, ppti, piMethod))
    fun GetSignature(ppti: CValuesRef<*>?, piMethod: CValuesRef<*>?): Int = memScoped { GetSignature(ppti?.getPointer(this), piMethod?.getPointer(this)) }
    fun SetSignature(pti: CPointer<*>?, iMethod: UInt): Int = checkHresult(abiIScriptEntry_22(ptr, pti, iMethod))
    fun SetSignature(pti: CValuesRef<*>?, iMethod: UInt): Int = memScoped { SetSignature(pti?.getPointer(this), iMethod) }
    fun GetRange(pichMin: CPointer<*>?, pcch: CPointer<*>?): Int = checkHresult(abiIScriptEntry_23(ptr, pichMin, pcch))
    fun GetRange(pichMin: CValuesRef<*>?, pcch: CValuesRef<*>?): Int = memScoped { GetRange(pichMin?.getPointer(this), pcch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a95u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)
    }
}

interface IScriptEntryImpl : IScriptNodeImpl {
    fun GetText(pbstr: COpaquePointer?): Int
    fun SetText(psz: COpaquePointer?): Int
    fun GetBody(pbstr: COpaquePointer?): Int
    fun SetBody(psz: COpaquePointer?): Int
    fun GetName(pbstr: COpaquePointer?): Int
    fun SetName(psz: COpaquePointer?): Int
    fun GetItemName(pbstr: COpaquePointer?): Int
    fun SetItemName(psz: COpaquePointer?): Int
    fun GetSignature(ppti: COpaquePointer?, piMethod: COpaquePointer?): Int
    fun SetSignature(pti: COpaquePointer?, iMethod: UInt): Int
    fun GetRange(pichMin: COpaquePointer?, pcch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a95u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaee2a95u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL), guidOf(0xaee2a94u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).Alive() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetIndexInParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetNumberOfChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).CreateChildEntry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).CreateChildHandler(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).SetBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).SetItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IScriptEntryImpl).SetSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScriptEntryImpl).GetRange(a0, a1) } },
            ))
        }
    }
}

private fun abiIScriptInvocationContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptInvocationContext_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptInvocationContext_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IScriptInvocationContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContextType(pInvocationContextType: CPointer<*>?): Int = checkHresult(abiIScriptInvocationContext_3(ptr, pInvocationContextType))
    fun GetContextType(pInvocationContextType: CValuesRef<*>?): Int = memScoped { GetContextType(pInvocationContextType?.getPointer(this)) }
    fun GetContextDescription(pDescription: CPointer<*>?): Int = checkHresult(abiIScriptInvocationContext_4(ptr, pDescription))
    fun GetContextDescription(pDescription: CValuesRef<*>?): Int = memScoped { GetContextDescription(pDescription?.getPointer(this)) }
    fun GetContextObject(ppContextObject: CPointer<*>?): Int = checkHresult(abiIScriptInvocationContext_5(ptr, ppContextObject))
    fun GetContextObject(ppContextObject: CValuesRef<*>?): Int = memScoped { GetContextObject(ppContextObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d7741b7u, 0xaf7eu, 0x4a2au, 0x85e5c77f4d0659fbuL)
    }
}

interface IScriptInvocationContextImpl {
    fun GetContextType(pInvocationContextType: COpaquePointer?): Int
    fun GetContextDescription(pDescription: COpaquePointer?): Int
    fun GetContextObject(ppContextObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d7741b7u, 0xaf7eu, 0x4a2au, 0x85e5c77f4d0659fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d7741b7u, 0xaf7eu, 0x4a2au, 0x85e5c77f4d0659fbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptInvocationContextImpl).GetContextType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptInvocationContextImpl).GetContextDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptInvocationContextImpl).GetContextObject(a0) } },
            ))
        }
    }
}

private fun abiIScriptNode_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScriptNode_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScriptNode_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptNode_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIScriptNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptNode_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIScriptNode_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: UInt, a9: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt(), a8.toInt(), address(a9))

open class IScriptNode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Alive(): Int = checkHresult(abiIScriptNode_3(ptr))
    fun Delete(): Int = checkHresult(abiIScriptNode_4(ptr))
    fun GetParent(ppsnParent: CPointer<*>?): Int = checkHresult(abiIScriptNode_5(ptr, ppsnParent))
    fun GetParent(ppsnParent: CValuesRef<*>?): Int = memScoped { GetParent(ppsnParent?.getPointer(this)) }
    fun GetIndexInParent(pisn: CPointer<*>?): Int = checkHresult(abiIScriptNode_6(ptr, pisn))
    fun GetIndexInParent(pisn: CValuesRef<*>?): Int = memScoped { GetIndexInParent(pisn?.getPointer(this)) }
    fun GetCookie(pdwCookie: CPointer<*>?): Int = checkHresult(abiIScriptNode_7(ptr, pdwCookie))
    fun GetCookie(pdwCookie: CValuesRef<*>?): Int = memScoped { GetCookie(pdwCookie?.getPointer(this)) }
    fun GetNumberOfChildren(pcsn: CPointer<*>?): Int = checkHresult(abiIScriptNode_8(ptr, pcsn))
    fun GetNumberOfChildren(pcsn: CValuesRef<*>?): Int = memScoped { GetNumberOfChildren(pcsn?.getPointer(this)) }
    fun GetChild(isn: UInt, ppsn: CPointer<*>?): Int = checkHresult(abiIScriptNode_9(ptr, isn, ppsn))
    fun GetChild(isn: UInt, ppsn: CValuesRef<*>?): Int = memScoped { GetChild(isn, ppsn?.getPointer(this)) }
    fun GetLanguage(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptNode_10(ptr, pbstr))
    fun GetLanguage(pbstr: CValuesRef<*>?): Int = memScoped { GetLanguage(pbstr?.getPointer(this)) }
    fun CreateChildEntry(isn: UInt, dwCookie: UInt, pszDelimiter: CPointer<*>?, ppse: CPointer<*>?): Int = checkHresult(abiIScriptNode_11(ptr, isn, dwCookie, pszDelimiter, ppse))
    fun CreateChildEntry(isn: UInt, dwCookie: UInt, pszDelimiter: CValuesRef<*>?, ppse: CValuesRef<*>?): Int = memScoped { CreateChildEntry(isn, dwCookie, pszDelimiter?.getPointer(this), ppse?.getPointer(this)) }
    fun CreateChildHandler(pszDefaultName: CPointer<*>?, prgpszNames: CPointer<*>?, cpszNames: UInt, pszEvent: CPointer<*>?, pszDelimiter: CPointer<*>?, ptiSignature: CPointer<*>?, iMethodSignature: UInt, isn: UInt, dwCookie: UInt, ppse: CPointer<*>?): Int = checkHresult(abiIScriptNode_12(ptr, pszDefaultName, prgpszNames, cpszNames, pszEvent, pszDelimiter, ptiSignature, iMethodSignature, isn, dwCookie, ppse))
    fun CreateChildHandler(pszDefaultName: CValuesRef<*>?, prgpszNames: CValuesRef<*>?, cpszNames: UInt, pszEvent: CValuesRef<*>?, pszDelimiter: CValuesRef<*>?, ptiSignature: CValuesRef<*>?, iMethodSignature: UInt, isn: UInt, dwCookie: UInt, ppse: CValuesRef<*>?): Int = memScoped { CreateChildHandler(pszDefaultName?.getPointer(this), prgpszNames?.getPointer(this), cpszNames, pszEvent?.getPointer(this), pszDelimiter?.getPointer(this), ptiSignature?.getPointer(this), iMethodSignature, isn, dwCookie, ppse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a94u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)
    }
}

interface IScriptNodeImpl {
    fun Alive(): Int
    fun Delete(): Int
    fun GetParent(ppsnParent: COpaquePointer?): Int
    fun GetIndexInParent(pisn: COpaquePointer?): Int
    fun GetCookie(pdwCookie: COpaquePointer?): Int
    fun GetNumberOfChildren(pcsn: COpaquePointer?): Int
    fun GetChild(isn: UInt, ppsn: COpaquePointer?): Int
    fun GetLanguage(pbstr: COpaquePointer?): Int
    fun CreateChildEntry(isn: UInt, dwCookie: UInt, pszDelimiter: COpaquePointer?, ppse: COpaquePointer?): Int
    fun CreateChildHandler(pszDefaultName: COpaquePointer?, prgpszNames: COpaquePointer?, cpszNames: UInt, pszEvent: COpaquePointer?, pszDelimiter: COpaquePointer?, ptiSignature: COpaquePointer?, iMethodSignature: UInt, isn: UInt, dwCookie: UInt, ppse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a94u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaee2a94u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).Alive() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetIndexInParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetNumberOfChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).CreateChildEntry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IScriptNodeImpl).CreateChildHandler(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIScriptScriptlet_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptScriptlet_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptScriptlet_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptScriptlet_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptScriptlet_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScriptScriptlet_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IScriptScriptlet(ptr: COpaquePointer) : IScriptEntry(ptr) {
    fun GetSubItemName(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_24(ptr, pbstr))
    fun GetSubItemName(pbstr: CValuesRef<*>?): Int = memScoped { GetSubItemName(pbstr?.getPointer(this)) }
    fun SetSubItemName(psz: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_25(ptr, psz))
    fun SetSubItemName(psz: CValuesRef<*>?): Int = memScoped { SetSubItemName(psz?.getPointer(this)) }
    fun GetEventName(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_26(ptr, pbstr))
    fun GetEventName(pbstr: CValuesRef<*>?): Int = memScoped { GetEventName(pbstr?.getPointer(this)) }
    fun SetEventName(psz: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_27(ptr, psz))
    fun SetEventName(psz: CValuesRef<*>?): Int = memScoped { SetEventName(psz?.getPointer(this)) }
    fun GetSimpleEventName(pbstr: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_28(ptr, pbstr))
    fun GetSimpleEventName(pbstr: CValuesRef<*>?): Int = memScoped { GetSimpleEventName(pbstr?.getPointer(this)) }
    fun SetSimpleEventName(psz: CPointer<*>?): Int = checkHresult(abiIScriptScriptlet_29(ptr, psz))
    fun SetSimpleEventName(psz: CValuesRef<*>?): Int = memScoped { SetSimpleEventName(psz?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a96u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)
    }
}

interface IScriptScriptletImpl : IScriptEntryImpl {
    fun GetSubItemName(pbstr: COpaquePointer?): Int
    fun SetSubItemName(psz: COpaquePointer?): Int
    fun GetEventName(pbstr: COpaquePointer?): Int
    fun SetEventName(psz: COpaquePointer?): Int
    fun GetSimpleEventName(pbstr: COpaquePointer?): Int
    fun SetSimpleEventName(psz: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaee2a96u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaee2a96u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL), guidOf(0xaee2a95u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL), guidOf(0xaee2a94u, 0xbcbbu, 0x11d0u, 0x8c7200c04fc2b085uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).Alive() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetIndexInParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetNumberOfChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).CreateChildEntry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).CreateChildHandler(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IScriptScriptletImpl).SetSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetSubItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetSubItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetEventName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetEventName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).GetSimpleEventName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScriptScriptletImpl).SetSimpleEventName(a0) } },
            ))
        }
    }
}

private fun abiISimpleConnectionPoint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleConnectionPoint_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiISimpleConnectionPoint_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISimpleConnectionPoint_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISimpleConnectionPoint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEventCount(pulCount: CPointer<*>?): Int = checkHresult(abiISimpleConnectionPoint_3(ptr, pulCount))
    fun GetEventCount(pulCount: CValuesRef<*>?): Int = memScoped { GetEventCount(pulCount?.getPointer(this)) }
    fun DescribeEvents(iEvent: UInt, cEvents: UInt, prgid: CPointer<*>?, prgbstr: CPointer<*>?, pcEventsFetched: CPointer<*>?): Int = checkHresult(abiISimpleConnectionPoint_4(ptr, iEvent, cEvents, prgid, prgbstr, pcEventsFetched))
    fun DescribeEvents(iEvent: UInt, cEvents: UInt, prgid: CValuesRef<*>?, prgbstr: CValuesRef<*>?, pcEventsFetched: CValuesRef<*>?): Int = memScoped { DescribeEvents(iEvent, cEvents, prgid?.getPointer(this), prgbstr?.getPointer(this), pcEventsFetched?.getPointer(this)) }
    fun Advise(pdisp: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiISimpleConnectionPoint_5(ptr, pdisp, pdwCookie))
    fun Advise(pdisp: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { Advise(pdisp?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun Unadvise(dwCookie: UInt): Int = checkHresult(abiISimpleConnectionPoint_6(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface ISimpleConnectionPointImpl {
    fun GetEventCount(pulCount: COpaquePointer?): Int
    fun DescribeEvents(iEvent: UInt, cEvents: UInt, prgid: COpaquePointer?, prgbstr: COpaquePointer?, pcEventsFetched: COpaquePointer?): Int
    fun Advise(pdisp: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun Unadvise(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c3eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c3eu, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimpleConnectionPointImpl).GetEventCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISimpleConnectionPointImpl).DescribeEvents(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISimpleConnectionPointImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISimpleConnectionPointImpl).Unadvise(a0) } },
            ))
        }
    }
}

private fun abiITridentEventSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ITridentEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FireEvent(pstrEvent: CPointer<*>?, pdp: CPointer<*>?, pvarRes: CPointer<*>?, pei: CPointer<*>?): Int = checkHresult(abiITridentEventSink_3(ptr, pstrEvent, pdp, pvarRes, pei))
    fun FireEvent(pstrEvent: CValuesRef<*>?, pdp: CValuesRef<*>?, pvarRes: CValuesRef<*>?, pei: CValuesRef<*>?): Int = memScoped { FireEvent(pstrEvent?.getPointer(this), pdp?.getPointer(this), pvarRes?.getPointer(this), pei?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc9ca50u, 0x6efu, 0x11d2u, 0x8415006008c3fbfcuL)
    }
}

interface ITridentEventSinkImpl {
    fun FireEvent(pstrEvent: COpaquePointer?, pdp: COpaquePointer?, pvarRes: COpaquePointer?, pei: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc9ca50u, 0x6efu, 0x11d2u, 0x8415006008c3fbfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dc9ca50u, 0x6efu, 0x11d2u, 0x8415006008c3fbfcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITridentEventSinkImpl).FireEvent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWebAppDiagnosticsObjectInitialization_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class IWebAppDiagnosticsObjectInitialization(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(hPassedHandle: ULong, pDebugApplication: CPointer<*>?): Int = checkHresult(abiIWebAppDiagnosticsObjectInitialization_3(ptr, hPassedHandle, pDebugApplication))
    fun Initialize(hPassedHandle: ULong, pDebugApplication: CValuesRef<*>?): Int = memScoped { Initialize(hPassedHandle, pDebugApplication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ff3a42u, 0xa5f5u, 0x432bu, 0xb6258e8e16f57e15uL)
    }
}

interface IWebAppDiagnosticsObjectInitializationImpl {
    fun Initialize(hPassedHandle: ULong, pDebugApplication: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ff3a42u, 0xa5f5u, 0x432bu, 0xb6258e8e16f57e15uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16ff3a42u, 0xa5f5u, 0x432bu, 0xb6258e8e16f57e15uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IWebAppDiagnosticsObjectInitializationImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIWebAppDiagnosticsSetup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAppDiagnosticsSetup_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toLong())

open class IWebAppDiagnosticsSetup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DiagnosticsSupported(pRetVal: CPointer<*>?): Int = checkHresult(abiIWebAppDiagnosticsSetup_3(ptr, pRetVal))
    fun DiagnosticsSupported(pRetVal: CValuesRef<*>?): Int = memScoped { DiagnosticsSupported(pRetVal?.getPointer(this)) }
    fun CreateObjectWithSiteAtWebApp(rclsid: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, hPassToObject: ULong): Int = checkHresult(abiIWebAppDiagnosticsSetup_4(ptr, rclsid, dwClsContext, riid, hPassToObject))
    fun CreateObjectWithSiteAtWebApp(rclsid: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, hPassToObject: ULong): Int = memScoped { CreateObjectWithSiteAtWebApp(rclsid?.getPointer(this), dwClsContext, riid?.getPointer(this), hPassToObject) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x379bfbe1u, 0xc6c9u, 0x432au, 0x93e16d17656c538cuL)
    }
}

interface IWebAppDiagnosticsSetupImpl {
    fun DiagnosticsSupported(pRetVal: COpaquePointer?): Int
    fun CreateObjectWithSiteAtWebApp(rclsid: COpaquePointer?, dwClsContext: UInt, riid: COpaquePointer?, hPassToObject: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x379bfbe1u, 0xc6c9u, 0x432au, 0x93e16d17656c538cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x379bfbe1u, 0xc6c9u, 0x432au, 0x93e16d17656c538cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebAppDiagnosticsSetupImpl).DiagnosticsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: ULong -> implemented(self) { (it as IWebAppDiagnosticsSetupImpl).CreateObjectWithSiteAtWebApp(a0, a1, a2, a3) } },
            ))
        }
    }
}

class JS_NATIVE_FRAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InstructionOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ReturnOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var FrameOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var StackOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias JS_PROPERTY_ATTRIBUTES = Int

const val JS_PROPERTY_ATTRIBUTE_NONE: Int = 0

const val JS_PROPERTY_HAS_CHILDREN: Int = 1

const val JS_PROPERTY_FAKE: Int = 2

const val JS_PROPERTY_METHOD: Int = 4

const val JS_PROPERTY_READONLY: Int = 8

const val JS_PROPERTY_NATIVE_WINRT_POINTER: Int = 16

const val JS_PROPERTY_FRAME_INTRYBLOCK: Int = 32

const val JS_PROPERTY_FRAME_INCATCHBLOCK: Int = 64

const val JS_PROPERTY_FRAME_INFINALLYBLOCK: Int = 128

typealias JS_PROPERTY_MEMBERS = Int

const val JS_PROPERTY_MEMBERS_ALL: Int = 0

const val JS_PROPERTY_MEMBERS_ARGUMENTS: Int = 1

class JsDebugPropertyInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var attr: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias JsDebugReadMemoryFlags = Int

const val None: Int = 0

const val JsDebugAllowPartialRead: Int = 1

val MachineDebugManager_DEBUG: CValue<GUID> get() = guidOf(0x49769cecu, 0x3a55u, 0x4bb0u, 0xb69788fede77e8eauL)

val MachineDebugManager_RETAIL: CValue<GUID> get() = guidOf(0xc0a3666u, 0x30c9u, 0x11d0u, 0x8f2000805f2cd064uL)

typealias PROFILER_EVENT_MASK = Int

const val PROFILER_EVENT_MASK_TRACE_SCRIPT_FUNCTION_CALL: Int = 1

const val PROFILER_EVENT_MASK_TRACE_NATIVE_FUNCTION_CALL: Int = 2

const val PROFILER_EVENT_MASK_TRACE_DOM_FUNCTION_CALL: Int = 4

const val PROFILER_EVENT_MASK_TRACE_ALL: Int = 3

const val PROFILER_EVENT_MASK_TRACE_ALL_WITH_DOM: Int = 7

typealias PROFILER_HEAP_ENUM_FLAGS = Int

const val PROFILER_HEAP_ENUM_FLAGS_NONE: Int = 0

const val PROFILER_HEAP_ENUM_FLAGS_STORE_RELATIONSHIP_FLAGS: Int = 1

const val PROFILER_HEAP_ENUM_FLAGS_SUBSTRINGS: Int = 2

const val PROFILER_HEAP_ENUM_FLAGS_RELATIONSHIP_SUBSTRINGS: Int = 3

class PROFILER_HEAP_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var objectId: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var externalObjectAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var typeNameId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var unused: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var optionalInfoCount: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

typealias PROFILER_HEAP_OBJECT_FLAGS = Int

const val PROFILER_HEAP_OBJECT_FLAGS_NEW_OBJECT: Int = 1

const val PROFILER_HEAP_OBJECT_FLAGS_IS_ROOT: Int = 2

const val PROFILER_HEAP_OBJECT_FLAGS_SITE_CLOSED: Int = 4

const val PROFILER_HEAP_OBJECT_FLAGS_EXTERNAL: Int = 8

const val PROFILER_HEAP_OBJECT_FLAGS_EXTERNAL_UNKNOWN: Int = 16

const val PROFILER_HEAP_OBJECT_FLAGS_EXTERNAL_DISPATCH: Int = 32

const val PROFILER_HEAP_OBJECT_FLAGS_SIZE_APPROXIMATE: Int = 64

const val PROFILER_HEAP_OBJECT_FLAGS_SIZE_UNAVAILABLE: Int = 128

const val PROFILER_HEAP_OBJECT_FLAGS_NEW_STATE_UNAVAILABLE: Int = 256

const val PROFILER_HEAP_OBJECT_FLAGS_WINRT_INSTANCE: Int = 512

const val PROFILER_HEAP_OBJECT_FLAGS_WINRT_RUNTIMECLASS: Int = 1024

const val PROFILER_HEAP_OBJECT_FLAGS_WINRT_DELEGATE: Int = 2048

const val PROFILER_HEAP_OBJECT_FLAGS_WINRT_NAMESPACE: Int = 4096

class PROFILER_HEAP_OBJECT_OPTIONAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var prototype: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var functionName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var elementAttributesSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var elementTextChildrenSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var scopeList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var internalProperty: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var namePropertyList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var indexPropertyList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var relationshipList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var eventList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var weakMapCollectionList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var mapCollectionList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var setCollectionList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var infoType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PROFILER_HEAP_OBJECT_OPTIONAL_INFO_TYPE = Int

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_PROTOTYPE: Int = 1

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_FUNCTION_NAME: Int = 2

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_SCOPE_LIST: Int = 3

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_INTERNAL_PROPERTY: Int = 4

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_NAME_PROPERTIES: Int = 5

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_INDEX_PROPERTIES: Int = 6

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_ELEMENT_ATTRIBUTES_SIZE: Int = 7

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_ELEMENT_TEXT_CHILDREN_SIZE: Int = 8

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_RELATIONSHIPS: Int = 9

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_WINRTEVENTS: Int = 10

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_WEAKMAP_COLLECTION_LIST: Int = 11

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_MAP_COLLECTION_LIST: Int = 12

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_SET_COLLECTION_LIST: Int = 13

const val PROFILER_HEAP_OBJECT_OPTIONAL_INFO_MAX_VALUE: Int = 13

class PROFILER_HEAP_OBJECT_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var numberValue: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
        var stringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var bstrValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var objectId: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var externalObjectAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var subString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var relationshipId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var relationshipInfo: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS = Int

const val PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS_NONE: Int = 0

const val PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS_IS_GET_ACCESSOR: Int = 65536

const val PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS_IS_SET_ACCESSOR: Int = 131072

const val PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS_LET_VARIABLE: Int = 262144

const val PROFILER_HEAP_OBJECT_RELATIONSHIP_FLAGS_CONST_VARIABLE: Int = 524288

class PROFILER_HEAP_OBJECT_RELATIONSHIP_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val elements: CPointer<PROFILER_HEAP_OBJECT_RELATIONSHIP> get() = arrayMemberAt(8L)
}

class PROFILER_HEAP_OBJECT_SCOPE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val scopes: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class PROFILER_HEAP_SUMMARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var totalHeapSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias PROFILER_HEAP_SUMMARY_VERSION = Int

const val PROFILER_HEAP_SUMMARY_VERSION_1: Int = 1

class PROFILER_PROPERTY_TYPE_SUBSTRING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PROFILER_RELATIONSHIP_INFO = Int

const val PROFILER_PROPERTY_TYPE_NUMBER: Int = 1

const val PROFILER_PROPERTY_TYPE_STRING: Int = 2

const val PROFILER_PROPERTY_TYPE_HEAP_OBJECT: Int = 3

const val PROFILER_PROPERTY_TYPE_EXTERNAL_OBJECT: Int = 4

const val PROFILER_PROPERTY_TYPE_BSTR: Int = 5

const val PROFILER_PROPERTY_TYPE_SUBSTRING: Int = 6

typealias PROFILER_SCRIPT_TYPE = Int

const val PROFILER_SCRIPT_TYPE_USER: Int = 0

const val PROFILER_SCRIPT_TYPE_DYNAMIC: Int = 1

const val PROFILER_SCRIPT_TYPE_NATIVE: Int = 2

const val PROFILER_SCRIPT_TYPE_DOM: Int = 3

val ProcessDebugManager: CValue<GUID> get() = guidOf(0x78a51822u, 0x51f4u, 0x11d0u, 0x8f2000805f2cd064uL)

typealias SCRIPTGCTYPE = Int

const val SCRIPTGCTYPE_NORMAL: Int = 0

const val SCRIPTGCTYPE_EXHAUSTIVE: Int = 1

typealias SCRIPTLANGUAGEVERSION = Int

const val SCRIPTLANGUAGEVERSION_DEFAULT: Int = 0

const val SCRIPTLANGUAGEVERSION_5_7: Int = 1

const val SCRIPTLANGUAGEVERSION_5_8: Int = 2

const val SCRIPTLANGUAGEVERSION_MAX: Int = 255

typealias SCRIPTSTATE = Int

const val SCRIPTSTATE_UNINITIALIZED: Int = 0

const val SCRIPTSTATE_INITIALIZED: Int = 5

const val SCRIPTSTATE_STARTED: Int = 1

const val SCRIPTSTATE_CONNECTED: Int = 2

const val SCRIPTSTATE_DISCONNECTED: Int = 3

const val SCRIPTSTATE_CLOSED: Int = 4

typealias SCRIPTTHREADSTATE = Int

const val SCRIPTTHREADSTATE_NOTINSCRIPT: Int = 0

const val SCRIPTTHREADSTATE_RUNNING: Int = 1

typealias SCRIPTTRACEINFO = Int

const val SCRIPTTRACEINFO_SCRIPTSTART: Int = 0

const val SCRIPTTRACEINFO_SCRIPTEND: Int = 1

const val SCRIPTTRACEINFO_COMCALLSTART: Int = 2

const val SCRIPTTRACEINFO_COMCALLEND: Int = 3

const val SCRIPTTRACEINFO_CREATEOBJSTART: Int = 4

const val SCRIPTTRACEINFO_CREATEOBJEND: Int = 5

const val SCRIPTTRACEINFO_GETOBJSTART: Int = 6

const val SCRIPTTRACEINFO_GETOBJEND: Int = 7

typealias SCRIPTUICHANDLING = Int

const val SCRIPTUICHANDLING_ALLOW: Int = 0

const val SCRIPTUICHANDLING_NOUIERROR: Int = 1

const val SCRIPTUICHANDLING_NOUIDEFAULT: Int = 2

typealias SCRIPTUICITEM = Int

const val SCRIPTUICITEM_INPUTBOX: Int = 1

const val SCRIPTUICITEM_MSGBOX: Int = 2

typealias SCRIPT_DEBUGGER_OPTIONS = Int

const val SDO_NONE: Int = 0

const val SDO_ENABLE_FIRST_CHANCE_EXCEPTIONS: Int = 1

const val SDO_ENABLE_WEB_WORKER_SUPPORT: Int = 2

const val SDO_ENABLE_NONUSER_CODE_SUPPORT: Int = 4

const val SDO_ENABLE_LIBRARY_STACK_FRAME: Int = 8

typealias SCRIPT_ERROR_DEBUG_EXCEPTION_THROWN_KIND = Int

const val ETK_FIRST_CHANCE: Int = 0

const val ETK_USER_UNHANDLED: Int = 1

const val ETK_UNHANDLED: Int = 2

typealias SCRIPT_INVOCATION_CONTEXT_TYPE = Int

const val SICT_Event: Int = 0

const val SICT_SetTimeout: Int = 1

const val SICT_SetInterval: Int = 2

const val SICT_SetImmediate: Int = 3

const val SICT_RequestAnimationFrame: Int = 4

const val SICT_ToString: Int = 5

const val SICT_MutationObserverCheckpoint: Int = 6

const val SICT_WWAExecUnsafeLocalFunction: Int = 7

const val SICT_WWAExecAtPriority: Int = 8

class TEXT_DOCUMENT_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Members: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

