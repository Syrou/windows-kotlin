@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.virtualdosmachines

import kotlinx.cinterop.*
import windows.runtime.*

const val VDMCONTEXT_i386: UInt = 0x10000u

const val VDMCONTEXT_i486: UInt = 0x10000u

const val VDM_KGDT_R3_CODE: UInt = 0x18u

const val VDM_MAXIMUM_SUPPORTED_EXTENSION: UInt = 0x200u

const val V86FLAGS_CARRY: UInt = 0x1u

const val V86FLAGS_PARITY: UInt = 0x4u

const val V86FLAGS_AUXCARRY: UInt = 0x10u

const val V86FLAGS_ZERO: UInt = 0x40u

const val V86FLAGS_SIGN: UInt = 0x80u

const val V86FLAGS_TRACE: UInt = 0x100u

const val V86FLAGS_INTERRUPT: UInt = 0x200u

const val V86FLAGS_DIRECTION: UInt = 0x400u

const val V86FLAGS_OVERFLOW: UInt = 0x800u

const val V86FLAGS_IOPL: UInt = 0x3000u

const val V86FLAGS_IOPL_BITS: UInt = 0x12u

const val V86FLAGS_RESUME: UInt = 0x10000u

const val V86FLAGS_V86: UInt = 0x20000u

const val V86FLAGS_ALIGNMENT: UInt = 0x40000u

const val STATUS_VDM_EVENT: Int = 1073741829

const val DBG_SEGLOAD: UInt = 0x0u

const val DBG_SEGMOVE: UInt = 0x1u

const val DBG_SEGFREE: UInt = 0x2u

const val DBG_MODLOAD: UInt = 0x3u

const val DBG_MODFREE: UInt = 0x4u

const val DBG_SINGLESTEP: UInt = 0x5u

const val DBG_BREAK: UInt = 0x6u

const val DBG_GPFAULT: UInt = 0x7u

const val DBG_DIVOVERFLOW: UInt = 0x8u

const val DBG_INSTRFAULT: UInt = 0x9u

const val DBG_TASKSTART: UInt = 0xau

const val DBG_TASKSTOP: UInt = 0xbu

const val DBG_DLLSTART: UInt = 0xcu

const val DBG_DLLSTOP: UInt = 0xdu

const val DBG_ATTACH: UInt = 0xeu

const val DBG_TOOLHELP: UInt = 0xfu

const val DBG_STACKFAULT: UInt = 0x10u

const val DBG_WOWINIT: UInt = 0x11u

const val DBG_TEMPBP: UInt = 0x12u

const val DBG_MODMOVE: UInt = 0x13u

const val DBG_INIT: UInt = 0x14u

const val DBG_GPFAULT2: UInt = 0x15u

const val VDMEVENT_NEEDS_INTERACTIVE: UInt = 0x8000u

const val VDMEVENT_VERBOSE: UInt = 0x4000u

const val VDMEVENT_PE: UInt = 0x2000u

const val VDMEVENT_ALLFLAGS: UInt = 0xe000u

const val VDMEVENT_V86: UInt = 0x1u

const val VDMEVENT_PM16: UInt = 0x2u

const val MAX_MODULE_NAME: UInt = 0x9u

const val MAX_PATH16: UInt = 0xffu

const val SN_CODE: UInt = 0x0u

const val SN_DATA: UInt = 0x1u

const val SN_V86: UInt = 0x2u

const val GLOBAL_ALL: UInt = 0x0u

const val GLOBAL_LRU: UInt = 0x1u

const val GLOBAL_FREE: UInt = 0x2u

const val GT_UNKNOWN: UInt = 0x0u

const val GT_DGROUP: UInt = 0x1u

const val GT_DATA: UInt = 0x2u

const val GT_CODE: UInt = 0x3u

const val GT_TASK: UInt = 0x4u

const val GT_RESOURCE: UInt = 0x5u

const val GT_MODULE: UInt = 0x6u

