@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.communication

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(30)

const val MDM_COMPRESSION: UInt = 0x1u

const val MDM_ERROR_CONTROL: UInt = 0x2u

const val MDM_FORCED_EC: UInt = 0x4u

const val MDM_CELLULAR: UInt = 0x8u

const val MDM_FLOWCONTROL_HARD: UInt = 0x10u

const val MDM_FLOWCONTROL_SOFT: UInt = 0x20u

const val MDM_CCITT_OVERRIDE: UInt = 0x40u

const val MDM_SPEED_ADJUST: UInt = 0x80u

const val MDM_TONE_DIAL: UInt = 0x100u

const val MDM_BLIND_DIAL: UInt = 0x200u

const val MDM_V23_OVERRIDE: UInt = 0x400u

const val MDM_DIAGNOSTICS: UInt = 0x800u

const val MDM_MASK_BEARERMODE: UInt = 0xf000u

const val MDM_SHIFT_BEARERMODE: UInt = 0xcu

const val MDM_MASK_PROTOCOLID: UInt = 0xf0000u

const val MDM_SHIFT_PROTOCOLID: UInt = 0x10u

const val MDM_MASK_PROTOCOLDATA: UInt = 0xff00000u

const val MDM_SHIFT_PROTOCOLDATA: UInt = 0x14u

const val MDM_SHIFT_PROTOCOLINFO: UInt = 0x10u

const val MDM_SHIFT_EXTENDEDINFO: UInt = 0xcu

const val MDM_BEARERMODE_ANALOG: UInt = 0x0u

const val MDM_BEARERMODE_ISDN: UInt = 0x1u

const val MDM_BEARERMODE_GSM: UInt = 0x2u

const val MDM_PROTOCOLID_DEFAULT: UInt = 0x0u

const val MDM_PROTOCOLID_HDLCPPP: UInt = 0x1u

const val MDM_PROTOCOLID_V128: UInt = 0x2u

const val MDM_PROTOCOLID_X75: UInt = 0x3u

const val MDM_PROTOCOLID_V110: UInt = 0x4u

const val MDM_PROTOCOLID_V120: UInt = 0x5u

const val MDM_PROTOCOLID_AUTO: UInt = 0x6u

const val MDM_PROTOCOLID_ANALOG: UInt = 0x7u

const val MDM_PROTOCOLID_GPRS: UInt = 0x8u

const val MDM_PROTOCOLID_PIAFS: UInt = 0x9u

const val MDM_SHIFT_HDLCPPP_SPEED: UInt = 0x0u

const val MDM_MASK_HDLCPPP_SPEED: UInt = 0x7u

const val MDM_HDLCPPP_SPEED_DEFAULT: UInt = 0x0u

const val MDM_HDLCPPP_SPEED_64K: UInt = 0x1u

const val MDM_HDLCPPP_SPEED_56K: UInt = 0x2u

const val MDM_SHIFT_HDLCPPP_AUTH: UInt = 0x3u

const val MDM_MASK_HDLCPPP_AUTH: UInt = 0x38u

const val MDM_HDLCPPP_AUTH_DEFAULT: UInt = 0x0u

const val MDM_HDLCPPP_AUTH_NONE: UInt = 0x1u

const val MDM_HDLCPPP_AUTH_PAP: UInt = 0x2u

const val MDM_HDLCPPP_AUTH_CHAP: UInt = 0x3u

const val MDM_HDLCPPP_AUTH_MSCHAP: UInt = 0x4u

const val MDM_SHIFT_HDLCPPP_ML: UInt = 0x6u

const val MDM_MASK_HDLCPPP_ML: UInt = 0xc0u

const val MDM_HDLCPPP_ML_DEFAULT: UInt = 0x0u

const val MDM_HDLCPPP_ML_NONE: UInt = 0x1u

const val MDM_HDLCPPP_ML_2: UInt = 0x2u

const val MDM_SHIFT_V120_SPEED: UInt = 0x0u

const val MDM_MASK_V120_SPEED: UInt = 0x7u

