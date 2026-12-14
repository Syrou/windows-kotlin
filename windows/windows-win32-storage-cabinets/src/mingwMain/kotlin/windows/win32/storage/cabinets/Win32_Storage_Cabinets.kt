@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.cabinets

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val INCLUDED_FCI: UInt = 0x1u

const val _A_NAME_IS_UTF: UInt = 0x80u

const val _A_EXEC: UInt = 0x40u

const val statusFile: UInt = 0x0u

const val statusFolder: UInt = 0x1u

const val statusCabinet: UInt = 0x2u

const val INCLUDED_TYPES_FCI_FDI: UInt = 0x1u

const val CB_MAX_DISK: Int = 2147483647

const val CB_MAX_FILENAME: UInt = 0x100u

const val CB_MAX_CABINET_NAME: UInt = 0x100u

const val CB_MAX_CAB_PATH: UInt = 0x100u

const val CB_MAX_DISK_NAME: UInt = 0x100u

const val tcompMASK_TYPE: UInt = 0xfu

const val tcompTYPE_NONE: UInt = 0x0u

const val tcompTYPE_MSZIP: UInt = 0x1u

const val tcompTYPE_QUANTUM: UInt = 0x2u

const val tcompTYPE_LZX: UInt = 0x3u

const val tcompBAD: UInt = 0xfu

const val tcompMASK_LZX_WINDOW: UInt = 0x1f00u

const val tcompLZX_WINDOW_LO: UInt = 0xf00u

const val tcompLZX_WINDOW_HI: UInt = 0x1500u

const val tcompSHIFT_LZX_WINDOW: UInt = 0x8u

const val tcompMASK_QUANTUM_LEVEL: UInt = 0xf0u

const val tcompQUANTUM_LEVEL_LO: UInt = 0x10u

const val tcompQUANTUM_LEVEL_HI: UInt = 0x70u

const val tcompSHIFT_QUANTUM_LEVEL: UInt = 0x4u

const val tcompMASK_QUANTUM_MEM: UInt = 0x1f00u

const val tcompQUANTUM_MEM_LO: UInt = 0xa00u

const val tcompQUANTUM_MEM_HI: UInt = 0x1500u

const val tcompSHIFT_QUANTUM_MEM: UInt = 0x8u

const val tcompMASK_RESERVED: UInt = 0xe000u

const val INCLUDED_FDI: UInt = 0x1u

fun FCICreate(perf: CPointer<*>?, pfnfcifp: CPointer<*>?, pfna: CPointer<*>?, pfnf: CPointer<*>?, pfnopen: CPointer<*>?, pfnread: CPointer<*>?, pfnwrite: CPointer<*>?, pfnclose: CPointer<*>?, pfnseek: CPointer<*>?, pfndelete: CPointer<*>?, pfnfcigtf: CPointer<*>?, pccab: CPointer<*>?, pv: CPointer<*>?): COpaquePointer? = proc(procs, 0, "Cabinet.dll", "FCICreate").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Long>>()!!(address(perf), address(pfnfcifp), address(pfna), address(pfnf), address(pfnopen), address(pfnread), address(pfnwrite), address(pfnclose), address(pfnseek), address(pfndelete), address(pfnfcigtf), address(pccab), address(pv)).toCPointer<COpaque>()

fun FCICreate(perf: CValuesRef<*>?, pfnfcifp: CValuesRef<*>?, pfna: CValuesRef<*>?, pfnf: CValuesRef<*>?, pfnopen: CValuesRef<*>?, pfnread: CValuesRef<*>?, pfnwrite: CValuesRef<*>?, pfnclose: CValuesRef<*>?, pfnseek: CValuesRef<*>?, pfndelete: CValuesRef<*>?, pfnfcigtf: CValuesRef<*>?, pccab: CValuesRef<*>?, pv: CValuesRef<*>?): COpaquePointer? = memScoped { FCICreate(perf?.getPointer(this), pfnfcifp?.getPointer(this), pfna?.getPointer(this), pfnf?.getPointer(this), pfnopen?.getPointer(this), pfnread?.getPointer(this), pfnwrite?.getPointer(this), pfnclose?.getPointer(this), pfnseek?.getPointer(this), pfndelete?.getPointer(this), pfnfcigtf?.getPointer(this), pccab?.getPointer(this), pv?.getPointer(this)) }

