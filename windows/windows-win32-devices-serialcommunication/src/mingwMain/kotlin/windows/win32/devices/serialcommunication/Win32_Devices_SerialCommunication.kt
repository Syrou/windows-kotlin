@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.serialcommunication

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

val DEVPKEY_DeviceInterface_Serial_UsbVendorId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceInterface_Serial_UsbProductId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DeviceInterface_Serial_PortName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr)
    pid = 0x4u
}

const val IOCTL_SERIAL_SET_BAUD_RATE: UInt = 0x1b0004u

const val IOCTL_SERIAL_SET_QUEUE_SIZE: UInt = 0x1b0008u

const val IOCTL_SERIAL_SET_LINE_CONTROL: UInt = 0x1b000cu

const val IOCTL_SERIAL_SET_BREAK_ON: UInt = 0x1b0010u

const val IOCTL_SERIAL_SET_BREAK_OFF: UInt = 0x1b0014u

const val IOCTL_SERIAL_IMMEDIATE_CHAR: UInt = 0x1b0018u

const val IOCTL_SERIAL_SET_TIMEOUTS: UInt = 0x1b001cu

const val IOCTL_SERIAL_GET_TIMEOUTS: UInt = 0x1b0020u

const val IOCTL_SERIAL_SET_DTR: UInt = 0x1b0024u

const val IOCTL_SERIAL_CLR_DTR: UInt = 0x1b0028u

const val IOCTL_SERIAL_RESET_DEVICE: UInt = 0x1b002cu

const val IOCTL_SERIAL_SET_RTS: UInt = 0x1b0030u

const val IOCTL_SERIAL_CLR_RTS: UInt = 0x1b0034u

const val IOCTL_SERIAL_SET_XOFF: UInt = 0x1b0038u

const val IOCTL_SERIAL_SET_XON: UInt = 0x1b003cu

const val IOCTL_SERIAL_GET_WAIT_MASK: UInt = 0x1b0040u

const val IOCTL_SERIAL_SET_WAIT_MASK: UInt = 0x1b0044u

const val IOCTL_SERIAL_WAIT_ON_MASK: UInt = 0x1b0048u

const val IOCTL_SERIAL_PURGE: UInt = 0x1b004cu

const val IOCTL_SERIAL_GET_BAUD_RATE: UInt = 0x1b0050u

const val IOCTL_SERIAL_GET_LINE_CONTROL: UInt = 0x1b0054u

const val IOCTL_SERIAL_GET_CHARS: UInt = 0x1b0058u

const val IOCTL_SERIAL_SET_CHARS: UInt = 0x1b005cu

const val IOCTL_SERIAL_GET_HANDFLOW: UInt = 0x1b0060u

const val IOCTL_SERIAL_SET_HANDFLOW: UInt = 0x1b0064u

const val IOCTL_SERIAL_GET_MODEMSTATUS: UInt = 0x1b0068u

const val IOCTL_SERIAL_GET_COMMSTATUS: UInt = 0x1b006cu

const val IOCTL_SERIAL_XOFF_COUNTER: UInt = 0x1b0070u

const val IOCTL_SERIAL_GET_PROPERTIES: UInt = 0x1b0074u

const val IOCTL_SERIAL_GET_DTRRTS: UInt = 0x1b0078u

const val IOCTL_SERIAL_CONFIG_SIZE: UInt = 0x1b0080u

const val IOCTL_SERIAL_GET_COMMCONFIG: UInt = 0x1b0084u

const val IOCTL_SERIAL_SET_COMMCONFIG: UInt = 0x1b0088u

const val IOCTL_SERIAL_GET_STATS: UInt = 0x1b008cu

const val IOCTL_SERIAL_CLEAR_STATS: UInt = 0x1b0090u

const val IOCTL_SERIAL_GET_MODEM_CONTROL: UInt = 0x1b0094u

const val IOCTL_SERIAL_SET_MODEM_CONTROL: UInt = 0x1b0098u

const val IOCTL_SERIAL_SET_FIFO_CONTROL: UInt = 0x1b009cu

const val IOCTL_SERIAL_APPLY_DEFAULT_CONFIGURATION: UInt = 0x1b00a0u