const val MDM_V120_SPEED_DEFAULT: UInt = 0x0u

const val MDM_V120_SPEED_64K: UInt = 0x1u

const val MDM_V120_SPEED_56K: UInt = 0x2u

const val MDM_SHIFT_V120_ML: UInt = 0x6u

const val MDM_MASK_V120_ML: UInt = 0xc0u

const val MDM_V120_ML_DEFAULT: UInt = 0x0u

const val MDM_V120_ML_NONE: UInt = 0x1u

const val MDM_V120_ML_2: UInt = 0x2u

const val MDM_SHIFT_X75_DATA: UInt = 0x0u

const val MDM_MASK_X75_DATA: UInt = 0x7u

const val MDM_X75_DATA_DEFAULT: UInt = 0x0u

const val MDM_X75_DATA_64K: UInt = 0x1u

const val MDM_X75_DATA_128K: UInt = 0x2u

const val MDM_X75_DATA_T_70: UInt = 0x3u

const val MDM_X75_DATA_BTX: UInt = 0x4u

const val MDM_SHIFT_V110_SPEED: UInt = 0x0u

const val MDM_MASK_V110_SPEED: UInt = 0xfu

const val MDM_V110_SPEED_DEFAULT: UInt = 0x0u

const val MDM_V110_SPEED_1DOT2K: UInt = 0x1u

const val MDM_V110_SPEED_2DOT4K: UInt = 0x2u

const val MDM_V110_SPEED_4DOT8K: UInt = 0x3u

const val MDM_V110_SPEED_9DOT6K: UInt = 0x4u

const val MDM_V110_SPEED_12DOT0K: UInt = 0x5u

const val MDM_V110_SPEED_14DOT4K: UInt = 0x6u

const val MDM_V110_SPEED_19DOT2K: UInt = 0x7u

const val MDM_V110_SPEED_28DOT8K: UInt = 0x8u

const val MDM_V110_SPEED_38DOT4K: UInt = 0x9u

const val MDM_V110_SPEED_57DOT6K: UInt = 0xau

const val MDM_SHIFT_AUTO_SPEED: UInt = 0x0u

const val MDM_MASK_AUTO_SPEED: UInt = 0x7u

const val MDM_AUTO_SPEED_DEFAULT: UInt = 0x0u

const val MDM_SHIFT_AUTO_ML: UInt = 0x6u

const val MDM_MASK_AUTO_ML: UInt = 0xc0u

const val MDM_AUTO_ML_DEFAULT: UInt = 0x0u

const val MDM_AUTO_ML_NONE: UInt = 0x1u

const val MDM_AUTO_ML_2: UInt = 0x2u

const val MDM_ANALOG_RLP_ON: UInt = 0x0u

const val MDM_ANALOG_RLP_OFF: UInt = 0x1u

const val MDM_ANALOG_V34: UInt = 0x2u

const val MDM_PIAFS_INCOMING: UInt = 0x0u

const val MDM_PIAFS_OUTGOING: UInt = 0x1u

val SID_3GPP_SUPSVCMODEL: CValue<GUID> get() = guidOf(0xd7d08e07u, 0xd767u, 0x4478u, 0xb14aeecc87ea12f7uL)

const val MAXLENGTH_NAI: UInt = 0x48u

const val MAXLENGTH_UICCDATASTORE: UInt = 0xau

fun ClearCommBreak(hFile: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "ClearCommBreak").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile))

fun ClearCommBreak(hFile: CValuesRef<*>?): Int = memScoped { ClearCommBreak(hFile?.getPointer(this)) }

fun ClearCommError(hFile: CPointer<*>?, lpErrors: CPointer<*>?, lpStat: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "ClearCommError").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hFile), address(lpErrors), address(lpStat))

fun ClearCommError(hFile: CValuesRef<*>?, lpErrors: CValuesRef<*>?, lpStat: CValuesRef<*>?): Int = memScoped { ClearCommError(hFile?.getPointer(this), lpErrors?.getPointer(this), lpStat?.getPointer(this)) }