fun FCIAddFile(hfci: CPointer<*>?, pszSourceFile: CPointer<*>?, pszFileName: CPointer<*>?, fExecute: Int, pfnfcignc: CPointer<*>?, pfnfcis: CPointer<*>?, pfnfcigoi: CPointer<*>?, typeCompress: UShort): Int = proc(procs, 1, "Cabinet.dll", "FCIAddFile").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(hfci), address(pszSourceFile), address(pszFileName), fExecute, address(pfnfcignc), address(pfnfcis), address(pfnfcigoi), typeCompress.toInt())

fun FCIAddFile(hfci: CValuesRef<*>?, pszSourceFile: CValuesRef<*>?, pszFileName: CValuesRef<*>?, fExecute: Int, pfnfcignc: CValuesRef<*>?, pfnfcis: CValuesRef<*>?, pfnfcigoi: CValuesRef<*>?, typeCompress: UShort): Int = memScoped { FCIAddFile(hfci?.getPointer(this), pszSourceFile?.getPointer(this), pszFileName?.getPointer(this), fExecute, pfnfcignc?.getPointer(this), pfnfcis?.getPointer(this), pfnfcigoi?.getPointer(this), typeCompress) }

fun FCIFlushCabinet(hfci: CPointer<*>?, fGetNextCab: Int, pfnfcignc: CPointer<*>?, pfnfcis: CPointer<*>?): Int = proc(procs, 2, "Cabinet.dll", "FCIFlushCabinet").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hfci), fGetNextCab, address(pfnfcignc), address(pfnfcis))

fun FCIFlushCabinet(hfci: CValuesRef<*>?, fGetNextCab: Int, pfnfcignc: CValuesRef<*>?, pfnfcis: CValuesRef<*>?): Int = memScoped { FCIFlushCabinet(hfci?.getPointer(this), fGetNextCab, pfnfcignc?.getPointer(this), pfnfcis?.getPointer(this)) }

fun FCIFlushFolder(hfci: CPointer<*>?, pfnfcignc: CPointer<*>?, pfnfcis: CPointer<*>?): Int = proc(procs, 3, "Cabinet.dll", "FCIFlushFolder").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hfci), address(pfnfcignc), address(pfnfcis))

fun FCIFlushFolder(hfci: CValuesRef<*>?, pfnfcignc: CValuesRef<*>?, pfnfcis: CValuesRef<*>?): Int = memScoped { FCIFlushFolder(hfci?.getPointer(this), pfnfcignc?.getPointer(this), pfnfcis?.getPointer(this)) }

fun FCIDestroy(hfci: CPointer<*>?): Int = proc(procs, 4, "Cabinet.dll", "FCIDestroy").toCPointer<CFunction<(Long) -> Int>>()!!(address(hfci))

fun FCIDestroy(hfci: CValuesRef<*>?): Int = memScoped { FCIDestroy(hfci?.getPointer(this)) }

fun FDICreate(pfnalloc: CPointer<*>?, pfnfree: CPointer<*>?, pfnopen: CPointer<*>?, pfnread: CPointer<*>?, pfnwrite: CPointer<*>?, pfnclose: CPointer<*>?, pfnseek: CPointer<*>?, cpuType: Int, perf: CPointer<*>?): COpaquePointer? = proc(procs, 5, "Cabinet.dll", "FDICreate").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(pfnalloc), address(pfnfree), address(pfnopen), address(pfnread), address(pfnwrite), address(pfnclose), address(pfnseek), cpuType, address(perf)).toCPointer<COpaque>()

