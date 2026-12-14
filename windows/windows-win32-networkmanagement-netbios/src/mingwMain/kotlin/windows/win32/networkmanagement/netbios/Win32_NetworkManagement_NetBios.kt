@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.netbios

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

class ACTION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var transport_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var action_code: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class ADAPTER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val adapter_address: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var rev_major: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var reserved0: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var adapter_type: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var rev_minor: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var duration: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var frmr_recv: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var frmr_xmit: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var iframe_recv_err: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var xmit_aborts: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var xmit_success: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var recv_success: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iframe_xmit_err: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var recv_buff_unavail: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var t1_timeouts: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var ti_timeouts: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var reserved1: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var free_ncbs: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var max_cfg_ncbs: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var max_ncbs: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var xmit_buf_unavail: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var max_dgram_size: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var pending_sess: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var max_cfg_sess: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var max_sess: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var max_sess_pkt_size: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var name_count: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
}

const val NCBNAMSZ: UInt = 0x10u

const val MAX_LANA: UInt = 0xfeu

const val NAME_FLAGS_MASK: UInt = 0x87u

const val GROUP_NAME: UInt = 0x80u

const val UNIQUE_NAME: UInt = 0x0u

const val REGISTERING: UInt = 0x0u

const val REGISTERED: UInt = 0x4u

const val DEREGISTERED: UInt = 0x5u

const val DUPLICATE: UInt = 0x6u

const val DUPLICATE_DEREG: UInt = 0x7u

const val LISTEN_OUTSTANDING: UInt = 0x1u

const val CALL_PENDING: UInt = 0x2u

const val SESSION_ESTABLISHED: UInt = 0x3u

const val HANGUP_PENDING: UInt = 0x4u

const val HANGUP_COMPLETE: UInt = 0x5u

const val SESSION_ABORTED: UInt = 0x6u

const val ALL_TRANSPORTS: String = "M\u0000\u0000\u0000"

const val MS_NBF: String = "MNBF"

const val NCBCALL: UInt = 0x10u

const val NCBLISTEN: UInt = 0x11u

const val NCBHANGUP: UInt = 0x12u

const val NCBSEND: UInt = 0x14u

const val NCBRECV: UInt = 0x15u

const val NCBRECVANY: UInt = 0x16u

const val NCBCHAINSEND: UInt = 0x17u

const val NCBDGSEND: UInt = 0x20u

const val NCBDGRECV: UInt = 0x21u

const val NCBDGSENDBC: UInt = 0x22u

const val NCBDGRECVBC: UInt = 0x23u

const val NCBADDNAME: UInt = 0x30u

const val NCBDELNAME: UInt = 0x31u

const val NCBRESET: UInt = 0x32u

const val NCBASTAT: UInt = 0x33u

const val NCBSSTAT: UInt = 0x34u

const val NCBCANCEL: UInt = 0x35u

const val NCBADDGRNAME: UInt = 0x36u

const val NCBENUM: UInt = 0x37u

const val NCBUNLINK: UInt = 0x70u

const val NCBSENDNA: UInt = 0x71u

const val NCBCHAINSENDNA: UInt = 0x72u

const val NCBLANSTALERT: UInt = 0x73u

const val NCBACTION: UInt = 0x77u

const val NCBFINDNAME: UInt = 0x78u

const val NCBTRACE: UInt = 0x79u

const val ASYNCH: UInt = 0x80u

const val NRC_GOODRET: UInt = 0x0u

const val NRC_BUFLEN: UInt = 0x1u

const val NRC_ILLCMD: UInt = 0x3u

const val NRC_CMDTMO: UInt = 0x5u

const val NRC_INCOMP: UInt = 0x6u

const val NRC_BADDR: UInt = 0x7u

const val NRC_SNUMOUT: UInt = 0x8u

const val NRC_NORES: UInt = 0x9u

const val NRC_SCLOSED: UInt = 0xau