const val IOCTL_SERIAL_SET_INTERVAL_TIMER_RESOLUTION: UInt = 0x1b00a4u

const val IOCTL_SERIAL_INTERNAL_DO_WAIT_WAKE: UInt = 0x1b0004u

const val IOCTL_SERIAL_INTERNAL_CANCEL_WAIT_WAKE: UInt = 0x1b0008u

const val IOCTL_SERIAL_INTERNAL_BASIC_SETTINGS: UInt = 0x1b000cu

const val IOCTL_SERIAL_INTERNAL_RESTORE_SETTINGS: UInt = 0x1b0010u

const val SERIAL_EV_RXCHAR: UInt = 0x1u

const val SERIAL_EV_RXFLAG: UInt = 0x2u

const val SERIAL_EV_TXEMPTY: UInt = 0x4u

const val SERIAL_EV_CTS: UInt = 0x8u

const val SERIAL_EV_DSR: UInt = 0x10u

const val SERIAL_EV_RLSD: UInt = 0x20u

const val SERIAL_EV_BREAK: UInt = 0x40u

const val SERIAL_EV_ERR: UInt = 0x80u

const val SERIAL_EV_RING: UInt = 0x100u

const val SERIAL_EV_PERR: UInt = 0x200u

const val SERIAL_EV_RX80FULL: UInt = 0x400u

const val SERIAL_EV_EVENT1: UInt = 0x800u

const val SERIAL_EV_EVENT2: UInt = 0x1000u

const val SERIAL_PURGE_TXABORT: UInt = 0x1u

const val SERIAL_PURGE_RXABORT: UInt = 0x2u

const val SERIAL_PURGE_TXCLEAR: UInt = 0x4u

const val SERIAL_PURGE_RXCLEAR: UInt = 0x8u

const val STOP_BIT_1: UInt = 0x0u

const val STOP_BITS_1_5: UInt = 0x1u

const val STOP_BITS_2: UInt = 0x2u

const val NO_PARITY: UInt = 0x0u

const val ODD_PARITY: UInt = 0x1u

const val EVEN_PARITY: UInt = 0x2u

const val MARK_PARITY: UInt = 0x3u

const val SPACE_PARITY: UInt = 0x4u

const val SERIAL_LSRMST_ESCAPE: UShort = 0u

const val SERIAL_LSRMST_LSR_DATA: UShort = 1u

const val SERIAL_LSRMST_LSR_NODATA: UShort = 2u

const val SERIAL_LSRMST_MST: UShort = 3u

const val IOCTL_INTERNAL_SERENUM_REMOVE_SELF: UInt = 0x370207u

const val COMDB_MIN_PORTS_ARBITRATED: UInt = 0x100u

const val COMDB_MAX_PORTS_ARBITRATED: UInt = 0x1000u

const val CDB_REPORT_BITS: UInt = 0x0u

const val CDB_REPORT_BYTES: UInt = 0x1u

fun ComDBOpen(PHComDB: CPointer<*>?): Int = proc(procs, 0, "MSPORTS.dll", "ComDBOpen").toCPointer<CFunction<(Long) -> Int>>()!!(address(PHComDB))

fun ComDBOpen(PHComDB: CValuesRef<*>?): Int = memScoped { ComDBOpen(PHComDB?.getPointer(this)) }

fun ComDBClose(HComDB: CPointer<*>?): Int = proc(procs, 1, "MSPORTS.dll", "ComDBClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(HComDB))

fun ComDBClose(HComDB: CValuesRef<*>?): Int = memScoped { ComDBClose(HComDB?.getPointer(this)) }

fun ComDBGetCurrentPortUsage(HComDB: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt, ReportType: UInt, MaxPortsReported: CPointer<*>?): Int = proc(procs, 2, "MSPORTS.dll", "ComDBGetCurrentPortUsage").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(HComDB), address(Buffer), BufferSize.toInt(), ReportType.toInt(), address(MaxPortsReported))

fun ComDBGetCurrentPortUsage(HComDB: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt, ReportType: UInt, MaxPortsReported: CValuesRef<*>?): Int = memScoped { ComDBGetCurrentPortUsage(HComDB?.getPointer(this), Buffer?.getPointer(this), BufferSize, ReportType, MaxPortsReported?.getPointer(this)) }

