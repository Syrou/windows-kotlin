@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.netshell

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(8)

const val NETSH_ERROR_BASE: UInt = 0x3a98u

const val ERROR_NO_ENTRIES: UInt = 0x3a98u

const val ERROR_INVALID_SYNTAX: UInt = 0x3a99u

const val ERROR_PROTOCOL_NOT_IN_TRANSPORT: UInt = 0x3a9au

const val ERROR_NO_CHANGE: UInt = 0x3a9bu

const val ERROR_CMD_NOT_FOUND: UInt = 0x3a9cu

const val ERROR_ENTRY_PT_NOT_FOUND: UInt = 0x3a9du

const val ERROR_DLL_LOAD_FAILED: UInt = 0x3a9eu

const val ERROR_INIT_DISPLAY: UInt = 0x3a9fu

const val ERROR_TAG_ALREADY_PRESENT: UInt = 0x3aa0u

const val ERROR_INVALID_OPTION_TAG: UInt = 0x3aa1u

const val ERROR_NO_TAG: UInt = 0x3aa2u

const val ERROR_MISSING_OPTION: UInt = 0x3aa3u

const val ERROR_TRANSPORT_NOT_PRESENT: UInt = 0x3aa4u

const val ERROR_SHOW_USAGE: UInt = 0x3aa5u

const val ERROR_INVALID_OPTION_VALUE: UInt = 0x3aa6u

const val ERROR_OKAY: UInt = 0x3aa7u

const val ERROR_CONTINUE_IN_PARENT_CONTEXT: UInt = 0x3aa8u

const val ERROR_SUPPRESS_OUTPUT: UInt = 0x3aa9u

const val ERROR_HELPER_ALREADY_REGISTERED: UInt = 0x3aaau

const val ERROR_CONTEXT_ALREADY_REGISTERED: UInt = 0x3aabu

const val ERROR_PARSING_FAILURE: UInt = 0x3aacu

const val NETSH_ERROR_END: UInt = 0x3aabu

const val NS_GET_EVENT_IDS_FN_NAME: String = "GetEventIds"

const val MAX_NAME_LEN: UInt = 0x30u

const val NETSH_VERSION_50: UInt = 0x5000u

const val NETSH_ARG_DELIMITER: String = "="

const val NETSH_CMD_DELIMITER: String = " "

const val NETSH_MAX_TOKEN_LENGTH: UInt = 0x40u

const val NETSH_MAX_CMD_TOKEN_LENGTH: UInt = 0x80u

const val DEFAULT_CONTEXT_PRIORITY: UInt = 0x64u

const val GET_RESOURCE_STRING_FN_NAME: String = "GetResourceString"

fun MatchEnumTag(hModule: CPointer<*>?, pwcArg: CPointer<*>?, dwNumArg: UInt, pEnumTable: CPointer<*>?, pdwValue: CPointer<*>?): UInt = proc(procs, 0, "NETSH.dll", "MatchEnumTag").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hModule), address(pwcArg), dwNumArg.toInt(), address(pEnumTable), address(pdwValue)).toUInt()

fun MatchEnumTag(hModule: CValuesRef<*>?, pwcArg: CValuesRef<*>?, dwNumArg: UInt, pEnumTable: CValuesRef<*>?, pdwValue: CValuesRef<*>?): UInt = memScoped { MatchEnumTag(hModule?.getPointer(this), pwcArg?.getPointer(this), dwNumArg, pEnumTable?.getPointer(this), pdwValue?.getPointer(this)) }

fun MatchToken(pwszUserToken: CPointer<*>?, pwszCmdToken: CPointer<*>?): Int = proc(procs, 1, "NETSH.dll", "MatchToken").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszUserToken), address(pwszCmdToken))

fun MatchToken(pwszUserToken: CValuesRef<*>?, pwszCmdToken: CValuesRef<*>?): Int = memScoped { MatchToken(pwszUserToken?.getPointer(this), pwszCmdToken?.getPointer(this)) }

fun PreprocessCommand(hModule: CPointer<*>?, ppwcArguments: CPointer<*>?, dwCurrentIndex: UInt, dwArgCount: UInt, pttTags: CPointer<*>?, dwTagCount: UInt, dwMinArgs: UInt, dwMaxArgs: UInt, pdwTagType: CPointer<*>?): UInt = proc(procs, 2, "NETSH.dll", "PreprocessCommand").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(hModule), address(ppwcArguments), dwCurrentIndex.toInt(), dwArgCount.toInt(), address(pttTags), dwTagCount.toInt(), dwMinArgs.toInt(), dwMaxArgs.toInt(), address(pdwTagType)).toUInt()

