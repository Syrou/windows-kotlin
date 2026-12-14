@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.debug

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(293)

class ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Offset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Segment: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class ADDRESS64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Segment: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias ADDRESS_MODE = Int

const val AddrMode1616: Int = 0

const val AddrMode1632: Int = 1

const val AddrModeReal: Int = 2

const val AddrModeFlat: Int = 3

class AER_BRIDGE_DESCRIPTOR_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUSHORT: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class AER_ENDPOINT_DESCRIPTOR_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUSHORT: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class AER_ROOTPORT_DESCRIPTOR_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUSHORT: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class APC_CALLBACK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Parameter: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ContextRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reserved0: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Reserved1: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class API_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var MajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Revision: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class ARM64_NT_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(912, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(248, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(248, 8)

            var X0: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var X1: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var X2: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
            var X3: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var X4: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            var X5: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var X6: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
            var X7: ULong
                get() = memberAt<ULongVar>(56L).value
                set(value) {
                    memberAt<ULongVar>(56L).value = value
                }
            var X8: ULong
                get() = memberAt<ULongVar>(64L).value
                set(value) {
                    memberAt<ULongVar>(64L).value = value
                }
            var X9: ULong
                get() = memberAt<ULongVar>(72L).value
                set(value) {
                    memberAt<ULongVar>(72L).value = value
                }
            var X10: ULong
                get() = memberAt<ULongVar>(80L).value
                set(value) {
                    memberAt<ULongVar>(80L).value = value
                }
            var X11: ULong
                get() = memberAt<ULongVar>(88L).value
                set(value) {
                    memberAt<ULongVar>(88L).value = value
                }
            var X12: ULong
                get() = memberAt<ULongVar>(96L).value
                set(value) {
                    memberAt<ULongVar>(96L).value = value
                }
            var X13: ULong
                get() = memberAt<ULongVar>(104L).value
                set(value) {
                    memberAt<ULongVar>(104L).value = value
                }
            var X14: ULong
                get() = memberAt<ULongVar>(112L).value
                set(value) {
                    memberAt<ULongVar>(112L).value = value
                }
            var X15: ULong
                get() = memberAt<ULongVar>(120L).value
                set(value) {
                    memberAt<ULongVar>(120L).value = value
                }
            var X16: ULong
                get() = memberAt<ULongVar>(128L).value
                set(value) {
                    memberAt<ULongVar>(128L).value = value
                }
            var X17: ULong
                get() = memberAt<ULongVar>(136L).value
                set(value) {
                    memberAt<ULongVar>(136L).value = value
                }
            var X18: ULong
                get() = memberAt<ULongVar>(144L).value
                set(value) {
                    memberAt<ULongVar>(144L).value = value
                }
            var X19: ULong
                get() = memberAt<ULongVar>(152L).value
                set(value) {
                    memberAt<ULongVar>(152L).value = value
                }
            var X20: ULong
                get() = memberAt<ULongVar>(160L).value
                set(value) {
                    memberAt<ULongVar>(160L).value = value
                }
            var X21: ULong
                get() = memberAt<ULongVar>(168L).value
                set(value) {
                    memberAt<ULongVar>(168L).value = value
                }
            var X22: ULong
                get() = memberAt<ULongVar>(176L).value
                set(value) {
                    memberAt<ULongVar>(176L).value = value
                }
            var X23: ULong
                get() = memberAt<ULongVar>(184L).value
                set(value) {
                    memberAt<ULongVar>(184L).value = value
                }
            var X24: ULong
                get() = memberAt<ULongVar>(192L).value
                set(value) {
                    memberAt<ULongVar>(192L).value = value
                }
            var X25: ULong
                get() = memberAt<ULongVar>(200L).value
                set(value) {
                    memberAt<ULongVar>(200L).value = value
                }
            var X26: ULong
                get() = memberAt<ULongVar>(208L).value
                set(value) {
                    memberAt<ULongVar>(208L).value = value
                }
            var X27: ULong
                get() = memberAt<ULongVar>(216L).value
                set(value) {
                    memberAt<ULongVar>(216L).value = value
                }
            var X28: ULong
                get() = memberAt<ULongVar>(224L).value
                set(value) {
                    memberAt<ULongVar>(224L).value = value
                }
            var Fp: ULong
                get() = memberAt<ULongVar>(232L).value
                set(value) {
                    memberAt<ULongVar>(232L).value = value
                }
            var Lr: ULong
                get() = memberAt<ULongVar>(240L).value
                set(value) {
                    memberAt<ULongVar>(240L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val X: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    var ContextFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Cpsr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var Sp: ULong
        get() = memberAt<ULongVar>(256L).value
        set(value) {
            memberAt<ULongVar>(256L).value = value
        }
    var Pc: ULong
        get() = memberAt<ULongVar>(264L).value
        set(value) {
            memberAt<ULongVar>(264L).value = value
        }
    val V: CPointer<ARM64_NT_NEON128> get() = arrayMemberAt(272L)
    var Fpcr: UInt
        get() = memberAt<UIntVar>(784L).value
        set(value) {
            memberAt<UIntVar>(784L).value = value
        }
    var Fpsr: UInt
        get() = memberAt<UIntVar>(788L).value
        set(value) {
            memberAt<UIntVar>(788L).value = value
        }
    val Bcr: CPointer<UIntVar> get() = arrayMemberAt(792L)
    val Bvr: CPointer<ULongVar> get() = arrayMemberAt(824L)
    val Wcr: CPointer<UIntVar> get() = arrayMemberAt(888L)
    val Wvr: CPointer<ULongVar> get() = arrayMemberAt(896L)
}

class ARM64_NT_NEON128(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Low: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var High: Long
            get() = memberAt<LongVar>(8L).value
            set(value) {
                memberAt<LongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val D: CPointer<DoubleVar> get() = arrayMemberAt(0L)
    val S: CPointer<FloatVar> get() = arrayMemberAt(0L)
    val H: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val B: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

const val EXCEPTION_EXECUTE_HANDLER: Int = 1

const val EXCEPTION_CONTINUE_SEARCH: Int = 0

const val EXCEPTION_CONTINUE_EXECUTION: Int = -1

const val WOW64_SIZE_OF_80387_REGISTERS: UInt = 0x50u

const val WOW64_MAXIMUM_SUPPORTED_EXTENSION: UInt = 0x200u

const val RESTORE_LAST_ERROR_NAME_A: String = "RestoreLastError"

const val RESTORE_LAST_ERROR_NAME_W: String = "RestoreLastError"

const val RESTORE_LAST_ERROR_NAME: String = "RestoreLastError"

const val MAX_SYM_NAME: UInt = 0x7d0u

const val BIND_NO_BOUND_IMPORTS: UInt = 0x1u

const val BIND_NO_UPDATE: UInt = 0x2u

const val BIND_ALL_IMAGES: UInt = 0x4u

const val BIND_CACHE_IMPORT_DLLS: UInt = 0x8u

const val BIND_REPORT_64BIT_VA: UInt = 0x10u

const val CHECKSUM_SUCCESS: UInt = 0x0u

const val CHECKSUM_OPEN_FAILURE: UInt = 0x1u

const val CHECKSUM_MAP_FAILURE: UInt = 0x2u

const val CHECKSUM_MAPVIEW_FAILURE: UInt = 0x3u

const val CHECKSUM_UNICODE_FAILURE: UInt = 0x4u

const val SPLITSYM_REMOVE_PRIVATE: UInt = 0x1u

const val SPLITSYM_EXTRACT_ALL: UInt = 0x2u

const val SPLITSYM_SYMBOLPATH_IS_SRC: UInt = 0x4u

const val CERT_PE_IMAGE_DIGEST_DEBUG_INFO: UInt = 0x1u

const val CERT_PE_IMAGE_DIGEST_RESOURCES: UInt = 0x2u

const val CERT_PE_IMAGE_DIGEST_ALL_IMPORT_INFO: UInt = 0x4u

const val CERT_PE_IMAGE_DIGEST_NON_PE_INFO: UInt = 0x8u

const val CERT_SECTION_TYPE_ANY: UInt = 0xffu

const val ERROR_IMAGE_NOT_STRIPPED: UInt = 0x8800u

const val ERROR_NO_DBG_POINTER: UInt = 0x8801u

const val ERROR_NO_PDB_POINTER: UInt = 0x8802u

const val UNDNAME_COMPLETE: UInt = 0x0u

const val UNDNAME_NO_LEADING_UNDERSCORES: UInt = 0x1u

const val UNDNAME_NO_MS_KEYWORDS: UInt = 0x2u

const val UNDNAME_NO_FUNCTION_RETURNS: UInt = 0x4u

const val UNDNAME_NO_ALLOCATION_MODEL: UInt = 0x8u

const val UNDNAME_NO_ALLOCATION_LANGUAGE: UInt = 0x10u

const val UNDNAME_NO_MS_THISTYPE: UInt = 0x20u

const val UNDNAME_NO_CV_THISTYPE: UInt = 0x40u

const val UNDNAME_NO_THISTYPE: UInt = 0x60u

const val UNDNAME_NO_ACCESS_SPECIFIERS: UInt = 0x80u

const val UNDNAME_NO_THROW_SIGNATURES: UInt = 0x100u

const val UNDNAME_NO_MEMBER_TYPE: UInt = 0x200u

const val UNDNAME_NO_RETURN_UDT_MODEL: UInt = 0x400u

const val UNDNAME_32_BIT_DECODE: UInt = 0x800u

const val UNDNAME_NAME_ONLY: UInt = 0x1000u

const val UNDNAME_NO_ARGUMENTS: UInt = 0x2000u

const val UNDNAME_NO_SPECIAL_SYMS: UInt = 0x4000u

const val DBHHEADER_PDBGUID: UInt = 0x3u

const val INLINE_FRAME_CONTEXT_INIT: UInt = 0x0u

const val INLINE_FRAME_CONTEXT_IGNORE: UInt = 0xffffffffu

const val TARGET_ATTRIBUTE_PACMASK: UInt = 0x1u

const val SYM_STKWALK_DEFAULT: UInt = 0x0u

const val SYM_STKWALK_FORCE_FRAMEPTR: UInt = 0x1u

const val SYM_STKWALK_ZEROEXTEND_PTRS: UInt = 0x2u

const val API_VERSION_NUMBER: UInt = 0xcu

const val SYMFLAG_NULL: UInt = 0x80000u

const val SYMFLAG_FUNC_NO_RETURN: UInt = 0x100000u

const val SYMFLAG_SYNTHETIC_ZEROBASE: UInt = 0x200000u

const val SYMFLAG_PUBLIC_CODE: UInt = 0x400000u

const val SYMFLAG_REGREL_ALIASINDIR: UInt = 0x800000u

const val SYMFLAG_FIXUP_ARM64X: UInt = 0x1000000u

const val SYMFLAG_GLOBAL: UInt = 0x2000000u

const val SYMFLAG_COMPLEX: UInt = 0x4000000u

const val SYMFLAG_RESET: UInt = 0x80000000u

const val IMAGEHLP_MODULE_REGION_DLLBASE: UInt = 0x1u

const val IMAGEHLP_MODULE_REGION_DLLRANGE: UInt = 0x2u

const val IMAGEHLP_MODULE_REGION_ADDITIONAL: UInt = 0x4u

const val IMAGEHLP_MODULE_REGION_JIT: UInt = 0x8u

const val IMAGEHLP_MODULE_REGION_ALL: UInt = 0xffu

const val CBA_DEFERRED_SYMBOL_LOAD_START: UInt = 0x1u

const val CBA_DEFERRED_SYMBOL_LOAD_COMPLETE: UInt = 0x2u

const val CBA_DEFERRED_SYMBOL_LOAD_FAILURE: UInt = 0x3u

const val CBA_SYMBOLS_UNLOADED: UInt = 0x4u

const val CBA_DUPLICATE_SYMBOL: UInt = 0x5u

const val CBA_READ_MEMORY: UInt = 0x6u

const val CBA_DEFERRED_SYMBOL_LOAD_CANCEL: UInt = 0x7u

const val CBA_SET_OPTIONS: UInt = 0x8u

const val CBA_EVENT: UInt = 0x10u

const val CBA_DEFERRED_SYMBOL_LOAD_PARTIAL: UInt = 0x20u

const val CBA_QUERY_IF_SYMBOL_DOWNLOAD_DISALLOWED: UInt = 0x40u

const val CBA_DEBUG_INFO: UInt = 0x10000000u

const val CBA_SRCSRV_INFO: UInt = 0x20000000u

const val CBA_SRCSRV_EVENT: UInt = 0x40000000u

const val CBA_UPDATE_STATUS_BAR: UInt = 0x50000000u

const val CBA_ENGINE_PRESENT: UInt = 0x60000000u

const val CBA_CHECK_ENGOPT_DISALLOW_NETWORK_PATHS: UInt = 0x70000000u

const val CBA_CHECK_ARM_MACHINE_THUMB_TYPE_OVERRIDE: UInt = 0x80000000u

const val CBA_XML_LOG: UInt = 0x90000000u

const val CBA_MAP_JIT_SYMBOL: UInt = 0xa0000000u

const val EVENT_SRCSPEW_START: UInt = 0x64u

const val EVENT_SRCSPEW: UInt = 0x64u

const val EVENT_SRCSPEW_END: UInt = 0xc7u

const val DSLFLAG_MISMATCHED_PDB: UInt = 0x1u

const val DSLFLAG_MISMATCHED_DBG: UInt = 0x2u

const val FLAG_ENGINE_PRESENT: UInt = 0x4u

const val FLAG_ENGOPT_DISALLOW_NETWORK_PATHS: UInt = 0x8u

const val FLAG_OVERRIDE_ARM_MACHINE_TYPE: UInt = 0x10u

const val SYMOPT_CASE_INSENSITIVE: UInt = 0x1u

const val SYMOPT_UNDNAME: UInt = 0x2u

const val SYMOPT_DEFERRED_LOADS: UInt = 0x4u

const val SYMOPT_NO_CPP: UInt = 0x8u

const val SYMOPT_LOAD_LINES: UInt = 0x10u

const val SYMOPT_OMAP_FIND_NEAREST: UInt = 0x20u

const val SYMOPT_LOAD_ANYTHING: UInt = 0x40u

const val SYMOPT_IGNORE_CVREC: UInt = 0x80u

const val SYMOPT_NO_UNQUALIFIED_LOADS: UInt = 0x100u

const val SYMOPT_FAIL_CRITICAL_ERRORS: UInt = 0x200u

const val SYMOPT_EXACT_SYMBOLS: UInt = 0x400u

const val SYMOPT_ALLOW_ABSOLUTE_SYMBOLS: UInt = 0x800u

const val SYMOPT_IGNORE_NT_SYMPATH: UInt = 0x1000u

const val SYMOPT_INCLUDE_32BIT_MODULES: UInt = 0x2000u

const val SYMOPT_PUBLICS_ONLY: UInt = 0x4000u

const val SYMOPT_NO_PUBLICS: UInt = 0x8000u

const val SYMOPT_AUTO_PUBLICS: UInt = 0x10000u

const val SYMOPT_NO_IMAGE_SEARCH: UInt = 0x20000u

const val SYMOPT_SECURE: UInt = 0x40000u

const val SYMOPT_NO_PROMPTS: UInt = 0x80000u

const val SYMOPT_OVERWRITE: UInt = 0x100000u

const val SYMOPT_IGNORE_IMAGEDIR: UInt = 0x200000u

const val SYMOPT_FLAT_DIRECTORY: UInt = 0x400000u

const val SYMOPT_FAVOR_COMPRESSED: UInt = 0x800000u

const val SYMOPT_ALLOW_ZERO_ADDRESS: UInt = 0x1000000u

const val SYMOPT_DISABLE_SYMSRV_AUTODETECT: UInt = 0x2000000u

const val SYMOPT_READONLY_CACHE: UInt = 0x4000000u

const val SYMOPT_SYMPATH_LAST: UInt = 0x8000000u

const val SYMOPT_DISABLE_FAST_SYMBOLS: UInt = 0x10000000u

const val SYMOPT_DISABLE_SYMSRV_TIMEOUT: UInt = 0x20000000u

const val SYMOPT_DISABLE_SRVSTAR_ON_STARTUP: UInt = 0x40000000u

const val SYMOPT_DEBUG: UInt = 0x80000000u

const val SYM_INLINE_COMP_ERROR: UInt = 0x0u

const val SYM_INLINE_COMP_IDENTICAL: UInt = 0x1u

const val SYM_INLINE_COMP_STEPIN: UInt = 0x2u

const val SYM_INLINE_COMP_STEPOUT: UInt = 0x3u

const val SYM_INLINE_COMP_STEPOVER: UInt = 0x4u

const val SYM_INLINE_COMP_DIFFERENT: UInt = 0x5u

const val ESLFLAG_FULLPATH: UInt = 0x1u

const val ESLFLAG_NEAREST: UInt = 0x2u

const val ESLFLAG_PREV: UInt = 0x4u

const val ESLFLAG_NEXT: UInt = 0x8u

const val ESLFLAG_INLINE_SITE: UInt = 0x10u

const val SYMENUM_OPTIONS_DEFAULT: UInt = 0x1u

const val SYMENUM_OPTIONS_INLINE: UInt = 0x2u

const val SYMSEARCH_MASKOBJS: UInt = 0x1u

const val SYMSEARCH_RECURSE: UInt = 0x2u

const val SYMSEARCH_GLOBALSONLY: UInt = 0x4u

const val SYMSEARCH_ALLITEMS: UInt = 0x8u

const val EXT_OUTPUT_VER: UInt = 0x1u

const val SYMSRV_VERSION: UInt = 0x2u

const val SSRVOPT_CALLBACK: UInt = 0x1u

const val SSRVOPT_OLDGUIDPTR: UInt = 0x10u

const val SSRVOPT_UNATTENDED: UInt = 0x20u

const val SSRVOPT_NOCOPY: UInt = 0x40u

const val SSRVOPT_GETPATH: UInt = 0x40u

const val SSRVOPT_PARENTWIN: UInt = 0x80u

const val SSRVOPT_PARAMTYPE: UInt = 0x100u

const val SSRVOPT_SECURE: UInt = 0x200u

const val SSRVOPT_TRACE: UInt = 0x400u

const val SSRVOPT_SETCONTEXT: UInt = 0x800u

const val SSRVOPT_PROXY: UInt = 0x1000u

const val SSRVOPT_DOWNSTREAM_STORE: UInt = 0x2000u

const val SSRVOPT_OVERWRITE: UInt = 0x4000u

const val SSRVOPT_RESETTOU: UInt = 0x8000u

const val SSRVOPT_CALLBACKW: UInt = 0x10000u

const val SSRVOPT_FLAT_DEFAULT_STORE: UInt = 0x20000u

const val SSRVOPT_PROXYW: UInt = 0x40000u

const val SSRVOPT_MESSAGE: UInt = 0x80000u

const val SSRVOPT_SERVICE: UInt = 0x100000u

const val SSRVOPT_FAVOR_COMPRESSED: UInt = 0x200000u

const val SSRVOPT_STRING: UInt = 0x400000u

const val SSRVOPT_WINHTTP: UInt = 0x800000u

const val SSRVOPT_WININET: UInt = 0x1000000u

const val SSRVOPT_DONT_UNCOMPRESS: UInt = 0x2000000u

const val SSRVOPT_DISABLE_PING_HOST: UInt = 0x4000000u

const val SSRVOPT_DISABLE_TIMEOUT: UInt = 0x8000000u

const val SSRVOPT_ENABLE_COMM_MSG: UInt = 0x10000000u

const val SSRVOPT_URI_FILTER: UInt = 0x20000000u

const val SSRVOPT_URI_TIERS: UInt = 0x40000000u

const val SSRVOPT_RETRY_APP_HANG: UInt = 0x80000000u

const val SSRVOPT_MAX: UInt = 0x80000000u

const val NUM_SSRVOPTS: UInt = 0x20u

const val SSRVURI_HTTP_NORMAL: UInt = 0x1u

const val SSRVURI_HTTP_COMPRESSED: UInt = 0x2u

const val SSRVURI_HTTP_FILEPTR: UInt = 0x4u

const val SSRVURI_HTTP_MSFZ0: UInt = 0x8u

const val SSRVURI_UNC_NORMAL: UInt = 0x10u

const val SSRVURI_UNC_COMPRESSED: UInt = 0x20u

const val SSRVURI_UNC_FILEPTR: UInt = 0x40u

const val SSRVURI_UNC_MSFZ0: UInt = 0x80u

const val SSRVURI_HTTP_MASK: UInt = 0xfu

const val SSRVURI_UNC_MASK: UInt = 0xf0u

const val SSRVURI_ALL: UInt = 0xffu

const val SSRVURI_NORMAL: UInt = 0x1u

const val SSRVURI_COMPRESSED: UInt = 0x2u

const val SSRVURI_FILEPTR: UInt = 0x4u

const val SSRVACTION_TRACE: UInt = 0x1u

const val SSRVACTION_QUERYCANCEL: UInt = 0x2u

const val SSRVACTION_EVENT: UInt = 0x3u

const val SSRVACTION_EVENTW: UInt = 0x4u

const val SSRVACTION_SIZE: UInt = 0x5u

const val SSRVACTION_HTTPSTATUS: UInt = 0x6u

const val SSRVACTION_XMLOUTPUT: UInt = 0x7u

const val SSRVACTION_CHECKSUMSTATUS: UInt = 0x8u

const val SSRVACTION_QUERY_IF_DOWNLOAD_DISALLOWED: UInt = 0x9u

const val SYMSTOREOPT_ALT_INDEX: UInt = 0x10u

const val SYMSTOREOPT_UNICODE: UInt = 0x20u

const val SYMF_OMAP_GENERATED: UInt = 0x1u

const val SYMF_OMAP_MODIFIED: UInt = 0x2u

const val SYMF_REGISTER: UInt = 0x8u

const val SYMF_REGREL: UInt = 0x10u

const val SYMF_FRAMEREL: UInt = 0x20u

const val SYMF_PARAMETER: UInt = 0x40u

const val SYMF_LOCAL: UInt = 0x80u

const val SYMF_CONSTANT: UInt = 0x100u

const val SYMF_EXPORT: UInt = 0x200u

const val SYMF_FORWARDER: UInt = 0x400u

const val SYMF_FUNCTION: UInt = 0x800u

const val SYMF_VIRTUAL: UInt = 0x1000u

const val SYMF_THUNK: UInt = 0x2000u

const val SYMF_TLSREL: UInt = 0x4000u

const val IMAGEHLP_SYMBOL_INFO_VALUEPRESENT: UInt = 0x1u

const val IMAGEHLP_SYMBOL_INFO_REGISTER: UInt = 0x8u

const val IMAGEHLP_SYMBOL_INFO_REGRELATIVE: UInt = 0x10u

const val IMAGEHLP_SYMBOL_INFO_FRAMERELATIVE: UInt = 0x20u

const val IMAGEHLP_SYMBOL_INFO_PARAMETER: UInt = 0x40u

const val IMAGEHLP_SYMBOL_INFO_LOCAL: UInt = 0x80u

const val IMAGEHLP_SYMBOL_INFO_CONSTANT: UInt = 0x100u

const val IMAGEHLP_SYMBOL_FUNCTION: UInt = 0x800u

const val IMAGEHLP_SYMBOL_VIRTUAL: UInt = 0x1000u

const val IMAGEHLP_SYMBOL_THUNK: UInt = 0x2000u

const val IMAGEHLP_SYMBOL_INFO_TLSRELATIVE: UInt = 0x4000u

const val IMAGEHLP_RMAP_MAPPED_FLAT: UInt = 0x1u

const val IMAGEHLP_RMAP_BIG_ENDIAN: UInt = 0x2u

const val IMAGEHLP_RMAP_IGNORE_MISCOMPARE: UInt = 0x4u

const val IMAGEHLP_RMAP_NOBASERELOCATIONS: UInt = 0x8000000u

const val IMAGEHLP_RMAP_FIXUP_ARM64X: UInt = 0x10000000u

const val IMAGEHLP_RMAP_LOAD_RW_DATA_SECTIONS: UInt = 0x20000000u

const val IMAGEHLP_RMAP_OMIT_SHARED_RW_DATA_SECTIONS: UInt = 0x40000000u

const val IMAGEHLP_RMAP_FIXUP_IMAGEBASE: UInt = 0x80000000u

const val DMP_PHYSICAL_MEMORY_BLOCK_SIZE_32: UInt = 0x2bcu

const val DMP_CONTEXT_RECORD_SIZE_32: UInt = 0x4b0u

const val DMP_RESERVED_0_SIZE_32: UInt = 0x6e0u

const val DMP_RESERVED_2_SIZE_32: UInt = 0x10u

const val DMP_RESERVED_3_SIZE_32: UInt = 0x38u

const val DMP_PHYSICAL_MEMORY_BLOCK_SIZE_64: UInt = 0x2bcu

const val DMP_CONTEXT_RECORD_SIZE_64: UInt = 0xbb8u

const val DMP_RESERVED_0_SIZE_64: UInt = 0xfa8u

const val DMP_HEADER_COMMENT_SIZE: UInt = 0x80u

const val DUMP_SUMMARY_VALID_KERNEL_VA: UInt = 0x1u

const val DUMP_SUMMARY_VALID_CURRENT_USER_VA: UInt = 0x2u

const val MINIDUMP_VERSION: UInt = 0xa793u

const val MINIDUMP_MISC1_PROCESSOR_POWER_INFO: UInt = 0x4u

const val MINIDUMP_MISC3_PROCESS_INTEGRITY: UInt = 0x10u

const val MINIDUMP_MISC3_PROCESS_EXECUTE_FLAGS: UInt = 0x20u

const val MINIDUMP_MISC3_TIMEZONE: UInt = 0x40u

const val MINIDUMP_MISC3_PROTECTED_PROCESS: UInt = 0x80u

const val MINIDUMP_MISC4_BUILDSTRING: UInt = 0x100u

const val MINIDUMP_MISC5_PROCESS_COOKIE: UInt = 0x200u

const val MINIDUMP_SYSMEMINFO1_FILECACHE_TRANSITIONREPURPOSECOUNT_FLAGS: UInt = 0x1u

const val MINIDUMP_SYSMEMINFO1_BASICPERF: UInt = 0x2u

const val MINIDUMP_SYSMEMINFO1_PERF_CCTOTALDIRTYPAGES_CCDIRTYPAGETHRESHOLD: UInt = 0x4u

const val MINIDUMP_SYSMEMINFO1_PERF_RESIDENTAVAILABLEPAGES_SHAREDCOMMITPAGES: UInt = 0x8u

const val MINIDUMP_SYSMEMINFO1_PERF_MDLPAGESALLOCATED_PFNDATABASECOMMITTEDPAGES: UInt = 0x10u

const val MINIDUMP_SYSMEMINFO1_PERF_SYSTEMPAGETABLECOMMITTEDPAGES_CONTIGUOUSPAGESALLOCATED: UInt = 0x20u

const val MINIDUMP_PROCESS_VM_COUNTERS: UInt = 0x1u

const val MINIDUMP_PROCESS_VM_COUNTERS_VIRTUALSIZE: UInt = 0x2u

const val MINIDUMP_PROCESS_VM_COUNTERS_EX: UInt = 0x4u

const val MINIDUMP_PROCESS_VM_COUNTERS_EX2: UInt = 0x8u

const val MINIDUMP_PROCESS_VM_COUNTERS_JOB: UInt = 0x10u

const val INTERFACESAFE_FOR_UNTRUSTED_CALLER: UInt = 0x1u

const val INTERFACESAFE_FOR_UNTRUSTED_DATA: UInt = 0x2u

const val INTERFACE_USES_DISPEX: UInt = 0x4u

const val INTERFACE_USES_SECURITY_MANAGER: UInt = 0x8u

const val WCT_MAX_NODE_COUNT: UInt = 0x10u

const val WCT_OBJNAME_LENGTH: UInt = 0x80u

const val WCT_NETWORK_IO_FLAG: UInt = 0x8u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_VERSION_10: UInt = 0xau

const val WHEA_ERROR_SOURCE_DESCRIPTOR_VERSION_11: UInt = 0xbu

const val WHEA_MAX_MC_BANKS: UInt = 0x20u

const val WHEA_MAX_MC_BANKS64: UInt = 0x40u

const val WHEA_ERROR_SOURCE_FLAG_FIRMWAREFIRST: UInt = 0x1u

const val WHEA_ERROR_SOURCE_FLAG_GLOBAL: UInt = 0x2u

const val WHEA_ERROR_SOURCE_FLAG_GHES_ASSIST: UInt = 0x4u

const val WHEA_ERROR_SOURCE_FLAG_V2_DESCRIPTOR: UInt = 0x8u

const val WHEA_ERROR_SOURCE_FLAG_DEFAULTSOURCE: UInt = 0x80000000u

const val WHEA_ERR_SRC_OVERRIDE_FLAG: UInt = 0x40000000u

const val WHEA_ERROR_SOURCE_INVALID_RELATED_SOURCE: UInt = 0xffffu

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_XPFMCE: UInt = 0x0u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_XPFCMC: UInt = 0x1u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_XPFNMI: UInt = 0x2u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_IPFMCA: UInt = 0x3u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_IPFCMC: UInt = 0x4u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_IPFCPE: UInt = 0x5u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_AERROOTPORT: UInt = 0x6u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_AERENDPOINT: UInt = 0x7u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_AERBRIDGE: UInt = 0x8u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_GENERIC: UInt = 0x9u

const val WHEA_ERROR_SOURCE_DESCRIPTOR_TYPE_GENERIC_V2: UInt = 0xau

const val WHEA_XPF_MC_BANK_STATUSFORMAT_IA32MCA: UInt = 0x0u

const val WHEA_XPF_MC_BANK_STATUSFORMAT_Intel64MCA: UInt = 0x1u

const val WHEA_XPF_MC_BANK_STATUSFORMAT_AMD64MCA: UInt = 0x2u

const val WHEA_NOTIFICATION_TYPE_POLLED: UInt = 0x0u

const val WHEA_NOTIFICATION_TYPE_EXTERNALINTERRUPT: UInt = 0x1u

const val WHEA_NOTIFICATION_TYPE_LOCALINTERRUPT: UInt = 0x2u

const val WHEA_NOTIFICATION_TYPE_SCI: UInt = 0x3u

const val WHEA_NOTIFICATION_TYPE_NMI: UInt = 0x4u

const val WHEA_NOTIFICATION_TYPE_CMCI: UInt = 0x5u

const val WHEA_NOTIFICATION_TYPE_MCE: UInt = 0x6u

const val WHEA_NOTIFICATION_TYPE_GPIO_SIGNAL: UInt = 0x7u

const val WHEA_NOTIFICATION_TYPE_ARMV8_SEA: UInt = 0x8u

const val WHEA_NOTIFICATION_TYPE_ARMV8_SEI: UInt = 0x9u

const val WHEA_NOTIFICATION_TYPE_EXTERNALINTERRUPT_GSIV: UInt = 0xau

const val WHEA_NOTIFICATION_TYPE_SDEI: UInt = 0xbu

const val WHEA_DEVICE_DRIVER_CONFIG_V1: UInt = 0x1u

const val WHEA_DEVICE_DRIVER_CONFIG_V2: UInt = 0x2u

const val WHEA_DEVICE_DRIVER_CONFIG_MIN: UInt = 0x1u

const val WHEA_DEVICE_DRIVER_CONFIG_MAX: UInt = 0x2u

const val WHEA_DEVICE_DRIVER_BUFFER_SET_V1: UInt = 0x1u

const val WHEA_DEVICE_DRIVER_BUFFER_SET_MIN: UInt = 0x1u

const val WHEA_DEVICE_DRIVER_BUFFER_SET_MAX: UInt = 0x1u

const val WHEA_DISABLE_OFFLINE: UInt = 0x0u

const val WHEA_MEM_PERSISTOFFLINE: UInt = 0x1u

const val WHEA_MEM_PFA_DISABLE: UInt = 0x2u

const val WHEA_MEM_PFA_PAGECOUNT: UInt = 0x3u

const val WHEA_MEM_PFA_THRESHOLD: UInt = 0x4u

const val WHEA_MEM_PFA_TIMEOUT: UInt = 0x5u

const val WHEA_DISABLE_DUMMY_WRITE: UInt = 0x6u

const val WHEA_RESTORE_CMCI_ENABLED: UInt = 0x7u

const val WHEA_RESTORE_CMCI_ATTEMPTS: UInt = 0x8u

const val WHEA_RESTORE_CMCI_ERR_LIMIT: UInt = 0x9u

const val WHEA_CMCI_THRESHOLD_COUNT: UInt = 0xau

const val WHEA_CMCI_THRESHOLD_TIME: UInt = 0xbu

const val WHEA_CMCI_THRESHOLD_POLL_COUNT: UInt = 0xcu

const val WHEA_PENDING_PAGE_LIST_SZ: UInt = 0xdu

const val WHEA_BAD_PAGE_LIST_MAX_SIZE: UInt = 0xeu

const val WHEA_BAD_PAGE_LIST_LOCATION: UInt = 0xfu

const val WHEA_NOTIFY_ALL_OFFLINES: UInt = 0x10u

const val WHEA_ROW_FAIL_CHECK_EXTENT: UInt = 0x11u

const val WHEA_ROW_FAIL_CHECK_ENABLE: UInt = 0x12u

const val WHEA_ROW_FAIL_CHECK_THRESHOLD: UInt = 0x13u

const val WHEA_DISABLE_PRM_ADDRESS_TRANSLATION: UInt = 0x14u

const val WHEA_ENABLE_BATCHED_ROW_OFFLINE: UInt = 0x15u

const val IPMI_OS_SEL_RECORD_VERSION_1: UInt = 0x1u

const val IPMI_OS_SEL_RECORD_VERSION: UInt = 0x1u

const val IPMI_IOCTL_INDEX: UInt = 0x400u

const val IOCTL_IPMI_INTERNAL_RECORD_SEL_EVENT: UInt = 0x221000u

const val IPMI_OS_SEL_RECORD_MASK: UInt = 0xffffu

const val sevMax: Int = 4

fun ReadProcessMemory(hProcess: CPointer<*>?, lpBaseAddress: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: ULong, lpNumberOfBytesRead: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "ReadProcessMemory").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpBaseAddress), address(lpBuffer), nSize.toLong(), address(lpNumberOfBytesRead))

fun ReadProcessMemory(hProcess: CValuesRef<*>?, lpBaseAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: ULong, lpNumberOfBytesRead: CValuesRef<*>?): Int = memScoped { ReadProcessMemory(hProcess?.getPointer(this), lpBaseAddress?.getPointer(this), lpBuffer?.getPointer(this), nSize, lpNumberOfBytesRead?.getPointer(this)) }

fun WriteProcessMemory(hProcess: CPointer<*>?, lpBaseAddress: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: ULong, lpNumberOfBytesWritten: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "WriteProcessMemory").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpBaseAddress), address(lpBuffer), nSize.toLong(), address(lpNumberOfBytesWritten))

fun WriteProcessMemory(hProcess: CValuesRef<*>?, lpBaseAddress: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: ULong, lpNumberOfBytesWritten: CValuesRef<*>?): Int = memScoped { WriteProcessMemory(hProcess?.getPointer(this), lpBaseAddress?.getPointer(this), lpBuffer?.getPointer(this), nSize, lpNumberOfBytesWritten?.getPointer(this)) }

fun GetThreadContext(hThread: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "GetThreadContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpContext))

fun GetThreadContext(hThread: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { GetThreadContext(hThread?.getPointer(this), lpContext?.getPointer(this)) }

fun SetThreadContext(hThread: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "SetThreadContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpContext))

fun SetThreadContext(hThread: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { SetThreadContext(hThread?.getPointer(this), lpContext?.getPointer(this)) }

fun FlushInstructionCache(hProcess: CPointer<*>?, lpBaseAddress: CPointer<*>?, dwSize: ULong): Int = proc(procs, 4, "KERNEL32.dll", "FlushInstructionCache").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpBaseAddress), dwSize.toLong())

fun FlushInstructionCache(hProcess: CValuesRef<*>?, lpBaseAddress: CValuesRef<*>?, dwSize: ULong): Int = memScoped { FlushInstructionCache(hProcess?.getPointer(this), lpBaseAddress?.getPointer(this), dwSize) }

fun Wow64GetThreadContext(hThread: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "Wow64GetThreadContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpContext))

fun Wow64GetThreadContext(hThread: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { Wow64GetThreadContext(hThread?.getPointer(this), lpContext?.getPointer(this)) }

fun Wow64SetThreadContext(hThread: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "Wow64SetThreadContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpContext))

fun Wow64SetThreadContext(hThread: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { Wow64SetThreadContext(hThread?.getPointer(this), lpContext?.getPointer(this)) }

fun RtlAddFunctionTable(FunctionTable: CPointer<*>?, EntryCount: UInt, BaseAddress: ULong): UByte = proc(procs, 7, "KERNEL32.dll", "RtlAddFunctionTable").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FunctionTable), EntryCount.toInt(), BaseAddress.toLong()).toUByte()

fun RtlAddFunctionTable(FunctionTable: CValuesRef<*>?, EntryCount: UInt, BaseAddress: ULong): UByte = memScoped { RtlAddFunctionTable(FunctionTable?.getPointer(this), EntryCount, BaseAddress) }

fun RtlDeleteFunctionTable(FunctionTable: CPointer<*>?): UByte = proc(procs, 8, "KERNEL32.dll", "RtlDeleteFunctionTable").toCPointer<CFunction<(Long) -> Int>>()!!(address(FunctionTable)).toUByte()

fun RtlDeleteFunctionTable(FunctionTable: CValuesRef<*>?): UByte = memScoped { RtlDeleteFunctionTable(FunctionTable?.getPointer(this)) }

fun RtlInstallFunctionTableCallback(TableIdentifier: ULong, BaseAddress: ULong, Length: UInt, Callback: CPointer<*>?, Context: CPointer<*>?, OutOfProcessCallbackDll: CPointer<*>?): UByte = proc(procs, 9, "KERNEL32.dll", "RtlInstallFunctionTableCallback").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(TableIdentifier.toLong(), BaseAddress.toLong(), Length.toInt(), address(Callback), address(Context), address(OutOfProcessCallbackDll)).toUByte()

fun RtlInstallFunctionTableCallback(TableIdentifier: ULong, BaseAddress: ULong, Length: UInt, Callback: CValuesRef<*>?, Context: CValuesRef<*>?, OutOfProcessCallbackDll: CValuesRef<*>?): UByte = memScoped { RtlInstallFunctionTableCallback(TableIdentifier, BaseAddress, Length, Callback?.getPointer(this), Context?.getPointer(this), OutOfProcessCallbackDll?.getPointer(this)) }

fun RtlAddGrowableFunctionTable(DynamicTable: CPointer<*>?, FunctionTable: CPointer<*>?, EntryCount: UInt, MaximumEntryCount: UInt, RangeBase: ULong, RangeEnd: ULong): UInt = proc(procs, 10, "ntdll.dll", "RtlAddGrowableFunctionTable").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(DynamicTable), address(FunctionTable), EntryCount.toInt(), MaximumEntryCount.toInt(), RangeBase.toLong(), RangeEnd.toLong()).toUInt()

fun RtlAddGrowableFunctionTable(DynamicTable: CValuesRef<*>?, FunctionTable: CValuesRef<*>?, EntryCount: UInt, MaximumEntryCount: UInt, RangeBase: ULong, RangeEnd: ULong): UInt = memScoped { RtlAddGrowableFunctionTable(DynamicTable?.getPointer(this), FunctionTable?.getPointer(this), EntryCount, MaximumEntryCount, RangeBase, RangeEnd) }

fun RtlGrowFunctionTable(DynamicTable: CPointer<*>?, NewEntryCount: UInt): Unit = proc(procs, 11, "ntdll.dll", "RtlGrowFunctionTable").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(DynamicTable), NewEntryCount.toInt())

fun RtlGrowFunctionTable(DynamicTable: CValuesRef<*>?, NewEntryCount: UInt): Unit = memScoped { RtlGrowFunctionTable(DynamicTable?.getPointer(this), NewEntryCount) }

fun RtlDeleteGrowableFunctionTable(DynamicTable: CPointer<*>?): Unit = proc(procs, 12, "ntdll.dll", "RtlDeleteGrowableFunctionTable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(DynamicTable))

fun RtlDeleteGrowableFunctionTable(DynamicTable: CValuesRef<*>?): Unit = memScoped { RtlDeleteGrowableFunctionTable(DynamicTable?.getPointer(this)) }

fun RtlLookupFunctionEntry(ControlPc: ULong, ImageBase: CPointer<*>?, HistoryTable: CPointer<*>?): COpaquePointer? = proc(procs, 13, "KERNEL32.dll", "RtlLookupFunctionEntry").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(ControlPc.toLong(), address(ImageBase), address(HistoryTable)).toCPointer<COpaque>()

fun RtlLookupFunctionEntry(ControlPc: ULong, ImageBase: CValuesRef<*>?, HistoryTable: CValuesRef<*>?): COpaquePointer? = memScoped { RtlLookupFunctionEntry(ControlPc, ImageBase?.getPointer(this), HistoryTable?.getPointer(this)) }

fun RtlUnwindEx(TargetFrame: CPointer<*>?, TargetIp: CPointer<*>?, ExceptionRecord: CPointer<*>?, ReturnValue: CPointer<*>?, ContextRecord: CPointer<*>?, HistoryTable: CPointer<*>?): Unit = proc(procs, 14, "KERNEL32.dll", "RtlUnwindEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(address(TargetFrame), address(TargetIp), address(ExceptionRecord), address(ReturnValue), address(ContextRecord), address(HistoryTable))

fun RtlUnwindEx(TargetFrame: CValuesRef<*>?, TargetIp: CValuesRef<*>?, ExceptionRecord: CValuesRef<*>?, ReturnValue: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, HistoryTable: CValuesRef<*>?): Unit = memScoped { RtlUnwindEx(TargetFrame?.getPointer(this), TargetIp?.getPointer(this), ExceptionRecord?.getPointer(this), ReturnValue?.getPointer(this), ContextRecord?.getPointer(this), HistoryTable?.getPointer(this)) }

fun RtlVirtualUnwind(HandlerType: UInt, ImageBase: ULong, ControlPc: ULong, FunctionEntry: CPointer<*>?, ContextRecord: CPointer<*>?, HandlerData: CPointer<*>?, EstablisherFrame: CPointer<*>?, ContextPointers: CPointer<*>?): COpaquePointer? = proc(procs, 15, "KERNEL32.dll", "RtlVirtualUnwind").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long) -> Long>>()!!(HandlerType.toInt(), ImageBase.toLong(), ControlPc.toLong(), address(FunctionEntry), address(ContextRecord), address(HandlerData), address(EstablisherFrame), address(ContextPointers)).toCPointer<COpaque>()

fun RtlVirtualUnwind(HandlerType: UInt, ImageBase: ULong, ControlPc: ULong, FunctionEntry: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, HandlerData: CValuesRef<*>?, EstablisherFrame: CValuesRef<*>?, ContextPointers: CValuesRef<*>?): COpaquePointer? = memScoped { RtlVirtualUnwind(HandlerType, ImageBase, ControlPc, FunctionEntry?.getPointer(this), ContextRecord?.getPointer(this), HandlerData?.getPointer(this), EstablisherFrame?.getPointer(this), ContextPointers?.getPointer(this)) }

fun RtlVirtualUnwind2(HandlerType: UInt, ImageBase: ULong, ControlPc: ULong, FunctionEntry: CPointer<*>?, ContextRecord: CPointer<*>?, MachineFrameUnwound: CPointer<*>?, HandlerData: CPointer<*>?, EstablisherFrame: CPointer<*>?, ContextPointers: CPointer<*>?, LowLimit: CPointer<*>?, HighLimit: CPointer<*>?, HandlerRoutine: CPointer<*>?, UnwindFlags: UInt): UInt = proc(procs, 16, "KERNEL32.dll", "RtlVirtualUnwind2").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(HandlerType.toInt(), ImageBase.toLong(), ControlPc.toLong(), address(FunctionEntry), address(ContextRecord), address(MachineFrameUnwound), address(HandlerData), address(EstablisherFrame), address(ContextPointers), address(LowLimit), address(HighLimit), address(HandlerRoutine), UnwindFlags.toInt()).toUInt()

fun RtlVirtualUnwind2(HandlerType: UInt, ImageBase: ULong, ControlPc: ULong, FunctionEntry: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, MachineFrameUnwound: CValuesRef<*>?, HandlerData: CValuesRef<*>?, EstablisherFrame: CValuesRef<*>?, ContextPointers: CValuesRef<*>?, LowLimit: CValuesRef<*>?, HighLimit: CValuesRef<*>?, HandlerRoutine: CValuesRef<*>?, UnwindFlags: UInt): UInt = memScoped { RtlVirtualUnwind2(HandlerType, ImageBase, ControlPc, FunctionEntry?.getPointer(this), ContextRecord?.getPointer(this), MachineFrameUnwound?.getPointer(this), HandlerData?.getPointer(this), EstablisherFrame?.getPointer(this), ContextPointers?.getPointer(this), LowLimit?.getPointer(this), HighLimit?.getPointer(this), HandlerRoutine?.getPointer(this), UnwindFlags) }

fun CheckSumMappedFile(BaseAddress: CPointer<*>?, FileLength: UInt, HeaderSum: CPointer<*>?, CheckSum: CPointer<*>?): COpaquePointer? = proc(procs, 17, "imagehlp.dll", "CheckSumMappedFile").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(BaseAddress), FileLength.toInt(), address(HeaderSum), address(CheckSum)).toCPointer<COpaque>()

fun CheckSumMappedFile(BaseAddress: CValuesRef<*>?, FileLength: UInt, HeaderSum: CValuesRef<*>?, CheckSum: CValuesRef<*>?): COpaquePointer? = memScoped { CheckSumMappedFile(BaseAddress?.getPointer(this), FileLength, HeaderSum?.getPointer(this), CheckSum?.getPointer(this)) }

fun GetImageConfigInformation(LoadedImage: CPointer<*>?, ImageConfigInformation: CPointer<*>?): Int = proc(procs, 18, "imagehlp.dll", "GetImageConfigInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LoadedImage), address(ImageConfigInformation))

fun GetImageConfigInformation(LoadedImage: CValuesRef<*>?, ImageConfigInformation: CValuesRef<*>?): Int = memScoped { GetImageConfigInformation(LoadedImage?.getPointer(this), ImageConfigInformation?.getPointer(this)) }

fun SetImageConfigInformation(LoadedImage: CPointer<*>?, ImageConfigInformation: CPointer<*>?): Int = proc(procs, 19, "imagehlp.dll", "SetImageConfigInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LoadedImage), address(ImageConfigInformation))

fun SetImageConfigInformation(LoadedImage: CValuesRef<*>?, ImageConfigInformation: CValuesRef<*>?): Int = memScoped { SetImageConfigInformation(LoadedImage?.getPointer(this), ImageConfigInformation?.getPointer(this)) }

fun ImageNtHeader(Base: CPointer<*>?): COpaquePointer? = proc(procs, 20, "dbghelp.dll", "ImageNtHeader").toCPointer<CFunction<(Long) -> Long>>()!!(address(Base)).toCPointer<COpaque>()

fun ImageNtHeader(Base: CValuesRef<*>?): COpaquePointer? = memScoped { ImageNtHeader(Base?.getPointer(this)) }

fun ImageRvaToSection(NtHeaders: CPointer<*>?, Base: CPointer<*>?, Rva: UInt): COpaquePointer? = proc(procs, 21, "dbghelp.dll", "ImageRvaToSection").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(NtHeaders), address(Base), Rva.toInt()).toCPointer<COpaque>()

fun ImageRvaToSection(NtHeaders: CValuesRef<*>?, Base: CValuesRef<*>?, Rva: UInt): COpaquePointer? = memScoped { ImageRvaToSection(NtHeaders?.getPointer(this), Base?.getPointer(this), Rva) }

fun ImageRvaToVa(NtHeaders: CPointer<*>?, Base: CPointer<*>?, Rva: UInt, LastRvaSection: CPointer<*>?): COpaquePointer? = proc(procs, 22, "dbghelp.dll", "ImageRvaToVa").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(NtHeaders), address(Base), Rva.toInt(), address(LastRvaSection)).toCPointer<COpaque>()

fun ImageRvaToVa(NtHeaders: CValuesRef<*>?, Base: CValuesRef<*>?, Rva: UInt, LastRvaSection: CValuesRef<*>?): COpaquePointer? = memScoped { ImageRvaToVa(NtHeaders?.getPointer(this), Base?.getPointer(this), Rva, LastRvaSection?.getPointer(this)) }

fun RtlCaptureStackBackTrace(FramesToSkip: UInt, FramesToCapture: UInt, BackTrace: CPointer<*>?, BackTraceHash: CPointer<*>?): UShort = proc(procs, 23, "KERNEL32.dll", "RtlCaptureStackBackTrace").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(FramesToSkip.toInt(), FramesToCapture.toInt(), address(BackTrace), address(BackTraceHash)).toUShort()

fun RtlCaptureStackBackTrace(FramesToSkip: UInt, FramesToCapture: UInt, BackTrace: CValuesRef<*>?, BackTraceHash: CValuesRef<*>?): UShort = memScoped { RtlCaptureStackBackTrace(FramesToSkip, FramesToCapture, BackTrace?.getPointer(this), BackTraceHash?.getPointer(this)) }

fun RtlCaptureContext(ContextRecord: CPointer<*>?): Unit = proc(procs, 24, "KERNEL32.dll", "RtlCaptureContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ContextRecord))

fun RtlCaptureContext(ContextRecord: CValuesRef<*>?): Unit = memScoped { RtlCaptureContext(ContextRecord?.getPointer(this)) }

fun RtlCaptureContext2(ContextRecord: CPointer<*>?): Unit = proc(procs, 25, "KERNEL32.dll", "RtlCaptureContext2").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ContextRecord))

fun RtlCaptureContext2(ContextRecord: CValuesRef<*>?): Unit = memScoped { RtlCaptureContext2(ContextRecord?.getPointer(this)) }

fun RtlUnwind(TargetFrame: CPointer<*>?, TargetIp: CPointer<*>?, ExceptionRecord: CPointer<*>?, ReturnValue: CPointer<*>?): Unit = proc(procs, 26, "KERNEL32.dll", "RtlUnwind").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(TargetFrame), address(TargetIp), address(ExceptionRecord), address(ReturnValue))

fun RtlUnwind(TargetFrame: CValuesRef<*>?, TargetIp: CValuesRef<*>?, ExceptionRecord: CValuesRef<*>?, ReturnValue: CValuesRef<*>?): Unit = memScoped { RtlUnwind(TargetFrame?.getPointer(this), TargetIp?.getPointer(this), ExceptionRecord?.getPointer(this), ReturnValue?.getPointer(this)) }

fun RtlRestoreContext(ContextRecord: CPointer<*>?, ExceptionRecord: CPointer<*>?): Unit = proc(procs, 27, "KERNEL32.dll", "RtlRestoreContext").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ContextRecord), address(ExceptionRecord))

fun RtlRestoreContext(ContextRecord: CValuesRef<*>?, ExceptionRecord: CValuesRef<*>?): Unit = memScoped { RtlRestoreContext(ContextRecord?.getPointer(this), ExceptionRecord?.getPointer(this)) }

fun RtlRaiseException(ExceptionRecord: CPointer<*>?): Unit = proc(procs, 28, "KERNEL32.dll", "RtlRaiseException").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ExceptionRecord))

fun RtlRaiseException(ExceptionRecord: CValuesRef<*>?): Unit = memScoped { RtlRaiseException(ExceptionRecord?.getPointer(this)) }

fun RtlPcToFileHeader(PcValue: CPointer<*>?, BaseOfImage: CPointer<*>?): COpaquePointer? = proc(procs, 29, "KERNEL32.dll", "RtlPcToFileHeader").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(PcValue), address(BaseOfImage)).toCPointer<COpaque>()

fun RtlPcToFileHeader(PcValue: CValuesRef<*>?, BaseOfImage: CValuesRef<*>?): COpaquePointer? = memScoped { RtlPcToFileHeader(PcValue?.getPointer(this), BaseOfImage?.getPointer(this)) }

fun IsDebuggerPresent(): Int = proc(procs, 30, "KERNEL32.dll", "IsDebuggerPresent").toCPointer<CFunction<() -> Int>>()!!()

fun DebugBreak(): Unit = proc(procs, 31, "KERNEL32.dll", "DebugBreak").toCPointer<CFunction<() -> Unit>>()!!()

fun OutputDebugStringA(lpOutputString: CPointer<*>?): Unit = proc(procs, 32, "KERNEL32.dll", "OutputDebugStringA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpOutputString))

fun OutputDebugStringA(lpOutputString: CValuesRef<*>?): Unit = memScoped { OutputDebugStringA(lpOutputString?.getPointer(this)) }

fun OutputDebugStringW(lpOutputString: CPointer<*>?): Unit = proc(procs, 33, "KERNEL32.dll", "OutputDebugStringW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpOutputString))

fun OutputDebugStringW(lpOutputString: CValuesRef<*>?): Unit = memScoped { OutputDebugStringW(lpOutputString?.getPointer(this)) }

fun ContinueDebugEvent(dwProcessId: UInt, dwThreadId: UInt, dwContinueStatus: Int): Int = proc(procs, 34, "KERNEL32.dll", "ContinueDebugEvent").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dwProcessId.toInt(), dwThreadId.toInt(), dwContinueStatus)

fun WaitForDebugEvent(lpDebugEvent: CPointer<*>?, dwMilliseconds: UInt): Int = proc(procs, 35, "KERNEL32.dll", "WaitForDebugEvent").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpDebugEvent), dwMilliseconds.toInt())

fun WaitForDebugEvent(lpDebugEvent: CValuesRef<*>?, dwMilliseconds: UInt): Int = memScoped { WaitForDebugEvent(lpDebugEvent?.getPointer(this), dwMilliseconds) }

fun DebugActiveProcess(dwProcessId: UInt): Int = proc(procs, 36, "KERNEL32.dll", "DebugActiveProcess").toCPointer<CFunction<(Int) -> Int>>()!!(dwProcessId.toInt())

fun DebugActiveProcessStop(dwProcessId: UInt): Int = proc(procs, 37, "KERNEL32.dll", "DebugActiveProcessStop").toCPointer<CFunction<(Int) -> Int>>()!!(dwProcessId.toInt())

fun CheckRemoteDebuggerPresent(hProcess: CPointer<*>?, pbDebuggerPresent: CPointer<*>?): Int = proc(procs, 38, "KERNEL32.dll", "CheckRemoteDebuggerPresent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(pbDebuggerPresent))

fun CheckRemoteDebuggerPresent(hProcess: CValuesRef<*>?, pbDebuggerPresent: CValuesRef<*>?): Int = memScoped { CheckRemoteDebuggerPresent(hProcess?.getPointer(this), pbDebuggerPresent?.getPointer(this)) }

fun WaitForDebugEventEx(lpDebugEvent: CPointer<*>?, dwMilliseconds: UInt): Int = proc(procs, 39, "KERNEL32.dll", "WaitForDebugEventEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpDebugEvent), dwMilliseconds.toInt())

fun WaitForDebugEventEx(lpDebugEvent: CValuesRef<*>?, dwMilliseconds: UInt): Int = memScoped { WaitForDebugEventEx(lpDebugEvent?.getPointer(this), dwMilliseconds) }

fun EncodePointer(Ptr: CPointer<*>?): COpaquePointer? = proc(procs, 40, "KERNEL32.dll", "EncodePointer").toCPointer<CFunction<(Long) -> Long>>()!!(address(Ptr)).toCPointer<COpaque>()

fun EncodePointer(Ptr: CValuesRef<*>?): COpaquePointer? = memScoped { EncodePointer(Ptr?.getPointer(this)) }

fun DecodePointer(Ptr: CPointer<*>?): COpaquePointer? = proc(procs, 41, "KERNEL32.dll", "DecodePointer").toCPointer<CFunction<(Long) -> Long>>()!!(address(Ptr)).toCPointer<COpaque>()

fun DecodePointer(Ptr: CValuesRef<*>?): COpaquePointer? = memScoped { DecodePointer(Ptr?.getPointer(this)) }

fun EncodeSystemPointer(Ptr: CPointer<*>?): COpaquePointer? = proc(procs, 42, "KERNEL32.dll", "EncodeSystemPointer").toCPointer<CFunction<(Long) -> Long>>()!!(address(Ptr)).toCPointer<COpaque>()

fun EncodeSystemPointer(Ptr: CValuesRef<*>?): COpaquePointer? = memScoped { EncodeSystemPointer(Ptr?.getPointer(this)) }

fun DecodeSystemPointer(Ptr: CPointer<*>?): COpaquePointer? = proc(procs, 43, "KERNEL32.dll", "DecodeSystemPointer").toCPointer<CFunction<(Long) -> Long>>()!!(address(Ptr)).toCPointer<COpaque>()

fun DecodeSystemPointer(Ptr: CValuesRef<*>?): COpaquePointer? = memScoped { DecodeSystemPointer(Ptr?.getPointer(this)) }

fun EncodeRemotePointer(ProcessHandle: CPointer<*>?, Ptr: CPointer<*>?, EncodedPtr: CPointer<*>?): Int = proc(procs, 44, "api-ms-win-core-util-l1-1-1.dll", "EncodeRemotePointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProcessHandle), address(Ptr), address(EncodedPtr))

fun EncodeRemotePointer(ProcessHandle: CValuesRef<*>?, Ptr: CValuesRef<*>?, EncodedPtr: CValuesRef<*>?): Int = memScoped { EncodeRemotePointer(ProcessHandle?.getPointer(this), Ptr?.getPointer(this), EncodedPtr?.getPointer(this)) }

fun DecodeRemotePointer(ProcessHandle: CPointer<*>?, Ptr: CPointer<*>?, DecodedPtr: CPointer<*>?): Int = proc(procs, 45, "api-ms-win-core-util-l1-1-1.dll", "DecodeRemotePointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProcessHandle), address(Ptr), address(DecodedPtr))

fun DecodeRemotePointer(ProcessHandle: CValuesRef<*>?, Ptr: CValuesRef<*>?, DecodedPtr: CValuesRef<*>?): Int = memScoped { DecodeRemotePointer(ProcessHandle?.getPointer(this), Ptr?.getPointer(this), DecodedPtr?.getPointer(this)) }

fun Beep(dwFreq: UInt, dwDuration: UInt): Int = proc(procs, 46, "KERNEL32.dll", "Beep").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwFreq.toInt(), dwDuration.toInt())

fun RaiseException(dwExceptionCode: UInt, dwExceptionFlags: UInt, nNumberOfArguments: UInt, lpArguments: CPointer<*>?): Unit = proc(procs, 47, "KERNEL32.dll", "RaiseException").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(dwExceptionCode.toInt(), dwExceptionFlags.toInt(), nNumberOfArguments.toInt(), address(lpArguments))

fun RaiseException(dwExceptionCode: UInt, dwExceptionFlags: UInt, nNumberOfArguments: UInt, lpArguments: CValuesRef<*>?): Unit = memScoped { RaiseException(dwExceptionCode, dwExceptionFlags, nNumberOfArguments, lpArguments?.getPointer(this)) }

fun UnhandledExceptionFilter(ExceptionInfo: CPointer<*>?): Int = proc(procs, 48, "KERNEL32.dll", "UnhandledExceptionFilter").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExceptionInfo))

fun UnhandledExceptionFilter(ExceptionInfo: CValuesRef<*>?): Int = memScoped { UnhandledExceptionFilter(ExceptionInfo?.getPointer(this)) }

fun SetUnhandledExceptionFilter(lpTopLevelExceptionFilter: CPointer<*>?): COpaquePointer? = proc(procs, 49, "KERNEL32.dll", "SetUnhandledExceptionFilter").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpTopLevelExceptionFilter)).toCPointer<COpaque>()

fun SetUnhandledExceptionFilter(lpTopLevelExceptionFilter: CValuesRef<*>?): COpaquePointer? = memScoped { SetUnhandledExceptionFilter(lpTopLevelExceptionFilter?.getPointer(this)) }

fun GetErrorMode(): UInt = proc(procs, 50, "KERNEL32.dll", "GetErrorMode").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetErrorMode(uMode: UInt): UInt = proc(procs, 51, "KERNEL32.dll", "SetErrorMode").toCPointer<CFunction<(Int) -> Int>>()!!(uMode.toInt()).toUInt()

fun AddVectoredExceptionHandler(First: UInt, Handler: CPointer<*>?): COpaquePointer? = proc(procs, 52, "KERNEL32.dll", "AddVectoredExceptionHandler").toCPointer<CFunction<(Int, Long) -> Long>>()!!(First.toInt(), address(Handler)).toCPointer<COpaque>()

fun AddVectoredExceptionHandler(First: UInt, Handler: CValuesRef<*>?): COpaquePointer? = memScoped { AddVectoredExceptionHandler(First, Handler?.getPointer(this)) }

fun RemoveVectoredExceptionHandler(Handle: CPointer<*>?): UInt = proc(procs, 53, "KERNEL32.dll", "RemoveVectoredExceptionHandler").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle)).toUInt()

fun RemoveVectoredExceptionHandler(Handle: CValuesRef<*>?): UInt = memScoped { RemoveVectoredExceptionHandler(Handle?.getPointer(this)) }

fun AddVectoredContinueHandler(First: UInt, Handler: CPointer<*>?): COpaquePointer? = proc(procs, 54, "KERNEL32.dll", "AddVectoredContinueHandler").toCPointer<CFunction<(Int, Long) -> Long>>()!!(First.toInt(), address(Handler)).toCPointer<COpaque>()

fun AddVectoredContinueHandler(First: UInt, Handler: CValuesRef<*>?): COpaquePointer? = memScoped { AddVectoredContinueHandler(First, Handler?.getPointer(this)) }

fun RemoveVectoredContinueHandler(Handle: CPointer<*>?): UInt = proc(procs, 55, "KERNEL32.dll", "RemoveVectoredContinueHandler").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle)).toUInt()

fun RemoveVectoredContinueHandler(Handle: CValuesRef<*>?): UInt = memScoped { RemoveVectoredContinueHandler(Handle?.getPointer(this)) }

fun RaiseFailFastException(pExceptionRecord: CPointer<*>?, pContextRecord: CPointer<*>?, dwFlags: UInt): Unit = proc(procs, 56, "KERNEL32.dll", "RaiseFailFastException").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(pExceptionRecord), address(pContextRecord), dwFlags.toInt())

fun RaiseFailFastException(pExceptionRecord: CValuesRef<*>?, pContextRecord: CValuesRef<*>?, dwFlags: UInt): Unit = memScoped { RaiseFailFastException(pExceptionRecord?.getPointer(this), pContextRecord?.getPointer(this), dwFlags) }

fun FatalAppExitA(uAction: UInt, lpMessageText: CPointer<*>?): Unit = proc(procs, 57, "KERNEL32.dll", "FatalAppExitA").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(uAction.toInt(), address(lpMessageText))

fun FatalAppExitA(uAction: UInt, lpMessageText: CValuesRef<*>?): Unit = memScoped { FatalAppExitA(uAction, lpMessageText?.getPointer(this)) }

fun FatalAppExitW(uAction: UInt, lpMessageText: CPointer<*>?): Unit = proc(procs, 58, "KERNEL32.dll", "FatalAppExitW").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(uAction.toInt(), address(lpMessageText))

fun FatalAppExitW(uAction: UInt, lpMessageText: CValuesRef<*>?): Unit = memScoped { FatalAppExitW(uAction, lpMessageText?.getPointer(this)) }

fun GetThreadErrorMode(): UInt = proc(procs, 59, "KERNEL32.dll", "GetThreadErrorMode").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetThreadErrorMode(dwNewMode: UInt, lpOldMode: CPointer<*>?): Int = proc(procs, 60, "KERNEL32.dll", "SetThreadErrorMode").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwNewMode.toInt(), address(lpOldMode))

fun SetThreadErrorMode(dwNewMode: UInt, lpOldMode: CValuesRef<*>?): Int = memScoped { SetThreadErrorMode(dwNewMode, lpOldMode?.getPointer(this)) }

fun TerminateProcessOnMemoryExhaustion(FailedAllocationSize: ULong): Unit = proc(procs, 61, "api-ms-win-core-errorhandling-l1-1-3.dll", "TerminateProcessOnMemoryExhaustion").toCPointer<CFunction<(Long) -> Unit>>()!!(FailedAllocationSize.toLong())

fun OpenThreadWaitChainSession(Flags: UInt, callback: CPointer<*>?): COpaquePointer? = proc(procs, 62, "ADVAPI32.dll", "OpenThreadWaitChainSession").toCPointer<CFunction<(Int, Long) -> Long>>()!!(Flags.toInt(), address(callback)).toCPointer<COpaque>()

fun OpenThreadWaitChainSession(Flags: UInt, callback: CValuesRef<*>?): COpaquePointer? = memScoped { OpenThreadWaitChainSession(Flags, callback?.getPointer(this)) }

fun CloseThreadWaitChainSession(WctHandle: CPointer<*>?): Unit = proc(procs, 63, "ADVAPI32.dll", "CloseThreadWaitChainSession").toCPointer<CFunction<(Long) -> Unit>>()!!(address(WctHandle))

fun CloseThreadWaitChainSession(WctHandle: CValuesRef<*>?): Unit = memScoped { CloseThreadWaitChainSession(WctHandle?.getPointer(this)) }

fun GetThreadWaitChain(WctHandle: CPointer<*>?, Context: ULong, Flags: UInt, ThreadId: UInt, NodeCount: CPointer<*>?, NodeInfoArray: CPointer<*>?, IsCycle: CPointer<*>?): Int = proc(procs, 64, "ADVAPI32.dll", "GetThreadWaitChain").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(WctHandle), Context.toLong(), Flags.toInt(), ThreadId.toInt(), address(NodeCount), address(NodeInfoArray), address(IsCycle))

fun GetThreadWaitChain(WctHandle: CValuesRef<*>?, Context: ULong, Flags: UInt, ThreadId: UInt, NodeCount: CValuesRef<*>?, NodeInfoArray: CValuesRef<*>?, IsCycle: CValuesRef<*>?): Int = memScoped { GetThreadWaitChain(WctHandle?.getPointer(this), Context, Flags, ThreadId, NodeCount?.getPointer(this), NodeInfoArray?.getPointer(this), IsCycle?.getPointer(this)) }

fun RegisterWaitChainCOMCallback(CallStateCallback: CPointer<*>?, ActivationStateCallback: CPointer<*>?): Unit = proc(procs, 65, "ADVAPI32.dll", "RegisterWaitChainCOMCallback").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(CallStateCallback), address(ActivationStateCallback))

fun RegisterWaitChainCOMCallback(CallStateCallback: CValuesRef<*>?, ActivationStateCallback: CValuesRef<*>?): Unit = memScoped { RegisterWaitChainCOMCallback(CallStateCallback?.getPointer(this), ActivationStateCallback?.getPointer(this)) }

fun MiniDumpWriteDump(hProcess: CPointer<*>?, ProcessId: UInt, hFile: CPointer<*>?, DumpType: Int, ExceptionParam: CPointer<*>?, UserStreamParam: CPointer<*>?, CallbackParam: CPointer<*>?): Int = proc(procs, 66, "dbghelp.dll", "MiniDumpWriteDump").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hProcess), ProcessId.toInt(), address(hFile), DumpType, address(ExceptionParam), address(UserStreamParam), address(CallbackParam))

fun MiniDumpWriteDump(hProcess: CValuesRef<*>?, ProcessId: UInt, hFile: CValuesRef<*>?, DumpType: Int, ExceptionParam: CValuesRef<*>?, UserStreamParam: CValuesRef<*>?, CallbackParam: CValuesRef<*>?): Int = memScoped { MiniDumpWriteDump(hProcess?.getPointer(this), ProcessId, hFile?.getPointer(this), DumpType, ExceptionParam?.getPointer(this), UserStreamParam?.getPointer(this), CallbackParam?.getPointer(this)) }

fun MiniDumpReadDumpStream(BaseOfDump: CPointer<*>?, StreamNumber: UInt, Dir: CPointer<*>?, StreamPointer: CPointer<*>?, StreamSize: CPointer<*>?): Int = proc(procs, 67, "dbghelp.dll", "MiniDumpReadDumpStream").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(BaseOfDump), StreamNumber.toInt(), address(Dir), address(StreamPointer), address(StreamSize))

fun MiniDumpReadDumpStream(BaseOfDump: CValuesRef<*>?, StreamNumber: UInt, Dir: CValuesRef<*>?, StreamPointer: CValuesRef<*>?, StreamSize: CValuesRef<*>?): Int = memScoped { MiniDumpReadDumpStream(BaseOfDump?.getPointer(this), StreamNumber, Dir?.getPointer(this), StreamPointer?.getPointer(this), StreamSize?.getPointer(this)) }

fun BindImage(ImageName: CPointer<*>?, DllPath: CPointer<*>?, SymbolPath: CPointer<*>?): Int = proc(procs, 68, "imagehlp.dll", "BindImage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ImageName), address(DllPath), address(SymbolPath))

fun BindImage(ImageName: CValuesRef<*>?, DllPath: CValuesRef<*>?, SymbolPath: CValuesRef<*>?): Int = memScoped { BindImage(ImageName?.getPointer(this), DllPath?.getPointer(this), SymbolPath?.getPointer(this)) }

fun BindImageEx(Flags: UInt, ImageName: CPointer<*>?, DllPath: CPointer<*>?, SymbolPath: CPointer<*>?, StatusRoutine: CPointer<*>?): Int = proc(procs, 69, "imagehlp.dll", "BindImageEx").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(ImageName), address(DllPath), address(SymbolPath), address(StatusRoutine))

fun BindImageEx(Flags: UInt, ImageName: CValuesRef<*>?, DllPath: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, StatusRoutine: CValuesRef<*>?): Int = memScoped { BindImageEx(Flags, ImageName?.getPointer(this), DllPath?.getPointer(this), SymbolPath?.getPointer(this), StatusRoutine?.getPointer(this)) }

fun ReBaseImage(CurrentImageName: CPointer<*>?, SymbolPath: CPointer<*>?, fReBase: Int, fRebaseSysfileOk: Int, fGoingDown: Int, CheckImageSize: UInt, OldImageSize: CPointer<*>?, OldImageBase: CPointer<*>?, NewImageSize: CPointer<*>?, NewImageBase: CPointer<*>?, TimeStamp: UInt): Int = proc(procs, 70, "imagehlp.dll", "ReBaseImage").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(CurrentImageName), address(SymbolPath), fReBase, fRebaseSysfileOk, fGoingDown, CheckImageSize.toInt(), address(OldImageSize), address(OldImageBase), address(NewImageSize), address(NewImageBase), TimeStamp.toInt())

fun ReBaseImage(CurrentImageName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, fReBase: Int, fRebaseSysfileOk: Int, fGoingDown: Int, CheckImageSize: UInt, OldImageSize: CValuesRef<*>?, OldImageBase: CValuesRef<*>?, NewImageSize: CValuesRef<*>?, NewImageBase: CValuesRef<*>?, TimeStamp: UInt): Int = memScoped { ReBaseImage(CurrentImageName?.getPointer(this), SymbolPath?.getPointer(this), fReBase, fRebaseSysfileOk, fGoingDown, CheckImageSize, OldImageSize?.getPointer(this), OldImageBase?.getPointer(this), NewImageSize?.getPointer(this), NewImageBase?.getPointer(this), TimeStamp) }

fun ReBaseImage64(CurrentImageName: CPointer<*>?, SymbolPath: CPointer<*>?, fReBase: Int, fRebaseSysfileOk: Int, fGoingDown: Int, CheckImageSize: UInt, OldImageSize: CPointer<*>?, OldImageBase: CPointer<*>?, NewImageSize: CPointer<*>?, NewImageBase: CPointer<*>?, TimeStamp: UInt): Int = proc(procs, 71, "imagehlp.dll", "ReBaseImage64").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(CurrentImageName), address(SymbolPath), fReBase, fRebaseSysfileOk, fGoingDown, CheckImageSize.toInt(), address(OldImageSize), address(OldImageBase), address(NewImageSize), address(NewImageBase), TimeStamp.toInt())

fun ReBaseImage64(CurrentImageName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, fReBase: Int, fRebaseSysfileOk: Int, fGoingDown: Int, CheckImageSize: UInt, OldImageSize: CValuesRef<*>?, OldImageBase: CValuesRef<*>?, NewImageSize: CValuesRef<*>?, NewImageBase: CValuesRef<*>?, TimeStamp: UInt): Int = memScoped { ReBaseImage64(CurrentImageName?.getPointer(this), SymbolPath?.getPointer(this), fReBase, fRebaseSysfileOk, fGoingDown, CheckImageSize, OldImageSize?.getPointer(this), OldImageBase?.getPointer(this), NewImageSize?.getPointer(this), NewImageBase?.getPointer(this), TimeStamp) }

fun MapFileAndCheckSumA(Filename: CPointer<*>?, HeaderSum: CPointer<*>?, CheckSum: CPointer<*>?): UInt = proc(procs, 72, "imagehlp.dll", "MapFileAndCheckSumA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Filename), address(HeaderSum), address(CheckSum)).toUInt()

fun MapFileAndCheckSumA(Filename: CValuesRef<*>?, HeaderSum: CValuesRef<*>?, CheckSum: CValuesRef<*>?): UInt = memScoped { MapFileAndCheckSumA(Filename?.getPointer(this), HeaderSum?.getPointer(this), CheckSum?.getPointer(this)) }

fun MapFileAndCheckSumW(Filename: CPointer<*>?, HeaderSum: CPointer<*>?, CheckSum: CPointer<*>?): UInt = proc(procs, 73, "imagehlp.dll", "MapFileAndCheckSumW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Filename), address(HeaderSum), address(CheckSum)).toUInt()

fun MapFileAndCheckSumW(Filename: CValuesRef<*>?, HeaderSum: CValuesRef<*>?, CheckSum: CValuesRef<*>?): UInt = memScoped { MapFileAndCheckSumW(Filename?.getPointer(this), HeaderSum?.getPointer(this), CheckSum?.getPointer(this)) }

fun GetImageUnusedHeaderBytes(LoadedImage: CPointer<*>?, SizeUnusedHeaderBytes: CPointer<*>?): UInt = proc(procs, 74, "imagehlp.dll", "GetImageUnusedHeaderBytes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LoadedImage), address(SizeUnusedHeaderBytes)).toUInt()

fun GetImageUnusedHeaderBytes(LoadedImage: CValuesRef<*>?, SizeUnusedHeaderBytes: CValuesRef<*>?): UInt = memScoped { GetImageUnusedHeaderBytes(LoadedImage?.getPointer(this), SizeUnusedHeaderBytes?.getPointer(this)) }

fun ImageGetDigestStream(FileHandle: CPointer<*>?, DigestLevel: UInt, DigestFunction: CPointer<*>?, DigestHandle: CPointer<*>?): Int = proc(procs, 75, "imagehlp.dll", "ImageGetDigestStream").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(FileHandle), DigestLevel.toInt(), address(DigestFunction), address(DigestHandle))

fun ImageGetDigestStream(FileHandle: CValuesRef<*>?, DigestLevel: UInt, DigestFunction: CValuesRef<*>?, DigestHandle: CValuesRef<*>?): Int = memScoped { ImageGetDigestStream(FileHandle?.getPointer(this), DigestLevel, DigestFunction?.getPointer(this), DigestHandle?.getPointer(this)) }

fun ImageAddCertificate(FileHandle: CPointer<*>?, Certificate: CPointer<*>?, Index: CPointer<*>?): Int = proc(procs, 76, "imagehlp.dll", "ImageAddCertificate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileHandle), address(Certificate), address(Index))

fun ImageAddCertificate(FileHandle: CValuesRef<*>?, Certificate: CValuesRef<*>?, Index: CValuesRef<*>?): Int = memScoped { ImageAddCertificate(FileHandle?.getPointer(this), Certificate?.getPointer(this), Index?.getPointer(this)) }

fun ImageRemoveCertificate(FileHandle: CPointer<*>?, Index: UInt): Int = proc(procs, 77, "imagehlp.dll", "ImageRemoveCertificate").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(FileHandle), Index.toInt())

fun ImageRemoveCertificate(FileHandle: CValuesRef<*>?, Index: UInt): Int = memScoped { ImageRemoveCertificate(FileHandle?.getPointer(this), Index) }

fun ImageEnumerateCertificates(FileHandle: CPointer<*>?, TypeFilter: UShort, CertificateCount: CPointer<*>?, Indices: CPointer<*>?, IndexCount: UInt): Int = proc(procs, 78, "imagehlp.dll", "ImageEnumerateCertificates").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(FileHandle), TypeFilter.toInt(), address(CertificateCount), address(Indices), IndexCount.toInt())

fun ImageEnumerateCertificates(FileHandle: CValuesRef<*>?, TypeFilter: UShort, CertificateCount: CValuesRef<*>?, Indices: CValuesRef<*>?, IndexCount: UInt): Int = memScoped { ImageEnumerateCertificates(FileHandle?.getPointer(this), TypeFilter, CertificateCount?.getPointer(this), Indices?.getPointer(this), IndexCount) }

fun ImageGetCertificateData(FileHandle: CPointer<*>?, CertificateIndex: UInt, Certificate: CPointer<*>?, RequiredLength: CPointer<*>?): Int = proc(procs, 79, "imagehlp.dll", "ImageGetCertificateData").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(FileHandle), CertificateIndex.toInt(), address(Certificate), address(RequiredLength))

fun ImageGetCertificateData(FileHandle: CValuesRef<*>?, CertificateIndex: UInt, Certificate: CValuesRef<*>?, RequiredLength: CValuesRef<*>?): Int = memScoped { ImageGetCertificateData(FileHandle?.getPointer(this), CertificateIndex, Certificate?.getPointer(this), RequiredLength?.getPointer(this)) }

fun ImageGetCertificateHeader(FileHandle: CPointer<*>?, CertificateIndex: UInt, Certificateheader: CPointer<*>?): Int = proc(procs, 80, "imagehlp.dll", "ImageGetCertificateHeader").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FileHandle), CertificateIndex.toInt(), address(Certificateheader))

fun ImageGetCertificateHeader(FileHandle: CValuesRef<*>?, CertificateIndex: UInt, Certificateheader: CValuesRef<*>?): Int = memScoped { ImageGetCertificateHeader(FileHandle?.getPointer(this), CertificateIndex, Certificateheader?.getPointer(this)) }

fun ImageLoad(DllName: CPointer<*>?, DllPath: CPointer<*>?): COpaquePointer? = proc(procs, 81, "imagehlp.dll", "ImageLoad").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(DllName), address(DllPath)).toCPointer<COpaque>()

fun ImageLoad(DllName: CValuesRef<*>?, DllPath: CValuesRef<*>?): COpaquePointer? = memScoped { ImageLoad(DllName?.getPointer(this), DllPath?.getPointer(this)) }

fun ImageUnload(LoadedImage: CPointer<*>?): Int = proc(procs, 82, "imagehlp.dll", "ImageUnload").toCPointer<CFunction<(Long) -> Int>>()!!(address(LoadedImage))

fun ImageUnload(LoadedImage: CValuesRef<*>?): Int = memScoped { ImageUnload(LoadedImage?.getPointer(this)) }

fun MapAndLoad(ImageName: CPointer<*>?, DllPath: CPointer<*>?, LoadedImage: CPointer<*>?, DotDll: Int, ReadOnly: Int): Int = proc(procs, 83, "imagehlp.dll", "MapAndLoad").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(ImageName), address(DllPath), address(LoadedImage), DotDll, ReadOnly)

fun MapAndLoad(ImageName: CValuesRef<*>?, DllPath: CValuesRef<*>?, LoadedImage: CValuesRef<*>?, DotDll: Int, ReadOnly: Int): Int = memScoped { MapAndLoad(ImageName?.getPointer(this), DllPath?.getPointer(this), LoadedImage?.getPointer(this), DotDll, ReadOnly) }

fun UnMapAndLoad(LoadedImage: CPointer<*>?): Int = proc(procs, 84, "imagehlp.dll", "UnMapAndLoad").toCPointer<CFunction<(Long) -> Int>>()!!(address(LoadedImage))

fun UnMapAndLoad(LoadedImage: CValuesRef<*>?): Int = memScoped { UnMapAndLoad(LoadedImage?.getPointer(this)) }

fun TouchFileTimes(FileHandle: CPointer<*>?, pSystemTime: CPointer<*>?): Int = proc(procs, 85, "imagehlp.dll", "TouchFileTimes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FileHandle), address(pSystemTime))

fun TouchFileTimes(FileHandle: CValuesRef<*>?, pSystemTime: CValuesRef<*>?): Int = memScoped { TouchFileTimes(FileHandle?.getPointer(this), pSystemTime?.getPointer(this)) }

fun UpdateDebugInfoFile(ImageFileName: CPointer<*>?, SymbolPath: CPointer<*>?, DebugFilePath: CPointer<*>?, NtHeaders: CPointer<*>?): Int = proc(procs, 86, "imagehlp.dll", "UpdateDebugInfoFile").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ImageFileName), address(SymbolPath), address(DebugFilePath), address(NtHeaders))

fun UpdateDebugInfoFile(ImageFileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, NtHeaders: CValuesRef<*>?): Int = memScoped { UpdateDebugInfoFile(ImageFileName?.getPointer(this), SymbolPath?.getPointer(this), DebugFilePath?.getPointer(this), NtHeaders?.getPointer(this)) }

fun UpdateDebugInfoFileEx(ImageFileName: CPointer<*>?, SymbolPath: CPointer<*>?, DebugFilePath: CPointer<*>?, NtHeaders: CPointer<*>?, OldCheckSum: UInt): Int = proc(procs, 87, "imagehlp.dll", "UpdateDebugInfoFileEx").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(ImageFileName), address(SymbolPath), address(DebugFilePath), address(NtHeaders), OldCheckSum.toInt())

fun UpdateDebugInfoFileEx(ImageFileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, NtHeaders: CValuesRef<*>?, OldCheckSum: UInt): Int = memScoped { UpdateDebugInfoFileEx(ImageFileName?.getPointer(this), SymbolPath?.getPointer(this), DebugFilePath?.getPointer(this), NtHeaders?.getPointer(this), OldCheckSum) }

fun SymFindDebugInfoFile(hProcess: CPointer<*>?, FileName: CPointer<*>?, DebugFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 88, "dbghelp.dll", "SymFindDebugInfoFile").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(FileName), address(DebugFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun SymFindDebugInfoFile(hProcess: CValuesRef<*>?, FileName: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { SymFindDebugInfoFile(hProcess?.getPointer(this), FileName?.getPointer(this), DebugFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun SymFindDebugInfoFileW(hProcess: CPointer<*>?, FileName: CPointer<*>?, DebugFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 89, "dbghelp.dll", "SymFindDebugInfoFileW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(FileName), address(DebugFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun SymFindDebugInfoFileW(hProcess: CValuesRef<*>?, FileName: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { SymFindDebugInfoFileW(hProcess?.getPointer(this), FileName?.getPointer(this), DebugFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun FindDebugInfoFile(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, DebugFilePath: CPointer<*>?): COpaquePointer? = proc(procs, 90, "dbghelp.dll", "FindDebugInfoFile").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(DebugFilePath)).toCPointer<COpaque>()

fun FindDebugInfoFile(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?): COpaquePointer? = memScoped { FindDebugInfoFile(FileName?.getPointer(this), SymbolPath?.getPointer(this), DebugFilePath?.getPointer(this)) }

fun FindDebugInfoFileEx(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, DebugFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 91, "dbghelp.dll", "FindDebugInfoFileEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(DebugFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun FindDebugInfoFileEx(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { FindDebugInfoFileEx(FileName?.getPointer(this), SymbolPath?.getPointer(this), DebugFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun FindDebugInfoFileExW(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, DebugFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 92, "dbghelp.dll", "FindDebugInfoFileExW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(DebugFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun FindDebugInfoFileExW(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, DebugFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { FindDebugInfoFileExW(FileName?.getPointer(this), SymbolPath?.getPointer(this), DebugFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun SymFindFileInPath(hprocess: CPointer<*>?, SearchPathA: CPointer<*>?, FileName: CPointer<*>?, id: CPointer<*>?, two: UInt, three: UInt, flags: UInt, FoundFile: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 93, "dbghelp.dll", "SymFindFileInPath").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(hprocess), address(SearchPathA), address(FileName), address(id), two.toInt(), three.toInt(), flags.toInt(), address(FoundFile), address(callback), address(context))

fun SymFindFileInPath(hprocess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, FileName: CValuesRef<*>?, id: CValuesRef<*>?, two: UInt, three: UInt, flags: UInt, FoundFile: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { SymFindFileInPath(hprocess?.getPointer(this), SearchPathA?.getPointer(this), FileName?.getPointer(this), id?.getPointer(this), two, three, flags, FoundFile?.getPointer(this), callback?.getPointer(this), context?.getPointer(this)) }

fun SymFindFileInPathW(hprocess: CPointer<*>?, SearchPathA: CPointer<*>?, FileName: CPointer<*>?, id: CPointer<*>?, two: UInt, three: UInt, flags: UInt, FoundFile: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 94, "dbghelp.dll", "SymFindFileInPathW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(hprocess), address(SearchPathA), address(FileName), address(id), two.toInt(), three.toInt(), flags.toInt(), address(FoundFile), address(callback), address(context))

fun SymFindFileInPathW(hprocess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, FileName: CValuesRef<*>?, id: CValuesRef<*>?, two: UInt, three: UInt, flags: UInt, FoundFile: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { SymFindFileInPathW(hprocess?.getPointer(this), SearchPathA?.getPointer(this), FileName?.getPointer(this), id?.getPointer(this), two, three, flags, FoundFile?.getPointer(this), callback?.getPointer(this), context?.getPointer(this)) }

fun SymFindExecutableImage(hProcess: CPointer<*>?, FileName: CPointer<*>?, ImageFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 95, "dbghelp.dll", "SymFindExecutableImage").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(FileName), address(ImageFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun SymFindExecutableImage(hProcess: CValuesRef<*>?, FileName: CValuesRef<*>?, ImageFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { SymFindExecutableImage(hProcess?.getPointer(this), FileName?.getPointer(this), ImageFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun SymFindExecutableImageW(hProcess: CPointer<*>?, FileName: CPointer<*>?, ImageFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 96, "dbghelp.dll", "SymFindExecutableImageW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(FileName), address(ImageFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun SymFindExecutableImageW(hProcess: CValuesRef<*>?, FileName: CValuesRef<*>?, ImageFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { SymFindExecutableImageW(hProcess?.getPointer(this), FileName?.getPointer(this), ImageFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun FindExecutableImage(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, ImageFilePath: CPointer<*>?): COpaquePointer? = proc(procs, 97, "dbghelp.dll", "FindExecutableImage").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(ImageFilePath)).toCPointer<COpaque>()

fun FindExecutableImage(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, ImageFilePath: CValuesRef<*>?): COpaquePointer? = memScoped { FindExecutableImage(FileName?.getPointer(this), SymbolPath?.getPointer(this), ImageFilePath?.getPointer(this)) }

fun FindExecutableImageEx(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, ImageFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 98, "dbghelp.dll", "FindExecutableImageEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(ImageFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun FindExecutableImageEx(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, ImageFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { FindExecutableImageEx(FileName?.getPointer(this), SymbolPath?.getPointer(this), ImageFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun FindExecutableImageExW(FileName: CPointer<*>?, SymbolPath: CPointer<*>?, ImageFilePath: CPointer<*>?, Callback: CPointer<*>?, CallerData: CPointer<*>?): COpaquePointer? = proc(procs, 99, "dbghelp.dll", "FindExecutableImageExW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(FileName), address(SymbolPath), address(ImageFilePath), address(Callback), address(CallerData)).toCPointer<COpaque>()

fun FindExecutableImageExW(FileName: CValuesRef<*>?, SymbolPath: CValuesRef<*>?, ImageFilePath: CValuesRef<*>?, Callback: CValuesRef<*>?, CallerData: CValuesRef<*>?): COpaquePointer? = memScoped { FindExecutableImageExW(FileName?.getPointer(this), SymbolPath?.getPointer(this), ImageFilePath?.getPointer(this), Callback?.getPointer(this), CallerData?.getPointer(this)) }

fun ImageDirectoryEntryToDataEx(Base: CPointer<*>?, MappedAsImage: UByte, DirectoryEntry: UShort, Size: CPointer<*>?, FoundHeader: CPointer<*>?): COpaquePointer? = proc(procs, 100, "dbghelp.dll", "ImageDirectoryEntryToDataEx").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(Base), MappedAsImage.toInt(), DirectoryEntry.toInt(), address(Size), address(FoundHeader)).toCPointer<COpaque>()

fun ImageDirectoryEntryToDataEx(Base: CValuesRef<*>?, MappedAsImage: UByte, DirectoryEntry: UShort, Size: CValuesRef<*>?, FoundHeader: CValuesRef<*>?): COpaquePointer? = memScoped { ImageDirectoryEntryToDataEx(Base?.getPointer(this), MappedAsImage, DirectoryEntry, Size?.getPointer(this), FoundHeader?.getPointer(this)) }

fun ImageDirectoryEntryToData(Base: CPointer<*>?, MappedAsImage: UByte, DirectoryEntry: UShort, Size: CPointer<*>?): COpaquePointer? = proc(procs, 101, "dbghelp.dll", "ImageDirectoryEntryToData").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(Base), MappedAsImage.toInt(), DirectoryEntry.toInt(), address(Size)).toCPointer<COpaque>()

fun ImageDirectoryEntryToData(Base: CValuesRef<*>?, MappedAsImage: UByte, DirectoryEntry: UShort, Size: CValuesRef<*>?): COpaquePointer? = memScoped { ImageDirectoryEntryToData(Base?.getPointer(this), MappedAsImage, DirectoryEntry, Size?.getPointer(this)) }

fun SearchTreeForFile(RootPath: CPointer<*>?, InputPathName: CPointer<*>?, OutputPathBuffer: CPointer<*>?): Int = proc(procs, 102, "dbghelp.dll", "SearchTreeForFile").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RootPath), address(InputPathName), address(OutputPathBuffer))

fun SearchTreeForFile(RootPath: CValuesRef<*>?, InputPathName: CValuesRef<*>?, OutputPathBuffer: CValuesRef<*>?): Int = memScoped { SearchTreeForFile(RootPath?.getPointer(this), InputPathName?.getPointer(this), OutputPathBuffer?.getPointer(this)) }

fun SearchTreeForFileW(RootPath: CPointer<*>?, InputPathName: CPointer<*>?, OutputPathBuffer: CPointer<*>?): Int = proc(procs, 103, "dbghelp.dll", "SearchTreeForFileW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RootPath), address(InputPathName), address(OutputPathBuffer))

fun SearchTreeForFileW(RootPath: CValuesRef<*>?, InputPathName: CValuesRef<*>?, OutputPathBuffer: CValuesRef<*>?): Int = memScoped { SearchTreeForFileW(RootPath?.getPointer(this), InputPathName?.getPointer(this), OutputPathBuffer?.getPointer(this)) }

fun EnumDirTree(hProcess: CPointer<*>?, RootPath: CPointer<*>?, InputPathName: CPointer<*>?, OutputPathBuffer: CPointer<*>?, cb: CPointer<*>?, data: CPointer<*>?): Int = proc(procs, 104, "dbghelp.dll", "EnumDirTree").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(RootPath), address(InputPathName), address(OutputPathBuffer), address(cb), address(data))

fun EnumDirTree(hProcess: CValuesRef<*>?, RootPath: CValuesRef<*>?, InputPathName: CValuesRef<*>?, OutputPathBuffer: CValuesRef<*>?, cb: CValuesRef<*>?, data: CValuesRef<*>?): Int = memScoped { EnumDirTree(hProcess?.getPointer(this), RootPath?.getPointer(this), InputPathName?.getPointer(this), OutputPathBuffer?.getPointer(this), cb?.getPointer(this), data?.getPointer(this)) }

fun EnumDirTreeW(hProcess: CPointer<*>?, RootPath: CPointer<*>?, InputPathName: CPointer<*>?, OutputPathBuffer: CPointer<*>?, cb: CPointer<*>?, data: CPointer<*>?): Int = proc(procs, 105, "dbghelp.dll", "EnumDirTreeW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(RootPath), address(InputPathName), address(OutputPathBuffer), address(cb), address(data))

fun EnumDirTreeW(hProcess: CValuesRef<*>?, RootPath: CValuesRef<*>?, InputPathName: CValuesRef<*>?, OutputPathBuffer: CValuesRef<*>?, cb: CValuesRef<*>?, data: CValuesRef<*>?): Int = memScoped { EnumDirTreeW(hProcess?.getPointer(this), RootPath?.getPointer(this), InputPathName?.getPointer(this), OutputPathBuffer?.getPointer(this), cb?.getPointer(this), data?.getPointer(this)) }

fun MakeSureDirectoryPathExists(DirPath: CPointer<*>?): Int = proc(procs, 106, "dbghelp.dll", "MakeSureDirectoryPathExists").toCPointer<CFunction<(Long) -> Int>>()!!(address(DirPath))

fun MakeSureDirectoryPathExists(DirPath: CValuesRef<*>?): Int = memScoped { MakeSureDirectoryPathExists(DirPath?.getPointer(this)) }

fun UnDecorateSymbolName(name: CPointer<*>?, outputString: CPointer<*>?, maxStringLength: UInt, flags: UInt): UInt = proc(procs, 107, "dbghelp.dll", "UnDecorateSymbolName").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(name), address(outputString), maxStringLength.toInt(), flags.toInt()).toUInt()

fun UnDecorateSymbolName(name: CValuesRef<*>?, outputString: CValuesRef<*>?, maxStringLength: UInt, flags: UInt): UInt = memScoped { UnDecorateSymbolName(name?.getPointer(this), outputString?.getPointer(this), maxStringLength, flags) }

fun UnDecorateSymbolNameW(name: CPointer<*>?, outputString: CPointer<*>?, maxStringLength: UInt, flags: UInt): UInt = proc(procs, 108, "dbghelp.dll", "UnDecorateSymbolNameW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(name), address(outputString), maxStringLength.toInt(), flags.toInt()).toUInt()

fun UnDecorateSymbolNameW(name: CValuesRef<*>?, outputString: CValuesRef<*>?, maxStringLength: UInt, flags: UInt): UInt = memScoped { UnDecorateSymbolNameW(name?.getPointer(this), outputString?.getPointer(this), maxStringLength, flags) }

fun StackWalk64(MachineType: UInt, hProcess: CPointer<*>?, hThread: CPointer<*>?, StackFrame: CPointer<*>?, ContextRecord: CPointer<*>?, ReadMemoryRoutine: CPointer<*>?, FunctionTableAccessRoutine: CPointer<*>?, GetModuleBaseRoutine: CPointer<*>?, TranslateAddress: CPointer<*>?): Int = proc(procs, 109, "dbghelp.dll", "StackWalk64").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(MachineType.toInt(), address(hProcess), address(hThread), address(StackFrame), address(ContextRecord), address(ReadMemoryRoutine), address(FunctionTableAccessRoutine), address(GetModuleBaseRoutine), address(TranslateAddress))

fun StackWalk64(MachineType: UInt, hProcess: CValuesRef<*>?, hThread: CValuesRef<*>?, StackFrame: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, ReadMemoryRoutine: CValuesRef<*>?, FunctionTableAccessRoutine: CValuesRef<*>?, GetModuleBaseRoutine: CValuesRef<*>?, TranslateAddress: CValuesRef<*>?): Int = memScoped { StackWalk64(MachineType, hProcess?.getPointer(this), hThread?.getPointer(this), StackFrame?.getPointer(this), ContextRecord?.getPointer(this), ReadMemoryRoutine?.getPointer(this), FunctionTableAccessRoutine?.getPointer(this), GetModuleBaseRoutine?.getPointer(this), TranslateAddress?.getPointer(this)) }

fun StackWalkEx(MachineType: UInt, hProcess: CPointer<*>?, hThread: CPointer<*>?, StackFrame: CPointer<*>?, ContextRecord: CPointer<*>?, ReadMemoryRoutine: CPointer<*>?, FunctionTableAccessRoutine: CPointer<*>?, GetModuleBaseRoutine: CPointer<*>?, TranslateAddress: CPointer<*>?, Flags: UInt): Int = proc(procs, 110, "dbghelp.dll", "StackWalkEx").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(MachineType.toInt(), address(hProcess), address(hThread), address(StackFrame), address(ContextRecord), address(ReadMemoryRoutine), address(FunctionTableAccessRoutine), address(GetModuleBaseRoutine), address(TranslateAddress), Flags.toInt())

fun StackWalkEx(MachineType: UInt, hProcess: CValuesRef<*>?, hThread: CValuesRef<*>?, StackFrame: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, ReadMemoryRoutine: CValuesRef<*>?, FunctionTableAccessRoutine: CValuesRef<*>?, GetModuleBaseRoutine: CValuesRef<*>?, TranslateAddress: CValuesRef<*>?, Flags: UInt): Int = memScoped { StackWalkEx(MachineType, hProcess?.getPointer(this), hThread?.getPointer(this), StackFrame?.getPointer(this), ContextRecord?.getPointer(this), ReadMemoryRoutine?.getPointer(this), FunctionTableAccessRoutine?.getPointer(this), GetModuleBaseRoutine?.getPointer(this), TranslateAddress?.getPointer(this), Flags) }

fun StackWalk2(MachineType: UInt, hProcess: CPointer<*>?, hThread: CPointer<*>?, StackFrame: CPointer<*>?, ContextRecord: CPointer<*>?, ReadMemoryRoutine: CPointer<*>?, FunctionTableAccessRoutine: CPointer<*>?, GetModuleBaseRoutine: CPointer<*>?, TranslateAddress: CPointer<*>?, GetTargetAttributeValue: CPointer<*>?, Flags: UInt): Int = proc(procs, 111, "dbghelp.dll", "StackWalk2").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(MachineType.toInt(), address(hProcess), address(hThread), address(StackFrame), address(ContextRecord), address(ReadMemoryRoutine), address(FunctionTableAccessRoutine), address(GetModuleBaseRoutine), address(TranslateAddress), address(GetTargetAttributeValue), Flags.toInt())

fun StackWalk2(MachineType: UInt, hProcess: CValuesRef<*>?, hThread: CValuesRef<*>?, StackFrame: CValuesRef<*>?, ContextRecord: CValuesRef<*>?, ReadMemoryRoutine: CValuesRef<*>?, FunctionTableAccessRoutine: CValuesRef<*>?, GetModuleBaseRoutine: CValuesRef<*>?, TranslateAddress: CValuesRef<*>?, GetTargetAttributeValue: CValuesRef<*>?, Flags: UInt): Int = memScoped { StackWalk2(MachineType, hProcess?.getPointer(this), hThread?.getPointer(this), StackFrame?.getPointer(this), ContextRecord?.getPointer(this), ReadMemoryRoutine?.getPointer(this), FunctionTableAccessRoutine?.getPointer(this), GetModuleBaseRoutine?.getPointer(this), TranslateAddress?.getPointer(this), GetTargetAttributeValue?.getPointer(this), Flags) }

fun ImagehlpApiVersion(): COpaquePointer? = proc(procs, 112, "dbghelp.dll", "ImagehlpApiVersion").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ImagehlpApiVersionEx(AppVersion: CPointer<*>?): COpaquePointer? = proc(procs, 113, "dbghelp.dll", "ImagehlpApiVersionEx").toCPointer<CFunction<(Long) -> Long>>()!!(address(AppVersion)).toCPointer<COpaque>()

fun ImagehlpApiVersionEx(AppVersion: CValuesRef<*>?): COpaquePointer? = memScoped { ImagehlpApiVersionEx(AppVersion?.getPointer(this)) }

fun GetTimestampForLoadedLibrary(Module: CPointer<*>?): UInt = proc(procs, 114, "dbghelp.dll", "GetTimestampForLoadedLibrary").toCPointer<CFunction<(Long) -> Int>>()!!(address(Module)).toUInt()

fun GetTimestampForLoadedLibrary(Module: CValuesRef<*>?): UInt = memScoped { GetTimestampForLoadedLibrary(Module?.getPointer(this)) }

fun SymSetParentWindow(hwnd: CPointer<*>?): Int = proc(procs, 115, "dbghelp.dll", "SymSetParentWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun SymSetParentWindow(hwnd: CValuesRef<*>?): Int = memScoped { SymSetParentWindow(hwnd?.getPointer(this)) }

fun SymGetParentWindow(pHwnd: CPointer<*>?): Int = proc(procs, 116, "dbghelp.dll", "SymGetParentWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(pHwnd))

fun SymGetParentWindow(pHwnd: CValuesRef<*>?): Int = memScoped { SymGetParentWindow(pHwnd?.getPointer(this)) }

fun SymSetHomeDirectory(hProcess: CPointer<*>?, dir: CPointer<*>?): COpaquePointer? = proc(procs, 117, "dbghelp.dll", "SymSetHomeDirectory").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hProcess), address(dir)).toCPointer<COpaque>()

fun SymSetHomeDirectory(hProcess: CValuesRef<*>?, dir: CValuesRef<*>?): COpaquePointer? = memScoped { SymSetHomeDirectory(hProcess?.getPointer(this), dir?.getPointer(this)) }

fun SymSetHomeDirectoryW(hProcess: CPointer<*>?, dir: CPointer<*>?): COpaquePointer? = proc(procs, 118, "dbghelp.dll", "SymSetHomeDirectoryW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hProcess), address(dir)).toCPointer<COpaque>()

fun SymSetHomeDirectoryW(hProcess: CValuesRef<*>?, dir: CValuesRef<*>?): COpaquePointer? = memScoped { SymSetHomeDirectoryW(hProcess?.getPointer(this), dir?.getPointer(this)) }

fun SymGetHomeDirectory(type: UInt, dir: CPointer<*>?, size: ULong): COpaquePointer? = proc(procs, 119, "dbghelp.dll", "SymGetHomeDirectory").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(type.toInt(), address(dir), size.toLong()).toCPointer<COpaque>()

fun SymGetHomeDirectory(type: UInt, dir: CValuesRef<*>?, size: ULong): COpaquePointer? = memScoped { SymGetHomeDirectory(type, dir?.getPointer(this), size) }

fun SymGetHomeDirectoryW(type: UInt, dir: CPointer<*>?, size: ULong): COpaquePointer? = proc(procs, 120, "dbghelp.dll", "SymGetHomeDirectoryW").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(type.toInt(), address(dir), size.toLong()).toCPointer<COpaque>()

fun SymGetHomeDirectoryW(type: UInt, dir: CValuesRef<*>?, size: ULong): COpaquePointer? = memScoped { SymGetHomeDirectoryW(type, dir?.getPointer(this), size) }

fun SymGetOmaps(hProcess: CPointer<*>?, BaseOfDll: ULong, OmapTo: CPointer<*>?, cOmapTo: CPointer<*>?, OmapFrom: CPointer<*>?, cOmapFrom: CPointer<*>?): Int = proc(procs, 121, "dbghelp.dll", "SymGetOmaps").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(OmapTo), address(cOmapTo), address(OmapFrom), address(cOmapFrom))

fun SymGetOmaps(hProcess: CValuesRef<*>?, BaseOfDll: ULong, OmapTo: CValuesRef<*>?, cOmapTo: CValuesRef<*>?, OmapFrom: CValuesRef<*>?, cOmapFrom: CValuesRef<*>?): Int = memScoped { SymGetOmaps(hProcess?.getPointer(this), BaseOfDll, OmapTo?.getPointer(this), cOmapTo?.getPointer(this), OmapFrom?.getPointer(this), cOmapFrom?.getPointer(this)) }

fun SymSetOptions(SymOptions: UInt): UInt = proc(procs, 122, "dbghelp.dll", "SymSetOptions").toCPointer<CFunction<(Int) -> Int>>()!!(SymOptions.toInt()).toUInt()

fun SymGetOptions(): UInt = proc(procs, 123, "dbghelp.dll", "SymGetOptions").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SymCleanup(hProcess: CPointer<*>?): Int = proc(procs, 124, "dbghelp.dll", "SymCleanup").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun SymCleanup(hProcess: CValuesRef<*>?): Int = memScoped { SymCleanup(hProcess?.getPointer(this)) }

fun SymGetExtendedOption(option: Int): Int = proc(procs, 125, "dbghelp.dll", "SymGetExtendedOption").toCPointer<CFunction<(Int) -> Int>>()!!(option)

fun SymSetExtendedOption(option: Int, value0: Int): Int = proc(procs, 126, "dbghelp.dll", "SymSetExtendedOption").toCPointer<CFunction<(Int, Int) -> Int>>()!!(option, value0)

fun SymMatchString(string: CPointer<*>?, expression: CPointer<*>?, fCase: Int): Int = proc(procs, 127, "dbghelp.dll", "SymMatchString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(string), address(expression), fCase)

fun SymMatchString(string: CValuesRef<*>?, expression: CValuesRef<*>?, fCase: Int): Int = memScoped { SymMatchString(string?.getPointer(this), expression?.getPointer(this), fCase) }

fun SymMatchStringA(string: CPointer<*>?, expression: CPointer<*>?, fCase: Int): Int = proc(procs, 128, "dbghelp.dll", "SymMatchStringA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(string), address(expression), fCase)

fun SymMatchStringA(string: CValuesRef<*>?, expression: CValuesRef<*>?, fCase: Int): Int = memScoped { SymMatchStringA(string?.getPointer(this), expression?.getPointer(this), fCase) }

fun SymMatchStringW(string: CPointer<*>?, expression: CPointer<*>?, fCase: Int): Int = proc(procs, 129, "dbghelp.dll", "SymMatchStringW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(string), address(expression), fCase)

fun SymMatchStringW(string: CValuesRef<*>?, expression: CValuesRef<*>?, fCase: Int): Int = memScoped { SymMatchStringW(string?.getPointer(this), expression?.getPointer(this), fCase) }

fun SymEnumSourceFiles(hProcess: CPointer<*>?, ModBase: ULong, Mask: CPointer<*>?, cbSrcFiles: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 130, "dbghelp.dll", "SymEnumSourceFiles").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), ModBase.toLong(), address(Mask), address(cbSrcFiles), address(UserContext))

fun SymEnumSourceFiles(hProcess: CValuesRef<*>?, ModBase: ULong, Mask: CValuesRef<*>?, cbSrcFiles: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSourceFiles(hProcess?.getPointer(this), ModBase, Mask?.getPointer(this), cbSrcFiles?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumSourceFilesW(hProcess: CPointer<*>?, ModBase: ULong, Mask: CPointer<*>?, cbSrcFiles: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 131, "dbghelp.dll", "SymEnumSourceFilesW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), ModBase.toLong(), address(Mask), address(cbSrcFiles), address(UserContext))

fun SymEnumSourceFilesW(hProcess: CValuesRef<*>?, ModBase: ULong, Mask: CValuesRef<*>?, cbSrcFiles: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSourceFilesW(hProcess?.getPointer(this), ModBase, Mask?.getPointer(this), cbSrcFiles?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumerateModules64(hProcess: CPointer<*>?, EnumModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 132, "dbghelp.dll", "SymEnumerateModules64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumModulesCallback), address(UserContext))

fun SymEnumerateModules64(hProcess: CValuesRef<*>?, EnumModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumerateModules64(hProcess?.getPointer(this), EnumModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumerateModulesW64(hProcess: CPointer<*>?, EnumModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 133, "dbghelp.dll", "SymEnumerateModulesW64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumModulesCallback), address(UserContext))

fun SymEnumerateModulesW64(hProcess: CValuesRef<*>?, EnumModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumerateModulesW64(hProcess?.getPointer(this), EnumModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun EnumerateLoadedModulesEx(hProcess: CPointer<*>?, EnumLoadedModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 134, "dbghelp.dll", "EnumerateLoadedModulesEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumLoadedModulesCallback), address(UserContext))

fun EnumerateLoadedModulesEx(hProcess: CValuesRef<*>?, EnumLoadedModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { EnumerateLoadedModulesEx(hProcess?.getPointer(this), EnumLoadedModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun EnumerateLoadedModulesExW(hProcess: CPointer<*>?, EnumLoadedModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 135, "dbghelp.dll", "EnumerateLoadedModulesExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumLoadedModulesCallback), address(UserContext))

fun EnumerateLoadedModulesExW(hProcess: CValuesRef<*>?, EnumLoadedModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { EnumerateLoadedModulesExW(hProcess?.getPointer(this), EnumLoadedModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun EnumerateLoadedModules64(hProcess: CPointer<*>?, EnumLoadedModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 136, "dbghelp.dll", "EnumerateLoadedModules64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumLoadedModulesCallback), address(UserContext))

fun EnumerateLoadedModules64(hProcess: CValuesRef<*>?, EnumLoadedModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { EnumerateLoadedModules64(hProcess?.getPointer(this), EnumLoadedModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun EnumerateLoadedModulesW64(hProcess: CPointer<*>?, EnumLoadedModulesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 137, "dbghelp.dll", "EnumerateLoadedModulesW64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(EnumLoadedModulesCallback), address(UserContext))

fun EnumerateLoadedModulesW64(hProcess: CValuesRef<*>?, EnumLoadedModulesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { EnumerateLoadedModulesW64(hProcess?.getPointer(this), EnumLoadedModulesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymFunctionTableAccess64(hProcess: CPointer<*>?, AddrBase: ULong): COpaquePointer? = proc(procs, 138, "dbghelp.dll", "SymFunctionTableAccess64").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hProcess), AddrBase.toLong()).toCPointer<COpaque>()

fun SymFunctionTableAccess64(hProcess: CValuesRef<*>?, AddrBase: ULong): COpaquePointer? = memScoped { SymFunctionTableAccess64(hProcess?.getPointer(this), AddrBase) }

fun SymFunctionTableAccess64AccessRoutines(hProcess: CPointer<*>?, AddrBase: ULong, ReadMemoryRoutine: CPointer<*>?, GetModuleBaseRoutine: CPointer<*>?): COpaquePointer? = proc(procs, 139, "dbghelp.dll", "SymFunctionTableAccess64AccessRoutines").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hProcess), AddrBase.toLong(), address(ReadMemoryRoutine), address(GetModuleBaseRoutine)).toCPointer<COpaque>()

fun SymFunctionTableAccess64AccessRoutines(hProcess: CValuesRef<*>?, AddrBase: ULong, ReadMemoryRoutine: CValuesRef<*>?, GetModuleBaseRoutine: CValuesRef<*>?): COpaquePointer? = memScoped { SymFunctionTableAccess64AccessRoutines(hProcess?.getPointer(this), AddrBase, ReadMemoryRoutine?.getPointer(this), GetModuleBaseRoutine?.getPointer(this)) }

fun SymGetUnwindInfo(hProcess: CPointer<*>?, Address: ULong, Buffer: CPointer<*>?, Size: CPointer<*>?): Int = proc(procs, 140, "dbghelp.dll", "SymGetUnwindInfo").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), address(Buffer), address(Size))

fun SymGetUnwindInfo(hProcess: CValuesRef<*>?, Address: ULong, Buffer: CValuesRef<*>?, Size: CValuesRef<*>?): Int = memScoped { SymGetUnwindInfo(hProcess?.getPointer(this), Address, Buffer?.getPointer(this), Size?.getPointer(this)) }

fun SymGetModuleInfo64(hProcess: CPointer<*>?, qwAddr: ULong, ModuleInfo: CPointer<*>?): Int = proc(procs, 141, "dbghelp.dll", "SymGetModuleInfo64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), qwAddr.toLong(), address(ModuleInfo))

fun SymGetModuleInfo64(hProcess: CValuesRef<*>?, qwAddr: ULong, ModuleInfo: CValuesRef<*>?): Int = memScoped { SymGetModuleInfo64(hProcess?.getPointer(this), qwAddr, ModuleInfo?.getPointer(this)) }

fun SymGetModuleInfoW64(hProcess: CPointer<*>?, qwAddr: ULong, ModuleInfo: CPointer<*>?): Int = proc(procs, 142, "dbghelp.dll", "SymGetModuleInfoW64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), qwAddr.toLong(), address(ModuleInfo))

fun SymGetModuleInfoW64(hProcess: CValuesRef<*>?, qwAddr: ULong, ModuleInfo: CValuesRef<*>?): Int = memScoped { SymGetModuleInfoW64(hProcess?.getPointer(this), qwAddr, ModuleInfo?.getPointer(this)) }

fun SymGetModuleBase64(hProcess: CPointer<*>?, qwAddr: ULong): ULong = proc(procs, 143, "dbghelp.dll", "SymGetModuleBase64").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hProcess), qwAddr.toLong()).toULong()

fun SymGetModuleBase64(hProcess: CValuesRef<*>?, qwAddr: ULong): ULong = memScoped { SymGetModuleBase64(hProcess?.getPointer(this), qwAddr) }

fun SymEnumLines(hProcess: CPointer<*>?, Base: ULong, Obj: CPointer<*>?, File: CPointer<*>?, EnumLinesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 144, "dbghelp.dll", "SymEnumLines").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(Obj), address(File), address(EnumLinesCallback), address(UserContext))

fun SymEnumLines(hProcess: CValuesRef<*>?, Base: ULong, Obj: CValuesRef<*>?, File: CValuesRef<*>?, EnumLinesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumLines(hProcess?.getPointer(this), Base, Obj?.getPointer(this), File?.getPointer(this), EnumLinesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumLinesW(hProcess: CPointer<*>?, Base: ULong, Obj: CPointer<*>?, File: CPointer<*>?, EnumLinesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 145, "dbghelp.dll", "SymEnumLinesW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(Obj), address(File), address(EnumLinesCallback), address(UserContext))

fun SymEnumLinesW(hProcess: CValuesRef<*>?, Base: ULong, Obj: CValuesRef<*>?, File: CValuesRef<*>?, EnumLinesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumLinesW(hProcess?.getPointer(this), Base, Obj?.getPointer(this), File?.getPointer(this), EnumLinesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymGetLineFromAddr64(hProcess: CPointer<*>?, qwAddr: ULong, pdwDisplacement: CPointer<*>?, Line64: CPointer<*>?): Int = proc(procs, 146, "dbghelp.dll", "SymGetLineFromAddr64").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), qwAddr.toLong(), address(pdwDisplacement), address(Line64))

fun SymGetLineFromAddr64(hProcess: CValuesRef<*>?, qwAddr: ULong, pdwDisplacement: CValuesRef<*>?, Line64: CValuesRef<*>?): Int = memScoped { SymGetLineFromAddr64(hProcess?.getPointer(this), qwAddr, pdwDisplacement?.getPointer(this), Line64?.getPointer(this)) }

fun SymGetLineFromAddrW64(hProcess: CPointer<*>?, dwAddr: ULong, pdwDisplacement: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 147, "dbghelp.dll", "SymGetLineFromAddrW64").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), dwAddr.toLong(), address(pdwDisplacement), address(Line))

fun SymGetLineFromAddrW64(hProcess: CValuesRef<*>?, dwAddr: ULong, pdwDisplacement: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineFromAddrW64(hProcess?.getPointer(this), dwAddr, pdwDisplacement?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLineFromInlineContext(hProcess: CPointer<*>?, qwAddr: ULong, InlineContext: UInt, qwModuleBaseAddress: ULong, pdwDisplacement: CPointer<*>?, Line64: CPointer<*>?): Int = proc(procs, 148, "dbghelp.dll", "SymGetLineFromInlineContext").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hProcess), qwAddr.toLong(), InlineContext.toInt(), qwModuleBaseAddress.toLong(), address(pdwDisplacement), address(Line64))

fun SymGetLineFromInlineContext(hProcess: CValuesRef<*>?, qwAddr: ULong, InlineContext: UInt, qwModuleBaseAddress: ULong, pdwDisplacement: CValuesRef<*>?, Line64: CValuesRef<*>?): Int = memScoped { SymGetLineFromInlineContext(hProcess?.getPointer(this), qwAddr, InlineContext, qwModuleBaseAddress, pdwDisplacement?.getPointer(this), Line64?.getPointer(this)) }

fun SymGetLineFromInlineContextW(hProcess: CPointer<*>?, dwAddr: ULong, InlineContext: UInt, qwModuleBaseAddress: ULong, pdwDisplacement: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 149, "dbghelp.dll", "SymGetLineFromInlineContextW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hProcess), dwAddr.toLong(), InlineContext.toInt(), qwModuleBaseAddress.toLong(), address(pdwDisplacement), address(Line))

fun SymGetLineFromInlineContextW(hProcess: CValuesRef<*>?, dwAddr: ULong, InlineContext: UInt, qwModuleBaseAddress: ULong, pdwDisplacement: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineFromInlineContextW(hProcess?.getPointer(this), dwAddr, InlineContext, qwModuleBaseAddress, pdwDisplacement?.getPointer(this), Line?.getPointer(this)) }

fun SymEnumSourceLines(hProcess: CPointer<*>?, Base: ULong, Obj: CPointer<*>?, File: CPointer<*>?, Line: UInt, Flags: UInt, EnumLinesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 150, "dbghelp.dll", "SymEnumSourceLines").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(Obj), address(File), Line.toInt(), Flags.toInt(), address(EnumLinesCallback), address(UserContext))

fun SymEnumSourceLines(hProcess: CValuesRef<*>?, Base: ULong, Obj: CValuesRef<*>?, File: CValuesRef<*>?, Line: UInt, Flags: UInt, EnumLinesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSourceLines(hProcess?.getPointer(this), Base, Obj?.getPointer(this), File?.getPointer(this), Line, Flags, EnumLinesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumSourceLinesW(hProcess: CPointer<*>?, Base: ULong, Obj: CPointer<*>?, File: CPointer<*>?, Line: UInt, Flags: UInt, EnumLinesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 151, "dbghelp.dll", "SymEnumSourceLinesW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(Obj), address(File), Line.toInt(), Flags.toInt(), address(EnumLinesCallback), address(UserContext))

fun SymEnumSourceLinesW(hProcess: CValuesRef<*>?, Base: ULong, Obj: CValuesRef<*>?, File: CValuesRef<*>?, Line: UInt, Flags: UInt, EnumLinesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSourceLinesW(hProcess?.getPointer(this), Base, Obj?.getPointer(this), File?.getPointer(this), Line, Flags, EnumLinesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymAddrIncludeInlineTrace(hProcess: CPointer<*>?, Address: ULong): UInt = proc(procs, 152, "dbghelp.dll", "SymAddrIncludeInlineTrace").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), Address.toLong()).toUInt()

fun SymAddrIncludeInlineTrace(hProcess: CValuesRef<*>?, Address: ULong): UInt = memScoped { SymAddrIncludeInlineTrace(hProcess?.getPointer(this), Address) }

fun SymCompareInlineTrace(hProcess: CPointer<*>?, Address1: ULong, InlineContext1: UInt, RetAddress1: ULong, Address2: ULong, RetAddress2: ULong): UInt = proc(procs, 153, "dbghelp.dll", "SymCompareInlineTrace").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hProcess), Address1.toLong(), InlineContext1.toInt(), RetAddress1.toLong(), Address2.toLong(), RetAddress2.toLong()).toUInt()

fun SymCompareInlineTrace(hProcess: CValuesRef<*>?, Address1: ULong, InlineContext1: UInt, RetAddress1: ULong, Address2: ULong, RetAddress2: ULong): UInt = memScoped { SymCompareInlineTrace(hProcess?.getPointer(this), Address1, InlineContext1, RetAddress1, Address2, RetAddress2) }

fun SymQueryInlineTrace(hProcess: CPointer<*>?, StartAddress: ULong, StartContext: UInt, StartRetAddress: ULong, CurAddress: ULong, CurContext: CPointer<*>?, CurFrameIndex: CPointer<*>?): Int = proc(procs, 154, "dbghelp.dll", "SymQueryInlineTrace").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), StartAddress.toLong(), StartContext.toInt(), StartRetAddress.toLong(), CurAddress.toLong(), address(CurContext), address(CurFrameIndex))

fun SymQueryInlineTrace(hProcess: CValuesRef<*>?, StartAddress: ULong, StartContext: UInt, StartRetAddress: ULong, CurAddress: ULong, CurContext: CValuesRef<*>?, CurFrameIndex: CValuesRef<*>?): Int = memScoped { SymQueryInlineTrace(hProcess?.getPointer(this), StartAddress, StartContext, StartRetAddress, CurAddress, CurContext?.getPointer(this), CurFrameIndex?.getPointer(this)) }

fun SymGetLineFromName64(hProcess: CPointer<*>?, ModuleName: CPointer<*>?, FileName: CPointer<*>?, dwLineNumber: UInt, plDisplacement: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 155, "dbghelp.dll", "SymGetLineFromName64").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hProcess), address(ModuleName), address(FileName), dwLineNumber.toInt(), address(plDisplacement), address(Line))

fun SymGetLineFromName64(hProcess: CValuesRef<*>?, ModuleName: CValuesRef<*>?, FileName: CValuesRef<*>?, dwLineNumber: UInt, plDisplacement: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineFromName64(hProcess?.getPointer(this), ModuleName?.getPointer(this), FileName?.getPointer(this), dwLineNumber, plDisplacement?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLineFromNameW64(hProcess: CPointer<*>?, ModuleName: CPointer<*>?, FileName: CPointer<*>?, dwLineNumber: UInt, plDisplacement: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 156, "dbghelp.dll", "SymGetLineFromNameW64").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hProcess), address(ModuleName), address(FileName), dwLineNumber.toInt(), address(plDisplacement), address(Line))

fun SymGetLineFromNameW64(hProcess: CValuesRef<*>?, ModuleName: CValuesRef<*>?, FileName: CValuesRef<*>?, dwLineNumber: UInt, plDisplacement: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineFromNameW64(hProcess?.getPointer(this), ModuleName?.getPointer(this), FileName?.getPointer(this), dwLineNumber, plDisplacement?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLineNext64(hProcess: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 157, "dbghelp.dll", "SymGetLineNext64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Line))

fun SymGetLineNext64(hProcess: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineNext64(hProcess?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLineNextW64(hProcess: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 158, "dbghelp.dll", "SymGetLineNextW64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Line))

fun SymGetLineNextW64(hProcess: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLineNextW64(hProcess?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLinePrev64(hProcess: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 159, "dbghelp.dll", "SymGetLinePrev64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Line))

fun SymGetLinePrev64(hProcess: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLinePrev64(hProcess?.getPointer(this), Line?.getPointer(this)) }

fun SymGetLinePrevW64(hProcess: CPointer<*>?, Line: CPointer<*>?): Int = proc(procs, 160, "dbghelp.dll", "SymGetLinePrevW64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Line))

fun SymGetLinePrevW64(hProcess: CValuesRef<*>?, Line: CValuesRef<*>?): Int = memScoped { SymGetLinePrevW64(hProcess?.getPointer(this), Line?.getPointer(this)) }

fun SymGetFileLineOffsets64(hProcess: CPointer<*>?, ModuleName: CPointer<*>?, FileName: CPointer<*>?, Buffer: CPointer<*>?, BufferLines: UInt): UInt = proc(procs, 161, "dbghelp.dll", "SymGetFileLineOffsets64").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(ModuleName), address(FileName), address(Buffer), BufferLines.toInt()).toUInt()

fun SymGetFileLineOffsets64(hProcess: CValuesRef<*>?, ModuleName: CValuesRef<*>?, FileName: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLines: UInt): UInt = memScoped { SymGetFileLineOffsets64(hProcess?.getPointer(this), ModuleName?.getPointer(this), FileName?.getPointer(this), Buffer?.getPointer(this), BufferLines) }

fun SymMatchFileName(FileName: CPointer<*>?, Match: CPointer<*>?, FileNameStop: CPointer<*>?, MatchStop: CPointer<*>?): Int = proc(procs, 162, "dbghelp.dll", "SymMatchFileName").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(FileName), address(Match), address(FileNameStop), address(MatchStop))

fun SymMatchFileName(FileName: CValuesRef<*>?, Match: CValuesRef<*>?, FileNameStop: CValuesRef<*>?, MatchStop: CValuesRef<*>?): Int = memScoped { SymMatchFileName(FileName?.getPointer(this), Match?.getPointer(this), FileNameStop?.getPointer(this), MatchStop?.getPointer(this)) }

fun SymMatchFileNameW(FileName: CPointer<*>?, Match: CPointer<*>?, FileNameStop: CPointer<*>?, MatchStop: CPointer<*>?): Int = proc(procs, 163, "dbghelp.dll", "SymMatchFileNameW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(FileName), address(Match), address(FileNameStop), address(MatchStop))

fun SymMatchFileNameW(FileName: CValuesRef<*>?, Match: CValuesRef<*>?, FileNameStop: CValuesRef<*>?, MatchStop: CValuesRef<*>?): Int = memScoped { SymMatchFileNameW(FileName?.getPointer(this), Match?.getPointer(this), FileNameStop?.getPointer(this), MatchStop?.getPointer(this)) }

fun SymGetSourceFile(hProcess: CPointer<*>?, Base: ULong, Params: CPointer<*>?, FileSpec: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 164, "dbghelp.dll", "SymGetSourceFile").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), Base.toLong(), address(Params), address(FileSpec), address(FilePath), Size.toInt())

fun SymGetSourceFile(hProcess: CValuesRef<*>?, Base: ULong, Params: CValuesRef<*>?, FileSpec: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFile(hProcess?.getPointer(this), Base, Params?.getPointer(this), FileSpec?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceFileW(hProcess: CPointer<*>?, Base: ULong, Params: CPointer<*>?, FileSpec: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 165, "dbghelp.dll", "SymGetSourceFileW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), Base.toLong(), address(Params), address(FileSpec), address(FilePath), Size.toInt())

fun SymGetSourceFileW(hProcess: CValuesRef<*>?, Base: ULong, Params: CValuesRef<*>?, FileSpec: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFileW(hProcess?.getPointer(this), Base, Params?.getPointer(this), FileSpec?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceFileToken(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, Token: CPointer<*>?, Size: CPointer<*>?): Int = proc(procs, 166, "dbghelp.dll", "SymGetSourceFileToken").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(Token), address(Size))

fun SymGetSourceFileToken(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, Token: CValuesRef<*>?, Size: CValuesRef<*>?): Int = memScoped { SymGetSourceFileToken(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), Token?.getPointer(this), Size?.getPointer(this)) }

fun SymGetSourceFileTokenByTokenName(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, TokenName: CPointer<*>?, TokenParameters: CPointer<*>?, Token: CPointer<*>?, Size: CPointer<*>?): Int = proc(procs, 167, "dbghelp.dll", "SymGetSourceFileTokenByTokenName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(TokenName), address(TokenParameters), address(Token), address(Size))

fun SymGetSourceFileTokenByTokenName(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, TokenName: CValuesRef<*>?, TokenParameters: CValuesRef<*>?, Token: CValuesRef<*>?, Size: CValuesRef<*>?): Int = memScoped { SymGetSourceFileTokenByTokenName(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), TokenName?.getPointer(this), TokenParameters?.getPointer(this), Token?.getPointer(this), Size?.getPointer(this)) }

fun SymGetSourceFileChecksumW(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, pCheckSumType: CPointer<*>?, pChecksum: CPointer<*>?, checksumSize: UInt, pActualBytesWritten: CPointer<*>?): Int = proc(procs, 168, "dbghelp.dll", "SymGetSourceFileChecksumW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(pCheckSumType), address(pChecksum), checksumSize.toInt(), address(pActualBytesWritten))

fun SymGetSourceFileChecksumW(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, pCheckSumType: CValuesRef<*>?, pChecksum: CValuesRef<*>?, checksumSize: UInt, pActualBytesWritten: CValuesRef<*>?): Int = memScoped { SymGetSourceFileChecksumW(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), pCheckSumType?.getPointer(this), pChecksum?.getPointer(this), checksumSize, pActualBytesWritten?.getPointer(this)) }

fun SymGetSourceFileChecksum(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, pCheckSumType: CPointer<*>?, pChecksum: CPointer<*>?, checksumSize: UInt, pActualBytesWritten: CPointer<*>?): Int = proc(procs, 169, "dbghelp.dll", "SymGetSourceFileChecksum").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(pCheckSumType), address(pChecksum), checksumSize.toInt(), address(pActualBytesWritten))

fun SymGetSourceFileChecksum(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, pCheckSumType: CValuesRef<*>?, pChecksum: CValuesRef<*>?, checksumSize: UInt, pActualBytesWritten: CValuesRef<*>?): Int = memScoped { SymGetSourceFileChecksum(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), pCheckSumType?.getPointer(this), pChecksum?.getPointer(this), checksumSize, pActualBytesWritten?.getPointer(this)) }

fun SymGetSourceFileTokenW(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, Token: CPointer<*>?, Size: CPointer<*>?): Int = proc(procs, 170, "dbghelp.dll", "SymGetSourceFileTokenW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(Token), address(Size))

fun SymGetSourceFileTokenW(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, Token: CValuesRef<*>?, Size: CValuesRef<*>?): Int = memScoped { SymGetSourceFileTokenW(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), Token?.getPointer(this), Size?.getPointer(this)) }

fun SymGetSourceFileTokenByTokenNameW(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, TokenName: CPointer<*>?, TokenParameters: CPointer<*>?, Token: CPointer<*>?, Size: CPointer<*>?): Int = proc(procs, 171, "dbghelp.dll", "SymGetSourceFileTokenByTokenNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(TokenName), address(TokenParameters), address(Token), address(Size))

fun SymGetSourceFileTokenByTokenNameW(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, TokenName: CValuesRef<*>?, TokenParameters: CValuesRef<*>?, Token: CValuesRef<*>?, Size: CValuesRef<*>?): Int = memScoped { SymGetSourceFileTokenByTokenNameW(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), TokenName?.getPointer(this), TokenParameters?.getPointer(this), Token?.getPointer(this), Size?.getPointer(this)) }

fun SymGetSourceFileFromToken(hProcess: CPointer<*>?, Token: CPointer<*>?, Params: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 172, "dbghelp.dll", "SymGetSourceFileFromToken").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(Params), address(FilePath), Size.toInt())

fun SymGetSourceFileFromToken(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, Params: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFileFromToken(hProcess?.getPointer(this), Token?.getPointer(this), Params?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceFileFromTokenByTokenName(hProcess: CPointer<*>?, Token: CPointer<*>?, TokenName: CPointer<*>?, Params: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 173, "dbghelp.dll", "SymGetSourceFileFromTokenByTokenName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(TokenName), address(Params), address(FilePath), Size.toInt())

fun SymGetSourceFileFromTokenByTokenName(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, TokenName: CValuesRef<*>?, Params: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFileFromTokenByTokenName(hProcess?.getPointer(this), Token?.getPointer(this), TokenName?.getPointer(this), Params?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceFileFromTokenW(hProcess: CPointer<*>?, Token: CPointer<*>?, Params: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 174, "dbghelp.dll", "SymGetSourceFileFromTokenW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(Params), address(FilePath), Size.toInt())

fun SymGetSourceFileFromTokenW(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, Params: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFileFromTokenW(hProcess?.getPointer(this), Token?.getPointer(this), Params?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceFileFromTokenByTokenNameW(hProcess: CPointer<*>?, Token: CPointer<*>?, TokenName: CPointer<*>?, Params: CPointer<*>?, FilePath: CPointer<*>?, Size: UInt): Int = proc(procs, 175, "dbghelp.dll", "SymGetSourceFileFromTokenByTokenNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(TokenName), address(Params), address(FilePath), Size.toInt())

fun SymGetSourceFileFromTokenByTokenNameW(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, TokenName: CValuesRef<*>?, Params: CValuesRef<*>?, FilePath: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceFileFromTokenByTokenNameW(hProcess?.getPointer(this), Token?.getPointer(this), TokenName?.getPointer(this), Params?.getPointer(this), FilePath?.getPointer(this), Size) }

fun SymGetSourceVarFromToken(hProcess: CPointer<*>?, Token: CPointer<*>?, Params: CPointer<*>?, VarName: CPointer<*>?, Value: CPointer<*>?, Size: UInt): Int = proc(procs, 176, "dbghelp.dll", "SymGetSourceVarFromToken").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(Params), address(VarName), address(Value), Size.toInt())

fun SymGetSourceVarFromToken(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, Params: CValuesRef<*>?, VarName: CValuesRef<*>?, Value: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceVarFromToken(hProcess?.getPointer(this), Token?.getPointer(this), Params?.getPointer(this), VarName?.getPointer(this), Value?.getPointer(this), Size) }

fun SymGetSourceVarFromTokenW(hProcess: CPointer<*>?, Token: CPointer<*>?, Params: CPointer<*>?, VarName: CPointer<*>?, Value: CPointer<*>?, Size: UInt): Int = proc(procs, 177, "dbghelp.dll", "SymGetSourceVarFromTokenW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(Token), address(Params), address(VarName), address(Value), Size.toInt())

fun SymGetSourceVarFromTokenW(hProcess: CValuesRef<*>?, Token: CValuesRef<*>?, Params: CValuesRef<*>?, VarName: CValuesRef<*>?, Value: CValuesRef<*>?, Size: UInt): Int = memScoped { SymGetSourceVarFromTokenW(hProcess?.getPointer(this), Token?.getPointer(this), Params?.getPointer(this), VarName?.getPointer(this), Value?.getPointer(this), Size) }

fun SymEnumSourceFileTokens(hProcess: CPointer<*>?, Base: ULong, Callback: CPointer<*>?): Int = proc(procs, 178, "dbghelp.dll", "SymEnumSourceFileTokens").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(Callback))

fun SymEnumSourceFileTokens(hProcess: CValuesRef<*>?, Base: ULong, Callback: CValuesRef<*>?): Int = memScoped { SymEnumSourceFileTokens(hProcess?.getPointer(this), Base, Callback?.getPointer(this)) }

fun SymInitialize(hProcess: CPointer<*>?, UserSearchPath: CPointer<*>?, fInvadeProcess: Int): Int = proc(procs, 179, "dbghelp.dll", "SymInitialize").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(UserSearchPath), fInvadeProcess)

fun SymInitialize(hProcess: CValuesRef<*>?, UserSearchPath: CValuesRef<*>?, fInvadeProcess: Int): Int = memScoped { SymInitialize(hProcess?.getPointer(this), UserSearchPath?.getPointer(this), fInvadeProcess) }

fun SymInitializeW(hProcess: CPointer<*>?, UserSearchPath: CPointer<*>?, fInvadeProcess: Int): Int = proc(procs, 180, "dbghelp.dll", "SymInitializeW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(UserSearchPath), fInvadeProcess)

fun SymInitializeW(hProcess: CValuesRef<*>?, UserSearchPath: CValuesRef<*>?, fInvadeProcess: Int): Int = memScoped { SymInitializeW(hProcess?.getPointer(this), UserSearchPath?.getPointer(this), fInvadeProcess) }

fun SymGetSearchPath(hProcess: CPointer<*>?, SearchPathA: CPointer<*>?, SearchPathLength: UInt): Int = proc(procs, 181, "dbghelp.dll", "SymGetSearchPath").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(SearchPathA), SearchPathLength.toInt())

fun SymGetSearchPath(hProcess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, SearchPathLength: UInt): Int = memScoped { SymGetSearchPath(hProcess?.getPointer(this), SearchPathA?.getPointer(this), SearchPathLength) }

fun SymGetSearchPathW(hProcess: CPointer<*>?, SearchPathA: CPointer<*>?, SearchPathLength: UInt): Int = proc(procs, 182, "dbghelp.dll", "SymGetSearchPathW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), address(SearchPathA), SearchPathLength.toInt())

fun SymGetSearchPathW(hProcess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, SearchPathLength: UInt): Int = memScoped { SymGetSearchPathW(hProcess?.getPointer(this), SearchPathA?.getPointer(this), SearchPathLength) }

fun SymSetSearchPath(hProcess: CPointer<*>?, SearchPathA: CPointer<*>?): Int = proc(procs, 183, "dbghelp.dll", "SymSetSearchPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(SearchPathA))

fun SymSetSearchPath(hProcess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?): Int = memScoped { SymSetSearchPath(hProcess?.getPointer(this), SearchPathA?.getPointer(this)) }

fun SymSetSearchPathW(hProcess: CPointer<*>?, SearchPathA: CPointer<*>?): Int = proc(procs, 184, "dbghelp.dll", "SymSetSearchPathW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(SearchPathA))

fun SymSetSearchPathW(hProcess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?): Int = memScoped { SymSetSearchPathW(hProcess?.getPointer(this), SearchPathA?.getPointer(this)) }

fun SymLoadModuleEx(hProcess: CPointer<*>?, hFile: CPointer<*>?, ImageName: CPointer<*>?, ModuleName: CPointer<*>?, BaseOfDll: ULong, DllSize: UInt, Data: CPointer<*>?, Flags: UInt): ULong = proc(procs, 185, "dbghelp.dll", "SymLoadModuleEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Long>>()!!(address(hProcess), address(hFile), address(ImageName), address(ModuleName), BaseOfDll.toLong(), DllSize.toInt(), address(Data), Flags.toInt()).toULong()

fun SymLoadModuleEx(hProcess: CValuesRef<*>?, hFile: CValuesRef<*>?, ImageName: CValuesRef<*>?, ModuleName: CValuesRef<*>?, BaseOfDll: ULong, DllSize: UInt, Data: CValuesRef<*>?, Flags: UInt): ULong = memScoped { SymLoadModuleEx(hProcess?.getPointer(this), hFile?.getPointer(this), ImageName?.getPointer(this), ModuleName?.getPointer(this), BaseOfDll, DllSize, Data?.getPointer(this), Flags) }

fun SymLoadModuleExW(hProcess: CPointer<*>?, hFile: CPointer<*>?, ImageName: CPointer<*>?, ModuleName: CPointer<*>?, BaseOfDll: ULong, DllSize: UInt, Data: CPointer<*>?, Flags: UInt): ULong = proc(procs, 186, "dbghelp.dll", "SymLoadModuleExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Long>>()!!(address(hProcess), address(hFile), address(ImageName), address(ModuleName), BaseOfDll.toLong(), DllSize.toInt(), address(Data), Flags.toInt()).toULong()

fun SymLoadModuleExW(hProcess: CValuesRef<*>?, hFile: CValuesRef<*>?, ImageName: CValuesRef<*>?, ModuleName: CValuesRef<*>?, BaseOfDll: ULong, DllSize: UInt, Data: CValuesRef<*>?, Flags: UInt): ULong = memScoped { SymLoadModuleExW(hProcess?.getPointer(this), hFile?.getPointer(this), ImageName?.getPointer(this), ModuleName?.getPointer(this), BaseOfDll, DllSize, Data?.getPointer(this), Flags) }

fun SymUnloadModule64(hProcess: CPointer<*>?, BaseOfDll: ULong): Int = proc(procs, 187, "dbghelp.dll", "SymUnloadModule64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong())

fun SymUnloadModule64(hProcess: CValuesRef<*>?, BaseOfDll: ULong): Int = memScoped { SymUnloadModule64(hProcess?.getPointer(this), BaseOfDll) }

fun SymUnDName64(sym: CPointer<*>?, UnDecName: CPointer<*>?, UnDecNameLength: UInt): Int = proc(procs, 188, "dbghelp.dll", "SymUnDName64").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(sym), address(UnDecName), UnDecNameLength.toInt())

fun SymUnDName64(sym: CValuesRef<*>?, UnDecName: CValuesRef<*>?, UnDecNameLength: UInt): Int = memScoped { SymUnDName64(sym?.getPointer(this), UnDecName?.getPointer(this), UnDecNameLength) }

fun SymRegisterCallback64(hProcess: CPointer<*>?, CallbackFunction: CPointer<*>?, UserContext: ULong): Int = proc(procs, 189, "dbghelp.dll", "SymRegisterCallback64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(CallbackFunction), UserContext.toLong())

fun SymRegisterCallback64(hProcess: CValuesRef<*>?, CallbackFunction: CValuesRef<*>?, UserContext: ULong): Int = memScoped { SymRegisterCallback64(hProcess?.getPointer(this), CallbackFunction?.getPointer(this), UserContext) }

fun SymRegisterCallbackW64(hProcess: CPointer<*>?, CallbackFunction: CPointer<*>?, UserContext: ULong): Int = proc(procs, 190, "dbghelp.dll", "SymRegisterCallbackW64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(CallbackFunction), UserContext.toLong())

fun SymRegisterCallbackW64(hProcess: CValuesRef<*>?, CallbackFunction: CValuesRef<*>?, UserContext: ULong): Int = memScoped { SymRegisterCallbackW64(hProcess?.getPointer(this), CallbackFunction?.getPointer(this), UserContext) }

fun SymRegisterFunctionEntryCallback64(hProcess: CPointer<*>?, CallbackFunction: CPointer<*>?, UserContext: ULong): Int = proc(procs, 191, "dbghelp.dll", "SymRegisterFunctionEntryCallback64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(CallbackFunction), UserContext.toLong())

fun SymRegisterFunctionEntryCallback64(hProcess: CValuesRef<*>?, CallbackFunction: CValuesRef<*>?, UserContext: ULong): Int = memScoped { SymRegisterFunctionEntryCallback64(hProcess?.getPointer(this), CallbackFunction?.getPointer(this), UserContext) }

fun SymSetContext(hProcess: CPointer<*>?, StackFrame: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 192, "dbghelp.dll", "SymSetContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(StackFrame), address(Context))

fun SymSetContext(hProcess: CValuesRef<*>?, StackFrame: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SymSetContext(hProcess?.getPointer(this), StackFrame?.getPointer(this), Context?.getPointer(this)) }

fun SymSetScopeFromAddr(hProcess: CPointer<*>?, Address: ULong): Int = proc(procs, 193, "dbghelp.dll", "SymSetScopeFromAddr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), Address.toLong())

fun SymSetScopeFromAddr(hProcess: CValuesRef<*>?, Address: ULong): Int = memScoped { SymSetScopeFromAddr(hProcess?.getPointer(this), Address) }

fun SymSetScopeFromInlineContext(hProcess: CPointer<*>?, Address: ULong, InlineContext: UInt): Int = proc(procs, 194, "dbghelp.dll", "SymSetScopeFromInlineContext").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), Address.toLong(), InlineContext.toInt())

fun SymSetScopeFromInlineContext(hProcess: CValuesRef<*>?, Address: ULong, InlineContext: UInt): Int = memScoped { SymSetScopeFromInlineContext(hProcess?.getPointer(this), Address, InlineContext) }

fun SymSetScopeFromIndex(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt): Int = proc(procs, 195, "dbghelp.dll", "SymSetScopeFromIndex").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt())

fun SymSetScopeFromIndex(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt): Int = memScoped { SymSetScopeFromIndex(hProcess?.getPointer(this), BaseOfDll, Index) }

fun SymEnumProcesses(EnumProcessesCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 196, "dbghelp.dll", "SymEnumProcesses").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnumProcessesCallback), address(UserContext))

fun SymEnumProcesses(EnumProcessesCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumProcesses(EnumProcessesCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymFromAddr(hProcess: CPointer<*>?, Address: ULong, Displacement: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 197, "dbghelp.dll", "SymFromAddr").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), address(Displacement), address(Symbol))

fun SymFromAddr(hProcess: CValuesRef<*>?, Address: ULong, Displacement: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromAddr(hProcess?.getPointer(this), Address, Displacement?.getPointer(this), Symbol?.getPointer(this)) }

fun SymFromAddrW(hProcess: CPointer<*>?, Address: ULong, Displacement: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 198, "dbghelp.dll", "SymFromAddrW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), address(Displacement), address(Symbol))

fun SymFromAddrW(hProcess: CValuesRef<*>?, Address: ULong, Displacement: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromAddrW(hProcess?.getPointer(this), Address, Displacement?.getPointer(this), Symbol?.getPointer(this)) }

fun SymFromInlineContext(hProcess: CPointer<*>?, Address: ULong, InlineContext: UInt, Displacement: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 199, "dbghelp.dll", "SymFromInlineContext").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), InlineContext.toInt(), address(Displacement), address(Symbol))

fun SymFromInlineContext(hProcess: CValuesRef<*>?, Address: ULong, InlineContext: UInt, Displacement: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromInlineContext(hProcess?.getPointer(this), Address, InlineContext, Displacement?.getPointer(this), Symbol?.getPointer(this)) }

fun SymFromInlineContextW(hProcess: CPointer<*>?, Address: ULong, InlineContext: UInt, Displacement: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 200, "dbghelp.dll", "SymFromInlineContextW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), InlineContext.toInt(), address(Displacement), address(Symbol))

fun SymFromInlineContextW(hProcess: CValuesRef<*>?, Address: ULong, InlineContext: UInt, Displacement: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromInlineContextW(hProcess?.getPointer(this), Address, InlineContext, Displacement?.getPointer(this), Symbol?.getPointer(this)) }

fun SymFromToken(hProcess: CPointer<*>?, Base: ULong, Token: UInt, Symbol: CPointer<*>?): Int = proc(procs, 201, "dbghelp.dll", "SymFromToken").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), Base.toLong(), Token.toInt(), address(Symbol))

fun SymFromToken(hProcess: CValuesRef<*>?, Base: ULong, Token: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymFromToken(hProcess?.getPointer(this), Base, Token, Symbol?.getPointer(this)) }

fun SymFromTokenW(hProcess: CPointer<*>?, Base: ULong, Token: UInt, Symbol: CPointer<*>?): Int = proc(procs, 202, "dbghelp.dll", "SymFromTokenW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), Base.toLong(), Token.toInt(), address(Symbol))

fun SymFromTokenW(hProcess: CValuesRef<*>?, Base: ULong, Token: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymFromTokenW(hProcess?.getPointer(this), Base, Token, Symbol?.getPointer(this)) }

fun SymNext(hProcess: CPointer<*>?, si: CPointer<*>?): Int = proc(procs, 203, "dbghelp.dll", "SymNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(si))

fun SymNext(hProcess: CValuesRef<*>?, si: CValuesRef<*>?): Int = memScoped { SymNext(hProcess?.getPointer(this), si?.getPointer(this)) }

fun SymNextW(hProcess: CPointer<*>?, siw: CPointer<*>?): Int = proc(procs, 204, "dbghelp.dll", "SymNextW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(siw))

fun SymNextW(hProcess: CValuesRef<*>?, siw: CValuesRef<*>?): Int = memScoped { SymNextW(hProcess?.getPointer(this), siw?.getPointer(this)) }

fun SymPrev(hProcess: CPointer<*>?, si: CPointer<*>?): Int = proc(procs, 205, "dbghelp.dll", "SymPrev").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(si))

fun SymPrev(hProcess: CValuesRef<*>?, si: CValuesRef<*>?): Int = memScoped { SymPrev(hProcess?.getPointer(this), si?.getPointer(this)) }

fun SymPrevW(hProcess: CPointer<*>?, siw: CPointer<*>?): Int = proc(procs, 206, "dbghelp.dll", "SymPrevW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(siw))

fun SymPrevW(hProcess: CValuesRef<*>?, siw: CValuesRef<*>?): Int = memScoped { SymPrevW(hProcess?.getPointer(this), siw?.getPointer(this)) }

fun SymFromName(hProcess: CPointer<*>?, Name: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 207, "dbghelp.dll", "SymFromName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(Name), address(Symbol))

fun SymFromName(hProcess: CValuesRef<*>?, Name: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromName(hProcess?.getPointer(this), Name?.getPointer(this), Symbol?.getPointer(this)) }

fun SymFromNameW(hProcess: CPointer<*>?, Name: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 208, "dbghelp.dll", "SymFromNameW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(Name), address(Symbol))

fun SymFromNameW(hProcess: CValuesRef<*>?, Name: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymFromNameW(hProcess?.getPointer(this), Name?.getPointer(this), Symbol?.getPointer(this)) }

fun SymEnumSymbols(hProcess: CPointer<*>?, BaseOfDll: ULong, Mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 209, "dbghelp.dll", "SymEnumSymbols").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Mask), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumSymbols(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSymbols(hProcess?.getPointer(this), BaseOfDll, Mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumSymbolsEx(hProcess: CPointer<*>?, BaseOfDll: ULong, Mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?, Options: UInt): Int = proc(procs, 210, "dbghelp.dll", "SymEnumSymbolsEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Mask), address(EnumSymbolsCallback), address(UserContext), Options.toInt())

fun SymEnumSymbolsEx(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?, Options: UInt): Int = memScoped { SymEnumSymbolsEx(hProcess?.getPointer(this), BaseOfDll, Mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this), Options) }

fun SymEnumSymbolsW(hProcess: CPointer<*>?, BaseOfDll: ULong, Mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 211, "dbghelp.dll", "SymEnumSymbolsW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Mask), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumSymbolsW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSymbolsW(hProcess?.getPointer(this), BaseOfDll, Mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumSymbolsExW(hProcess: CPointer<*>?, BaseOfDll: ULong, Mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?, Options: UInt): Int = proc(procs, 212, "dbghelp.dll", "SymEnumSymbolsExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Mask), address(EnumSymbolsCallback), address(UserContext), Options.toInt())

fun SymEnumSymbolsExW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?, Options: UInt): Int = memScoped { SymEnumSymbolsExW(hProcess?.getPointer(this), BaseOfDll, Mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this), Options) }

fun SymEnumSymbolsForAddr(hProcess: CPointer<*>?, Address: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 213, "dbghelp.dll", "SymEnumSymbolsForAddr").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumSymbolsForAddr(hProcess: CValuesRef<*>?, Address: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSymbolsForAddr(hProcess?.getPointer(this), Address, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumSymbolsForAddrW(hProcess: CPointer<*>?, Address: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 214, "dbghelp.dll", "SymEnumSymbolsForAddrW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Address.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumSymbolsForAddrW(hProcess: CValuesRef<*>?, Address: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSymbolsForAddrW(hProcess?.getPointer(this), Address, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymSearch(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, SymTag: UInt, Mask: CPointer<*>?, Address: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?, Options: UInt): Int = proc(procs, 215, "dbghelp.dll", "SymSearch").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), SymTag.toInt(), address(Mask), Address.toLong(), address(EnumSymbolsCallback), address(UserContext), Options.toInt())

fun SymSearch(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, SymTag: UInt, Mask: CValuesRef<*>?, Address: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?, Options: UInt): Int = memScoped { SymSearch(hProcess?.getPointer(this), BaseOfDll, Index, SymTag, Mask?.getPointer(this), Address, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this), Options) }

fun SymSearchW(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, SymTag: UInt, Mask: CPointer<*>?, Address: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?, Options: UInt): Int = proc(procs, 216, "dbghelp.dll", "SymSearchW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), SymTag.toInt(), address(Mask), Address.toLong(), address(EnumSymbolsCallback), address(UserContext), Options.toInt())

fun SymSearchW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, SymTag: UInt, Mask: CValuesRef<*>?, Address: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?, Options: UInt): Int = memScoped { SymSearchW(hProcess?.getPointer(this), BaseOfDll, Index, SymTag, Mask?.getPointer(this), Address, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this), Options) }

fun SymGetScope(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CPointer<*>?): Int = proc(procs, 217, "dbghelp.dll", "SymGetScope").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), address(Symbol))

fun SymGetScope(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymGetScope(hProcess?.getPointer(this), BaseOfDll, Index, Symbol?.getPointer(this)) }

fun SymGetScopeW(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CPointer<*>?): Int = proc(procs, 218, "dbghelp.dll", "SymGetScopeW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), address(Symbol))

fun SymGetScopeW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymGetScopeW(hProcess?.getPointer(this), BaseOfDll, Index, Symbol?.getPointer(this)) }

fun SymFromIndex(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CPointer<*>?): Int = proc(procs, 219, "dbghelp.dll", "SymFromIndex").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), address(Symbol))

fun SymFromIndex(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymFromIndex(hProcess?.getPointer(this), BaseOfDll, Index, Symbol?.getPointer(this)) }

fun SymFromIndexW(hProcess: CPointer<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CPointer<*>?): Int = proc(procs, 220, "dbghelp.dll", "SymFromIndexW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), Index.toInt(), address(Symbol))

fun SymFromIndexW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Index: UInt, Symbol: CValuesRef<*>?): Int = memScoped { SymFromIndexW(hProcess?.getPointer(this), BaseOfDll, Index, Symbol?.getPointer(this)) }

fun SymGetTypeInfo(hProcess: CPointer<*>?, ModBase: ULong, TypeId: UInt, GetType: Int, pInfo: CPointer<*>?): Int = proc(procs, 221, "dbghelp.dll", "SymGetTypeInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hProcess), ModBase.toLong(), TypeId.toInt(), GetType, address(pInfo))

fun SymGetTypeInfo(hProcess: CValuesRef<*>?, ModBase: ULong, TypeId: UInt, GetType: Int, pInfo: CValuesRef<*>?): Int = memScoped { SymGetTypeInfo(hProcess?.getPointer(this), ModBase, TypeId, GetType, pInfo?.getPointer(this)) }

fun SymGetTypeInfoEx(hProcess: CPointer<*>?, ModBase: ULong, Params: CPointer<*>?): Int = proc(procs, 222, "dbghelp.dll", "SymGetTypeInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), ModBase.toLong(), address(Params))

fun SymGetTypeInfoEx(hProcess: CValuesRef<*>?, ModBase: ULong, Params: CValuesRef<*>?): Int = memScoped { SymGetTypeInfoEx(hProcess?.getPointer(this), ModBase, Params?.getPointer(this)) }

fun SymEnumTypes(hProcess: CPointer<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 223, "dbghelp.dll", "SymEnumTypes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumTypes(hProcess: CValuesRef<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumTypes(hProcess?.getPointer(this), BaseOfDll, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumTypesW(hProcess: CPointer<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 224, "dbghelp.dll", "SymEnumTypesW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumTypesW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumTypesW(hProcess?.getPointer(this), BaseOfDll, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumTypesByName(hProcess: CPointer<*>?, BaseOfDll: ULong, mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 225, "dbghelp.dll", "SymEnumTypesByName").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(mask), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumTypesByName(hProcess: CValuesRef<*>?, BaseOfDll: ULong, mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumTypesByName(hProcess?.getPointer(this), BaseOfDll, mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumTypesByNameW(hProcess: CPointer<*>?, BaseOfDll: ULong, mask: CPointer<*>?, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 226, "dbghelp.dll", "SymEnumTypesByNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(mask), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumTypesByNameW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, mask: CValuesRef<*>?, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumTypesByNameW(hProcess?.getPointer(this), BaseOfDll, mask?.getPointer(this), EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymGetTypeFromName(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 227, "dbghelp.dll", "SymGetTypeFromName").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), address(Symbol))

fun SymGetTypeFromName(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetTypeFromName(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Symbol?.getPointer(this)) }

fun SymGetTypeFromNameW(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 228, "dbghelp.dll", "SymGetTypeFromNameW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), address(Symbol))

fun SymGetTypeFromNameW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetTypeFromNameW(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Symbol?.getPointer(this)) }

fun SymAddSymbol(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Address: ULong, Size: UInt, Flags: UInt): Int = proc(procs, 229, "dbghelp.dll", "SymAddSymbol").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), Address.toLong(), Size.toInt(), Flags.toInt())

fun SymAddSymbol(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Address: ULong, Size: UInt, Flags: UInt): Int = memScoped { SymAddSymbol(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Address, Size, Flags) }

fun SymAddSymbolW(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Address: ULong, Size: UInt, Flags: UInt): Int = proc(procs, 230, "dbghelp.dll", "SymAddSymbolW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), Address.toLong(), Size.toInt(), Flags.toInt())

fun SymAddSymbolW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Address: ULong, Size: UInt, Flags: UInt): Int = memScoped { SymAddSymbolW(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Address, Size, Flags) }

fun SymDeleteSymbol(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Address: ULong, Flags: UInt): Int = proc(procs, 231, "dbghelp.dll", "SymDeleteSymbol").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), Address.toLong(), Flags.toInt())

fun SymDeleteSymbol(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Address: ULong, Flags: UInt): Int = memScoped { SymDeleteSymbol(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Address, Flags) }

fun SymDeleteSymbolW(hProcess: CPointer<*>?, BaseOfDll: ULong, Name: CPointer<*>?, Address: ULong, Flags: UInt): Int = proc(procs, 232, "dbghelp.dll", "SymDeleteSymbolW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(Name), Address.toLong(), Flags.toInt())

fun SymDeleteSymbolW(hProcess: CValuesRef<*>?, BaseOfDll: ULong, Name: CValuesRef<*>?, Address: ULong, Flags: UInt): Int = memScoped { SymDeleteSymbolW(hProcess?.getPointer(this), BaseOfDll, Name?.getPointer(this), Address, Flags) }

fun SymRefreshModuleList(hProcess: CPointer<*>?): Int = proc(procs, 233, "dbghelp.dll", "SymRefreshModuleList").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun SymRefreshModuleList(hProcess: CValuesRef<*>?): Int = memScoped { SymRefreshModuleList(hProcess?.getPointer(this)) }

fun SymAddSourceStream(hProcess: CPointer<*>?, Base: ULong, StreamFile: CPointer<*>?, Buffer: CPointer<*>?, Size: ULong): Int = proc(procs, 234, "dbghelp.dll", "SymAddSourceStream").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(StreamFile), address(Buffer), Size.toLong())

fun SymAddSourceStream(hProcess: CValuesRef<*>?, Base: ULong, StreamFile: CValuesRef<*>?, Buffer: CValuesRef<*>?, Size: ULong): Int = memScoped { SymAddSourceStream(hProcess?.getPointer(this), Base, StreamFile?.getPointer(this), Buffer?.getPointer(this), Size) }

fun SymAddSourceStreamA(hProcess: CPointer<*>?, Base: ULong, StreamFile: CPointer<*>?, Buffer: CPointer<*>?, Size: ULong): Int = proc(procs, 235, "dbghelp.dll", "SymAddSourceStreamA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(StreamFile), address(Buffer), Size.toLong())

fun SymAddSourceStreamA(hProcess: CValuesRef<*>?, Base: ULong, StreamFile: CValuesRef<*>?, Buffer: CValuesRef<*>?, Size: ULong): Int = memScoped { SymAddSourceStreamA(hProcess?.getPointer(this), Base, StreamFile?.getPointer(this), Buffer?.getPointer(this), Size) }

fun SymAddSourceStreamW(hProcess: CPointer<*>?, Base: ULong, FileSpec: CPointer<*>?, Buffer: CPointer<*>?, Size: ULong): Int = proc(procs, 236, "dbghelp.dll", "SymAddSourceStreamW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), Base.toLong(), address(FileSpec), address(Buffer), Size.toLong())

fun SymAddSourceStreamW(hProcess: CValuesRef<*>?, Base: ULong, FileSpec: CValuesRef<*>?, Buffer: CValuesRef<*>?, Size: ULong): Int = memScoped { SymAddSourceStreamW(hProcess?.getPointer(this), Base, FileSpec?.getPointer(this), Buffer?.getPointer(this), Size) }

fun SymSrvIsStoreW(hProcess: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 237, "dbghelp.dll", "SymSrvIsStoreW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(path))

fun SymSrvIsStoreW(hProcess: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { SymSrvIsStoreW(hProcess?.getPointer(this), path?.getPointer(this)) }

fun SymSrvIsStore(hProcess: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 238, "dbghelp.dll", "SymSrvIsStore").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(path))

fun SymSrvIsStore(hProcess: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { SymSrvIsStore(hProcess?.getPointer(this), path?.getPointer(this)) }

fun SymSrvDeltaName(hProcess: CPointer<*>?, SymPath: CPointer<*>?, Type: CPointer<*>?, File1: CPointer<*>?, File2: CPointer<*>?): COpaquePointer? = proc(procs, 239, "dbghelp.dll", "SymSrvDeltaName").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(SymPath), address(Type), address(File1), address(File2)).toCPointer<COpaque>()

fun SymSrvDeltaName(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, Type: CValuesRef<*>?, File1: CValuesRef<*>?, File2: CValuesRef<*>?): COpaquePointer? = memScoped { SymSrvDeltaName(hProcess?.getPointer(this), SymPath?.getPointer(this), Type?.getPointer(this), File1?.getPointer(this), File2?.getPointer(this)) }

fun SymSrvDeltaNameW(hProcess: CPointer<*>?, SymPath: CPointer<*>?, Type: CPointer<*>?, File1: CPointer<*>?, File2: CPointer<*>?): COpaquePointer? = proc(procs, 240, "dbghelp.dll", "SymSrvDeltaNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(SymPath), address(Type), address(File1), address(File2)).toCPointer<COpaque>()

fun SymSrvDeltaNameW(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, Type: CValuesRef<*>?, File1: CValuesRef<*>?, File2: CValuesRef<*>?): COpaquePointer? = memScoped { SymSrvDeltaNameW(hProcess?.getPointer(this), SymPath?.getPointer(this), Type?.getPointer(this), File1?.getPointer(this), File2?.getPointer(this)) }

fun SymSrvGetSupplement(hProcess: CPointer<*>?, SymPath: CPointer<*>?, Node: CPointer<*>?, File: CPointer<*>?): COpaquePointer? = proc(procs, 241, "dbghelp.dll", "SymSrvGetSupplement").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(SymPath), address(Node), address(File)).toCPointer<COpaque>()

fun SymSrvGetSupplement(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, Node: CValuesRef<*>?, File: CValuesRef<*>?): COpaquePointer? = memScoped { SymSrvGetSupplement(hProcess?.getPointer(this), SymPath?.getPointer(this), Node?.getPointer(this), File?.getPointer(this)) }

fun SymSrvGetSupplementW(hProcess: CPointer<*>?, SymPath: CPointer<*>?, Node: CPointer<*>?, File: CPointer<*>?): COpaquePointer? = proc(procs, 242, "dbghelp.dll", "SymSrvGetSupplementW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hProcess), address(SymPath), address(Node), address(File)).toCPointer<COpaque>()

fun SymSrvGetSupplementW(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, Node: CValuesRef<*>?, File: CValuesRef<*>?): COpaquePointer? = memScoped { SymSrvGetSupplementW(hProcess?.getPointer(this), SymPath?.getPointer(this), Node?.getPointer(this), File?.getPointer(this)) }

fun SymSrvGetFileIndexes(File: CPointer<*>?, Id: CPointer<*>?, Val1: CPointer<*>?, Val2: CPointer<*>?, Flags: UInt): Int = proc(procs, 243, "dbghelp.dll", "SymSrvGetFileIndexes").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(File), address(Id), address(Val1), address(Val2), Flags.toInt())

fun SymSrvGetFileIndexes(File: CValuesRef<*>?, Id: CValuesRef<*>?, Val1: CValuesRef<*>?, Val2: CValuesRef<*>?, Flags: UInt): Int = memScoped { SymSrvGetFileIndexes(File?.getPointer(this), Id?.getPointer(this), Val1?.getPointer(this), Val2?.getPointer(this), Flags) }

fun SymSrvGetFileIndexesW(File: CPointer<*>?, Id: CPointer<*>?, Val1: CPointer<*>?, Val2: CPointer<*>?, Flags: UInt): Int = proc(procs, 244, "dbghelp.dll", "SymSrvGetFileIndexesW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(File), address(Id), address(Val1), address(Val2), Flags.toInt())

fun SymSrvGetFileIndexesW(File: CValuesRef<*>?, Id: CValuesRef<*>?, Val1: CValuesRef<*>?, Val2: CValuesRef<*>?, Flags: UInt): Int = memScoped { SymSrvGetFileIndexesW(File?.getPointer(this), Id?.getPointer(this), Val1?.getPointer(this), Val2?.getPointer(this), Flags) }

fun SymSrvGetFileIndexStringW(hProcess: CPointer<*>?, SrvPath: CPointer<*>?, File: CPointer<*>?, Index: CPointer<*>?, Size: ULong, Flags: UInt): Int = proc(procs, 245, "dbghelp.dll", "SymSrvGetFileIndexStringW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(SrvPath), address(File), address(Index), Size.toLong(), Flags.toInt())

fun SymSrvGetFileIndexStringW(hProcess: CValuesRef<*>?, SrvPath: CValuesRef<*>?, File: CValuesRef<*>?, Index: CValuesRef<*>?, Size: ULong, Flags: UInt): Int = memScoped { SymSrvGetFileIndexStringW(hProcess?.getPointer(this), SrvPath?.getPointer(this), File?.getPointer(this), Index?.getPointer(this), Size, Flags) }

fun SymSrvGetFileIndexString(hProcess: CPointer<*>?, SrvPath: CPointer<*>?, File: CPointer<*>?, Index: CPointer<*>?, Size: ULong, Flags: UInt): Int = proc(procs, 246, "dbghelp.dll", "SymSrvGetFileIndexString").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hProcess), address(SrvPath), address(File), address(Index), Size.toLong(), Flags.toInt())

fun SymSrvGetFileIndexString(hProcess: CValuesRef<*>?, SrvPath: CValuesRef<*>?, File: CValuesRef<*>?, Index: CValuesRef<*>?, Size: ULong, Flags: UInt): Int = memScoped { SymSrvGetFileIndexString(hProcess?.getPointer(this), SrvPath?.getPointer(this), File?.getPointer(this), Index?.getPointer(this), Size, Flags) }

fun SymSrvGetFileIndexInfo(File: CPointer<*>?, Info: CPointer<*>?, Flags: UInt): Int = proc(procs, 247, "dbghelp.dll", "SymSrvGetFileIndexInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(File), address(Info), Flags.toInt())

fun SymSrvGetFileIndexInfo(File: CValuesRef<*>?, Info: CValuesRef<*>?, Flags: UInt): Int = memScoped { SymSrvGetFileIndexInfo(File?.getPointer(this), Info?.getPointer(this), Flags) }

fun SymSrvGetFileIndexInfoW(File: CPointer<*>?, Info: CPointer<*>?, Flags: UInt): Int = proc(procs, 248, "dbghelp.dll", "SymSrvGetFileIndexInfoW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(File), address(Info), Flags.toInt())

fun SymSrvGetFileIndexInfoW(File: CValuesRef<*>?, Info: CValuesRef<*>?, Flags: UInt): Int = memScoped { SymSrvGetFileIndexInfoW(File?.getPointer(this), Info?.getPointer(this), Flags) }

fun SymSrvStoreSupplement(hProcess: CPointer<*>?, SrvPath: CPointer<*>?, Node: CPointer<*>?, File: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 249, "dbghelp.dll", "SymSrvStoreSupplement").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Long>>()!!(address(hProcess), address(SrvPath), address(Node), address(File), Flags.toInt()).toCPointer<COpaque>()

fun SymSrvStoreSupplement(hProcess: CValuesRef<*>?, SrvPath: CValuesRef<*>?, Node: CValuesRef<*>?, File: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SymSrvStoreSupplement(hProcess?.getPointer(this), SrvPath?.getPointer(this), Node?.getPointer(this), File?.getPointer(this), Flags) }

fun SymSrvStoreSupplementW(hProcess: CPointer<*>?, SymPath: CPointer<*>?, Node: CPointer<*>?, File: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 250, "dbghelp.dll", "SymSrvStoreSupplementW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Long>>()!!(address(hProcess), address(SymPath), address(Node), address(File), Flags.toInt()).toCPointer<COpaque>()

fun SymSrvStoreSupplementW(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, Node: CValuesRef<*>?, File: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SymSrvStoreSupplementW(hProcess?.getPointer(this), SymPath?.getPointer(this), Node?.getPointer(this), File?.getPointer(this), Flags) }

fun SymSrvStoreFile(hProcess: CPointer<*>?, SrvPath: CPointer<*>?, File: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 251, "dbghelp.dll", "SymSrvStoreFile").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(hProcess), address(SrvPath), address(File), Flags.toInt()).toCPointer<COpaque>()

fun SymSrvStoreFile(hProcess: CValuesRef<*>?, SrvPath: CValuesRef<*>?, File: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SymSrvStoreFile(hProcess?.getPointer(this), SrvPath?.getPointer(this), File?.getPointer(this), Flags) }

fun SymSrvStoreFileW(hProcess: CPointer<*>?, SrvPath: CPointer<*>?, File: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 252, "dbghelp.dll", "SymSrvStoreFileW").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(hProcess), address(SrvPath), address(File), Flags.toInt()).toCPointer<COpaque>()

fun SymSrvStoreFileW(hProcess: CValuesRef<*>?, SrvPath: CValuesRef<*>?, File: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SymSrvStoreFileW(hProcess?.getPointer(this), SrvPath?.getPointer(this), File?.getPointer(this), Flags) }

fun SymGetSymbolFile(hProcess: CPointer<*>?, SymPath: CPointer<*>?, ImageFile: CPointer<*>?, Type: UInt, SymbolFile: CPointer<*>?, cSymbolFile: ULong, DbgFile: CPointer<*>?, cDbgFile: ULong): Int = proc(procs, 253, "dbghelp.dll", "SymGetSymbolFile").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(SymPath), address(ImageFile), Type.toInt(), address(SymbolFile), cSymbolFile.toLong(), address(DbgFile), cDbgFile.toLong())

fun SymGetSymbolFile(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, ImageFile: CValuesRef<*>?, Type: UInt, SymbolFile: CValuesRef<*>?, cSymbolFile: ULong, DbgFile: CValuesRef<*>?, cDbgFile: ULong): Int = memScoped { SymGetSymbolFile(hProcess?.getPointer(this), SymPath?.getPointer(this), ImageFile?.getPointer(this), Type, SymbolFile?.getPointer(this), cSymbolFile, DbgFile?.getPointer(this), cDbgFile) }

fun SymGetSymbolFileW(hProcess: CPointer<*>?, SymPath: CPointer<*>?, ImageFile: CPointer<*>?, Type: UInt, SymbolFile: CPointer<*>?, cSymbolFile: ULong, DbgFile: CPointer<*>?, cDbgFile: ULong): Int = proc(procs, 254, "dbghelp.dll", "SymGetSymbolFileW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(SymPath), address(ImageFile), Type.toInt(), address(SymbolFile), cSymbolFile.toLong(), address(DbgFile), cDbgFile.toLong())

fun SymGetSymbolFileW(hProcess: CValuesRef<*>?, SymPath: CValuesRef<*>?, ImageFile: CValuesRef<*>?, Type: UInt, SymbolFile: CValuesRef<*>?, cSymbolFile: ULong, DbgFile: CValuesRef<*>?, cDbgFile: ULong): Int = memScoped { SymGetSymbolFileW(hProcess?.getPointer(this), SymPath?.getPointer(this), ImageFile?.getPointer(this), Type, SymbolFile?.getPointer(this), cSymbolFile, DbgFile?.getPointer(this), cDbgFile) }

fun DbgHelpCreateUserDump(FileName: CPointer<*>?, Callback: CPointer<*>?, UserData: CPointer<*>?): Int = proc(procs, 255, "dbghelp.dll", "DbgHelpCreateUserDump").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(Callback), address(UserData))

fun DbgHelpCreateUserDump(FileName: CValuesRef<*>?, Callback: CValuesRef<*>?, UserData: CValuesRef<*>?): Int = memScoped { DbgHelpCreateUserDump(FileName?.getPointer(this), Callback?.getPointer(this), UserData?.getPointer(this)) }

fun DbgHelpCreateUserDumpW(FileName: CPointer<*>?, Callback: CPointer<*>?, UserData: CPointer<*>?): Int = proc(procs, 256, "dbghelp.dll", "DbgHelpCreateUserDumpW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(Callback), address(UserData))

fun DbgHelpCreateUserDumpW(FileName: CValuesRef<*>?, Callback: CValuesRef<*>?, UserData: CValuesRef<*>?): Int = memScoped { DbgHelpCreateUserDumpW(FileName?.getPointer(this), Callback?.getPointer(this), UserData?.getPointer(this)) }

fun SymGetSymFromAddr64(hProcess: CPointer<*>?, qwAddr: ULong, pdwDisplacement: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 257, "dbghelp.dll", "SymGetSymFromAddr64").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), qwAddr.toLong(), address(pdwDisplacement), address(Symbol))

fun SymGetSymFromAddr64(hProcess: CValuesRef<*>?, qwAddr: ULong, pdwDisplacement: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetSymFromAddr64(hProcess?.getPointer(this), qwAddr, pdwDisplacement?.getPointer(this), Symbol?.getPointer(this)) }

fun SymGetSymFromName64(hProcess: CPointer<*>?, Name: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 258, "dbghelp.dll", "SymGetSymFromName64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(Name), address(Symbol))

fun SymGetSymFromName64(hProcess: CValuesRef<*>?, Name: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetSymFromName64(hProcess?.getPointer(this), Name?.getPointer(this), Symbol?.getPointer(this)) }

fun FindFileInPath(hprocess: CPointer<*>?, SearchPathA: CPointer<*>?, FileName: CPointer<*>?, id: CPointer<*>?, two: UInt, three: UInt, flags: UInt, FilePath: CPointer<*>?): Int = proc(procs, 259, "dbghelp.dll", "FindFileInPath").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(hprocess), address(SearchPathA), address(FileName), address(id), two.toInt(), three.toInt(), flags.toInt(), address(FilePath))

fun FindFileInPath(hprocess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, FileName: CValuesRef<*>?, id: CValuesRef<*>?, two: UInt, three: UInt, flags: UInt, FilePath: CValuesRef<*>?): Int = memScoped { FindFileInPath(hprocess?.getPointer(this), SearchPathA?.getPointer(this), FileName?.getPointer(this), id?.getPointer(this), two, three, flags, FilePath?.getPointer(this)) }

fun FindFileInSearchPath(hprocess: CPointer<*>?, SearchPathA: CPointer<*>?, FileName: CPointer<*>?, one: UInt, two: UInt, three: UInt, FilePath: CPointer<*>?): Int = proc(procs, 260, "dbghelp.dll", "FindFileInSearchPath").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(hprocess), address(SearchPathA), address(FileName), one.toInt(), two.toInt(), three.toInt(), address(FilePath))

fun FindFileInSearchPath(hprocess: CValuesRef<*>?, SearchPathA: CValuesRef<*>?, FileName: CValuesRef<*>?, one: UInt, two: UInt, three: UInt, FilePath: CValuesRef<*>?): Int = memScoped { FindFileInSearchPath(hprocess?.getPointer(this), SearchPathA?.getPointer(this), FileName?.getPointer(this), one, two, three, FilePath?.getPointer(this)) }

fun SymEnumSym(hProcess: CPointer<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 261, "dbghelp.dll", "SymEnumSym").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumSym(hProcess: CValuesRef<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumSym(hProcess?.getPointer(this), BaseOfDll, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumerateSymbols64(hProcess: CPointer<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 262, "dbghelp.dll", "SymEnumerateSymbols64").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumerateSymbols64(hProcess: CValuesRef<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumerateSymbols64(hProcess?.getPointer(this), BaseOfDll, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymEnumerateSymbolsW64(hProcess: CPointer<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 263, "dbghelp.dll", "SymEnumerateSymbolsW64").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProcess), BaseOfDll.toLong(), address(EnumSymbolsCallback), address(UserContext))

fun SymEnumerateSymbolsW64(hProcess: CValuesRef<*>?, BaseOfDll: ULong, EnumSymbolsCallback: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { SymEnumerateSymbolsW64(hProcess?.getPointer(this), BaseOfDll, EnumSymbolsCallback?.getPointer(this), UserContext?.getPointer(this)) }

fun SymLoadModule64(hProcess: CPointer<*>?, hFile: CPointer<*>?, ImageName: CPointer<*>?, ModuleName: CPointer<*>?, BaseOfDll: ULong, SizeOfDll: UInt): ULong = proc(procs, 264, "dbghelp.dll", "SymLoadModule64").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Long>>()!!(address(hProcess), address(hFile), address(ImageName), address(ModuleName), BaseOfDll.toLong(), SizeOfDll.toInt()).toULong()

fun SymLoadModule64(hProcess: CValuesRef<*>?, hFile: CValuesRef<*>?, ImageName: CValuesRef<*>?, ModuleName: CValuesRef<*>?, BaseOfDll: ULong, SizeOfDll: UInt): ULong = memScoped { SymLoadModule64(hProcess?.getPointer(this), hFile?.getPointer(this), ImageName?.getPointer(this), ModuleName?.getPointer(this), BaseOfDll, SizeOfDll) }

fun SymGetSymNext64(hProcess: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 265, "dbghelp.dll", "SymGetSymNext64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Symbol))

fun SymGetSymNext64(hProcess: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetSymNext64(hProcess?.getPointer(this), Symbol?.getPointer(this)) }

fun SymGetSymPrev64(hProcess: CPointer<*>?, Symbol: CPointer<*>?): Int = proc(procs, 266, "dbghelp.dll", "SymGetSymPrev64").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Symbol))

fun SymGetSymPrev64(hProcess: CValuesRef<*>?, Symbol: CValuesRef<*>?): Int = memScoped { SymGetSymPrev64(hProcess?.getPointer(this), Symbol?.getPointer(this)) }

fun SetCheckUserInterruptShared(lpStartAddress: CPointer<*>?): Unit = proc(procs, 267, "dbghelp.dll", "SetCheckUserInterruptShared").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpStartAddress))

fun SetCheckUserInterruptShared(lpStartAddress: CValuesRef<*>?): Unit = memScoped { SetCheckUserInterruptShared(lpStartAddress?.getPointer(this)) }

fun GetSymLoadError(): UInt = proc(procs, 268, "dbghelp.dll", "GetSymLoadError").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetSymLoadError(error: UInt): Unit = proc(procs, 269, "dbghelp.dll", "SetSymLoadError").toCPointer<CFunction<(Int) -> Unit>>()!!(error.toInt())

fun ReportSymbolLoadSummary(hProcess: CPointer<*>?, pLoadModule: CPointer<*>?, pSymbolData: CPointer<*>?): Int = proc(procs, 270, "dbghelp.dll", "ReportSymbolLoadSummary").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(pLoadModule), address(pSymbolData))

fun ReportSymbolLoadSummary(hProcess: CValuesRef<*>?, pLoadModule: CValuesRef<*>?, pSymbolData: CValuesRef<*>?): Int = memScoped { ReportSymbolLoadSummary(hProcess?.getPointer(this), pLoadModule?.getPointer(this), pSymbolData?.getPointer(this)) }

fun RemoveInvalidModuleList(hProcess: CPointer<*>?): Unit = proc(procs, 271, "dbghelp.dll", "RemoveInvalidModuleList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hProcess))

fun RemoveInvalidModuleList(hProcess: CValuesRef<*>?): Unit = memScoped { RemoveInvalidModuleList(hProcess?.getPointer(this)) }

fun RangeMapCreate(): COpaquePointer? = proc(procs, 272, "dbghelp.dll", "RangeMapCreate").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun RangeMapFree(RmapHandle: CPointer<*>?): Unit = proc(procs, 273, "dbghelp.dll", "RangeMapFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(RmapHandle))

fun RangeMapFree(RmapHandle: CValuesRef<*>?): Unit = memScoped { RangeMapFree(RmapHandle?.getPointer(this)) }

fun RangeMapAddPeImageSections(RmapHandle: CPointer<*>?, ImageName: CPointer<*>?, MappedImage: CPointer<*>?, MappingBytes: UInt, ImageBase: ULong, UserTag: ULong, MappingFlags: UInt): Int = proc(procs, 274, "dbghelp.dll", "RangeMapAddPeImageSections").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(RmapHandle), address(ImageName), address(MappedImage), MappingBytes.toInt(), ImageBase.toLong(), UserTag.toLong(), MappingFlags.toInt())

fun RangeMapAddPeImageSections(RmapHandle: CValuesRef<*>?, ImageName: CValuesRef<*>?, MappedImage: CValuesRef<*>?, MappingBytes: UInt, ImageBase: ULong, UserTag: ULong, MappingFlags: UInt): Int = memScoped { RangeMapAddPeImageSections(RmapHandle?.getPointer(this), ImageName?.getPointer(this), MappedImage?.getPointer(this), MappingBytes, ImageBase, UserTag, MappingFlags) }

fun RangeMapRemove(RmapHandle: CPointer<*>?, UserTag: ULong): Int = proc(procs, 275, "dbghelp.dll", "RangeMapRemove").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RmapHandle), UserTag.toLong())

fun RangeMapRemove(RmapHandle: CValuesRef<*>?, UserTag: ULong): Int = memScoped { RangeMapRemove(RmapHandle?.getPointer(this), UserTag) }

fun RangeMapRead(RmapHandle: CPointer<*>?, Offset: ULong, Buffer: CPointer<*>?, RequestBytes: UInt, Flags: UInt, DoneBytes: CPointer<*>?): Int = proc(procs, 276, "dbghelp.dll", "RangeMapRead").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(RmapHandle), Offset.toLong(), address(Buffer), RequestBytes.toInt(), Flags.toInt(), address(DoneBytes))

fun RangeMapRead(RmapHandle: CValuesRef<*>?, Offset: ULong, Buffer: CValuesRef<*>?, RequestBytes: UInt, Flags: UInt, DoneBytes: CValuesRef<*>?): Int = memScoped { RangeMapRead(RmapHandle?.getPointer(this), Offset, Buffer?.getPointer(this), RequestBytes, Flags, DoneBytes?.getPointer(this)) }

fun RangeMapWrite(RmapHandle: CPointer<*>?, Offset: ULong, Buffer: CPointer<*>?, RequestBytes: UInt, Flags: UInt, DoneBytes: CPointer<*>?): Int = proc(procs, 277, "dbghelp.dll", "RangeMapWrite").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(RmapHandle), Offset.toLong(), address(Buffer), RequestBytes.toInt(), Flags.toInt(), address(DoneBytes))

fun RangeMapWrite(RmapHandle: CValuesRef<*>?, Offset: ULong, Buffer: CValuesRef<*>?, RequestBytes: UInt, Flags: UInt, DoneBytes: CValuesRef<*>?): Int = memScoped { RangeMapWrite(RmapHandle?.getPointer(this), Offset, Buffer?.getPointer(this), RequestBytes, Flags, DoneBytes?.getPointer(this)) }

fun MessageBeep(uType: UInt): Int = proc(procs, 278, "USER32.dll", "MessageBeep").toCPointer<CFunction<(Int) -> Int>>()!!(uType.toInt())

fun FatalExit(ExitCode: Int): Unit = proc(procs, 279, "KERNEL32.dll", "FatalExit").toCPointer<CFunction<(Int) -> Unit>>()!!(ExitCode)

fun GetThreadSelectorEntry(hThread: CPointer<*>?, dwSelector: UInt, lpSelectorEntry: CPointer<*>?): Int = proc(procs, 280, "KERNEL32.dll", "GetThreadSelectorEntry").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hThread), dwSelector.toInt(), address(lpSelectorEntry))

fun GetThreadSelectorEntry(hThread: CValuesRef<*>?, dwSelector: UInt, lpSelectorEntry: CValuesRef<*>?): Int = memScoped { GetThreadSelectorEntry(hThread?.getPointer(this), dwSelector, lpSelectorEntry?.getPointer(this)) }

fun Wow64GetThreadSelectorEntry(hThread: CPointer<*>?, dwSelector: UInt, lpSelectorEntry: CPointer<*>?): Int = proc(procs, 281, "KERNEL32.dll", "Wow64GetThreadSelectorEntry").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hThread), dwSelector.toInt(), address(lpSelectorEntry))

fun Wow64GetThreadSelectorEntry(hThread: CValuesRef<*>?, dwSelector: UInt, lpSelectorEntry: CValuesRef<*>?): Int = memScoped { Wow64GetThreadSelectorEntry(hThread?.getPointer(this), dwSelector, lpSelectorEntry?.getPointer(this)) }

fun DebugSetProcessKillOnExit(KillOnExit: Int): Int = proc(procs, 282, "KERNEL32.dll", "DebugSetProcessKillOnExit").toCPointer<CFunction<(Int) -> Int>>()!!(KillOnExit)

fun DebugBreakProcess(Process: CPointer<*>?): Int = proc(procs, 283, "KERNEL32.dll", "DebugBreakProcess").toCPointer<CFunction<(Long) -> Int>>()!!(address(Process))

fun DebugBreakProcess(Process: CValuesRef<*>?): Int = memScoped { DebugBreakProcess(Process?.getPointer(this)) }

fun FormatMessageA(dwFlags: UInt, lpSource: CPointer<*>?, dwMessageId: UInt, dwLanguageId: UInt, lpBuffer: CPointer<*>?, nSize: UInt, Arguments: CPointer<*>?): UInt = proc(procs, 284, "KERNEL32.dll", "FormatMessageA").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(lpSource), dwMessageId.toInt(), dwLanguageId.toInt(), address(lpBuffer), nSize.toInt(), address(Arguments)).toUInt()

fun FormatMessageA(dwFlags: UInt, lpSource: CValuesRef<*>?, dwMessageId: UInt, dwLanguageId: UInt, lpBuffer: CValuesRef<*>?, nSize: UInt, Arguments: CValuesRef<*>?): UInt = memScoped { FormatMessageA(dwFlags, lpSource?.getPointer(this), dwMessageId, dwLanguageId, lpBuffer?.getPointer(this), nSize, Arguments?.getPointer(this)) }

fun FormatMessageW(dwFlags: UInt, lpSource: CPointer<*>?, dwMessageId: UInt, dwLanguageId: UInt, lpBuffer: CPointer<*>?, nSize: UInt, Arguments: CPointer<*>?): UInt = proc(procs, 285, "KERNEL32.dll", "FormatMessageW").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(lpSource), dwMessageId.toInt(), dwLanguageId.toInt(), address(lpBuffer), nSize.toInt(), address(Arguments)).toUInt()

fun FormatMessageW(dwFlags: UInt, lpSource: CValuesRef<*>?, dwMessageId: UInt, dwLanguageId: UInt, lpBuffer: CValuesRef<*>?, nSize: UInt, Arguments: CValuesRef<*>?): UInt = memScoped { FormatMessageW(dwFlags, lpSource?.getPointer(this), dwMessageId, dwLanguageId, lpBuffer?.getPointer(this), nSize, Arguments?.getPointer(this)) }

fun CopyContext(Destination: CPointer<*>?, ContextFlags: UInt, Source: CPointer<*>?): Int = proc(procs, 286, "KERNEL32.dll", "CopyContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Destination), ContextFlags.toInt(), address(Source))

fun CopyContext(Destination: CValuesRef<*>?, ContextFlags: UInt, Source: CValuesRef<*>?): Int = memScoped { CopyContext(Destination?.getPointer(this), ContextFlags, Source?.getPointer(this)) }

fun InitializeContext(Buffer: CPointer<*>?, ContextFlags: UInt, Context: CPointer<*>?, ContextLength: CPointer<*>?): Int = proc(procs, 287, "KERNEL32.dll", "InitializeContext").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Buffer), ContextFlags.toInt(), address(Context), address(ContextLength))

fun InitializeContext(Buffer: CValuesRef<*>?, ContextFlags: UInt, Context: CValuesRef<*>?, ContextLength: CValuesRef<*>?): Int = memScoped { InitializeContext(Buffer?.getPointer(this), ContextFlags, Context?.getPointer(this), ContextLength?.getPointer(this)) }

fun InitializeContext2(Buffer: CPointer<*>?, ContextFlags: UInt, Context: CPointer<*>?, ContextLength: CPointer<*>?, XStateCompactionMask: ULong): Int = proc(procs, 288, "KERNEL32.dll", "InitializeContext2").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Buffer), ContextFlags.toInt(), address(Context), address(ContextLength), XStateCompactionMask.toLong())

fun InitializeContext2(Buffer: CValuesRef<*>?, ContextFlags: UInt, Context: CValuesRef<*>?, ContextLength: CValuesRef<*>?, XStateCompactionMask: ULong): Int = memScoped { InitializeContext2(Buffer?.getPointer(this), ContextFlags, Context?.getPointer(this), ContextLength?.getPointer(this), XStateCompactionMask) }

fun GetEnabledXStateFeatures(): ULong = proc(procs, 289, "KERNEL32.dll", "GetEnabledXStateFeatures").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun GetXStateFeaturesMask(Context: CPointer<*>?, FeatureMask: CPointer<*>?): Int = proc(procs, 290, "KERNEL32.dll", "GetXStateFeaturesMask").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Context), address(FeatureMask))

fun GetXStateFeaturesMask(Context: CValuesRef<*>?, FeatureMask: CValuesRef<*>?): Int = memScoped { GetXStateFeaturesMask(Context?.getPointer(this), FeatureMask?.getPointer(this)) }

fun LocateXStateFeature(Context: CPointer<*>?, FeatureId: UInt, Length: CPointer<*>?): COpaquePointer? = proc(procs, 291, "KERNEL32.dll", "LocateXStateFeature").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(Context), FeatureId.toInt(), address(Length)).toCPointer<COpaque>()

fun LocateXStateFeature(Context: CValuesRef<*>?, FeatureId: UInt, Length: CValuesRef<*>?): COpaquePointer? = memScoped { LocateXStateFeature(Context?.getPointer(this), FeatureId, Length?.getPointer(this)) }

fun SetXStateFeaturesMask(Context: CPointer<*>?, FeatureMask: ULong): Int = proc(procs, 292, "KERNEL32.dll", "SetXStateFeaturesMask").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Context), FeatureMask.toLong())

fun SetXStateFeaturesMask(Context: CValuesRef<*>?, FeatureMask: ULong): Int = memScoped { SetXStateFeaturesMask(Context?.getPointer(this), FeatureMask) }

typealias BUGCHECK_ERROR = UInt

const val HARDWARE_PROFILE_UNDOCKED_STRING: UInt = 0x40010001u

const val HARDWARE_PROFILE_DOCKED_STRING: UInt = 0x40010002u

const val HARDWARE_PROFILE_UNKNOWN_STRING: UInt = 0x40010003u

const val WINDOWS_NT_BANNER: UInt = 0x4000007eu

const val WINDOWS_NT_CSD_STRING: UInt = 0x40000087u

const val WINDOWS_NT_INFO_STRING: UInt = 0x40000088u

const val WINDOWS_NT_MP_STRING: UInt = 0x40000089u

const val THREAD_TERMINATE_HELD_MUTEX: UInt = 0x4000008au

const val WINDOWS_NT_INFO_STRING_PLURAL: UInt = 0x4000009du

const val WINDOWS_NT_RC_STRING: UInt = 0x4000009eu

const val APC_INDEX_MISMATCH: UInt = 0x1u

const val DEVICE_QUEUE_NOT_BUSY: UInt = 0x2u

const val INVALID_AFFINITY_SET: UInt = 0x3u

const val INVALID_DATA_ACCESS_TRAP: UInt = 0x4u

const val INVALID_PROCESS_ATTACH_ATTEMPT: UInt = 0x5u

const val INVALID_PROCESS_DETACH_ATTEMPT: UInt = 0x6u

const val INVALID_SOFTWARE_INTERRUPT: UInt = 0x7u

const val IRQL_NOT_DISPATCH_LEVEL: UInt = 0x8u

const val IRQL_NOT_GREATER_OR_EQUAL: UInt = 0x9u

const val IRQL_NOT_LESS_OR_EQUAL: UInt = 0xau

const val NO_EXCEPTION_HANDLING_SUPPORT: UInt = 0xbu

const val MAXIMUM_WAIT_OBJECTS_EXCEEDED: UInt = 0xcu

const val MUTEX_LEVEL_NUMBER_VIOLATION: UInt = 0xdu

const val NO_USER_MODE_CONTEXT: UInt = 0xeu

const val SPIN_LOCK_ALREADY_OWNED: UInt = 0xfu

const val SPIN_LOCK_NOT_OWNED: UInt = 0x10u

const val THREAD_NOT_MUTEX_OWNER: UInt = 0x11u

const val TRAP_CAUSE_UNKNOWN: UInt = 0x12u

const val EMPTY_THREAD_REAPER_LIST: UInt = 0x13u

const val CREATE_DELETE_LOCK_NOT_LOCKED: UInt = 0x14u

const val LAST_CHANCE_CALLED_FROM_KMODE: UInt = 0x15u

const val CID_HANDLE_CREATION: UInt = 0x16u

const val CID_HANDLE_DELETION: UInt = 0x17u

const val REFERENCE_BY_POINTER: UInt = 0x18u

const val BAD_POOL_HEADER: UInt = 0x19u

const val MEMORY_MANAGEMENT: UInt = 0x1au

const val PFN_SHARE_COUNT: UInt = 0x1bu

const val PFN_REFERENCE_COUNT: UInt = 0x1cu

const val NO_SPIN_LOCK_AVAILABLE: UInt = 0x1du

const val KMODE_EXCEPTION_NOT_HANDLED: UInt = 0x1eu

const val SHARED_RESOURCE_CONV_ERROR: UInt = 0x1fu

const val KERNEL_APC_PENDING_DURING_EXIT: UInt = 0x20u

const val QUOTA_UNDERFLOW: UInt = 0x21u

const val FILE_SYSTEM: UInt = 0x22u

const val FAT_FILE_SYSTEM: UInt = 0x23u

const val NTFS_FILE_SYSTEM: UInt = 0x24u

const val NPFS_FILE_SYSTEM: UInt = 0x25u

const val CDFS_FILE_SYSTEM: UInt = 0x26u

const val RDR_FILE_SYSTEM: UInt = 0x27u

const val CORRUPT_ACCESS_TOKEN: UInt = 0x28u

const val SECURITY_SYSTEM: UInt = 0x29u

const val INCONSISTENT_IRP: UInt = 0x2au

const val PANIC_STACK_SWITCH: UInt = 0x2bu

const val PORT_DRIVER_INTERNAL: UInt = 0x2cu

const val SCSI_DISK_DRIVER_INTERNAL: UInt = 0x2du

const val DATA_BUS_ERROR: UInt = 0x2eu

const val INSTRUCTION_BUS_ERROR: UInt = 0x2fu

const val SET_OF_INVALID_CONTEXT: UInt = 0x30u

const val PHASE0_INITIALIZATION_FAILED: UInt = 0x31u

const val PHASE1_INITIALIZATION_FAILED: UInt = 0x32u

const val UNEXPECTED_INITIALIZATION_CALL: UInt = 0x33u

const val CACHE_MANAGER: UInt = 0x34u

const val NO_MORE_IRP_STACK_LOCATIONS: UInt = 0x35u

const val DEVICE_REFERENCE_COUNT_NOT_ZERO: UInt = 0x36u

const val FLOPPY_INTERNAL_ERROR: UInt = 0x37u

const val SERIAL_DRIVER_INTERNAL: UInt = 0x38u

const val SYSTEM_EXIT_OWNED_MUTEX: UInt = 0x39u

const val SYSTEM_UNWIND_PREVIOUS_USER: UInt = 0x3au

const val SYSTEM_SERVICE_EXCEPTION: UInt = 0x3bu

const val INTERRUPT_UNWIND_ATTEMPTED: UInt = 0x3cu

const val INTERRUPT_EXCEPTION_NOT_HANDLED: UInt = 0x3du

const val MULTIPROCESSOR_CONFIGURATION_NOT_SUPPORTED: UInt = 0x3eu

const val NO_MORE_SYSTEM_PTES: UInt = 0x3fu

const val TARGET_MDL_TOO_SMALL: UInt = 0x40u

const val MUST_SUCCEED_POOL_EMPTY: UInt = 0x41u

const val ATDISK_DRIVER_INTERNAL: UInt = 0x42u

const val NO_SUCH_PARTITION: UInt = 0x43u

const val MULTIPLE_IRP_COMPLETE_REQUESTS: UInt = 0x44u

const val INSUFFICIENT_SYSTEM_MAP_REGS: UInt = 0x45u

const val DEREF_UNKNOWN_LOGON_SESSION: UInt = 0x46u

const val REF_UNKNOWN_LOGON_SESSION: UInt = 0x47u

const val CANCEL_STATE_IN_COMPLETED_IRP: UInt = 0x48u

const val PAGE_FAULT_WITH_INTERRUPTS_OFF: UInt = 0x49u

const val IRQL_GT_ZERO_AT_SYSTEM_SERVICE: UInt = 0x4au

const val STREAMS_INTERNAL_ERROR: UInt = 0x4bu

const val FATAL_UNHANDLED_HARD_ERROR: UInt = 0x4cu

const val NO_PAGES_AVAILABLE: UInt = 0x4du

const val PFN_LIST_CORRUPT: UInt = 0x4eu

const val NDIS_INTERNAL_ERROR: UInt = 0x4fu

const val PAGE_FAULT_IN_NONPAGED_AREA: UInt = 0x50u

const val PAGE_FAULT_IN_NONPAGED_AREA_M: UInt = 0x10000050u

const val REGISTRY_ERROR: UInt = 0x51u

const val MAILSLOT_FILE_SYSTEM: UInt = 0x52u

const val NO_BOOT_DEVICE: UInt = 0x53u

const val LM_SERVER_INTERNAL_ERROR: UInt = 0x54u

const val DATA_COHERENCY_EXCEPTION: UInt = 0x55u

const val INSTRUCTION_COHERENCY_EXCEPTION: UInt = 0x56u

const val XNS_INTERNAL_ERROR: UInt = 0x57u

const val VOLMGRX_INTERNAL_ERROR: UInt = 0x58u

const val PINBALL_FILE_SYSTEM: UInt = 0x59u

const val CRITICAL_SERVICE_FAILED: UInt = 0x5au

const val SET_ENV_VAR_FAILED: UInt = 0x5bu

const val HAL_INITIALIZATION_FAILED: UInt = 0x5cu

const val UNSUPPORTED_PROCESSOR: UInt = 0x5du

const val OBJECT_INITIALIZATION_FAILED: UInt = 0x5eu

const val SECURITY_INITIALIZATION_FAILED: UInt = 0x5fu

const val PROCESS_INITIALIZATION_FAILED: UInt = 0x60u

const val HAL1_INITIALIZATION_FAILED: UInt = 0x61u

const val OBJECT1_INITIALIZATION_FAILED: UInt = 0x62u

const val SECURITY1_INITIALIZATION_FAILED: UInt = 0x63u

const val SYMBOLIC_INITIALIZATION_FAILED: UInt = 0x64u

const val MEMORY1_INITIALIZATION_FAILED: UInt = 0x65u

const val CACHE_INITIALIZATION_FAILED: UInt = 0x66u

const val CONFIG_INITIALIZATION_FAILED: UInt = 0x67u

const val FILE_INITIALIZATION_FAILED: UInt = 0x68u

const val IO1_INITIALIZATION_FAILED: UInt = 0x69u

const val LPC_INITIALIZATION_FAILED: UInt = 0x6au

const val PROCESS1_INITIALIZATION_FAILED: UInt = 0x6bu

const val REFMON_INITIALIZATION_FAILED: UInt = 0x6cu

const val SESSION1_INITIALIZATION_FAILED: UInt = 0x6du

const val BOOTPROC_INITIALIZATION_FAILED: UInt = 0x6eu

const val VSL_INITIALIZATION_FAILED: UInt = 0x6fu

const val SOFT_RESTART_FATAL_ERROR: UInt = 0x70u

const val SOFT_RESTART_LIVE_DUMP: UInt = 0x71u

const val ASSIGN_DRIVE_LETTERS_FAILED: UInt = 0x72u

const val CONFIG_LIST_FAILED: UInt = 0x73u

const val BAD_SYSTEM_CONFIG_INFO: UInt = 0x74u

const val CANNOT_WRITE_CONFIGURATION: UInt = 0x75u

const val PROCESS_HAS_LOCKED_PAGES: UInt = 0x76u

const val KERNEL_STACK_INPAGE_ERROR: UInt = 0x77u

const val PHASE0_EXCEPTION: UInt = 0x78u

const val MISMATCHED_HAL: UInt = 0x79u

const val KERNEL_DATA_INPAGE_ERROR: UInt = 0x7au

const val INACCESSIBLE_BOOT_DEVICE: UInt = 0x7bu

const val BUGCODE_NDIS_DRIVER: UInt = 0x7cu

const val INSTALL_MORE_MEMORY: UInt = 0x7du

const val SYSTEM_THREAD_EXCEPTION_NOT_HANDLED: UInt = 0x7eu

const val SYSTEM_THREAD_EXCEPTION_NOT_HANDLED_M: UInt = 0x1000007eu

const val UNEXPECTED_KERNEL_MODE_TRAP: UInt = 0x7fu

const val UNEXPECTED_KERNEL_MODE_TRAP_M: UInt = 0x1000007fu

const val NMI_HARDWARE_FAILURE: UInt = 0x80u

const val SPIN_LOCK_INIT_FAILURE: UInt = 0x81u

const val DFS_FILE_SYSTEM: UInt = 0x82u

const val OFS_FILE_SYSTEM: UInt = 0x83u

const val RECOM_DRIVER: UInt = 0x84u

const val SETUP_FAILURE: UInt = 0x85u

const val AUDIT_FAILURE: UInt = 0x86u

const val MBR_CHECKSUM_MISMATCH: UInt = 0x8bu

const val KERNEL_MODE_EXCEPTION_NOT_HANDLED: UInt = 0x8eu

const val KERNEL_MODE_EXCEPTION_NOT_HANDLED_M: UInt = 0x1000008eu

const val PP0_INITIALIZATION_FAILED: UInt = 0x8fu

const val PP1_INITIALIZATION_FAILED: UInt = 0x90u

const val WIN32K_INIT_OR_RIT_FAILURE: UInt = 0x91u

const val UP_DRIVER_ON_MP_SYSTEM: UInt = 0x92u

const val INVALID_KERNEL_HANDLE: UInt = 0x93u

const val KERNEL_STACK_LOCKED_AT_EXIT: UInt = 0x94u

const val PNP_INTERNAL_ERROR: UInt = 0x95u

const val INVALID_WORK_QUEUE_ITEM: UInt = 0x96u

const val BOUND_IMAGE_UNSUPPORTED: UInt = 0x97u

const val END_OF_NT_EVALUATION_PERIOD: UInt = 0x98u

const val INVALID_REGION_OR_SEGMENT: UInt = 0x99u

const val SYSTEM_LICENSE_VIOLATION: UInt = 0x9au

const val UDFS_FILE_SYSTEM: UInt = 0x9bu

const val MACHINE_CHECK_EXCEPTION: UInt = 0x9cu

const val USER_MODE_HEALTH_MONITOR: UInt = 0x9eu

const val DRIVER_POWER_STATE_FAILURE: UInt = 0x9fu

const val INTERNAL_POWER_ERROR: UInt = 0xa0u

const val PCI_BUS_DRIVER_INTERNAL: UInt = 0xa1u

const val MEMORY_IMAGE_CORRUPT: UInt = 0xa2u

const val ACPI_DRIVER_INTERNAL: UInt = 0xa3u

const val CNSS_FILE_SYSTEM_FILTER: UInt = 0xa4u

const val ACPI_BIOS_ERROR: UInt = 0xa5u

const val FP_EMULATION_ERROR: UInt = 0xa6u

const val BAD_EXHANDLE: UInt = 0xa7u

const val BOOTING_IN_SAFEMODE_MINIMAL: UInt = 0xa8u

const val BOOTING_IN_SAFEMODE_NETWORK: UInt = 0xa9u

const val BOOTING_IN_SAFEMODE_DSREPAIR: UInt = 0xaau

const val SESSION_HAS_VALID_POOL_ON_EXIT: UInt = 0xabu

const val HAL_MEMORY_ALLOCATION: UInt = 0xacu

const val VIDEO_DRIVER_DEBUG_REPORT_REQUEST: UInt = 0x400000adu

const val BGI_DETECTED_VIOLATION: UInt = 0xb1u

const val VIDEO_DRIVER_INIT_FAILURE: UInt = 0xb4u

const val BOOTLOG_LOADED: UInt = 0xb5u

const val BOOTLOG_NOT_LOADED: UInt = 0xb6u

const val BOOTLOG_ENABLED: UInt = 0xb7u

const val ATTEMPTED_SWITCH_FROM_DPC: UInt = 0xb8u

const val CHIPSET_DETECTED_ERROR: UInt = 0xb9u

const val SESSION_HAS_VALID_VIEWS_ON_EXIT: UInt = 0xbau

const val NETWORK_BOOT_INITIALIZATION_FAILED: UInt = 0xbbu

const val NETWORK_BOOT_DUPLICATE_ADDRESS: UInt = 0xbcu

const val INVALID_HIBERNATED_STATE: UInt = 0xbdu

const val ATTEMPTED_WRITE_TO_READONLY_MEMORY: UInt = 0xbeu

const val MUTEX_ALREADY_OWNED: UInt = 0xbfu

const val PCI_CONFIG_SPACE_ACCESS_FAILURE: UInt = 0xc0u

const val SPECIAL_POOL_DETECTED_MEMORY_CORRUPTION: UInt = 0xc1u

const val BAD_POOL_CALLER: UInt = 0xc2u

const val SYSTEM_IMAGE_BAD_SIGNATURE: UInt = 0xc3u

const val DRIVER_VERIFIER_DETECTED_VIOLATION: UInt = 0xc4u

const val DRIVER_CORRUPTED_EXPOOL: UInt = 0xc5u

const val DRIVER_CAUGHT_MODIFYING_FREED_POOL: UInt = 0xc6u

const val TIMER_OR_DPC_INVALID: UInt = 0xc7u

const val IRQL_UNEXPECTED_VALUE: UInt = 0xc8u

const val DRIVER_VERIFIER_IOMANAGER_VIOLATION: UInt = 0xc9u

const val PNP_DETECTED_FATAL_ERROR: UInt = 0xcau

const val DRIVER_LEFT_LOCKED_PAGES_IN_PROCESS: UInt = 0xcbu

const val PAGE_FAULT_IN_FREED_SPECIAL_POOL: UInt = 0xccu

const val PAGE_FAULT_BEYOND_END_OF_ALLOCATION: UInt = 0xcdu

const val DRIVER_UNLOADED_WITHOUT_CANCELLING_PENDING_OPERATIONS: UInt = 0xceu

const val TERMINAL_SERVER_DRIVER_MADE_INCORRECT_MEMORY_REFERENCE: UInt = 0xcfu

const val DRIVER_CORRUPTED_MMPOOL: UInt = 0xd0u

const val DRIVER_IRQL_NOT_LESS_OR_EQUAL: UInt = 0xd1u

const val BUGCODE_ID_DRIVER: UInt = 0xd2u

const val DRIVER_PORTION_MUST_BE_NONPAGED: UInt = 0xd3u

const val SYSTEM_SCAN_AT_RAISED_IRQL_CAUGHT_IMPROPER_DRIVER_UNLOAD: UInt = 0xd4u

const val DRIVER_PAGE_FAULT_IN_FREED_SPECIAL_POOL: UInt = 0xd5u

const val DRIVER_PAGE_FAULT_BEYOND_END_OF_ALLOCATION: UInt = 0xd6u

const val DRIVER_PAGE_FAULT_BEYOND_END_OF_ALLOCATION_M: UInt = 0x100000d6u

const val DRIVER_UNMAPPING_INVALID_VIEW: UInt = 0xd7u

const val DRIVER_USED_EXCESSIVE_PTES: UInt = 0xd8u

const val LOCKED_PAGES_TRACKER_CORRUPTION: UInt = 0xd9u

const val SYSTEM_PTE_MISUSE: UInt = 0xdau

const val DRIVER_CORRUPTED_SYSPTES: UInt = 0xdbu

const val DRIVER_INVALID_STACK_ACCESS: UInt = 0xdcu

const val DRIVER_VERIFIER_MISMATCH: UInt = 0xddu

const val POOL_CORRUPTION_IN_FILE_AREA: UInt = 0xdeu

const val IMPERSONATING_WORKER_THREAD: UInt = 0xdfu

const val ACPI_BIOS_FATAL_ERROR: UInt = 0xe0u

const val WORKER_THREAD_RETURNED_AT_BAD_IRQL: UInt = 0xe1u

const val MANUALLY_INITIATED_CRASH: UInt = 0xe2u

const val RESOURCE_NOT_OWNED: UInt = 0xe3u

const val WORKER_INVALID: UInt = 0xe4u

const val POWER_FAILURE_SIMULATE: UInt = 0xe5u

const val DRIVER_VERIFIER_DMA_VIOLATION: UInt = 0xe6u

const val INVALID_FLOATING_POINT_STATE: UInt = 0xe7u

const val INVALID_CANCEL_OF_FILE_OPEN: UInt = 0xe8u

const val ACTIVE_EX_WORKER_THREAD_TERMINATION: UInt = 0xe9u

const val SAVER_UNSPECIFIED: UInt = 0xf000u

const val SAVER_BLANKSCREEN: UInt = 0xf002u

const val SAVER_INPUT: UInt = 0xf003u

const val SAVER_WATCHDOG: UInt = 0xf004u

const val SAVER_STARTNOTVISIBLE: UInt = 0xf005u

const val SAVER_NAVIGATIONMODEL: UInt = 0xf006u

const val SAVER_OUTOFMEMORY: UInt = 0xf007u

const val SAVER_GRAPHICS: UInt = 0xf008u

const val SAVER_NAVSERVERTIMEOUT: UInt = 0xf009u

const val SAVER_CHROMEPROCESSCRASH: UInt = 0xf00au

const val SAVER_NOTIFICATIONDISMISSAL: UInt = 0xf00bu

const val SAVER_SPEECHDISMISSAL: UInt = 0xf00cu

const val SAVER_CALLDISMISSAL: UInt = 0xf00du

const val SAVER_APPBARDISMISSAL: UInt = 0xf00eu

const val SAVER_RILADAPTATIONCRASH: UInt = 0xf00fu

const val SAVER_APPLISTUNREACHABLE: UInt = 0xf010u

const val SAVER_REPORTNOTIFICATIONFAILURE: UInt = 0xf011u

const val SAVER_UNEXPECTEDSHUTDOWN: UInt = 0xf012u

const val SAVER_RPCFAILURE: UInt = 0xf013u

const val SAVER_AUXILIARYFULLDUMP: UInt = 0xf014u

const val SAVER_ACCOUNTPROVSVCINITFAILURE: UInt = 0xf015u

const val SAVER_MTBFCOMMANDTIMEOUT: UInt = 0x315u

const val SAVER_MTBFCOMMANDHANG: UInt = 0xf101u

const val SAVER_MTBFPASSBUGCHECK: UInt = 0xf102u

const val SAVER_MTBFIOERROR: UInt = 0xf103u

const val SAVER_RENDERTHREADHANG: UInt = 0xf200u

const val SAVER_RENDERMOBILEUIOOM: UInt = 0xf201u

const val SAVER_DEVICEUPDATEUNSPECIFIED: UInt = 0xf300u

const val SAVER_AUDIODRIVERHANG: UInt = 0xf400u

const val SAVER_BATTERYPULLOUT: UInt = 0xf500u

const val SAVER_MEDIACORETESTHANG: UInt = 0xf600u

const val SAVER_RESOURCEMANAGEMENT: UInt = 0xf700u

const val SAVER_CAPTURESERVICE: UInt = 0xf800u

const val SAVER_WAITFORSHELLREADY: UInt = 0xf900u

const val SAVER_NONRESPONSIVEPROCESS: UInt = 0x194u

const val SAVER_SICKAPPLICATION: UInt = 0x8866u

const val THREAD_STUCK_IN_DEVICE_DRIVER: UInt = 0xeau

const val THREAD_STUCK_IN_DEVICE_DRIVER_M: UInt = 0x100000eau

const val DIRTY_MAPPED_PAGES_CONGESTION: UInt = 0xebu

const val SESSION_HAS_VALID_SPECIAL_POOL_ON_EXIT: UInt = 0xecu

const val UNMOUNTABLE_BOOT_VOLUME: UInt = 0xedu

const val CRITICAL_PROCESS_DIED: UInt = 0xefu

const val STORAGE_MINIPORT_ERROR: UInt = 0xf0u

const val SCSI_VERIFIER_DETECTED_VIOLATION: UInt = 0xf1u

const val HARDWARE_INTERRUPT_STORM: UInt = 0xf2u

const val DISORDERLY_SHUTDOWN: UInt = 0xf3u

const val CRITICAL_OBJECT_TERMINATION: UInt = 0xf4u

const val FLTMGR_FILE_SYSTEM: UInt = 0xf5u

const val PCI_VERIFIER_DETECTED_VIOLATION: UInt = 0xf6u

const val DRIVER_OVERRAN_STACK_BUFFER: UInt = 0xf7u

const val RAMDISK_BOOT_INITIALIZATION_FAILED: UInt = 0xf8u

const val DRIVER_RETURNED_STATUS_REPARSE_FOR_VOLUME_OPEN: UInt = 0xf9u

const val HTTP_DRIVER_CORRUPTED: UInt = 0xfau

const val RECURSIVE_MACHINE_CHECK: UInt = 0xfbu

const val ATTEMPTED_EXECUTE_OF_NOEXECUTE_MEMORY: UInt = 0xfcu

const val DIRTY_NOWRITE_PAGES_CONGESTION: UInt = 0xfdu

const val BUGCODE_USB_DRIVER: UInt = 0xfeu

const val BC_BLUETOOTH_VERIFIER_FAULT: UInt = 0xbfeu

const val BC_BTHMINI_VERIFIER_FAULT: UInt = 0xbffu

const val RESERVE_QUEUE_OVERFLOW: UInt = 0xffu

const val LOADER_BLOCK_MISMATCH: UInt = 0x100u

const val CLOCK_WATCHDOG_TIMEOUT: UInt = 0x101u

const val DPC_WATCHDOG_TIMEOUT: UInt = 0x102u

const val MUP_FILE_SYSTEM: UInt = 0x103u

const val AGP_INVALID_ACCESS: UInt = 0x104u

const val AGP_GART_CORRUPTION: UInt = 0x105u

const val AGP_ILLEGALLY_REPROGRAMMED: UInt = 0x106u

const val KERNEL_EXPAND_STACK_ACTIVE: UInt = 0x107u

const val THIRD_PARTY_FILE_SYSTEM_FAILURE: UInt = 0x108u

const val CRITICAL_STRUCTURE_CORRUPTION: UInt = 0x109u

const val APP_TAGGING_INITIALIZATION_FAILED: UInt = 0x10au

const val DFSC_FILE_SYSTEM: UInt = 0x10bu

const val FSRTL_EXTRA_CREATE_PARAMETER_VIOLATION: UInt = 0x10cu

const val WDF_VIOLATION: UInt = 0x10du

const val VIDEO_MEMORY_MANAGEMENT_INTERNAL: UInt = 0x10eu

const val DRIVER_INVALID_CRUNTIME_PARAMETER: UInt = 0x110u

const val RECURSIVE_NMI: UInt = 0x111u

const val MSRPC_STATE_VIOLATION: UInt = 0x112u

const val VIDEO_DXGKRNL_FATAL_ERROR: UInt = 0x113u

const val VIDEO_SHADOW_DRIVER_FATAL_ERROR: UInt = 0x114u

const val AGP_INTERNAL: UInt = 0x115u

const val VIDEO_TDR_FAILURE: UInt = 0x116u

const val VIDEO_TDR_TIMEOUT_DETECTED: UInt = 0x117u

const val NTHV_GUEST_ERROR: UInt = 0x118u

const val VIDEO_SCHEDULER_INTERNAL_ERROR: UInt = 0x119u

const val EM_INITIALIZATION_ERROR: UInt = 0x11au

const val DRIVER_RETURNED_HOLDING_CANCEL_LOCK: UInt = 0x11bu

const val ATTEMPTED_WRITE_TO_CM_PROTECTED_STORAGE: UInt = 0x11cu

const val EVENT_TRACING_FATAL_ERROR: UInt = 0x11du

const val TOO_MANY_RECURSIVE_FAULTS: UInt = 0x11eu

const val INVALID_DRIVER_HANDLE: UInt = 0x11fu

const val BITLOCKER_FATAL_ERROR: UInt = 0x120u

const val DRIVER_VIOLATION: UInt = 0x121u

const val WHEA_INTERNAL_ERROR: UInt = 0x122u

const val CRYPTO_SELF_TEST_FAILURE: UInt = 0x123u

const val WHEA_UNCORRECTABLE_ERROR: UInt = 0x124u

const val NMR_INVALID_STATE: UInt = 0x125u

const val NETIO_INVALID_POOL_CALLER: UInt = 0x126u

const val PAGE_NOT_ZERO: UInt = 0x127u

const val WORKER_THREAD_RETURNED_WITH_BAD_IO_PRIORITY: UInt = 0x128u

const val WORKER_THREAD_RETURNED_WITH_BAD_PAGING_IO_PRIORITY: UInt = 0x129u

const val MUI_NO_VALID_SYSTEM_LANGUAGE: UInt = 0x12au

const val FAULTY_HARDWARE_CORRUPTED_PAGE: UInt = 0x12bu

const val EXFAT_FILE_SYSTEM: UInt = 0x12cu

const val VOLSNAP_OVERLAPPED_TABLE_ACCESS: UInt = 0x12du

const val INVALID_MDL_RANGE: UInt = 0x12eu

const val VHD_BOOT_INITIALIZATION_FAILED: UInt = 0x12fu

const val DYNAMIC_ADD_PROCESSOR_MISMATCH: UInt = 0x130u

const val INVALID_EXTENDED_PROCESSOR_STATE: UInt = 0x131u

const val RESOURCE_OWNER_POINTER_INVALID: UInt = 0x132u

const val DPC_WATCHDOG_VIOLATION: UInt = 0x133u

const val DRIVE_EXTENDER: UInt = 0x134u

const val REGISTRY_FILTER_DRIVER_EXCEPTION: UInt = 0x135u

const val VHD_BOOT_HOST_VOLUME_NOT_ENOUGH_SPACE: UInt = 0x136u

const val WIN32K_HANDLE_MANAGER: UInt = 0x137u

const val GPIO_CONTROLLER_DRIVER_ERROR: UInt = 0x138u

const val KERNEL_SECURITY_CHECK_FAILURE: UInt = 0x139u

const val KERNEL_MODE_HEAP_CORRUPTION: UInt = 0x13au

const val PASSIVE_INTERRUPT_ERROR: UInt = 0x13bu

const val INVALID_IO_BOOST_STATE: UInt = 0x13cu

const val CRITICAL_INITIALIZATION_FAILURE: UInt = 0x13du

const val ERRATA_WORKAROUND_UNSUCCESSFUL: UInt = 0x13eu

const val REGISTRY_CALLBACK_DRIVER_EXCEPTION: UInt = 0x13fu

const val STORAGE_DEVICE_ABNORMALITY_DETECTED: UInt = 0x140u

const val VIDEO_ENGINE_TIMEOUT_DETECTED: UInt = 0x141u

const val VIDEO_TDR_APPLICATION_BLOCKED: UInt = 0x142u

const val PROCESSOR_DRIVER_INTERNAL: UInt = 0x143u

const val BUGCODE_USB3_DRIVER: UInt = 0x144u

const val SECURE_BOOT_VIOLATION: UInt = 0x145u

const val NDIS_NET_BUFFER_LIST_INFO_ILLEGALLY_TRANSFERRED: UInt = 0x146u

const val ABNORMAL_RESET_DETECTED: UInt = 0x147u

const val IO_OBJECT_INVALID: UInt = 0x148u

const val REFS_FILE_SYSTEM: UInt = 0x149u

const val KERNEL_WMI_INTERNAL: UInt = 0x14au

const val SOC_SUBSYSTEM_FAILURE: UInt = 0x14bu

const val FATAL_ABNORMAL_RESET_ERROR: UInt = 0x14cu

const val EXCEPTION_SCOPE_INVALID: UInt = 0x14du

const val SOC_CRITICAL_DEVICE_REMOVED: UInt = 0x14eu

const val PDC_WATCHDOG_TIMEOUT: UInt = 0x14fu

const val TCPIP_AOAC_NIC_ACTIVE_REFERENCE_LEAK: UInt = 0x150u

const val UNSUPPORTED_INSTRUCTION_MODE: UInt = 0x151u

const val INVALID_PUSH_LOCK_FLAGS: UInt = 0x152u

const val KERNEL_LOCK_ENTRY_LEAKED_ON_THREAD_TERMINATION: UInt = 0x153u

const val UNEXPECTED_STORE_EXCEPTION: UInt = 0x154u

const val OS_DATA_TAMPERING: UInt = 0x155u

const val WINSOCK_DETECTED_HUNG_CLOSESOCKET_LIVEDUMP: UInt = 0x156u

const val KERNEL_THREAD_PRIORITY_FLOOR_VIOLATION: UInt = 0x157u

const val ILLEGAL_IOMMU_PAGE_FAULT: UInt = 0x158u

const val HAL_ILLEGAL_IOMMU_PAGE_FAULT: UInt = 0x159u

const val SDBUS_INTERNAL_ERROR: UInt = 0x15au

const val WORKER_THREAD_RETURNED_WITH_SYSTEM_PAGE_PRIORITY_ACTIVE: UInt = 0x15bu

const val PDC_WATCHDOG_TIMEOUT_LIVEDUMP: UInt = 0x15cu

const val SOC_SUBSYSTEM_FAILURE_LIVEDUMP: UInt = 0x15du

const val BUGCODE_NDIS_DRIVER_LIVE_DUMP: UInt = 0x15eu

const val CONNECTED_STANDBY_WATCHDOG_TIMEOUT_LIVEDUMP: UInt = 0x15fu

const val WIN32K_ATOMIC_CHECK_FAILURE: UInt = 0x160u

const val LIVE_SYSTEM_DUMP: UInt = 0x161u

const val KERNEL_AUTO_BOOST_INVALID_LOCK_RELEASE: UInt = 0x162u

const val WORKER_THREAD_TEST_CONDITION: UInt = 0x163u

const val WIN32K_CRITICAL_FAILURE: UInt = 0x164u

const val CLUSTER_CSV_STATUS_IO_TIMEOUT_LIVEDUMP: UInt = 0x165u

const val CLUSTER_RESOURCE_CALL_TIMEOUT_LIVEDUMP: UInt = 0x166u

const val CLUSTER_CSV_SNAPSHOT_DEVICE_INFO_TIMEOUT_LIVEDUMP: UInt = 0x167u

const val CLUSTER_CSV_STATE_TRANSITION_TIMEOUT_LIVEDUMP: UInt = 0x168u

const val CLUSTER_CSV_VOLUME_ARRIVAL_LIVEDUMP: UInt = 0x169u

const val CLUSTER_CSV_VOLUME_REMOVAL_LIVEDUMP: UInt = 0x16au

const val CLUSTER_CSV_CLUSTER_WATCHDOG_LIVEDUMP: UInt = 0x16bu

const val INVALID_RUNDOWN_PROTECTION_FLAGS: UInt = 0x16cu

const val INVALID_SLOT_ALLOCATOR_FLAGS: UInt = 0x16du

const val ERESOURCE_INVALID_RELEASE: UInt = 0x16eu

const val CLUSTER_CSV_STATE_TRANSITION_INTERVAL_TIMEOUT_LIVEDUMP: UInt = 0x16fu

const val CLUSTER_CSV_CLUSSVC_DISCONNECT_WATCHDOG: UInt = 0x170u

const val CRYPTO_LIBRARY_INTERNAL_ERROR: UInt = 0x171u

const val SECURE_KERNEL_HIBERNATE_ERROR: UInt = 0x172u

const val COREMSGCALL_INTERNAL_ERROR: UInt = 0x173u

const val COREMSG_INTERNAL_ERROR: UInt = 0x174u

const val PREVIOUS_FATAL_ABNORMAL_RESET_ERROR: UInt = 0x175u

const val STORAGE_STACK_FATAL_ERROR: UInt = 0x176u

const val ELAM_DRIVER_DETECTED_FATAL_ERROR: UInt = 0x178u

const val CLUSTER_CLUSPORT_STATUS_IO_TIMEOUT_LIVEDUMP: UInt = 0x179u

const val PROFILER_CONFIGURATION_ILLEGAL: UInt = 0x17bu

const val PDC_LOCK_WATCHDOG_LIVEDUMP: UInt = 0x17cu

const val PDC_UNEXPECTED_REVOCATION_LIVEDUMP: UInt = 0x17du

const val MICROCODE_REVISION_MISMATCH: UInt = 0x17eu

const val HYPERGUARD_INITIALIZATION_FAILURE: UInt = 0x17fu

const val WVR_LIVEDUMP_REPLICATION_IOCONTEXT_TIMEOUT: UInt = 0x180u

const val WVR_LIVEDUMP_STATE_TRANSITION_TIMEOUT: UInt = 0x181u

const val WVR_LIVEDUMP_RECOVERY_IOCONTEXT_TIMEOUT: UInt = 0x182u

const val WVR_LIVEDUMP_APP_IO_TIMEOUT: UInt = 0x183u

const val WVR_LIVEDUMP_MANUALLY_INITIATED: UInt = 0x184u

const val WVR_LIVEDUMP_STATE_FAILURE: UInt = 0x185u

const val WVR_LIVEDUMP_CRITICAL_ERROR: UInt = 0x186u

const val VIDEO_DWMINIT_TIMEOUT_FALLBACK_BDD: UInt = 0x187u

const val CLUSTER_CSVFS_LIVEDUMP: UInt = 0x188u

const val BAD_OBJECT_HEADER: UInt = 0x189u

const val SILO_CORRUPT: UInt = 0x18au

const val SECURE_KERNEL_ERROR: UInt = 0x18bu

const val HYPERGUARD_VIOLATION: UInt = 0x18cu

const val SECURE_FAULT_UNHANDLED: UInt = 0x18du

const val KERNEL_PARTITION_REFERENCE_VIOLATION: UInt = 0x18eu

const val SYNTHETIC_EXCEPTION_UNHANDLED: UInt = 0x18fu

const val WIN32K_CRITICAL_FAILURE_LIVEDUMP: UInt = 0x190u

const val PF_DETECTED_CORRUPTION: UInt = 0x191u

const val KERNEL_AUTO_BOOST_LOCK_ACQUISITION_WITH_RAISED_IRQL: UInt = 0x192u

const val VIDEO_DXGKRNL_LIVEDUMP: UInt = 0x193u

const val KERNEL_STORAGE_SLOT_IN_USE: UInt = 0x199u

const val SMB_SERVER_LIVEDUMP: UInt = 0x195u

const val LOADER_ROLLBACK_DETECTED: UInt = 0x196u

const val WIN32K_SECURITY_FAILURE: UInt = 0x197u

const val UFX_LIVEDUMP: UInt = 0x198u

const val WORKER_THREAD_RETURNED_WHILE_ATTACHED_TO_SILO: UInt = 0x19au

const val TTM_FATAL_ERROR: UInt = 0x19bu

const val WIN32K_POWER_WATCHDOG_TIMEOUT: UInt = 0x19cu

const val CLUSTER_SVHDX_LIVEDUMP: UInt = 0x19du

const val BUGCODE_NETADAPTER_DRIVER: UInt = 0x19eu

const val PDC_PRIVILEGE_CHECK_LIVEDUMP: UInt = 0x19fu

const val TTM_WATCHDOG_TIMEOUT: UInt = 0x1a0u

const val WIN32K_CALLOUT_WATCHDOG_LIVEDUMP: UInt = 0x1a1u

const val WIN32K_CALLOUT_WATCHDOG_BUGCHECK: UInt = 0x1a2u

const val CALL_HAS_NOT_RETURNED_WATCHDOG_TIMEOUT_LIVEDUMP: UInt = 0x1a3u

const val DRIPS_SW_HW_DIVERGENCE_LIVEDUMP: UInt = 0x1a4u

const val USB_DRIPS_BLOCKER_SURPRISE_REMOVAL_LIVEDUMP: UInt = 0x1a5u

const val BLUETOOTH_ERROR_RECOVERY_LIVEDUMP: UInt = 0x1a6u

const val SMB_REDIRECTOR_LIVEDUMP: UInt = 0x1a7u

const val VIDEO_DXGKRNL_BLACK_SCREEN_LIVEDUMP: UInt = 0x1a8u

const val DIRECTED_FX_TRANSITION_LIVEDUMP: UInt = 0x1a9u

const val EXCEPTION_ON_INVALID_STACK: UInt = 0x1aau

const val UNWIND_ON_INVALID_STACK: UInt = 0x1abu

const val VIDEO_MINIPORT_FAILED_LIVEDUMP: UInt = 0x1b0u

const val VIDEO_MINIPORT_BLACK_SCREEN_LIVEDUMP: UInt = 0x1b8u

const val DRIVER_VERIFIER_DETECTED_VIOLATION_LIVEDUMP: UInt = 0x1c4u

const val IO_THREADPOOL_DEADLOCK_LIVEDUMP: UInt = 0x1c5u

const val FAST_ERESOURCE_PRECONDITION_VIOLATION: UInt = 0x1c6u

const val STORE_DATA_STRUCTURE_CORRUPTION: UInt = 0x1c7u

const val MANUALLY_INITIATED_POWER_BUTTON_HOLD: UInt = 0x1c8u

const val USER_MODE_HEALTH_MONITOR_LIVEDUMP: UInt = 0x1c9u

const val SYNTHETIC_WATCHDOG_TIMEOUT: UInt = 0x1cau

const val INVALID_SILO_DETACH: UInt = 0x1cbu

const val EXRESOURCE_TIMEOUT_LIVEDUMP: UInt = 0x1ccu

const val INVALID_CALLBACK_STACK_ADDRESS: UInt = 0x1cdu

const val INVALID_KERNEL_STACK_ADDRESS: UInt = 0x1ceu

const val HARDWARE_WATCHDOG_TIMEOUT: UInt = 0x1cfu

const val ACPI_FIRMWARE_WATCHDOG_TIMEOUT: UInt = 0x1d0u

const val TELEMETRY_ASSERTS_LIVEDUMP: UInt = 0x1d1u

const val WORKER_THREAD_INVALID_STATE: UInt = 0x1d2u

const val WFP_INVALID_OPERATION: UInt = 0x1d3u

const val UCMUCSI_LIVEDUMP: UInt = 0x1d4u

const val DRIVER_PNP_WATCHDOG: UInt = 0x1d5u

const val WORKER_THREAD_RETURNED_WITH_NON_DEFAULT_WORKLOAD_CLASS: UInt = 0x1d6u

const val EFS_FATAL_ERROR: UInt = 0x1d7u

const val UCMUCSI_FAILURE: UInt = 0x1d8u

const val HAL_IOMMU_INTERNAL_ERROR: UInt = 0x1d9u

const val HAL_BLOCKED_PROCESSOR_INTERNAL_ERROR: UInt = 0x1dau

const val IPI_WATCHDOG_TIMEOUT: UInt = 0x1dbu

const val DMA_COMMON_BUFFER_VECTOR_ERROR: UInt = 0x1dcu

const val BUGCODE_MBBADAPTER_DRIVER: UInt = 0x1ddu

const val BUGCODE_WIFIADAPTER_DRIVER: UInt = 0x1deu

const val PROCESSOR_START_TIMEOUT: UInt = 0x1dfu

const val INVALID_ALTERNATE_SYSTEM_CALL_HANDLER_REGISTRATION: UInt = 0x1e0u

const val DEVICE_DIAGNOSTIC_LOG_LIVEDUMP: UInt = 0x1e1u

const val AZURE_DEVICE_FW_DUMP: UInt = 0x1e2u

const val BREAKAWAY_CABLE_TRANSITION: UInt = 0x1e3u

const val VIDEO_DXGKRNL_SYSMM_FATAL_ERROR: UInt = 0x1e4u

const val DRIVER_VERIFIER_TRACKING_LIVE_DUMP: UInt = 0x1e5u

const val CRASHDUMP_WATCHDOG_TIMEOUT: UInt = 0x1e6u

const val REGISTRY_LIVE_DUMP: UInt = 0x1e7u

const val INVALID_THREAD_AFFINITY_STATE: UInt = 0x1e8u

const val ILLEGAL_ATS_INITIALIZATION: UInt = 0x1e9u

const val SECURE_PCI_CONFIG_SPACE_ACCESS_VIOLATION: UInt = 0x1eau

const val DAM_WATCHDOG_TIMEOUT: UInt = 0x1ebu

const val HANDLE_LIVE_DUMP: UInt = 0x1ecu

const val HANDLE_ERROR_ON_CRITICAL_THREAD: UInt = 0x1edu

const val MPSDRV_QUERY_USER: UInt = 0x400001eeu

const val VMBUS_LIVEDUMP: UInt = 0x400001efu

const val USB4_HARDWARE_VIOLATION: UInt = 0x1f0u

const val KASAN_ENLIGHTENMENT_VIOLATION: UInt = 0x1f1u

const val KASAN_ILLEGAL_ACCESS: UInt = 0x1f2u

const val IORING: UInt = 0x1f3u

const val MDL_CACHE: UInt = 0x1f4u

const val APPLICATION_HANG_KERNEL_LIVEDUMP: UInt = 0x1f5u

const val MISALIGNED_POINTER_PARAMETER: UInt = 0x1f6u

const val MSSECCORE_ASSERTION_FAILURE: UInt = 0x1f7u

const val INVALID_MINIMAL_PROCESS_STATE: UInt = 0x1f8u

const val PREVIOUS_MODE_MISMATCH: UInt = 0x1f9u

const val SMB_SRV_REQUEST_VALIDATION_FAILURE: UInt = 0x1fau

const val IOMMU_INTERRUPT_REMAPPING_FAULT: UInt = 0x1fbu

const val WIN32K_CALLOUT_UNREGISTER_FAILED: UInt = 0x1fcu

const val HAL_SPE_INTERNAL_ERROR: UInt = 0x1fdu

const val SMB_CLIENT_REQUEST_VALIDATION_FAILURE: UInt = 0x1feu

const val CPU_SCHEDULER_INTERNAL_ERROR: UInt = 0x200u

const val PROCESS_TERMINATE_LIKELY_DEADLOCK: UInt = 0x201u

const val UNEXPECTED_CODEPATH: UInt = 0x202u

const val INVALID_EXTENSION_STATE: UInt = 0x203u

const val INVALID_CACHED_SYSTEM_TABLE: UInt = 0x204u

const val KCSAN_RACY_ACCESS: UInt = 0x205u

const val MULTITIER_MEMORY_DRIVER_INTERNAL: UInt = 0x206u

const val FILEINFO_POSSIBLE_DEADLOCK_LIVE_DUMP: UInt = 0x207u

const val STORAGE_DRIVER_LIVEDUMP: UInt = 0x208u

const val STORVSP_LIVEDUMP: UInt = 0x40000209u

const val INTERRUPTS_STATE_MISMATCH: UInt = 0x20au

const val TEST_INITIATED_CRASH: UInt = 0x20bu

const val XBOX_VMCTRL_CS_TIMEOUT: UInt = 0x356u

const val XBOX_CORRUPTED_IMAGE: UInt = 0x357u

const val XBOX_INVERTED_FUNCTION_TABLE_OVERFLOW: UInt = 0x358u

const val XBOX_CORRUPTED_IMAGE_BASE: UInt = 0x359u

const val XBOX_XDS_WATCHDOG_TIMEOUT: UInt = 0x35au

const val XBOX_SHUTDOWN_WATCHDOG_TIMEOUT: UInt = 0x35bu

const val XBOX_CANNOT_MANAGE_PARTITION_MEMORY: UInt = 0x35du

const val XBOX_360_SYSTEM_CRASH: UInt = 0x360u

const val XBOX_360_SYSTEM_CRASH_RESERVED: UInt = 0x420u

const val XBOX_SECURITY_FAILUE: UInt = 0x421u

const val KERNEL_CFG_INIT_FAILURE: UInt = 0x422u

const val ASSERTBUGCODE_I3CHOST_DRIVER: UInt = 0x423u

const val MANUALLY_INITIATED_POWER_BUTTON_HOLD_LIVE_DUMP: UInt = 0x11c8u

const val MANUALLY_INITIATED_BLACKSCREEN_HOTKEY_LIVE_DUMP: UInt = 0x21c8u

const val MANUALLY_INITIATED_POWER_BUTTON_HOLD_KERNEL_LIVE_DUMP: UInt = 0x31c8u

const val HYPERVISOR_ERROR: UInt = 0x20001u

const val XBOX_MANUALLY_INITIATED_CRASH: UInt = 0x30006u

const val WINLOGON_FATAL_ERROR: UInt = 0xc000021au

const val MANUALLY_INITIATED_CRASH1: UInt = 0xdeaddeadu

const val BUGCHECK_CONTEXT_MODIFIER: UInt = 0x80000000u

const val SMBD_BUGCHECK_CODE: UInt = 0x534d4244u

class CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1232, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(512, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(416, 8)

            val Header: CPointer<M128A> get() = arrayMemberAt(0L)
            val Legacy: CPointer<M128A> get() = arrayMemberAt(32L)
            val Xmm0: M128A get() = memberAt(160L)
            val Xmm1: M128A get() = memberAt(176L)
            val Xmm2: M128A get() = memberAt(192L)
            val Xmm3: M128A get() = memberAt(208L)
            val Xmm4: M128A get() = memberAt(224L)
            val Xmm5: M128A get() = memberAt(240L)
            val Xmm6: M128A get() = memberAt(256L)
            val Xmm7: M128A get() = memberAt(272L)
            val Xmm8: M128A get() = memberAt(288L)
            val Xmm9: M128A get() = memberAt(304L)
            val Xmm10: M128A get() = memberAt(320L)
            val Xmm11: M128A get() = memberAt(336L)
            val Xmm12: M128A get() = memberAt(352L)
            val Xmm13: M128A get() = memberAt(368L)
            val Xmm14: M128A get() = memberAt(384L)
            val Xmm15: M128A get() = memberAt(400L)
        }

        val FltSave: XSAVE_FORMAT get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var P1Home: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var P2Home: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var P3Home: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var P4Home: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var P5Home: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var P6Home: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ContextFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MxCsr: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var SegCs: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var SegDs: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var SegEs: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var SegFs: UShort
        get() = memberAt<UShortVar>(62L).value
        set(value) {
            memberAt<UShortVar>(62L).value = value
        }
    var SegGs: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var SegSs: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var EFlags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Dr0: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var Dr1: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var Dr2: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var Dr3: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var Dr6: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var Dr7: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var Rax: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var Rcx: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var Rdx: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var Rbx: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var Rsp: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    var Rbp: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var Rsi: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
    var Rdi: ULong
        get() = memberAt<ULongVar>(176L).value
        set(value) {
            memberAt<ULongVar>(176L).value = value
        }
    var R8: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    var R9: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var R10: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    var R11: ULong
        get() = memberAt<ULongVar>(208L).value
        set(value) {
            memberAt<ULongVar>(208L).value = value
        }
    var R12: ULong
        get() = memberAt<ULongVar>(216L).value
        set(value) {
            memberAt<ULongVar>(216L).value = value
        }
    var R13: ULong
        get() = memberAt<ULongVar>(224L).value
        set(value) {
            memberAt<ULongVar>(224L).value = value
        }
    var R14: ULong
        get() = memberAt<ULongVar>(232L).value
        set(value) {
            memberAt<ULongVar>(232L).value = value
        }
    var R15: ULong
        get() = memberAt<ULongVar>(240L).value
        set(value) {
            memberAt<ULongVar>(240L).value = value
        }
    var Rip: ULong
        get() = memberAt<ULongVar>(248L).value
        set(value) {
            memberAt<ULongVar>(248L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(256L)
    val VectorRegister: CPointer<M128A> get() = arrayMemberAt(768L)
    var VectorControl: ULong
        get() = memberAt<ULongVar>(1184L).value
        set(value) {
            memberAt<ULongVar>(1184L).value = value
        }
    var DebugControl: ULong
        get() = memberAt<ULongVar>(1192L).value
        set(value) {
            memberAt<ULongVar>(1192L).value = value
        }
    var LastBranchToRip: ULong
        get() = memberAt<ULongVar>(1200L).value
        set(value) {
            memberAt<ULongVar>(1200L).value = value
        }
    var LastBranchFromRip: ULong
        get() = memberAt<ULongVar>(1208L).value
        set(value) {
            memberAt<ULongVar>(1208L).value = value
        }
    var LastExceptionToRip: ULong
        get() = memberAt<ULongVar>(1216L).value
        set(value) {
            memberAt<ULongVar>(1216L).value = value
        }
    var LastExceptionFromRip: ULong
        get() = memberAt<ULongVar>(1224L).value
        set(value) {
            memberAt<ULongVar>(1224L).value = value
        }
}

typealias CONTEXT_FLAGS = UInt

const val CONTEXT_AMD64: UInt = 0x100000u

const val CONTEXT_CONTROL_AMD64: UInt = 0x100001u

const val CONTEXT_INTEGER_AMD64: UInt = 0x100002u

const val CONTEXT_SEGMENTS_AMD64: UInt = 0x100004u

const val CONTEXT_FLOATING_POINT_AMD64: UInt = 0x100008u

const val CONTEXT_DEBUG_REGISTERS_AMD64: UInt = 0x100010u

const val CONTEXT_FULL_AMD64: UInt = 0x10000bu

const val CONTEXT_ALL_AMD64: UInt = 0x10001fu

const val CONTEXT_XSTATE_AMD64: UInt = 0x100040u

const val CONTEXT_KERNEL_CET_AMD64: UInt = 0x100080u

const val CONTEXT_KERNEL_DEBUGGER_AMD64: UInt = 0x4000000u

const val CONTEXT_EXCEPTION_ACTIVE_AMD64: UInt = 0x8000000u

const val CONTEXT_SERVICE_ACTIVE_AMD64: UInt = 0x10000000u

const val CONTEXT_EXCEPTION_REQUEST_AMD64: UInt = 0x40000000u

const val CONTEXT_EXCEPTION_REPORTING_AMD64: UInt = 0x80000000u

const val CONTEXT_UNWOUND_TO_CALL_AMD64: UInt = 0x20000000u

const val CONTEXT_X86: UInt = 0x10000u

const val CONTEXT_CONTROL_X86: UInt = 0x10001u

const val CONTEXT_INTEGER_X86: UInt = 0x10002u

const val CONTEXT_SEGMENTS_X86: UInt = 0x10004u

const val CONTEXT_FLOATING_POINT_X86: UInt = 0x10008u

const val CONTEXT_DEBUG_REGISTERS_X86: UInt = 0x10010u

const val CONTEXT_EXTENDED_REGISTERS_X86: UInt = 0x10020u

const val CONTEXT_FULL_X86: UInt = 0x10007u

const val CONTEXT_ALL_X86: UInt = 0x1003fu

const val CONTEXT_XSTATE_X86: UInt = 0x10040u

const val CONTEXT_EXCEPTION_ACTIVE_X86: UInt = 0x8000000u

const val CONTEXT_SERVICE_ACTIVE_X86: UInt = 0x10000000u

const val CONTEXT_EXCEPTION_REQUEST_X86: UInt = 0x40000000u

const val CONTEXT_EXCEPTION_REPORTING_X86: UInt = 0x80000000u

const val CONTEXT_ARM64: UInt = 0x400000u

const val CONTEXT_CONTROL_ARM64: UInt = 0x400001u

const val CONTEXT_INTEGER_ARM64: UInt = 0x400002u

const val CONTEXT_FLOATING_POINT_ARM64: UInt = 0x400004u

const val CONTEXT_DEBUG_REGISTERS_ARM64: UInt = 0x400008u

const val CONTEXT_X18_ARM64: UInt = 0x400010u

const val CONTEXT_FULL_ARM64: UInt = 0x400007u

const val CONTEXT_ALL_ARM64: UInt = 0x40001fu

const val CONTEXT_EXCEPTION_ACTIVE_ARM64: UInt = 0x8000000u

const val CONTEXT_SERVICE_ACTIVE_ARM64: UInt = 0x10000000u

const val CONTEXT_EXCEPTION_REQUEST_ARM64: UInt = 0x40000000u

const val CONTEXT_EXCEPTION_REPORTING_ARM64: UInt = 0x80000000u

const val CONTEXT_UNWOUND_TO_CALL_ARM64: UInt = 0x20000000u

const val CONTEXT_RET_TO_GUEST_ARM64: UInt = 0x40000000u

const val CONTEXT_ARM: UInt = 0x200000u

const val CONTEXT_CONTROL_ARM: UInt = 0x200001u

const val CONTEXT_INTEGER_ARM: UInt = 0x200002u

const val CONTEXT_FLOATING_POINT_ARM: UInt = 0x200004u

const val CONTEXT_DEBUG_REGISTERS_ARM: UInt = 0x200008u

const val CONTEXT_FULL_ARM: UInt = 0x200007u

const val CONTEXT_ALL_ARM: UInt = 0x20000fu

const val CONTEXT_EXCEPTION_ACTIVE_ARM: UInt = 0x8000000u

const val CONTEXT_SERVICE_ACTIVE_ARM: UInt = 0x10000000u

const val CONTEXT_EXCEPTION_REQUEST_ARM: UInt = 0x40000000u

const val CONTEXT_EXCEPTION_REPORTING_ARM: UInt = 0x80000000u

const val CONTEXT_UNWOUND_TO_CALL_ARM: UInt = 0x20000000u

class CPU_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _X86CpuInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        val VendorId: CPointer<UIntVar> get() = arrayMemberAt(0L)
        var VersionInformation: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
        var FeatureInformation: UInt
            get() = memberAt<UIntVar>(16L).value
            set(value) {
                memberAt<UIntVar>(16L).value = value
            }
        var AMDExtendedCpuFeatures: UInt
            get() = memberAt<UIntVar>(20L).value
            set(value) {
                memberAt<UIntVar>(20L).value = value
            }
    }

    class _OtherCpuInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val ProcessorFeatures: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    val X86CpuInfo: _X86CpuInfo_e__Struct get() = memberAt(0L)
    val OtherCpuInfo: _OtherCpuInfo_e__Struct get() = memberAt(0L)
}

class CREATE_PROCESS_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpBaseOfImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwDebugInfoFileOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var nDebugInfoSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpThreadLocalBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpStartAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fUnicode: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
}

class CREATE_THREAD_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpThreadLocalBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpStartAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DBGHELP_DATA_REPORT_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pBinPathNonExist: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pSymbolPathNonExist: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DBGPROP_ATTRIB_FLAGS = Int

const val DBGPROP_ATTRIB_NO_ATTRIB: Int = 0

const val DBGPROP_ATTRIB_VALUE_IS_INVALID: Int = 8

const val DBGPROP_ATTRIB_VALUE_IS_EXPANDABLE: Int = 16

const val DBGPROP_ATTRIB_VALUE_IS_FAKE: Int = 32

const val DBGPROP_ATTRIB_VALUE_IS_METHOD: Int = 256

const val DBGPROP_ATTRIB_VALUE_IS_EVENT: Int = 512

const val DBGPROP_ATTRIB_VALUE_IS_RAW_STRING: Int = 1024

const val DBGPROP_ATTRIB_VALUE_READONLY: Int = 2048

const val DBGPROP_ATTRIB_ACCESS_PUBLIC: Int = 4096

const val DBGPROP_ATTRIB_ACCESS_PRIVATE: Int = 8192

const val DBGPROP_ATTRIB_ACCESS_PROTECTED: Int = 16384

const val DBGPROP_ATTRIB_ACCESS_FINAL: Int = 32768

const val DBGPROP_ATTRIB_STORAGE_GLOBAL: Int = 65536

const val DBGPROP_ATTRIB_STORAGE_STATIC: Int = 131072

const val DBGPROP_ATTRIB_STORAGE_FIELD: Int = 262144

const val DBGPROP_ATTRIB_STORAGE_VIRTUAL: Int = 524288

const val DBGPROP_ATTRIB_TYPE_IS_CONSTANT: Int = 1048576

const val DBGPROP_ATTRIB_TYPE_IS_SYNCHRONIZED: Int = 2097152

const val DBGPROP_ATTRIB_TYPE_IS_VOLATILE: Int = 4194304

const val DBGPROP_ATTRIB_HAS_EXTENDED_ATTRIBS: Int = 8388608

const val DBGPROP_ATTRIB_FRAME_INTRYBLOCK: Int = 16777216

const val DBGPROP_ATTRIB_FRAME_INCATCHBLOCK: Int = 33554432

const val DBGPROP_ATTRIB_FRAME_INFINALLYBLOCK: Int = 67108864

const val DBGPROP_ATTRIB_VALUE_IS_RETURN_VALUE: Int = 134217728

const val DBGPROP_ATTRIB_VALUE_PENDING_MUTATION: Int = 268435456

typealias DBGPROP_INFO = Int

const val DBGPROP_INFO_NAME: Int = 1

const val DBGPROP_INFO_TYPE: Int = 2

const val DBGPROP_INFO_VALUE: Int = 4

const val DBGPROP_INFO_FULLNAME: Int = 32

const val DBGPROP_INFO_ATTRIBUTES: Int = 8

const val DBGPROP_INFO_DEBUGPROP: Int = 16

const val DBGPROP_INFO_BEAUTIFY: Int = 33554432

const val DBGPROP_INFO_CALLTOSTRING: Int = 67108864

const val DBGPROP_INFO_AUTOEXPAND: Int = 134217728

class DEBUG_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(160, 8)

        val Exception: EXCEPTION_DEBUG_INFO get() = memberAt(0L)
        val CreateThread: CREATE_THREAD_DEBUG_INFO get() = memberAt(0L)
        val CreateProcessInfo: CREATE_PROCESS_DEBUG_INFO get() = memberAt(0L)
        val ExitThread: EXIT_THREAD_DEBUG_INFO get() = memberAt(0L)
        val ExitProcess: EXIT_PROCESS_DEBUG_INFO get() = memberAt(0L)
        val LoadDll: LOAD_DLL_DEBUG_INFO get() = memberAt(0L)
        val UnloadDll: UNLOAD_DLL_DEBUG_INFO get() = memberAt(0L)
        val DebugString: OUTPUT_DEBUG_STRING_INFO get() = memberAt(0L)
        val RipInfo: RIP_INFO get() = memberAt(0L)
    }

    var dwDebugEventCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwThreadId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val u: _u_e__Union get() = memberAt(16L)
}

typealias DEBUG_EVENT_CODE = UInt

const val CREATE_PROCESS_DEBUG_EVENT: UInt = 0x3u

const val CREATE_THREAD_DEBUG_EVENT: UInt = 0x2u

const val EXCEPTION_DEBUG_EVENT: UInt = 0x1u

const val EXIT_PROCESS_DEBUG_EVENT: UInt = 0x5u

const val EXIT_THREAD_DEBUG_EVENT: UInt = 0x4u

const val LOAD_DLL_DEBUG_EVENT: UInt = 0x6u

const val OUTPUT_DEBUG_STRING_EVENT: UInt = 0x8u

const val RIP_EVENT: UInt = 0x9u

const val UNLOAD_DLL_DEBUG_EVENT: UInt = 0x7u

class DIMM_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    class _Ddr4_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Row: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var Column: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
        var Info: ULong
            get() = memberAt<ULongVar>(16L).value
            set(value) {
                memberAt<ULongVar>(16L).value = value
            }
    }

    class _Ddr5_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Row: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var Column: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
        var Info: ULong
            get() = memberAt<ULongVar>(16L).value
            set(value) {
                memberAt<ULongVar>(16L).value = value
            }
    }

    val Ddr4: _Ddr4_e__Struct get() = memberAt(0L)
    val Ddr5: _Ddr5_e__Struct get() = memberAt(0L)
}

class DIMM_ADDR_VALID_BITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val VB_DDR4: DIMM_ADDR_VALID_BITS_DDR4 get() = memberAt(0L)
    val VB_DDR5: DIMM_ADDR_VALID_BITS_DDR5 get() = memberAt(0L)
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DIMM_ADDR_VALID_BITS_DDR4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DIMM_ADDR_VALID_BITS_DDR5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DIMM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    val DimmAddress: DIMM_ADDRESS get() = memberAt(0L)
    val ValidBits: DIMM_ADDR_VALID_BITS get() = memberAt(24L)
}

class DISCRIMINATEDUNION_TAG_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    val value: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var valueSizeBytes: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DISPATCHER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var ControlPc: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ImageBase: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var FunctionEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var EstablisherFrame: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var TargetIp: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ContextRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var LanguageHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var HandlerData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var HistoryTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ScopeIndex: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var Fill0: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class DUMP_FILE_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var Attributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DUMP_HEADER32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(700, 4)

        val PhysicalMemoryBlock: PHYSICAL_MEMORY_DESCRIPTOR32 get() = memberAt(0L)
        val PhysicalMemoryBlockBuffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ValidDump: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DirectoryTableBase: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PfnDataBase: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PsLoadedModuleList: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PsActiveProcessHead: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var MachineImageType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var NumberProcessors: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var BugCheckCode: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var BugCheckParameter1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var BugCheckParameter2: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var BugCheckParameter3: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var BugCheckParameter4: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val VersionUser: CPointer<ByteVar> get() = arrayMemberAt(60L)
    var PaeEnabled: UByte
        get() = memberAt<UByteVar>(92L).value
        set(value) {
            memberAt<UByteVar>(92L).value = value
        }
    var KdSecondaryVersion: UByte
        get() = memberAt<UByteVar>(93L).value
        set(value) {
            memberAt<UByteVar>(93L).value = value
        }
    val Spare3: CPointer<UByteVar> get() = arrayMemberAt(94L)
    var KdDebuggerDataBlock: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(100L)
    val ContextRecord: CPointer<UByteVar> get() = arrayMemberAt(800L)
    val Exception: EXCEPTION_RECORD32 get() = memberAt(2000L)
    val Comment: CPointer<ByteVar> get() = arrayMemberAt(2080L)
    val Attributes: DUMP_FILE_ATTRIBUTES get() = memberAt(2208L)
    var BootId: UInt
        get() = memberAt<UIntVar>(2212L).value
        set(value) {
            memberAt<UIntVar>(2212L).value = value
        }
    val _reserved0: CPointer<UByteVar> get() = arrayMemberAt(2216L)
    var DumpType: UInt
        get() = memberAt<UIntVar>(3976L).value
        set(value) {
            memberAt<UIntVar>(3976L).value = value
        }
    var MiniDumpFields: UInt
        get() = memberAt<UIntVar>(3980L).value
        set(value) {
            memberAt<UIntVar>(3980L).value = value
        }
    var SecondaryDataState: UInt
        get() = memberAt<UIntVar>(3984L).value
        set(value) {
            memberAt<UIntVar>(3984L).value = value
        }
    var ProductType: UInt
        get() = memberAt<UIntVar>(3988L).value
        set(value) {
            memberAt<UIntVar>(3988L).value = value
        }
    var SuiteMask: UInt
        get() = memberAt<UIntVar>(3992L).value
        set(value) {
            memberAt<UIntVar>(3992L).value = value
        }
    var WriterStatus: UInt
        get() = memberAt<UIntVar>(3996L).value
        set(value) {
            memberAt<UIntVar>(3996L).value = value
        }
    var RequiredDumpSpace: Long
        get() = memberAt<LongVar>(4000L).value
        set(value) {
            memberAt<LongVar>(4000L).value = value
        }
    val _reserved2: CPointer<UByteVar> get() = arrayMemberAt(4008L)
    var SystemUpTime: Long
        get() = memberAt<LongVar>(4024L).value
        set(value) {
            memberAt<LongVar>(4024L).value = value
        }
    var SystemTime: Long
        get() = memberAt<LongVar>(4032L).value
        set(value) {
            memberAt<LongVar>(4032L).value = value
        }
    val _reserved3: CPointer<UByteVar> get() = arrayMemberAt(4040L)
}

class DUMP_HEADER64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8192, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(704, 8)

        val PhysicalMemoryBlock: PHYSICAL_MEMORY_DESCRIPTOR64 get() = memberAt(0L)
        val PhysicalMemoryBlockBuffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ValidDump: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DirectoryTableBase: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var PfnDataBase: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PsLoadedModuleList: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var PsActiveProcessHead: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var MachineImageType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var NumberProcessors: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var BugCheckCode: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BugCheckParameter1: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var BugCheckParameter2: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var BugCheckParameter3: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var BugCheckParameter4: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    val VersionUser: CPointer<ByteVar> get() = arrayMemberAt(96L)
    var KdDebuggerDataBlock: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(136L)
    val ContextRecord: CPointer<UByteVar> get() = arrayMemberAt(840L)
    val Exception: EXCEPTION_RECORD64 get() = memberAt(3840L)
    var DumpType: UInt
        get() = memberAt<UIntVar>(3992L).value
        set(value) {
            memberAt<UIntVar>(3992L).value = value
        }
    var RequiredDumpSpace: Long
        get() = memberAt<LongVar>(4000L).value
        set(value) {
            memberAt<LongVar>(4000L).value = value
        }
    var SystemTime: Long
        get() = memberAt<LongVar>(4008L).value
        set(value) {
            memberAt<LongVar>(4008L).value = value
        }
    val Comment: CPointer<ByteVar> get() = arrayMemberAt(4016L)
    var SystemUpTime: Long
        get() = memberAt<LongVar>(4144L).value
        set(value) {
            memberAt<LongVar>(4144L).value = value
        }
    var MiniDumpFields: UInt
        get() = memberAt<UIntVar>(4152L).value
        set(value) {
            memberAt<UIntVar>(4152L).value = value
        }
    var SecondaryDataState: UInt
        get() = memberAt<UIntVar>(4156L).value
        set(value) {
            memberAt<UIntVar>(4156L).value = value
        }
    var ProductType: UInt
        get() = memberAt<UIntVar>(4160L).value
        set(value) {
            memberAt<UIntVar>(4160L).value = value
        }
    var SuiteMask: UInt
        get() = memberAt<UIntVar>(4164L).value
        set(value) {
            memberAt<UIntVar>(4164L).value = value
        }
    var WriterStatus: UInt
        get() = memberAt<UIntVar>(4168L).value
        set(value) {
            memberAt<UIntVar>(4168L).value = value
        }
    var Unused1: UByte
        get() = memberAt<UByteVar>(4172L).value
        set(value) {
            memberAt<UByteVar>(4172L).value = value
        }
    var KdSecondaryVersion: UByte
        get() = memberAt<UByteVar>(4173L).value
        set(value) {
            memberAt<UByteVar>(4173L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(4174L)
    val Attributes: DUMP_FILE_ATTRIBUTES get() = memberAt(4176L)
    var BootId: UInt
        get() = memberAt<UIntVar>(4180L).value
        set(value) {
            memberAt<UIntVar>(4180L).value = value
        }
    val _reserved0: CPointer<UByteVar> get() = arrayMemberAt(4184L)
}

typealias DUMP_TYPE = Int

const val DUMP_TYPE_INVALID: Int = -1

const val DUMP_TYPE_UNKNOWN: Int = 0

const val DUMP_TYPE_FULL: Int = 1

const val DUMP_TYPE_SUMMARY: Int = 2

const val DUMP_TYPE_HEADER: Int = 3

const val DUMP_TYPE_TRIAGE: Int = 4

const val DUMP_TYPE_BITMAP_FULL: Int = 5

const val DUMP_TYPE_BITMAP_KERNEL: Int = 6

const val DUMP_TYPE_AUTOMATIC: Int = 7

class DebugPropertyInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var m_dwValidFields: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_bstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_bstrType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_bstrValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_bstrFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var m_dwAttrib: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var m_pDebugProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class EXCEPTION_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    val ExceptionRecord: EXCEPTION_RECORD get() = memberAt(0L)
    var dwFirstChance: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class EXCEPTION_POINTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ExceptionRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ContextRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EXCEPTION_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var ExceptionCode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ExceptionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExceptionRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ExceptionAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NumberParameters: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ExceptionInformation: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class EXCEPTION_RECORD32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var ExceptionCode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ExceptionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExceptionRecord: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ExceptionAddress: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberParameters: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ExceptionInformation: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class EXCEPTION_RECORD64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var ExceptionCode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ExceptionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExceptionRecord: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ExceptionAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NumberParameters: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var __unusedAlignment: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val ExceptionInformation: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class EXIT_PROCESS_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwExitCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class EXIT_THREAD_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwExitCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias EX_PROP_INFO_FLAGS = Int

const val EX_PROP_INFO_ID: Int = 256

const val EX_PROP_INFO_NTYPE: Int = 512

const val EX_PROP_INFO_NVALUE: Int = 1024

const val EX_PROP_INFO_LOCKBYTES: Int = 2048

const val EX_PROP_INFO_DEBUGEXTPROP: Int = 4096

class ExtendedDebugPropertyInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var dwValidFields: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwAttrib: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pDebugProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nDISPID: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var nType: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val varValue: windows.win32.system.variant.VARIANT get() = memberAt(64L)
    var plbValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pDebugExtProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias FACILITY_CODE = UInt

const val FACILITY_NULL: UInt = 0x0u

const val FACILITY_RPC: UInt = 0x1u

const val FACILITY_DISPATCH: UInt = 0x2u

const val FACILITY_STORAGE: UInt = 0x3u

const val FACILITY_ITF: UInt = 0x4u

const val FACILITY_WIN32: UInt = 0x7u

const val FACILITY_WINDOWS: UInt = 0x8u

const val FACILITY_SSPI: UInt = 0x9u

const val FACILITY_SECURITY: UInt = 0x9u

const val FACILITY_CONTROL: UInt = 0xau

const val FACILITY_CERT: UInt = 0xbu

const val FACILITY_INTERNET: UInt = 0xcu

const val FACILITY_MEDIASERVER: UInt = 0xdu

const val FACILITY_MSMQ: UInt = 0xeu

const val FACILITY_SETUPAPI: UInt = 0xfu

const val FACILITY_SCARD: UInt = 0x10u

const val FACILITY_COMPLUS: UInt = 0x11u

const val FACILITY_AAF: UInt = 0x12u

const val FACILITY_URT: UInt = 0x13u

const val FACILITY_ACS: UInt = 0x14u

const val FACILITY_DPLAY: UInt = 0x15u

const val FACILITY_UMI: UInt = 0x16u

const val FACILITY_SXS: UInt = 0x17u

const val FACILITY_WINDOWS_CE: UInt = 0x18u

const val FACILITY_HTTP: UInt = 0x19u

const val FACILITY_USERMODE_COMMONLOG: UInt = 0x1au

const val FACILITY_WER: UInt = 0x1bu

const val FACILITY_USERMODE_FILTER_MANAGER: UInt = 0x1fu

const val FACILITY_BACKGROUNDCOPY: UInt = 0x20u

const val FACILITY_CONFIGURATION: UInt = 0x21u

const val FACILITY_WIA: UInt = 0x21u

const val FACILITY_STATE_MANAGEMENT: UInt = 0x22u

const val FACILITY_METADIRECTORY: UInt = 0x23u

const val FACILITY_WINDOWSUPDATE: UInt = 0x24u

const val FACILITY_DIRECTORYSERVICE: UInt = 0x25u

const val FACILITY_GRAPHICS: UInt = 0x26u

const val FACILITY_SHELL: UInt = 0x27u

const val FACILITY_NAP: UInt = 0x27u

const val FACILITY_TPM_SERVICES: UInt = 0x28u

const val FACILITY_TPM_SOFTWARE: UInt = 0x29u

const val FACILITY_UI: UInt = 0x2au

const val FACILITY_XAML: UInt = 0x2bu

const val FACILITY_ACTION_QUEUE: UInt = 0x2cu

const val FACILITY_PLA: UInt = 0x30u

const val FACILITY_WINDOWS_SETUP: UInt = 0x30u

const val FACILITY_FVE: UInt = 0x31u

const val FACILITY_FWP: UInt = 0x32u

const val FACILITY_WINRM: UInt = 0x33u

const val FACILITY_NDIS: UInt = 0x34u

const val FACILITY_USERMODE_HYPERVISOR: UInt = 0x35u

const val FACILITY_CMI: UInt = 0x36u

const val FACILITY_USERMODE_VIRTUALIZATION: UInt = 0x37u

const val FACILITY_USERMODE_VOLMGR: UInt = 0x38u

const val FACILITY_BCD: UInt = 0x39u

const val FACILITY_USERMODE_VHD: UInt = 0x3au

const val FACILITY_USERMODE_HNS: UInt = 0x3bu

const val FACILITY_SDIAG: UInt = 0x3cu

const val FACILITY_WEBSERVICES: UInt = 0x3du

const val FACILITY_WINPE: UInt = 0x3du

const val FACILITY_WPN: UInt = 0x3eu

const val FACILITY_WINDOWS_STORE: UInt = 0x3fu

const val FACILITY_INPUT: UInt = 0x40u

const val FACILITY_QUIC: UInt = 0x41u

const val FACILITY_EAP: UInt = 0x42u

const val FACILITY_IORING: UInt = 0x46u

const val FACILITY_WINDOWS_DEFENDER: UInt = 0x50u

const val FACILITY_OPC: UInt = 0x51u

const val FACILITY_XPS: UInt = 0x52u

const val FACILITY_MBN: UInt = 0x54u

const val FACILITY_POWERSHELL: UInt = 0x54u

const val FACILITY_RAS: UInt = 0x53u

const val FACILITY_P2P_INT: UInt = 0x62u

const val FACILITY_P2P: UInt = 0x63u

const val FACILITY_DAF: UInt = 0x64u

const val FACILITY_BLUETOOTH_ATT: UInt = 0x65u

const val FACILITY_AUDIO: UInt = 0x66u

const val FACILITY_STATEREPOSITORY: UInt = 0x67u

const val FACILITY_VISUALCPP: UInt = 0x6du

const val FACILITY_SCRIPT: UInt = 0x70u

const val FACILITY_PARSE: UInt = 0x71u

const val FACILITY_BLB: UInt = 0x78u

const val FACILITY_BLB_CLI: UInt = 0x79u

const val FACILITY_WSBAPP: UInt = 0x7au

const val FACILITY_BLBUI: UInt = 0x80u

const val FACILITY_USN: UInt = 0x81u

const val FACILITY_USERMODE_VOLSNAP: UInt = 0x82u

const val FACILITY_TIERING: UInt = 0x83u

const val FACILITY_WSB_ONLINE: UInt = 0x85u

const val FACILITY_ONLINE_ID: UInt = 0x86u

const val FACILITY_DEVICE_UPDATE_AGENT: UInt = 0x87u

const val FACILITY_DRVSERVICING: UInt = 0x88u

const val FACILITY_DLS: UInt = 0x99u

const val FACILITY_DELIVERY_OPTIMIZATION: UInt = 0xd0u

const val FACILITY_USERMODE_SPACES: UInt = 0xe7u

const val FACILITY_USER_MODE_SECURITY_CORE: UInt = 0xe8u

const val FACILITY_USERMODE_LICENSING: UInt = 0xeau

const val FACILITY_SOS: UInt = 0xa0u

const val FACILITY_OCP_UPDATE_AGENT: UInt = 0xadu

const val FACILITY_DEBUGGERS: UInt = 0xb0u

const val FACILITY_SPP: UInt = 0x100u

const val FACILITY_RESTORE: UInt = 0x100u

const val FACILITY_DMSERVER: UInt = 0x100u

const val FACILITY_DEPLOYMENT_SERVICES_SERVER: UInt = 0x101u

const val FACILITY_DEPLOYMENT_SERVICES_IMAGING: UInt = 0x102u

const val FACILITY_DEPLOYMENT_SERVICES_MANAGEMENT: UInt = 0x103u

const val FACILITY_DEPLOYMENT_SERVICES_UTIL: UInt = 0x104u

const val FACILITY_DEPLOYMENT_SERVICES_BINLSVC: UInt = 0x105u

const val FACILITY_DEPLOYMENT_SERVICES_PXE: UInt = 0x107u

const val FACILITY_DEPLOYMENT_SERVICES_TFTP: UInt = 0x108u

const val FACILITY_DEPLOYMENT_SERVICES_TRANSPORT_MANAGEMENT: UInt = 0x110u

const val FACILITY_DEPLOYMENT_SERVICES_DRIVER_PROVISIONING: UInt = 0x116u

const val FACILITY_DEPLOYMENT_SERVICES_MULTICAST_SERVER: UInt = 0x121u

const val FACILITY_DEPLOYMENT_SERVICES_MULTICAST_CLIENT: UInt = 0x122u

const val FACILITY_DEPLOYMENT_SERVICES_CONTENT_PROVIDER: UInt = 0x125u

const val FACILITY_HSP_SERVICES: UInt = 0x128u

const val FACILITY_HSP_SOFTWARE: UInt = 0x129u

const val FACILITY_LINGUISTIC_SERVICES: UInt = 0x131u

const val FACILITY_AUDIOSTREAMING: UInt = 0x446u

const val FACILITY_TTD: UInt = 0x5d2u

const val FACILITY_ACCELERATOR: UInt = 0x600u

const val FACILITY_WMAAECMA: UInt = 0x7ccu

const val FACILITY_DIRECTMUSIC: UInt = 0x878u

const val FACILITY_DIRECT3D10: UInt = 0x879u

const val FACILITY_DXGI: UInt = 0x87au

const val FACILITY_DXGI_DDI: UInt = 0x87bu

const val FACILITY_DIRECT3D11: UInt = 0x87cu

const val FACILITY_DIRECT3D11_DEBUG: UInt = 0x87du

const val FACILITY_DIRECT3D12: UInt = 0x87eu

const val FACILITY_DIRECT3D12_DEBUG: UInt = 0x87fu

const val FACILITY_DXCORE: UInt = 0x880u

const val FACILITY_PRESENTATION: UInt = 0x881u

const val FACILITY_LEAP: UInt = 0x888u

const val FACILITY_AUDCLNT: UInt = 0x889u

const val FACILITY_WINCODEC_DWRITE_DWM: UInt = 0x898u

const val FACILITY_WINML: UInt = 0x890u

const val FACILITY_DIRECT2D: UInt = 0x899u

const val FACILITY_DEFRAG: UInt = 0x900u

const val FACILITY_USERMODE_SDBUS: UInt = 0x901u

const val FACILITY_JSCRIPT: UInt = 0x902u

const val FACILITY_PIDGENX: UInt = 0xa01u

const val FACILITY_EAS: UInt = 0x55u

const val FACILITY_WEB: UInt = 0x375u

const val FACILITY_WEB_SOCKET: UInt = 0x376u

const val FACILITY_MOBILE: UInt = 0x701u

const val FACILITY_SQLITE: UInt = 0x7afu

const val FACILITY_SERVICE_FABRIC: UInt = 0x7b0u

const val FACILITY_UTC: UInt = 0x7c5u

const val FACILITY_WEP: UInt = 0x801u

const val FACILITY_SYNCENGINE: UInt = 0x802u

const val FACILITY_XBOX: UInt = 0x923u

const val FACILITY_GAME: UInt = 0x924u

const val FACILITY_USERMODE_UNIONFS: UInt = 0x925u

const val FACILITY_USERMODE_PRM: UInt = 0x926u

const val FACILITY_USERMODE_WIN_ACCEL: UInt = 0x927u

const val FACILITY_PPF: UInt = 0x928u

const val FACILITY_PIX: UInt = 0xabcu

const val FACILITY_NT_BIT: UInt = 0x10000000u

typealias FORMAT_MESSAGE_OPTIONS = UInt

const val FORMAT_MESSAGE_ALLOCATE_BUFFER: UInt = 0x100u

const val FORMAT_MESSAGE_ARGUMENT_ARRAY: UInt = 0x2000u

const val FORMAT_MESSAGE_FROM_HMODULE: UInt = 0x800u

const val FORMAT_MESSAGE_FROM_STRING: UInt = 0x400u

const val FORMAT_MESSAGE_FROM_SYSTEM: UInt = 0x1000u

const val FORMAT_MESSAGE_IGNORE_INSERTS: UInt = 0x200u

class FPO_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulOffStart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbProcSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cdwLocals: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cdwParams: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var _bitfield: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

private fun abiIDebugExtendedProperty_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugExtendedProperty_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IDebugExtendedProperty(ptr: COpaquePointer) : IDebugProperty(ptr) {
    fun GetExtendedPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pExtendedPropertyInfo: CPointer<*>?): Int = checkHresult(abiIDebugExtendedProperty_8(ptr, dwFieldSpec, nRadix, pExtendedPropertyInfo))
    fun GetExtendedPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pExtendedPropertyInfo: CValuesRef<*>?): Int = memScoped { GetExtendedPropertyInfo(dwFieldSpec, nRadix, pExtendedPropertyInfo?.getPointer(this)) }
    fun EnumExtendedMembers(dwFieldSpec: UInt, nRadix: UInt, ppeepi: CPointer<*>?): Int = checkHresult(abiIDebugExtendedProperty_9(ptr, dwFieldSpec, nRadix, ppeepi))
    fun EnumExtendedMembers(dwFieldSpec: UInt, nRadix: UInt, ppeepi: CValuesRef<*>?): Int = memScoped { EnumExtendedMembers(dwFieldSpec, nRadix, ppeepi?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c52u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugExtendedPropertyImpl : IDebugPropertyImpl {
    fun GetExtendedPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pExtendedPropertyInfo: COpaquePointer?): Int
    fun EnumExtendedMembers(dwFieldSpec: UInt, nRadix: UInt, ppeepi: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c52u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c52u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c50u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).GetPropertyInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).GetExtendedInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDebugExtendedPropertyImpl).SetValueAsString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).EnumMembers(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).GetParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).GetExtendedPropertyInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugExtendedPropertyImpl).EnumExtendedMembers(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDebugProperty_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDebugProperty_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDebugProperty_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDebugProperty_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIDebugProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pPropertyInfo: CPointer<*>?): Int = checkHresult(abiIDebugProperty_3(ptr, dwFieldSpec, nRadix, pPropertyInfo))
    fun GetPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pPropertyInfo: CValuesRef<*>?): Int = memScoped { GetPropertyInfo(dwFieldSpec, nRadix, pPropertyInfo?.getPointer(this)) }
    fun GetExtendedInfo(cInfos: UInt, rgguidExtendedInfo: CPointer<*>?, rgvar: CPointer<*>?): Int = checkHresult(abiIDebugProperty_4(ptr, cInfos, rgguidExtendedInfo, rgvar))
    fun GetExtendedInfo(cInfos: UInt, rgguidExtendedInfo: CValuesRef<*>?, rgvar: CValuesRef<*>?): Int = memScoped { GetExtendedInfo(cInfos, rgguidExtendedInfo?.getPointer(this), rgvar?.getPointer(this)) }
    fun SetValueAsString(pszValue: CPointer<*>?, nRadix: UInt): Int = checkHresult(abiIDebugProperty_5(ptr, pszValue, nRadix))
    fun SetValueAsString(pszValue: CValuesRef<*>?, nRadix: UInt): Int = memScoped { SetValueAsString(pszValue?.getPointer(this), nRadix) }
    fun EnumMembers(dwFieldSpec: UInt, nRadix: UInt, refiid: CPointer<*>?, ppepi: CPointer<*>?): Int = checkHresult(abiIDebugProperty_6(ptr, dwFieldSpec, nRadix, refiid, ppepi))
    fun EnumMembers(dwFieldSpec: UInt, nRadix: UInt, refiid: CValuesRef<*>?, ppepi: CValuesRef<*>?): Int = memScoped { EnumMembers(dwFieldSpec, nRadix, refiid?.getPointer(this), ppepi?.getPointer(this)) }
    fun GetParent(ppDebugProp: CPointer<*>?): Int = checkHresult(abiIDebugProperty_7(ptr, ppDebugProp))
    fun GetParent(ppDebugProp: CValuesRef<*>?): Int = memScoped { GetParent(ppDebugProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c50u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyImpl {
    fun GetPropertyInfo(dwFieldSpec: UInt, nRadix: UInt, pPropertyInfo: COpaquePointer?): Int
    fun GetExtendedInfo(cInfos: UInt, rgguidExtendedInfo: COpaquePointer?, rgvar: COpaquePointer?): Int
    fun SetValueAsString(pszValue: COpaquePointer?, nRadix: UInt): Int
    fun EnumMembers(dwFieldSpec: UInt, nRadix: UInt, refiid: COpaquePointer?, ppepi: COpaquePointer?): Int
    fun GetParent(ppDebugProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c50u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c50u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDebugPropertyImpl).GetPropertyInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDebugPropertyImpl).GetExtendedInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDebugPropertyImpl).SetValueAsString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDebugPropertyImpl).EnumMembers(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyImpl).GetParent(a0) } },
            ))
        }
    }
}

private fun abiIDebugPropertyEnumType_All_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDebugPropertyEnumType_All(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(__MIDL__IDebugPropertyEnumType_All0000: CPointer<*>?): Int = checkHresult(abiIDebugPropertyEnumType_All_3(ptr, __MIDL__IDebugPropertyEnumType_All0000))
    fun GetName(__MIDL__IDebugPropertyEnumType_All0000: CValuesRef<*>?): Int = memScoped { GetName(__MIDL__IDebugPropertyEnumType_All0000?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyEnumType_AllImpl {
    fun GetName(__MIDL__IDebugPropertyEnumType_All0000: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyEnumType_AllImpl).GetName(a0) } },
            ))
        }
    }
}

open class IDebugPropertyEnumType_Arguments(ptr: COpaquePointer) : IDebugPropertyEnumType_All(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c57u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyEnumType_ArgumentsImpl : IDebugPropertyEnumType_AllImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c57u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c57u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyEnumType_ArgumentsImpl).GetName(a0) } },
            ))
        }
    }
}

open class IDebugPropertyEnumType_Locals(ptr: COpaquePointer) : IDebugPropertyEnumType_All(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c56u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyEnumType_LocalsImpl : IDebugPropertyEnumType_AllImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c56u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c56u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyEnumType_LocalsImpl).GetName(a0) } },
            ))
        }
    }
}

open class IDebugPropertyEnumType_LocalsPlusArgs(ptr: COpaquePointer) : IDebugPropertyEnumType_All(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c58u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyEnumType_LocalsPlusArgsImpl : IDebugPropertyEnumType_AllImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c58u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c58u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyEnumType_LocalsPlusArgsImpl).GetName(a0) } },
            ))
        }
    }
}

open class IDebugPropertyEnumType_Registers(ptr: COpaquePointer) : IDebugPropertyEnumType_All(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c59u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IDebugPropertyEnumType_RegistersImpl : IDebugPropertyEnumType_AllImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c59u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c59u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL), guidOf(0x51973c55u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDebugPropertyEnumType_RegistersImpl).GetName(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugExtendedPropertyInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugExtendedPropertyInfo_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugExtendedPropertyInfo_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugExtendedPropertyInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumDebugExtendedPropertyInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugExtendedPropertyInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgExtendedPropertyInfo: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugExtendedPropertyInfo_3(ptr, celt, rgExtendedPropertyInfo, pceltFetched))
    fun Next(celt: UInt, rgExtendedPropertyInfo: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgExtendedPropertyInfo?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugExtendedPropertyInfo_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugExtendedPropertyInfo_5(ptr))
    fun Clone(pedpe: CPointer<*>?): Int = checkHresult(abiIEnumDebugExtendedPropertyInfo_6(ptr, pedpe))
    fun Clone(pedpe: CValuesRef<*>?): Int = memScoped { Clone(pedpe?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumDebugExtendedPropertyInfo_7(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c53u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugExtendedPropertyInfoImpl {
    fun Next(celt: UInt, rgExtendedPropertyInfo: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(pedpe: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c53u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c53u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugExtendedPropertyInfoImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugExtendedPropertyInfoImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugExtendedPropertyInfoImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugExtendedPropertyInfoImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugExtendedPropertyInfoImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumDebugPropertyInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDebugPropertyInfo_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDebugPropertyInfo_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDebugPropertyInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumDebugPropertyInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDebugPropertyInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, pi: CPointer<*>?, pcEltsfetched: CPointer<*>?): Int = checkHresult(abiIEnumDebugPropertyInfo_3(ptr, celt, pi, pcEltsfetched))
    fun Next(celt: UInt, pi: CValuesRef<*>?, pcEltsfetched: CValuesRef<*>?): Int = memScoped { Next(celt, pi?.getPointer(this), pcEltsfetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumDebugPropertyInfo_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumDebugPropertyInfo_5(ptr))
    fun Clone(ppepi: CPointer<*>?): Int = checkHresult(abiIEnumDebugPropertyInfo_6(ptr, ppepi))
    fun Clone(ppepi: CValuesRef<*>?): Int = memScoped { Clone(ppepi?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumDebugPropertyInfo_7(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c51u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IEnumDebugPropertyInfoImpl {
    fun Next(celt: UInt, pi: COpaquePointer?, pcEltsfetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppepi: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c51u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c51u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDebugPropertyInfoImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDebugPropertyInfoImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDebugPropertyInfoImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugPropertyInfoImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDebugPropertyInfoImpl).GetCount(a0) } },
            ))
        }
    }
}

class IMAGEHLP_CBA_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var severity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var `object`: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class IMAGEHLP_CBA_EVENTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var severity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var `object`: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias IMAGEHLP_CBA_EVENT_SEVERITY = UInt

const val sevInfo: UInt = 0x0u

const val sevProblem: UInt = 0x1u

const val sevAttn: UInt = 0x2u

const val sevFatal: UInt = 0x3u

class IMAGEHLP_CBA_READ_MEMORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var addr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var buf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bytes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bytesread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class IMAGEHLP_DEFERRED_SYMBOL_LOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(16L)
    var Reparse: UByte
        get() = memberAt<UByteVar>(276L).value
        set(value) {
            memberAt<UByteVar>(276L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
}

class IMAGEHLP_DEFERRED_SYMBOL_LOAD64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(304, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var Reparse: UByte
        get() = memberAt<UByteVar>(284L).value
        set(value) {
            memberAt<UByteVar>(284L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
}

class IMAGEHLP_DEFERRED_SYMBOL_LOADW64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var Reparse: UByte
        get() = memberAt<UByteVar>(546L).value
        set(value) {
            memberAt<UByteVar>(546L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(552L).value
        set(value) {
            memberAt<COpaquePointerVar>(552L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
}

class IMAGEHLP_DUPLICATE_SYMBOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfDups: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Symbol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SelectedSymbol: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IMAGEHLP_DUPLICATE_SYMBOL64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfDups: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Symbol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SelectedSymbol: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias IMAGEHLP_EXTENDED_OPTIONS = Int

const val SYMOPT_EX_DISABLEACCESSTIMEUPDATE: Int = 0

const val SYMOPT_EX_LASTVALIDDEBUGDIRECTORY: Int = 1

const val SYMOPT_EX_NOIMPLICITPATTERNSEARCH: Int = 2

const val SYMOPT_EX_NEVERLOADSYMBOLS: Int = 3

const val SYMOPT_EX_DISALLOW_NETWORK_PATHS: Int = 4

const val SYMOPT_EX_MAX: Int = 5

typealias IMAGEHLP_GET_TYPE_INFO_FLAGS = UInt

const val IMAGEHLP_GET_TYPE_INFO_CHILDREN: UInt = 0x2u

const val IMAGEHLP_GET_TYPE_INFO_UNCACHED: UInt = 0x1u

class IMAGEHLP_GET_TYPE_INFO_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumIds: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TypeIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TagFilter: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var NumReqs: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ReqKinds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ReqOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ReqSizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ReqStride: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var BufferSize: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var EntriesMatched: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var EntriesFilled: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var TagsFound: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var AllReqsValid: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var NumReqsValid: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var ReqsValid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

typealias IMAGEHLP_HD_TYPE = Int

const val hdBase: Int = 0

const val hdSym: Int = 1

const val hdSrc: Int = 2

const val hdMax: Int = 3

class IMAGEHLP_JIT_SYMBOLMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class IMAGEHLP_LINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LineNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Address: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class IMAGEHLP_LINE64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LineNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class IMAGEHLP_LINEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LineNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class IMAGEHLP_LINEW64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LineNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class IMAGEHLP_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(572, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ImageSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumSyms: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SymType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val ModuleName: CPointer<ByteVar> get() = arrayMemberAt(28L)
    val ImageName: CPointer<ByteVar> get() = arrayMemberAt(60L)
    val LoadedImageName: CPointer<ByteVar> get() = arrayMemberAt(316L)
}

class IMAGEHLP_MODULE64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1680, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ImageSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var NumSyms: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SymType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val ModuleName: CPointer<ByteVar> get() = arrayMemberAt(36L)
    val ImageName: CPointer<ByteVar> get() = arrayMemberAt(68L)
    val LoadedImageName: CPointer<ByteVar> get() = arrayMemberAt(324L)
    val LoadedPdbName: CPointer<ByteVar> get() = arrayMemberAt(580L)
    var CVSig: UInt
        get() = memberAt<UIntVar>(836L).value
        set(value) {
            memberAt<UIntVar>(836L).value = value
        }
    val CVData: CPointer<ByteVar> get() = arrayMemberAt(840L)
    var PdbSig: UInt
        get() = memberAt<UIntVar>(1620L).value
        set(value) {
            memberAt<UIntVar>(1620L).value = value
        }
    val PdbSig70: GUID get() = memberAt(1624L)
    var PdbAge: UInt
        get() = memberAt<UIntVar>(1640L).value
        set(value) {
            memberAt<UIntVar>(1640L).value = value
        }
    var PdbUnmatched: Int
        get() = memberAt<IntVar>(1644L).value
        set(value) {
            memberAt<IntVar>(1644L).value = value
        }
    var DbgUnmatched: Int
        get() = memberAt<IntVar>(1648L).value
        set(value) {
            memberAt<IntVar>(1648L).value = value
        }
    var LineNumbers: Int
        get() = memberAt<IntVar>(1652L).value
        set(value) {
            memberAt<IntVar>(1652L).value = value
        }
    var GlobalSymbols: Int
        get() = memberAt<IntVar>(1656L).value
        set(value) {
            memberAt<IntVar>(1656L).value = value
        }
    var TypeInfo: Int
        get() = memberAt<IntVar>(1660L).value
        set(value) {
            memberAt<IntVar>(1660L).value = value
        }
    var SourceIndexed: Int
        get() = memberAt<IntVar>(1664L).value
        set(value) {
            memberAt<IntVar>(1664L).value = value
        }
    var Publics: Int
        get() = memberAt<IntVar>(1668L).value
        set(value) {
            memberAt<IntVar>(1668L).value = value
        }
    var MachineType: UInt
        get() = memberAt<UIntVar>(1672L).value
        set(value) {
            memberAt<UIntVar>(1672L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(1676L).value
        set(value) {
            memberAt<UIntVar>(1676L).value = value
        }
}

class IMAGEHLP_MODULE64_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1688, 8)

    val Module: IMAGEHLP_MODULE64 get() = memberAt(0L)
    var RegionFlags: UInt
        get() = memberAt<UIntVar>(1680L).value
        set(value) {
            memberAt<UIntVar>(1680L).value = value
        }
}

class IMAGEHLP_MODULEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1116, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ImageSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumSyms: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SymType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val ModuleName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val ImageName: CPointer<UShortVar> get() = arrayMemberAt(92L)
    val LoadedImageName: CPointer<UShortVar> get() = arrayMemberAt(604L)
}

class IMAGEHLP_MODULEW64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3264, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ImageSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var NumSyms: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SymType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val ModuleName: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val ImageName: CPointer<UShortVar> get() = arrayMemberAt(100L)
    val LoadedImageName: CPointer<UShortVar> get() = arrayMemberAt(612L)
    val LoadedPdbName: CPointer<UShortVar> get() = arrayMemberAt(1124L)
    var CVSig: UInt
        get() = memberAt<UIntVar>(1636L).value
        set(value) {
            memberAt<UIntVar>(1636L).value = value
        }
    val CVData: CPointer<UShortVar> get() = arrayMemberAt(1640L)
    var PdbSig: UInt
        get() = memberAt<UIntVar>(3200L).value
        set(value) {
            memberAt<UIntVar>(3200L).value = value
        }
    val PdbSig70: GUID get() = memberAt(3204L)
    var PdbAge: UInt
        get() = memberAt<UIntVar>(3220L).value
        set(value) {
            memberAt<UIntVar>(3220L).value = value
        }
    var PdbUnmatched: Int
        get() = memberAt<IntVar>(3224L).value
        set(value) {
            memberAt<IntVar>(3224L).value = value
        }
    var DbgUnmatched: Int
        get() = memberAt<IntVar>(3228L).value
        set(value) {
            memberAt<IntVar>(3228L).value = value
        }
    var LineNumbers: Int
        get() = memberAt<IntVar>(3232L).value
        set(value) {
            memberAt<IntVar>(3232L).value = value
        }
    var GlobalSymbols: Int
        get() = memberAt<IntVar>(3236L).value
        set(value) {
            memberAt<IntVar>(3236L).value = value
        }
    var TypeInfo: Int
        get() = memberAt<IntVar>(3240L).value
        set(value) {
            memberAt<IntVar>(3240L).value = value
        }
    var SourceIndexed: Int
        get() = memberAt<IntVar>(3244L).value
        set(value) {
            memberAt<IntVar>(3244L).value = value
        }
    var Publics: Int
        get() = memberAt<IntVar>(3248L).value
        set(value) {
            memberAt<IntVar>(3248L).value = value
        }
    var MachineType: UInt
        get() = memberAt<UIntVar>(3252L).value
        set(value) {
            memberAt<UIntVar>(3252L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(3256L).value
        set(value) {
            memberAt<UIntVar>(3256L).value = value
        }
}

class IMAGEHLP_MODULEW64_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3272, 8)

    val Module: IMAGEHLP_MODULEW64 get() = memberAt(0L)
    var RegionFlags: UInt
        get() = memberAt<UIntVar>(3264L).value
        set(value) {
            memberAt<UIntVar>(3264L).value = value
        }
}

typealias IMAGEHLP_SF_TYPE = Int

const val sfImage: Int = 0

const val sfDbg: Int = 1

const val sfPdb: Int = 2

const val sfMpd: Int = 3

const val sfMax: Int = 4

class IMAGEHLP_STACK_FRAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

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
    var BackingStoreOffset: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var FuncTableEntry: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    val Params: CPointer<ULongVar> get() = arrayMemberAt(48L)
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(80L)
    var Virtual: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

typealias IMAGEHLP_STATUS_REASON = Int

const val BindOutOfMemory: Int = 0

const val BindRvaToVaFailed: Int = 1

const val BindNoRoomInImage: Int = 2

const val BindImportModuleFailed: Int = 3

const val BindImportProcedureFailed: Int = 4

const val BindImportModule: Int = 5

const val BindImportProcedure: Int = 6

const val BindForwarder: Int = 7

const val BindForwarderNOT: Int = 8

const val BindImageModified: Int = 9

const val BindExpandFileHeaders: Int = 10

const val BindImageComplete: Int = 11

const val BindMismatchedSymbols: Int = 12

const val BindSymbolsNotUpdated: Int = 13

const val BindImportProcedure32: Int = 14

const val BindImportProcedure64: Int = 15

const val BindForwarder32: Int = 16

const val BindForwarder64: Int = 17

const val BindForwarderNOT32: Int = 18

const val BindForwarderNOT64: Int = 19

class IMAGEHLP_SYMBOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Address: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxNameLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Name: CPointer<ByteVar> get() = arrayMemberAt(20L)
}

class IMAGEHLP_SYMBOL64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxNameLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Name: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class IMAGEHLP_SYMBOL64_PACKAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2040, 8)

    val sym: IMAGEHLP_SYMBOL64 get() = memberAt(0L)
    val name: CPointer<ByteVar> get() = arrayMemberAt(32L)
}

class IMAGEHLP_SYMBOLW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Address: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxNameLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Name: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class IMAGEHLP_SYMBOLW64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxNameLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Name: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class IMAGEHLP_SYMBOLW64_PACKAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4040, 8)

    val sym: IMAGEHLP_SYMBOLW64 get() = memberAt(0L)
    val name: CPointer<UShortVar> get() = arrayMemberAt(32L)
}

class IMAGEHLP_SYMBOLW_PACKAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4028, 4)

    val sym: IMAGEHLP_SYMBOLW get() = memberAt(0L)
    val name: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class IMAGEHLP_SYMBOL_PACKAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2028, 4)

    val sym: IMAGEHLP_SYMBOL get() = memberAt(0L)
    val name: CPointer<ByteVar> get() = arrayMemberAt(24L)
}

class IMAGEHLP_SYMBOL_SRC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var sizeofstruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val file: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

typealias IMAGEHLP_SYMBOL_TYPE_INFO = Int

const val TI_GET_SYMTAG: Int = 0

const val TI_GET_SYMNAME: Int = 1

const val TI_GET_LENGTH: Int = 2

const val TI_GET_TYPE: Int = 3

const val TI_GET_TYPEID: Int = 4

const val TI_GET_BASETYPE: Int = 5

const val TI_GET_ARRAYINDEXTYPEID: Int = 6

const val TI_FINDCHILDREN: Int = 7

const val TI_GET_DATAKIND: Int = 8

const val TI_GET_ADDRESSOFFSET: Int = 9

const val TI_GET_OFFSET: Int = 10

const val TI_GET_VALUE: Int = 11

const val TI_GET_COUNT: Int = 12

const val TI_GET_CHILDRENCOUNT: Int = 13

const val TI_GET_BITPOSITION: Int = 14

const val TI_GET_VIRTUALBASECLASS: Int = 15

const val TI_GET_VIRTUALTABLESHAPEID: Int = 16

const val TI_GET_VIRTUALBASEPOINTEROFFSET: Int = 17

const val TI_GET_CLASSPARENTID: Int = 18

const val TI_GET_NESTED: Int = 19

const val TI_GET_SYMINDEX: Int = 20

const val TI_GET_LEXICALPARENT: Int = 21

const val TI_GET_ADDRESS: Int = 22

const val TI_GET_THISADJUST: Int = 23

const val TI_GET_UDTKIND: Int = 24

const val TI_IS_EQUIV_TO: Int = 25

const val TI_GET_CALLING_CONVENTION: Int = 26

const val TI_IS_CLOSE_EQUIV_TO: Int = 27

const val TI_GTIEX_REQS_VALID: Int = 28

const val TI_GET_VIRTUALBASEOFFSET: Int = 29

const val TI_GET_VIRTUALBASEDISPINDEX: Int = 30

const val TI_GET_IS_REFERENCE: Int = 31

const val TI_GET_INDIRECTVIRTUALBASECLASS: Int = 32

const val TI_GET_VIRTUALBASETABLETYPE: Int = 33

const val TI_GET_OBJECTPOINTERTYPE: Int = 34

const val TI_GET_DISCRIMINATEDUNION_TAG_TYPEID: Int = 35

const val TI_GET_DISCRIMINATEDUNION_TAG_OFFSET: Int = 36

const val TI_GET_DISCRIMINATEDUNION_TAG_RANGESCOUNT: Int = 37

const val TI_GET_DISCRIMINATEDUNION_TAG_RANGES: Int = 38

const val IMAGEHLP_SYMBOL_TYPE_INFO_MAX: Int = 39

class IMAGE_ARM64_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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

        var UnwindData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var BeginAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class IMAGE_COFF_SYMBOLS_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var NumberOfSymbols: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LvaToFirstSymbol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfLinenumbers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var LvaToFirstLinenumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var RvaToFirstByteOfCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var RvaToLastByteOfCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var RvaToFirstByteOfData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var RvaToLastByteOfData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class IMAGE_COR20_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var EntryPointToken: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EntryPointRVA: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MajorRuntimeVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MinorRuntimeVersion: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val MetaData: IMAGE_DATA_DIRECTORY get() = memberAt(8L)
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    val Resources: IMAGE_DATA_DIRECTORY get() = memberAt(24L)
    val StrongNameSignature: IMAGE_DATA_DIRECTORY get() = memberAt(32L)
    val CodeManagerTable: IMAGE_DATA_DIRECTORY get() = memberAt(40L)
    val VTableFixups: IMAGE_DATA_DIRECTORY get() = memberAt(48L)
    val ExportAddressTableJumps: IMAGE_DATA_DIRECTORY get() = memberAt(56L)
    val ManagedNativeHeader: IMAGE_DATA_DIRECTORY get() = memberAt(64L)
}

class IMAGE_DATA_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var VirtualAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_DEBUG_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Characteristics: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SizeOfData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AddressOfRawData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PointerToRawData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class IMAGE_DEBUG_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    val List: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(0L)
    var ReservedSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ReservedMappedBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReservedMachine: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var ReservedCharacteristics: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var ReservedCheckSum: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ImageBase: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ReservedNumberOfSections: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ReservedSections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ReservedExportedNamesSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ReservedExportedNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ReservedNumberOfFunctionTableEntries: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ReservedFunctionTableEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ReservedLowestFunctionStartingAddress: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ReservedHighestFunctionEndingAddress: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var ReservedNumberOfFpoTableEntries: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ReservedFpoTableEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var SizeOfCoffSymbols: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var CoffSymbols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ReservedSizeOfCodeViewSymbols: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ReservedCodeViewSymbols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var ImageFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var ImageFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var ReservedDebugFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var ReservedTimeDateStamp: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var ReservedRomImage: Int
        get() = memberAt<IntVar>(180L).value
        set(value) {
            memberAt<IntVar>(180L).value = value
        }
    var ReservedDebugDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var ReservedNumberOfDebugDirectories: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var ReservedOriginalFunctionTableBaseAddress: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(200L)
}

typealias IMAGE_DEBUG_TYPE = UInt

const val IMAGE_DEBUG_TYPE_UNKNOWN: UInt = 0x0u

const val IMAGE_DEBUG_TYPE_COFF: UInt = 0x1u

const val IMAGE_DEBUG_TYPE_CODEVIEW: UInt = 0x2u

const val IMAGE_DEBUG_TYPE_FPO: UInt = 0x3u

const val IMAGE_DEBUG_TYPE_MISC: UInt = 0x4u

const val IMAGE_DEBUG_TYPE_EXCEPTION: UInt = 0x5u

const val IMAGE_DEBUG_TYPE_FIXUP: UInt = 0x6u

const val IMAGE_DEBUG_TYPE_BORLAND: UInt = 0x9u

typealias IMAGE_DIRECTORY_ENTRY = UShort

const val IMAGE_DIRECTORY_ENTRY_ARCHITECTURE: UShort = 7u

const val IMAGE_DIRECTORY_ENTRY_BASERELOC: UShort = 5u

const val IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT: UShort = 11u

const val IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR: UShort = 14u

const val IMAGE_DIRECTORY_ENTRY_DEBUG: UShort = 6u

const val IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT: UShort = 13u

const val IMAGE_DIRECTORY_ENTRY_EXCEPTION: UShort = 3u

const val IMAGE_DIRECTORY_ENTRY_EXPORT: UShort = 0u

const val IMAGE_DIRECTORY_ENTRY_GLOBALPTR: UShort = 8u

const val IMAGE_DIRECTORY_ENTRY_IAT: UShort = 12u

const val IMAGE_DIRECTORY_ENTRY_IMPORT: UShort = 1u

const val IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG: UShort = 10u

const val IMAGE_DIRECTORY_ENTRY_RESOURCE: UShort = 2u

const val IMAGE_DIRECTORY_ENTRY_SECURITY: UShort = 4u

const val IMAGE_DIRECTORY_ENTRY_TLS: UShort = 9u

typealias IMAGE_DLL_CHARACTERISTICS = UShort

const val IMAGE_DLLCHARACTERISTICS_HIGH_ENTROPY_VA: UShort = 32u

const val IMAGE_DLLCHARACTERISTICS_DYNAMIC_BASE: UShort = 64u

const val IMAGE_DLLCHARACTERISTICS_FORCE_INTEGRITY: UShort = 128u

const val IMAGE_DLLCHARACTERISTICS_NX_COMPAT: UShort = 256u

const val IMAGE_DLLCHARACTERISTICS_NO_ISOLATION: UShort = 512u

const val IMAGE_DLLCHARACTERISTICS_NO_SEH: UShort = 1024u

const val IMAGE_DLLCHARACTERISTICS_NO_BIND: UShort = 2048u

const val IMAGE_DLLCHARACTERISTICS_APPCONTAINER: UShort = 4096u

const val IMAGE_DLLCHARACTERISTICS_WDM_DRIVER: UShort = 8192u

const val IMAGE_DLLCHARACTERISTICS_GUARD_CF: UShort = 16384u

const val IMAGE_DLLCHARACTERISTICS_TERMINAL_SERVER_AWARE: UShort = 32768u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_COMPAT: UShort = 1u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_COMPAT_STRICT_MODE: UShort = 2u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_SET_CONTEXT_IP_VALIDATION_RELAXED_MODE: UShort = 4u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_DYNAMIC_APIS_ALLOW_IN_PROC: UShort = 8u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_RESERVED_1: UShort = 16u

const val IMAGE_DLLCHARACTERISTICS_EX_CET_RESERVED_2: UShort = 32u

const val IMAGE_DLLCHARACTERISTICS_EX_FORWARD_CFI_COMPAT: UShort = 64u

const val IMAGE_DLLCHARACTERISTICS_EX_HOTPATCH_COMPATIBLE: UShort = 128u

typealias IMAGE_FILE_CHARACTERISTICS = UShort

const val IMAGE_FILE_RELOCS_STRIPPED: UShort = 1u

const val IMAGE_FILE_EXECUTABLE_IMAGE: UShort = 2u

const val IMAGE_FILE_LINE_NUMS_STRIPPED: UShort = 4u

const val IMAGE_FILE_LOCAL_SYMS_STRIPPED: UShort = 8u

const val IMAGE_FILE_AGGRESIVE_WS_TRIM: UShort = 16u

const val IMAGE_FILE_LARGE_ADDRESS_AWARE: UShort = 32u

const val IMAGE_FILE_BYTES_REVERSED_LO: UShort = 128u

const val IMAGE_FILE_32BIT_MACHINE: UShort = 256u

const val IMAGE_FILE_DEBUG_STRIPPED: UShort = 512u

const val IMAGE_FILE_REMOVABLE_RUN_FROM_SWAP: UShort = 1024u

const val IMAGE_FILE_NET_RUN_FROM_SWAP: UShort = 2048u

const val IMAGE_FILE_SYSTEM: UShort = 4096u

const val IMAGE_FILE_DLL: UShort = 8192u

const val IMAGE_FILE_UP_SYSTEM_ONLY: UShort = 16384u

const val IMAGE_FILE_BYTES_REVERSED_HI: UShort = 32768u

typealias IMAGE_FILE_CHARACTERISTICS2 = UInt

const val IMAGE_FILE_RELOCS_STRIPPED2: UInt = 0x1u

const val IMAGE_FILE_EXECUTABLE_IMAGE2: UInt = 0x2u

const val IMAGE_FILE_LINE_NUMS_STRIPPED2: UInt = 0x4u

const val IMAGE_FILE_LOCAL_SYMS_STRIPPED2: UInt = 0x8u

const val IMAGE_FILE_AGGRESIVE_WS_TRIM2: UInt = 0x10u

const val IMAGE_FILE_LARGE_ADDRESS_AWARE2: UInt = 0x20u

const val IMAGE_FILE_BYTES_REVERSED_LO2: UInt = 0x80u

const val IMAGE_FILE_32BIT_MACHINE2: UInt = 0x100u

const val IMAGE_FILE_DEBUG_STRIPPED2: UInt = 0x200u

const val IMAGE_FILE_REMOVABLE_RUN_FROM_SWAP2: UInt = 0x400u

const val IMAGE_FILE_NET_RUN_FROM_SWAP2: UInt = 0x800u

const val IMAGE_FILE_SYSTEM_2: UInt = 0x1000u

const val IMAGE_FILE_DLL_2: UInt = 0x2000u

const val IMAGE_FILE_UP_SYSTEM_ONLY_2: UInt = 0x4000u

const val IMAGE_FILE_BYTES_REVERSED_HI_2: UInt = 0x8000u

class IMAGE_FILE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Machine: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NumberOfSections: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PointerToSymbolTable: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfSymbols: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SizeOfOptionalHeader: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Characteristics: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class IMAGE_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var StartingAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndingAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EndOfPrologue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IMAGE_FUNCTION_ENTRY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var EndOfPrologue: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var UnwindInfoAddress: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var StartingAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var EndingAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class IMAGE_LOAD_CONFIG_CODE_INTEGRITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Flags: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Catalog: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var CatalogOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IMAGE_LOAD_CONFIG_DIRECTORY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var GlobalFlagsClear: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var GlobalFlagsSet: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CriticalSectionDefaultTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeCommitFreeBlockThreshold: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DeCommitTotalFreeThreshold: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var LockPrefixTable: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaximumAllocationSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var VirtualMemoryThreshold: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ProcessHeapFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ProcessAffinityMask: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CSDVersion: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var DependentLoadFlags: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var EditList: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SecurityCookie: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var SEHandlerTable: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SEHandlerCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var GuardCFCheckFunctionPointer: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var GuardCFDispatchFunctionPointer: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var GuardCFFunctionTable: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var GuardCFFunctionCount: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var GuardFlags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val CodeIntegrity: IMAGE_LOAD_CONFIG_CODE_INTEGRITY get() = memberAt(92L)
    var GuardAddressTakenIatEntryTable: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var GuardAddressTakenIatEntryCount: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var GuardLongJumpTargetTable: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var GuardLongJumpTargetCount: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var DynamicValueRelocTable: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var CHPEMetadataPointer: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var GuardRFFailureRoutine: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var GuardRFFailureRoutineFunctionPointer: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var DynamicValueRelocTableOffset: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var DynamicValueRelocTableSection: UShort
        get() = memberAt<UShortVar>(140L).value
        set(value) {
            memberAt<UShortVar>(140L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(142L).value
        set(value) {
            memberAt<UShortVar>(142L).value = value
        }
    var GuardRFVerifyStackPointerFunctionPointer: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var HotPatchTableOffset: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var EnclaveConfigurationPointer: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var VolatileMetadataPointer: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var GuardEHContinuationTable: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var GuardEHContinuationCount: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var GuardXFGCheckFunctionPointer: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var GuardXFGDispatchFunctionPointer: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var GuardXFGTableDispatchFunctionPointer: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var CastGuardOsDeterminedFailureMode: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var GuardMemcpyFunctionPointer: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var UmaFunctionPointers: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
}

class IMAGE_LOAD_CONFIG_DIRECTORY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(328, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var GlobalFlagsClear: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var GlobalFlagsSet: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CriticalSectionDefaultTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeCommitFreeBlockThreshold: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var DeCommitTotalFreeThreshold: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var LockPrefixTable: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var MaximumAllocationSize: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var VirtualMemoryThreshold: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ProcessAffinityMask: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ProcessHeapFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var CSDVersion: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var DependentLoadFlags: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var EditList: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var SecurityCookie: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var SEHandlerTable: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var SEHandlerCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var GuardCFCheckFunctionPointer: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var GuardCFDispatchFunctionPointer: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var GuardCFFunctionTable: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var GuardCFFunctionCount: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var GuardFlags: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    val CodeIntegrity: IMAGE_LOAD_CONFIG_CODE_INTEGRITY get() = memberAt(148L)
    var GuardAddressTakenIatEntryTable: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var GuardAddressTakenIatEntryCount: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
    var GuardLongJumpTargetTable: ULong
        get() = memberAt<ULongVar>(176L).value
        set(value) {
            memberAt<ULongVar>(176L).value = value
        }
    var GuardLongJumpTargetCount: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    var DynamicValueRelocTable: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var CHPEMetadataPointer: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    var GuardRFFailureRoutine: ULong
        get() = memberAt<ULongVar>(208L).value
        set(value) {
            memberAt<ULongVar>(208L).value = value
        }
    var GuardRFFailureRoutineFunctionPointer: ULong
        get() = memberAt<ULongVar>(216L).value
        set(value) {
            memberAt<ULongVar>(216L).value = value
        }
    var DynamicValueRelocTableOffset: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var DynamicValueRelocTableSection: UShort
        get() = memberAt<UShortVar>(228L).value
        set(value) {
            memberAt<UShortVar>(228L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(230L).value
        set(value) {
            memberAt<UShortVar>(230L).value = value
        }
    var GuardRFVerifyStackPointerFunctionPointer: ULong
        get() = memberAt<ULongVar>(232L).value
        set(value) {
            memberAt<ULongVar>(232L).value = value
        }
    var HotPatchTableOffset: UInt
        get() = memberAt<UIntVar>(240L).value
        set(value) {
            memberAt<UIntVar>(240L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var EnclaveConfigurationPointer: ULong
        get() = memberAt<ULongVar>(248L).value
        set(value) {
            memberAt<ULongVar>(248L).value = value
        }
    var VolatileMetadataPointer: ULong
        get() = memberAt<ULongVar>(256L).value
        set(value) {
            memberAt<ULongVar>(256L).value = value
        }
    var GuardEHContinuationTable: ULong
        get() = memberAt<ULongVar>(264L).value
        set(value) {
            memberAt<ULongVar>(264L).value = value
        }
    var GuardEHContinuationCount: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var GuardXFGCheckFunctionPointer: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var GuardXFGDispatchFunctionPointer: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    var GuardXFGTableDispatchFunctionPointer: ULong
        get() = memberAt<ULongVar>(296L).value
        set(value) {
            memberAt<ULongVar>(296L).value = value
        }
    var CastGuardOsDeterminedFailureMode: ULong
        get() = memberAt<ULongVar>(304L).value
        set(value) {
            memberAt<ULongVar>(304L).value = value
        }
    var GuardMemcpyFunctionPointer: ULong
        get() = memberAt<ULongVar>(312L).value
        set(value) {
            memberAt<ULongVar>(312L).value = value
        }
    var UmaFunctionPointers: ULong
        get() = memberAt<ULongVar>(320L).value
        set(value) {
            memberAt<ULongVar>(320L).value = value
        }
}

class IMAGE_NT_HEADERS32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(248, 4)

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FileHeader: IMAGE_FILE_HEADER get() = memberAt(4L)
    val OptionalHeader: IMAGE_OPTIONAL_HEADER32 get() = memberAt(24L)
}

class IMAGE_NT_HEADERS64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FileHeader: IMAGE_FILE_HEADER get() = memberAt(4L)
    val OptionalHeader: IMAGE_OPTIONAL_HEADER64 get() = memberAt(24L)
}

class IMAGE_OPTIONAL_HEADER32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 4)

    var Magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MajorLinkerVersion: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var MinorLinkerVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var SizeOfCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SizeOfInitializedData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SizeOfUninitializedData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AddressOfEntryPoint: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BaseOfCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BaseOfData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ImageBase: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SectionAlignment: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var FileAlignment: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MajorOperatingSystemVersion: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var MinorOperatingSystemVersion: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var MajorImageVersion: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var MinorImageVersion: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var MajorSubsystemVersion: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var MinorSubsystemVersion: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var Win32VersionValue: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SizeOfHeaders: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Subsystem: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var DllCharacteristics: UShort
        get() = memberAt<UShortVar>(70L).value
        set(value) {
            memberAt<UShortVar>(70L).value = value
        }
    var SizeOfStackReserve: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var SizeOfStackCommit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var SizeOfHeapReserve: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SizeOfHeapCommit: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var LoaderFlags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var NumberOfRvaAndSizes: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    val DataDirectory: CPointer<IMAGE_DATA_DIRECTORY> get() = arrayMemberAt(96L)
}

class IMAGE_OPTIONAL_HEADER64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 4)

    var Magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MajorLinkerVersion: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var MinorLinkerVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var SizeOfCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SizeOfInitializedData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SizeOfUninitializedData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AddressOfEntryPoint: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BaseOfCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ImageBase: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SectionAlignment: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var FileAlignment: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MajorOperatingSystemVersion: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var MinorOperatingSystemVersion: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var MajorImageVersion: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var MinorImageVersion: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var MajorSubsystemVersion: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var MinorSubsystemVersion: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var Win32VersionValue: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SizeOfHeaders: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Subsystem: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var DllCharacteristics: UShort
        get() = memberAt<UShortVar>(70L).value
        set(value) {
            memberAt<UShortVar>(70L).value = value
        }
    var SizeOfStackReserve: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var SizeOfStackCommit: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var SizeOfHeapReserve: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var SizeOfHeapCommit: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var LoaderFlags: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var NumberOfRvaAndSizes: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    val DataDirectory: CPointer<IMAGE_DATA_DIRECTORY> get() = arrayMemberAt(112L)
}

typealias IMAGE_OPTIONAL_HEADER_MAGIC = UShort

const val IMAGE_NT_OPTIONAL_HDR_MAGIC: UShort = 523u

const val IMAGE_NT_OPTIONAL_HDR32_MAGIC: UShort = 267u

const val IMAGE_NT_OPTIONAL_HDR64_MAGIC: UShort = 523u

const val IMAGE_ROM_OPTIONAL_HDR_MAGIC: UShort = 263u

class IMAGE_ROM_HEADERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val FileHeader: IMAGE_FILE_HEADER get() = memberAt(0L)
    val OptionalHeader: IMAGE_ROM_OPTIONAL_HEADER get() = memberAt(20L)
}

class IMAGE_ROM_OPTIONAL_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var Magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MajorLinkerVersion: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var MinorLinkerVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var SizeOfCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SizeOfInitializedData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SizeOfUninitializedData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AddressOfEntryPoint: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BaseOfCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BaseOfData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BaseOfBss: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var GprMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val CprMask: CPointer<UIntVar> get() = arrayMemberAt(36L)
    var GpValue: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class IMAGE_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var UnwindInfoAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var UnwindData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var BeginAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias IMAGE_SECTION_CHARACTERISTICS = UInt

const val IMAGE_SCN_TYPE_NO_PAD: UInt = 0x8u

const val IMAGE_SCN_CNT_CODE: UInt = 0x20u

const val IMAGE_SCN_CNT_INITIALIZED_DATA: UInt = 0x40u

const val IMAGE_SCN_CNT_UNINITIALIZED_DATA: UInt = 0x80u

const val IMAGE_SCN_LNK_OTHER: UInt = 0x100u

const val IMAGE_SCN_LNK_INFO: UInt = 0x200u

const val IMAGE_SCN_LNK_REMOVE: UInt = 0x800u

const val IMAGE_SCN_LNK_COMDAT: UInt = 0x1000u

const val IMAGE_SCN_NO_DEFER_SPEC_EXC: UInt = 0x4000u

const val IMAGE_SCN_GPREL: UInt = 0x8000u

const val IMAGE_SCN_MEM_FARDATA: UInt = 0x8000u

const val IMAGE_SCN_MEM_PURGEABLE: UInt = 0x20000u

const val IMAGE_SCN_MEM_16BIT: UInt = 0x20000u

const val IMAGE_SCN_MEM_LOCKED: UInt = 0x40000u

const val IMAGE_SCN_MEM_PRELOAD: UInt = 0x80000u

const val IMAGE_SCN_ALIGN_1BYTES: UInt = 0x100000u

const val IMAGE_SCN_ALIGN_2BYTES: UInt = 0x200000u

const val IMAGE_SCN_ALIGN_4BYTES: UInt = 0x300000u

const val IMAGE_SCN_ALIGN_8BYTES: UInt = 0x400000u

const val IMAGE_SCN_ALIGN_16BYTES: UInt = 0x500000u

const val IMAGE_SCN_ALIGN_32BYTES: UInt = 0x600000u

const val IMAGE_SCN_ALIGN_64BYTES: UInt = 0x700000u

const val IMAGE_SCN_ALIGN_128BYTES: UInt = 0x800000u

const val IMAGE_SCN_ALIGN_256BYTES: UInt = 0x900000u

const val IMAGE_SCN_ALIGN_512BYTES: UInt = 0xa00000u

const val IMAGE_SCN_ALIGN_1024BYTES: UInt = 0xb00000u

const val IMAGE_SCN_ALIGN_2048BYTES: UInt = 0xc00000u

const val IMAGE_SCN_ALIGN_4096BYTES: UInt = 0xd00000u

const val IMAGE_SCN_ALIGN_8192BYTES: UInt = 0xe00000u

const val IMAGE_SCN_ALIGN_MASK: UInt = 0xf00000u

const val IMAGE_SCN_LNK_NRELOC_OVFL: UInt = 0x1000000u

const val IMAGE_SCN_MEM_DISCARDABLE: UInt = 0x2000000u

const val IMAGE_SCN_MEM_NOT_CACHED: UInt = 0x4000000u

const val IMAGE_SCN_MEM_NOT_PAGED: UInt = 0x8000000u

const val IMAGE_SCN_MEM_SHARED: UInt = 0x10000000u

const val IMAGE_SCN_MEM_EXECUTE: UInt = 0x20000000u

const val IMAGE_SCN_MEM_READ: UInt = 0x40000000u

const val IMAGE_SCN_MEM_WRITE: UInt = 0x80000000u

const val IMAGE_SCN_SCALE_INDEX: UInt = 0x1u

class IMAGE_SECTION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    class _Misc_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var PhysicalAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var VirtualSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Name: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Misc: _Misc_e__Union get() = memberAt(8L)
    var VirtualAddress: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SizeOfRawData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PointerToRawData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PointerToRelocations: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PointerToLinenumbers: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var NumberOfRelocations: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var NumberOfLinenumbers: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var Characteristics: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias IMAGE_SUBSYSTEM = UShort

const val IMAGE_SUBSYSTEM_UNKNOWN: UShort = 0u

const val IMAGE_SUBSYSTEM_NATIVE: UShort = 1u

const val IMAGE_SUBSYSTEM_WINDOWS_GUI: UShort = 2u

const val IMAGE_SUBSYSTEM_WINDOWS_CUI: UShort = 3u

const val IMAGE_SUBSYSTEM_OS2_CUI: UShort = 5u

const val IMAGE_SUBSYSTEM_POSIX_CUI: UShort = 7u

const val IMAGE_SUBSYSTEM_NATIVE_WINDOWS: UShort = 8u

const val IMAGE_SUBSYSTEM_WINDOWS_CE_GUI: UShort = 9u

const val IMAGE_SUBSYSTEM_EFI_APPLICATION: UShort = 10u

const val IMAGE_SUBSYSTEM_EFI_BOOT_SERVICE_DRIVER: UShort = 11u

const val IMAGE_SUBSYSTEM_EFI_RUNTIME_DRIVER: UShort = 12u

const val IMAGE_SUBSYSTEM_EFI_ROM: UShort = 13u

const val IMAGE_SUBSYSTEM_XBOX: UShort = 14u

const val IMAGE_SUBSYSTEM_WINDOWS_BOOT_APPLICATION: UShort = 16u

const val IMAGE_SUBSYSTEM_XBOX_CODE_CATALOG: UShort = 17u

private fun abiIObjectSafety_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIObjectSafety_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class IObjectSafety(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInterfaceSafetyOptions(riid: CPointer<*>?, pdwSupportedOptions: CPointer<*>?, pdwEnabledOptions: CPointer<*>?): Int = checkHresult(abiIObjectSafety_3(ptr, riid, pdwSupportedOptions, pdwEnabledOptions))
    fun GetInterfaceSafetyOptions(riid: CValuesRef<*>?, pdwSupportedOptions: CValuesRef<*>?, pdwEnabledOptions: CValuesRef<*>?): Int = memScoped { GetInterfaceSafetyOptions(riid?.getPointer(this), pdwSupportedOptions?.getPointer(this), pdwEnabledOptions?.getPointer(this)) }
    fun SetInterfaceSafetyOptions(riid: CPointer<*>?, dwOptionSetMask: UInt, dwEnabledOptions: UInt): Int = checkHresult(abiIObjectSafety_4(ptr, riid, dwOptionSetMask, dwEnabledOptions))
    fun SetInterfaceSafetyOptions(riid: CValuesRef<*>?, dwOptionSetMask: UInt, dwEnabledOptions: UInt): Int = memScoped { SetInterfaceSafetyOptions(riid?.getPointer(this), dwOptionSetMask, dwEnabledOptions) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb5bdc81u, 0x93c1u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IObjectSafetyImpl {
    fun GetInterfaceSafetyOptions(riid: COpaquePointer?, pdwSupportedOptions: COpaquePointer?, pdwEnabledOptions: COpaquePointer?): Int
    fun SetInterfaceSafetyOptions(riid: COpaquePointer?, dwOptionSetMask: UInt, dwEnabledOptions: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb5bdc81u, 0x93c1u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb5bdc81u, 0x93c1u, 0x11cfu, 0x8f2000805f2cd064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IObjectSafetyImpl).GetInterfaceSafetyOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IObjectSafetyImpl).SetInterfaceSafetyOptions(a0, a1, a2) } },
            ))
        }
    }
}

class IPMI_OS_SEL_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(21, 1)

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RecordType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

typealias IPMI_OS_SEL_RECORD_TYPE = Int

const val IpmiOsSelRecordTypeWhea: Int = 0

const val IpmiOsSelRecordTypeOther: Int = 1

const val IpmiOsSelRecordTypeWheaErrorXpfMca: Int = 2

const val IpmiOsSelRecordTypeWheaErrorPci: Int = 3

const val IpmiOsSelRecordTypeWheaErrorNmi: Int = 4

const val IpmiOsSelRecordTypeWheaErrorOther: Int = 5

const val IpmiOsSelRecordTypeRaw: Int = 6

const val IpmiOsSelRecordTypeDriver: Int = 7

const val IpmiOsSelRecordTypeBugcheckRecovery: Int = 8

const val IpmiOsSelRecordTypeBugcheckData: Int = 9

const val IpmiOsSelRecordTypeMax: Int = 10

private fun abiIPerPropertyBrowsing2_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerPropertyBrowsing2_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerPropertyBrowsing2_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPerPropertyBrowsing2_6(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IPerPropertyBrowsing2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDisplayString(dispid: Int, pBstr: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing2_3(ptr, dispid, pBstr))
    fun GetDisplayString(dispid: Int, pBstr: CValuesRef<*>?): Int = memScoped { GetDisplayString(dispid, pBstr?.getPointer(this)) }
    fun MapPropertyToPage(dispid: Int, pClsidPropPage: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing2_4(ptr, dispid, pClsidPropPage))
    fun MapPropertyToPage(dispid: Int, pClsidPropPage: CValuesRef<*>?): Int = memScoped { MapPropertyToPage(dispid, pClsidPropPage?.getPointer(this)) }
    fun GetPredefinedStrings(dispid: Int, pCaStrings: CPointer<*>?, pCaCookies: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing2_5(ptr, dispid, pCaStrings, pCaCookies))
    fun GetPredefinedStrings(dispid: Int, pCaStrings: CValuesRef<*>?, pCaCookies: CValuesRef<*>?): Int = memScoped { GetPredefinedStrings(dispid, pCaStrings?.getPointer(this), pCaCookies?.getPointer(this)) }
    fun SetPredefinedValue(dispid: Int, dwCookie: UInt): Int = checkHresult(abiIPerPropertyBrowsing2_6(ptr, dispid, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c54u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)
    }
}

interface IPerPropertyBrowsing2Impl {
    fun GetDisplayString(dispid: Int, pBstr: COpaquePointer?): Int
    fun MapPropertyToPage(dispid: Int, pClsidPropPage: COpaquePointer?): Int
    fun GetPredefinedStrings(dispid: Int, pCaStrings: COpaquePointer?, pCaCookies: COpaquePointer?): Int
    fun SetPredefinedValue(dispid: Int, dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51973c54u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51973c54u, 0xcb0cu, 0x11d0u, 0xb5c900a0244a0e7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsing2Impl).GetDisplayString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsing2Impl).MapPropertyToPage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsing2Impl).GetPredefinedStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IPerPropertyBrowsing2Impl).SetPredefinedValue(a0, a1) } },
            ))
        }
    }
}

class KDHELP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var Thread: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThCallbackStack: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NextCallback: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FramePointer: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var KiCallUserMode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var KeUserCallbackDispatcher: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SystemRangeStart: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ThCallbackBStore: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var KiUserExceptionDispatcher: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var StackBase: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var StackLimit: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(44L)
}

class KDHELP64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Thread: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ThCallbackStack: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ThCallbackBStore: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NextCallback: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FramePointer: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var KiCallUserMode: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var KeUserCallbackDispatcher: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var SystemRangeStart: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var KiUserExceptionDispatcher: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var StackBase: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var StackLimit: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var BuildVersion: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var RetpolineStubFunctionTableSize: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var RetpolineStubFunctionTable: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var RetpolineStubOffset: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var RetpolineStubSize: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    val Reserved0: CPointer<ULongVar> get() = arrayMemberAt(96L)
}

class KNONVOLATILE_CONTEXT_POINTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(128, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(128, 8)

            var Xmm0: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var Xmm1: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Xmm2: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var Xmm3: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var Xmm4: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
            var Xmm5: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
            var Xmm6: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(48L).value
                set(value) {
                    memberAt<COpaquePointerVar>(48L).value = value
                }
            var Xmm7: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(56L).value
                set(value) {
                    memberAt<COpaquePointerVar>(56L).value = value
                }
            var Xmm8: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(64L).value
                set(value) {
                    memberAt<COpaquePointerVar>(64L).value = value
                }
            var Xmm9: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(72L).value
                set(value) {
                    memberAt<COpaquePointerVar>(72L).value = value
                }
            var Xmm10: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(80L).value
                set(value) {
                    memberAt<COpaquePointerVar>(80L).value = value
                }
            var Xmm11: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(88L).value
                set(value) {
                    memberAt<COpaquePointerVar>(88L).value = value
                }
            var Xmm12: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(96L).value
                set(value) {
                    memberAt<COpaquePointerVar>(96L).value = value
                }
            var Xmm13: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(104L).value
                set(value) {
                    memberAt<COpaquePointerVar>(104L).value = value
                }
            var Xmm14: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(112L).value
                set(value) {
                    memberAt<COpaquePointerVar>(112L).value = value
                }
            var Xmm15: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(120L).value
                set(value) {
                    memberAt<COpaquePointerVar>(120L).value = value
                }
        }

        val FloatingContext: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(128, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(128, 8)

            var Rax: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var Rcx: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Rdx: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var Rbx: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var Rsp: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
            var Rbp: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
            var Rsi: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(48L).value
                set(value) {
                    memberAt<COpaquePointerVar>(48L).value = value
                }
            var Rdi: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(56L).value
                set(value) {
                    memberAt<COpaquePointerVar>(56L).value = value
                }
            var R8: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(64L).value
                set(value) {
                    memberAt<COpaquePointerVar>(64L).value = value
                }
            var R9: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(72L).value
                set(value) {
                    memberAt<COpaquePointerVar>(72L).value = value
                }
            var R10: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(80L).value
                set(value) {
                    memberAt<COpaquePointerVar>(80L).value = value
                }
            var R11: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(88L).value
                set(value) {
                    memberAt<COpaquePointerVar>(88L).value = value
                }
            var R12: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(96L).value
                set(value) {
                    memberAt<COpaquePointerVar>(96L).value = value
                }
            var R13: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(104L).value
                set(value) {
                    memberAt<COpaquePointerVar>(104L).value = value
                }
            var R14: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(112L).value
                set(value) {
                    memberAt<COpaquePointerVar>(112L).value = value
                }
            var R15: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(120L).value
                set(value) {
                    memberAt<COpaquePointerVar>(120L).value = value
                }
        }

        val IntegerContext: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(128L)
}

class LDT_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _HighWord_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Bytes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var BaseMid: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Flags1: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var Flags2: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var BaseHi: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        class _Bits_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Bytes: _Bytes_e__Struct get() = memberAt(0L)
        val Bits: _Bits_e__Struct get() = memberAt(0L)
    }

    var LimitLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var BaseLow: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val HighWord: _HighWord_e__Union get() = memberAt(4L)
}

class LOADED_IMAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var ModuleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MappedAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FileHeader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var LastRvaSection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var NumberOfSections: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Sections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Characteristics: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fSystemImage: UByte
        get() = memberAt<UByteVar>(60L).value
        set(value) {
            memberAt<UByteVar>(60L).value = value
        }
    var fDOSImage: UByte
        get() = memberAt<UByteVar>(61L).value
        set(value) {
            memberAt<UByteVar>(61L).value = value
        }
    var fReadOnly: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var Version: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    val Links: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(64L)
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class LOAD_DLL_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpBaseOfDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwDebugInfoFileOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var nDebugInfoSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fUnicode: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
}

class M128A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Low: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var High: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MEMORY_DEFECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Flags: MEMORY_DEFECT_FLAGS get() = memberAt(2L)
    val DimmInfo: DIMM_INFO get() = memberAt(4L)
    var ErrType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class MEMORY_DEFECT_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class MINIDUMP_CALLBACK_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var CallbackRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CallbackParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MINIDUMP_CALLBACK_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1296, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1280, 4)

        var Status: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val Thread: MINIDUMP_THREAD_CALLBACK get() = memberAt(0L)
        val ThreadEx: MINIDUMP_THREAD_EX_CALLBACK get() = memberAt(0L)
        val Module: MINIDUMP_MODULE_CALLBACK get() = memberAt(0L)
        val IncludeThread: MINIDUMP_INCLUDE_THREAD_CALLBACK get() = memberAt(0L)
        val IncludeModule: MINIDUMP_INCLUDE_MODULE_CALLBACK get() = memberAt(0L)
        val Io: MINIDUMP_IO_CALLBACK get() = memberAt(0L)
        val ReadMemoryFailure: MINIDUMP_READ_MEMORY_FAILURE_CALLBACK get() = memberAt(0L)
        var SecondaryFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VmQuery: MINIDUMP_VM_QUERY_CALLBACK get() = memberAt(0L)
        val VmPreRead: MINIDUMP_VM_PRE_READ_CALLBACK get() = memberAt(0L)
        val VmPostRead: MINIDUMP_VM_POST_READ_CALLBACK get() = memberAt(0L)
        val CompressedMemoryStreamFinish: MINIDUMP_COMPRESSED_MEMORY_STREAM_FINISH_CALLBACK get() = memberAt(0L)
    }

    var ProcessId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var CallbackType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class MINIDUMP_CALLBACK_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(56, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var MemoryBase: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var MemorySize: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var CheckCancel: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Cancel: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _Anonymous3_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(52, 4)

            val VmRegion: MINIDUMP_MEMORY_INFO get() = memberAt(0L)
            var Continue: Int
                get() = memberAt<IntVar>(48L).value
                set(value) {
                    memberAt<IntVar>(48L).value = value
                }
        }

        class _Anonymous4_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(52, 4)

            var VmQueryStatus: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val VmQueryResult: MINIDUMP_MEMORY_INFO get() = memberAt(4L)
        }

        class _Anonymous5_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var VmReadStatus: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var VmReadBytesCompleted: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var ModuleWriteFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ThreadWriteFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var SecondaryFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        var Handle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Anonymous3: _Anonymous3_e__Struct get() = memberAt(0L)
        val Anonymous4: _Anonymous4_e__Struct get() = memberAt(0L)
        val Anonymous5: _Anonymous5_e__Struct get() = memberAt(0L)
        val CompressedMemoryStreamStart: MINIDUMP_COMPRESSED_MEMORY_STREAM_START_CALLBACK get() = memberAt(0L)
        var Status: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias MINIDUMP_CALLBACK_TYPE = Int

const val ModuleCallback: Int = 0

const val ThreadCallback: Int = 1

const val ThreadExCallback: Int = 2

const val IncludeThreadCallback: Int = 3

const val IncludeModuleCallback: Int = 4

const val MemoryCallback: Int = 5

const val CancelCallback: Int = 6

const val WriteKernelMinidumpCallback: Int = 7

const val KernelMinidumpStatusCallback: Int = 8

const val RemoveMemoryCallback: Int = 9

const val IncludeVmRegionCallback: Int = 10

const val IoStartCallback: Int = 11

const val IoWriteAllCallback: Int = 12

const val IoFinishCallback: Int = 13

const val ReadMemoryFailureCallback: Int = 14

const val SecondaryFlagsCallback: Int = 15

const val IsProcessSnapshotCallback: Int = 16

const val VmStartCallback: Int = 17

const val VmQueryCallback: Int = 18

const val VmPreReadCallback: Int = 19

const val VmPostReadCallback: Int = 20

const val CompressedMemoryStreamStartCallback: Int = 21

const val CompressedMemoryStreamFinishCallback: Int = 22

class MINIDUMP_COMPRESSED_MEMORY_STREAM_FINISH_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var CompressedStreamSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StreamCompressionRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MINIDUMP_COMPRESSED_MEMORY_STREAM_START_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var MaxParallelism: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxTransferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumaNodeInfoArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumaNodeInfoArraySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MINIDUMP_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var StreamType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Location: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(4L)
}

class MINIDUMP_EXCEPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 4)

    var ExceptionCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExceptionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExceptionRecord: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ExceptionAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NumberParameters: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var __unusedAlignment: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val ExceptionInformation: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class MINIDUMP_EXCEPTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExceptionPointers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var ClientPointers: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class MINIDUMP_EXCEPTION_INFORMATION64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExceptionRecord: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
    var ContextRecord: ULong
        get() = memberAt<ULongVar>(12L).value
        set(value) {
            memberAt<ULongVar>(12L).value = value
        }
    var ClientPointers: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class MINIDUMP_EXCEPTION_STREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var __alignment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ExceptionRecord: MINIDUMP_EXCEPTION get() = memberAt(8L)
    val ThreadContext: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(160L)
}

class MINIDUMP_FUNCTION_TABLE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var MinimumAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MaximumAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BaseAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var EntryCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SizeOfAlignPad: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MINIDUMP_FUNCTION_TABLE_STREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfDescriptor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SizeOfNativeDescriptor: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SizeOfFunctionEntry: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfDescriptors: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SizeOfAlignPad: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MINIDUMP_HANDLE_DATA_STREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfDescriptor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfDescriptors: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MINIDUMP_HANDLE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Handle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TypeNameRva: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ObjectNameRva: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var GrantedAccess: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PointerCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MINIDUMP_HANDLE_DESCRIPTOR_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Handle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TypeNameRva: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ObjectNameRva: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var GrantedAccess: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PointerCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ObjectInfoRva: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MINIDUMP_HANDLE_OBJECT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NextInfoRva: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InfoType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias MINIDUMP_HANDLE_OBJECT_INFORMATION_TYPE = Int

const val MiniHandleObjectInformationNone: Int = 0

const val MiniThreadInformation1: Int = 1

const val MiniMutantInformation1: Int = 2

const val MiniMutantInformation2: Int = 3

const val MiniProcessInformation1: Int = 4

const val MiniProcessInformation2: Int = 5

const val MiniEventInformation1: Int = 6

const val MiniSectionInformation1: Int = 7

const val MiniSemaphoreInformation1: Int = 8

const val MiniHandleObjectInformationTypeMax: Int = 9

class MINIDUMP_HANDLE_OPERATION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfEntry: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MINIDUMP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var Reserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var TimeDateStamp: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfStreams: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StreamDirectoryRva: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    var Flags: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class MINIDUMP_INCLUDE_MODULE_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class MINIDUMP_INCLUDE_THREAD_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MINIDUMP_IO_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BufferBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MINIDUMP_LOCATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Rva: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MINIDUMP_LOCATION_DESCRIPTOR64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var DataSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rva: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MINIDUMP_MEMORY64_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var NumberOfMemoryRanges: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BaseRva: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val MemoryRanges: CPointer<MINIDUMP_MEMORY_DESCRIPTOR64> get() = arrayMemberAt(16L)
}

class MINIDUMP_MEMORY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var StartOfMemoryRange: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Memory: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(8L)
}

class MINIDUMP_MEMORY_DESCRIPTOR64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var StartOfMemoryRange: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var DataSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MINIDUMP_MEMORY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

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

class MINIDUMP_MEMORY_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfEntry: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfEntries: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MINIDUMP_MEMORY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var NumberOfMemoryRanges: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val MemoryRanges: CPointer<MINIDUMP_MEMORY_DESCRIPTOR> get() = arrayMemberAt(4L)
}

class MINIDUMP_MISC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessCreateTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessUserTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProcessKernelTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MINIDUMP_MISC_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessCreateTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessUserTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProcessKernelTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ProcessorMaxMhz: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProcessorCurrentMhz: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ProcessorMhzLimit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ProcessorMaxIdleState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProcessorCurrentIdleState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class MINIDUMP_MISC_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessCreateTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessUserTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProcessKernelTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ProcessorMaxMhz: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProcessorCurrentMhz: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ProcessorMhzLimit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ProcessorMaxIdleState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProcessorCurrentIdleState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ProcessIntegrityLevel: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ProcessExecuteFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProtectedProcess: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TimeZoneId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(60L)
}

class MINIDUMP_MISC_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(832, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessCreateTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessUserTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProcessKernelTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ProcessorMaxMhz: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProcessorCurrentMhz: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ProcessorMhzLimit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ProcessorMaxIdleState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProcessorCurrentIdleState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ProcessIntegrityLevel: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ProcessExecuteFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProtectedProcess: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TimeZoneId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(60L)
    val BuildString: CPointer<UShortVar> get() = arrayMemberAt(232L)
    val DbgBldStr: CPointer<UShortVar> get() = arrayMemberAt(752L)
}

class MINIDUMP_MISC_INFO_5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1364, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessCreateTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessUserTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProcessKernelTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ProcessorMaxMhz: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProcessorCurrentMhz: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ProcessorMhzLimit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ProcessorMaxIdleState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProcessorCurrentIdleState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ProcessIntegrityLevel: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ProcessExecuteFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProtectedProcess: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TimeZoneId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(60L)
    val BuildString: CPointer<UShortVar> get() = arrayMemberAt(232L)
    val DbgBldStr: CPointer<UShortVar> get() = arrayMemberAt(752L)
    val XStateData: XSTATE_CONFIG_FEATURE_MSC_INFO get() = memberAt(832L)
    var ProcessCookie: UInt
        get() = memberAt<UIntVar>(1360L).value
        set(value) {
            memberAt<UIntVar>(1360L).value = value
        }
}

typealias MINIDUMP_MISC_INFO_FLAGS = UInt

const val MINIDUMP_MISC1_PROCESS_ID: UInt = 0x1u

const val MINIDUMP_MISC1_PROCESS_TIMES: UInt = 0x2u

class MINIDUMP_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ModuleNameRva: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val VersionInfo: windows.win32.storage.filesystem.VS_FIXEDFILEINFO get() = memberAt(24L)
    val CvRecord: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(76L)
    val MiscRecord: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(84L)
    var Reserved0: ULong
        get() = memberAt<ULongVar>(92L).value
        set(value) {
            memberAt<ULongVar>(92L).value = value
        }
    var Reserved1: ULong
        get() = memberAt<ULongVar>(100L).value
        set(value) {
            memberAt<ULongVar>(100L).value = value
        }
}

class MINIDUMP_MODULE_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    var FullPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val VersionInfo: windows.win32.storage.filesystem.VS_FIXEDFILEINFO get() = memberAt(28L)
    var CvRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var SizeOfCvRecord: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var MiscRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(92L).value
        set(value) {
            memberAt<COpaquePointerVar>(92L).value = value
        }
    var SizeOfMiscRecord: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
}

class MINIDUMP_MODULE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 4)

    var NumberOfModules: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Modules: CPointer<MINIDUMP_MODULE> get() = arrayMemberAt(4L)
}

class MINIDUMP_PROCESS_VM_COUNTERS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var Revision: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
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

class MINIDUMP_PROCESS_VM_COUNTERS_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 4)

    var Revision: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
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
    var PeakVirtualSize: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var VirtualSize: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var PrivateUsage: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var PrivateWorkingSetSize: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var SharedCommitUsage: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var JobSharedCommitUsage: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var JobPrivateCommitUsage: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var JobPeakPrivateCommitUsage: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var JobPrivateCommitLimit: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var JobTotalCommitLimit: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
}

class MINIDUMP_READ_MEMORY_FAILURE_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Bytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FailureStatus: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias MINIDUMP_SECONDARY_FLAGS = Int

const val MiniSecondaryWithoutPowerInfo: Int = 1

const val MiniSecondaryValidFlags: Int = 1

typealias MINIDUMP_STREAM_TYPE = Int

const val UnusedStream: Int = 0

const val ReservedStream0: Int = 1

const val ReservedStream1: Int = 2

const val ThreadListStream: Int = 3

const val ModuleListStream: Int = 4

const val MemoryListStream: Int = 5

const val ExceptionStream: Int = 6

const val SystemInfoStream: Int = 7

const val ThreadExListStream: Int = 8

const val Memory64ListStream: Int = 9

const val CommentStreamA: Int = 10

const val CommentStreamW: Int = 11

const val HandleDataStream: Int = 12

const val FunctionTableStream: Int = 13

const val UnloadedModuleListStream: Int = 14

const val MiscInfoStream: Int = 15

const val MemoryInfoListStream: Int = 16

const val ThreadInfoListStream: Int = 17

const val HandleOperationListStream: Int = 18

const val TokenStream: Int = 19

const val JavaScriptDataStream: Int = 20

const val SystemMemoryInfoStream: Int = 21

const val ProcessVmCountersStream: Int = 22

const val IptTraceStream: Int = 23

const val ThreadNamesStream: Int = 24

const val CompressedMemoryStream: Int = 25

const val CompressedMemoryStreamSQL: Int = 28672

const val ceStreamNull: Int = 32768

const val ceStreamSystemInfo: Int = 32769

const val ceStreamException: Int = 32770

const val ceStreamModuleList: Int = 32771

const val ceStreamProcessList: Int = 32772

const val ceStreamThreadList: Int = 32773

const val ceStreamThreadContextList: Int = 32774

const val ceStreamThreadCallStackList: Int = 32775

const val ceStreamMemoryVirtualList: Int = 32776

const val ceStreamMemoryPhysicalList: Int = 32777

const val ceStreamBucketParameters: Int = 32778

const val ceStreamProcessModuleMap: Int = 32779

const val ceStreamDiagnosisList: Int = 32780

const val LastReservedStream: Int = 65535

class MINIDUMP_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Buffer: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class MINIDUMP_SYSTEM_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var TimerResolution: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfPhysicalPages: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var LowestPhysicalPageNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HighestPhysicalPageNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AllocationGranularity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinimumUserModeAddress: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var MaximumUserModeAddress: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ActiveProcessorsAffinityMask: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var NumberOfProcessors: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class MINIDUMP_SYSTEM_BASIC_PERFORMANCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var AvailablePages: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var CommittedPages: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CommitLimit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var PeakCommitment: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class MINIDUMP_SYSTEM_FILECACHE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var CurrentSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PeakSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MinimumWorkingSet: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    var MaximumWorkingSet: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var CurrentSizeIncludingTransitionInPages: ULong
        get() = memberAt<ULongVar>(36L).value
        set(value) {
            memberAt<ULongVar>(36L).value = value
        }
    var PeakSizeIncludingTransitionInPages: ULong
        get() = memberAt<ULongVar>(44L).value
        set(value) {
            memberAt<ULongVar>(44L).value = value
        }
    var TransitionRePurposeCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class MINIDUMP_SYSTEM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var NumberOfProcessors: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var ProductType: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        var Reserved0: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var SuiteMask: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var Reserved2: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var Reserved1: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var ProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ProcessorLevel: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ProcessorRevision: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(6L)
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BuildNumber: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PlatformId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CSDVersionRva: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(28L)
    val Cpu: CPU_INFORMATION get() = memberAt(32L)
}

class MINIDUMP_SYSTEM_MEMORY_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(492, 4)

    var Revision: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val BasicInfo: MINIDUMP_SYSTEM_BASIC_INFORMATION get() = memberAt(4L)
    val FileCacheInfo: MINIDUMP_SYSTEM_FILECACHE_INFORMATION get() = memberAt(56L)
    val BasicPerfInfo: MINIDUMP_SYSTEM_BASIC_PERFORMANCE_INFORMATION get() = memberAt(116L)
    val PerfInfo: MINIDUMP_SYSTEM_PERFORMANCE_INFORMATION get() = memberAt(148L)
}

class MINIDUMP_SYSTEM_MEMORY_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var Revision: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val BasicInfo: MINIDUMP_SYSTEM_BASIC_INFORMATION get() = memberAt(4L)
    val FileCacheInfo: MINIDUMP_SYSTEM_FILECACHE_INFORMATION get() = memberAt(56L)
    val BasicPerfInfo: MINIDUMP_SYSTEM_BASIC_PERFORMANCE_INFORMATION get() = memberAt(116L)
    val PerfInfo: MINIDUMP_SYSTEM_PERFORMANCE_INFORMATION_2 get() = memberAt(148L)
}

class MINIDUMP_SYSTEM_PERFORMANCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 4)

    var IdleProcessTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IoReadTransferCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var IoWriteTransferCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IoOtherTransferCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var IoReadOperationCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IoWriteOperationCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var IoOtherOperationCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AvailablePages: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var CommittedPages: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CommitLimit: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PeakCommitment: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CopyOnWriteCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TransitionCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var CacheTransitionCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DemandZeroCount: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PageReadCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var PageReadIoCount: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var CacheReadCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var CacheIoCount: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var DirtyPagesWriteCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var DirtyWriteIoCount: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var MappedPagesWriteCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var MappedWriteIoCount: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var PagedPoolPages: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var NonPagedPoolPages: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PagedPoolAllocs: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var PagedPoolFrees: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var NonPagedPoolAllocs: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var NonPagedPoolFrees: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var FreeSystemPtes: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ResidentSystemCodePage: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var TotalSystemDriverPages: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var TotalSystemCodePages: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var NonPagedPoolLookasideHits: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var PagedPoolLookasideHits: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var AvailablePagedPoolPages: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var ResidentSystemCachePage: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var ResidentPagedPoolPage: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var ResidentSystemDriverPage: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var CcFastReadNoWait: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var CcFastReadWait: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var CcFastReadResourceMiss: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var CcFastReadNotPossible: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var CcFastMdlReadNoWait: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var CcFastMdlReadWait: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var CcFastMdlReadResourceMiss: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var CcFastMdlReadNotPossible: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var CcMapDataNoWait: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var CcMapDataWait: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var CcMapDataNoWaitMiss: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var CcMapDataWaitMiss: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var CcPinMappedDataCount: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var CcPinReadNoWait: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
    var CcPinReadWait: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    var CcPinReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(236L).value
        set(value) {
            memberAt<UIntVar>(236L).value = value
        }
    var CcPinReadWaitMiss: UInt
        get() = memberAt<UIntVar>(240L).value
        set(value) {
            memberAt<UIntVar>(240L).value = value
        }
    var CcCopyReadNoWait: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var CcCopyReadWait: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    var CcCopyReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(252L).value
        set(value) {
            memberAt<UIntVar>(252L).value = value
        }
    var CcCopyReadWaitMiss: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var CcMdlReadNoWait: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var CcMdlReadWait: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var CcMdlReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var CcMdlReadWaitMiss: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var CcReadAheadIos: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var CcLazyWriteIos: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var CcLazyWritePages: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var CcDataFlushes: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    var CcDataPages: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    var ContextSwitches: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
    var FirstLevelTbFills: UInt
        get() = memberAt<UIntVar>(300L).value
        set(value) {
            memberAt<UIntVar>(300L).value = value
        }
    var SecondLevelTbFills: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
    var SystemCalls: UInt
        get() = memberAt<UIntVar>(308L).value
        set(value) {
            memberAt<UIntVar>(308L).value = value
        }
    var CcTotalDirtyPages: ULong
        get() = memberAt<ULongVar>(312L).value
        set(value) {
            memberAt<ULongVar>(312L).value = value
        }
    var CcDirtyPageThreshold: ULong
        get() = memberAt<ULongVar>(320L).value
        set(value) {
            memberAt<ULongVar>(320L).value = value
        }
    var ResidentAvailablePages: Long
        get() = memberAt<LongVar>(328L).value
        set(value) {
            memberAt<LongVar>(328L).value = value
        }
    var SharedCommittedPages: ULong
        get() = memberAt<ULongVar>(336L).value
        set(value) {
            memberAt<ULongVar>(336L).value = value
        }
}

class MINIDUMP_SYSTEM_PERFORMANCE_INFORMATION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(376, 4)

    var IdleProcessTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IoReadTransferCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var IoWriteTransferCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IoOtherTransferCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var IoReadOperationCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IoWriteOperationCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var IoOtherOperationCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AvailablePages: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var CommittedPages: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CommitLimit: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PeakCommitment: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var PageFaultCount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var CopyOnWriteCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TransitionCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var CacheTransitionCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DemandZeroCount: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PageReadCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var PageReadIoCount: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var CacheReadCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var CacheIoCount: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var DirtyPagesWriteCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var DirtyWriteIoCount: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var MappedPagesWriteCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var MappedWriteIoCount: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var PagedPoolPages: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var NonPagedPoolPages: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PagedPoolAllocs: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var PagedPoolFrees: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var NonPagedPoolAllocs: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var NonPagedPoolFrees: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var FreeSystemPtes: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ResidentSystemCodePage: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var TotalSystemDriverPages: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var TotalSystemCodePages: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var NonPagedPoolLookasideHits: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var PagedPoolLookasideHits: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var AvailablePagedPoolPages: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var ResidentSystemCachePage: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var ResidentPagedPoolPage: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var ResidentSystemDriverPage: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var CcFastReadNoWait: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var CcFastReadWait: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var CcFastReadResourceMiss: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var CcFastReadNotPossible: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var CcFastMdlReadNoWait: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var CcFastMdlReadWait: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var CcFastMdlReadResourceMiss: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var CcFastMdlReadNotPossible: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var CcMapDataNoWait: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var CcMapDataWait: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var CcMapDataNoWaitMiss: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var CcMapDataWaitMiss: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var CcPinMappedDataCount: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var CcPinReadNoWait: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
    var CcPinReadWait: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    var CcPinReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(236L).value
        set(value) {
            memberAt<UIntVar>(236L).value = value
        }
    var CcPinReadWaitMiss: UInt
        get() = memberAt<UIntVar>(240L).value
        set(value) {
            memberAt<UIntVar>(240L).value = value
        }
    var CcCopyReadNoWait: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var CcCopyReadWait: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    var CcCopyReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(252L).value
        set(value) {
            memberAt<UIntVar>(252L).value = value
        }
    var CcCopyReadWaitMiss: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var CcMdlReadNoWait: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var CcMdlReadWait: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var CcMdlReadNoWaitMiss: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var CcMdlReadWaitMiss: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var CcReadAheadIos: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var CcLazyWriteIos: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var CcLazyWritePages: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var CcDataFlushes: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    var CcDataPages: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    var ContextSwitches: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
    var FirstLevelTbFills: UInt
        get() = memberAt<UIntVar>(300L).value
        set(value) {
            memberAt<UIntVar>(300L).value = value
        }
    var SecondLevelTbFills: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
    var SystemCalls: UInt
        get() = memberAt<UIntVar>(308L).value
        set(value) {
            memberAt<UIntVar>(308L).value = value
        }
    var CcTotalDirtyPages: ULong
        get() = memberAt<ULongVar>(312L).value
        set(value) {
            memberAt<ULongVar>(312L).value = value
        }
    var CcDirtyPageThreshold: ULong
        get() = memberAt<ULongVar>(320L).value
        set(value) {
            memberAt<ULongVar>(320L).value = value
        }
    var ResidentAvailablePages: Long
        get() = memberAt<LongVar>(328L).value
        set(value) {
            memberAt<LongVar>(328L).value = value
        }
    var SharedCommittedPages: ULong
        get() = memberAt<ULongVar>(336L).value
        set(value) {
            memberAt<ULongVar>(336L).value = value
        }
    var MdlPagesAllocated: ULong
        get() = memberAt<ULongVar>(344L).value
        set(value) {
            memberAt<ULongVar>(344L).value = value
        }
    var PfnDatabaseCommittedPages: ULong
        get() = memberAt<ULongVar>(352L).value
        set(value) {
            memberAt<ULongVar>(352L).value = value
        }
    var SystemPageTableCommittedPages: ULong
        get() = memberAt<ULongVar>(360L).value
        set(value) {
            memberAt<ULongVar>(360L).value = value
        }
    var ContiguousPagesAllocated: ULong
        get() = memberAt<ULongVar>(368L).value
        set(value) {
            memberAt<ULongVar>(368L).value = value
        }
}

class MINIDUMP_THREAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SuspendCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PriorityClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Teb: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Stack: MINIDUMP_MEMORY_DESCRIPTOR get() = memberAt(24L)
    val ThreadContext: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(40L)
}

class MINIDUMP_THREAD_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1264, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThreadHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    val Context: CONTEXT get() = memberAt(12L)
    var SizeOfContext: UInt
        get() = memberAt<UIntVar>(1244L).value
        set(value) {
            memberAt<UIntVar>(1244L).value = value
        }
    var StackBase: ULong
        get() = memberAt<ULongVar>(1248L).value
        set(value) {
            memberAt<ULongVar>(1248L).value = value
        }
    var StackEnd: ULong
        get() = memberAt<ULongVar>(1256L).value
        set(value) {
            memberAt<ULongVar>(1256L).value = value
        }
}

class MINIDUMP_THREAD_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SuspendCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PriorityClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Teb: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Stack: MINIDUMP_MEMORY_DESCRIPTOR get() = memberAt(24L)
    val ThreadContext: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(40L)
    val BackingStore: MINIDUMP_MEMORY_DESCRIPTOR get() = memberAt(48L)
}

class MINIDUMP_THREAD_EX_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1280, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThreadHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    val Context: CONTEXT get() = memberAt(12L)
    var SizeOfContext: UInt
        get() = memberAt<UIntVar>(1244L).value
        set(value) {
            memberAt<UIntVar>(1244L).value = value
        }
    var StackBase: ULong
        get() = memberAt<ULongVar>(1248L).value
        set(value) {
            memberAt<ULongVar>(1248L).value = value
        }
    var StackEnd: ULong
        get() = memberAt<ULongVar>(1256L).value
        set(value) {
            memberAt<ULongVar>(1256L).value = value
        }
    var BackingStoreBase: ULong
        get() = memberAt<ULongVar>(1264L).value
        set(value) {
            memberAt<ULongVar>(1264L).value = value
        }
    var BackingStoreEnd: ULong
        get() = memberAt<ULongVar>(1272L).value
        set(value) {
            memberAt<ULongVar>(1272L).value = value
        }
}

class MINIDUMP_THREAD_EX_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var NumberOfThreads: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Threads: CPointer<MINIDUMP_THREAD_EX> get() = arrayMemberAt(4L)
}

class MINIDUMP_THREAD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DumpFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DumpError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ExitStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CreateTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ExitTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var KernelTime: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var UserTime: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var StartAddress: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Affinity: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

typealias MINIDUMP_THREAD_INFO_DUMP_FLAGS = UInt

const val MINIDUMP_THREAD_INFO_ERROR_THREAD: UInt = 0x1u

const val MINIDUMP_THREAD_INFO_EXITED_THREAD: UInt = 0x4u

const val MINIDUMP_THREAD_INFO_INVALID_CONTEXT: UInt = 0x10u

const val MINIDUMP_THREAD_INFO_INVALID_INFO: UInt = 0x8u

const val MINIDUMP_THREAD_INFO_INVALID_TEB: UInt = 0x20u

const val MINIDUMP_THREAD_INFO_WRITING_THREAD: UInt = 0x2u

class MINIDUMP_THREAD_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfEntry: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MINIDUMP_THREAD_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var NumberOfThreads: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Threads: CPointer<MINIDUMP_THREAD> get() = arrayMemberAt(4L)
}

class MINIDUMP_THREAD_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ThreadId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RvaOfThreadName: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
}

class MINIDUMP_THREAD_NAME_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NumberOfThreadNames: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ThreadNames: CPointer<MINIDUMP_THREAD_NAME> get() = arrayMemberAt(4L)
}

class MINIDUMP_TOKEN_INFO_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var TokenSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TokenId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TokenHandle: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MINIDUMP_TOKEN_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var TokenListSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TokenListEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ListHeaderSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ElementHeaderSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias MINIDUMP_TYPE = Int

const val MiniDumpNormal: Int = 0

const val MiniDumpWithDataSegs: Int = 1

const val MiniDumpWithFullMemory: Int = 2

const val MiniDumpWithHandleData: Int = 4

const val MiniDumpFilterMemory: Int = 8

const val MiniDumpScanMemory: Int = 16

const val MiniDumpWithUnloadedModules: Int = 32

const val MiniDumpWithIndirectlyReferencedMemory: Int = 64

const val MiniDumpFilterModulePaths: Int = 128

const val MiniDumpWithProcessThreadData: Int = 256

const val MiniDumpWithPrivateReadWriteMemory: Int = 512

const val MiniDumpWithoutOptionalData: Int = 1024

const val MiniDumpWithFullMemoryInfo: Int = 2048

const val MiniDumpWithThreadInfo: Int = 4096

const val MiniDumpWithCodeSegs: Int = 8192

const val MiniDumpWithoutAuxiliaryState: Int = 16384

const val MiniDumpWithFullAuxiliaryState: Int = 32768

const val MiniDumpWithPrivateWriteCopyMemory: Int = 65536

const val MiniDumpIgnoreInaccessibleMemory: Int = 131072

const val MiniDumpWithTokenInformation: Int = 262144

const val MiniDumpWithModuleHeaders: Int = 524288

const val MiniDumpFilterTriage: Int = 1048576

const val MiniDumpWithAvxXStateContext: Int = 2097152

const val MiniDumpWithIptTrace: Int = 4194304

const val MiniDumpScanInaccessiblePartialPages: Int = 8388608

const val MiniDumpFilterWriteCombinedMemory: Int = 16777216

const val MiniDumpWithMemoryCompressed: Int = 67108864

const val MiniDumpValidTypeFlags: Int = 100663295

const val MiniDumpNoIgnoreInaccessibleMemory: Int = 33554432

const val MiniDumpValidTypeFlagsEx: Int = 134217727

class MINIDUMP_UNLOADED_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var BaseOfImage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ModuleNameRva: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MINIDUMP_UNLOADED_MODULE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var SizeOfHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfEntry: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MINIDUMP_USER_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Memory: MINIDUMP_LOCATION_DESCRIPTOR get() = memberAt(4L)
}

class MINIDUMP_USER_STREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MINIDUMP_USER_STREAM_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var UserStreamCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UserStreamArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class MINIDUMP_VM_POST_READ_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Completed: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class MINIDUMP_VM_PRE_READ_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MINIDUMP_VM_QUERY_CALLBACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Offset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class MODLOAD_CVMISC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var oCV: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCV: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var oMisc: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cMisc: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dtImage: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cImage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MODLOAD_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ssize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ssig: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias MODLOAD_DATA_TYPE = UInt

const val DBHHEADER_DEBUGDIRS: UInt = 0x1u

const val DBHHEADER_CVMISC: UInt = 0x2u

class MODLOAD_PDBGUID_PDBAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val PdbGuid: GUID get() = memberAt(0L)
    var PdbAge: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MODULE_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var dataLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var leaf: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias MODULE_WRITE_FLAGS = Int

const val ModuleWriteModule: Int = 1

const val ModuleWriteDataSeg: Int = 2

const val ModuleWriteMiscRecord: Int = 4

const val ModuleWriteCvRecord: Int = 8

const val ModuleReferencedByMemory: Int = 16

const val ModuleWriteTlsData: Int = 32

const val ModuleWriteCodeSegs: Int = 64

typealias OBJECT_ATTRIB_FLAGS = Int

const val OBJECT_ATTRIB_NO_ATTRIB: Int = 0

const val OBJECT_ATTRIB_NO_NAME: Int = 1

const val OBJECT_ATTRIB_NO_TYPE: Int = 2

const val OBJECT_ATTRIB_NO_VALUE: Int = 4

const val OBJECT_ATTRIB_VALUE_IS_INVALID: Int = 8

const val OBJECT_ATTRIB_VALUE_IS_OBJECT: Int = 16

const val OBJECT_ATTRIB_VALUE_IS_ENUM: Int = 32

const val OBJECT_ATTRIB_VALUE_IS_CUSTOM: Int = 64

const val OBJECT_ATTRIB_OBJECT_IS_EXPANDABLE: Int = 112

const val OBJECT_ATTRIB_VALUE_HAS_CODE: Int = 128

const val OBJECT_ATTRIB_TYPE_IS_OBJECT: Int = 256

const val OBJECT_ATTRIB_TYPE_HAS_CODE: Int = 512

const val OBJECT_ATTRIB_TYPE_IS_EXPANDABLE: Int = 256

const val OBJECT_ATTRIB_SLOT_IS_CATEGORY: Int = 1024

const val OBJECT_ATTRIB_VALUE_READONLY: Int = 2048

const val OBJECT_ATTRIB_ACCESS_PUBLIC: Int = 4096

const val OBJECT_ATTRIB_ACCESS_PRIVATE: Int = 8192

const val OBJECT_ATTRIB_ACCESS_PROTECTED: Int = 16384

const val OBJECT_ATTRIB_ACCESS_FINAL: Int = 32768

const val OBJECT_ATTRIB_STORAGE_GLOBAL: Int = 65536

const val OBJECT_ATTRIB_STORAGE_STATIC: Int = 131072

const val OBJECT_ATTRIB_STORAGE_FIELD: Int = 262144

const val OBJECT_ATTRIB_STORAGE_VIRTUAL: Int = 524288

const val OBJECT_ATTRIB_TYPE_IS_CONSTANT: Int = 1048576

const val OBJECT_ATTRIB_TYPE_IS_SYNCHRONIZED: Int = 2097152

const val OBJECT_ATTRIB_TYPE_IS_VOLATILE: Int = 4194304

const val OBJECT_ATTRIB_HAS_EXTENDED_ATTRIBS: Int = 8388608

const val OBJECT_ATTRIB_IS_CLASS: Int = 16777216

const val OBJECT_ATTRIB_IS_FUNCTION: Int = 33554432

const val OBJECT_ATTRIB_IS_VARIABLE: Int = 67108864

const val OBJECT_ATTRIB_IS_PROPERTY: Int = 134217728

const val OBJECT_ATTRIB_IS_MACRO: Int = 268435456

const val OBJECT_ATTRIB_IS_TYPE: Int = 536870912

const val OBJECT_ATTRIB_IS_INHERITED: Int = 1073741824

const val OBJECT_ATTRIB_IS_INTERFACE: Int = -2147483648

class OMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var rva: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rvaTo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias OPEN_THREAD_WAIT_CHAIN_SESSION_FLAGS = UInt

const val WCT_ASYNC_OPEN_FLAG: UInt = 0x1u

class OUTPUT_DEBUG_STRING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpDebugStringData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fUnicode: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var nDebugStringLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

typealias PAGE_OFFLINE_ERROR_TYPES = Int

const val BitErrorDdr4: Int = 0

const val RowErrorDdr4: Int = 1

const val BitErrorDdr5: Int = 2

const val RowErrorDdr5: Int = 3

class PAGE_OFFLINE_VALID_BITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class PHYSICAL_MEMORY_DESCRIPTOR32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NumberOfRuns: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfPages: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Run: CPointer<PHYSICAL_MEMORY_RUN32> get() = arrayMemberAt(8L)
}

class PHYSICAL_MEMORY_DESCRIPTOR64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var NumberOfRuns: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfPages: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Run: CPointer<PHYSICAL_MEMORY_RUN64> get() = arrayMemberAt(16L)
}

class PHYSICAL_MEMORY_RUN32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var BasePage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PHYSICAL_MEMORY_RUN64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BasePage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PageCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias PROP_INFO_FLAGS = Int

const val PROP_INFO_NAME: Int = 1

const val PROP_INFO_TYPE: Int = 2

const val PROP_INFO_VALUE: Int = 4

const val PROP_INFO_FULLNAME: Int = 32

const val PROP_INFO_ATTRIBUTES: Int = 8

const val PROP_INFO_DEBUGPROP: Int = 16

const val PROP_INFO_AUTOEXPAND: Int = 134217728

class RIP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias RIP_INFO_TYPE = UInt

const val SLE_ERROR: UInt = 0x1u

const val SLE_MINORERROR: UInt = 0x2u

const val SLE_WARNING: UInt = 0x3u

typealias RTL_VIRTUAL_UNWIND_HANDLER_TYPE = UInt

const val UNW_FLAG_NHANDLER: UInt = 0x0u

const val UNW_FLAG_EHANDLER: UInt = 0x1u

const val UNW_FLAG_UHANDLER: UInt = 0x2u

const val UNW_FLAG_CHAININFO: UInt = 0x4u

class SOURCEFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ModBase: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SOURCEFILEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ModBase: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SRCCODEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ModBase: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Obj: CPointer<ByteVar> get() = arrayMemberAt(24L)
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(285L)
    var LineNumber: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(552L).value
        set(value) {
            memberAt<ULongVar>(552L).value = value
        }
}

class SRCCODEINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ModBase: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Obj: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(546L)
    var LineNumber: UInt
        get() = memberAt<UIntVar>(1068L).value
        set(value) {
            memberAt<UIntVar>(1068L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(1072L).value
        set(value) {
            memberAt<ULongVar>(1072L).value = value
        }
}

class STACKFRAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    val AddrPC: ADDRESS get() = memberAt(0L)
    val AddrReturn: ADDRESS get() = memberAt(12L)
    val AddrFrame: ADDRESS get() = memberAt(24L)
    val AddrStack: ADDRESS get() = memberAt(36L)
    var FuncTableEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Params: CPointer<UIntVar> get() = arrayMemberAt(56L)
    var Far: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var Virtual: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(80L)
    val KdHelp: KDHELP get() = memberAt(92L)
    val AddrBStore: ADDRESS get() = memberAt(156L)
}

class STACKFRAME64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 8)

    val AddrPC: ADDRESS64 get() = memberAt(0L)
    val AddrReturn: ADDRESS64 get() = memberAt(16L)
    val AddrFrame: ADDRESS64 get() = memberAt(32L)
    val AddrStack: ADDRESS64 get() = memberAt(48L)
    val AddrBStore: ADDRESS64 get() = memberAt(64L)
    var FuncTableEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val Params: CPointer<ULongVar> get() = arrayMemberAt(88L)
    var Far: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var Virtual: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(128L)
    val KdHelp: KDHELP64 get() = memberAt(152L)
}

class STACKFRAME_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    val AddrPC: ADDRESS64 get() = memberAt(0L)
    val AddrReturn: ADDRESS64 get() = memberAt(16L)
    val AddrFrame: ADDRESS64 get() = memberAt(32L)
    val AddrStack: ADDRESS64 get() = memberAt(48L)
    val AddrBStore: ADDRESS64 get() = memberAt(64L)
    var FuncTableEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val Params: CPointer<ULongVar> get() = arrayMemberAt(88L)
    var Far: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var Virtual: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(128L)
    val KdHelp: KDHELP64 get() = memberAt(152L)
    var StackFrameSize: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var InlineFrameContext: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
}

class SYMBOL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TypeIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(8L)
    var Index: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ModBase: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Register: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Scope: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Tag: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var NameLen: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var MaxNameLen: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val Name: CPointer<ByteVar> get() = arrayMemberAt(84L)
}

class SYMBOL_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TypeIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(8L)
    var Index: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ModBase: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Address: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Register: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Scope: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Tag: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var NameLen: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var MaxNameLen: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val Name: CPointer<UShortVar> get() = arrayMemberAt(84L)
}

typealias SYMBOL_INFO_FLAGS = UInt

const val SYMFLAG_CLR_TOKEN: UInt = 0x40000u

const val SYMFLAG_CONSTANT: UInt = 0x100u

const val SYMFLAG_EXPORT: UInt = 0x200u

const val SYMFLAG_FORWARDER: UInt = 0x400u

const val SYMFLAG_FRAMEREL: UInt = 0x20u

const val SYMFLAG_FUNCTION: UInt = 0x800u

const val SYMFLAG_ILREL: UInt = 0x10000u

const val SYMFLAG_LOCAL: UInt = 0x80u

const val SYMFLAG_METADATA: UInt = 0x20000u

const val SYMFLAG_PARAMETER: UInt = 0x40u

const val SYMFLAG_REGISTER: UInt = 0x8u

const val SYMFLAG_REGREL: UInt = 0x10u

const val SYMFLAG_SLOT: UInt = 0x8000u

const val SYMFLAG_THUNK: UInt = 0x2000u

const val SYMFLAG_TLSREL: UInt = 0x4000u

const val SYMFLAG_VALUEPRESENT: UInt = 0x1u

const val SYMFLAG_VIRTUAL: UInt = 0x1000u

class SYMBOL_INFO_PACKAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2096, 8)

    val si: SYMBOL_INFO get() = memberAt(0L)
    val name: CPointer<ByteVar> get() = arrayMemberAt(88L)
}

class SYMBOL_INFO_PACKAGEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    val si: SYMBOL_INFOW get() = memberAt(0L)
    val name: CPointer<UShortVar> get() = arrayMemberAt(88L)
}

class SYMSRV_EXTENDED_OUTPUT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var sizeOfStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val filePtrMsg: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class SYMSRV_INDEX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(828, 4)

    var sizeofstruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val file: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var stripped: Int
        get() = memberAt<IntVar>(268L).value
        set(value) {
            memberAt<IntVar>(268L).value = value
        }
    var timestamp: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    val dbgfile: CPointer<ByteVar> get() = arrayMemberAt(280L)
    val pdbfile: CPointer<ByteVar> get() = arrayMemberAt(541L)
    val guid: GUID get() = memberAt(804L)
    var sig: UInt
        get() = memberAt<UIntVar>(820L).value
        set(value) {
            memberAt<UIntVar>(820L).value = value
        }
    var age: UInt
        get() = memberAt<UIntVar>(824L).value
        set(value) {
            memberAt<UIntVar>(824L).value = value
        }
}

class SYMSRV_INDEX_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1608, 4)

    var sizeofstruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val file: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var stripped: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
    var timestamp: UInt
        get() = memberAt<UIntVar>(532L).value
        set(value) {
            memberAt<UIntVar>(532L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
    val dbgfile: CPointer<UShortVar> get() = arrayMemberAt(540L)
    val pdbfile: CPointer<UShortVar> get() = arrayMemberAt(1062L)
    val guid: GUID get() = memberAt(1584L)
    var sig: UInt
        get() = memberAt<UIntVar>(1600L).value
        set(value) {
            memberAt<UIntVar>(1600L).value = value
        }
    var age: UInt
        get() = memberAt<UIntVar>(1604L).value
        set(value) {
            memberAt<UIntVar>(1604L).value = value
        }
}

typealias SYM_FIND_ID_OPTION = UInt

const val SSRVOPT_DWORD: UInt = 0x2u

const val SSRVOPT_DWORDPTR: UInt = 0x4u

const val SSRVOPT_GUIDPTR: UInt = 0x8u

typealias SYM_LOAD_FLAGS = UInt

const val SLMFLAG_NONE: UInt = 0x0u

const val SLMFLAG_VIRTUAL: UInt = 0x1u

const val SLMFLAG_ALT_INDEX: UInt = 0x2u

const val SLMFLAG_NO_SYMBOLS: UInt = 0x4u

typealias SYM_SRV_STORE_FILE_FLAGS = UInt

const val SYMSTOREOPT_COMPRESS: UInt = 0x1u

const val SYMSTOREOPT_OVERWRITE: UInt = 0x2u

const val SYMSTOREOPT_PASS_IF_EXISTS: UInt = 0x40u

const val SYMSTOREOPT_POINTER: UInt = 0x8u

const val SYMSTOREOPT_RETURNINDEX: UInt = 0x4u

typealias SYM_TYPE = Int

const val SymNone: Int = 0

const val SymCoff: Int = 1

const val SymCv: Int = 2

const val SymPdb: Int = 3

const val SymExport: Int = 4

const val SymDeferred: Int = 5

const val SymSym: Int = 6

const val SymDia: Int = 7

const val SymVirtual: Int = 8

const val NumSymTypes: Int = 9

typealias THREAD_ERROR_MODE = UInt

const val SEM_ALL_ERRORS: UInt = 0x0u

const val SEM_FAILCRITICALERRORS: UInt = 0x1u

const val SEM_NOGPFAULTERRORBOX: UInt = 0x2u

const val SEM_NOOPENFILEERRORBOX: UInt = 0x8000u

const val SEM_NOALIGNMENTFAULTEXCEPT: UInt = 0x4u

typealias THREAD_WRITE_FLAGS = Int

const val ThreadWriteThread: Int = 1

const val ThreadWriteStack: Int = 2

const val ThreadWriteContext: Int = 4

const val ThreadWriteBackingStore: Int = 8

const val ThreadWriteInstructionWindow: Int = 16

const val ThreadWriteThreadData: Int = 32

const val ThreadWriteThreadInfo: Int = 64

class TI_FINDCHILDREN_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Start: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ChildId: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class TI_GET_DISCRIMINATEDUNION_TAG_RANGES_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Start: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Range: CPointer<DISCRIMINATEDUNION_TAG_VALUE> get() = arrayMemberAt(8L)
}

class UNLOAD_DLL_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpBaseOfDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class UNWIND_HISTORY_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LocalHint: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var GlobalHint: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Search: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Once: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var LowAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var HighAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Entry: CPointer<UNWIND_HISTORY_TABLE_ENTRY> get() = arrayMemberAt(24L)
}

class UNWIND_HISTORY_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ImageBase: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var FunctionEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias VER_PLATFORM = UInt

const val VER_PLATFORM_WIN32s: UInt = 0x0u

const val VER_PLATFORM_WIN32_WINDOWS: UInt = 0x1u

const val VER_PLATFORM_WIN32_NT: UInt = 0x2u

class WAITCHAIN_NODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(272, 8)

        class _LockObject_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(272, 8)

            val ObjectName: CPointer<UShortVar> get() = arrayMemberAt(0L)
            var Timeout: Long
                get() = memberAt<LongVar>(256L).value
                set(value) {
                    memberAt<LongVar>(256L).value = value
                }
            var Alertable: Int
                get() = memberAt<IntVar>(264L).value
                set(value) {
                    memberAt<IntVar>(264L).value = value
                }
        }

        class _ThreadObject_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var ProcessId: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var ThreadId: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var WaitTime: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var ContextSwitches: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val LockObject: _LockObject_e__Struct get() = memberAt(0L)
        val ThreadObject: _ThreadObject_e__Struct get() = memberAt(0L)
    }

    var ObjectType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ObjectStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias WAIT_CHAIN_THREAD_OPTIONS = UInt

const val WCT_OUT_OF_PROC_COM_FLAG: UInt = 0x2u

const val WCT_OUT_OF_PROC_CS_FLAG: UInt = 0x4u

const val WCT_OUT_OF_PROC_FLAG: UInt = 0x1u

typealias WCT_OBJECT_STATUS = Int

const val WctStatusNoAccess: Int = 1

const val WctStatusRunning: Int = 2

const val WctStatusBlocked: Int = 3

const val WctStatusPidOnly: Int = 4

const val WctStatusPidOnlyRpcss: Int = 5

const val WctStatusOwned: Int = 6

const val WctStatusNotOwned: Int = 7

const val WctStatusAbandoned: Int = 8

const val WctStatusUnknown: Int = 9

const val WctStatusError: Int = 10

const val WctStatusMax: Int = 11

typealias WCT_OBJECT_TYPE = Int

const val WctCriticalSectionType: Int = 1

const val WctSendMessageType: Int = 2

const val WctMutexType: Int = 3

const val WctAlpcType: Int = 4

const val WctComType: Int = 5

const val WctThreadWaitType: Int = 6

const val WctProcessWaitType: Int = 7

const val WctThreadType: Int = 8

const val WctComActivationType: Int = 9

const val WctUnknownType: Int = 10

const val WctSocketIoType: Int = 11

const val WctSmbIoType: Int = 12

const val WctMaxType: Int = 13

class WHEA_AER_BRIDGE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var BusNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Slot: WHEA_PCI_SLOT_NUMBER get() = memberAt(8L)
    var DeviceControl: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Flags: AER_BRIDGE_DESCRIPTOR_FLAGS get() = memberAt(14L)
    var UncorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var UncorrectableErrorSeverity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AdvancedCapsAndControl: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SecondaryUncorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SecondaryUncorrectableErrorSev: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var SecondaryCapsAndControl: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class WHEA_AER_ENDPOINT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var BusNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Slot: WHEA_PCI_SLOT_NUMBER get() = memberAt(8L)
    var DeviceControl: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Flags: AER_ENDPOINT_DESCRIPTOR_FLAGS get() = memberAt(14L)
    var UncorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var UncorrectableErrorSeverity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AdvancedCapsAndControl: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WHEA_AER_ROOTPORT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var BusNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Slot: WHEA_PCI_SLOT_NUMBER get() = memberAt(8L)
    var DeviceControl: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Flags: AER_ROOTPORT_DESCRIPTOR_FLAGS get() = memberAt(14L)
    var UncorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var UncorrectableErrorSeverity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CorrectableErrorMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AdvancedCapsAndControl: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var RootErrorCommand: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WHEA_DEVICE_DRIVER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val SourceGuid: GUID get() = memberAt(4L)
    var LogTag: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var PacketLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PacketCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PacketBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Config: WHEA_ERROR_SOURCE_CONFIGURATION_DD get() = memberAt(40L)
    val CreatorId: GUID get() = memberAt(64L)
    val PartitionId: GUID get() = memberAt(80L)
    var MaxSectionDataLength: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var MaxSectionsPerRecord: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var PacketStateBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var OpenHandles: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
}

class WHEA_DRIVER_BUFFER_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var DataSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SectionTypeGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SectionFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WHEA_ERROR_SOURCE_CONFIGURATION_DD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Uninitialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Correct: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WHEA_ERROR_SOURCE_CONFIGURATION_DEVICE_DRIVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SourceGuid: GUID get() = memberAt(4L)
    var LogTag: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(22L)
    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var Uninitialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
    var MaxSectionDataLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var MaxSectionsPerReport: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val CreatorId: GUID get() = memberAt(52L)
    val PartitionId: GUID get() = memberAt(68L)
}

class WHEA_ERROR_SOURCE_CONFIGURATION_DEVICE_DRIVER_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SourceGuid: GUID get() = memberAt(4L)
    var LogTag: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(22L)
    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var Uninitialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
}

class WHEA_ERROR_SOURCE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(972, 1)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(932, 1)

        val XpfMceDescriptor: WHEA_XPF_MCE_DESCRIPTOR get() = memberAt(0L)
        val XpfCmcDescriptor: WHEA_XPF_CMC_DESCRIPTOR get() = memberAt(0L)
        val XpfNmiDescriptor: WHEA_XPF_NMI_DESCRIPTOR get() = memberAt(0L)
        val IpfMcaDescriptor: WHEA_IPF_MCA_DESCRIPTOR get() = memberAt(0L)
        val IpfCmcDescriptor: WHEA_IPF_CMC_DESCRIPTOR get() = memberAt(0L)
        val IpfCpeDescriptor: WHEA_IPF_CPE_DESCRIPTOR get() = memberAt(0L)
        val AerRootportDescriptor: WHEA_AER_ROOTPORT_DESCRIPTOR get() = memberAt(0L)
        val AerEndpointDescriptor: WHEA_AER_ENDPOINT_DESCRIPTOR get() = memberAt(0L)
        val AerBridgeDescriptor: WHEA_AER_BRIDGE_DESCRIPTOR get() = memberAt(0L)
        val GenErrDescriptor: WHEA_GENERIC_ERROR_DESCRIPTOR get() = memberAt(0L)
        val GenErrDescriptorV2: WHEA_GENERIC_ERROR_DESCRIPTOR_V2 get() = memberAt(0L)
        val DeviceDriverDescriptor: WHEA_DEVICE_DRIVER_DESCRIPTOR get() = memberAt(0L)
    }

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var MaxRawDataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumRecordsToPreallocate: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxSectionsPerRecord: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ErrorSourceId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PlatformErrorSourceId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Info: _Info_e__Union get() = memberAt(40L)
}

class WHEA_ERROR_SOURCE_DESCRIPTOR_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1868, 1)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1828, 1)

        val XpfMceDescriptorV2: WHEA_XPF_MCE_DESCRIPTOR_V2 get() = memberAt(0L)
        val XpfCmcDescriptorV2: WHEA_XPF_CMC_DESCRIPTOR_V2 get() = memberAt(0L)
        val XpfNmiDescriptor: WHEA_XPF_NMI_DESCRIPTOR get() = memberAt(0L)
        val IpfMcaDescriptor: WHEA_IPF_MCA_DESCRIPTOR get() = memberAt(0L)
        val IpfCmcDescriptor: WHEA_IPF_CMC_DESCRIPTOR get() = memberAt(0L)
        val IpfCpeDescriptor: WHEA_IPF_CPE_DESCRIPTOR get() = memberAt(0L)
        val AerRootportDescriptor: WHEA_AER_ROOTPORT_DESCRIPTOR get() = memberAt(0L)
        val AerEndpointDescriptor: WHEA_AER_ENDPOINT_DESCRIPTOR get() = memberAt(0L)
        val AerBridgeDescriptor: WHEA_AER_BRIDGE_DESCRIPTOR get() = memberAt(0L)
        val GenErrDescriptor: WHEA_GENERIC_ERROR_DESCRIPTOR get() = memberAt(0L)
        val GenErrDescriptorV2: WHEA_GENERIC_ERROR_DESCRIPTOR_V2 get() = memberAt(0L)
        val DeviceDriverDescriptor: WHEA_DEVICE_DRIVER_DESCRIPTOR get() = memberAt(0L)
    }

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var MaxRawDataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumRecordsToPreallocate: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxSectionsPerRecord: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ErrorSourceId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PlatformErrorSourceId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Info: _Info_e__Union get() = memberAt(40L)
}

typealias WHEA_ERROR_SOURCE_STATE = Int

const val WheaErrSrcStateStopped: Int = 1

const val WheaErrSrcStateStarted: Int = 2

const val WheaErrSrcStateRemoved: Int = 3

const val WheaErrSrcStateRemovePending: Int = 4

typealias WHEA_ERROR_SOURCE_TYPE = Int

const val WheaErrSrcTypeMCE: Int = 0

const val WheaErrSrcTypeCMC: Int = 1

const val WheaErrSrcTypeCPE: Int = 2

const val WheaErrSrcTypeNMI: Int = 3

const val WheaErrSrcTypePCIe: Int = 4

const val WheaErrSrcTypeGeneric: Int = 5

const val WheaErrSrcTypeINIT: Int = 6

const val WheaErrSrcTypeBOOT: Int = 7

const val WheaErrSrcTypeSCIGeneric: Int = 8

const val WheaErrSrcTypeIPFMCA: Int = 9

const val WheaErrSrcTypeIPFCMC: Int = 10

const val WheaErrSrcTypeIPFCPE: Int = 11

const val WheaErrSrcTypeGenericV2: Int = 12

const val WheaErrSrcTypeSCIGenericV2: Int = 13

const val WheaErrSrcTypeBMC: Int = 14

const val WheaErrSrcTypePMEM: Int = 15

const val WheaErrSrcTypeDeviceDriver: Int = 16

const val WheaErrSrcTypeSea: Int = 17

const val WheaErrSrcTypeSei: Int = 18

const val WheaErrSrcTypeMax: Int = 19

class WHEA_GENERIC_ERROR_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ErrStatusBlockLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RelatedErrorSourceId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrStatusAddressSpaceID: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ErrStatusAddressBitWidth: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var ErrStatusAddressBitOffset: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var ErrStatusAddressAccessSize: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var ErrStatusAddress: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Notify: WHEA_NOTIFICATION_DESCRIPTOR get() = memberAt(24L)
}

class WHEA_GENERIC_ERROR_DESCRIPTOR_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ErrStatusBlockLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RelatedErrorSourceId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrStatusAddressSpaceID: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ErrStatusAddressBitWidth: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var ErrStatusAddressBitOffset: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var ErrStatusAddressAccessSize: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var ErrStatusAddress: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Notify: WHEA_NOTIFICATION_DESCRIPTOR get() = memberAt(24L)
    var ReadAckAddressSpaceID: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var ReadAckAddressBitWidth: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var ReadAckAddressBitOffset: UByte
        get() = memberAt<UByteVar>(54L).value
        set(value) {
            memberAt<UByteVar>(54L).value = value
        }
    var ReadAckAddressAccessSize: UByte
        get() = memberAt<UByteVar>(55L).value
        set(value) {
            memberAt<UByteVar>(55L).value = value
        }
    var ReadAckAddress: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var ReadAckPreserveMask: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ReadAckWriteMask: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
}

class WHEA_IPF_CMC_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class WHEA_IPF_CPE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class WHEA_IPF_MCA_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class WHEA_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        class _Polled_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Interrupt_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _LocalInterrupt_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Sci_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Nmi_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Sea_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Sei_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Gsiv_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var PollInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Vector: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var SwitchToPollingThreshold: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SwitchToPollingWindow: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ErrorThreshold: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var ErrorThresholdWindow: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        val Polled: _Polled_e__Struct get() = memberAt(0L)
        val Interrupt: _Interrupt_e__Struct get() = memberAt(0L)
        val LocalInterrupt: _LocalInterrupt_e__Struct get() = memberAt(0L)
        val Sci: _Sci_e__Struct get() = memberAt(0L)
        val Nmi: _Nmi_e__Struct get() = memberAt(0L)
        val Sea: _Sea_e__Struct get() = memberAt(0L)
        val Sei: _Sei_e__Struct get() = memberAt(0L)
        val Gsiv: _Gsiv_e__Struct get() = memberAt(0L)
    }

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: WHEA_NOTIFICATION_FLAGS get() = memberAt(2L)
    val u: _u_e__Union get() = memberAt(4L)
}

class WHEA_NOTIFICATION_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUSHORT: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class WHEA_PCI_SLOT_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _bits_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val bits: _bits_e__Struct get() = memberAt(0L)
        var AsULONG: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val u: _u_e__Union get() = memberAt(0L)
}

class WHEA_XPF_CMC_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(932, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var NumberOfBanks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Notify: WHEA_NOTIFICATION_DESCRIPTOR get() = memberAt(8L)
    val Banks: CPointer<WHEA_XPF_MC_BANK_DESCRIPTOR> get() = arrayMemberAt(36L)
}

class WHEA_XPF_CMC_DESCRIPTOR_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1828, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var NumberOfBanks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Notify: WHEA_NOTIFICATION_DESCRIPTOR get() = memberAt(8L)
    val Banks: CPointer<WHEA_XPF_MC_BANK_DESCRIPTOR> get() = arrayMemberAt(36L)
}

class WHEA_XPF_MCE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(920, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var NumberOfBanks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Flags: XPF_MCE_FLAGS get() = memberAt(4L)
    var MCG_Capability: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MCG_GlobalControl: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Banks: CPointer<WHEA_XPF_MC_BANK_DESCRIPTOR> get() = arrayMemberAt(24L)
}

class WHEA_XPF_MCE_DESCRIPTOR_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1816, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var NumberOfBanks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Flags: XPF_MCE_FLAGS get() = memberAt(4L)
    var MCG_Capability: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MCG_GlobalControl: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Banks: CPointer<WHEA_XPF_MC_BANK_DESCRIPTOR> get() = arrayMemberAt(24L)
}

class WHEA_XPF_MC_BANK_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var BankNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ClearOnInitialization: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var StatusDataFormat: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Flags: XPF_MC_BANK_FLAGS get() = memberAt(3L)
    var ControlMsr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StatusMsr: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AddressMsr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MiscMsr: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ControlData: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
}

class WHEA_XPF_NMI_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Enabled: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class WOW64_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(716, 4)

    var ContextFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Dr0: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Dr1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Dr2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Dr3: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Dr6: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Dr7: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val FloatSave: WOW64_FLOATING_SAVE_AREA get() = memberAt(28L)
    var SegGs: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var SegFs: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var SegEs: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var SegDs: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var Edi: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var Esi: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var Ebx: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var Edx: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var Ecx: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var Eax: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var Ebp: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var Eip: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var SegCs: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var EFlags: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var Esp: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var SegSs: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    val ExtendedRegisters: CPointer<UByteVar> get() = arrayMemberAt(204L)
}

typealias WOW64_CONTEXT_FLAGS = UInt

const val WOW64_CONTEXT_X86: UInt = 0x10000u

const val WOW64_CONTEXT_CONTROL: UInt = 0x10001u

const val WOW64_CONTEXT_INTEGER: UInt = 0x10002u

const val WOW64_CONTEXT_SEGMENTS: UInt = 0x10004u

const val WOW64_CONTEXT_FLOATING_POINT: UInt = 0x10008u

const val WOW64_CONTEXT_DEBUG_REGISTERS: UInt = 0x10010u

const val WOW64_CONTEXT_EXTENDED_REGISTERS: UInt = 0x10020u

const val WOW64_CONTEXT_FULL: UInt = 0x10007u

const val WOW64_CONTEXT_ALL: UInt = 0x1003fu

const val WOW64_CONTEXT_XSTATE: UInt = 0x10040u

const val WOW64_CONTEXT_EXCEPTION_ACTIVE: UInt = 0x8000000u

const val WOW64_CONTEXT_SERVICE_ACTIVE: UInt = 0x10000000u

const val WOW64_CONTEXT_EXCEPTION_REQUEST: UInt = 0x40000000u

const val WOW64_CONTEXT_EXCEPTION_REPORTING: UInt = 0x80000000u

class WOW64_DESCRIPTOR_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Selector: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Descriptor: WOW64_LDT_ENTRY get() = memberAt(4L)
}

class WOW64_FLOATING_SAVE_AREA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 4)

    var ControlWord: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StatusWord: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TagWord: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrorOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ErrorSelector: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DataSelector: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val RegisterArea: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var Cr0NpxState: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
}

class WOW64_LDT_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _HighWord_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Bytes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var BaseMid: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Flags1: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var Flags2: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var BaseHi: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        class _Bits_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Bytes: _Bytes_e__Struct get() = memberAt(0L)
        val Bits: _Bits_e__Struct get() = memberAt(0L)
    }

    var LimitLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var BaseLow: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val HighWord: _HighWord_e__Union get() = memberAt(4L)
}

class XPF_MCE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsULONG: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class XPF_MC_BANK_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUCHAR: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class XSAVE_AREA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(576, 8)

    val LegacyState: XSAVE_FORMAT get() = memberAt(0L)
    val Header: XSAVE_AREA_HEADER get() = memberAt(512L)
}

class XSAVE_AREA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Mask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var CompactionMask: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Reserved2: CPointer<ULongVar> get() = arrayMemberAt(16L)
}

class XSAVE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 8)

    var ControlWord: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var StatusWord: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TagWord: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var ErrorOpcode: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ErrorOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrorSelector: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var DataOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataSelector: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var Reserved3: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var MxCsr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MxCsr_Mask: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val FloatRegisters: CPointer<M128A> get() = arrayMemberAt(32L)
    val XmmRegisters: CPointer<M128A> get() = arrayMemberAt(160L)
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(416L)
}

class XSTATE_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(856, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var ControlFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            val Amd64Spare1: CPointer<UIntVar> get() = arrayMemberAt(0L)
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 2)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(2, 2)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(2, 2)

                    var _bitfield: UShort
                        get() = memberAt<UShortVar>(0L).value
                        set(value) {
                            memberAt<UShortVar>(0L).value = value
                        }
                }

                var Arm64Flags: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            var MaxSveVectorLength: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var MaxSmeVectorLength: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var SmeZTRegisterCount: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(6L)
            var SupportedSmeVectorLengths: UByte
                get() = memberAt<UByteVar>(8L).value
                set(value) {
                    memberAt<UByteVar>(8L).value = value
                }
            val Arm64Spare: CPointer<UByteVar> get() = arrayMemberAt(9L)
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var EnabledFeatures: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var EnabledVolatileFeatures: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(20L)
    val Features: CPointer<XSTATE_FEATURE> get() = arrayMemberAt(24L)
    var EnabledSupervisorFeatures: ULong
        get() = memberAt<ULongVar>(536L).value
        set(value) {
            memberAt<ULongVar>(536L).value = value
        }
    var AlignedFeatures: ULong
        get() = memberAt<ULongVar>(544L).value
        set(value) {
            memberAt<ULongVar>(544L).value = value
        }
    var AllFeatureSize: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    val AllFeatures: CPointer<UIntVar> get() = arrayMemberAt(556L)
    var EnabledUserVisibleSupervisorFeatures: ULong
        get() = memberAt<ULongVar>(816L).value
        set(value) {
            memberAt<ULongVar>(816L).value = value
        }
    var ExtendedFeatureDisableFeatures: ULong
        get() = memberAt<ULongVar>(824L).value
        set(value) {
            memberAt<ULongVar>(824L).value = value
        }
    var AllNonLargeFeatureSize: UInt
        get() = memberAt<UIntVar>(832L).value
        set(value) {
            memberAt<UIntVar>(832L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(836L)
    var Spare: ULong
        get() = memberAt<ULongVar>(848L).value
        set(value) {
            memberAt<ULongVar>(848L).value = value
        }
}

class XSTATE_CONFIG_FEATURE_MSC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var SizeOfInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ContextSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EnabledFeatures: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Features: CPointer<XSTATE_FEATURE> get() = arrayMemberAt(16L)
}

class XSTATE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Mask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(13L)
    var Area: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class XSTATE_FEATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Offset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