fun ComDBClaimNextFreePort(HComDB: CPointer<*>?, ComNumber: CPointer<*>?): Int = proc(procs, 3, "MSPORTS.dll", "ComDBClaimNextFreePort").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(HComDB), address(ComNumber))

fun ComDBClaimNextFreePort(HComDB: CValuesRef<*>?, ComNumber: CValuesRef<*>?): Int = memScoped { ComDBClaimNextFreePort(HComDB?.getPointer(this), ComNumber?.getPointer(this)) }

fun ComDBClaimPort(HComDB: CPointer<*>?, ComNumber: UInt, ForceClaim: Int, Forced: CPointer<*>?): Int = proc(procs, 4, "MSPORTS.dll", "ComDBClaimPort").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(HComDB), ComNumber.toInt(), ForceClaim, address(Forced))

fun ComDBClaimPort(HComDB: CValuesRef<*>?, ComNumber: UInt, ForceClaim: Int, Forced: CValuesRef<*>?): Int = memScoped { ComDBClaimPort(HComDB?.getPointer(this), ComNumber, ForceClaim, Forced?.getPointer(this)) }

fun ComDBReleasePort(HComDB: CPointer<*>?, ComNumber: UInt): Int = proc(procs, 5, "MSPORTS.dll", "ComDBReleasePort").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(HComDB), ComNumber.toInt())

fun ComDBReleasePort(HComDB: CValuesRef<*>?, ComNumber: UInt): Int = memScoped { ComDBReleasePort(HComDB?.getPointer(this), ComNumber) }

fun ComDBResizeDatabase(HComDB: CPointer<*>?, NewSize: UInt): Int = proc(procs, 6, "MSPORTS.dll", "ComDBResizeDatabase").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(HComDB), NewSize.toInt())

fun ComDBResizeDatabase(HComDB: CValuesRef<*>?, NewSize: UInt): Int = memScoped { ComDBResizeDatabase(HComDB?.getPointer(this), NewSize) }

typealias HCOMDB = COpaquePointer?

typealias SERENUM_PORTION = Int

const val SerenumFirstHalf: Int = 0

const val SerenumSecondHalf: Int = 1

const val SerenumWhole: Int = 2

class SERENUM_PORT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PortHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PortAddress: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Reserved: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class SERENUM_PORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReadAccessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var WriteAccessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SerPortAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var HardwareHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Portion: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var NumberAxis: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    val Reserved: CPointer<UShortVar> get() = arrayMemberAt(46L)
}

class SERIALCONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var SubType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProvOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProviderSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ProviderData: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class SERIALPERF_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ReceivedCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TransmittedCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FrameErrorCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SerialOverrunErrorCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BufferOverrunErrorCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ParityErrorCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SERIAL_BASIC_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val Timeouts: SERIAL_TIMEOUTS get() = memberAt(0L)
    val HandFlow: SERIAL_HANDFLOW get() = memberAt(20L)
    var RxFifo: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TxFifo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SERIAL_BAUD_RATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var BaudRate: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERIAL_CHARS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var EofChar: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ErrorChar: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var BreakChar: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var EventChar: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var XonChar: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var XoffChar: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class SERIAL_COMMPROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var PacketLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PacketVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ServiceMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxTxQueue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxRxQueue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaxBaud: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ProvSubType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProvCapabilities: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SettableParams: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SettableBaud: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var SettableData: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var SettableStopParity: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var CurrentTxQueue: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var CurrentRxQueue: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProvSpec1: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ProvSpec2: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val ProvChar: CPointer<UShortVar> get() = arrayMemberAt(60L)
}

class SERIAL_HANDFLOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ControlHandShake: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FlowReplace: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var XonLimit: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var XoffLimit: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class SERIAL_LINE_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var StopBits: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Parity: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var WordLength: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class SERIAL_QUEUE_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var InSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OutSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SERIAL_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Errors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HoldReasons: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AmountInInQueue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AmountInOutQueue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EofReceived: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var WaitForImmediate: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class SERIAL_TIMEOUTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class SERIAL_XOFF_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Timeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Counter: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var XoffChar: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