const val GT_FREE: UInt = 0x7u

const val GT_INTERNAL: UInt = 0x8u

const val GT_SENTINEL: UInt = 0x9u

const val GT_BURGERMASTER: UInt = 0xau

const val GD_USERDEFINED: UInt = 0x0u

const val GD_CURSORCOMPONENT: UInt = 0x1u

const val GD_BITMAP: UInt = 0x2u

const val GD_ICONCOMPONENT: UInt = 0x3u

const val GD_MENU: UInt = 0x4u

const val GD_DIALOG: UInt = 0x5u

const val GD_STRING: UInt = 0x6u

const val GD_FONTDIR: UInt = 0x7u

const val GD_FONT: UInt = 0x8u

const val GD_ACCELERATORS: UInt = 0x9u

const val GD_RCDATA: UInt = 0xau

const val GD_ERRTABLE: UInt = 0xbu

const val GD_CURSOR: UInt = 0xcu

const val GD_ICON: UInt = 0xeu

const val GD_NAMETABLE: UInt = 0xfu

const val GD_MAX_RESOURCE: UInt = 0xfu

const val WOW_SYSTEM: UInt = 0x1u

const val VDMDBG_BREAK_DOSTASK: UInt = 0x1u

const val VDMDBG_BREAK_WOWTASK: UInt = 0x2u

const val VDMDBG_BREAK_LOADDLL: UInt = 0x4u

const val VDMDBG_BREAK_EXCEPTIONS: UInt = 0x8u

const val VDMDBG_BREAK_DEBUGGER: UInt = 0x10u

const val VDMDBG_TRACE_HISTORY: UInt = 0x80u

const val VDMDBG_BREAK_DIVIDEBYZERO: UInt = 0x100u

const val VDMDBG_INITIAL_FLAGS: UInt = 0x100u

const val VDMDBG_MAX_SYMBOL_BUFFER: UInt = 0x100u

const val VDMADDR_V86: UInt = 0x2u

const val VDMADDR_PM16: UInt = 0x4u

const val VDMADDR_PM32: UInt = 0x10u

class GLOBALENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwBlockSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hBlock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var wcLock: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var wcPageLock: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var wHeapPresent: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var hOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wData: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var dwNext: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwNextAlt: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class IMAGE_NOTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(270, 2)

    val Module: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(10L)
    var hModule: UShort
        get() = memberAt<UShortVar>(266L).value
        set(value) {
            memberAt<UShortVar>(266L).value = value
        }
    var hTask: UShort
        get() = memberAt<UShortVar>(268L).value
        set(value) {
            memberAt<UShortVar>(268L).value = value
        }
}

class MODULEENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szModule: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wcUsage: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val szExePath: CPointer<ByteVar> get() = arrayMemberAt(26L)
    var wNext: UShort
        get() = memberAt<UShortVar>(282L).value
        set(value) {
            memberAt<UShortVar>(282L).value = value
        }
}

class SEGMENT_NOTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 4)

    var Selector1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Selector2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Segment: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Module: CPointer<ByteVar> get() = arrayMemberAt(6L)
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(16L)
    var Type: UShort
        get() = memberAt<UShortVar>(272L).value
        set(value) {
            memberAt<UShortVar>(272L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
}

class TEMP_BP_NOTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Seg: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bPM: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class VDMCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    val FloatSave: windows.win32.system.kernel.FLOATING_SAVE_AREA get() = memberAt(28L)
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

class VDMCONTEXT_WITHOUT_XSAVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(204, 4)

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
    val FloatSave: windows.win32.system.kernel.FLOATING_SAVE_AREA get() = memberAt(28L)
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
}

class VDMLDT_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class VDM_SEGINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    var Selector: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var SegNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val ModuleName: CPointer<ByteVar> get() = arrayMemberAt(10L)
    val FileName: CPointer<ByteVar> get() = arrayMemberAt(19L)
}