fun SetupComm(hFile: CPointer<*>?, dwInQueue: UInt, dwOutQueue: UInt): Int = proc(procs, 2, "KERNEL32.dll", "SetupComm").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hFile), dwInQueue.toInt(), dwOutQueue.toInt())

fun SetupComm(hFile: CValuesRef<*>?, dwInQueue: UInt, dwOutQueue: UInt): Int = memScoped { SetupComm(hFile?.getPointer(this), dwInQueue, dwOutQueue) }

fun EscapeCommFunction(hFile: CPointer<*>?, dwFunc: UInt): Int = proc(procs, 3, "KERNEL32.dll", "EscapeCommFunction").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hFile), dwFunc.toInt())

fun EscapeCommFunction(hFile: CValuesRef<*>?, dwFunc: UInt): Int = memScoped { EscapeCommFunction(hFile?.getPointer(this), dwFunc) }

fun GetCommConfig(hCommDev: CPointer<*>?, lpCC: CPointer<*>?, lpdwSize: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "GetCommConfig").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hCommDev), address(lpCC), address(lpdwSize))

fun GetCommConfig(hCommDev: CValuesRef<*>?, lpCC: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): Int = memScoped { GetCommConfig(hCommDev?.getPointer(this), lpCC?.getPointer(this), lpdwSize?.getPointer(this)) }

fun GetCommMask(hFile: CPointer<*>?, lpEvtMask: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "GetCommMask").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpEvtMask))

fun GetCommMask(hFile: CValuesRef<*>?, lpEvtMask: CValuesRef<*>?): Int = memScoped { GetCommMask(hFile?.getPointer(this), lpEvtMask?.getPointer(this)) }

fun GetCommProperties(hFile: CPointer<*>?, lpCommProp: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "GetCommProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpCommProp))

fun GetCommProperties(hFile: CValuesRef<*>?, lpCommProp: CValuesRef<*>?): Int = memScoped { GetCommProperties(hFile?.getPointer(this), lpCommProp?.getPointer(this)) }

fun GetCommModemStatus(hFile: CPointer<*>?, lpModemStat: CPointer<*>?): Int = proc(procs, 7, "KERNEL32.dll", "GetCommModemStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpModemStat))

fun GetCommModemStatus(hFile: CValuesRef<*>?, lpModemStat: CValuesRef<*>?): Int = memScoped { GetCommModemStatus(hFile?.getPointer(this), lpModemStat?.getPointer(this)) }

fun GetCommState(hFile: CPointer<*>?, lpDCB: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "GetCommState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpDCB))

fun GetCommState(hFile: CValuesRef<*>?, lpDCB: CValuesRef<*>?): Int = memScoped { GetCommState(hFile?.getPointer(this), lpDCB?.getPointer(this)) }

fun GetCommTimeouts(hFile: CPointer<*>?, lpCommTimeouts: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "GetCommTimeouts").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpCommTimeouts))

fun GetCommTimeouts(hFile: CValuesRef<*>?, lpCommTimeouts: CValuesRef<*>?): Int = memScoped { GetCommTimeouts(hFile?.getPointer(this), lpCommTimeouts?.getPointer(this)) }

fun PurgeComm(hFile: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 10, "KERNEL32.dll", "PurgeComm").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hFile), dwFlags.toInt())

fun PurgeComm(hFile: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { PurgeComm(hFile?.getPointer(this), dwFlags) }

fun SetCommBreak(hFile: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "SetCommBreak").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile))

fun SetCommBreak(hFile: CValuesRef<*>?): Int = memScoped { SetCommBreak(hFile?.getPointer(this)) }

fun SetCommConfig(hCommDev: CPointer<*>?, lpCC: CPointer<*>?, dwSize: UInt): Int = proc(procs, 12, "KERNEL32.dll", "SetCommConfig").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hCommDev), address(lpCC), dwSize.toInt())