fun FDICreate(pfnalloc: CValuesRef<*>?, pfnfree: CValuesRef<*>?, pfnopen: CValuesRef<*>?, pfnread: CValuesRef<*>?, pfnwrite: CValuesRef<*>?, pfnclose: CValuesRef<*>?, pfnseek: CValuesRef<*>?, cpuType: Int, perf: CValuesRef<*>?): COpaquePointer? = memScoped { FDICreate(pfnalloc?.getPointer(this), pfnfree?.getPointer(this), pfnopen?.getPointer(this), pfnread?.getPointer(this), pfnwrite?.getPointer(this), pfnclose?.getPointer(this), pfnseek?.getPointer(this), cpuType, perf?.getPointer(this)) }

fun FDIIsCabinet(hfdi: CPointer<*>?, hf: Long, pfdici: CPointer<*>?): Int = proc(procs, 6, "Cabinet.dll", "FDIIsCabinet").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hfdi), hf, address(pfdici))

fun FDIIsCabinet(hfdi: CValuesRef<*>?, hf: Long, pfdici: CValuesRef<*>?): Int = memScoped { FDIIsCabinet(hfdi?.getPointer(this), hf, pfdici?.getPointer(this)) }

fun FDICopy(hfdi: CPointer<*>?, pszCabinet: CPointer<*>?, pszCabPath: CPointer<*>?, flags: Int, pfnfdin: CPointer<*>?, pfnfdid: CPointer<*>?, pvUser: CPointer<*>?): Int = proc(procs, 7, "Cabinet.dll", "FDICopy").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hfdi), address(pszCabinet), address(pszCabPath), flags, address(pfnfdin), address(pfnfdid), address(pvUser))

fun FDICopy(hfdi: CValuesRef<*>?, pszCabinet: CValuesRef<*>?, pszCabPath: CValuesRef<*>?, flags: Int, pfnfdin: CValuesRef<*>?, pfnfdid: CValuesRef<*>?, pvUser: CValuesRef<*>?): Int = memScoped { FDICopy(hfdi?.getPointer(this), pszCabinet?.getPointer(this), pszCabPath?.getPointer(this), flags, pfnfdin?.getPointer(this), pfnfdid?.getPointer(this), pvUser?.getPointer(this)) }

fun FDIDestroy(hfdi: CPointer<*>?): Int = proc(procs, 8, "Cabinet.dll", "FDIDestroy").toCPointer<CFunction<(Long) -> Int>>()!!(address(hfdi))

fun FDIDestroy(hfdi: CValuesRef<*>?): Int = memScoped { FDIDestroy(hfdi?.getPointer(this)) }