fun PreprocessCommand(hModule: CValuesRef<*>?, ppwcArguments: CValuesRef<*>?, dwCurrentIndex: UInt, dwArgCount: UInt, pttTags: CValuesRef<*>?, dwTagCount: UInt, dwMinArgs: UInt, dwMaxArgs: UInt, pdwTagType: CValuesRef<*>?): UInt = memScoped { PreprocessCommand(hModule?.getPointer(this), ppwcArguments?.getPointer(this), dwCurrentIndex, dwArgCount, pttTags?.getPointer(this), dwTagCount, dwMinArgs, dwMaxArgs, pdwTagType?.getPointer(this)) }

fun PrintError(hModule: CPointer<*>?, dwErrId: UInt): UInt = proc(procs, 3, "NETSH.dll", "PrintError").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hModule), dwErrId.toInt()).toUInt()

fun PrintError(hModule: CValuesRef<*>?, dwErrId: UInt): UInt = memScoped { PrintError(hModule?.getPointer(this), dwErrId) }

fun PrintMessageFromModule(hModule: CPointer<*>?, dwMsgId: UInt): UInt = proc(procs, 4, "NETSH.dll", "PrintMessageFromModule").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hModule), dwMsgId.toInt()).toUInt()

fun PrintMessageFromModule(hModule: CValuesRef<*>?, dwMsgId: UInt): UInt = memScoped { PrintMessageFromModule(hModule?.getPointer(this), dwMsgId) }

fun PrintMessage(pwszFormat: CPointer<*>?): UInt = proc(procs, 5, "NETSH.dll", "PrintMessage").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwszFormat)).toUInt()

fun PrintMessage(pwszFormat: CValuesRef<*>?): UInt = memScoped { PrintMessage(pwszFormat?.getPointer(this)) }

fun RegisterContext(pChildContext: CPointer<*>?): UInt = proc(procs, 6, "NETSH.dll", "RegisterContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pChildContext)).toUInt()

fun RegisterContext(pChildContext: CValuesRef<*>?): UInt = memScoped { RegisterContext(pChildContext?.getPointer(this)) }

fun RegisterHelper(pguidParentContext: CPointer<*>?, pfnRegisterSubContext: CPointer<*>?): UInt = proc(procs, 7, "NETSH.dll", "RegisterHelper").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pguidParentContext), address(pfnRegisterSubContext)).toUInt()

fun RegisterHelper(pguidParentContext: CValuesRef<*>?, pfnRegisterSubContext: CValuesRef<*>?): UInt = memScoped { RegisterHelper(pguidParentContext?.getPointer(this), pfnRegisterSubContext?.getPointer(this)) }

class CMD_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pwszCmdToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnCmdHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwShortCmdHelpToken: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCmdHlpToken: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pOsVersionCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CMD_GROUP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pwszCmdGroupToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwShortCmdHelpToken: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulCmdGroupSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCmdGroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pOsVersionCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias NS_CMD_FLAGS = Int

const val CMD_FLAG_PRIVATE: Int = 1

const val CMD_FLAG_INTERACTIVE: Int = 2

const val CMD_FLAG_LOCAL: Int = 8

const val CMD_FLAG_ONLINE: Int = 16

const val CMD_FLAG_HIDDEN: Int = 32

const val CMD_FLAG_LIMIT_MASK: Int = 65535

const val CMD_FLAG_PRIORITY: Int = -2147483648

class NS_CONTEXT_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var dwVersion: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var _ullAlign: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var pwszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val guidHelper: GUID get() = memberAt(16L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulPriority: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulNumTopCmds: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pTopCmds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ulNumGroups: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pCmdGroups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnCommitFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pfnDumpFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pfnConnectFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnOsVersionCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias NS_EVENTS = Int

const val NS_EVENT_LOOP: Int = 65536

const val NS_EVENT_LAST_N: Int = 1

const val NS_EVENT_LAST_SECS: Int = 2

const val NS_EVENT_FROM_N: Int = 4

const val NS_EVENT_FROM_START: Int = 8

class NS_HELPER_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var dwVersion: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var _ullAlign: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    val guidHelper: GUID get() = memberAt(8L)
    var pfnStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnStop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias NS_MODE_CHANGE = Int

const val NETSH_COMMIT: Int = 0

const val NETSH_UNCOMMIT: Int = 1

const val NETSH_FLUSH: Int = 2

const val NETSH_COMMIT_STATE: Int = 3

const val NETSH_SAVE: Int = 4

typealias NS_REQS = Int

const val NS_REQ_ZERO: Int = 0

const val NS_REQ_PRESENT: Int = 1

const val NS_REQ_ALLOW_MULTIPLE: Int = 2

const val NS_REQ_ONE_OR_MORE: Int = 3

class TAG_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwRequired: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bPresent: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class TOKEN_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