fun SetCommConfig(hCommDev: CValuesRef<*>?, lpCC: CValuesRef<*>?, dwSize: UInt): Int = memScoped { SetCommConfig(hCommDev?.getPointer(this), lpCC?.getPointer(this), dwSize) }

fun SetCommMask(hFile: CPointer<*>?, dwEvtMask: UInt): Int = proc(procs, 13, "KERNEL32.dll", "SetCommMask").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hFile), dwEvtMask.toInt())

fun SetCommMask(hFile: CValuesRef<*>?, dwEvtMask: UInt): Int = memScoped { SetCommMask(hFile?.getPointer(this), dwEvtMask) }

fun SetCommState(hFile: CPointer<*>?, lpDCB: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "SetCommState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpDCB))

fun SetCommState(hFile: CValuesRef<*>?, lpDCB: CValuesRef<*>?): Int = memScoped { SetCommState(hFile?.getPointer(this), lpDCB?.getPointer(this)) }

fun SetCommTimeouts(hFile: CPointer<*>?, lpCommTimeouts: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "SetCommTimeouts").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpCommTimeouts))

fun SetCommTimeouts(hFile: CValuesRef<*>?, lpCommTimeouts: CValuesRef<*>?): Int = memScoped { SetCommTimeouts(hFile?.getPointer(this), lpCommTimeouts?.getPointer(this)) }

fun TransmitCommChar(hFile: CPointer<*>?, cChar: Byte): Int = proc(procs, 16, "KERNEL32.dll", "TransmitCommChar").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hFile), cChar.toInt())

fun TransmitCommChar(hFile: CValuesRef<*>?, cChar: Byte): Int = memScoped { TransmitCommChar(hFile?.getPointer(this), cChar) }

fun WaitCommEvent(hFile: CPointer<*>?, lpEvtMask: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "WaitCommEvent").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hFile), address(lpEvtMask), address(lpOverlapped))