fun FDITruncateCabinet(hfdi: CPointer<*>?, pszCabinetName: CPointer<*>?, iFolderToDelete: UShort): Int = proc(procs, 9, "Cabinet.dll", "FDITruncateCabinet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hfdi), address(pszCabinetName), iFolderToDelete.toInt())

fun FDITruncateCabinet(hfdi: CValuesRef<*>?, pszCabinetName: CValuesRef<*>?, iFolderToDelete: UShort): Int = memScoped { FDITruncateCabinet(hfdi?.getPointer(this), pszCabinetName?.getPointer(this), iFolderToDelete) }

class CCAB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(804, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbFolderThresh: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbReserveCFHeader: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbReserveCFFolder: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbReserveCFData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iCab: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var iDisk: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fFailOnIncompressible: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var setID: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    val szDisk: CPointer<ByteVar> get() = arrayMemberAt(34L)
    val szCab: CPointer<ByteVar> get() = arrayMemberAt(290L)
    val szCabPath: CPointer<ByteVar> get() = arrayMemberAt(546L)
}

class ERF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var erfOper: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var erfType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fError: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias FCIERROR = Int

const val FCIERR_NONE: Int = 0

const val FCIERR_OPEN_SRC: Int = 1

const val FCIERR_READ_SRC: Int = 2

const val FCIERR_ALLOC_FAIL: Int = 3

const val FCIERR_TEMP_FILE: Int = 4

const val FCIERR_BAD_COMPR_TYPE: Int = 5

const val FCIERR_CAB_FILE: Int = 6

const val FCIERR_USER_ABORT: Int = 7

const val FCIERR_MCI_FAIL: Int = 8

const val FCIERR_CAB_FORMAT_LIMIT: Int = 9

class FDICABINETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbCabinet: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cFolders: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var cFiles: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var setID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var iCabinet: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var fReserve: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var hasprev: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var hasnext: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias FDICREATE_CPU_TYPE = Int

const val cpuUNKNOWN: Int = -1

const val cpu80286: Int = 0

const val cpu80386: Int = 1

class FDIDECRYPT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        class _cabinet_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var pHeaderReserve: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var cbHeaderReserve: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var setID: UShort
                get() = memberAt<UShortVar>(10L).value
                set(value) {
                    memberAt<UShortVar>(10L).value = value
                }
            var iCabinet: Int
                get() = memberAt<IntVar>(12L).value
                set(value) {
                    memberAt<IntVar>(12L).value = value
                }
        }

        class _folder_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var pFolderReserve: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var cbFolderReserve: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var iFolder: UShort
                get() = memberAt<UShortVar>(10L).value
                set(value) {
                    memberAt<UShortVar>(10L).value = value
                }
        }

        class _decrypt_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var pDataReserve: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var cbDataReserve: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var pbData: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var cbData: UShort
                get() = memberAt<UShortVar>(24L).value
                set(value) {
                    memberAt<UShortVar>(24L).value = value
                }
            var fSplit: Int
                get() = memberAt<IntVar>(28L).value
                set(value) {
                    memberAt<IntVar>(28L).value = value
                }
            var cbPartial: UShort
                get() = memberAt<UShortVar>(32L).value
                set(value) {
                    memberAt<UShortVar>(32L).value = value
                }
        }

        val cabinet: _cabinet_e__Struct get() = memberAt(0L)
        val folder: _folder_e__Struct get() = memberAt(0L)
        val decrypt: _decrypt_e__Struct get() = memberAt(0L)
    }

    var fdidt: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pvUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias FDIDECRYPTTYPE = Int

const val fdidtNEW_CABINET: Int = 0

const val fdidtNEW_FOLDER: Int = 1

const val fdidtDECRYPT: Int = 2

typealias FDIERROR = Int

const val FDIERROR_NONE: Int = 0

const val FDIERROR_CABINET_NOT_FOUND: Int = 1

const val FDIERROR_NOT_A_CABINET: Int = 2

const val FDIERROR_UNKNOWN_CABINET_VERSION: Int = 3

const val FDIERROR_CORRUPT_CABINET: Int = 4

const val FDIERROR_ALLOC_FAIL: Int = 5

const val FDIERROR_BAD_COMPR_TYPE: Int = 6

const val FDIERROR_MDI_FAIL: Int = 7

const val FDIERROR_TARGET_FILE: Int = 8

const val FDIERROR_RESERVE_MISMATCH: Int = 9

const val FDIERROR_WRONG_CABINET: Int = 10

const val FDIERROR_USER_ABORT: Int = 11

const val FDIERROR_EOF: Int = 12

class FDINOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cb: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var psz1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var psz2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var psz3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hf: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var date: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var time: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var attribs: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var setID: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var iCabinet: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var iFolder: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var fdie: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

typealias FDINOTIFICATIONTYPE = Int

const val fdintCABINET_INFO: Int = 0

const val fdintPARTIAL_FILE: Int = 1

const val fdintCOPY_FILE: Int = 2

const val fdintCLOSE_FILE_INFO: Int = 3

const val fdintNEXT_CABINET: Int = 4

const val fdintENUMERATE: Int = 5

class FDISPILLFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val ach: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var cbFile: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