const val NRC_CMDCAN: UInt = 0xbu

const val NRC_DUPNAME: UInt = 0xdu

const val NRC_NAMTFUL: UInt = 0xeu

const val NRC_ACTSES: UInt = 0xfu

const val NRC_LOCTFUL: UInt = 0x11u

const val NRC_REMTFUL: UInt = 0x12u

const val NRC_ILLNN: UInt = 0x13u

const val NRC_NOCALL: UInt = 0x14u

const val NRC_NOWILD: UInt = 0x15u

const val NRC_INUSE: UInt = 0x16u

const val NRC_NAMERR: UInt = 0x17u

const val NRC_SABORT: UInt = 0x18u

const val NRC_NAMCONF: UInt = 0x19u

const val NRC_IFBUSY: UInt = 0x21u

const val NRC_TOOMANY: UInt = 0x22u

const val NRC_BRIDGE: UInt = 0x23u

const val NRC_CANOCCR: UInt = 0x24u

const val NRC_CANCEL: UInt = 0x26u

const val NRC_DUPENV: UInt = 0x30u

const val NRC_ENVNOTDEF: UInt = 0x34u

const val NRC_OSRESNOTAV: UInt = 0x35u

const val NRC_MAXAPPS: UInt = 0x36u

const val NRC_NOSAPS: UInt = 0x37u

const val NRC_NORESOURCES: UInt = 0x38u

const val NRC_INVADDRESS: UInt = 0x39u

const val NRC_INVDDID: UInt = 0x3bu

const val NRC_LOCKFAIL: UInt = 0x3cu

const val NRC_OPENERR: UInt = 0x3fu

const val NRC_SYSTEM: UInt = 0x40u

const val NRC_PENDING: UInt = 0xffu

fun Netbios(pncb: CPointer<*>?): UByte = proc(procs, 0, "NETAPI32.dll", "Netbios").toCPointer<CFunction<(Long) -> Int>>()!!(address(pncb)).toUByte()

fun Netbios(pncb: CValuesRef<*>?): UByte = memScoped { Netbios(pncb?.getPointer(this)) }

class FIND_NAME_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(33, 1)

    var length: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var access_control: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var frame_control: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val destination_addr: CPointer<UByteVar> get() = arrayMemberAt(3L)
    val source_addr: CPointer<UByteVar> get() = arrayMemberAt(9L)
    val routing_info: CPointer<UByteVar> get() = arrayMemberAt(15L)
}

class FIND_NAME_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var node_count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var reserved: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var unique_group: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class LANA_ENUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 1)

    var length: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val lana: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class NAME_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val name: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var name_num: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var name_flags: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class NCB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ncb_command: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ncb_retcode: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ncb_lsn: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ncb_num: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ncb_buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ncb_length: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val ncb_callname: CPointer<UByteVar> get() = arrayMemberAt(18L)
    val ncb_name: CPointer<UByteVar> get() = arrayMemberAt(34L)
    var ncb_rto: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var ncb_sto: UByte
        get() = memberAt<UByteVar>(51L).value
        set(value) {
            memberAt<UByteVar>(51L).value = value
        }
    var ncb_post: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var ncb_lana_num: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var ncb_cmd_cplt: UByte
        get() = memberAt<UByteVar>(65L).value
        set(value) {
            memberAt<UByteVar>(65L).value = value
        }
    val ncb_reserve: CPointer<UByteVar> get() = arrayMemberAt(66L)
    var ncb_event: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class SESSION_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var lsn: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var state: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val local_name: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val remote_name: CPointer<UByteVar> get() = arrayMemberAt(18L)
    var rcvs_outstanding: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var sends_outstanding: UByte
        get() = memberAt<UByteVar>(35L).value
        set(value) {
            memberAt<UByteVar>(35L).value = value
        }
}

class SESSION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var sess_name: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var num_sess: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var rcv_dg_outstanding: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var rcv_any_outstanding: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