fun WaitCommEvent(hFile: CValuesRef<*>?, lpEvtMask: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { WaitCommEvent(hFile?.getPointer(this), lpEvtMask?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun OpenCommPort(uPortNumber: UInt, dwDesiredAccess: UInt, dwFlagsAndAttributes: UInt): COpaquePointer? = proc(procs, 18, "api-ms-win-core-comm-l1-1-1.dll", "OpenCommPort").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(uPortNumber.toInt(), dwDesiredAccess.toInt(), dwFlagsAndAttributes.toInt()).toCPointer<COpaque>()

fun GetCommPorts(lpPortNumbers: CPointer<*>?, uPortNumbersCount: UInt, puPortNumbersFound: CPointer<*>?): UInt = proc(procs, 19, "api-ms-win-core-comm-l1-1-2.dll", "GetCommPorts").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpPortNumbers), uPortNumbersCount.toInt(), address(puPortNumbersFound)).toUInt()

fun GetCommPorts(lpPortNumbers: CValuesRef<*>?, uPortNumbersCount: UInt, puPortNumbersFound: CValuesRef<*>?): UInt = memScoped { GetCommPorts(lpPortNumbers?.getPointer(this), uPortNumbersCount, puPortNumbersFound?.getPointer(this)) }

fun BuildCommDCBA(lpDef: CPointer<*>?, lpDCB: CPointer<*>?): Int = proc(procs, 20, "KERNEL32.dll", "BuildCommDCBA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpDef), address(lpDCB))

fun BuildCommDCBA(lpDef: CValuesRef<*>?, lpDCB: CValuesRef<*>?): Int = memScoped { BuildCommDCBA(lpDef?.getPointer(this), lpDCB?.getPointer(this)) }

fun BuildCommDCBW(lpDef: CPointer<*>?, lpDCB: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "BuildCommDCBW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpDef), address(lpDCB))

fun BuildCommDCBW(lpDef: CValuesRef<*>?, lpDCB: CValuesRef<*>?): Int = memScoped { BuildCommDCBW(lpDef?.getPointer(this), lpDCB?.getPointer(this)) }

fun BuildCommDCBAndTimeoutsA(lpDef: CPointer<*>?, lpDCB: CPointer<*>?, lpCommTimeouts: CPointer<*>?): Int = proc(procs, 22, "KERNEL32.dll", "BuildCommDCBAndTimeoutsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpDef), address(lpDCB), address(lpCommTimeouts))

fun BuildCommDCBAndTimeoutsA(lpDef: CValuesRef<*>?, lpDCB: CValuesRef<*>?, lpCommTimeouts: CValuesRef<*>?): Int = memScoped { BuildCommDCBAndTimeoutsA(lpDef?.getPointer(this), lpDCB?.getPointer(this), lpCommTimeouts?.getPointer(this)) }

fun BuildCommDCBAndTimeoutsW(lpDef: CPointer<*>?, lpDCB: CPointer<*>?, lpCommTimeouts: CPointer<*>?): Int = proc(procs, 23, "KERNEL32.dll", "BuildCommDCBAndTimeoutsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpDef), address(lpDCB), address(lpCommTimeouts))

fun BuildCommDCBAndTimeoutsW(lpDef: CValuesRef<*>?, lpDCB: CValuesRef<*>?, lpCommTimeouts: CValuesRef<*>?): Int = memScoped { BuildCommDCBAndTimeoutsW(lpDef?.getPointer(this), lpDCB?.getPointer(this), lpCommTimeouts?.getPointer(this)) }

fun CommConfigDialogA(lpszName: CPointer<*>?, hWnd: CPointer<*>?, lpCC: CPointer<*>?): Int = proc(procs, 24, "KERNEL32.dll", "CommConfigDialogA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszName), address(hWnd), address(lpCC))

fun CommConfigDialogA(lpszName: CValuesRef<*>?, hWnd: CValuesRef<*>?, lpCC: CValuesRef<*>?): Int = memScoped { CommConfigDialogA(lpszName?.getPointer(this), hWnd?.getPointer(this), lpCC?.getPointer(this)) }

fun CommConfigDialogW(lpszName: CPointer<*>?, hWnd: CPointer<*>?, lpCC: CPointer<*>?): Int = proc(procs, 25, "KERNEL32.dll", "CommConfigDialogW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszName), address(hWnd), address(lpCC))

fun CommConfigDialogW(lpszName: CValuesRef<*>?, hWnd: CValuesRef<*>?, lpCC: CValuesRef<*>?): Int = memScoped { CommConfigDialogW(lpszName?.getPointer(this), hWnd?.getPointer(this), lpCC?.getPointer(this)) }

fun GetDefaultCommConfigA(lpszName: CPointer<*>?, lpCC: CPointer<*>?, lpdwSize: CPointer<*>?): Int = proc(procs, 26, "KERNEL32.dll", "GetDefaultCommConfigA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszName), address(lpCC), address(lpdwSize))

fun GetDefaultCommConfigA(lpszName: CValuesRef<*>?, lpCC: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): Int = memScoped { GetDefaultCommConfigA(lpszName?.getPointer(this), lpCC?.getPointer(this), lpdwSize?.getPointer(this)) }

fun GetDefaultCommConfigW(lpszName: CPointer<*>?, lpCC: CPointer<*>?, lpdwSize: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "GetDefaultCommConfigW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszName), address(lpCC), address(lpdwSize))

fun GetDefaultCommConfigW(lpszName: CValuesRef<*>?, lpCC: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): Int = memScoped { GetDefaultCommConfigW(lpszName?.getPointer(this), lpCC?.getPointer(this), lpdwSize?.getPointer(this)) }

fun SetDefaultCommConfigA(lpszName: CPointer<*>?, lpCC: CPointer<*>?, dwSize: UInt): Int = proc(procs, 28, "KERNEL32.dll", "SetDefaultCommConfigA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszName), address(lpCC), dwSize.toInt())

fun SetDefaultCommConfigA(lpszName: CValuesRef<*>?, lpCC: CValuesRef<*>?, dwSize: UInt): Int = memScoped { SetDefaultCommConfigA(lpszName?.getPointer(this), lpCC?.getPointer(this), dwSize) }

fun SetDefaultCommConfigW(lpszName: CPointer<*>?, lpCC: CPointer<*>?, dwSize: UInt): Int = proc(procs, 29, "KERNEL32.dll", "SetDefaultCommConfigW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszName), address(lpCC), dwSize.toInt())

fun SetDefaultCommConfigW(lpszName: CValuesRef<*>?, lpCC: CValuesRef<*>?, dwSize: UInt): Int = memScoped { SetDefaultCommConfigW(lpszName?.getPointer(this), lpCC?.getPointer(this), dwSize) }

typealias CLEAR_COMM_ERROR_FLAGS = UInt

const val CE_BREAK: UInt = 0x10u

const val CE_FRAME: UInt = 0x8u

const val CE_OVERRUN: UInt = 0x2u

const val CE_RXOVER: UInt = 0x1u

const val CE_RXPARITY: UInt = 0x4u

class COMMCONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val dcb: DCB get() = memberAt(8L)
    var dwProviderSubType: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwProviderOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwProviderSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val wcProviderData: CPointer<UShortVar> get() = arrayMemberAt(48L)
}

class COMMPROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var wPacketLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPacketVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwServiceMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxTxQueue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMaxRxQueue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwMaxBaud: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwProvSubType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwProvCapabilities: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwSettableParams: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwSettableBaud: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wSettableData: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wSettableStopParity: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var dwCurrentTxQueue: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCurrentRxQueue: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwProvSpec1: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwProvSpec2: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val wcProvChar: CPointer<UShortVar> get() = arrayMemberAt(60L)
}

typealias COMMPROP_STOP_PARITY = UShort

const val STOPBITS_10: UShort = 1u

const val STOPBITS_15: UShort = 2u

const val STOPBITS_20: UShort = 4u

const val PARITY_NONE: UShort = 256u

const val PARITY_ODD: UShort = 512u

const val PARITY_EVEN: UShort = 1024u

const val PARITY_MARK: UShort = 2048u

const val PARITY_SPACE: UShort = 4096u

class COMMTIMEOUTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ReadIntervalTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReadTotalTimeoutMultiplier: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ReadTotalTimeoutConstant: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var WriteTotalTimeoutMultiplier: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var WriteTotalTimeoutConstant: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias COMM_EVENT_MASK = UInt

const val EV_BREAK: UInt = 0x40u

const val EV_CTS: UInt = 0x8u

const val EV_DSR: UInt = 0x10u

const val EV_ERR: UInt = 0x80u

const val EV_EVENT1: UInt = 0x800u

const val EV_EVENT2: UInt = 0x1000u

const val EV_PERR: UInt = 0x200u

const val EV_RING: UInt = 0x100u

const val EV_RLSD: UInt = 0x20u

const val EV_RX80FULL: UInt = 0x400u

const val EV_RXCHAR: UInt = 0x1u

const val EV_RXFLAG: UInt = 0x2u

const val EV_TXEMPTY: UInt = 0x4u

class COMSTAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbInQue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbOutQue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DCB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var DCBlength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaudRate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var XonLim: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var XoffLim: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var ByteSize: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Parity: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var StopBits: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var XonChar: Byte
        get() = memberAt<ByteVar>(21L).value
        set(value) {
            memberAt<ByteVar>(21L).value = value
        }
    var XoffChar: Byte
        get() = memberAt<ByteVar>(22L).value
        set(value) {
            memberAt<ByteVar>(22L).value = value
        }
    var ErrorChar: Byte
        get() = memberAt<ByteVar>(23L).value
        set(value) {
            memberAt<ByteVar>(23L).value = value
        }
    var EofChar: Byte
        get() = memberAt<ByteVar>(24L).value
        set(value) {
            memberAt<ByteVar>(24L).value = value
        }
    var EvtChar: Byte
        get() = memberAt<ByteVar>(25L).value
        set(value) {
            memberAt<ByteVar>(25L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

typealias DCB_PARITY = UByte

const val EVENPARITY: UByte = 2u

const val MARKPARITY: UByte = 3u

const val NOPARITY: UByte = 0u

const val ODDPARITY: UByte = 1u

const val SPACEPARITY: UByte = 4u

typealias DCB_STOP_BITS = UByte

const val ONESTOPBIT: UByte = 0u

const val ONE5STOPBITS: UByte = 1u

const val TWOSTOPBITS: UByte = 2u

typealias ESCAPE_COMM_FUNCTION = UInt

const val CLRBREAK: UInt = 0x9u

const val CLRDTR: UInt = 0x6u

const val CLRRTS: UInt = 0x4u

const val SETBREAK: UInt = 0x8u

const val SETDTR: UInt = 0x5u

const val SETRTS: UInt = 0x3u

const val SETXOFF: UInt = 0x1u

const val SETXON: UInt = 0x2u

class MODEMDEVCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var dwActualSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRequiredSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDevSpecificOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDevSpecificSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwModemProviderVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwModemManufacturerOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwModemManufacturerSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwModemModelOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwModemModelSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwModemVersionOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwModemVersionSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwDialOptions: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCallSetupFailTimer: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwInactivityTimeout: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwSpeakerVolume: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwSpeakerMode: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwModemOptions: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwMaxDTERate: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwMaxDCERate: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val abVariablePortion: CPointer<UByteVar> get() = arrayMemberAt(76L)
}

typealias MODEMDEVCAPS_DIAL_OPTIONS = UInt

const val DIALOPTION_BILLING: UInt = 0x40u

const val DIALOPTION_DIALTONE: UInt = 0x100u

const val DIALOPTION_QUIET: UInt = 0x80u

typealias MODEMDEVCAPS_SPEAKER_MODE = UInt

const val MDMSPKRFLAG_CALLSETUP: UInt = 0x8u

const val MDMSPKRFLAG_DIAL: UInt = 0x2u

const val MDMSPKRFLAG_OFF: UInt = 0x1u

const val MDMSPKRFLAG_ON: UInt = 0x4u

typealias MODEMDEVCAPS_SPEAKER_VOLUME = UInt

const val MDMVOLFLAG_HIGH: UInt = 0x4u

const val MDMVOLFLAG_LOW: UInt = 0x1u

const val MDMVOLFLAG_MEDIUM: UInt = 0x2u

class MODEMSETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwActualSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRequiredSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDevSpecificOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDevSpecificSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCallSetupFailTimer: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInactivityTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwSpeakerVolume: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwSpeakerMode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwPreferredModemOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwNegotiatedModemOptions: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwNegotiatedDCERate: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val abVariablePortion: CPointer<UByteVar> get() = arrayMemberAt(44L)
}

typealias MODEMSETTINGS_SPEAKER_MODE = UInt

const val MDMSPKR_CALLSETUP: UInt = 0x8u

const val MDMSPKR_DIAL: UInt = 0x2u

const val MDMSPKR_OFF: UInt = 0x1u

const val MDMSPKR_ON: UInt = 0x4u

typealias MODEM_SPEAKER_VOLUME = UInt

const val MDMVOL_HIGH: UInt = 0x2u

const val MDMVOL_LOW: UInt = 0x0u

const val MDMVOL_MEDIUM: UInt = 0x1u

typealias MODEM_STATUS_FLAGS = UInt

const val MS_CTS_ON: UInt = 0x10u

const val MS_DSR_ON: UInt = 0x20u

const val MS_RING_ON: UInt = 0x40u

const val MS_RLSD_ON: UInt = 0x80u

typealias PURGE_COMM_FLAGS = UInt

const val PURGE_RXABORT: UInt = 0x2u

const val PURGE_RXCLEAR: UInt = 0x8u

const val PURGE_TXABORT: UInt = 0x1u

const val PURGE_TXCLEAR: UInt = 0x4u

